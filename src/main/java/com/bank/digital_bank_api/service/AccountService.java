package com.bank.digital_bank_api.service;

import com.bank.digital_bank_api.dto.CreateAccountRequest;
import com.bank.digital_bank_api.entity.Account;
import com.bank.digital_bank_api.exception.ResourceNotFoundException;
import com.bank.digital_bank_api.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;

    public Account create(CreateAccountRequest request) {

        Account account = Account.builder()
                .name(request.name())
                .balance(request.initialBalance())
                .build();

        return repository.save(account);
    }

    public Account findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    }
}