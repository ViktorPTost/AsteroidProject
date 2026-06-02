package dk.sdu.viktor.cbse.enemysystem;

import dk.sdu.viktor.cbse.common.bullet.BulletSPI;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.enemy.Enemy;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;

import java.util.Collection;
import java.util.Random;
import java.util.ServiceLoader;

import static java.util.stream.Collectors.toList;

public class EnemyControlSystem implements IEntityProcessingService {

    private static final double SPEED = 2.0;
    private static final int DIRECTION_CHANGE_INTERVAL = 60;
    private static final int SHOOT_INTERVAL = 90;
    private static final int MIN_ENEMIES = 2;
    private static final int RESPAWN_COOLDOWN = 300; // ticks between respawn checks

    private final Random random = new Random();
    private int tickCount = 0;
    private int ticksSinceLastSpawn = 0;

    @Override
    public void process(GameData gameData, World world) {
        tickCount++;

        for (Entity enemy : world.getEntities(Enemy.class)) {

            if (tickCount % DIRECTION_CHANGE_INTERVAL == 0) {
                double newRotation = enemy.getRotation() + (random.nextDouble() * 90 - 45);
                enemy.setRotation(newRotation);
            }

            double changeX = Math.cos(Math.toRadians(enemy.getRotation()));
            double changeY = Math.sin(Math.toRadians(enemy.getRotation()));
            enemy.setX(enemy.getX() + changeX * SPEED);
            enemy.setY(enemy.getY() + changeY * SPEED);

            if (enemy.getX() < 0)                           enemy.setX(gameData.getDisplayWidth() - 1);
            if (enemy.getX() > gameData.getDisplayWidth())   enemy.setX(1);
            if (enemy.getY() < 0)                           enemy.setY(gameData.getDisplayHeight() - 1);
            if (enemy.getY() > gameData.getDisplayHeight())  enemy.setY(1);

            if (tickCount % SHOOT_INTERVAL == 0) {
                getBulletSPIs().stream().findFirst().ifPresent(
                        spi -> world.addEntity(spi.createBullet(enemy, gameData))
                );
            }
        }

        // Respawn enemies when count is low
        ticksSinceLastSpawn++;
        if (world.getEntities(Enemy.class).size() < MIN_ENEMIES
                && ticksSinceLastSpawn >= RESPAWN_COOLDOWN) {
            world.addEntity(spawnEnemy(gameData));
            ticksSinceLastSpawn = 0;
        }
    }

    private Entity spawnEnemy(GameData gameData) {
        Entity enemy = new Enemy();
        enemy.setPolygonCoordinates(-5, -5, 10, 0, -5, 5);
        // Spawn at a random edge
        int edge = random.nextInt(4);
        switch (edge) {
            case 0 -> { enemy.setX(0);                              enemy.setY(random.nextDouble() * gameData.getDisplayHeight()); }
            case 1 -> { enemy.setX(gameData.getDisplayWidth());     enemy.setY(random.nextDouble() * gameData.getDisplayHeight()); }
            case 2 -> { enemy.setX(random.nextDouble() * gameData.getDisplayWidth()); enemy.setY(0); }
            case 3 -> { enemy.setX(random.nextDouble() * gameData.getDisplayWidth()); enemy.setY(gameData.getDisplayHeight()); }
        }
        enemy.setRotation(random.nextDouble() * 360);
        enemy.setRadius(8);
        enemy.setHealth(2);
        return enemy;
    }

    private Collection<? extends BulletSPI> getBulletSPIs() {
        return ServiceLoader.load(BulletSPI.class).stream()
                .map(ServiceLoader.Provider::get)
                .collect(toList());
    }
}
