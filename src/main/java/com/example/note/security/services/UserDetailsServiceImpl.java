package com.example.note.security.services;

import com.example.note.entity.User;
import com.example.note.repo.UserRepo;
import com.example.note.security.UserDetailsImpl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepo userRepo;

    public UserDetailsServiceImpl(UserRepo userRepo){
        this.userRepo=userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUserName(username).
               orElseThrow(()-> new UsernameNotFoundException("User not found with Username: "+username));
        return UserDetailsImpl.build(user);
    }
}
