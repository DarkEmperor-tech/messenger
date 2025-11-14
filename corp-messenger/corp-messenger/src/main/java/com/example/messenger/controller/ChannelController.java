package com.example.messenger.controller;

import com.example.messenger.model.dto.ChannelDto;
import com.example.messenger.service.ChannelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {

    private final ChannelService channelService;

    public ChannelController(ChannelService channelService) {
        this.channelService = channelService;
    }

    @GetMapping
    public ResponseEntity<List<ChannelDto>> getAll() {
        return ResponseEntity.ok(channelService.getAll());
    }

    @PostMapping
    public ResponseEntity<ChannelDto> create(@RequestBody ChannelDto dto) {
        return ResponseEntity.ok(channelService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChannelDto> update(@PathVariable Long id, @RequestBody ChannelDto dto) {
        return ResponseEntity.ok(channelService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        channelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
