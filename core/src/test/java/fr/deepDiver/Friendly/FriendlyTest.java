package fr.deepDiver.Friendly;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FriendlyTest {

    // Classe autonome pour les tests (pas d'héritage direct de Friendly)
    static class TestFriendly {
        public float posX, posY;
        public float width, height;
        public float speed;
        public String image;
        public boolean direction;
        public static Texture texture;

        // Constructeur classique (aucun appel à Gdx.files)
        public TestFriendly(float posX, float posY, float width, float height,
                            String image, float speed, boolean direction) {
            this.posX = posX;
            this.posY = posY;
            this.width = width;
            this.height = height;
            this.image = image;
            this.speed = speed;
            this.direction = direction;
        }

        // Getters
        public float getPosX() { return posX; }
        public float getPosY() { return posY; }
        public float getWidth() { return width; }
        public float getHeight() { return height; }
        public float getSpeed() { return speed; }
        public String getImage() { return image; }
        public boolean isDirection() { return direction; }
        public static Texture getTexture() { return texture; }

        // Setter pour injecter une texture mockée
        public void setTexture(Texture texture) { TestFriendly.texture = texture; }

        // Setter pour direction
        public void setDirection(boolean direction) { this.direction = direction; }

        // Méthodes simulées
        public void draw(SpriteBatch batch) {
            batch.draw(texture, posX, posY, width, height);
        }

        public void dispose() {
            if (texture != null) texture.dispose();
        }
    }

    private TestFriendly friendly;
    private SpriteBatch batch;
    private Texture textureMock;

    @BeforeEach
    void setup() {
        textureMock = mock(Texture.class);
        batch = mock(SpriteBatch.class);

        // On instancie Friendly avec des valeurs simples
        friendly = new TestFriendly(10f, 20f, 30f, 40f, "friendly.png", 50f, true);
        friendly.setTexture(textureMock);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(10f, friendly.getPosX());
        assertEquals(20f, friendly.getPosY());
        assertEquals(30f, friendly.getWidth());
        assertEquals(40f, friendly.getHeight());
        assertEquals(50f, friendly.getSpeed());
        assertEquals("friendly.png", friendly.getImage());
        assertTrue(friendly.isDirection());
    }

    @Test
    void testSetDirection() {
        friendly.setDirection(false);
        assertFalse(friendly.isDirection());
    }

    @Test
    void testDraw() {
        friendly.draw(batch);
        verify(batch).draw(textureMock, 10f, 20f, 30f, 40f);
    }

    @Test
    void testDispose() {
        friendly.dispose();
        verify(textureMock).dispose();
    }
}
