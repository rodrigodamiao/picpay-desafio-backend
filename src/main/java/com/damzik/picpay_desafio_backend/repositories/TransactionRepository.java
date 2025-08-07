package com.damzik.picpay_desafio_backend.repositories;

import com.damzik.picpay_desafio_backend.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
}
