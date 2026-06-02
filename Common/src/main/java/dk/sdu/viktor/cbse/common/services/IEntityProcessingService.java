package dk.sdu.viktor.cbse.common.services;

import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;

/**
 * Per-tick processing for a specific entity type.
 * Called every frame before any IPostEntityProcessingService runs.
 */
public interface IEntityProcessingService {

    /**
     * Updates entity state (position, rotation, etc.) for the current tick.
     * New entities like bullets may be added, but entities should not be removed here.
     * gameData and world must not be null.
     */
    void process(GameData gameData, World world);
}
