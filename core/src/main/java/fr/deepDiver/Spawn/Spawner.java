package fr.deepDiver.Spawn;

import com.badlogic.gdx.math.MathUtils;
import fr.deepDiver.Diver;

import java.util.List;

public abstract class Spawner<T> {
    private float timeSinceLastSpawn = 0f;
    private final float spawnInterval;
    protected final float spawnRadius;
    private final int   maxCount;
    private final int   perWave;


    // Absolute top limit for spawning
    private static final float TOP_LIMIT_Y = -340f;

    protected Spawner(float spawnInterval, float spawnRadius, int maxCount, int perWave) {
        this.spawnInterval = spawnInterval;
        this.spawnRadius   = spawnRadius;
        this.maxCount      = Math.max(0, maxCount);
        this.perWave       = Math.max(1, perWave);
    }

    public final void update(float delta, List<T> elements, Diver diver) {
        timeSinceLastSpawn += delta;
        if (!canSpawn(elements)) return;
        if (timeSinceLastSpawn < spawnInterval) return;

        spawnWave(elements, diver);
        timeSinceLastSpawn = 0f;
    }

    protected boolean canSpawn(List<T> elements) {
        return elements.size() < maxCount;
    }

    private void spawnWave(List<T> elements, Diver diver) {
        final float playerX = diver.getPosX();
        final float playerY = diver.getPosY();

        int allowed = Math.min(perWave, Math.max(0, maxCount - elements.size()));
        for (int i = 0; i < allowed; i++) {
            float offsetX = MathUtils.random(-spawnRadius, spawnRadius);
            float offsetY = pickOffsetY(spawnRadius); // depth-agnostic

            float spawnX = playerX + offsetX;
            float spawnY = playerY + offsetY;

            // Limitation du spawner au niveau du bateau
            if (spawnY > TOP_LIMIT_Y) {
                spawnY = playerY + MathUtils.random(-spawnRadius, -spawnRadius * 0.5f);
                if (spawnY > TOP_LIMIT_Y) {
                    spawnY = TOP_LIMIT_Y;
                }
            }

            T created = createElement(spawnX, spawnY, diver, i);
            if (created != null) elements.add(created);
        }
    }

    //S'oriente par rapport à la position du diver
    protected float pickOffsetY(float radius) {
        return MathUtils.randomBoolean()
            ? MathUtils.random(radius * 0.5f, radius)        // Au dessus du diver
            : MathUtils.random(-radius, -radius * 0.5f);     // En dessous du diver
    }
//Creer un élément de n'importe quel type.
    protected abstract T createElement(float x, float y, Diver diver, int indexInWave);
}
