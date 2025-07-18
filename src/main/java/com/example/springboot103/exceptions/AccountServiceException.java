package com.example.springboot103.exceptions;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountServiceException extends RuntimeException {

    private String errorCode;
    private String errorMessage;
}
