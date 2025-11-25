package fr.deepDiver.Arrow;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import fr.deepDiver.Diver;
import fr.deepDiver.GameObject;

public class Arrow extends GameObject {
    private int damage;
    private boolean facingRight;

    private Animation<TextureRegion> anim;
    private TextureRegion idleFrame;
    private float stateTime = 0f;


    public Arrow(float posX, float posY, Diver diver) {
        // width 50, height 10, speed 300 (faster than diver / sharks)
        super(posX, posY, 50f, 10f, "Arrow/arrow.png", 300f);

        this.damage = 100;
        this.facingRight = diver.isFacingRight();

        // Use texture from GameObject
        this.texture.setFilter(
            com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest,
            com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest
        );

        int cols = 1;
        int rows = 1;

        int frameW = texture.getWidth() / cols;
        int frameH = texture.getHeight() / rows;

        TextureRegion[][] grid = TextureRegion.split(texture, frameW, frameH);
        Array<TextureRegion> frames = new Array<>(cols * rows);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                frames.add(grid[r][c]);
            }
        }

        this.anim = new Animation<>(0.2f, frames, Animation.PlayMode.LOOP);
        this.idleFrame = frames.first();
    }

    // Logic

    @Override
    public void update(float dt) {
        stateTime += dt;

        float vx = (facingRight ? 1f : -1f) * getSpeed();
        posX += vx * dt;
        // no vertical movement, arrow flies straight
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

        // Flip horizontally like enemies if shooting to the left
        float drawX = facingRight ? posX : posX + width;
        float drawW = facingRight ? width : -width;

        batch.draw(frame, drawX, posY + backgroundOffsetY, drawW, height);
    }

    public Rectangle getBounds() {
        // thin, precise hitbox = almost exact arrow size
        return new Rectangle(posX, posY, width, height);
    }

    public boolean isFacingRight() {
        return facingRight;
    }

    public void setFacingRight(boolean facingRight) {
        this.facingRight = facingRight;
    }

    public int getDamage() {
        return damage;
    }
}
