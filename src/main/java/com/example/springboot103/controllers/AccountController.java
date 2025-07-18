package com.example.springboot103.controllers;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.entities.AccountEntity;
import com.example.springboot103.services.AccountService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AccountController {
    private AccountService accountService;

    @GetMapping("/accountId/{id}")
    public ResponseEntity<AccountEntity> getAccountById(Long id) {
        AccountEntity account = accountService.getAccountById(id);
        return ResponseEntity.ok(account);
    }

    @PostMapping("/accounts")
    public ResponseEntity<Boolean> createAccount(@RequestBody AccountRequest account) {
        return ResponseEntity.ok(accountService.createAccount(account));
    }
}
