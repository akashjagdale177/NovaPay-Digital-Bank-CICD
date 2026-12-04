package com.novapay.banking.dto;

import java.math.BigDecimal;

public record AccountResponse(
    String accountId,
    String currency,
    BigDecimal balance
) {}
