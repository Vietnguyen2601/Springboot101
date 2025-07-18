package com.example.springboot103.dtos.responses;

import com.example.springboot103.entities.RoleEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class AccountResponse {

    private long id;

    private String username;

    private String email;

    private List<RoleEntity> roles;
}
