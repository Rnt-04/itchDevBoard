package com.itchdevboard.itchDevBoard.services;

import org.springframework.stereotype.Service;
import com.itchdevboard.itchDevBoard.entity.Game;

import java.util.List;

@Service
public class AnalyticsService
{

    private final ItchioService itchioService;

    public AnalyticsService(ItchioService itchioService) {
        this.itchioService = itchioService;
    }

    public String getAnalyticsSummary()
    {
        List<Game> games = itchioService.fetchMyGames().getGames();

        if (games == null || games.isEmpty()) {
            return "No games found for analytics";
        }

        int totalViews = games.stream().mapToInt(Game::getViews_count).sum();
        int totalDownloads = games.stream().mapToInt(Game::getDownloads_count).sum();

        Game topGame = games.stream()
                .max((g1, g2) -> Integer.compare(g1.getViews_count(), g2.getViews_count()))
                .orElse(games.getFirst());

        return "You have "+games.size()+" games.<br>"+
                "Total views: " + totalViews+ "<br>" +
                "Total downloads: " + totalDownloads+"<br>"+
                "Most popular game: "+topGame.getTitle()+" ("+topGame.getViews_count()+" views)";
    }
}
