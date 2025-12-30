package org.example.bank_account_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.bank_account_service.enums.AccountType;

import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BankAccountResponseDTO {
    private String id;
    private LocalDateTime createdAt;
    private Double balance;
    private String currency;
    private AccountType type;
}