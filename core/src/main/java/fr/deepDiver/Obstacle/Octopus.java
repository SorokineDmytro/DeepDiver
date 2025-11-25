package fr.deepDiver.Obstacle;

import com.badlogic.gdx.math.Rectangle;

public class Octopus extends Obstacle {

    public Octopus(float posX, float posY) {
        super(
            posX, posY,
            200f, 200f,                 // width, height
            "Obstacle/Octopus.png",     // sheet path
            6, 1,                       // cols, rows
            0.15f,                      // frame duration
            0f,                         // damage
            0f,                         // speed modifier
            0.7f                        // base shrink (if you still want to use it somewhere)
        );
    }

    @Override
    public Rectangle getBounds() {
        float shrinkFactor = 0.5f;
        float offsetX = width * (0.75f - shrinkFactor) / 2f;
        float offsetY = height * (1 - shrinkFactor) / 2f;

        return new Rectangle(
            posX + offsetX,
            posY + offsetY,
            width * shrinkFactor,
            height * shrinkFactor
        );
    }
}
