package com.example.BankingApp.Service;

import com.example.BankingApp.Dtos.AccountDto;
import com.example.BankingApp.Entity.Account;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, Double amount);

    AccountDto withdraw(Long id, Double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccountById(Long id);
}
