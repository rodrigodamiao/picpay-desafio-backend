package com.damzik.picpay_desafio_backend.DTOs.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@RequiredArgsConstructor
public class TransactionRequest {

    private BigDecimal amount;

    private Long payerId;

    private Long payeeId;
}
