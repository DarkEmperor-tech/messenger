package com.example.messenger.service.impl;

import com.example.messenger.model.Message;
import com.example.messenger.model.MessageReaction;
import com.example.messenger.model.User;
import com.example.messenger.model.dto.ReactionDto;
import com.example.messenger.repository.MessageReactionRepository;
import com.example.messenger.repository.MessageRepository;
import com.example.messenger.service.ReactionService;
import com.example.messenger.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReactionServiceImpl implements ReactionService {

    private final MessageRepository messageRepository;
    private final MessageReactionRepository reactionRepository;
    private final UserService userService;

    public ReactionServiceImpl(MessageRepository messageRepository, MessageReactionRepository reactionRepository, UserService userService) {
        this.messageRepository = messageRepository;
        this.reactionRepository = reactionRepository;
        this.userService = userService;
    }

    @Override
    @Transactional
    public ReactionDto addReaction(Long messageId, String emoji) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("Message not found"));
        User user = userService.getCurrentUser();

        var existing = reactionRepository.findByMessageAndUserAndEmoji(message, user, emoji);
        if (existing.isPresent()) {
            MessageReaction reaction = existing.get();
            reactionRepository.delete(reaction);
            ReactionDto dto = new ReactionDto();
            dto.setId(reaction.getId());
            dto.setMessageId(messageId);
            dto.setEmoji(emoji);
            dto.setUser(user.getUsername());
            return dto;
        }

        MessageReaction reaction = MessageReaction.builder()
                .message(message)
                .user(user)
                .emoji(emoji)
                .build();
        MessageReaction saved = reactionRepository.save(reaction);
        ReactionDto dto = new ReactionDto();
        dto.setId(saved.getId());
        dto.setMessageId(messageId);
        dto.setEmoji(saved.getEmoji());
        dto.setUser(user.getUsername());
        return dto;
    }

    @Override
    @Transactional
    public void removeReaction(Long messageId, String emoji) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("Message not found"));
        User user = userService.getCurrentUser();
        reactionRepository.findByMessageAndUserAndEmoji(message, user, emoji)
                .ifPresent(reactionRepository::delete);
    }
}
