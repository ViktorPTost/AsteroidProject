package dk.sdu.viktor.cbse.bulletsystem;

import dk.sdu.viktor.cbse.common.bullet.Bullet;
import dk.sdu.viktor.cbse.common.bullet.BulletSPI;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;

public class BulletControlSystem implements IEntityProcessingService, BulletSPI {

    @Override
    public void process(GameData gameData, World world) {
        for (Entity bullet : world.getEntities(Bullet.class)) {
            double changeX = Math.cos(Math.toRadians(bullet.getRotation()));
            double changeY = Math.sin(Math.toRadians(bullet.getRotation()));
            bullet.setX(bullet.getX() + changeX * 3);
            bullet.setY(bullet.getY() + changeY * 3);
        }
    }

    @Override
    public Entity createBullet(Entity shooter, GameData gameData) {
        return createBullet(shooter, gameData, shooter.getRotation());
    }

    @Override
    public Entity createBullet(Entity shooter, GameData gameData, double rotation) {
        Bullet bullet = new Bullet();
        bullet.setOwnerID(shooter.getID());
        bullet.setPolygonCoordinates(1, -1, 1, 1, -1, 1, -1, -1);
        double changeX = Math.cos(Math.toRadians(rotation));
        double changeY = Math.sin(Math.toRadians(rotation));
        bullet.setX(shooter.getX() + changeX * 10);
        bullet.setY(shooter.getY() + changeY * 10);
        bullet.setRotation(rotation);
        bullet.setRadius(1);
        return bullet;
    }
}
