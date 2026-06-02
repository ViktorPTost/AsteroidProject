package dk.sdu.viktor.cbse.common.asteroids;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.World;

/**
 * SPI for splitting an asteroid into smaller fragments.
 * Used by collision detection to delegate asteroid splitting
 * to the Asteroids module without coupling to its implementation.
 */
public interface IAsteroidSplitter {

    /**
     * Creates split fragments from the given asteroid and adds them to the world.
     * If the asteroid is too small to split, no fragments are created.
     */
    void createSplitAsteroid(Entity asteroid, World world);
}
