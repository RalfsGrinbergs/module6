package com.example.banking.service;

import com.example.banking.dto.RequestTransactionDTO;
import com.example.banking.dto.ResponseTransactionDTO;
import com.example.banking.enums.TransactionType;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TransactionService {
    private final AccountService accountService;

    private final Map<UUID, Transaction> transactions = new HashMap<>();

    public ResponseTransactionDTO transferMoney(RequestTransactionDTO request) {
        Account accountFrom = accountService.getAccountById(request.fromAccountId());
        Account accountTo = accountService.getAccountByIban(request.toAccountIban());

        accountFrom.setBalance(accountFrom.getBalance().subtract(request.amount()));
        accountTo.setBalance(accountTo.getBalance().add(request.amount()));

        Transaction transaction = new Transaction(
                UUID.randomUUID(),
                accountFrom,
                TransactionType.TRANSFER,
                request.amount(),
                LocalDateTime.now(),
                request.note());

        transactions.put(transaction.getId(), transaction);
        return toResponseTransactionDTO(transaction);
    }

    public List<ResponseTransactionDTO> findByAccountId(UUID id) {
        return transactions.values().stream()
                .filter(t -> t.getAccount().getId().equals(id))
                .map(this::toResponseTransactionDTO)
                .toList();
    }

    private ResponseTransactionDTO toResponseTransactionDTO(Transaction transaction) {
        return new ResponseTransactionDTO(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getCreatedAt(),
                transaction.getNote()
        );
    }
}