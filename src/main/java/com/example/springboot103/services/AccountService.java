package com.example.springboot103.services;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.entities.AccountEntity;

public interface AccountService {

    AccountEntity getAccountById(Long id);

    boolean createAccount(AccountRequest account);
}
