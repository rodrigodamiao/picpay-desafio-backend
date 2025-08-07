package com.damzik.picpay_desafio_backend.DTOs.response;

import com.damzik.picpay_desafio_backend.entities.User;
import com.damzik.picpay_desafio_backend.enums.UserType;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String cpf;
    private String email;
    private UserType userType;
    private BigDecimal balance;

    public UserResponse(User user){
        this.id = user.getId();
        this.name = user.getName();
        this.cpf = user.getCpf();
        this.email = user.getEmail();
        this.userType = user.getUserType();
        this.balance = user.getBalance();
    }
}
