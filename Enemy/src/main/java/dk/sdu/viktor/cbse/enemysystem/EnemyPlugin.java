package dk.sdu.viktor.cbse.enemysystem;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.enemy.Enemy;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

import java.util.Random;

public class EnemyPlugin implements IGamePluginService {

    private static final int ENEMY_COUNT = 3;

    private final Random random = new Random();

    @Override
    public void start(GameData gameData, World world) {
        for (int i = 0; i < ENEMY_COUNT; i++) {
            world.addEntity(createEnemy(gameData));
        }
    }

    private Entity createEnemy(GameData gameData) {
        Entity enemy = new Enemy();
        enemy.setPolygonCoordinates(-5, -5, 10, 0, -5, 5);
        enemy.setX(random.nextDouble() * gameData.getDisplayWidth());
        enemy.setY(random.nextDouble() * gameData.getDisplayHeight());
        enemy.setRotation(random.nextDouble() * 360);
        enemy.setRadius(8);
        enemy.setHealth(2);
        return enemy;
    }

    @Override
    public void stop(GameData gameData, World world) {
        for (Entity e : world.getEntities(Enemy.class)) {
            world.removeEntity(e);
        }
    }
}
