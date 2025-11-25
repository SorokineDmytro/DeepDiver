package fr.deepDiver.Enemy;

public class WhiteShark extends Enemy {
    public WhiteShark(float posX, float posY, boolean direction) {
        super(
            posX, posY,
            450f, 150f,                // width, height
            150f,                      // speed
            "Enemy/white_shark.png",   // sprite sheet
            200,                       // life
            20,                        // damage
            direction,
            2, 1,                      // cols, rows
            0.5f                       // boundsShrink
        );
    }
}

