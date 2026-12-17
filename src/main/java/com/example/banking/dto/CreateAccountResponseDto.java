package com.example.banking.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateAccountResponseDto(
        UUID id,
        String iban,
        String ownerName,
        BigDecimal balance
) {
}
