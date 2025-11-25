package fr.deepDiver.Enemy;

public class MakoShark extends Enemy {
    public MakoShark(float posX, float posY, boolean direction) {
        super(
            posX, posY,
            350f, 120f,               // width, height
            200f,                     // speed
            "Enemy/MakoShark.png",
            100,                      // life
            15,                       // damage
            direction,
            2, 1,                     // cols, rows
            0.65f                     // boundsShrink
        );
    }
}
