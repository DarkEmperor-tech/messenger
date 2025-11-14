package com.example.messenger.service;

import com.example.messenger.model.dto.ReactionDto;

public interface ReactionService {

    ReactionDto addReaction(Long messageId, String emoji);

    void removeReaction(Long messageId, String emoji);
}
