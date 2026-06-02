import dk.sdu.viktor.cbse.common.services.ICollisionHandler;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

module Player {
    requires Common;
    requires CommonBullet;
    requires CommonPlayer;
    requires CommonAsteroids;
    requires CommonPowerUp;
    uses dk.sdu.viktor.cbse.common.bullet.BulletSPI;
    provides IGamePluginService with dk.sdu.viktor.cbse.playersystem.PlayerPlugin;
    provides IEntityProcessingService with dk.sdu.viktor.cbse.playersystem.PlayerControlSystem;
    provides ICollisionHandler with dk.sdu.viktor.cbse.playersystem.PlayerCollisionHandler;
}
