package com.example.note.exception;

public class NoteAccessDeniedException extends RuntimeException{

    public NoteAccessDeniedException(String message){
        super(message);
    }
}
