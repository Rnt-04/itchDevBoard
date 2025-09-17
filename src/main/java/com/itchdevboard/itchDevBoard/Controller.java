package com.itchdevboard.itchDevBoard;

import com.itchdevboard.itchDevBoard.entity.Game;
import com.itchdevboard.itchDevBoard.services.ItchioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.itchdevboard.itchDevBoard.services.AnalyticsService;

import java.util.List;

@RestController
public class Controller {

    private final AnalyticsService analyticsService;
    private final ItchioService itchioService;

    public Controller(AnalyticsService analyticsService, ItchioService itchioService) {
        this.analyticsService=analyticsService;
        this.itchioService=itchioService;
    }

    @GetMapping ("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping ("/analytics")
    public String analytics(){
        return analyticsService.getAnalyticsSummary();
    }

    @GetMapping("/mygames")
    public List<Game> myGames() {
        return itchioService.fetchMyGames().getGames();
    }

}
