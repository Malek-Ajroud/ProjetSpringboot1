package com.hiddenspots.controller;

import com.hiddenspots.service.MessageService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/")
    public ResponseEntity<?> envoyer(
            @RequestParam Long envoyeurId,
            @RequestParam Long destinataireId,
            @RequestParam String contenu) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(messageService.envoyerMessage(envoyeurId, destinataireId, contenu));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/conversation")
    public ResponseEntity<?> getConversation(@RequestParam Long userId1, @RequestParam Long userId2) {
        return ResponseEntity.ok(messageService.getConversation(userId1, userId2));
    }

    @PutMapping("/{id}/lu")
    public ResponseEntity<?> marquerLu(@PathVariable Long id) {
        try {
            messageService.marquerLu(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
