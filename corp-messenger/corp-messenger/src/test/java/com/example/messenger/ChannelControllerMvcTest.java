package com.example.messenger;

import com.example.messenger.controller.ChannelController;
import com.example.messenger.model.dto.ChannelDto;
import com.example.messenger.service.ChannelService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ChannelController.class)
class ChannelControllerMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChannelService channelService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    void getAllShouldReturnChannels() throws Exception {
        ChannelDto dto = new ChannelDto();
        dto.setId(1L);
        dto.setName("general");
        dto.setDescription("General channel");
        dto.setPrivateChannel(false);
        when(channelService.getAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/channels").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("general"));
    }
}
