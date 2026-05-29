package com.bank.digital_bank_api.controller;

import com.bank.digital_bank_api.dto.TransactionResponse;
import com.bank.digital_bank_api.dto.TransferRequest;
import com.bank.digital_bank_api.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService service;

    @PostMapping
    public ResponseEntity<TransactionResponse> transfer(@RequestBody @Valid TransferRequest request) {
        TransactionResponse response = service.transfer(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<TransactionResponse> getTransactions(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }
}