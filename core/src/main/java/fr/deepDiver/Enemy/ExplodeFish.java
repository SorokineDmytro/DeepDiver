package fr.deepDiver.Enemy;

public class ExplodeFish extends Enemy {
    public ExplodeFish(float posX, float posY, boolean direction) {
        super(
            posX, posY,
            100f, 100f,
            300f,
            "Enemy/ExplosionFish/Walk.png",
            15,
            5,
            direction,
            4, 1,
            0.65f
        );
    }
}
