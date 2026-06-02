package dk.sdu.viktor.cbse.bulletsystem;

import dk.sdu.viktor.cbse.common.bullet.Bullet;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BulletCreationTest {

    private BulletControlSystem bulletSystem;
    private GameData gameData;
    private Entity shooter;

    @Before
    public void setUp() {
        bulletSystem = new BulletControlSystem();
        gameData = new GameData();
        shooter = new Entity();
        shooter.setX(400);
        shooter.setY(400);
        shooter.setRotation(0);
        shooter.setRadius(8);
    }

    @Test
    public void bulletOwnerID_shouldMatchShooter() {
        Entity bullet = bulletSystem.createBullet(shooter, gameData);
        assertTrue(bullet instanceof Bullet);
        assertEquals(shooter.getID(), ((Bullet) bullet).getOwnerID());
    }

    @Test
    public void bulletPosition_shouldBeAheadOfShooter() {
        Entity bullet = bulletSystem.createBullet(shooter, gameData);
        // Rotation 0 means facing right (positive X)
        assertTrue("Bullet X should be ahead of shooter",
                bullet.getX() > shooter.getX());
        assertEquals(shooter.getY(), bullet.getY(), 0.001);
    }

    @Test
    public void bulletRotation_shouldMatchShooterRotation() {
        shooter.setRotation(45);
        Entity bullet = bulletSystem.createBullet(shooter, gameData);
        assertEquals(45, bullet.getRotation(), 0.001);
    }

    @Test
    public void bulletWithCustomRotation_shouldUseProvidedAngle() {
        Entity bullet = bulletSystem.createBullet(shooter, gameData, 90);
        assertEquals(90, bullet.getRotation(), 0.001);
        // Rotation 90 means facing down (positive Y)
        assertEquals(shooter.getX(), bullet.getX(), 0.001);
        assertTrue("Bullet Y should be below shooter",
                bullet.getY() > shooter.getY());
    }
}
