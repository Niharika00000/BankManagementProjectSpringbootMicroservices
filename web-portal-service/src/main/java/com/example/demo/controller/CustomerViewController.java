package com.example.demo.controller;

import com.example.demo.util.ErrorMessageExtractor;
import com.example.demo.client.CustomerClient;
import com.example.demo.dto.CustomerDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerViewController {

    private final CustomerClient customerClient;

    @GetMapping
    public String listCustomers(Model model) {
        model.addAttribute("customers", customerClient.getAllCustomers());
        return "customers/list";
    }

    @GetMapping("/new")
    public String newCustomerForm(Model model) {
        model.addAttribute("customer", new CustomerDto());
        return "customers/form";
    }

    @GetMapping("/edit/{customerId}")
    public String editCustomerForm(@PathVariable Long customerId, Model model) {
        model.addAttribute("customer", customerClient.getCustomerById(customerId));
        return "customers/form";
    }

    @PostMapping("/save")
    public String saveCustomer(@Valid @ModelAttribute("customer") CustomerDto customer,
                                BindingResult result,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "customers/form";
        }
        boolean isNew = customer.getCustomerId() == null;
        try {
            if (isNew) {
                customerClient.createCustomer(customer);
                redirectAttributes.addFlashAttribute("successMessage", "Customer created successfully");
            } else {
                customerClient.updateCustomer(customer.getCustomerId(), customer);
                redirectAttributes.addFlashAttribute("successMessage", "Customer updated successfully");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
            if (isNew) {
                return "redirect:/customers/new";
            }
            return "redirect:/customers/edit/" + customer.getCustomerId();
        }
        return "redirect:/customers";
    }

    @GetMapping("/delete/{customerId}")
    public String deleteCustomer(@PathVariable Long customerId, RedirectAttributes redirectAttributes) {
        try {
            customerClient.deleteCustomer(customerId);
            redirectAttributes.addFlashAttribute("successMessage", "Customer deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
        }
        return "redirect:/customers";
    }

}
