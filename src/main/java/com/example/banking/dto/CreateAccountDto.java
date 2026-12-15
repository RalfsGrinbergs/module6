package com.example.banking.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateAccountDto(
       @NotBlank String ownerName
){
}
