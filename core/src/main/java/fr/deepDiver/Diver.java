package fr.deepDiver;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import fr.deepDiver.UserInteface.MusicManager;
import fr.deepDiver.UserInteface.UserInterface;
import fr.deepDiver.UserInteface.keybinds.KeybindManager;

import java.util.Random;

public class Diver extends GameObject {
    private Texture sheet;
    private Animation<TextureRegion> swimAnim;
    private TextureRegion idleFrame;

    private int cols;
    private int rows;

    private boolean facingRight = true;
    private float stateTime = 0f;

    private float health;
    private float oxygen;
    private float energy;
    private int money;
    private float speedModifier;

    //Score et bestscore
    private float bestDepth;
    Preferences prefs = Gdx.app.getPreferences("DeepDiverPrefs");
    float bestDepthGlobal = prefs.getFloat("bestDepthGlobal", 0);

    private boolean hasFins;
    private boolean hasTrident;
    private boolean hasBottle;

    // Sprint
    private static final float SPRINT_TIME = 0.25f;
    private boolean sprinting = false;
    private float sprintTimer = 0f;

    private KeybindManager keybinds;


    // Stun
    private float stunTimer = 0f;

    // constructor
    public Diver(float posX, float posY, KeybindManager keybinds) {
        super(posX, posY, 96f, 96f, "Diver/diver_1.png", 100f);

        // remember grid
        this.cols = 4;
        this.rows = 2;
        this.keybinds = keybinds;

        // build initial animation
        rebuildAnimationFromSheet("Diver/diver_1.png");


        this.posX = posX;
        this.posY = posY;
        this.width = 96f;
        this.height = 96f;

        this.health = 100f;
        this.oxygen = 100f;
        this.energy = 100f;
        this.money = 0;
        this.speed = 95f;
        this.speedModifier = 1.0f;


        this.hasFins = false;
        this.hasTrident = false;
        this.hasBottle = false;


    }

    private void rebuildAnimationFromSheet(String imagePath) {
        if (this.sheet != null) this.sheet.dispose();

        this.image = imagePath;
        this.sheet = new Texture(imagePath);
        this.sheet.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        int frameW = sheet.getWidth() / cols;
        int frameH = sheet.getHeight() / rows;

        TextureRegion[][] grid = TextureRegion.split(sheet, frameW, frameH);
        Array<TextureRegion> frames = new Array<>(cols * rows);
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                frames.add(grid[r][c]);

        this.swimAnim = new Animation<>(0.08f, frames, Animation.PlayMode.LOOP);
        this.idleFrame = frames.first();
    }

    public void setTexture(String imagePath) {
        rebuildAnimationFromSheet(imagePath);
    }

    // HIT FLASH
    public void takeHit(float amount) {
        this.health -= amount;
        if (this.health < 0f) this.health = 0f;
        hitTimer = HIT_FLASH_DURATION;   // start flash
    }

    public float getHealth() {
        return health;
    }

    public void setHealth(float health) {
        this.health = health;
    }

    public float getOxygen() {
        return oxygen;
    }

    public void setOxygen(float oxygen) {
        this.oxygen = oxygen;
    }

    public float getEnergy() {
        return energy;
    }

    public void setEnergy(float energy) {
        this.energy = energy;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public float getSpeedModifier() {
        return speedModifier;
    }

    public void setSpeedModifier(float speedModifier) {
        this.speedModifier = speedModifier;
    }

    public float getBestDepth() {
        return bestDepth;
    }

    public float getBestDepthGlobal() {
        return bestDepthGlobal;
    }


    public void setSpeed(float speed) {
        this.speed = speed;
    }

    ;

    public boolean isHasFins() {
        return hasFins;
    }

    public void setHasFins(boolean hasFins) {
        this.hasFins = hasFins;
    }

    public boolean isHasTrident() {
        return hasTrident;
    }

    public void setHasTrident(boolean hasTrident) {
        this.hasTrident = hasTrident;
    }

    public boolean isHasBottle() {
        return hasBottle;
    }

    public void setHasBottle(boolean hasBottle) {
        this.hasBottle = hasBottle;
    }

    public boolean isFacingRight() {
        return facingRight;
    }

    public Texture getSheet() {
        return sheet;
    }

    // methods


    // Update position & animation based on keyboard input.
    @Override
    public void update(float dt) {
        // HIT FLASH TIMER
        if (hitTimer > 0f) {
            hitTimer -= dt;
            if (hitTimer < 0f) hitTimer = 0f;
            }

        // stun timer update
        if (stunTimer > 0f) {
            stunTimer -= dt;
            if (stunTimer < 0f) stunTimer = 0f;
        }

            float baseSpeed = this.speed * this.speedModifier;
            float currentSpeed = isStunned() ? 0f : baseSpeed;
            float dx = 0f, dy = 0f;

            if (Gdx.input.isKeyPressed(keybinds.getKey("Left"))) dx -= currentSpeed * dt;
            if (Gdx.input.isKeyPressed(keybinds.getKey("Right"))) dx += currentSpeed * dt;
            if (Gdx.input.isKeyPressed(keybinds.getKey("Down"))) dy -= currentSpeed * dt;
            if (Gdx.input.isKeyPressed(keybinds.getKey("Up"))) dy += currentSpeed * dt;



            boolean moving = (dx != 0f || dy != 0f);

            // Sprint trigger: set modifier to 3 for 0.25s on Shift press
            if (moving && (Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) || Gdx.input.isKeyJustPressed(Input.Keys.SHIFT_RIGHT))
                && !sprinting && this.hasFins) {
                if (this.energy >= 20f) {
                    MusicManager.getMoveSound().stop();
                    MusicManager.getSprintSound().play();
                    sprinting = true;
                    sprintTimer = 0f;
                    speed = 300f;
                    setEnergy(this.energy - 20f);
                } else {
                    verifyEnergyLevel(20); // will play MusicManager.getNoEnergySound()
                }
            }
            if (sprinting) {
                sprintTimer += dt;
                if (sprintTimer >= SPRINT_TIME) {
                    sprinting = false;
                    speed = 100f; // back to normal
                }
            }

            if (moving) {
                MusicManager.getMoveSound().play();
                // keep diagonal speed consistent
                if (dx != 0f && dy != 0f) {
                    float inv = 1f / (float) Math.sqrt(2);
                    dx *= inv;
                    dy *= inv;
                }
                posX += dx;
                posY += dy;

                if (dx > 0) facingRight = true;
                else if (dx < 0) facingRight = false;

                stateTime += dt;

                // prevent going above water surface
                float maxY = fr.deepDiver.Main.MAX_DIVER_Y;
                float minX = 0f;
                float maxX = Gdx.graphics.getWidth() - width;
                posX = Math.min(Math.max(posX, minX), maxX);
                posY = Math.min(posY, maxY);
            }

            bestDepth = Math.max(bestDepth, getDepth());

            if (bestDepth > bestDepthGlobal) {
                bestDepthGlobal = bestDepth;
                prefs.putFloat("bestDepthGlobal", bestDepthGlobal);
                prefs.flush();
            }

        }


        @Override
        public void draw (SpriteBatch batch){
            // APPLY RED FLASH
            if (hitTimer > 0f) {
                batch.setColor(1f, 0f, 0f, 1f);
            }

            TextureRegion frame = (stateTime > 0f) ? swimAnim.getKeyFrame(stateTime, true) : idleFrame;

            // draw flipped when facing left using negative width
            float drawX = facingRight ? posX : posX + width;
            float drawW = facingRight ? width : -width;
            batch.draw(frame, drawX, posY, drawW, height);

            // Reset color
            batch.setColor(1f, 1f, 1f, 1f);
        }

        @Override
        public void dispose () {
            if (sheet != null) sheet.dispose();
        }

        // Optional helpers
        public float getDepth () {
            return Math.abs(getPosY() / 10f);
        }

        public void calcOxygen () {
            if (this.getPosY() < 0f) {
                if (this.isHasBottle()) {
                    if (this.getOxygen() > 0f) {
                        if (this.getDepth() <= 30) {
                            this.setOxygen(this.getOxygen() - (0.0075f));
                        } else {
                            this.setOxygen(this.getOxygen() - (0.0075f * Math.abs(this.getDepth()) / 30f));
                        }
                    } else {
                        this.setOxygen(0f);
                        // start to decrement health instead
                        takeHit(0.3f);
                    }
                } else {
                    if (this.getOxygen() > 0f) {
                        if (this.getDepth() <= 30) {
                            this.setOxygen(this.getOxygen() - (0.015f));
                        } else {
                            this.setOxygen(this.getOxygen() - (0.015f * Math.abs(this.getDepth()) / 30f));
                        }
                    } else {
                        this.setOxygen(0f);
                        // start to decrement health instead
                        takeHit(0.3f);
                    }
                }
            } else this.setOxygen(100f);
        }

        public void verifySuffocation () {
            if (this.getOxygen() < 10) {
                MusicManager.getSuffocateSound().play();
            } else {
                MusicManager.getSuffocateSound().stop();
            }
        }

        public void calcEnergy () {
            // energy system
            if (this.getEnergy() < 100f) {
                this.setEnergy(this.getEnergy() + 0.01f);
            }
        }

        public void verifyEnergyLevel ( int energyNeededLevel){
            if (this.getEnergy() < energyNeededLevel) {
                MusicManager.getNoEnergySound().play();
            }
        }

        public void incrementHealth () {
            // increment health if isn't full but superior of 0 and has oxygen yet
            if (this.getHealth() < 100f && this.getHealth() > 0 && this.getOxygen() > 0f) {
                this.setHealth(this.getHealth() + 0.005f);
            }
        }

        public Rectangle getBounds () {
            float shrinkFactor = 0.5f; // 50% of the original size
            float offsetX = width * (1 - shrinkFactor) / 2f;
            float offsetY = height * (1 - shrinkFactor) / 2f;

            return new Rectangle(posX + offsetX, posY + offsetY,
                width * shrinkFactor, height * shrinkFactor);
        }

        public void applyStun ( float seconds){
            // Longer remaining stun (prevents micro-resets)
            if (seconds > stunTimer) stunTimer = seconds;
        }

        public boolean isStunned () {
            return stunTimer > 0f;
        }

    public void getRandomBonus() {
        int num = getRandomNum();
        switch (num) {
            case 0:
                this.setMoney(this.getMoney() + 1);
                System.out.println("Got 1 Coin");
                UserInterface.showBonus("coin");
                break;
            case 1:
                if (this.energy < 85f) {
                    this.setEnergy(this.getEnergy() + 15f);
                } else {
                    this.setEnergy(100f);
                }
                System.out.println("Got 15 Energy");
                UserInterface.showBonus("energy");
                break;
            case 2:
                if (this.oxygen < 85f) {
                    this.setOxygen(this.getOxygen() + 15f);
                } else {
                    this.setOxygen(100f);
                }
                System.out.println("Got 15 O2");
                UserInterface.showBonus("oxygen");
                break;
            case 3:
                if (this.health < 85f) {
                    this.setHealth(this.getHealth() + 15f);
                } else {
                    this.setHealth(100f);
                }
                System.out.println("Got 15 HP");
                UserInterface.showBonus("health");
                break;
        }
    }

    public int getRandomNum() {
        Random random = new Random();
        if (this.health < 100) {
            return random.nextInt(4);
        } else return random.nextInt(3);
    }
    }
