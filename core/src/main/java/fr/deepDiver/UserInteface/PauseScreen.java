package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import fr.deepDiver.Main;

import java.awt.*;

public class PauseScreen implements Screen {
    private SpriteBatch batch3;
    private BitmapFont font;
    private ButtonFactory Button;
    private Stage stage3;
    private Main main;
    private MenuScreen menu;

    public PauseScreen(SpriteBatch game, Main main, MenuScreen menu) {
        this.batch3 = game;
        this.main = main;
        this.menu = menu;
    }

    @Override
    public void show() {
        font = new BitmapFont();
        font.getData().setScale(2);
        stage3 = new Stage(new ScreenViewport());

        ;

    }

    @Override
    public void render(float delta) {

        // Rendu du texte
        GlyphLayout layout = new GlyphLayout();
        layout.setText(font, "PAUSED");
        float xPaused = Gdx.graphics.getWidth() / 2f - layout.width / 2f;
        float yPaused = Gdx.graphics.getHeight() / 2f + layout.height / 2f;

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)){
            main.setState(Main.GameState.MENU);
            System.out.println("test");
        }

        batch3.begin();
        font.draw(batch3, layout, xPaused, yPaused);

        layout.setText(font, "Press P to Resume or ESC to menu");
        float xResume = Gdx.graphics.getWidth() / 2f - layout.width / 2f;
        float yResume = Gdx.graphics.getHeight() / 2f - 40;
        font.draw(batch3, layout, xResume, yResume);
        batch3.end();

        stage3.act(delta);
        stage3.draw();

    }


    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void resize(int width, int height) {
        stage3.getViewport().update(width, height, true);
    }
    @Override
    public void hide() {}
    @Override
    public void dispose() {
        font.dispose();
        stage3.dispose();
    }

    public InputProcessor getStage() {
        return stage3;
    }
}
