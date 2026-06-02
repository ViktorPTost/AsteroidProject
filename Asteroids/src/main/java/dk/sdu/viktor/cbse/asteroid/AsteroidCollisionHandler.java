package dk.sdu.viktor.cbse.asteroid;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.asteroids.IAsteroidSplitter;
import dk.sdu.viktor.cbse.common.bullet.Bullet;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.scoring.ScoringSPI;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class AsteroidCollisionHandler implements ICollisionHandler {

    private static final int ASTEROID_POINTS = 10;

    @Override
    public void processCollisions(GameData gameData, World world) {
        List<Entity> toRemove = new ArrayList<>();

        List<Entity> bullets = world.getEntities(Bullet.class);
        List<Entity> asteroids = world.getEntities(Asteroid.class);

        for (Entity bullet : bullets) {
            for (Entity asteroid : asteroids) {
                if (collides(bullet, asteroid)) {
                    toRemove.add(bullet);
                    toRemove.add(asteroid);
                    ServiceLoader.load(IAsteroidSplitter.class).stream()
                            .map(ServiceLoader.Provider::get).findFirst()
                            .ifPresent(spi -> spi.createSplitAsteroid(asteroid, world));
                    sendScore(ASTEROID_POINTS);
                }
            }
        }

        toRemove.forEach(world::removeEntity);
    }

    private void sendScore(int points) {
        ServiceLoader.load(ScoringSPI.class).stream()
                .map(ServiceLoader.Provider::get).findFirst()
                .ifPresent(spi -> spi.addScore(points));
    }
}
