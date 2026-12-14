package com.example.banking.controller;

import com.example.banking.dto.RequestTransactionDTO;
import com.example.banking.dto.ResponseTransactionDTO;
import com.example.banking.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<ResponseTransactionDTO> transfer(@Valid @RequestBody RequestTransactionDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transactionService.transferMoney(request));
    }
}
