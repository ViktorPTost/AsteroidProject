import dk.sdu.viktor.cbse.common.services.ICollisionHandler;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

module Enemy {
    requires Common;
    requires CommonBullet;
    requires CommonEnemy;
    requires CommonAsteroids;
    requires CommonScoring;
    uses dk.sdu.viktor.cbse.common.bullet.BulletSPI;
    uses dk.sdu.viktor.cbse.common.scoring.ScoringSPI;
    provides IGamePluginService with dk.sdu.viktor.cbse.enemysystem.EnemyPlugin;
    provides IEntityProcessingService with dk.sdu.viktor.cbse.enemysystem.EnemyControlSystem;
    provides ICollisionHandler with dk.sdu.viktor.cbse.enemysystem.EnemyCollisionHandler;
}
