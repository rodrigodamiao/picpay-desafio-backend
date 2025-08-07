package com.damzik.picpay_desafio_backend.repositories;

import com.damzik.picpay_desafio_backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
