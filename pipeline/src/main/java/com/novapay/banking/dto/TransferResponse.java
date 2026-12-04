package com.novapay.banking.dto;

public record TransferResponse(
    String transactionId,
    String status,
    String message
) {}
