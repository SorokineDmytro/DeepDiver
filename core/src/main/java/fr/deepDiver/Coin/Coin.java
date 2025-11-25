package fr.deepDiver.Coin;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import fr.deepDiver.GameObject;

public class Coin extends GameObject {
    private Animation<TextureRegion> spinAnim;
    private float stateTime = 0f;

    public Coin(float posX, float posY) {
        super(posX, posY, 50f, 50f, "coin.png", 0);

        final int COLS = 10;
        final int ROWS = 1;

        this.texture = new Texture("coin.png");
        this.texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        int frameW = texture.getWidth() / COLS;
        int frameH = texture.getHeight() / ROWS;

        TextureRegion[][] grid = TextureRegion.split(texture, frameW, frameH);

        Array<TextureRegion> frames = new Array<>(COLS);
        for (int c = 0; c < COLS; c++) {
            frames.add(grid[0][c]);
        }

        spinAnim = new Animation<>(0.07f, frames, Animation.PlayMode.LOOP);
    }

    public void update(float delta) {
        stateTime += delta;
    }

    @Override
    public void draw(SpriteBatch batch) {
        TextureRegion frame = spinAnim.getKeyFrame(stateTime);
        batch.draw(frame, posX, posY, width, height);
    }

    public Rectangle getBounds() {
        float shrink = 1f;
        float offsetX = width  * (1 - shrink) / 2f;
        float offsetY = height * (1 - shrink) / 2f;
        return new Rectangle(posX + offsetX, posY + offsetY, width * shrink, height * shrink);
    }

    @Override
    public void dispose() {
        if (texture != null) texture.dispose();
    }
}
