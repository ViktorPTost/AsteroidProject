package dk.sdu.viktor.cbse.playersystem;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.GameKeys;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.player.Player;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PlayerMovementTest {

    private PlayerControlSystem processor;
    private GameData gameData;
    private World world;
    private Entity player;

    @Before
    public void setUp() {
        processor = new PlayerControlSystem();
        gameData = new GameData();
        world = new World();
        player = new Player();
        player.setX(400);
        player.setY(400);
        player.setRotation(0);
        world.addEntity(player);
    }

    @Test
    public void movingRight_shouldIncreaseX() {
        player.setRotation(0);
        double startX = player.getX();
        gameData.getKeys().setKey(GameKeys.UP, true);
        processor.process(gameData, world);
        assertTrue("Player should move right",
                player.getX() > startX);
    }

    @Test
    public void movingDown_shouldIncreaseY() {
        player.setRotation(90);
        double startY = player.getY();
        gameData.getKeys().setKey(GameKeys.UP, true);
        processor.process(gameData, world);
        assertTrue("Player should move down",
                player.getY() > startY);
    }

    @Test
    public void noInput_shouldNotMove() {
        double startX = player.getX();
        double startY = player.getY();
        processor.process(gameData, world);
        assertEquals(startX, player.getX(), 0.001);
        assertEquals(startY, player.getY(), 0.001);
    }

    @Test
    public void rotateLeft_shouldDecreaseRotation() {
        double startRotation = player.getRotation();
        gameData.getKeys().setKey(GameKeys.LEFT, true);
        processor.process(gameData, world);
        assertTrue("Rotation should decrease",
                player.getRotation() < startRotation);
    }
}
