package org.example.bank_account_service.services;

import lombok.AllArgsConstructor;
import org.example.bank_account_service.dtos.BankAccountRequestDTO;
import org.example.bank_account_service.dtos.BankAccountResponseDTO;
import org.example.bank_account_service.entities.BankAccount;
import org.example.bank_account_service.mappers.AccountMapper;
import org.example.bank_account_service.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private BankAccountRepository bankAccountRepository;
    private AccountMapper accountMapper;
    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountRequestDTO) {
        BankAccount bankAccount = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(LocalDateTime.now())
                .type(bankAccountRequestDTO.getType())
                .balance(bankAccountRequestDTO.getBalance())
                .currency(bankAccountRequestDTO.getCurrency())
                .build();
        BankAccount newAccount = bankAccountRepository.save(bankAccount);

        return accountMapper.fromBankAccount(newAccount);
    }


}