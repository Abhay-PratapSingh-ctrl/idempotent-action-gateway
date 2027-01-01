package com.abhay.gateway;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class AccountController {

    private final  AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @GetMapping("/accounts")
    public List<Account> getAccounts(){ //• List<Entity>: Automatically serializes all database rows into a JSON array via Jackson.
        return accountService.getAccounts();
    }
    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {
        //Account account = new Account(request.owner(), request.currency());
        Account saved = accountService.createAccount(request.owner(), request.currency());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/accounts/{id}")
    public Account getAccount(@PathVariable Long id){
        return accountService.getAccount(id);
    }

    @GetMapping("/accounts/{id}/balance")
    public BalanceResponse getBalance(@PathVariable Long id) {
    return accountService.getBalance(id);
    }
}
