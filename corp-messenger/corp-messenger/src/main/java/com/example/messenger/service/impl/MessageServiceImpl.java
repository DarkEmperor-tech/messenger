package com.example.messenger.service.impl;

import com.example.messenger.model.Channel;
import com.example.messenger.model.Message;
import com.example.messenger.model.User;
import com.example.messenger.model.dto.MessageDto;
import com.example.messenger.repository.MessageRepository;
import com.example.messenger.service.ChannelService;
import com.example.messenger.service.MessageService;
import com.example.messenger.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final ChannelService channelService;
    private final UserService userService;

    public MessageServiceImpl(MessageRepository messageRepository, ChannelService channelService, UserService userService) {
        this.messageRepository = messageRepository;
        this.channelService = channelService;
        this.userService = userService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageDto> getChannelMessages(Long channelId) {
        Channel channel = channelService.getByIdOrThrow(channelId);
        return messageRepository.findByChannelOrderByCreatedAtAsc(channel).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MessageDto sendMessage(Long channelId, String text) {
        Channel channel = channelService.getByIdOrThrow(channelId);
        User author = userService.getCurrentUser();
        Message message = Message.builder()
                .channel(channel)
                .author(author)
                .text(text)
                .createdAt(OffsetDateTime.now())
                .deleted(false)
                .build();
        return toDto(messageRepository.save(message));
    }

    @Override
    @Transactional
    public MessageDto editMessage(Long messageId, String text) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("Message not found"));
        message.setText(text);
        message.setEditedAt(OffsetDateTime.now());
        return toDto(messageRepository.save(message));
    }

    @Override
    @Transactional
    public void deleteMessage(Long messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("Message not found"));
        message.setDeleted(true);
        messageRepository.save(message);
    }

    private MessageDto toDto(Message message) {
        MessageDto dto = new MessageDto();
        dto.setId(message.getId());
        dto.setChannelId(message.getChannel().getId());
        dto.setAuthor(message.getAuthor().getUsername());
        dto.setText(message.isDeleted() ? "" : message.getText());
        dto.setCreatedAt(message.getCreatedAt());
        dto.setEditedAt(message.getEditedAt());
        dto.setDeleted(message.isDeleted());
        return dto;
    }
}
