/*
 * package com.example.demo.controller;
 * 
 * 
 * 
 * import com.example.demo.dto.LoginRequest; import
 * com.example.demo.entity.Customer; import
 * com.example.demo.service.CustomerService; import jakarta.validation.Valid;
 * import lombok.RequiredArgsConstructor; import
 * org.springframework.http.HttpStatus; import
 * org.springframework.http.ResponseEntity; import
 * org.springframework.web.bind.annotation.*;
 * 
 * import java.util.List;
 * 
 * @RestController
 * 
 * @RequestMapping("/api/customers")
 * 
 * @RequiredArgsConstructor public class CustomerController {
 * 
 * private final CustomerService customerService;
 * 
 * @PostMapping public ResponseEntity<Customer>
 * createCustomer(@Valid @RequestBody Customer customer) { Customer
 * savedCustomer = customerService.createCustomer(customer); return new
 * ResponseEntity<>(savedCustomer, HttpStatus.CREATED); }
 * 
 * @GetMapping("/{customerId}") public ResponseEntity<Customer>
 * getCustomerById(@PathVariable Long customerId) { return
 * ResponseEntity.ok(customerService.getCustomerById(customerId)); }
 * 
 * @GetMapping public ResponseEntity<List<Customer>> getAllCustomers() { return
 * ResponseEntity.ok(customerService.getAllCustomers()); }
 * 
 * @PutMapping("/{customerId}") public ResponseEntity<Customer>
 * updateCustomer(@PathVariable Long customerId,
 * 
 * @Valid @RequestBody Customer customer) { return
 * ResponseEntity.ok(customerService.updateCustomer(customerId, customer)); }
 * 
 * @DeleteMapping("/{customerId}") public ResponseEntity<String>
 * deleteCustomer(@PathVariable Long customerId) {
 * customerService.deleteCustomer(customerId); return
 * ResponseEntity.ok("Customer deleted successfully with id: " + customerId); }
 * 
 * @PostMapping("/login") public ResponseEntity<Customer>
 * login(@Valid @RequestBody LoginRequest loginRequest) { Customer customer =
 * customerService.login(loginRequest.getEmail(), loginRequest.getPassword());
 * return ResponseEntity.ok(customer); }
 * 
 * }
 */





package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {

        System.out.println("========== CUSTOMER REQUEST ==========");
        System.out.println("Name     : " + customer.getName());
        System.out.println("Email    : " + customer.getEmail());
        System.out.println("Password : " + customer.getPassword());

        Customer savedCustomer = customerService.createCustomer(customer);

        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long customerId,
            @Valid @RequestBody Customer customer) {

        return ResponseEntity.ok(customerService.updateCustomer(customerId, customer));
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long customerId) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.ok("Customer deleted successfully with id: " + customerId);
    }

    @PostMapping("/login")
    public ResponseEntity<Customer> login(@Valid @RequestBody LoginRequest loginRequest) {
        Customer customer = customerService.login(
                loginRequest.getEmail(),
                loginRequest.getPassword());

        return ResponseEntity.ok(customer);
    }
}