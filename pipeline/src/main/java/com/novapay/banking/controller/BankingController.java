package com.novapay.banking.controller;

import com.novapay.banking.dto.AccountResponse;
import com.novapay.banking.dto.TransferRequest;
import com.novapay.banking.dto.TransferResponse;
import com.novapay.banking.service.BankingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class BankingController {

    private final BankingService bankingService;

    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping("/accounts/{accountId}/balance")
    public AccountResponse getBalance(@PathVariable String accountId) {
        return bankingService.getBalance(accountId);
    }

    @PostMapping("/transfers")
    public TransferResponse transfer(
            @Valid @RequestBody TransferRequest request) {
        return bankingService.transfer(request);
    }
}
