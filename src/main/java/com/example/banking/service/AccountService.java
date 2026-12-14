package com.example.banking.service;

import com.example.banking.dto.RequestAccountDTO;
import com.example.banking.dto.ResponseAccountDTO;
import com.example.banking.model.Account;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Service
public class AccountService {
    private final Map<UUID, Account> accounts = new HashMap<>();

    public ResponseAccountDTO createAccount(RequestAccountDTO accountToAdd) {
        Account accountToSave = new Account();
        accountToSave.setId(UUID.randomUUID());
        accountToSave.setIban(generateIban());
        accountToSave.setOwnerName(accountToAdd.ownerName());
        accountToSave.setBalance(BigDecimal.valueOf(100000));
        accounts.put(accountToSave.getId(), accountToSave);
        return toResponseAccountDTO(accountToSave);
    }

    public ResponseAccountDTO findById(UUID id) {
        Account account = accounts.get(id);
        return toResponseAccountDTO(account);
    }

    private ResponseAccountDTO toResponseAccountDTO(Account account) {
        return new ResponseAccountDTO(
                account.getId(),
                account.getIban(),
                account.getOwnerName(),
                account.getBalance()
        );
    }


    private String generateIban() {
        final Random random = new Random();
        long number = random.nextLong(1_000_000_000L, 10_000_000_000L);
        return "LV20DEMO" + number;
    }

    public Account getAccountById(UUID id) {
        return accounts.get(id);
    }

    public Account getAccountByIban(String iban) {
        return accounts.values().stream()
                .filter(a -> a.getIban().equals(iban))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
