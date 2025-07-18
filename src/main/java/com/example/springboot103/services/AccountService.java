package com.example.springboot103.services;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;

public interface AccountService {

    AccountResponse getAccountById(Long id);

    boolean createAccount(AccountRequest account);


}
