package com.example.messenger.service.impl;

import com.example.messenger.model.Channel;
import com.example.messenger.model.dto.ChannelDto;
import com.example.messenger.repository.ChannelRepository;
import com.example.messenger.service.ChannelService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChannelServiceImpl implements ChannelService {

    private final ChannelRepository channelRepository;

    public ChannelServiceImpl(ChannelRepository channelRepository) {
        this.channelRepository = channelRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChannelDto> getAll() {
        return channelRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ChannelDto create(ChannelDto dto) {
        Channel channel = Channel.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .privateChannel(dto.isPrivateChannel())
                .build();
        return toDto(channelRepository.save(channel));
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ChannelDto update(Long id, ChannelDto dto) {
        Channel channel = channelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Channel not found"));
        channel.setName(dto.getName());
        channel.setDescription(dto.getDescription());
        channel.setPrivateChannel(dto.isPrivateChannel());
        return toDto(channelRepository.save(channel));
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) {
        channelRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Channel getByIdOrThrow(Long id) {
        return channelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Channel not found"));
    }

    private ChannelDto toDto(Channel channel) {
        ChannelDto dto = new ChannelDto();
        dto.setId(channel.getId());
        dto.setName(channel.getName());
        dto.setDescription(channel.getDescription());
        dto.setPrivateChannel(channel.isPrivateChannel());
        return dto;
    }
}
