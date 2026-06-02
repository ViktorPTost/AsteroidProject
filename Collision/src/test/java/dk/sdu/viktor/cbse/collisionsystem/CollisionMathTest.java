package dk.sdu.viktor.cbse.collisionsystem;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CollisionMathTest {

    private ICollisionHandler handler;

    @Before
    public void setUp() {
        handler = (gameData, world) -> {};
    }

    @Test
    public void overlappingEntities_shouldCollide() {
        Entity a = createEntity(100, 100, 10);
        Entity b = createEntity(110, 100, 10);
        assertTrue(handler.collides(a, b));
    }

    @Test
    public void distantEntities_shouldNotCollide() {
        Entity a = createEntity(0, 0, 5);
        Entity b = createEntity(100, 100, 5);
        assertFalse(handler.collides(a, b));
    }

    @Test
    public void exactlyTouchingEntities_shouldNotCollide() {
        Entity a = createEntity(0, 0, 10);
        Entity b = createEntity(20, 0, 10);
        assertFalse(handler.collides(a, b));
    }

    @Test
    public void samePosition_shouldCollide() {
        Entity a = createEntity(50, 50, 5);
        Entity b = createEntity(50, 50, 5);
        assertTrue(handler.collides(a, b));
    }

    private Entity createEntity(double x, double y, float radius) {
        Entity e = new Entity();
        e.setX(x);
        e.setY(y);
        e.setRadius(radius);
        return e;
    }
}
