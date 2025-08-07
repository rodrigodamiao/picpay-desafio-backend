package com.damzik.picpay_desafio_backend.DTOs.response;

import com.damzik.picpay_desafio_backend.entities.Transaction;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class TransactionResponse {
    private Long id;
    private BigDecimal amount;
    private Long payerId;
    private Long payeeId;
    private LocalDateTime transactionDateTime;

    public TransactionResponse(Transaction transaction){
        this.id = transaction.getId();
        this.amount = transaction.getAmount();
        this.payerId = transaction.getPayer().getId();
        this.payeeId = transaction.getPayee().getId();
        this.transactionDateTime = transaction.getTransactionDateTime();
    }
}
