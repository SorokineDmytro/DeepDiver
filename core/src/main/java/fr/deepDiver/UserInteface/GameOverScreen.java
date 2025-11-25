package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.scenes.scene2d.Stage;
import fr.deepDiver.Diver;
import fr.deepDiver.Main;

public class GameOverScreen implements Screen {

    private SpriteBatch batch;
    private BitmapFont font;
    private Texture overBackground;
    private Stage stage;
    private Diver diver;
    private Main main;

    private float finalScore;
    private float bestScore;

    public GameOverScreen(Diver diver, Main main) {
        this.diver = diver;
        this.finalScore = diver.getDepth();
        this.main = main;

        batch = new SpriteBatch();
        overBackground = new Texture("Screen/deep_diver_GO.png");

        Preferences prefs = Gdx.app.getPreferences("DeepDiverPrefs");


        bestScore = prefs.getFloat("bestScore", 0);


        if (finalScore > bestScore) {
            bestScore = finalScore;
            prefs.putFloat("bestScore", bestScore);
            prefs.flush();
        }

    }
    public void drawGameOverScreen() {

        batch.begin();
        BitmapFont font = new BitmapFont(Gdx.files.internal("fonts/pixel.fnt"));
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)){
            main.setState(Main.GameState.MENU);
            System.out.println("test");
        }
        batch.draw(overBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        font.draw(batch, "GAME OVER", 300, 350);
        font.draw(batch, String.format("Score : %.2f m", diver.getBestDepth()), 300, 300);
        font.draw(batch, String.format("Best Score : %.2f m", diver.getBestDepthGlobal()), 300, 250);
        font.draw(batch, "ESC pour revenir au menu", 300, 150);
        batch.end();



    }
    @Override
    public void show() {
        font = new BitmapFont();
        font.getData().setScale(2);

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 0.5f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        // Background
        batch.draw(overBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());




        batch.end();

        stage.act(delta);
        stage.draw();
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void resize(int width, int height) {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        overBackground.dispose();
        stage.dispose();
    }


}
