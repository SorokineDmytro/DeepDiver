package fr.deepDiver.Enemy;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import fr.deepDiver.GameObject;

public abstract class Enemy extends GameObject {

    protected int life;
    protected int damage;

    protected boolean facingRight;
    protected Texture texture;
    protected float hitTimer = 0f;
    protected static final float HIT_FLASH_DURATION = 0.35f;
    // Animation
    protected Animation<TextureRegion> swimAnim;
    protected TextureRegion idleFrame;
    protected float stateTime = 0f;

    // Movement wobble
    protected float baseY;
    protected float wobbleAmp;   // pixels
    protected float wobbleHz;    // cycles/sec

    // Hitbox shrink factor
    protected float boundsShrink;

    public Enemy(float posX, float posY,
                 float width, float height,
                 float speed, String image,
                 int life, int damage, boolean direction,
                 int cols, int rows,
                 float boundsShrink) {

        super(posX, posY, width, height, image, speed);

        this.life = life;
        this.damage = damage;
        this.facingRight = direction;
        this.baseY = posY;
        this.boundsShrink = boundsShrink;

        // Random initial wobble with default ranges
        randomizeWobble();

        // Texture & animation setup
        this.texture = new Texture(image);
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
        this.idleFrame = frames.first();
    }
    public void takeHit(int amount) {
        this.life -= amount;
        if (this.life < 0) this.life = 0;
        hitTimer = HIT_FLASH_DURATION;   // start flash
    }


    @Override
    public void update(float dt) {
        // HIT FLASH TIMER
        if (hitTimer > 0f) {
            hitTimer -= dt;
            if (hitTimer < 0f) hitTimer = 0f;
        }

        stateTime += dt;

        float vx = (facingRight ? 1f : -1f) * getSpeed();
        posX += vx * dt;

        // vertical wobble around baseY
        float wobble = (float) Math.sin(stateTime * MathUtils.PI2 * wobbleHz) * wobbleAmp;
        posY = baseY + wobble;

        // Wrap horizontally when fully off-screen
        float screenW = Gdx.graphics.getWidth();
        if (facingRight && posX > screenW + width) {
            posX = -width;
            randomizeWobble();
        } else if (!facingRight && posX < -width) {
            posX = screenW + width;
            randomizeWobble();
        }
    }

    @Override
    public void draw(SpriteBatch batch) {
        draw(batch, 0f);
    }

    @Override
    public void draw(SpriteBatch batch, float backgroundOffsetY) {
        if (hitTimer > 0f) {
            batch.setColor(1f, 0f, 0f, 1f);
        }
        TextureRegion frame = (stateTime > 0f)
            ? swimAnim.getKeyFrame(stateTime, true)
            : idleFrame;

        float drawX = facingRight ? posX : posX + width;
        float drawW = facingRight ? width : -width;

        batch.draw(frame, drawX, posY + backgroundOffsetY, drawW, height);
        // Reset color
        batch.setColor(1f, 1f, 1f, 1f);
    }

    protected void randomizeWobble() {
        wobbleAmp = MathUtils.random(3f, 12f);
        wobbleHz  = MathUtils.random(0.3f, 0.9f);
    }

    @Override
    public void dispose() {
        if (texture != null) texture.dispose();
    }

    // Hitbox
    public Rectangle getBounds() {
        float shrinkFactor = boundsShrink;
        float offsetX = width * (1 - shrinkFactor) / 2f;
        float offsetY = height * (1 - shrinkFactor) / 2f;

        return new Rectangle(posX + offsetX, posY + offsetY,
            width * shrinkFactor, height * shrinkFactor);
    }

    // Getters / setters

    public int getLife() { return life; }

    public int getDamage() { return damage; }

}
