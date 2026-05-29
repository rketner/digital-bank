package com.bank.digital_bank_api;

import com.bank.digital_bank_api.dto.TransactionResponse;
import com.bank.digital_bank_api.dto.TransferRequest;
import com.bank.digital_bank_api.entity.Account;
import com.bank.digital_bank_api.entity.Transaction;
import com.bank.digital_bank_api.exception.BusinessException;
import com.bank.digital_bank_api.exception.ResourceNotFoundException;
import com.bank.digital_bank_api.repository.AccountRepository;
import com.bank.digital_bank_api.repository.TransactionRepository;
import com.bank.digital_bank_api.service.TransferService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {
    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransferService transferService;

    @Test
    void shouldTransferMoneySuccessfully() {

        Account from = Account.builder()
                .id(1L)
                .name("Jose")
                .balance(new BigDecimal("1000"))
                .build();

        Account to = Account.builder()
                .id(2L)
                .name("Maria")
                .balance(new BigDecimal("500"))
                .build();

        Transaction transaction = Transaction.builder()
                .id(1L)
                .fromAccountId(1L)
                .toAccountId(2L)
                .amount(new BigDecimal("200"))
                .createdAt(LocalDateTime.now())
                .build();

        TransferRequest request = new TransferRequest(
                1L,
                2L,
                new BigDecimal("200")
        );

        when(accountRepository.findByIdForUpdate(1L))
                .thenReturn(Optional.of(from));

        when(accountRepository.findByIdForUpdate(2L))
                .thenReturn(Optional.of(to));

        when(transactionRepository.save(any(Transaction.class)))
                .thenReturn(transaction);

        TransactionResponse response =
                transferService.transfer(request);

        assertNotNull(response);

        assertEquals(
                new BigDecimal("800"),
                from.getBalance()
        );

        assertEquals(
                new BigDecimal("700"),
                to.getBalance()
        );

        verify(accountRepository, times(2))
                .save(any(Account.class));
    }

    @Test
    void shouldThrowExceptionWhenAccountNotFound() {

        TransferRequest request = new TransferRequest(
                1L,
                2L,
                new BigDecimal("100")
        );

        when(accountRepository.findByIdForUpdate(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> transferService.transfer(request)
        );
    }

    @Test
    void shouldThrowExceptionWhenDestinationAccountNotFound() {

        Account from = Account.builder()
                .id(1L)
                .balance(new BigDecimal("1000"))
                .build();

        TransferRequest request = new TransferRequest(
                1L,
                2L,
                new BigDecimal("100")
        );

        when(accountRepository.findByIdForUpdate(1L))
                .thenReturn(Optional.of(from));

        when(accountRepository.findByIdForUpdate(2L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> transferService.transfer(request)
        );
    }

    @Test
    void shouldNotAllowTransferToSameAccount() {

        TransferRequest request = new TransferRequest(
                1L,
                1L,
                new BigDecimal("100")
        );


        assertThrows(
                BusinessException.class,
                () -> transferService.transfer(request)
        );
    }

    @Test
    void shouldFindTransactionById() {

        Transaction transaction = Transaction.builder()
                .id(1L)
                .fromAccountId(1L)
                .toAccountId(2L)
                .amount(new BigDecimal("100"))
                .createdAt(LocalDateTime.now())
                .build();

        when(transactionRepository.findById(1L))
                .thenReturn(Optional.of(transaction));

        TransactionResponse response = transferService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.transactionId());
    }

    @Test
    void shouldThrowExceptionWhenTransactionDoesNotExist() {

        when(transactionRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> transferService.findById(1L)
        );
    }


}
