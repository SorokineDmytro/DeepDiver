package fr.deepDiver.UserInteface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class ButtonFactory {

    private BitmapFont font;
    private Color colorUp;
    private Color colorDown;
    private ImageButton imgButton;
    private TextButton textButton;
    private Skin skin;

    public ButtonFactory(BitmapFont font, Color colorUp, Color colorDown) {
        this.font = font;
        this.colorUp = colorUp;
        this.colorDown = colorDown;
    }

    public TextButton createButton(String text) {
        int width = 200;
        int height = 60;

        // Pixmap pour l'état "up"
        Pixmap pixmapUp = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmapUp.setColor(colorUp);
        pixmapUp.fill();

        // Pixmap pour l'état "down"
        Pixmap pixmapDown = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmapDown.setColor(colorDown);
        pixmapDown.fill();

        // Convertir en texture
        Texture buttonUpTex = new Texture(pixmapUp);
        Texture buttonDownTex = new Texture(pixmapDown);
        pixmapUp.dispose();
        pixmapDown.dispose();

        // Créer le style
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = new TextureRegionDrawable(new TextureRegion(buttonUpTex));
        style.down = new TextureRegionDrawable(new TextureRegion(buttonDownTex));
        style.font = font;
        style.fontColor = Color.WHITE;

        // Créer le bouton
        TextButton button = new TextButton(text, style);
        button.pad(20);

        return button;
    }

    public TextButton gotBonusButton(String text, String path) {
        int width = 200;
        int height = 60;

        Pixmap pixmapUp = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmapUp.setColor(colorUp);
        pixmapUp.fill();


        Texture buttonUpTex = new Texture(pixmapUp);
        pixmapUp.dispose();

        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = new TextureRegionDrawable(new TextureRegion(buttonUpTex));
        style.font = font;
        style.fontColor = Color.WHITE;

        TextButton button = new TextButton("", style);
        button.pad(10);

        Texture iconTex = new Texture(Gdx.files.internal(path));
        Image icon = new Image(iconTex);
        icon.setSize(32, 32);

        Label label = new Label(text, new Label.LabelStyle(font, Color.WHITE));

        Table table = new Table();
        table.add(icon).size(64, 64).padRight(10);
        table.add(label).padRight(10);;

        button.add(table).expand();

        return button;
    }

    public TextButton createUnlocked(String text, String path) {
        int width = 200;
        int height = 60;

        Pixmap pixmapUp = new Pixmap(width, height, Pixmap.Format.RGBA8888);
        pixmapUp.setColor(colorUp);
        pixmapUp.fill();


        Texture buttonUpTex = new Texture(pixmapUp);
        pixmapUp.dispose();

        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = new TextureRegionDrawable(new TextureRegion(buttonUpTex));
        style.font = font;
        style.fontColor = Color.WHITE;

        TextButton button = new TextButton("", style);
        button.pad(10);

        Texture iconTex = new Texture(Gdx.files.internal(path));
        Image icon = new Image(iconTex);
        icon.setSize(32, 32);

        Label label = new Label(text, new Label.LabelStyle(font, Color.WHITE));

        Table table = new Table();
        table.add(icon).size(44, 64).padRight(10);
        table.add(label);

        button.add(table).expand();

        return button;
    }


    public ImageButton createImageButton(String imagePath) {

        Texture texture = new Texture(imagePath);
        TextureRegionDrawable drawable = new TextureRegionDrawable(new TextureRegion(texture));
        ImageButton imgButton = new ImageButton(drawable);
        imgButton.setSize(200, 60);

        return imgButton;
    }

    public static void addClickListener(Actor actor, Runnable action) {
        actor.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                action.run();
            }
        });
    }


    public static SelectBox<String> createSelectBox(String... items) {
        BitmapFont font = new BitmapFont();

        TextureRegionDrawable boxBackground = new TextureRegionDrawable(new TextureRegion(makeColorTexture(Color.DARK_GRAY)));
        TextureRegionDrawable listSelection = new TextureRegionDrawable(new TextureRegion(makeColorTexture(Color.GRAY)));


        List.ListStyle listStyle = new List.ListStyle();
        listStyle.font = font;
        listStyle.fontColorSelected = Color.WHITE;
        listStyle.fontColorUnselected = Color.LIGHT_GRAY;
        listStyle.selection = listSelection;


        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        SelectBox.SelectBoxStyle style = new SelectBox.SelectBoxStyle();

        style.font = font;
        style.fontColor = Color.WHITE;
        style.background = boxBackground;
        style.scrollStyle = scrollStyle;
        style.listStyle = listStyle;

        SelectBox<String> selectBox = new SelectBox<>(style);
        selectBox.setItems(items);

        return selectBox;
    }

    private static Texture makeColorTexture(Color color) {
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pm.setColor(color);
        pm.fill();
        Texture t = new Texture(pm);
        pm.dispose();
        return t;
    }

}
