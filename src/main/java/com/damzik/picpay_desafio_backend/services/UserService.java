package com.damzik.picpay_desafio_backend.services;

import com.damzik.picpay_desafio_backend.DTOs.request.UserRequest;
import com.damzik.picpay_desafio_backend.DTOs.response.UserResponse;
import com.damzik.picpay_desafio_backend.entities.User;
import com.damzik.picpay_desafio_backend.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
     // List users
    public List<UserResponse> listUsers(){
        return userRepository.findAll().stream().map(UserResponse::new).collect(Collectors.toList());
    }

    // Find user by id
    public UserResponse findUserById(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Entity not found."));

        return new UserResponse(user);
    }

    // Create user
    public UserResponse createUser(UserRequest userRequest){
        User user = new User();
        user.setName(userRequest.getName());
        user.setCpf(userRequest.getCpf());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setUserType(userRequest.getUserType());
        user.setBalance(userRequest.getBalance());

        return new UserResponse(userRepository.save(user));
    }

    // Delete user
    public void deleteUser(Long userId){
        userRepository.delete(userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Entity not found.")));
    }
}
