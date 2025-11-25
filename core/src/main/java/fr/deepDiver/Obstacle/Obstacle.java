package fr.deepDiver.Obstacle;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import fr.deepDiver.GameObject;

public abstract class Obstacle extends GameObject {

    protected Animation<TextureRegion> anim;
    protected TextureRegion idleFrame;
    protected float stateTime = 0f;

    protected float damage;
    protected float speedModifier;

    // Hitbox shrink factor (0..1)
    protected float boundsShrink = 0.5f;

    /**
     * Generic animated obstacle.
     *
     * @param posX             world X
     * @param posY             world Y
     * @param width            rendered width
     * @param height           rendered height
     * @param image            sprite sheet path
     * @param cols             sheet columns
     * @param rows             sheet rows
     * @param frameDurationSec animation frame duration
     * @param damage           damage applied to diver
     * @param speedModifier    speed modifier applied on diver
     * @param boundsShrink     0..1 hitbox shrink factor
     */
    public Obstacle(float posX, float posY,
                    float width, float height,
                    String image,
                    int cols, int rows,
                    float frameDurationSec,
                    float damage, float speedModifier,
                    float boundsShrink) {

        super(posX, posY, width, height, image, 0.0f);

        this.damage = damage;
        this.speedModifier = speedModifier;
        this.boundsShrink = boundsShrink;

        // Use GameObject's texture as sprite sheet
        this.texture.setFilter(com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest,
            com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest);

        int frameW = texture.getWidth() / cols;
        int frameH = texture.getHeight() / rows;

        TextureRegion[][] grid = TextureRegion.split(texture, frameW, frameH);
        Array<TextureRegion> frames = new Array<>(cols * rows);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                frames.add(grid[r][c]);
            }
        }

        this.anim = new Animation<>(frameDurationSec, frames, Animation.PlayMode.LOOP);
        this.idleFrame = frames.first();
    }



    @Override
    public void update(float dt) {
        // animate but no movement.
        stateTime += dt;
    }

    @Override
    public void draw(SpriteBatch batch) {
        draw(batch, 0f);
    }

    @Override
    public void draw(SpriteBatch batch, float backgroundOffsetY) {
        TextureRegion frame = anim != null
            ? anim.getKeyFrame(stateTime, true)
            : idleFrame;

        if (frame == null) return;

        batch.draw(frame, posX, posY + backgroundOffsetY, width, height);
    }

    @Override
    public void dispose() {
        super.dispose(); // disposes the texture from GameObject
    }

    // hitbox

    public Rectangle getBounds() {
        float shrinkFactor = boundsShrink;
        float offsetX = width * (1 - shrinkFactor) / 2f;
        float offsetY = height * (1 - shrinkFactor) / 2f;

        return new Rectangle(
            posX + offsetX,
            posY + offsetY,
            width * shrinkFactor,
            height * shrinkFactor
        );
    }



    public float getDamage() {
        return damage;
    }

    public float getSpeedModifier() {
        return speedModifier;
    }
}
