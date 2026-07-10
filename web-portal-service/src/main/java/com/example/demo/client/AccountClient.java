package com.example.demo.client;

import com.example.demo.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "account-service")
public interface AccountClient {

    @PostMapping("/api/accounts")
    AccountDto createAccount(@RequestBody AccountDto account);

    @GetMapping("/api/accounts/{accountId}")
    AccountDto getAccountById(@PathVariable("accountId") Long accountId);

    @GetMapping("/api/accounts")
    List<AccountDto> getAllAccounts();

    @GetMapping("/api/accounts/customer/{customerId}")
    List<AccountDto> getAccountsByCustomerId(@PathVariable("customerId") Long customerId);

    @PutMapping("/api/accounts/{accountId}")
    AccountDto updateAccount(@PathVariable("accountId") Long accountId, @RequestBody AccountDto account);

    @DeleteMapping("/api/accounts/{accountId}")
    String closeAccount(@PathVariable("accountId") Long accountId);

}
