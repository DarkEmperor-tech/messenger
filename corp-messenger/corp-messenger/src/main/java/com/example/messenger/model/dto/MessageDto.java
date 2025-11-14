package com.example.messenger.model.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class MessageDto {

    private Long id;
    private Long channelId;
    private String author;
    private String text;
    private OffsetDateTime createdAt;
    private OffsetDateTime editedAt;
    private boolean deleted;
}
