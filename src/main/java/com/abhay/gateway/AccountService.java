package com.abhay.gateway;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
private final AccountRepository accountRepository;
    private final LedgerEntryRepository ledgerEntryRepository;

    public AccountService(AccountRepository accountRepository, LedgerEntryRepository ledgerEntryRepository) {
        this.accountRepository = accountRepository;
        this.ledgerEntryRepository=ledgerEntryRepository;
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
    public BalanceResponse getBalance(Long accountId) {
        Account account = getAccount(accountId);                        // throws AccountNotFoundException if missing
        long balance = ledgerEntryRepository.getAccountBalance(accountId);
        return new BalanceResponse(account.getId(), account.getCurrency(), balance);
    }
}
