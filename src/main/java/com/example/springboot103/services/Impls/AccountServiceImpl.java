package com.example.springboot103.services.Impls;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.entities.AccountEntity;
import com.example.springboot103.mappers.AccountMapper;
import com.example.springboot103.repositories.AccountRepository;
import com.example.springboot103.services.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public AccountEntity getAccountById(Long id) {
        log.info("getAccountById");
        var accountEntity = accountRepository.findById(id);
        return accountEntity.orElseGet(AccountEntity::new);
    }

    @Override
    public boolean createAccount(AccountRequest account) {
        log.info("createAccount");
        String encodePassword = passwordEncoder.encode(account.getPassword());
        var accountEntity = accountMapper.map(account);
        account.setPassword(encodePassword);
        return !ObjectUtils.isEmpty(accountRepository.save(accountEntity));
    }
}
