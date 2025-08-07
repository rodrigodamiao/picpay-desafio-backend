package com.damzik.picpay_desafio_backend.services;

import com.damzik.picpay_desafio_backend.DTOs.request.TransactionRequest;
import com.damzik.picpay_desafio_backend.DTOs.response.TransactionResponse;
import com.damzik.picpay_desafio_backend.entities.Transaction;
import com.damzik.picpay_desafio_backend.entities.User;
import com.damzik.picpay_desafio_backend.enums.UserType;
import com.damzik.picpay_desafio_backend.repositories.TransactionRepository;
import com.damzik.picpay_desafio_backend.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    // List transactions
    public List<TransactionResponse> listTransactions(){
        return transactionRepository.findAll().stream().map(TransactionResponse::new).collect(Collectors.toList());
    }

    // Find transaction by id
    public TransactionResponse findTransactionById(Long id){
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found."));
        return new TransactionResponse(transaction);
    }

    // Create Transaction
    public TransactionResponse createTransaction(TransactionRequest transactionRequest) throws Exception {
        User payer = userRepository.findById(transactionRequest.getPayerId()).orElseThrow(() -> new EntityNotFoundException("User not found."));
        User payee = userRepository.findById(transactionRequest.getPayeeId()).orElseThrow(() -> new EntityNotFoundException("User not found."));

        Transaction transaction = new Transaction();
        transaction.setAmount(transactionRequest.getAmount());
        transaction.setPayer(payer);
        transaction.setPayee(payee);
        transaction.setTransactionDateTime(LocalDateTime.now());

        validateTransaction(transaction);
        if(!authorizeTransaction()) throw new Exception("Transaction not authorized.");

        payer.setBalance(payer.getBalance().subtract(transaction.getAmount()));
        payee.setBalance(payee.getBalance().add(transaction.getAmount()));

        userRepository.save(payer);
        userRepository.save(payee);

        return new TransactionResponse(transactionRepository.save(transaction));
    }

    // Validate Transaction
    public void validateTransaction(Transaction transaction) throws Exception {
        if(transaction.getPayer().getUserType() == UserType.MERCHANT) throw new Exception("Merchants can only recieve transcations.");
        if(transaction.getPayer().getBalance().compareTo(transaction.getAmount()) < 0) throw new Exception("Balance is not enough to make this transaction.");
    }

    // Randomly authorize transaction test
    public boolean authorizeTransaction(){
        Random random = new Random();
        int randomNumber = random.nextInt(0,1);

        if(randomNumber == 0) return true;
        else return false;
    }
}
