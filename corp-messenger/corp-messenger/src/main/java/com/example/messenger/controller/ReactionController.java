package com.example.messenger.controller;

import com.example.messenger.model.dto.ReactionDto;
import com.example.messenger.service.ReactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reactions")
public class ReactionController {

    private final ReactionService reactionService;

    public ReactionController(ReactionService reactionService) {
        this.reactionService = reactionService;
    }

    @PostMapping("/{messageId}")
    public ResponseEntity<ReactionDto> addReaction(@PathVariable Long messageId, @RequestParam String emoji) {
        return ResponseEntity.ok(reactionService.addReaction(messageId, emoji));
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<Void> removeReaction(@PathVariable Long messageId, @RequestParam String emoji) {
        reactionService.removeReaction(messageId, emoji);
        return ResponseEntity.noContent().build();
    }
}
