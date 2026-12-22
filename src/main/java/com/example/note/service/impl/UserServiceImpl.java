package com.example.note.service.impl;

import com.example.note.dtos.UserDTO;
import com.example.note.entity.AppRole;
import com.example.note.entity.Role;
import com.example.note.entity.User;
import com.example.note.repo.RoleRepo;
import com.example.note.repo.UserRepo;
import com.example.note.service.UserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    private final RoleRepo roleRepo;

    public UserServiceImpl(UserRepo userRepo,RoleRepo roleRepo) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
    }

    @Override
    public void updateUserRole(Long userId, String roleName) {
        User user=userRepo.findById(userId).orElseThrow(()->
                new UsernameNotFoundException("Username not found"));

        AppRole appRole=AppRole.valueOf(roleName);

        Role role =roleRepo.findByRoleName(appRole).orElseThrow(()->
                new RuntimeException("Role not Found"));

        user.setRole(role);
        userRepo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user=userRepo.findById(id).orElseThrow(()->
                new UsernameNotFoundException("Username not found")
                );
        return convertUserToUserDTO(user);
    }

    private UserDTO convertUserToUserDTO(User user) {
       return new UserDTO(
                user.getUserId(),
                user.getUserName(),
                user.getEmail(),
                user.isAccountNonLocked(),
                user.isAccountNonExpired(),
                user.isCredentialsNonExpired(),
                user.isEnabled(),
                user.getCredentialsExpiryDate(),
                user.getAccountExpiryDate(),
                user.getTwoFactorSecret(),
                user.isTwoFactorEnabled(),
                user.getSignUpMethod(),
                user.getRole(),
                user.getCreatedDate(),
                user.getUpdatedDate()
        );
    }

}
