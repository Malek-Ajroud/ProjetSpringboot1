package com.hiddenspots.service;

import com.hiddenspots.model.Message;
import com.hiddenspots.model.Role;
import com.hiddenspots.model.User;
import com.hiddenspots.repository.MessageRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserService userService;

    public MessageService(MessageRepository messageRepository, UserService userService) {
        this.messageRepository = messageRepository;
        this.userService = userService;
    }

    // RÈGLE MÉTIER : envoyerMessage(Long envoyeurId, Long destinataireId, String contenu)
    public Message envoyerMessage(Long envoyeurId, Long destinataireId, String contenu) {
        User envoyeur = userService.getById(envoyeurId);
        User destinataire = userService.getById(destinataireId);

        // 1. Vérifier que l'envoyeur a le role TOURISTE
        if (envoyeur.getRole() != Role.TOURISTE) {
            throw new IllegalStateException("Seuls les touristes peuvent initier un chat");
        }

        // 2. Vérifier que le destinataire a le role LOCAL
        if (destinataire.getRole() != Role.LOCAL) {
            throw new IllegalStateException("Les messages ne peuvent être envoyés qu'à des locaux");
        }

        // 3. Créer et sauvegarder le Message avec lu=false et dateEnvoi=now()
        Message message = new Message();
        message.setEnvoyeur(envoyeur);
        message.setDestinataire(destinataire);
        message.setContenu(contenu);
        message.setLu(false);
        message.setDateEnvoi(LocalDateTime.now());

        return messageRepository.save(message);
    }

    // RÈGLE MÉTIER : getConversation(Long userId1, Long userId2) : retourner tous les messages entre ces deux utilisateurs triés par dateEnvoi croissant
    public List<Message> getConversation(Long userId1, Long userId2) {
        User u1 = userService.getById(userId1);
        User u2 = userService.getById(userId2);
        return messageRepository.findConversation(u1, u2);
    }

    // RÈGLE MÉTIER : marquerLu(Long messageId) : passer lu=true
    public void marquerLu(Long messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message non trouvé"));
        message.setLu(true);
        messageRepository.save(message);
    }
}
