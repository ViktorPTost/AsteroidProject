package dk.sdu.viktor.cbse.powerupsystem;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.powerup.PowerUp;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;

public class PowerUpProcessor implements IEntityProcessingService {

    private static final int RESPAWN_COOLDOWN = 600;
    private static final double DRIFT_SPEED = 0.3;

    private int ticksSinceLastSpawn = 0;

    @Override
    public void process(GameData gameData, World world) {
        double centerX = gameData.getDisplayWidth() / 2.0;
        double centerY = gameData.getDisplayHeight() / 2.0;

        for (Entity powerUp : world.getEntities(PowerUp.class)) {
            // Slowly drift toward the center of the screen
            double dx = centerX - powerUp.getX();
            double dy = centerY - powerUp.getY();
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist > 5) {
                powerUp.setX(powerUp.getX() + (dx / dist) * DRIFT_SPEED);
                powerUp.setY(powerUp.getY() + (dy / dist) * DRIFT_SPEED);
            }
        }

        // Respawn a powerup if the map has none
        if (world.getEntities(PowerUp.class).isEmpty()) {
            ticksSinceLastSpawn++;
            if (ticksSinceLastSpawn >= RESPAWN_COOLDOWN) {
                world.addEntity(PowerUpPlugin.createPowerUp(gameData));
                ticksSinceLastSpawn = 0;
            }
        } else {
            ticksSinceLastSpawn = 0;
        }

        long expiry = gameData.getProperty("tripleShotExpiry", 0L);
        long remaining = expiry - System.currentTimeMillis();
        if (remaining > 0) {
            int seconds = (int) Math.ceil(remaining / 1000.0);
            gameData.setStatusText("TRIPLE SHOT: " + seconds + "s");
        } else {
            gameData.setStatusText("");
        }
    }
}
