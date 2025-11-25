package fr.deepDiver.Friendly;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

public class Fish extends Friendly {
    // Animation
    private final Animation<TextureRegion> swimAnim;
    private final TextureRegion idleFrame;
    private float stateTime = 0f;

    // Movement / behavior
    // central Y (world space), wobble is applied around this
    // pixels
    // cycles per second

    private boolean facingRight;
    private float baseY;
    private float wobbleAmp;
    private float wobbleHz;

    public Fish(float posX, float posY, boolean direction) {
        super(posX, posY, 64f, 40f, "Friendly/Fish.png", direction);
        this.setSpeed(50);
        int cols = 4;
        int rows = 1;

        // Use the texture that GameObject already loaded as the sprite sheet
        this.texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        int frameW = texture.getWidth() / cols;
        int frameH = texture.getHeight() / rows;

        TextureRegion[][] grid = TextureRegion.split(texture, frameW, frameH);
        Array<TextureRegion> frames = new Array<>(cols * rows);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                frames.add(grid[r][c]);
            }
        }
        this.swimAnim = new Animation<>(0.12f, frames, Animation.PlayMode.LOOP);
        this.idleFrame = frames.get(0);

        this.facingRight = direction;
        this.baseY = posY;

        // Gentle wobble (randomized a bit so multiple turtle look natural)
        this.wobbleAmp = MathUtils.random(6f, 18f);   // px
        this.wobbleHz  = MathUtils.random(0.3f, 0.9f); // cycles/sec
    }

    //movement in gameworld
    @Override
    public void update(float dt) {
        stateTime += dt;

        float vx = (facingRight ? 1f : -1f) * getSpeed();
        posX += vx * dt;

        // vertical wobble around baseY
        float wobble = (float)Math.sin(stateTime * MathUtils.PI2 * wobbleHz) * wobbleAmp;
        posY = baseY + wobble;

        // Wrap horizontally when fully off-screen (screen coords here are fine for wrapping)
        float screenW = Gdx.graphics.getWidth();
        if (facingRight && posX > screenW + width) {
            posX = -width;
            // small randomize of wobble profile
            wobbleAmp = MathUtils.random(6f, 18f);
            wobbleHz  = MathUtils.random(0.3f, 0.9f);
        } else if (!facingRight && posX < -width) {
            posX = screenW + width;
            wobbleAmp = MathUtils.random(6f, 18f);
            wobbleHz  = MathUtils.random(0.3f, 0.9f);
        }
    }
// Gonna draw every fish
    @Override
    public void draw(SpriteBatch batch) {
        draw(batch, 0f);
    }

//Draw every fish in gmaeworld
    @Override
    public void draw(SpriteBatch batch, float backgroundOffsetY) {
        TextureRegion frame = (stateTime > 0f) ? swimAnim.getKeyFrame(stateTime, true) : idleFrame;

        // Flip by drawing with negative width when facing left
        float drawX = facingRight ? posX : posX + width;
        float drawW = facingRight ? width : -width;

        batch.draw(frame, drawX, posY + backgroundOffsetY, drawW, height);
    }
//change direction on demand
    public void setFacingRight(boolean facingRight) {
        this.facingRight = facingRight;
    }
}
