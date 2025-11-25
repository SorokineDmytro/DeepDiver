package fr.deepDiver.Obstacle;

public class Meduse extends Obstacle {

    public Meduse(float posX, float posY) {
        super(
            posX, posY,
            200f, 200f,                 // width, height
            "Obstacle/Meduse.png",      // sheet path
            4, 1,                       // cols, rows
            0.12f,                      // frame duration
            0.05f,                      // damage
            0.5f,                       // speed modifier
            0.5f                        // boundsShrink (hitbox 50% of sprite)
        );
    }
}
