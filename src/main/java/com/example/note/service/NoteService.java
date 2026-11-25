package com.example.note.service;

import com.example.note.entity.Note;

import java.util.List;

public interface NoteService {

    Note createNoteForUser(String username,String content);

    Note updateNoteForUser(Long noteId,String username,String content);

    void deleteNotForUser(Long noteId,String username);

    List<Note> getAllNoteForUser(String username);
}
