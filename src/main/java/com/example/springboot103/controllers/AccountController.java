package com.example.springboot103.controllers;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;
import com.example.springboot103.services.AccountService;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/accountId/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long id) {
        AccountResponse account = accountService.getAccountById(id);
        return ResponseEntity.ok(account);
    }

    @PostMapping("/register")
    public ResponseEntity<Boolean> createAccount(@Valid @RequestBody AccountRequest account) {
        log.info("Creating account {}", account);
        return ResponseEntity.ok(accountService.createAccount(account));
    }


}
