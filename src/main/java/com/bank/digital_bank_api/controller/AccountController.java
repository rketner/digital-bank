package com.bank.digital_bank_api.controller;

import com.bank.digital_bank_api.dto.CreateAccountRequest;
import com.bank.digital_bank_api.entity.Account;
import com.bank.digital_bank_api.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Account create(@RequestBody @Valid CreateAccountRequest request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public Account findById(@PathVariable Long id) {
        return service.findById(id);
    }
}
