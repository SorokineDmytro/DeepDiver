package fr.deepDiver.Friendly;

import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;

// Va spawn chaque ennemis aléatoirement par vague.
public class FriendlySpawner extends Spawner<Friendly> {

    public FriendlySpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave) {
        super(spawnInterval, spawnRadius, maxCount, perWave);
    }

    @Override
    protected Friendly createElement(float x, float y, Diver diver, int indexInWave) {
        boolean facingRight = com.badlogic.gdx.math.MathUtils.randomBoolean();

        // Alterne entre chaque type de friend
        switch (indexInWave % 3) {
            case 0:  return new Fish(x, y, facingRight);
            case 1:  return new Turtle(x, y, facingRight);
            default: return new Eel(x, y, facingRight);
        }
    }
}
