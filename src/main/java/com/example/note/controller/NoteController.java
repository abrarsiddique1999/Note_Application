package com.example.note.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class NoteController {
    @GetMapping("/hello")
    public String sayHello(){
        return" HELLO ALL";
    }
    @GetMapping("/hi")
    public String sayHi(){
        return "Hi To All";
    }

    @GetMapping("/contact")
    public String contact(){
        return "This is for permission all";
    }
}
