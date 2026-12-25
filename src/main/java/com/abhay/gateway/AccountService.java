package com.abhay.gateway;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(()-> new AccountNotFoundException(id));
    }
    public Account createAccount(String owner, String currency){
    Account account=new Account(owner,currency);
    return accountRepository.save(account);
    }

}
