package com.bank.digital_bank_api;

import com.bank.digital_bank_api.dto.CreateAccountRequest;
import com.bank.digital_bank_api.entity.Account;
import com.bank.digital_bank_api.exception.ResourceNotFoundException;
import com.bank.digital_bank_api.repository.AccountRepository;
import com.bank.digital_bank_api.service.AccountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository repository;

    @InjectMocks
    private AccountService service;

    @Test
    void shouldThrowExceptionWhenAccountDoesNotExist() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.findById(1L)
        );
    }

    @Test
    void shouldCreateAccountSuccessfully() {

        CreateAccountRequest request =
                new CreateAccountRequest(
                        "Rafael",
                        new BigDecimal("1000")
                );

        Account account = Account.builder()
                .id(1L)
                .name("Rafael")
                .balance(new BigDecimal("1000"))
                .build();

        when(repository.save(any(Account.class)))
                .thenReturn(account);

        Account result = service.create(request);

        assertNotNull(result);
        assertEquals("Rafael", result.getName());
        assertEquals(new BigDecimal("1000"), result.getBalance());

        verify(repository).save(any(Account.class));
    }

    @Test
    void shouldFindAccountById() {

        Account account = Account.builder()
                .id(1L)
                .name("Rafael")
                .balance(new BigDecimal("1000"))
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(account));

        Account result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
}