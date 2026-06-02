package dk.sdu.viktor.cbse.common.services;

import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;

/**
 * Runs after all IEntityProcessingService calls for the current tick.
 * Used for cross-entity concerns like collision detection.
 */
public interface IPostEntityProcessingService {

    /**
     * Handles post-tick logic such as collision detection and entity removal.
     * All entity processing for this tick must have completed before this is called.
     * gameData and world must not be null.
     */
    void process(GameData gameData, World world);
}
