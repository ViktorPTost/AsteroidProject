package dk.sdu.viktor.cbse.asteroid;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.asteroids.IAsteroidSplitter;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.World;

import java.util.Random;

public class AsteroidSplitterImpl implements IAsteroidSplitter {

    private static final float MIN_ASTEROID_RADIUS = 8f;
    private final Random rnd = new Random();

    @Override
    public void createSplitAsteroid(Entity asteroid, World world) {
        float newRadius = asteroid.getRadius() / 2f;
        if (newRadius < MIN_ASTEROID_RADIUS) {
            return; // too small, destroy it
        }
        for (int i = 0; i < 2; i++) {
            Entity fragment = new Asteroid();
            fragment.setRadius(newRadius);
            fragment.setPolygonCoordinates(
                    newRadius, -newRadius,
                    -newRadius, -newRadius,
                    -newRadius, newRadius,
                    newRadius, newRadius
            );
            fragment.setX(asteroid.getX() + (rnd.nextDouble() * 20 - 10));
            fragment.setY(asteroid.getY() + (rnd.nextDouble() * 20 - 10));
            fragment.setRotation(0);
            world.addEntity(fragment);
        }
    }
}
