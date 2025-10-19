package org.example.bank_account_service.web;


import lombok.AllArgsConstructor;
import org.example.bank_account_service.entities.BankAccount;
import org.example.bank_account_service.repositories.BankAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class AccountRestController {
    private BankAccountRepository bankAccountRepository;

    @GetMapping("/bankAccounts")
    public List<BankAccount> getAccounts() {
        return bankAccountRepository.findAll();
    }

    @GetMapping("/bankAccounts/{id}")
    public BankAccount getAccount(@PathVariable("id") String id) {
        return bankAccountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));
    }

    @PostMapping("/bankAccounts")
    public BankAccount save(@RequestBody BankAccount bankAccount) {
        return bankAccountRepository.save(bankAccount);
    }

    @PutMapping("/bankAccounts/{id}")
    public BankAccount updateAccount(@PathVariable String id, @RequestBody BankAccount bankAccount) {
        BankAccount bankAccount2 = bankAccountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));
        if(bankAccount.getBalance() != null) bankAccount2.setBalance(bankAccount.getBalance());
        if(bankAccount.getCreatedAt() != null) bankAccount2.setCreatedAt(bankAccount.getCreatedAt());
        if(bankAccount.getType() != null) bankAccount2.setType(bankAccount.getType());
        if(bankAccount.getCurrency() != null) bankAccount2.setCurrency(bankAccount.getCurrency());
        return bankAccountRepository.save(bankAccount2);
    }

    @DeleteMapping("/bankAccounts/{id}")
    public void deleteAccount(@PathVariable String id) {
        bankAccountRepository.deleteById(id);
    }
}
