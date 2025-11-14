package com.example.messenger.controller;

import com.example.messenger.model.dto.MessageDto;
import com.example.messenger.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/channel/{channelId}")
    public ResponseEntity<List<MessageDto>> getChannelMessages(@PathVariable Long channelId) {
        return ResponseEntity.ok(messageService.getChannelMessages(channelId));
    }

    @PostMapping("/channel/{channelId}")
    public ResponseEntity<MessageDto> sendMessage(@PathVariable Long channelId, @RequestBody String text) {
        return ResponseEntity.ok(messageService.sendMessage(channelId, text));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageDto> editMessage(@PathVariable Long id, @RequestBody String text) {
        return ResponseEntity.ok(messageService.editMessage(id, text));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}
