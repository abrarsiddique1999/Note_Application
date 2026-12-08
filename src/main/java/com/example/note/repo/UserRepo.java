package com.example.note.repo;

import com.example.note.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {

    Optional<User> findByUserName(String username);


    boolean existsByUserName(String userName);
}
