package com.example.demo.service;



import com.example.demo.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(Customer customer);

    Customer getCustomerById(Long customerId);

    List<Customer> getAllCustomers();

    Customer updateCustomer(Long customerId, Customer customer);

    void deleteCustomer(Long customerId);

    Customer login(String email, String rawPassword);

}