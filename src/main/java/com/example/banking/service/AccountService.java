package com.example.banking.service;

import com.example.banking.dto.CreateAccountDto;
import com.example.banking.dto.CreateAccountResponseDto;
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

    public CreateAccountResponseDto createAccount(CreateAccountDto accountToAdd) {
        Account accountToSave = new Account();

        accountToSave.setId(UUID.randomUUID());
        accountToSave.setIban(generateIban());
        accountToSave.setOwnerName(accountToAdd.ownerName());
        accountToSave.setBalance(BigDecimal.valueOf(100000));

        accounts.put(accountToSave.getId(), accountToSave);

        return toResponseAccountDTO(accountToSave);
    }

    public CreateAccountResponseDto findById(UUID id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return toResponseAccountDTO(account);
    }

    private CreateAccountResponseDto toResponseAccountDTO(Account account) {
        return new CreateAccountResponseDto(
                account.getId(),
                account.getIban(),
                account.getOwnerName(),
                account.getBalance()
        );
    }


    private String generateIban() {
        Random random = new Random();
        long number = random.nextLong(1_000_000_000L, 10_000_000_000L);
        return "LV20DEMO" + number;
    }

    public Account getAccountById(UUID id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        return account;
    }

    public Account getAccountByIban(String iban) {
        return accounts.values().stream()
                .filter(a -> a.getIban().equals(iban))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
