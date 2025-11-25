package fr.deepDiver.Obstacle;

import fr.deepDiver.Diver;
import fr.deepDiver.Spawn.Spawner;

public class ObstacleSpawner extends Spawner<Obstacle> {
    public ObstacleSpawner(float spawnInterval, float spawnRadius, int maxCount, int perWave) {
        super(spawnInterval, spawnRadius, maxCount, perWave);
    }

    @Override
    protected Obstacle createElement(float x, float y, Diver diver, int indexInWave) {
        if (indexInWave % 2 == 0) {
            return new Meduse(x, y);
        } else {
            return new Octopus(x, y);
        }
    }
}
