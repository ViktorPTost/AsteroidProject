package dk.sdu.viktor.cbse.playersystem;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.bullet.Bullet;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.player.Player;
import dk.sdu.viktor.cbse.common.powerup.PowerUp;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;

import java.util.ArrayList;
import java.util.List;

public class PlayerCollisionHandler implements ICollisionHandler {

    @Override
    public void processCollisions(GameData gameData, World world) {
        List<Entity> toRemove = new ArrayList<>();

        List<Entity> players = world.getEntities(Player.class);
        List<Entity> bullets = world.getEntities(Bullet.class);
        List<Entity> asteroids = world.getEntities(Asteroid.class);
        List<Entity> powerUps = world.getEntities(PowerUp.class);

        for (Entity player : players) {
            // Bullet vs Player
            for (Entity bullet : bullets) {
                if (bullet instanceof Bullet b && b.getOwnerID() != null
                        && b.getOwnerID().equals(player.getID())) {
                    continue;
                }
                if (collides(bullet, player)) {
                    toRemove.add(bullet);
                    player.setHealth(player.getHealth() - 1);
                    if (player.getHealth() <= 0) {
                        toRemove.add(player);
                    }
                }
            }

            // Asteroid vs Player
            for (Entity asteroid : asteroids) {
                if (collides(asteroid, player)) {
                    toRemove.add(player);
                }
            }

            // PowerUp vs Player
            for (Entity powerUp : powerUps) {
                if (collides(powerUp, player)) {
                    toRemove.add(powerUp);
                    gameData.setProperty("tripleShotExpiry", System.currentTimeMillis() + 3000L);
                }
            }
        }

        toRemove.forEach(world::removeEntity);
    }
}
