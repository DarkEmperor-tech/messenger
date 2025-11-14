package com.example.messenger.model.dto;

import lombok.Data;

@Data
public class ChannelDto {

    private Long id;
    private String name;
    private String description;
    private boolean privateChannel;
}
