package spawn;

import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SpawnerWithMockTest {

    private static class TestSpawner extends Spawner<String> {
        TestSpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave) {
            super(spawnInterval, spawnRadius, maxCount, perWave);
        }

        @Override
        protected String createElement(float x, float y, Diver diver, int indexInWave) {
            return "spawned-" + indexInWave + "@" + x + "," + y;
        }
    }

    private Diver diver;

    @BeforeEach
    void setup() {
        diver = mock(Diver.class);
        when(diver.getPosX()).thenReturn(100f);
        when(diver.getPosY()).thenReturn(-300f);
    }

    @Test
    void testSpawnAfterInterval() {
        Spawner<String> spawner = new TestSpawner(1f, 50f, 10, 2);
        List<String> elements = new ArrayList<>();

        spawner.update(1.1f, elements, diver);

        assertEquals(2, elements.size());
    }
}
