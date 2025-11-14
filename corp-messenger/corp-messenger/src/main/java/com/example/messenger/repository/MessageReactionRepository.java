package com.example.messenger.repository;

import com.example.messenger.model.Message;
import com.example.messenger.model.MessageReaction;
import com.example.messenger.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MessageReactionRepository extends JpaRepository<MessageReaction, Long> {

    Optional<MessageReaction> findByMessageAndUserAndEmoji(Message message, User user, String emoji);
}
