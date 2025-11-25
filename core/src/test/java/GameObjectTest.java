import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameObjectTest {

    static class TestGameObject {
        public float posX, posY;
        public float width, height;
        public float speed;
        public String image;
        public static Texture texture;

        public TestGameObject(float posX, float posY, float width, float height, String image, float speed) {
            this.posX = posX;
            this.posY = posY;
            this.width = width;
            this.height = height;
            this.image = image;
            this.speed = speed;
        }

        // Getters
        public float getPosX() { return posX; }
        public float getPosY() { return posY; }
        public float getWidth() { return width; }
        public float getHeight() { return height; }
        public float getSpeed() { return speed; }
        public String getImage() { return image; }
        public static Texture getTexture() { return texture; }

        public void setTexture(Texture texture) { this.texture = texture; }

        public void draw(SpriteBatch batch) {
            batch.draw(texture, posX, posY, width, height);
        }

        public void draw(SpriteBatch batch, float offsetY) {
            batch.draw(texture, posX, posY + offsetY, width, height);
        }

        public void dispose() {
            if (texture != null) texture.dispose();
        }
    }

    private TestGameObject gameObject;
    private SpriteBatch batch;
    private Texture textureMock;

    @BeforeEach
    void setup() {
        textureMock = mock(Texture.class);
        gameObject = new TestGameObject(10f, 20f, 30f, 40f, "fake.png", 5f);
        gameObject.setTexture(textureMock);
        batch = mock(SpriteBatch.class);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(10f, gameObject.getPosX());
        assertEquals(20f, gameObject.getPosY());
        assertEquals(30f, gameObject.getWidth());
        assertEquals(40f, gameObject.getHeight());
        assertEquals(5f, gameObject.getSpeed());
        assertEquals("fake.png", gameObject.getImage());
    }

    @Test
    void testDrawWithoutOffset() {
        gameObject.draw(batch);
        verify(batch).draw(textureMock, 10f, 20f, 30f, 40f);
    }

    @Test
    void testDrawWithOffset() {
        gameObject.draw(batch, 100f);
        verify(batch).draw(textureMock, 10f, 120f, 30f, 40f);
    }

    @Test
    void testDispose() {
        gameObject.dispose();
        verify(textureMock).dispose();
    }
}
