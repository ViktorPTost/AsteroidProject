package dk.sdu.viktor.cbse.asteroid;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;

import java.util.Random;

public class AsteroidControlSystem implements IEntityProcessingService {

    private static final double SPEED = 0.8;
    private static final int MIN_ASTEROIDS = 3;
    private static final int RESPAWN_COOLDOWN = 180;

    private final Random rnd = new Random();
    private int ticksSinceLastSpawn = 0;

    @Override
    public void process(GameData gameData, World world) {

        for (Entity entity : world.getEntities(Asteroid.class)) {
            Asteroid asteroid = (Asteroid) entity;

            // Assign a random velocity
            if (asteroid.getVelocityX() == 0 && asteroid.getVelocityY() == 0) {
                double angle = rnd.nextDouble() * 360;
                asteroid.setVelocityX(Math.cos(Math.toRadians(angle)) * SPEED);
                asteroid.setVelocityY(Math.sin(Math.toRadians(angle)) * SPEED);
            }

            asteroid.setX(asteroid.getX() + asteroid.getVelocityX());
            asteroid.setY(asteroid.getY() + asteroid.getVelocityY());

            if (asteroid.getX() < 0)                          asteroid.setX(gameData.getDisplayWidth()  - 1);
            if (asteroid.getX() > gameData.getDisplayWidth())  asteroid.setX(1);
            if (asteroid.getY() < 0)                          asteroid.setY(gameData.getDisplayHeight() - 1);
            if (asteroid.getY() > gameData.getDisplayHeight()) asteroid.setY(1);
        }

        // Respawn asteroids when count is low
        ticksSinceLastSpawn++;
        if (world.getEntities(Asteroid.class).size() < MIN_ASTEROIDS
                && ticksSinceLastSpawn >= RESPAWN_COOLDOWN) {
            world.addEntity(spawnAtEdge(gameData));
            ticksSinceLastSpawn = 0;
        }
    }

    private Entity spawnAtEdge(GameData gameData) {
        Asteroid asteroid = new Asteroid();
        int size = rnd.nextInt(20) + 10;
        asteroid.setPolygonCoordinates(size, -size, -size, -size, -size, size, size, size);
        asteroid.setRadius(size);

        double angle = rnd.nextDouble() * 360;
        asteroid.setVelocityX(Math.cos(Math.toRadians(angle)) * SPEED);
        asteroid.setVelocityY(Math.sin(Math.toRadians(angle)) * SPEED);

        int edge = rnd.nextInt(4);
        switch (edge) {
            case 0 -> { asteroid.setX(0);                              asteroid.setY(rnd.nextDouble() * gameData.getDisplayHeight()); }
            case 1 -> { asteroid.setX(gameData.getDisplayWidth());     asteroid.setY(rnd.nextDouble() * gameData.getDisplayHeight()); }
            case 2 -> { asteroid.setX(rnd.nextDouble() * gameData.getDisplayWidth()); asteroid.setY(0); }
            case 3 -> { asteroid.setX(rnd.nextDouble() * gameData.getDisplayWidth()); asteroid.setY(gameData.getDisplayHeight()); }
        }
        return asteroid;
    }
}
