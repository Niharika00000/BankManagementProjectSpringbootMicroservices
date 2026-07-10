/*
 * package com.example.demo.service;
 * 
 * 
 * import com.example.demo.entity.Customer; import
 * com.example.demo.exception.InvalidCredentialsException; import
 * com.example.demo.exception.ResourceNotFoundException; import
 * com.example.demo.repository.CustomerRepository; import
 * lombok.RequiredArgsConstructor; import
 * org.springframework.security.crypto.password.PasswordEncoder; import
 * org.springframework.stereotype.Service;
 * 
 * import java.util.List;
 * 
 * @Service
 * 
 * @RequiredArgsConstructor public class CustomerServiceImpl implements
 * CustomerService {
 * 
 * private final CustomerRepository customerRepository; private final
 * PasswordEncoder passwordEncoder;
 * 
 * @Override public Customer createCustomer(Customer customer) { if
 * (customerRepository.existsByEmail(customer.getEmail())) { throw new
 * IllegalArgumentException("Customer with this email already exists"); } if
 * (customerRepository.existsByIdentityNumber(customer.getIdentityNumber())) {
 * throw new
 * IllegalArgumentException("Customer with this identity number already exists"
 * ); } if (customer.getPassword() != null && !customer.getPassword().isBlank())
 * { customer.setPassword(passwordEncoder.encode(customer.getPassword())); }
 * return customerRepository.save(customer); }
 * 
 * @Override public Customer getCustomerById(Long customerId) { return
 * customerRepository.findById(customerId) .orElseThrow(() -> new
 * ResourceNotFoundException("Customer not found with id: " + customerId)); }
 * 
 * @Override public List<Customer> getAllCustomers() { return
 * customerRepository.findAll(); }
 * 
 * @Override public Customer updateCustomer(Long customerId, Customer
 * customerDetails) { Customer existingCustomer = getCustomerById(customerId);
 * 
 * existingCustomer.setName(customerDetails.getName());
 * existingCustomer.setPhoneNumber(customerDetails.getPhoneNumber());
 * existingCustomer.setAddress(customerDetails.getAddress());
 * existingCustomer.setCity(customerDetails.getCity());
 * existingCustomer.setAge(customerDetails.getAge());
 * 
 * return customerRepository.save(existingCustomer); }
 * 
 * @Override public void deleteCustomer(Long customerId) { Customer customer =
 * getCustomerById(customerId); customerRepository.delete(customer); }
 * 
 * @Override public Customer login(String email, String rawPassword) { Customer
 * customer = customerRepository.findByEmail(email) .orElseThrow(() -> new
 * InvalidCredentialsException("Invalid email or password"));
 * 
 * if (customer.getPassword() == null || customer.getPassword().isBlank() ||
 * !passwordEncoder.matches(rawPassword, customer.getPassword())) { throw new
 * InvalidCredentialsException("Invalid email or password"); }
 * 
 * return customer; }
 * 
 * }
 */

package com.example.demo.service;

import com.example.demo.entity.Customer;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Customer createCustomer(Customer customer) {

        System.out.println("=====================================");
        System.out.println("CREATE CUSTOMER METHOD CALLED");
        System.out.println("Name               : " + customer.getName());
        System.out.println("Email              : " + customer.getEmail());
        System.out.println("Phone              : " + customer.getPhoneNumber());
        System.out.println("Address            : " + customer.getAddress());
        System.out.println("City               : " + customer.getCity());
        System.out.println("Identity Number    : " + customer.getIdentityNumber());
        System.out.println("Age                : " + customer.getAge());
        System.out.println("Password Received  : " + customer.getPassword());
        System.out.println("=====================================");

        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new IllegalArgumentException("Customer with this email already exists");
        }

        if (customerRepository.existsByIdentityNumber(customer.getIdentityNumber())) {
            throw new IllegalArgumentException("Customer with this identity number already exists");
        }

        if (customer.getPassword() != null && !customer.getPassword().isBlank()) {

            System.out.println("Encoding password...");

            customer.setPassword(passwordEncoder.encode(customer.getPassword()));

            System.out.println("Encoded Password : " + customer.getPassword());

        } else {

            System.out.println("Password is NULL or EMPTY");

        }

        Customer savedCustomer = customerRepository.save(customer);

        System.out.println("Customer Saved Successfully!");
        System.out.println("Saved Customer ID : " + savedCustomer.getCustomerId());
        System.out.println("Saved Password    : " + savedCustomer.getPassword());

        return savedCustomer;
    }

    @Override
    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id: " + customerId));
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Long customerId, Customer customerDetails) {

        Customer existingCustomer = getCustomerById(customerId);

        existingCustomer.setName(customerDetails.getName());
        existingCustomer.setPhoneNumber(customerDetails.getPhoneNumber());
        existingCustomer.setAddress(customerDetails.getAddress());
        existingCustomer.setCity(customerDetails.getCity());
        existingCustomer.setAge(customerDetails.getAge());

        return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Long customerId) {

        Customer customer = getCustomerById(customerId);

        customerRepository.delete(customer);
    }

    @Override
    public Customer login(String email, String rawPassword) {

        System.out.println("=====================================");
        System.out.println("LOGIN METHOD CALLED");
        System.out.println("Email           : " + email);
        System.out.println("Entered Password: " + rawPassword);

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid email or password"));

        System.out.println("Password From DB : " + customer.getPassword());

        boolean matched = passwordEncoder.matches(rawPassword, customer.getPassword());

        System.out.println("Password Matched : " + matched);
        System.out.println("=====================================");

        if (customer.getPassword() == null
                || customer.getPassword().isBlank()
                || !matched) {

            throw new InvalidCredentialsException("Invalid email or password");
        }

        return customer;
    }
}