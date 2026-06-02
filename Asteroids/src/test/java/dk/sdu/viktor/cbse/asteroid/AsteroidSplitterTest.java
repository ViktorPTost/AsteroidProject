package dk.sdu.viktor.cbse.asteroid;

import dk.sdu.viktor.cbse.common.asteroids.Asteroid;
import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.World;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AsteroidSplitterTest {

    private AsteroidSplitterImpl splitter;
    private World world;

    @Before
    public void setUp() {
        splitter = new AsteroidSplitterImpl();
        world = new World();
    }

    @Test
    public void largeAsteroid_shouldSplitIntoTwoFragments() {
        Entity asteroid = createAsteroid(100, 100, 32);
        splitter.createSplitAsteroid(asteroid, world);
        assertEquals("Large asteroid should produce 2 fragments",
                2, world.getEntities(Asteroid.class).size());
    }

    @Test
    public void fragments_shouldHaveHalvedRadius() {
        Entity asteroid = createAsteroid(100, 100, 32);
        splitter.createSplitAsteroid(asteroid, world);
        for (Entity fragment : world.getEntities(Asteroid.class)) {
            assertEquals(16f, fragment.getRadius(), 0.001);
        }
    }

    @Test
    public void smallAsteroid_shouldNotSplit() {
        Entity asteroid = createAsteroid(100, 100, 14);
        splitter.createSplitAsteroid(asteroid, world);
        assertEquals("Small asteroid should produce no fragments",
                0, world.getEntities(Asteroid.class).size());
    }

    @Test
    public void fragments_shouldBeNearParentPosition() {
        Entity asteroid = createAsteroid(200, 300, 32);
        splitter.createSplitAsteroid(asteroid, world);
        for (Entity fragment : world.getEntities(Asteroid.class)) {
            double dx = Math.abs(fragment.getX() - asteroid.getX());
            double dy = Math.abs(fragment.getY() - asteroid.getY());
            assertTrue("Fragment should spawn near parent", dx <= 10);
            assertTrue("Fragment should spawn near parent", dy <= 10);
        }
    }

    private Entity createAsteroid(double x, double y, float radius) {
        Entity asteroid = new Asteroid();
        asteroid.setX(x);
        asteroid.setY(y);
        asteroid.setRadius(radius);
        return asteroid;
    }
}
