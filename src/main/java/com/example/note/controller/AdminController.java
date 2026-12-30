package com.example.note.controller;

import com.example.note.dtos.UserDTO;
import com.example.note.entity.User;
import com.example.note.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    // Get all users
    @GetMapping("/getusers")
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(
                userService.getAllUsers(),
                HttpStatus.OK
        );
    }

    // Update user role
    @PutMapping("/update-role")
    public ResponseEntity<String> updateRole(
            @RequestParam Long userId,
            @RequestParam String roleName) {

        userService.updateUserRole(userId, roleName);

        return ResponseEntity.ok("User updated successfully");
    }

    // Get user by ID
    @GetMapping("/user/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {

        return new ResponseEntity<>(
                userService.getUserById(id),
                HttpStatus.OK
        );
    }
}