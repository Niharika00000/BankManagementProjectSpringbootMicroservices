package com.example.demo.client;

import com.example.demo.dto.DepositWithdrawRequest;
import com.example.demo.dto.TransactionDto;
import com.example.demo.dto.TransferRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "transaction-service")
public interface TransactionClient {

    @PostMapping("/api/transactions/deposit")
    TransactionDto deposit(@RequestBody DepositWithdrawRequest request);

    @PostMapping("/api/transactions/withdraw")
    TransactionDto withdraw(@RequestBody DepositWithdrawRequest request);

    @PostMapping("/api/transactions/transfer")
    TransactionDto transfer(@RequestBody TransferRequest request);

    @GetMapping("/api/transactions/account/{accountId}")
    List<TransactionDto> getTransactionHistory(@PathVariable("accountId") Long accountId);

    @GetMapping("/api/transactions/{transactionId}")
    TransactionDto getTransactionById(@PathVariable("transactionId") Long transactionId);

}
