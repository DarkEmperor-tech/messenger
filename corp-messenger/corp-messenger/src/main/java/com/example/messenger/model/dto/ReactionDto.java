package com.example.messenger.model.dto;

import lombok.Data;

@Data
public class ReactionDto {

    private Long id;
    private Long messageId;
    private String emoji;
    private String user;
}
