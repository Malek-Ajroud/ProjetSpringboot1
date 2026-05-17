package com.hiddenspots.repository;

import com.hiddenspots.model.Message;
import com.hiddenspots.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("SELECT m FROM Message m WHERE (m.envoyeur = :u1 AND m.destinataire = :u2) OR (m.envoyeur = :u2 AND m.destinataire = :u1) ORDER BY m.dateEnvoi ASC")
    List<Message> findConversation(@Param("u1") User u1, @Param("u2") User u2);
}
