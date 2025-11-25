package fr.deepDiver;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import fr.deepDiver.Arrow.Arrow;
import fr.deepDiver.Bubble.Bubble;
import fr.deepDiver.Bubble.BubbleSpawner;
import fr.deepDiver.Coin.Coin;
import fr.deepDiver.Coin.CoinSpawner;
import fr.deepDiver.Enemy.Enemy;
import fr.deepDiver.Enemy.EnemySpawner;
import fr.deepDiver.Friendly.Friendly;
import fr.deepDiver.Friendly.FriendlySpawner;
import fr.deepDiver.Obstacle.Meduse;
import fr.deepDiver.Obstacle.Obstacle;
import fr.deepDiver.Obstacle.ObstacleSpawner;
import fr.deepDiver.Obstacle.Octopus;
import fr.deepDiver.UserInteface.*;
import fr.deepDiver.UserInteface.keybinds.KeybindManager;

import com.badlogic.gdx.math.Rectangle;

import java.text.DecimalFormat;
import java.util.*;

public class Main extends Game {

    // Viewport  size
    private static final float VIEW_WIDTH = 1280f;
    private static final float VIEW_HEIGHT = 720f;
    public static final float MAX_DIVER_Y = 0f;

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Viewport worldViewport;

    // Background/world
    private Texture background;
    private TextureRegion bgRegion;
    private float worldWidth;
    private float worldHeight;

    // Toggle: infinite vertical tiling vs finite world
    private static final boolean INFINITE_VERTICAL = true;

    // World objects
    private Diver diver;

    // Enemies are handled generically
    private final List<Enemy> enemies = new ArrayList<>();
    private final Set<Enemy> touchingNow = new HashSet<>(); // track current contacts
    private final List<Obstacle> obstacles = new ArrayList<>();
    private final Set<Octopus> touchingOctos = new HashSet<>();
    private final List<Friendly> friendlies = new ArrayList<>();
    private final List<Bubble> bubbles = new ArrayList<>();
    private final List<Coin> coins = new ArrayList<>();
    private final List<Arrow> arrows = new ArrayList<>();

    // spawners
    private EnemySpawner enemySpawner;
    private ObstacleSpawner obstacleSpawner;
    private FriendlySpawner friendlySpawner;
    private BubbleSpawner bubbleSpawner;
    private CoinSpawner coinSpawner;

    // HUD
    private Stage stage;
    private UserInterface hud;
    private boolean pauseScreenActive;

    // State
    private boolean paused = false;
    private boolean mainMenu = false; // set true if you want to start in menu
    private PauseScreen pause;
    private MenuScreen menu;
    private GameOverScreen gameOver;
    private IntroScreen introScreen;
    private Main main;


    // Debug draw (reused)
    private ShapeRenderer shapeRenderer;
    private MusicManager musicManager;



    // methods
    public enum GameState {
        INTRO, MENU, PLAYING, PAUSED, GAME_OVER;
    }

    private GameState state = GameState.INTRO;

    public Boolean getMenu() {
        return this.mainMenu;
    }

    float startX = 400f;
    float startY = 0f;



    KeybindManager keybindManager = new KeybindManager();



    public void setMenu(boolean bool) {
        this.mainMenu = bool;
    }
    public void restartGame() {
        diver.setMoney(0);
        diver.setHealth(100);
        diver.setOxygen(100);
        diver.setHasFins(false);
        diver.setHasBottle(false);
        diver.setEnergy(100);
        diver.setHasTrident(false);
        diver.setPosX(startX);
        diver.setPosY(startY);
    }

    public void setState(GameState newState) {
        this.state = newState;
        System.out.println("Game state changed to: " + newState);
    }


    public GameState getState() {
        return this.state;
    }

    @Override
    public void create() {
        batch = new SpriteBatch();

        diver = new Diver(startX, startY, keybindManager);

        menu = new MenuScreen(this, batch, hud, diver, musicManager, keybindManager);
        pause = new PauseScreen(batch, this, menu);
        gameOver = new GameOverScreen(diver, this);
        introScreen = new IntroScreen(this, batch, hud, diver, musicManager, keybindManager);

        // Camera + fixed logical viewport
        camera = new OrthographicCamera();
        worldViewport =new FitViewport(VIEW_WIDTH, VIEW_HEIGHT, camera);
        camera.update();

        // Load background once
        background = new Texture("seaboat.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        worldWidth = background.getWidth();
        worldHeight = background.getHeight();

        // Setup region for tiling draw (if INFINITE_VERTICAL)
        bgRegion = new TextureRegion(background);
        background.setWrap(Texture.TextureWrap.MirroredRepeat, Texture.TextureWrap.MirroredRepeat);

        // World objects in WORLD coords


        musicManager = new MusicManager(this, diver);

        // Friendly
        friendlySpawner = new FriendlySpawner(2f, 200f, 20, 3);

        // Obstacles
        obstacleSpawner = new ObstacleSpawner(2f, 500f, 6, 2);

        // Enemies
        enemySpawner = new EnemySpawner(2f, 500f, 6, 1);

        // Bubbles
        bubbleSpawner = new BubbleSpawner(30f, 60f);

        // Coins
        coinSpawner = new CoinSpawner(1f, 200, 2, 1, camera, VIEW_WIDTH, 60f);


        System.out.println(diver.getDepth());


        // HUD stage (screen space)
        stage = new Stage(new ScreenViewport());
        BitmapFont font = new BitmapFont();

        hud = new UserInterface(this, stage, diver, musicManager);
        camera.position.set(VIEW_WIDTH / 2f, startY + VIEW_HEIGHT / 2f, 0f);

        // menu
        menu = new MenuScreen(this, batch, hud, diver, musicManager, keybindManager);
        menu.show();
        pause = new PauseScreen(batch, this, menu);
        gameOver = new GameOverScreen(diver, this);

        // Reuse one ShapeRenderer
        shapeRenderer = new ShapeRenderer();

        // spawner update by camera position
        enemySpawner = new EnemySpawner(3f, VIEW_HEIGHT, 8, 2);
        obstacleSpawner = new ObstacleSpawner(2f, VIEW_HEIGHT, 6, 2);
        friendlySpawner = new FriendlySpawner(2f, VIEW_HEIGHT, 20, 3);
        coinSpawner = new CoinSpawner(1f, VIEW_HEIGHT, 2, 1, camera, VIEW_WIDTH, 60f);
    }

    @Override
    public void render() {
        float dt = Gdx.graphics.getDeltaTime();

        musicManager.update();
        if (Gdx.input.isKeyJustPressed(Input.Keys.P)) {
            pause();
        }

        // HUD metrics
        if (mainMenu) {
            hud.update(diver.getDepth(),
                "",
                "",
                "",
                "",
                String.valueOf(diver.bestDepthGlobal)
            );
        }
        if (!mainMenu) {
            // transform float xx,yy to xx only
            DecimalFormat decimalToInt = new DecimalFormat("#");

            hud.update(diver.getDepth(),
                String.valueOf(decimalToInt.format(diver.getHealth())),
                String.valueOf(decimalToInt.format(diver.getOxygen())),
                String.valueOf(diver.getMoney()),
                String.valueOf(decimalToInt.format(diver.getEnergy())),
                ""
            );
        }

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (getState() == GameState.PAUSED && !pauseScreenActive) {
            pause.show();
            pauseScreenActive = true;

        }

        // All cases possibility to render each state
        switch (state) {
            case INTRO:
                introScreen.show();
                break;

            case MENU:
                menu.render(dt);
                Gdx.input.setInputProcessor(menu.getStage());
                break;

            case PLAYING:
                updateGame(dt);
                drawGame(dt);
                Gdx.input.setInputProcessor(stage);
                break;

            case PAUSED:
                pause.render(dt);
                Gdx.input.setInputProcessor(pause.getStage());
                break;

            case GAME_OVER:
                MusicManager.getSuffocateSound().stop();
                gameOver.drawGameOverScreen();
                break;
        }
    }

    private void updateGame(float dt) {
        diver.update(dt);
        diver.verifySuffocation();

        // Oxygen refill system
        if (Gdx.input.isKeyJustPressed(Input.Keys.TAB) && diver.isHasBottle() && diver.getMoney() >= 5) {
            MusicManager.getRefillSound().play();
            diver.setMoney(diver.getMoney() - 5);
            diver.setOxygen(100f);
        }

        // Arrow creation (one per SPACE press)
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && diver.isHasTrident()) {
            if (diver.getEnergy() >= 10) {
                musicManager.getArrowShootSound().stop();
                musicManager.getArrowShootSound().play();
                Arrow arrow = new Arrow(
                    diver.getPosX() + diver.getWidth() / 2f,
                    diver.getPosY() + diver.getHeight() / 2f,
                    diver
                );
                diver.setEnergy(diver.getEnergy() - 10);
                arrows.add(arrow);
            } else {
                diver.verifyEnergyLevel(10);
            }
        }

        obstacleSpawner.update(dt, obstacles, diver);
        enemySpawner.update(dt, enemies, diver);
        friendlySpawner.update(dt, friendlies, diver);
        bubbleSpawner.update(dt, bubbles, diver);
        coinSpawner.update(dt, coins, diver);

        if (diver.getHealth() <= 0) {
            state = GameState.GAME_OVER;
        }

        // oxygen system
        diver.calcOxygen();

        // energy system
        diver.calcEnergy();

        // increment health system
        diver.incrementHealth();

        // clear enemies while camera goes down
        enemies.removeIf(enemy -> {
            float enemyY = enemy.getPosY();
            float screenBottom = camera.position.y - VIEW_HEIGHT / 2f - 500f;
            float screenTop = camera.position.y + VIEW_HEIGHT / 2f + 500f;

            if (enemyY < screenBottom || enemyY > screenTop) {
                touchingNow.remove(enemy);
                return true;
            }
            return false;
        });

        // Enemy update & collision with diver
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy e = it.next();
            e.update(dt);

            // Collision damage on player
            boolean overlap = Intersector.overlaps(diver.getBounds(), e.getBounds());
            boolean wasTouching = touchingNow.contains(e);

            if (overlap && !wasTouching) {
                musicManager.getTakeHitSound().play();
                diver.takeHit(e.getDamage());
                touchingNow.add(e);
            } else if (!overlap && wasTouching) {
                touchingNow.remove(e);
            }

            // ennemy removal by life
            if (e.getLife() <= 0) {
                musicManager.getEnemyDeath().play();
                diver.getRandomBonus();
                e.dispose();
                it.remove();
            }
        }

        // Arrow update & collision with enemies
        float screenLeft = camera.position.x - VIEW_WIDTH / 2f;
        float screenRight = camera.position.x + VIEW_WIDTH / 2f;

        Iterator<Arrow> arrowIt = arrows.iterator();
        while (arrowIt.hasNext()) {
            Arrow a = arrowIt.next();
            a.update(dt);

            // remove arrow if off-screen (with small margin)
            if (a.getPosX() < screenLeft - 100f || a.getPosX() > screenRight + 100f) {
                a.dispose();
                arrowIt.remove();
                continue;
            }

            // collision with enemies
            Rectangle arrowBounds = a.getBounds();

            boolean hitSomething = false;
            for (Enemy e : enemies) {
                if (Intersector.overlaps(arrowBounds, e.getBounds())) {
                    musicManager.getArrowStrikeSound().play();
                    e.takeHit(a.getDamage());
                    hitSomething = true;
                    break;
                }
            }

            if (hitSomething) {
                a.dispose();
                arrowIt.remove();
            }
        }

        // clear obstacles while camera goes down
        obstacles.removeIf(obstacle -> {
            float obstacleY = obstacle.getPosY();
            float screenBottom = camera.position.y - VIEW_HEIGHT / 2f - 100f;
            float screenTop = camera.position.y + VIEW_HEIGHT / 2f + 100f;

            if (obstacleY < screenBottom || obstacleY > screenTop) {
                return true;
            }
            return false;
        });

        for (Obstacle o : obstacles) o.update(dt);
        // Generic collision handling (once per contact)
        // Aggregate slow and damage only once per frame
        float speedModifier = 0.8f;

        for (Obstacle o : obstacles) {
            boolean overlap = Intersector.overlaps(diver.getBounds(), o.getBounds());
            if (overlap) {

                // Meduse: slow + damage (unchanged)
                if (o instanceof Meduse) {
                    musicManager.getTakeHitSound().play();
                    diver.takeHit(o.getDamage());
                    speedModifier = Math.min(speedModifier, o.getSpeedModifier());
                }

                // Octopus: stun only on ENTER of contact (not every frame)
                if (o instanceof Octopus) {
                    Octopus oc = (Octopus) o;
                    if (touchingOctos.add(oc)) {
                        musicManager.getStunnedSound().play();
                        diver.applyStun(2.0f);
                    }
                }

            } else {
                if (o instanceof Octopus) {
                    touchingOctos.remove((Octopus) o);
                }
            }
        }

        diver.setSpeedModifier(speedModifier);

        if (diver.getHealth() < 0) diver.setHealth(0f);

        for (Friendly f : friendlies) f.update(dt);
        friendlies.removeIf(friendly -> {
            float friendlyY = friendly.getPosY();
            float screenBottom = camera.position.y - VIEW_HEIGHT / 2f - 100f;
            float screenTop = camera.position.y + VIEW_HEIGHT / 2f + 100f;

            if (friendlyY < screenBottom || friendlyY > screenTop) {
                return true;
            }
            return false;
        });

        for (int i = bubbles.size() - 1; i >= 0; i--) {
            Bubble b = bubbles.get(i);
            b.update(dt);
            if (b.isDead()) {
                b.dispose();
                bubbles.remove(i);
            }
        }

        // Coin update & collision
        Iterator<Coin> coinIterator = coins.iterator();
        while (coinIterator.hasNext()) {
            Coin c = coinIterator.next();
            c.update(dt);

            boolean overlap = Intersector.overlaps(diver.getBounds(), c.getBounds());
            if (overlap) {
                musicManager.getCoinGetSound().play();
                diver.setMoney(diver.getMoney() + 1);
                c.dispose();
                coinIterator.remove();
            }
        }

        coins.removeIf(coin -> {
            float coinY = coin.getPosY();
            float screenBottom = camera.position.y - VIEW_HEIGHT / 2f - 100f;
            float screenTop = camera.position.y + VIEW_HEIGHT / 2f + 100f;

            if (coinY < screenBottom || coinY > screenTop) {
                touchingNow.remove(coin);
                return true;
            }
            return false;
        });

        // Camera follows diver on Y
        if (INFINITE_VERTICAL) {
            camera.position.y = diver.getPosY();
        } else {
            float halfViewY = VIEW_HEIGHT / 2f;
            float minY = 0f;
            float maxY = Math.max(halfViewY, worldHeight - halfViewY);
            camera.position.y = MathUtils.clamp(diver.getPosY(), minY, maxY);
        }
        camera.update();
    }

    private void drawGame(float dt) {
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        if (INFINITE_VERTICAL) {
            float backgroundOffsetY = -VIEW_HEIGHT + 100f;
            float v = (camera.position.y - VIEW_HEIGHT / 2f + backgroundOffsetY) / background.getHeight();
            float u = 0f;
            float u2 = VIEW_WIDTH / background.getWidth();
            float v2 = v + (VIEW_HEIGHT / background.getHeight());

            batch.draw(background,
                camera.position.x - VIEW_WIDTH / 2f,
                camera.position.y - VIEW_HEIGHT / 2f,
                VIEW_WIDTH,
                VIEW_HEIGHT,
                u, v, u2, v2);
        } else {
            batch.draw(background, 0f, 100f);
        }

        // Draw world entities
        for (Friendly f : friendlies) f.draw(batch);
        for (Obstacle m : obstacles) m.draw(batch);
        for (Enemy e : enemies) e.draw(batch);
        for (Bubble b : bubbles) b.draw(batch);
        for (Coin c : coins) c.draw(batch);
        for (Arrow a : arrows) a.draw(batch);
        diver.draw(batch);
        batch.end();

        // Debug: draw hitboxes (reused ShapeRenderer)
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);


        shapeRenderer.end();

        // HUD icons with screen projection
        batch.setProjectionMatrix(stage.getCamera().combined);
        batch.begin();
        if (hud.getHeartSprite() != null) hud.getHeartSprite().draw(batch);
        if (hud.getOxygenSprite() != null) hud.getOxygenSprite().draw(batch);
        if (hud.getCoinsSprite() != null) hud.getCoinsSprite().draw(batch);
        if (hud.getEnergySprite() != null) hud.getEnergySprite().draw(batch);
        batch.end();

        stage.act(dt);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        worldViewport.update(width, height);
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void pause() {
        if (state == GameState.PAUSED) {
            paused = false;
            setState(GameState.PLAYING);
        } else if (state == GameState.PLAYING) {
            paused = true;
            setState(GameState.PAUSED);
        }
    }

    @Override
    public void resume() {
        paused = false;
    }


    @Override
    public void dispose() {
        batch.dispose();
        if (shapeRenderer != null) shapeRenderer.dispose();
        if (background != null) background.dispose();
        if (diver != null) diver.dispose();
        for (Arrow a : arrows) a.dispose();
        for (Bubble b : bubbles) b.dispose();
        for (Coin c : coins) c.dispose();
        for (Friendly f : friendlies) f.dispose();
        for (Obstacle o : obstacles) o.dispose();
        for (Enemy e : enemies) e.dispose();
        if (stage != null) stage.dispose();
    }
}
