package com.example.demo.client;

import com.example.demo.dto.AccountDto;
import com.example.demo.dto.AccountUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service")
public interface AccountClient {

    @GetMapping("/api/accounts/{accountId}")
    AccountDto getAccountById(@PathVariable("accountId") Long accountId);

    @PutMapping("/api/accounts/{accountId}")
    AccountDto updateAccount(@PathVariable("accountId") Long accountId,
                              @RequestBody AccountUpdateRequest request);

}