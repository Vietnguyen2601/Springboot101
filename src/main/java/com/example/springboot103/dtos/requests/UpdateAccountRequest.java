package com.example.springboot103.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UpdateAccountRequest {

    private String username;

    private String email;

    private List<String> roles;
}
