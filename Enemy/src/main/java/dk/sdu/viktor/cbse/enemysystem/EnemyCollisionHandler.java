package dk.sdu.viktor.cbse.enemysystem;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.bullet.Bullet;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.enemy.Enemy;
import dk.sdu.viktor.cbse.common.scoring.ScoringSPI;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class EnemyCollisionHandler implements ICollisionHandler {

    private static final int ENEMY_POINTS = 25;

    @Override
    public void processCollisions(GameData gameData, World world) {
        List<Entity> toRemove = new ArrayList<>();

        List<Entity> enemies = world.getEntities(Enemy.class);
        List<Entity> bullets = world.getEntities(Bullet.class);
        List<Entity> asteroids = world.getEntities(Asteroid.class);

        for (Entity enemy : enemies) {
            // Bullet vs Enemy
            for (Entity bullet : bullets) {
                if (bullet instanceof Bullet b && b.getOwnerID() != null
                        && b.getOwnerID().equals(enemy.getID())) {
                    continue;
                }
                if (collides(bullet, enemy)) {
                    toRemove.add(bullet);
                    enemy.setHealth(enemy.getHealth() - 1);
                    if (enemy.getHealth() <= 0) {
                        toRemove.add(enemy);
                        sendScore(ENEMY_POINTS);
                    }
                }
            }

            // Asteroid vs Enemy
            for (Entity asteroid : asteroids) {
                if (collides(asteroid, enemy)) {
                    toRemove.add(enemy);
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
