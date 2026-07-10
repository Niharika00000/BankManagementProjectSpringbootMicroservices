package com.example.demo.client;

import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.LoginRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "customer-service")
public interface CustomerClient {

    @PostMapping("/api/customers/login")
    CustomerDto login(@RequestBody LoginRequest loginRequest);

    @PostMapping("/api/customers")
    CustomerDto createCustomer(@RequestBody CustomerDto customer);

    @GetMapping("/api/customers/{customerId}")
    CustomerDto getCustomerById(@PathVariable("customerId") Long customerId);

    @GetMapping("/api/customers")
    List<CustomerDto> getAllCustomers();

    @PutMapping("/api/customers/{customerId}")
    CustomerDto updateCustomer(@PathVariable("customerId") Long customerId, @RequestBody CustomerDto customer);

    @DeleteMapping("/api/customers/{customerId}")
    String deleteCustomer(@PathVariable("customerId") Long customerId);

}
