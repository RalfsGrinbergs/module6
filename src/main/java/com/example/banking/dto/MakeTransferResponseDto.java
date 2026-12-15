package com.example.banking.dto;

import com.example.banking.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MakeTransferResponseDto(
        UUID id,
        UUID accountId,
        TransactionType type,
        BigDecimal amount,
        LocalDateTime createdAt,
        String note
) {
}
