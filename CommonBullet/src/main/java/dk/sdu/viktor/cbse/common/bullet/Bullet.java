package dk.sdu.viktor.cbse.common.bullet;

import dk.sdu.viktor.cbse.common.data.Entity;

public class Bullet extends Entity {

    private String ownerID;

    public String getOwnerID() {
        return ownerID;
    }

    public void setOwnerID(String ownerID) {
        this.ownerID = ownerID;
    }
}
