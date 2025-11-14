package com.example.messenger.external;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TimeApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getUtcTime() {
        String url = "https://worldtimeapi.org/api/timezone/Etc/UTC";
        return restTemplate.getForObject(url, String.class);
    }
}
