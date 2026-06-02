import dk.sdu.viktor.cbse.common.bullet.BulletSPI;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

module Bullet {
    requires Common;
    requires CommonBullet;
    provides IGamePluginService with dk.sdu.viktor.cbse.bulletsystem.BulletPlugin;
    provides IEntityProcessingService with dk.sdu.viktor.cbse.bulletsystem.BulletControlSystem;
    provides BulletSPI with dk.sdu.viktor.cbse.bulletsystem.BulletControlSystem;
}
