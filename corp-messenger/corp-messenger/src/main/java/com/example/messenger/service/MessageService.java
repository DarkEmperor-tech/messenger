package com.example.messenger.service;

import com.example.messenger.model.dto.MessageDto;

import java.util.List;

public interface MessageService {

    List<MessageDto> getChannelMessages(Long channelId);

    MessageDto sendMessage(Long channelId, String text);

    MessageDto editMessage(Long messageId, String text);

    void deleteMessage(Long messageId);
}
