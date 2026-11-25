package com.example.note.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(NoteNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleNoteNotFound(NoteNotFoundException ex){
        Map<String,Object> response=Map.of(
                "timestand", LocalDateTime.now(),
                "status", HttpStatus.NOT_FOUND.value(),
                "error","Not Found",
                "messaage",ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(NoteAccessDeniedException.class)
    public ResponseEntity<Map<String,Object>> habdleNoteAccessDenied(NoteAccessDeniedException ex){
        Map<String,Object> response=Map.of(
                "timestand",LocalDateTime.now(),
                "status",HttpStatus.FORBIDDEN.value(),
                "error","Forbidden",
                "message",ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleGlobalHandler(Exception ex){
        Map<String,Object> response=Map.of(
                "timeStand",LocalDateTime.now(),
                "status",HttpStatus.INTERNAL_SERVER_ERROR,
                "error","Internel Server Error",
                "message","An excepted message error"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
