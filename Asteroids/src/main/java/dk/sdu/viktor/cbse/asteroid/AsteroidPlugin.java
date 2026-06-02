package dk.sdu.viktor.cbse.asteroid;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

import java.util.Random;

public class AsteroidPlugin implements IGamePluginService {

    private static final int ASTEROID_COUNT = 5;

    private final Random rnd = new Random();

    @Override
    public void start(GameData gameData, World world) {
        for (int i = 0; i < ASTEROID_COUNT; i++) {
            world.addEntity(createAsteroid(gameData));
        }
    }

    @Override
    public void stop(GameData gameData, World world) {
        for (Entity e : world.getEntities(Asteroid.class)) {
            world.removeEntity(e);
        }
    }

    private Entity createAsteroid(GameData gameData) {
        Entity asteroid = new Asteroid();
        int size = rnd.nextInt(20) + 10;
        asteroid.setPolygonCoordinates(
                size,  -size,
                -size, -size,
                -size,  size,
                size,   size
        );
        asteroid.setX(rnd.nextDouble() * gameData.getDisplayWidth());
        asteroid.setY(rnd.nextDouble() * gameData.getDisplayHeight());
        asteroid.setRotation(0);
        asteroid.setRadius(size);
        return asteroid;
    }
}
