package com.example.demo.service;



import com.example.demo.client.CustomerClient;
import com.example.demo.entity.Account;
import com.example.demo.entity.AccountStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerClient customerClient;

    @Override
    public Account createAccount(Account account) {
        // Validate customer exists by calling Customer Service via Feign
        customerClient.getCustomerById(account.getCustomerId());

        return accountRepository.save(account);
    }

    @Override
    public Account getAccountById(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public List<Account> getAccountsByCustomerId(Long customerId) {
        // Validate customer exists first
        customerClient.getCustomerById(customerId);
        return accountRepository.findByCustomerId(customerId);
    }

    @Override
    public Account updateAccount(Long accountId, Account accountDetails) {
        Account existingAccount = getAccountById(accountId);

        if (existingAccount.getStatus() == AccountStatus.CLOSED) {
            throw new IllegalStateException("Cannot update a closed account");
        }

        existingAccount.setAccountType(accountDetails.getAccountType());
        existingAccount.setBalance(accountDetails.getBalance());

        return accountRepository.save(existingAccount);
    }

    @Override
    public void closeAccount(Long accountId) {
        Account account = getAccountById(accountId);

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new IllegalStateException("Account is already closed");
        }

        account.setStatus(AccountStatus.CLOSED);
        accountRepository.save(account);
    }

}