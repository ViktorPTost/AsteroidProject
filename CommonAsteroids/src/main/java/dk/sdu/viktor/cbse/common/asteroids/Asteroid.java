package dk.sdu.viktor.cbse.common.asteroids;

import dk.sdu.viktor.cbse.common.data.Entity;

public class Asteroid extends Entity {

    private double velocityX;
    private double velocityY;

    public double getVelocityX() { return velocityX; }
    public void setVelocityX(double velocityX) { this.velocityX = velocityX; }

    public double getVelocityY() { return velocityY; }
    public void setVelocityY(double velocityY) { this.velocityY = velocityY; }
}
