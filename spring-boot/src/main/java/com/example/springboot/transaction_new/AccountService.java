package com.example.springboot.transaction_new;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account credit(String accountId, Double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountId));
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Transactional
    public Account debit(String accountId, Double amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountId));
        if ((account.getBalance() < amount)) {
            throw new RuntimeException("Insufficient balance in account: " + accountId);
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    // debit + credit run in the same transaction: if credit fails after debit
    // already ran, @Transactional rolls both changes back together.
    @Transactional
    public void transfer(String fromAccountId, String toAccountId, Double amount) {
        debit(fromAccountId, amount);
        System.out.println("check_here");
        if (true) {
            throw new RuntimeException("something wrong");
        }
        credit(toAccountId, amount);
    }
}