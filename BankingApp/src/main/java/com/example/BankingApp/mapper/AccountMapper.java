package com.example.BankingApp.mapper;

import com.example.BankingApp.Dtos.AccountDto;
import com.example.BankingApp.Entity.Account;

public class AccountMapper {

    //converted the AccountDto to AccountJpaEntity.
    public static Account maptoAccount(AccountDto accountDto) {
        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()
        );

        return account;
    }

    //Entity to Dto conversion
    public static AccountDto maptoAccountDto(Account account) {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
