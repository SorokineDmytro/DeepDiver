package fr.deepDiver.Enemy;

import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;


public class EnemySpawner extends Spawner<Enemy> {
    private Diver diver;

    // Example defaults: every 1.8s, radius 280px, max 8 enemies, 2 per wave
    public EnemySpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave) {
        super(spawnInterval, spawnRadius, maxCount, perWave);
    }

    @Override
    protected Enemy createElement(float x, float y, Diver diver, int indexInWave) {
        boolean facingRight = com.badlogic.gdx.math.MathUtils.randomBoolean();
        boolean deep = diver != null && diver.getDepth() > 300f;

        if (deep) {
            boolean special = com.badlogic.gdx.math.MathUtils.randomBoolean();
            if (special) {
                if (indexInWave % 2 == 0) {
                    return new MegaShark(x, y, facingRight);
                } else {
                    return new ExplodeFish(x, y, facingRight);
                }
            } else {
                if (indexInWave % 2 == 0) {
                    return new WhiteShark(x, y, facingRight);
                } else {
                    return new MakoShark(x, y, facingRight);
                }
            }
        }
        else{
            if (indexInWave % 2 == 0) {
                return new WhiteShark(x, y, facingRight);
            } else {
                return new MakoShark(x, y, facingRight);
            }
        }
    }
}
