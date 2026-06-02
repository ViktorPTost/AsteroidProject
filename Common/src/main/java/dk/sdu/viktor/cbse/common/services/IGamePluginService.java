package dk.sdu.viktor.cbse.common.services;

import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;

/**
 * Lifecycle contract for a game plugin.
 * Handles creating entities on startup and removing them on shutdown.
 */
public interface IGamePluginService {

    /**
     * Creates and adds this plugin's entities to the world.
     * gameData and world must not be null. gameData must have valid display dimensions.
     */
    void start(GameData gameData, World world);

    /**
     * Removes all entities this plugin created from the world.
     * start() must have been called before this.
     */
    void stop(GameData gameData, World world);
}
