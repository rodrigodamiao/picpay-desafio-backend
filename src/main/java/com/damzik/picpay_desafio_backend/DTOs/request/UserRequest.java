package com.damzik.picpay_desafio_backend.DTOs.request;

import com.damzik.picpay_desafio_backend.enums.UserType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@RequiredArgsConstructor
public class UserRequest {

    private String name;

    private String cpf;

    private String email;

    private String password;

    private UserType userType;

    private BigDecimal balance;
}
