package com.example.messenger.service;

import com.example.messenger.model.Channel;
import com.example.messenger.model.dto.ChannelDto;

import java.util.List;

public interface ChannelService {

    List<ChannelDto> getAll();

    ChannelDto create(ChannelDto dto);

    ChannelDto update(Long id, ChannelDto dto);

    void delete(Long id);

    Channel getByIdOrThrow(Long id);
}
