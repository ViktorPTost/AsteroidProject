import dk.sdu.viktor.cbse.common.services.ICollisionHandler;
import dk.sdu.viktor.cbse.common.services.IPostEntityProcessingService;

module Collision {
    requires Common;
    uses ICollisionHandler;
    provides IPostEntityProcessingService with dk.sdu.viktor.cbse.collisionsystem.CollisionDetector;
}
