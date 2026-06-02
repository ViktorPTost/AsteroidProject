package dk.sdu.viktor.cbse.common.scoring;

/**
 * Service Provider Interface for reporting score events.
 * Decouples game logic (e.g. collision) from the scoring infrastructure.
 */
public interface ScoringSPI {

    /**
     * Sends the given number of points to the scoring system.
     */
    void addScore(int points);
}
