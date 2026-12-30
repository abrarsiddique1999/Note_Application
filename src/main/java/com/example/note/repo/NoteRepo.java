package com.example.note.repo;

import com.example.note.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepo extends JpaRepository<Note,Long> {


    List<Note> findByOwnerUsername(String username);

    Optional<Note> findByIdAndOwnerUsername(
            Long id,
            String ownerUsername
    );
}
