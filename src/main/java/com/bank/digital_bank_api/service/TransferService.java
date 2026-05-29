package com.bank.digital_bank_api.service;

import com.bank.digital_bank_api.dto.TransactionResponse;
import com.bank.digital_bank_api.dto.TransferRequest;
import com.bank.digital_bank_api.entity.Account;
import com.bank.digital_bank_api.entity.Transaction;
import com.bank.digital_bank_api.exception.BusinessException;
import com.bank.digital_bank_api.exception.ResourceNotFoundException;
import com.bank.digital_bank_api.repository.AccountRepository;
import com.bank.digital_bank_api.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public TransactionResponse transfer(TransferRequest request) {

        validateTransfer(request);

        Account from = findSourceAccount(request.fromAccountId());
        Account to = findDestinationAccount(request.toAccountId());

        validateBalance(from, request.amount());

        updateBalances(from, to, request.amount());

        Transaction transaction = createTransaction(from, to, request.amount());

        return mapToResponse(transaction);
    }

    private TransactionResponse mapToResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getFromAccountId(),
                transaction.getToAccountId(),
                transaction.getAmount(),
                transaction.getCreatedAt()
        );
    }

    private Transaction createTransaction(Account from, Account to, BigDecimal amount) {
        Transaction transaction = Transaction.builder()
                .fromAccountId(from.getId())
                .toAccountId(to.getId())
                .amount(amount)
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    private void updateBalances(Account from, Account to, BigDecimal amount) {
        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
        accountRepository.save(from);
        accountRepository.save(to);
    }

    private void validateTransfer(TransferRequest request) {
        if (request.fromAccountId().equals(request.toAccountId())) {
            throw new BusinessException(
                    "Transfer between same accounts is not allowed"
            );
        }
    }

    private Account findSourceAccount(Long accountId) {
        return accountRepository.findByIdForUpdate(accountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Source account not found")
                );
    }

    private Account findDestinationAccount(Long accountId) {
        return accountRepository.findByIdForUpdate(accountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Destination account not found")
                );
    }

    private void validateBalance(Account account, BigDecimal amount) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new BusinessException("Insufficient balance");
        }
    }

    public TransactionResponse findById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found")
                );

        return mapToResponse(transaction);
    }

}
