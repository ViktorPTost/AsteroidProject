import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

module PowerUp {
    requires Common;
    requires CommonPowerUp;
    provides IGamePluginService with dk.sdu.viktor.cbse.powerupsystem.PowerUpPlugin;
    provides IEntityProcessingService with dk.sdu.viktor.cbse.powerupsystem.PowerUpProcessor;
}
