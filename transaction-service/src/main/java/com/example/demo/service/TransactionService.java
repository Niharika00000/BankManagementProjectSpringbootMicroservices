package com.example.demo.service;

import com.example.demo.entity.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction deposit(Long accountId, Double amount);

    Transaction withdraw(Long accountId, Double amount);

    Transaction transfer(Long fromAccountId, Long toAccountId, Double amount);

    List<Transaction> getTransactionHistory(Long accountId);

    Transaction getTransactionById(Long transactionId);

}