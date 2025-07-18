package com.example.springboot103.mappers;


import com.example.springboot103.dtos.requests.AccountRequest;
import com.example.springboot103.entities.AccountEntity;
import com.example.springboot103.entities.RoleEntity;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountEntity map(AccountRequest accountRequest);

    Set<RoleEntity> map(List<String> roleNames);

    default RoleEntity map(String roleName) {
        return RoleEntity.builder().name(roleName).build();
    }
}
