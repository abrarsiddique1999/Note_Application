package com.example.note.service.impl;

import com.example.note.entity.Note;
import com.example.note.exception.NoteNotFoundException;
import com.example.note.repo.NoteRepo;
import com.example.note.service.NoteService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepo noteRepo;

    public NoteServiceImpl(NoteRepo noteRepo) {
        this.noteRepo = noteRepo;
    }

    @Override
    public Note createNoteForUser(String username, String content) {

        Note note = new Note();

        note.setContent(content);
        note.setOwnerUsername(username);

        return noteRepo.save(note);
    }

    @Override
    public Note updateNoteForUser(
            Long noteId,
            String username,
            String content) {

        Note note = noteRepo
                .findByIdAndOwnerUsername(noteId, username)
                .orElseThrow(() ->
                        new NoteNotFoundException(
                                "Note not found with ID: " + noteId
                        )
                );

        note.setContent(content);

        return noteRepo.save(note);
    }

    @Override
    public void deleteNoteForUser(
            Long noteId,
            String username) {

        Note note = noteRepo
                .findByIdAndOwnerUsername(noteId, username)
                .orElseThrow(() ->
                        new NoteNotFoundException(
                                "Note not found with ID: " + noteId
                        )
                );

        noteRepo.delete(note);
    }

    @Override
    public List<Note> getAllNoteForUser(String username) {

        return noteRepo.findByOwnerUsername(username);
    }
}