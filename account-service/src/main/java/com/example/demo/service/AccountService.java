package com.example.demo.service;



import com.example.demo.entity.Account;

import java.util.List;

public interface AccountService {

    Account createAccount(Account account);

    Account getAccountById(Long accountId);

    List<Account> getAllAccounts();

    List<Account> getAccountsByCustomerId(Long customerId);

    Account updateAccount(Long accountId, Account account);

    void closeAccount(Long accountId);

}
