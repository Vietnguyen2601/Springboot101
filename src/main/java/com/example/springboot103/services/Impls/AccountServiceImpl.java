package com.example.springboot103.services.Impls;

import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.requests.UpdateAccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;
import com.example.springboot103.exceptions.AccountServiceException;
import com.example.springboot103.mappers.AccountMapper;
import com.example.springboot103.repositories.AccountRepository;
import com.example.springboot103.services.AccountService;
import com.example.springboot103.services.RedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;
    private final RedisService redisService;


    @Override
//    @Cacheable(key = "#id", value = "accounts") // accounts - key | accountresponse - value | luuw trữ trong cache
    public AccountResponse getAccountById(Long id) {
        log.info("getAccountById ahihihihi");
        var accountEntity = redisService.getValue("account", AccountResponse.class);
        if (Objects.nonNull(accountEntity)) {
            log.info("Return account from cache...");
            return accountEntity;
        }
        log.info("Return account from cache...");
        var account = accountRepository.findById(id).orElseThrow(
                () -> new AccountServiceException("C001", "Cannot find account with ID: " + id)
        );
        return accountMapper.mapToAccountModal(account); // Chuyển đổi AccountEntity sang AccountResponse
    }

    @Override
    public AccountResponse createAccount(AccountRequest account) {
        log.info("createAccount");
        var accountEntity = accountMapper.map(account); // Tạo AccountEntity từ AccountRequest
        String encodePassword = passwordEncoder.encode(account.getPassword()); // Mã hóa mật khẩu
        accountEntity.setPassword(encodePassword); // Gán mật khẩu đã mã hóa vào AccountEntity
        var account1 = accountRepository.save(accountEntity);
        var accountResponse = accountMapper.mapToAccountModal(account1);
        log.info("createAccount to cache");
        redisService.setValue("account", accountResponse); // Lưu vào Redis cache
        return accountResponse;
    }

    @Override
    public AccountResponse updateAccount(Long id, UpdateAccountRequest account) {
        log.info("updateAccount with ID: {}", id);
        var accountEntity = accountRepository.findById(id).orElseThrow(
                () -> new AccountServiceException("C001", "Cannot find account with ID: " + id)
        );

        // Cập nhật thông tin tài khoản từ AccountRequest
        accountEntity.setUsername(account.getUsername());
        accountEntity.setEmail(account.getEmail());

        //update roles
        if (account.getRoles() != null && !account.getRoles().isEmpty()) {
            accountEntity.setRoles(accountMapper.map(account.getRoles()));
        }

        // Lưu lại tài khoản đã cập nhật
        var updatedAccount = accountRepository.save(accountEntity);
        return accountMapper.mapToAccountModal(updatedAccount);
    }

    @Override
    public boolean deleteAccount(Long id) {
        log.info("deleteAccount with ID: {}", id);
        var accountEntity = accountRepository.findById(id).orElseThrow(
                () -> new AccountServiceException("C001", "Cannot find account with ID: " + id)
        );
        accountRepository.delete(accountEntity);
        // Kiểm tra xem tài khoản đã bị xóa hay chưa
        if (!accountRepository.existsById(id)) {
            log.info("Account with ID: {} has been deleted successfully", id);
            return true;
        } else {
            log.error("Failed to delete account with ID: {}", id);
            throw new AccountServiceException("C002", "Failed to delete account with ID: " + id);
        }
    }
}
