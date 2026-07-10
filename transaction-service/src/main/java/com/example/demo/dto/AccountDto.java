package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

    private Long accountId;
    private Long customerId;
    private String accountType;
    private Double balance;
    private String status;
    private String createdAt;

}