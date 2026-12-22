package com.example.note.service;

import com.example.note.dtos.UserDTO;
import com.example.note.entity.User;

import java.util.List;

public interface UserService {

    void updateUserRole(Long userId, String roleName);

    List<User> getAllUsers();

    UserDTO getUserById(Long id);
;
}
