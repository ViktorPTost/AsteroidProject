package dk.sdu.viktor.cbse.powerupsystem;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.powerup.PowerUp;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

import java.util.Random;

public class PowerUpPlugin implements IGamePluginService {

    private final Random rnd = new Random();

    @Override
    public void start(GameData gameData, World world) {
        Entity p = createPowerUp(gameData);
        world.addEntity(p);
        System.out.println(">>> PowerUp spawned at (" + p.getX() + ", " + p.getY() + ") radius=" + p.getRadius());
    }

    @Override
    public void stop(GameData gameData, World world) {
        for (Entity e : world.getEntities(PowerUp.class)) {
            world.removeEntity(e);
        }
    }

    static Entity createPowerUp(GameData gameData) {
        Random rnd = new Random();
        Entity powerUp = new PowerUp();
        //ca octagon
        double r = 14;
        powerUp.setPolygonCoordinates(
                r, 0,
                r * 0.7, r * 0.7,
                0, r,
                -r * 0.7, r * 0.7,
                -r, 0,
                -r * 0.7, -r * 0.7,
                0, -r,
                r * 0.7, -r * 0.7
        );
        powerUp.setX(50 + rnd.nextDouble() * (gameData.getDisplayWidth() - 100));
        powerUp.setY(50 + rnd.nextDouble() * (gameData.getDisplayHeight() - 100));
        powerUp.setRadius(14);
        powerUp.setStrokeColor("RED");
        powerUp.setFillColor("RED");
        return powerUp;
    }
}
