package com.damzik.picpay_desafio_backend.controllers;

import com.damzik.picpay_desafio_backend.DTOs.request.UserRequest;
import com.damzik.picpay_desafio_backend.DTOs.response.UserResponse;
import com.damzik.picpay_desafio_backend.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // List users
    @GetMapping
    public ResponseEntity<List<UserResponse>> listUsers(){
        return ResponseEntity.ok().body(userService.listUsers());
    }
    // Find user by id
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId){
        return ResponseEntity.ok().body(userService.findUserById(userId));
    }

    // Create user
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userRequest));
    }

    // Delete user
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
