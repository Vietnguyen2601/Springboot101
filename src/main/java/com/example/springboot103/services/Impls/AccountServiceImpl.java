package com.example.springboot103.services.Impls;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;
import com.example.springboot103.exceptions.AccountServiceException;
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
    public AccountResponse getAccountById(Long id) {
        log.info("getAccountById");
        var accountEntity = accountRepository.findById(id).orElseThrow(
                () -> new AccountServiceException("C001", "Cannot find account with ID: " + id)
        );
        return accountMapper.mapToAccountModal(accountEntity);
    }

    @Override
    public boolean createAccount(AccountRequest account) {
//        log.info("createAccount");
//        String encodePassword = passwordEncoder.encode(account.getPassword());
//        var accountEntity = accountMapper.map(account);
//        account.setPassword(encodePassword);
//        return !ObjectUtils.isEmpty(accountRepository.save(accountEntity));
        log.info("createAccount");
        var accountEntity = accountMapper.map(account); // Tạo AccountEntity từ AccountRequest
        String encodePassword = passwordEncoder.encode(account.getPassword()); // Mã hóa mật khẩu
        accountEntity.setPassword(encodePassword); // Gán mật khẩu đã mã hóa vào AccountEntity
        return !ObjectUtils.isEmpty(accountRepository.save(accountEntity));
    }
}
