package dk.sdu.viktor.cbse.collisionsystem;

import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CollisionDetectorTest {

    private CollisionDetector detector;
    private GameData gameData;
    private World world;

    @Before
    public void setUp() {
        detector = new CollisionDetector();
        gameData = new GameData();
        world = new World();
    }

    @Test
    public void processWithNoHandlers_doesNotCrash() {
        detector.process(gameData, world);
        assertTrue("World should remain empty with no handlers", world.getEntities().isEmpty());
    }

    @Test
    public void processWithEmptyWorld_doesNotCrash() {
        detector.process(gameData, world);
        assertEquals(0, world.getEntities().size());
    }
}
