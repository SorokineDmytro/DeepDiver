package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import fr.deepDiver.Diver;
import fr.deepDiver.Main;
import fr.deepDiver.UserInteface.keybinds.KeybindManager;

import java.util.Map;

import static fr.deepDiver.UserInteface.ButtonFactory.createSelectBox;

public class IntroScreen implements Screen {

    private SpriteBatch spriteBatch;
    private BitmapFont font;
    private Stage stage;
    private Texture backgroundTexture;
    private Main main;

    private TextButton mainMenuButton;
    private TextButton secondButton;

    private Label firstLabel;

    private String firstParagraph =
        "Écoute bien, jeune plongeur aventurier.\n" +
            "Sous la surface tranquille, l'océan dissimule des royaumes que peu ont eu la chance d'admirer.\n" +
            "Dans ces profondeurs, la lumière se fait rare, mais chaque ombre raconte une histoire millénaire.\n" +
            "Les récifs s'étendent comme des cathédrales vivantes, et les courants portent les murmures de créatures oubliées.\n";

    private String secondParagraph =
        "Très bien, explorateur. Il est temps d'apprendre à survivre là-dessous.\n" +
            "Pour te déplacer dans les eaux profondes, utilise les touches Z, Q, S et D.\n" +
            "Si tu veux accélérer et échapper à un courant ou à une créature, appuie sur la touche Shift.\n" +
            "Lorsque tu trouves un harpon ou un artefact, utilise la barre Espace pour attaquer ou interagir.\n" +
            "Garde toujours un oeil sur ton oxygène : TAB pour remplir ta bouteille si tu possèdes une bouteille d'oxygene\n";

    private Boolean isSecond = false;


    private float textTimer = 0f;  // Timer pour l'animation
    private float textSpeed = 0.05f; // Intervalle entre chaque caractère
    private int charIndex = 0;


    public IntroScreen(Main main, SpriteBatch game, UserInterface hud, Diver diver, MusicManager music, KeybindManager keybindManager) {
        this.spriteBatch = game;
        this.main = main;
        this.stage = new Stage(new ScreenViewport());
    }

    @Override
    public void show() {

        font = new BitmapFont(Gdx.files.internal("fonts/pixel.fnt")); //Création d'une police d'ecriture
        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.BLACK); //Attribution de couleur et style de l'ecriture
        font.getData().setScale(0.5f); //Zoom de la police d'ecriture


        //Creations de nos labels
        firstLabel = new Label("", labelStyle);
        firstLabel.setWrap(true);
        firstLabel.setWidth(550);
        firstLabel.setAlignment(com.badlogic.gdx.utils.Align.topLeft);

        firstLabel.setPosition(
            Gdx.graphics.getWidth() / 2f - firstLabel.getWidth() / 2f + 175,
            Gdx.graphics.getHeight() / 2f + 300
        );


        stage.addActor(firstLabel);

        // Bouton
        ButtonFactory buttonFactory = new ButtonFactory(font, Color.DARK_GRAY, Color.LIGHT_GRAY);
        secondButton = buttonFactory.createButton("Continuer");
        mainMenuButton = buttonFactory.createButton("Commencer");

        secondButton.setPosition(
            Gdx.graphics.getWidth() / 2f - secondButton.getWidth() / 2f + 500,
            Gdx.graphics.getHeight() / 2f - 300
        );

        mainMenuButton.setPosition(
            Gdx.graphics.getWidth() / 2f - mainMenuButton.getWidth() / 2f + 500,
            Gdx.graphics.getHeight() / 2f - 300
        );
        stage.addActor(secondButton);
        stage.addActor(mainMenuButton);
        stage.addActor(secondButton);
        secondButton.setVisible(true);
        mainMenuButton.setVisible(false);

        ButtonFactory.addClickListener(secondButton, () -> {
            isSecond = true;         // Passe au deuxieme paragraphe
            charIndex = 0;            // Reinitialise l'animation lettre par lettre
            firstLabel.setText("");
            stage.clear();// Efface le texte affiché du premier paragraphe
        });

        //condition pour le bouton continuer
        if (isSecond) {
            secondButton.setVisible(false);
            mainMenuButton.setVisible(true);
        }
        //evenement d'appui sur le bouton "Commencer"
        ButtonFactory.addClickListener(mainMenuButton, () -> {
            main.setMenu(true);
            main.setState(Main.GameState.MENU);
        });

        Gdx.input.setInputProcessor(stage);

        //Appelle la methode render
        render(1);
    }

    public Stage getStage() {
        return stage;
    }

    @Override
    public void render(float delta) {
        if (stage == null) return;
        //Affichage du background d'introduction
        if (backgroundTexture == null) {
            backgroundTexture = new Texture("Screen/introScreen.png");
        }

        //Animation texte selon le nombre de FPS (delta)
        textTimer += delta;
        String currentParagraph = isSecond ? secondParagraph : firstParagraph;
        if (charIndex < currentParagraph.length() && textTimer >= textSpeed) {
            textTimer = 0f;
            charIndex++;
            firstLabel.setText(currentParagraph.substring(0, charIndex));
        }
        //Dessine le fond(spritebatch.draw) et dessine les elements (stage.draw)
        spriteBatch.begin();
        spriteBatch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        spriteBatch.end();

        stage.draw();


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
        if (backgroundTexture != null) {
            backgroundTexture.dispose();
        }
    }
}
