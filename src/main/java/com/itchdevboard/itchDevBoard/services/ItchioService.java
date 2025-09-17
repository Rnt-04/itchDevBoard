package com.itchdevboard.itchDevBoard.services;

import com.itchdevboard.itchDevBoard.entity.GamesResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ItchioService {

    @Value("${itchio.api.key}")
    private String apiKey;

    public GamesResponse fetchMyGames() {
        String url = "https://itch.io/api/1/" + apiKey + "/my-games";
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, GamesResponse.class);
    }
}
