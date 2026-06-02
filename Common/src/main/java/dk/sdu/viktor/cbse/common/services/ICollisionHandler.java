package dk.sdu.viktor.cbse.common.services;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;

/**
 * SPI for handling collisions between specific entity types.
 * Discovered at runtime via ServiceLoader and called after all entity processing.
 * gameData and world must not be null when processCollisions is called.
 */
public interface ICollisionHandler {

    void processCollisions(GameData gameData, World world);

    /**
     * Circle-based collision check using squared distance.
     */
    default boolean collides(Entity a, Entity b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        double distSq = dx * dx + dy * dy;
        double radiiSum = a.getRadius() + b.getRadius();
        return distSq < radiiSum * radiiSum;
    }
}
