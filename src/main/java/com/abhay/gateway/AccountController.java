package com.abhay.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AccountController {

    private final  AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    @GetMapping("/accounts")
    public List<Account> getAccounts(){ //• List<Entity>: Automatically serializes all database rows into a JSON array via Jackson.
        return accountRepository.findAll();
    }

}
