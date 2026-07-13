package com.example.springboot.transaction_new;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;
    private final AccountService accountService;

    public AccountController(AccountRepository accountRepository, AccountService accountService) {
        this.accountRepository = accountRepository;
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @PostMapping
    public Account create(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    @PostMapping("/{id}/credit")
    public Account credit(@PathVariable String id, @RequestBody Map<String, Double> body) {
        return accountService.credit(id, body.get("amount"));
    }

    @PostMapping("/{id}/debit")
    public Account debit(@PathVariable String id, @RequestBody Map<String, Double> body) {
        return accountService.debit(id, body.get("amount"));
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody Map<String, Object> body) {
        String fromAccountId = (String) body.get("fromAccountId");
        String toAccountId = (String) body.get("toAccountId");
        Double amount = ((Number) body.get("amount")).doubleValue();
        accountService.transfer(fromAccountId, toAccountId, amount);
        return "Transfer successful";
    }
}