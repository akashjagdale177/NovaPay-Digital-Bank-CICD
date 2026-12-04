package com.novapay.banking.service;

import com.novapay.banking.dto.TransferRequest;
import com.novapay.banking.dto.TransferResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BankingServiceTest {

    private BankingService bankingService;

    @BeforeEach
    void setUp() {
        bankingService = new BankingService();
    }

    @Test
    void shouldReturnInitialAccountBalance() {
        var response = bankingService.getBalance("1001");

        assertEquals("1001", response.accountId());
        assertEquals("INR", response.currency());
        assertEquals(new BigDecimal("10000.00"), response.balance());
    }

    @Test
    void shouldCompleteValidTransfer() {
        TransferRequest request = new TransferRequest(
                "1001",
                "1002",
                new BigDecimal("1000.00")
        );

        TransferResponse response = bankingService.transfer(request);

        assertEquals("SUCCESS", response.status());
        assertEquals(
                new BigDecimal("9000.00"),
                bankingService.getBalance("1001").balance()
        );
        assertEquals(
                new BigDecimal("6000.00"),
                bankingService.getBalance("1002").balance()
        );
    }

    @Test
    void shouldRejectInsufficientBalance() {
        TransferRequest request = new TransferRequest(
                "1001",
                "1002",
                new BigDecimal("50000.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> bankingService.transfer(request)
        );
    }

    @Test
    void shouldRejectTransferToSameAccount() {
        TransferRequest request = new TransferRequest(
                "1001",
                "1001",
                new BigDecimal("100.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> bankingService.transfer(request)
        );
    }

    @Test
    void shouldRejectUnknownAccount() {
        assertThrows(
                NoSuchElementException.class,
                () -> bankingService.getBalance("9999")
        );
    }

    @Test
    void shouldRejectZeroAmount() {
        TransferRequest request = new TransferRequest(
                "1001",
                "1002",
                BigDecimal.ZERO
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> bankingService.transfer(request)
        );
    }
}
