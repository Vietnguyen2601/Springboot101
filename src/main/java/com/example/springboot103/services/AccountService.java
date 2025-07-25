package com.example.springboot103.services;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.requests.UpdateAccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;

public interface AccountService {

    AccountResponse getAccountById(Long id);

    AccountResponse createAccount(AccountRequest account);

    AccountResponse updateAccount(Long id, UpdateAccountRequest account); // Placeholder for actual implementation

    boolean deleteAccount(Long id); // Placeholder for actual implementation
}
