package com.novapay.banking.service;

import com.novapay.banking.dto.AccountResponse;
import com.novapay.banking.dto.TransferRequest;
import com.novapay.banking.dto.TransferResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BankingService {

    private static class Account {
        private BigDecimal balance;

        Account(BigDecimal balance) {
            this.balance = balance;
        }
    }

    private final Map<String, Account> accounts =
            new ConcurrentHashMap<>();

    public BankingService() {
        accounts.put("1001", new Account(new BigDecimal("10000.00")));
        accounts.put("1002", new Account(new BigDecimal("5000.00")));
    }

    public AccountResponse getBalance(String accountId) {
        Account account = accounts.get(accountId);

        if (account == null) {
            throw new NoSuchElementException("Account not found");
        }

        return new AccountResponse(
                accountId,
                "INR",
                account.balance
        );
    }

    public synchronized TransferResponse transfer(TransferRequest request) {

        if (request.fromAccountId().equals(request.toAccountId())) {
            throw new IllegalArgumentException(
                    "Source and destination accounts must be different"
            );
        }

        if (request.amount() == null ||
                request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero"
            );
        }

        Account source = accounts.get(request.fromAccountId());
        Account destination = accounts.get(request.toAccountId());

        if (source == null || destination == null) {
            throw new NoSuchElementException("Account not found");
        }

        if (source.balance.compareTo(request.amount()) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        source.balance = source.balance.subtract(request.amount());
        destination.balance = destination.balance.add(request.amount());

        return new TransferResponse(
                UUID.randomUUID().toString(),
                "SUCCESS",
                "Transfer completed successfully"
        );
    }
}
