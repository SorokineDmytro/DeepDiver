package fr.deepDiver.Enemy;

public class MegaShark extends Enemy {
    public MegaShark(float posX, float posY, boolean direction) {
        super(
            posX, posY,
            350f, 320f,
            50f,
            "Enemy/MegaShark.png",
            150,
            25,
            direction,
            3, 1,
            0.65f
        );
    }
}
