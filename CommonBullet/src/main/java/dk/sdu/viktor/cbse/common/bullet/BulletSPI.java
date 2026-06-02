package dk.sdu.viktor.cbse.common.bullet;

import dk.sdu.viktor.cbse.common.data.Entity;
import dk.sdu.viktor.cbse.common.data.GameData;

public interface BulletSPI {
    Entity createBullet(Entity shooter, GameData gameData);

    /**
     * Creates a bullet fired from the shooter at a specific rotation angle.
     * Use this to avoid mutating the shooter's rotation when firing spread shots.
     */
    Entity createBullet(Entity shooter, GameData gameData, double rotation);
}
