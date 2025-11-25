package fr.deepDiver.Friendly;
import fr.deepDiver.GameObject;

public abstract class Friendly extends GameObject {
    protected boolean direction;


    protected Friendly(float posX, float posY, float width, float height, String image, boolean direction) {
        super(posX, posY, width, height, image, 50.0f );
        this.direction = direction;
    }


    public boolean isDirection() {
        return direction;
    }

    protected void setDirection(boolean direction) {
        this.direction = direction;
    }
}

