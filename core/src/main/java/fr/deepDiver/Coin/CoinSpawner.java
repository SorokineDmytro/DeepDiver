package fr.deepDiver.Coin;

import com.badlogic.gdx.graphics.OrthographicCamera;
import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;

public class CoinSpawner extends Spawner<Coin> {

    private final OrthographicCamera camera;
    private final float viewWidth;
    private final float marginX; // horizontal padding from both edges

    /**
     * @param spawnInterval seconds between spawns
     * @param spawnRadius   radius around diver proposed by base Spawner
     * @param maxCount      max active coins
     * @param perWave       coins per wave
     * @param camera        world camera
     * @param viewWidth     logical width (e.g. 1280f)
     * @param marginX       horizontal margin from edges
     */
    public CoinSpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave, OrthographicCamera camera, float viewWidth, float marginX) {
        super(spawnInterval, spawnRadius, maxCount, perWave);
        this.camera = camera;
        this.viewWidth = viewWidth;
        this.marginX = marginX;
    }


    public CoinSpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave, OrthographicCamera camera, float viewWidth) {
        this(spawnInterval, spawnRadius, maxCount, perWave, camera, viewWidth, 64f);
    }

    @Override
    protected Coin createElement(float x, float y, Diver diver, int indexInWave) {
        float halfW = viewWidth * 0.5f;
        float left  = camera.position.x - halfW + marginX;
        float right = camera.position.x + halfW - marginX;

        // Clamp X into the safe inner band; Y is untouched
        if (left > right) {
            // If margin is too big, drop coin at screen center
            return new Coin(camera.position.x, y);
        }
        float clampedX = Math.max(left, Math.min(x, right));
        return new Coin(clampedX, y);
    }
}
