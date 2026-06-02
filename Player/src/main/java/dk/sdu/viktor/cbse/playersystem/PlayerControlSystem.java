package dk.sdu.viktor.cbse.playersystem;

import dk.sdu.viktor.cbse.common.bullet.BulletSPI;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.GameKeys;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.player.Player;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;

import java.util.Collection;
import java.util.ServiceLoader;

import static java.util.stream.Collectors.toList;

public class PlayerControlSystem implements IEntityProcessingService {

    private static final double SPREAD_ANGLE = 30;

    @Override
    public void process(GameData gameData, World world) {
        long tripleShotExpiry = gameData.getProperty("tripleShotExpiry", 0L);
        boolean tripleShot = System.currentTimeMillis() < tripleShotExpiry;

        for (Entity player : world.getEntities(Player.class)) {
            if (gameData.getKeys().isDown(GameKeys.LEFT)) {
                player.setRotation(player.getRotation() - 4);
            }
            if (gameData.getKeys().isDown(GameKeys.RIGHT)) {
                player.setRotation(player.getRotation() + 4);
            }
            if (gameData.getKeys().isDown(GameKeys.UP)) {
                double changeX = Math.cos(Math.toRadians(player.getRotation()));
                double changeY = Math.sin(Math.toRadians(player.getRotation()));
                player.setX(player.getX() + changeX);
                player.setY(player.getY() + changeY);
            }
            if (gameData.getKeys().isPressed(GameKeys.SPACE)) {
                getBulletSPIs().stream().findFirst().ifPresent(spi -> {
                    if (tripleShot) {
                        double baseRotation = player.getRotation();
                        world.addEntity(spi.createBullet(player, gameData, baseRotation - SPREAD_ANGLE));
                        world.addEntity(spi.createBullet(player, gameData, baseRotation));
                        world.addEntity(spi.createBullet(player, gameData, baseRotation + SPREAD_ANGLE));
                    } else {
                        world.addEntity(spi.createBullet(player, gameData));
                    }
                });
            }

            if (player.getX() < 0) {
                player.setX(1);
            }
            if (player.getX() > gameData.getDisplayWidth()) {
                player.setX(gameData.getDisplayWidth() - 1);
            }
            if (player.getY() < 0) {
                player.setY(1);
            }
            if (player.getY() > gameData.getDisplayHeight()) {
                player.setY(gameData.getDisplayHeight() - 1);
            }
        }
    }

    private Collection<? extends BulletSPI> getBulletSPIs() {
        return ServiceLoader.load(BulletSPI.class).stream()
                .map(ServiceLoader.Provider::get)
                .collect(toList());
    }
}
