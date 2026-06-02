import dk.sdu.viktor.cbse.common.asteroids.IAsteroidSplitter;
import dk.sdu.viktor.cbse.common.services.ICollisionHandler;
import dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
import dk.sdu.viktor.cbse.common.services.IGamePluginService;

module Asteroids {
    requires Common;
    requires CommonAsteroids;
    requires CommonBullet;
    requires CommonScoring;
    uses dk.sdu.viktor.cbse.common.asteroids.IAsteroidSplitter;
    uses dk.sdu.viktor.cbse.common.scoring.ScoringSPI;
    provides IGamePluginService with dk.sdu.viktor.cbse.asteroid.AsteroidPlugin;
    provides IEntityProcessingService with dk.sdu.viktor.cbse.asteroid.AsteroidControlSystem;
    provides IAsteroidSplitter with dk.sdu.viktor.cbse.asteroid.AsteroidSplitterImpl;
    provides ICollisionHandler with dk.sdu.viktor.cbse.asteroid.AsteroidCollisionHandler;
}
