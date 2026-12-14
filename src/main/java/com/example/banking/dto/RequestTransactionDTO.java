package com.example.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record RequestTransactionDTO(
        @NotNull UUID fromAccountId,
        @NotBlank String toAccountIban,
        @Positive @NotNull BigDecimal amount,
        String note
) {
}
