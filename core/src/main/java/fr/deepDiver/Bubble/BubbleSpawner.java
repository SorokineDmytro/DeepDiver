package fr.deepDiver.Bubble;

import com.badlogic.gdx.math.MathUtils;
import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;

public class BubbleSpawner extends Spawner<Bubble> {
    // Relative diver position from his center
    private final float diverOffsetX;
    private final float diverOffsetY;


    public BubbleSpawner(float diverOffsetX, float diverOffsetY) {
        super(0.5f, 15f, 80, 1);
        this.diverOffsetX = MathUtils.random(diverOffsetX * 0.5f, diverOffsetX * 1.5f);
        this.diverOffsetY = diverOffsetY;
    }

    // methods
    @Override
    protected Bubble createElement(float x, float y, Diver diver, int indexInWave) {

        float baseX = diver.getPosX() + (diverOffsetX);
        float baseY = diver.getPosY() + diverOffsetY;

        // Small random spread so bubbles don't stack perfectly
        float jitterX = 3f;
        float spawnX = baseX + MathUtils.random(-jitterX, jitterX);
        float jitterY = 2f;
        float spawnY = baseY + MathUtils.random(0f, jitterY); // small upward bias

        return new Bubble(spawnX, spawnY);
    }
}
