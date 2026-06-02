package dk.sdu.viktor.cbse.scoringclient;

import dk.sdu.viktor.cbse.common.scoring.ScoringSPI;
import org.springframework.web.client.RestTemplate;

/**
 * Scoring SPI implementation that forwards score events to the
 * ScoringSystem microservice over REST.
 */
public class ScoringClient implements ScoringSPI {

    private static final String SCORING_URL = "http://localhost:8080/score?point=";
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void addScore(int points) {
        try {
            restTemplate.getForObject(SCORING_URL + points, Long.class);
        } catch (Exception ignored) {
            // Microservice may not be running but the game continues anyway
        }
    }
}
