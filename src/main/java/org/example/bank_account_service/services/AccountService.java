package org.example.bank_account_service.services;

import org.example.bank_account_service.dtos.BankAccountRequestDTO;
import org.example.bank_account_service.dtos.BankAccountResponseDTO;

public interface AccountService {
    BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountRequestDTO);

}