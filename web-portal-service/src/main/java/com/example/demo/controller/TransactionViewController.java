package com.example.demo.controller;

import com.example.demo.util.ErrorMessageExtractor;
import com.example.demo.client.TransactionClient;
import com.example.demo.dto.DepositWithdrawRequest;
import com.example.demo.dto.TransactionDto;
import com.example.demo.dto.TransferRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionViewController {

    private final TransactionClient transactionClient;

    @GetMapping("/deposit")
    public String depositForm(Model model) {
        model.addAttribute("request", new DepositWithdrawRequest());
        return "transactions/deposit";
    }

    @PostMapping("/deposit")
    public String deposit(@Valid @ModelAttribute("request") DepositWithdrawRequest request,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "transactions/deposit";
        }
        try {
            transactionClient.deposit(request);
            redirectAttributes.addFlashAttribute("successMessage", "Deposit successful");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
        }
        return "redirect:/transactions/deposit";
    }

    @GetMapping("/withdraw")
    public String withdrawForm(Model model) {
        model.addAttribute("request", new DepositWithdrawRequest());
        return "transactions/withdraw";
    }

    @PostMapping("/withdraw")
    public String withdraw(@Valid @ModelAttribute("request") DepositWithdrawRequest request,
                            BindingResult result,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "transactions/withdraw";
        }
        try {
            transactionClient.withdraw(request);
            redirectAttributes.addFlashAttribute("successMessage", "Withdrawal successful");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
        }
        return "redirect:/transactions/withdraw";
    }

    @GetMapping("/transfer")
    public String transferForm(Model model) {
        model.addAttribute("request", new TransferRequest());
        return "transactions/transfer";
    }

    @PostMapping("/transfer")
    public String transfer(@Valid @ModelAttribute("request") TransferRequest request,
                            BindingResult result,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "transactions/transfer";
        }
        try {
            transactionClient.transfer(request);
            redirectAttributes.addFlashAttribute("successMessage", "Transfer successful");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", ErrorMessageExtractor.extract(e));
        }
        return "redirect:/transactions/transfer";
    }

    @GetMapping("/history")
    public String history(@RequestParam(value = "accountId", required = false) Long accountId, Model model) {
        List<TransactionDto> transactions = Collections.emptyList();
        if (accountId != null) {
            try {
                transactions = transactionClient.getTransactionHistory(accountId);
            } catch (Exception e) {
                model.addAttribute("errorMessage", ErrorMessageExtractor.extract(e));
            }
        }
        model.addAttribute("accountId", accountId);
        model.addAttribute("transactions", transactions);
        return "transactions/history";
    }

}
