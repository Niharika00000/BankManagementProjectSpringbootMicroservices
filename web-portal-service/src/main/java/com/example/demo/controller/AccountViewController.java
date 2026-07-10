package com.example.demo.controller;

import com.example.demo.util.ErrorMessageExtractor;
import com.example.demo.client.AccountClient;
import com.example.demo.dto.AccountDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountViewController {

    private final AccountClient accountClient;

    @GetMapping
    public String listAccounts(Model model) {
        model.addAttribute("accounts", accountClient.getAllAccounts());
        return "accounts/list";
    }

    @GetMapping("/new")
    public String newAccountForm(@RequestParam(value = "customerId", required = false) Long customerId,
                                  Model model) {
        AccountDto account = new AccountDto();
        if (customerId != null) {
            account.setCustomerId(customerId);
        }
        model.addAttribute("account", account);
        return "accounts/form";
    }

    @GetMapping("/edit/{accountId}")
    public String editAccountForm(@PathVariable Long accountId, Model model) {
        model.addAttribute("account", accountClient.getAccountById(accountId));
        return "accounts/form";
    }

    @PostMapping("/save")
    public String saveAccount(@Valid @ModelAttribute("account") AccountDto account,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "accounts/form";
        }
        boolean isNew = account.getAccountId() == null;
        try {
            if (isNew) {
                accountClient.createAccount(account);
                redirectAttributes.addFlashAttribute("successMessage", "Account opened successfully");
            } else {
                accountClient.updateAccount(account.getAccountId(), account);
                redirectAttributes.addFlashAttribute("successMessage", "Account updated successfully");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
            if (isNew) {
                return "redirect:/accounts/new?customerId=" + account.getCustomerId();
            }
            return "redirect:/accounts/edit/" + account.getAccountId();
        }
        return "redirect:/accounts";
    }

    @GetMapping("/close/{accountId}")
    public String closeAccount(@PathVariable Long accountId, RedirectAttributes redirectAttributes) {
        try {
            accountClient.closeAccount(accountId);
            redirectAttributes.addFlashAttribute("successMessage", "Account closed successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
        }
        return "redirect:/accounts";
    }

}
