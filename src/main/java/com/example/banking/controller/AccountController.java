package com.example.banking.controller;

import com.example.banking.dto.CreateAccountDto;
import com.example.banking.dto.CreateAccountResponseDto;
import com.example.banking.dto.MakeTransferResponseDto;
import com.example.banking.service.AccountService;
import com.example.banking.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<CreateAccountResponseDto> createAccount(@Valid @RequestBody CreateAccountDto account) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(account));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateAccountResponseDto> findById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(accountService.findById(id));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<MakeTransferResponseDto>> listTransactions(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(transactionService.findByAccountId(id));
    }
}
