package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import fr.deepDiver.Diver;
import fr.deepDiver.Main;
import fr.deepDiver.UserInteface.keybinds.KeybindManager;
import java.util.Map;

public class MenuScreen implements Screen {
    private SpriteBatch batch3;
    private BitmapFont font;
    private Stage stage;
    private Texture menuBackground;
    private Main main;
    private UserInterface hud;
    private Diver diver;
    private MusicManager music;
    private boolean isOptions = false;
    private KeybindManager keybindManager;
    private boolean waitingForKey = false;
    private String keyToRebind = null;
    private TextButton menuButton;
    private ImageButton muteButton, unmuteButton;
    private Label Highscore;
    public MenuScreen(Main main, SpriteBatch game, UserInterface hud,  Diver diver, MusicManager music, KeybindManager keybindManager) {
        this.batch3 = game;
        this.main = main;
        this.hud = hud;
        this.diver = diver;
        this.music = music;
        this.keybindManager = keybindManager;
    }

    @Override
    public void show() {

        BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/pixel.fnt"));
        Label.LabelStyle style = new Label.LabelStyle(font, Color.BLACK);
        font.getData().setScale(1);
        stage = new Stage(new ScreenViewport());
        Highscore = new Label("zedfihugozsefdikugh", style);
        Highscore.setText("Votre meilleur score: " + (int) diver.getBestDepthGlobal() + "m");
        Highscore.setFontScale(1.5F);
        Highscore.setPosition(Gdx.graphics.getWidth() / 2f - Highscore.getWidth() / 2f - 150,
            Gdx.graphics.getHeight() / 2f + 160);
        stage.addActor(Highscore);

        //Creation de boutons
        ButtonFactory buttonFactory = new ButtonFactory(font, Color.DARK_GRAY, Color.LIGHT_GRAY);
        TextButton playButton = buttonFactory.createButton("Jouer");
        TextButton quitButton = buttonFactory.createButton("Quitter");
        TextButton settingsButton = buttonFactory.createButton("Paramètres");
        menuButton = buttonFactory.createButton("Menu principal");
        muteButton = buttonFactory.createImageButton("HUD/mute.png");
        unmuteButton = buttonFactory.createImageButton("HUD/unmute.png");
        menuBackground = new Texture("Screen/deep_diver.png");

        //Positionnement de boutons
        playButton.setPosition(
            Gdx.graphics.getWidth() / 2f - playButton.getWidth() / 2f,
            Gdx.graphics.getHeight() / 2f + 40
        );

        menuButton.setPosition(
            Gdx.graphics.getWidth() / 2f - playButton.getWidth() / 2f,
            Gdx.graphics.getHeight() / 2f - 260
        );
        muteButton.setPosition(1200,650);
        muteButton.setSize(50, 50);
        unmuteButton.setPosition(1200,650);
        unmuteButton.setSize(50, 50);

        quitButton.setPosition(
            Gdx.graphics.getWidth() / 2f - quitButton.getWidth() / 2f,
            Gdx.graphics.getHeight() / 2f - 160
        );

        settingsButton.setPosition(
            Gdx.graphics.getWidth() / 2f - quitButton.getWidth() / 2f,
            Gdx.graphics.getHeight() / 2f - 60
        );

        //Implementations des boutons dans notre stage
        stage.addActor(playButton);
        stage.addActor(quitButton);
        stage.addActor(settingsButton);
        stage.addActor(muteButton);
        stage.addActor(unmuteButton);
        stage.addActor(menuButton);

        muteButton.setVisible(false);
        menuButton.setVisible(false);

        // Evenements des boutons
        ButtonFactory.addClickListener(playButton, () -> {
            main.setMenu(false);
            diver.setTexture("Diver/diver_1.png");
            main.setState(Main.GameState.PLAYING);
            main.restartGame();
        });
        ButtonFactory.addClickListener(menuButton, () -> {
            main.setMenu(true);
            isOptions = false;
            main.setState(Main.GameState.MENU);
            options(isOptions, playButton, quitButton, settingsButton,  menuButton);
        });


        ButtonFactory.addClickListener(settingsButton, () -> {
            main.setMenu(false);
            isOptions = true;
            options(isOptions, playButton, quitButton, settingsButton,  menuButton);
        });

        ButtonFactory.addClickListener(muteButton, () -> {
            muteButton.setVisible(false);
            unmuteButton.setVisible(true);
            music.setMuted(false);
        });

        ButtonFactory.addClickListener(unmuteButton, () -> {
            muteButton.setVisible(true);
            unmuteButton.setVisible(false);
            music.setMuted(true);
        });

        ButtonFactory.addClickListener(quitButton, () -> {
            Gdx.app.exit();
        });
        Gdx.input.setInputProcessor(stage);
    }

    public Stage getStage() {
        return stage;
    }

    public void options(boolean isOptions, TextButton playButton, TextButton quitButton, TextButton settingsButton, TextButton menuButton) {
        Label.LabelStyle style = new Label.LabelStyle(font, Color.WHITE);
        if (isOptions) {
            if (playButton != null) playButton.setVisible(false);
            if (settingsButton != null) settingsButton.setVisible(false);
            if (quitButton != null) quitButton.setVisible(false);
            if (menuButton != null) menuButton.setVisible(true);
            showKeybindMenu(menuButton);

        }
        else{
            playButton.setVisible(true);
            settingsButton.setVisible(true);
            quitButton.setVisible(true);
            menuButton.setVisible(false);
            System.out.println("desactivé");
            stage.clear();
            show();

        }
    }

    //methodes pour l'attributions des touches
    private void showKeybindMenu(TextButton menuButton) {
        BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/pixel.fnt"));
        Label.LabelStyle style = new Label.LabelStyle(font, Color.BLACK);
        float startY = Gdx.graphics.getHeight() / 2f + 100;
        float spacing = 60;

        for (Map.Entry<String, Integer> entry : keybindManager.getAll().entrySet()) {
            String action = entry.getKey();
            int keycode = entry.getValue();

            Label label = new Label(action + " :", style);
            TextButton keyButton = new TextButton(Input.Keys.toString(keycode), new TextButton.TextButtonStyle(
                null, null, null, font
            ));

            label.setPosition(Gdx.graphics.getWidth() / 2f - 200, startY);
            keyButton.setPosition(Gdx.graphics.getWidth() / 2f, startY - 10);
            keyButton.setSize(150, 40);

            // Event si joueur clique, il peut entre une touche
            ButtonFactory.addClickListener(keyButton, () -> {
                waitingForKey = true;
                keyToRebind = action;
                keyButton.setText("Appuyez...");
            });

            stage.addActor(label);
            stage.addActor(keyButton);

            startY -= spacing;
        }


    }



    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        batch3.begin();
        batch3.draw(menuBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch3.end();
        stage.act(delta);
        stage.draw();

        //Attente d'une nouvelle touche
        if (waitingForKey) {
            for (int key = 0; key < Input.Keys.MAX_KEYCODE; key++) {
                if (Gdx.input.isKeyJustPressed(key)) {
                    if(Gdx.input.isKeyJustPressed(Input.Keys.P)){
                        return;
                    }
                    keybindManager.setKey(keyToRebind, key);
                    System.out.println("Nouvelle touche pour " + keyToRebind + " : " + Input.Keys.toString(key));
                    waitingForKey = false;
                    keyToRebind = null;
                    stage.clear();
                    options(isOptions, null, null, null, menuButton );
                    stage.addActor(menuButton);
                    stage.addActor(muteButton);
                    stage.addActor(unmuteButton);
                    break;
                }
            }
        }


    }


    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
        font.dispose();
        menuBackground.dispose();
    }
}
