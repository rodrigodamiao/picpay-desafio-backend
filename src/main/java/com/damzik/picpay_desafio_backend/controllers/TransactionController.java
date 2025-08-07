package com.damzik.picpay_desafio_backend.controllers;

import com.damzik.picpay_desafio_backend.DTOs.request.TransactionRequest;
import com.damzik.picpay_desafio_backend.DTOs.response.TransactionResponse;
import com.damzik.picpay_desafio_backend.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // List transactions
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> listTransactions(){
        return ResponseEntity.ok(transactionService.listTransactions());
    }

    // Find transaction by id
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long id){
        return ResponseEntity.ok(transactionService.findTransactionById(id));
    }

    // Create transaction
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(@RequestBody TransactionRequest transactionRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.createTransaction(transactionRequest));
    }
}
