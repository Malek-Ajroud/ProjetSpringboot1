package com.hiddenspots.controller;

import com.hiddenspots.model.Message;
import com.hiddenspots.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;

@Controller
public class ChatController {

    private final MessageService messageService;

    public ChatController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/chat/{destinataireId}")
    public String chatPage(@PathVariable Long destinataireId,
                           Model model,
                           Authentication auth) {
        model.addAttribute("destinataireId", destinataireId);
        model.addAttribute("currentUser", auth.getName());
        return "chat";
    }

    @MessageMapping("/chat.send")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage chatMessage) {
        return chatMessage;
    }

    // Classe interne pour les messages WebSocket
    public static class ChatMessage {
        private String contenu;
        private String expediteur;
        private Long destinataireId;

        public String getContenu() { return contenu; }
        public void setContenu(String contenu) { this.contenu = contenu; }
        public String getExpediteur() { return expediteur; }
        public void setExpediteur(String expediteur) { this.expediteur = expediteur; }
        public Long getDestinatireId() { return destinataireId; }
        public void setDestinatireId(Long destinataireId) { this.destinataireId = destinataireId; }
    }
}