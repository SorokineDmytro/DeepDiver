package fr.deepDiver;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class GameObject implements Base_interface {
    protected float posX, posY;
    protected float width;
    protected float height;
    protected float speed;
    protected String image;
    protected Texture texture;

    // Hit
    protected float hitTimer = 0f;
    protected static final float HIT_FLASH_DURATION = 0.15f;

    // constructor
    protected GameObject(float posX, float posY, float width, float height, String image, float speed) {
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.image = image;
        this.texture = new Texture(image);
    }

    // getters & setters
    public float getPosX() {
        return posX;
    }

    protected void setPosX(float posX) {
        this.posX = posX;
    }

    public float getPosY() {
        return posY;
    }

    protected void setPosY(float posY) {
        this.posY = posY;
    }

    public float getWidth() {
        return width;
    }

    protected void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return height;
    }

    protected void setHeight(float height) {
        this.height = height;
    }

    public float getSpeed() {
        return speed;
    }

    protected void setSpeed(float speed) {
        this.speed = speed;
    }

    public String getImage() {
        return image;
    }

    protected void setImage(String image) {
        this.image = image;
    }

    // methods
    // draw in screen space
    public void draw(SpriteBatch batch) {
        batch.draw(texture, posX, posY, width, height);
    }

    // draw in world
    public void draw(SpriteBatch batch, float backgroundOffsetY) {
        batch.draw(texture, posX, posY + backgroundOffsetY, width, height);
    }

    public void update(float delta) {
    }

    public void dispose() {
        if (texture != null) texture.dispose();
    }
}
