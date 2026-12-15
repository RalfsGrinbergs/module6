package com.example.banking.service;

import com.example.banking.dto.MakeTransferDto;
import com.example.banking.dto.MakeTransferResponseDto;
import com.example.banking.enums.TransactionType;
import com.example.banking.model.Account;
import com.example.banking.model.Transaction;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public MakeTransferResponseDto transferMoney(MakeTransferDto request) {
        Account accountFrom = accountService.getAccountById(request.fromAccountId());
        Account accountTo = accountService.getAccountByIban(request.toAccountIban());

        if (accountFrom.getBalance().compareTo(request.amount()) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not enough money");
        }

        if(accountFrom.equals(accountTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "You can't send money to yourself");
        }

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

    public List<MakeTransferResponseDto> findByAccountId(UUID id) {
        return transactions.values().stream()
                .filter(t -> t.getAccount().getId().equals(id))
                .map(this::toResponseTransactionDTO)
                .toList();
    }

    private MakeTransferResponseDto toResponseTransactionDTO(Transaction transaction) {
        return new MakeTransferResponseDto(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getCreatedAt(),
                transaction.getNote()
        );
    }
}