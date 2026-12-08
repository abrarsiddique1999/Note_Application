package com.example.note.repo;

import com.example.note.entity.AppRole;
import com.example.note.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role,Long> {
    Optional<Role> findByRoleName(AppRole appRole);


    boolean existsByUserName(String userName);
}
