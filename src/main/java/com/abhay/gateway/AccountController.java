package com.abhay.gateway;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {
        Account account = new Account(request.owner(), request.currency());
        Account saved = accountRepository.save(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

}
