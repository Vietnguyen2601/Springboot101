package com.example.springboot103.mappers;


import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.dtos.responses.AccountResponse;
import com.example.springboot103.entities.AccountEntity;
import com.example.springboot103.entities.RoleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountResponse mapToAccountModal(AccountEntity entity);

    List<AccountResponse> mapToAccount(List<AccountEntity> entities);

    @Mapping(target = "id", ignore = true)
    AccountEntity map(AccountRequest accountRequest);

    Set<RoleEntity> map(List<String> roleNames);

    default RoleEntity map(String roleName) {
        return RoleEntity.builder().name(roleName).build();
    }
}
