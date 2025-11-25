package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import fr.deepDiver.Diver;
import fr.deepDiver.Main;

public class UserInterface {

    private final Label metricsLabel, heartLabel, oxygenLabel, coinsLabel, energyLabel, highScoreLabel;
    private final Label finsPriceLabel, tridentPriceLabel, bottlePriceLabel;
    private final Sprite heartSprite, oxygenSprite, coinsSprite, energySprite;

    private final int FINS_PRICE = 5;
    private final int TRIDENT_PRICE = 5;
    private final int BOTTLE_PRICE = 5;
    private final int REFILL_PRICE = 5;

    private final Main main;
    private final Diver diver;

    // Buttons (unlocked/locked)
    private final ImageButton finsButton, finsLocked;
    private final Button unlockedStatsFins;
    private final Button unlockedStatsTrident;

    private static Button gotHealth;
    private static Button gotOxygen;
    private static Button gotEnergy;
    private static Button gotCoin;

    private final Button unlockedStatsBottle;
    private final ImageButton tridentButton, tridentLocked;
    private final ImageButton bottleButton, bottleLocked;
    private final ImageButton refillButton, refillLocked;

    // One price group per item (+ its own coin image)
    private final HorizontalGroup finsPriceGroup;
    private final HorizontalGroup tridentPriceGroup;
    private final HorizontalGroup bottlePriceGroup;
    private final Image finsCoinIcon;
    private final Image tridentCoinIcon;
    private final Image bottleCoinIcon;

    private final MusicManager musicManager;
    private boolean finsUnlockedPlayed = false;
    private boolean tridentUnlockedPlayed = false;
    private boolean bottleUnlockedPlayed = false;


    public UserInterface(Main main, Stage stage, Diver diver, MusicManager musicManager) {
        this.musicManager = musicManager;
        BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/pixel.fnt"));
        Label.LabelStyle style = new Label.LabelStyle(font, Color.BLACK);
        Label.LabelStyle white = new Label.LabelStyle(font, Color.WHITE);

        this.main = main;
        this.diver = diver;

        // Labels
        metricsLabel = new Label("", white);
        heartLabel = new Label("", style);
        oxygenLabel = new Label("", style);
        energyLabel = new Label("", style);
        coinsLabel = new Label("", style);
        highScoreLabel = new Label("", white);

        // Values label
        finsPriceLabel = new Label(String.valueOf(FINS_PRICE), white);
        tridentPriceLabel = new Label(String.valueOf(TRIDENT_PRICE), white);
        bottlePriceLabel = new Label(String.valueOf(BOTTLE_PRICE), white);

        // Zoom Font
        oxygenLabel.setFontScale(0.75F);
        finsPriceLabel.setFontScale(0.75F);
        tridentPriceLabel.setFontScale(0.75F);
        bottlePriceLabel.setFontScale(0.75F);
        highScoreLabel.setFontScale(0.75F);
        heartLabel.setFontScale(0.75F);
        energyLabel.setFontScale(0.75F);

        //Position fixed HUD labels
        coinsLabel.setColor(Color.BLACK);

        // HUD Sprites
        heartSprite = createHUDSprite("HUD/heart.png", 25, 50, 100, 100);
        oxygenSprite = createHUDSprite("HUD/oxygen.png", 25, 125, 100, 100);
        energySprite = createHUDSprite("HUD/energy.png", 25, 200, 100, 100);
        coinsSprite = createHUDSprite("HUD/coins.png", 1150, 25, 100, 100);

        //Center labels inside sprites
        centerLabelInSprite(heartLabel, heartSprite);
        centerLabelInSprite(oxygenLabel, oxygenSprite);
        centerLabelInSprite(energyLabel, energySprite);
        centerLabelInSprite(coinsLabel, coinsSprite);

        // Style du bouton
        ButtonFactory buttonFactory = new ButtonFactory(font, Color.DARK_GRAY, Color.LIGHT_GRAY);

        // Declaration et initialisation de nos boutons
        finsButton = buttonFactory.createImageButton("HUD/fins.png");
        finsLocked = buttonFactory.createImageButton("HUD/finslocked.png");
        tridentButton = buttonFactory.createImageButton("HUD/trident.png");
        tridentLocked = buttonFactory.createImageButton("HUD/tridentlocked.png");
        bottleButton = buttonFactory.createImageButton("HUD/O2.png");
        bottleLocked = buttonFactory.createImageButton("HUD/O2locked.png");
        refillButton = buttonFactory.createImageButton("HUD/refill.png");
        refillLocked = buttonFactory.createImageButton("HUD/refilllocked.png");
        unlockedStatsFins = buttonFactory.createUnlocked("Debloqué", "HUD/fins.png");
        unlockedStatsTrident = buttonFactory.createUnlocked("Debloqué", "HUD/trident.png");
        unlockedStatsBottle = buttonFactory.createUnlocked("Debloqué", "HUD/O2.png");

        gotHealth = buttonFactory.gotBonusButton("+15 HP", "HUD/heart.png");
        gotOxygen = buttonFactory.gotBonusButton("+15 O2", "HUD/oxygen.png");
        gotEnergy = buttonFactory.gotBonusButton("+15 E", "HUD/energy.png");
        gotCoin = buttonFactory.gotBonusButton("+1 Coin", "HUD/coins.png");

        //Taille des éléments
        finsButton.setSize(200, 200);
        finsLocked.setSize(200, 200);
        tridentButton.setSize(200, 200);
        tridentLocked.setSize(200, 200);
        unlockedStatsFins.setSize(185, 50);
        unlockedStatsTrident.setSize(185, 50);
        unlockedStatsBottle.setSize(185, 50);

        gotHealth.setSize(185, 50);
        gotOxygen.setSize(185, 50);
        gotEnergy.setSize(185, 50);
        gotCoin.setSize(185, 50);

        refillButton.setSize(125, 125);
        refillLocked.setSize(125, 125);
        bottleButton.setSize(200, 200);
        bottleLocked.setSize(200, 200);


        //Positionnement de nos éléments
        unlockedStatsBottle.setPosition(1050, 650);
        unlockedStatsTrident.setPosition(1050, 650);
        unlockedStatsFins.setPosition(1050, 650);

        gotHealth.setPosition(1050, 650);
        gotOxygen.setPosition(1050, 650);
        gotEnergy.setPosition(1050, 650);
        gotCoin.setPosition(1050, 650);

        refillButton.setPosition(1140, 100);
        refillLocked.setPosition(1140, 100);
        bottleButton.setPosition(Gdx.graphics.getWidth() / 1.5f - bottleButton.getWidth() / 1f, 275);
        bottleLocked.setPosition(Gdx.graphics.getWidth() / 1.5f - bottleLocked.getWidth() / 1f, 275);
        tridentButton.setPosition(Gdx.graphics.getWidth() / 2f - tridentButton.getWidth() / 2f, 275);
        tridentLocked.setPosition(Gdx.graphics.getWidth() / 2f - tridentLocked.getWidth() / 2f, 275);
        finsButton.setPosition(Gdx.graphics.getWidth() / 2.5f - finsButton.getWidth() / 2.5f, 275);
        finsLocked.setPosition(Gdx.graphics.getWidth() / 2.5f - finsLocked.getWidth() / 2.5f, 275);


        // Groupe de prix + Sprite
        finsCoinIcon = new Image(new Texture("HUD/coinsLabel.png"));
        tridentCoinIcon = new Image(new Texture("HUD/coinsLabel.png"));
        bottleCoinIcon = new Image(new Texture("HUD/coinsLabel.png"));

        finsPriceGroup = buildPriceGroup(finsPriceLabel, finsCoinIcon);
        tridentPriceGroup = buildPriceGroup(tridentPriceLabel, tridentCoinIcon);
        bottlePriceGroup = buildPriceGroup(bottlePriceLabel, bottleCoinIcon);



        // Ajouts de nos éléments dans notre stage


        stage.addActor(refillButton);
        stage.addActor(refillLocked);
        stage.addActor(unlockedStatsFins);
        stage.addActor(unlockedStatsTrident);
        stage.addActor(unlockedStatsBottle);

        stage.addActor(gotHealth);
        stage.addActor(gotOxygen);
        stage.addActor(gotEnergy);
        stage.addActor(gotCoin);


        stage.addActor(bottleButton);
        stage.addActor(bottleLocked);
        stage.addActor(tridentButton);
        stage.addActor(tridentLocked);
        stage.addActor(finsButton);
        stage.addActor(finsLocked);
        stage.addActor(metricsLabel);
        stage.addActor(highScoreLabel);
        stage.addActor(heartLabel);
        stage.addActor(oxygenLabel);
        stage.addActor(energyLabel);
        stage.addActor(coinsLabel);
        stage.addActor(finsPriceGroup);
        stage.addActor(tridentPriceGroup);
        stage.addActor(bottlePriceGroup);

        // Désactivé visuellement par default
        finsButton.setVisible(false);
        finsLocked.setVisible(false);
        tridentButton.setVisible(false);
        tridentLocked.setVisible(false);
        bottleButton.setVisible(false);
        bottleLocked.setVisible(false);
        refillButton.setVisible(false);
        refillLocked.setVisible(false);
        unlockedStatsFins.setVisible(false);
        unlockedStatsTrident.setVisible(false);
        unlockedStatsBottle.setVisible(false);

        gotHealth.setVisible(false);
        gotOxygen.setVisible(false);
        gotEnergy.setVisible(false);
        gotCoin.setVisible(false);

        finsPriceGroup.setVisible(false);
        tridentPriceGroup.setVisible(false);
        bottlePriceGroup.setVisible(false);

        // Evenements des boutons
        ButtonFactory.addClickListener(finsButton, () -> {
            if (diver.getMoney() >= FINS_PRICE && !diver.isHasFins()) {
                MusicManager.getCoinSpendSound().stop();
                MusicManager.getCoinSpendSound().play();
                diver.setMoney(diver.getMoney() - FINS_PRICE);
                diver.setHasFins(true);
                diver.setTexture("Diver/diver_2.png");
                diver.setSpeed(100f);
            }
        });

        ButtonFactory.addClickListener(tridentButton, () -> {
            if (diver.getMoney() >= TRIDENT_PRICE && diver.isHasFins() && !diver.isHasTrident()) {
                MusicManager.getCoinSpendSound().stop();
                MusicManager.getCoinSpendSound().play();
                diver.setMoney(diver.getMoney() - TRIDENT_PRICE);
                diver.setHasTrident(true);
                diver.setTexture("Diver/diver_3.png");
            }
        });

        ButtonFactory.addClickListener(bottleButton, () -> {
            if (diver.getMoney() >= BOTTLE_PRICE && diver.isHasFins() && diver.isHasTrident() && !diver.isHasBottle()) {
                MusicManager.getCoinSpendSound().stop();
                MusicManager.getCoinSpendSound().play();
                diver.setMoney(diver.getMoney() - BOTTLE_PRICE);
                diver.setHasBottle(true);
                diver.setTexture("Diver/diver_4.png");
            }
        });

        ButtonFactory.addClickListener(refillButton, () -> {
            if (diver.isHasBottle() && diver.getMoney() >= REFILL_PRICE) {
                MusicManager.getRefillSound().play();
                diver.setMoney(diver.getMoney() - REFILL_PRICE);
                diver.setOxygen(100f);
            }
        });


        Gdx.input.setInputProcessor(stage);
    }

    //Methode pour creer des HUD (Sprite)
    private Sprite createHUDSprite(String path, float x, float y, float w, float h) {
        Sprite s = new Sprite(new Texture(path));
        s.setSize(w, h);
        s.setPosition(x, y);
        return s;
    }

    //Methode pour centrer le label dans le sprite
    private void centerLabelInSprite(Label label, Sprite sprite) {
        label.setSize(sprite.getWidth(), sprite.getHeight());
        label.setPosition(sprite.getX(), sprite.getY());
        label.setAlignment(Align.center);
    }

    //Methode de regroupement du prix et labels
    private HorizontalGroup buildPriceGroup(Label priceLabel, Image coinIcon) {
        HorizontalGroup g = new HorizontalGroup();
        g.space(4f);
        g.pad(0);
        g.align(Align.center);
        g.addActor(priceLabel);
        g.addActor(coinIcon);
        g.setSize(g.getPrefWidth(), g.getPrefHeight());
        return g;
    }

    //Methode d'attribution des prix
    private void setPrice(ImageButton refButton, HorizontalGroup priceGroup, Label priceLabel, int price) {
        priceLabel.setText(Integer.toString(price));

        priceGroup.invalidate();
        priceGroup.layout();
        float prefW = priceGroup.getPrefWidth();
        float prefH = priceGroup.getPrefHeight();
        priceGroup.setSize(prefW, prefH);

        float x = refButton.getX() + (refButton.getWidth() - prefW) / 2f;
        float y = refButton.getY() - refButton.getHeight() + 260f; // above the button
        priceGroup.setPosition(x, y);
        priceGroup.setVisible(true);
    }

    public void update(float depth, String heartValue, String oxygenValue, String coinsValue, String energyValue, String Highscore) {
        Main.GameState state = main.getState();

        if (state == Main.GameState.MENU || state == Main.GameState.GAME_OVER) {
            clearLabels();
            setShopVisible(false);

            return;
        }

        metricsLabel.setText("Profondeur: " + (int) depth + " m");
        metricsLabel.setPosition(20f, 680f);
        heartLabel.setText(heartValue);
        oxygenLabel.setText(oxygenValue);
        coinsLabel.setText(coinsValue);
        energyLabel.setText(energyValue);
        highScoreLabel.setText("Highscore: " + (int) diver.getBestDepthGlobal() + "m");
        highScoreLabel.setPosition(20f, 640f);


        boolean onSurface = diver.getPosY() == 0;
        boolean canBuyFins = diver.getMoney() >= FINS_PRICE;
        boolean canBuyTrident = diver.isHasFins() && diver.getMoney() >= TRIDENT_PRICE;
        boolean canBuyBottle = diver.isHasFins() && diver.isHasTrident() && diver.getMoney() >= BOTTLE_PRICE;

        if (onSurface) {
            setShopVisible(true);

            // Prix et visibilité des fins
            if (!diver.isHasFins()) {
                finsButton.setVisible(canBuyFins);
                finsLocked.setVisible(!canBuyFins);
                ImageButton finsRef = finsButton.isVisible() ? finsButton : finsLocked;
                setPrice(finsRef, finsPriceGroup, finsPriceLabel, FINS_PRICE);
            } else {
                finsButton.setVisible(false);
                finsLocked.setVisible(false);
                finsPriceGroup.setVisible(false);
            }

            // Prix et visibilité du Harpon
            if (!diver.isHasTrident()) {
                tridentButton.setVisible(canBuyTrident);
                tridentLocked.setVisible(!canBuyTrident);
                ImageButton triRef = tridentButton.isVisible() ? tridentButton : tridentLocked;
                setPrice(triRef, tridentPriceGroup, tridentPriceLabel, TRIDENT_PRICE);
            } else {
                tridentButton.setVisible(false);
                tridentLocked.setVisible(false);
                tridentPriceGroup.setVisible(false);
            }

            // Prix et visibilité des Oxygen Bottle
            if (!diver.isHasBottle()) {
                bottleButton.setVisible(canBuyBottle);
                bottleLocked.setVisible(!canBuyBottle);
                ImageButton botRef = bottleButton.isVisible() ? bottleButton : bottleLocked;
                setPrice(botRef, bottlePriceGroup, bottlePriceLabel, BOTTLE_PRICE);
            } else {
                bottleButton.setVisible(false);
                bottleLocked.setVisible(false);
                bottlePriceGroup.setVisible(false);
            }

        } else {
            setShopVisible(false);
        }


        //SI Diver possède pas Fins et += de 5 OR, affiche achievments Palmes
        if (!diver.isHasFins() && diver.getMoney() >= FINS_PRICE) {
            if (!finsUnlockedPlayed) {
                musicManager.getAchievments().play();
                finsUnlockedPlayed = true;
            }
            unlockedStatsFins.setVisible(true);}
        else{ unlockedStatsFins.setVisible(false); }

        //SI Diver possède deja Fins et += de 5 OR, affiche achievments Tridents
        if (diver.isHasFins() && diver.getMoney() >= TRIDENT_PRICE) {
            if (!tridentUnlockedPlayed) {
            musicManager.getAchievments().play();
            tridentUnlockedPlayed = true;
            }
            unlockedStatsTrident.setVisible(true);
        }
        else {unlockedStatsTrident.setVisible(false);}

        //SI Diver possède deja Trident et += de 5 OR, affiche achievments Bottle Oxygen
        if (diver.isHasTrident() && diver.getMoney() >= BOTTLE_PRICE) {
            if (!bottleUnlockedPlayed) {
                musicManager.getAchievments().play();
                bottleUnlockedPlayed = true;
            }
            unlockedStatsBottle.setVisible(true);
        }
        else {unlockedStatsBottle.setVisible(false);}


        // Si Diver possède 5 or, il peut refill son Oxygen
        if (diver.isHasBottle()) {
            if (diver.getMoney() >= 5) {
                refillLocked.setVisible(false);
                refillButton.setVisible(true);
            } else {
                refillLocked.setVisible(true);
                refillButton.setVisible(false);
            }
        }
    }

    //Methode pour clear les labels
    private void clearLabels() {
        metricsLabel.setText("");
        heartLabel.setText("");
        oxygenLabel.setText("");
        coinsLabel.setText("");
        energyLabel.setText("");
    }

    //Methode d'affichages du shop
    private void setShopVisible(boolean visible) {
        finsButton.setVisible(visible && finsButton.isVisible());
        finsLocked.setVisible(visible && finsLocked.isVisible());
        tridentButton.setVisible(visible && tridentButton.isVisible());
        tridentLocked.setVisible(visible && tridentLocked.isVisible());
        bottleButton.setVisible(visible && bottleButton.isVisible());
        bottleLocked.setVisible(visible && bottleLocked.isVisible());

        finsPriceGroup.setVisible(visible && !diver.isHasFins());
        tridentPriceGroup.setVisible(visible && !diver.isHasTrident());
        bottlePriceGroup.setVisible(visible && !diver.isHasBottle());
    }

    //Methode permettant l'affichages des bonus obtenues
    public static void showBonus(String bonusType) {
        switch (bonusType) {
            case "health":
                gotHealth.clearActions();

                gotHealth.addAction(Actions.sequence(
                    Actions.show(),
                    Actions.delay(3f),
                    Actions.hide()
                ));
                break;
            case "oxygen":
                gotOxygen.clearActions();

                gotOxygen.addAction(Actions.sequence(
                    Actions.show(),
                    Actions.delay(3f),
                    Actions.hide()
                ));
                break;
            case "energy":
                gotEnergy.clearActions();

                gotEnergy.addAction(Actions.sequence(
                    Actions.show(),
                    Actions.delay(3f),
                    Actions.hide()
                ));
                break;
            case "coin":
                gotCoin.clearActions();

                gotCoin.addAction(Actions.sequence(
                    Actions.show(),
                    Actions.delay(3f),
                    Actions.hide()
                ));
                break;
        }
    }

    public Sprite getHeartSprite() {
        return heartSprite;
    }

    public Sprite getOxygenSprite() {
        return oxygenSprite;
    }

    public Sprite getCoinsSprite() {
        return coinsSprite;
    }

    public Sprite getEnergySprite() {
        return energySprite;
    }

    public void dispose() {
        heartSprite.getTexture().dispose();
        oxygenSprite.getTexture().dispose();
        coinsSprite.getTexture().dispose();
        energySprite.getTexture().dispose();
    }
}
