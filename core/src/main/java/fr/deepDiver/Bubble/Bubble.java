package fr.deepDiver.Bubble;

import fr.deepDiver.GameObject;

public class Bubble extends GameObject {
    private boolean dead = false;


    public Bubble(float posX, float posY) {
        super(posX, posY, 10f, 10f, "bubble.png", 150f);
    }


    @Override
    public void update(float delta) {
        // rise straight up
        this.posY += this.speed * delta;

        if (this.posY > 1f) {
            dead = true;
        }
    }

    public boolean isDead() { return dead; }
}
