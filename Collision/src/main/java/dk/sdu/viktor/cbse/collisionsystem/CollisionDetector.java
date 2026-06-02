package dk.sdu.viktor.cbse.collisionsystem;

import dk.sdu.viktor.cbse.common.data.GameData;
import dk.sdu.viktor.cbse.common.data.World;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;
import dk.sdu.viktor.cbse.common.services.IPostEntityProcessingService;

import java.util.Collection;
import java.util.ServiceLoader;

import static java.util.stream.Collectors.toList;

/**
 * Generic collision orchestrator. Discovers all {@link ICollisionHandler}
 * implementations via {@link ServiceLoader} and delegates collision
 * detection and response to them.
 *
 * <p>This module has no knowledge of specific entity types. Each
 * component provides its own collision handler for the entity types
 * it owns, enabling independent deployment.
 */
public class CollisionDetector implements IPostEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        for (ICollisionHandler handler : getCollisionHandlers()) {
            handler.processCollisions(gameData, world);
        }
    }

    private Collection<? extends ICollisionHandler> getCollisionHandlers() {
        return ServiceLoader.load(ICollisionHandler.class).stream()
                .map(ServiceLoader.Provider::get)
                .collect(toList());
    }
}
