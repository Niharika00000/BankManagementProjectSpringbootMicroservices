package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {

    private Long transactionId;
    private Long accountId;
    private Long targetAccountId;
    private String transactionType;
    private Double amount;
    private Double balanceAfterTransaction;
    private String transactionDate;
    private String description;

}
