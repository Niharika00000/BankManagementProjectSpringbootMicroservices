package com.example.demo.service;

import com.example.demo.client.AccountClient;
import com.example.demo.dto.AccountDto;
import com.example.demo.dto.AccountUpdateRequest;
import com.example.demo.entity.Transaction;
import com.example.demo.entity.TransactionType;
import com.example.demo.exception.InsufficientBalanceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountClient accountClient;

    @Override
    public Transaction deposit(Long accountId, Double amount) {
        AccountDto account = accountClient.getAccountById(accountId);

        if (!"ACTIVE".equals(account.getStatus())) {
            throw new IllegalStateException("Cannot deposit into a closed account");
        }

        double newBalance = account.getBalance() + amount;

        AccountUpdateRequest updateRequest = new AccountUpdateRequest(
                account.getCustomerId(), account.getAccountType(), newBalance
        );
        accountClient.updateAccount(accountId, updateRequest);

        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setAmount(amount);
        transaction.setBalanceAfterTransaction(newBalance);
        transaction.setDescription("Deposit of " + amount);

        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction withdraw(Long accountId, Double amount) {
        AccountDto account = accountClient.getAccountById(accountId);

        if (!"ACTIVE".equals(account.getStatus())) {
            throw new IllegalStateException("Cannot withdraw from a closed account");
        }

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance for this withdrawal");
        }

        double newBalance = account.getBalance() - amount;

        AccountUpdateRequest updateRequest = new AccountUpdateRequest(
                account.getCustomerId(), account.getAccountType(), newBalance
        );
        accountClient.updateAccount(accountId, updateRequest);

        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setTransactionType(TransactionType.WITHDRAWAL);
        transaction.setAmount(amount);
        transaction.setBalanceAfterTransaction(newBalance);
        transaction.setDescription("Withdrawal of " + amount);

        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction transfer(Long fromAccountId, Long toAccountId, Double amount) {
        if (fromAccountId.equals(toAccountId)) {
            throw new IllegalStateException("Cannot transfer to the same account");
        }

        AccountDto fromAccount = accountClient.getAccountById(fromAccountId);
        AccountDto toAccount = accountClient.getAccountById(toAccountId);

        if (!"ACTIVE".equals(fromAccount.getStatus()) || !"ACTIVE".equals(toAccount.getStatus())) {
            throw new IllegalStateException("Both accounts must be active to transfer funds");
        }

        if (fromAccount.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance for this transfer");
        }

        double newFromBalance = fromAccount.getBalance() - amount;
        double newToBalance = toAccount.getBalance() + amount;

        accountClient.updateAccount(fromAccountId,
                new AccountUpdateRequest(fromAccount.getCustomerId(), fromAccount.getAccountType(), newFromBalance));

        accountClient.updateAccount(toAccountId,
                new AccountUpdateRequest(toAccount.getCustomerId(), toAccount.getAccountType(), newToBalance));

        Transaction transaction = new Transaction();
        transaction.setAccountId(fromAccountId);
        transaction.setTargetAccountId(toAccountId);
        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setAmount(amount);
        transaction.setBalanceAfterTransaction(newFromBalance);
        transaction.setDescription("Transfer of " + amount + " to account " + toAccountId);

        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionHistory(Long accountId) {
        // Validate account exists
        accountClient.getAccountById(accountId);
        return transactionRepository.findByAccountIdOrderByTransactionDateDesc(accountId);
    }

    @Override
    public Transaction getTransactionById(Long transactionId) {
        return transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + transactionId));
    }

}