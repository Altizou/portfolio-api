package com.altizou.portfolio_api.controller;

import com.altizou.portfolio_api.model.Message;
import com.altizou.portfolio_api.repository.MessageRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = {"http://localhost:3000", "https://portfolio-altizou.vercel.app"})
public class MessageController {

    private final MessageRepository messageRepository;

    public MessageController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @PostMapping
    public ResponseEntity<Message> envoyerMessage(@Valid @RequestBody Message message) {
        Message saved = messageRepository.save(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<Iterable<Message>> listerMessages() {
        return ResponseEntity.ok(messageRepository.findAll());
    }
}