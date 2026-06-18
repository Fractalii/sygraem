package io.fracta.sygraem;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.FitViewport;
import io.fracta.sygraem.cards.humans.KingArthur;
import io.fracta.sygraem.cards.zommes.ZeNecromancer;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter implements InputProcessor {
    private SpriteBatch batch;
    private Texture image;
    private Texture select;
    private Table table;
    private FitViewport extendViewport;
    private OrthographicCamera camera;
    private Stage stage;
    private Label cardName;
    private Label cardDescription;
    private Label cost;
    private Label attack;
    private Label health;
    private Label resource1;
    private Label resource2;
    private Label winScreen;
    private TextButton turnEndButton;
    private TextButton getMoney;
    private TextButton getCards;
    private final Image cardImage = new Image();
    private Skin skin;
    private boolean gameStarted = false;
    private Group selectScreen;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 1920, 1080);
        //Gdx.input.setInputProcessor(this);
        image = new Texture("field.png");
        //table = new Table(this);
        extendViewport = new FitViewport(1920, 1080);
        stage = new Stage(extendViewport, batch);
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(this);
        inputMultiplexer.addProcessor(stage);
        Gdx.input.setInputProcessor(inputMultiplexer);
        //Label.LabelStyle style = new Label.LabelStyle();
        //style.font = new BitmapFont(Gdx.files.internal("ui/font.fnt"));
        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));

        //TextureAtlas ta = new TextureAtlas("ui/uiskin.pack");
        //skin.addRegions(ta);

        select = new Texture("select.png");

        ImageButton zogmeButton = new ImageButton(new SpriteDrawable(new Sprite(new Texture("necromancer.png"))));
        zogmeButton.setPosition(500, 500);
        zogmeButton.setSize(200,200);
        Label zogmeLabel = new Label("The Great Enemy of the good men has returned with his army of the undead and will destroy anyone on his way", skin);
        zogmeLabel.setWrap(true);
        zogmeLabel.setFontScale(2);
        zogmeLabel.setPosition(200, 600);
        zogmeLabel.setSize(300, 0);

        ImageButton humansButton = new ImageButton(new SpriteDrawable(new Sprite(new Texture("kingarthur.png"))));
        humansButton.setPosition(1000, 500);
        humansButton.setSize(200,200);
        Label humanLabel = new Label("The Great King of Celts will protect his land by any cost\nHis powerful sword Excalibur will help him", skin);
        humanLabel.setWrap(true);
        humanLabel.setFontScale(2);
        humanLabel.setPosition(1200, 600);
        humanLabel.setSize(300, 0);

        Label choose = new Label("Choose your leader wisely", skin);
        choose.setPosition(620, 800);
        choose.setFontScale(3);

        zogmeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                leaderSelected(new ZeNecromancer(), new KingArthur());
            }
        });

        humansButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                leaderSelected(new KingArthur(), new ZeNecromancer());
            }
        });

        selectScreen = new Group();
        selectScreen.addActor(zogmeButton);
        selectScreen.addActor(humansButton);
        selectScreen.addActor(choose);
        selectScreen.addActor(zogmeLabel);
        selectScreen.addActor(humanLabel);

        stage.addActor(selectScreen);

    }

    @Override
    public void render() {
        //ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        extendViewport.apply();
        //batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(image, 0, 0);
        if (!gameStarted)
            batch.draw(select,0,0);
        if (table != null)
            table.RenderCards(batch);
        batch.end();
        stage.act();
        stage.draw();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
        select.dispose();
        if (table != null)
            table.dispose();
        stage.dispose();
    }

    public void youLoose() {
        winScreen.setText("YOU LOST");
    }
    public void youWin() {
        winScreen.setText("YOU WON");
    }
    public void set1Resource(int res) {
        resource1.setText(res);
    }
    public void set2Resource(int res) {
        resource2.setText(res);
    }
    public void leaderSelected(Leader leader1, Leader leader2) {
        selectScreen.setVisible(false);

        table = new Table(this, leader1, leader2);
        resource1 = new Label(String.valueOf(table.getPlayer1Money()),skin);
        resource1.setPosition(50,200);
        resource2 = new Label(String.valueOf(table.getPlayer2Money()),skin);
        resource2.setPosition(50,1036);

        cardName = new Label("",skin);
        cardDescription = new Label("", skin);
        winScreen = new Label("",skin);
        winScreen.setPosition(600, 500);
        winScreen.setFontScale(10);
        //cardName.setSize(2, 5F);
        //cardName.setScale(0.1F);
        cardName.setPosition(-50, 280);
        cardName.setFontScale(3);
        cardDescription.setPosition(-30, -20);
        cardDescription.setSize(180,0);
        cardDescription.setWrap(true);
        cardDescription.setColor(Color.BLACK);
        cardDescription.setFontScale(1.3f);
        cost = new Label("",skin);
        cost.setPosition(-35, 230);
        cost.setFontScale(2.5f);
        attack = new Label("",skin);
        attack.setPosition(167, 55);
        attack.setFontScale(2.5f);
        attack.setColor(Color.BLACK);
        health = new Label("",skin);
        health.setPosition(-30, 55);
        health.setFontScale(2.5f);

        turnEndButton = new TextButton("End Turn", skin);
        turnEndButton.setSize(100,70);

        getMoney = new TextButton("Get Money", skin);
        getMoney.setSize(100,40);
        getMoney.setVisible(false);
        getCards = new TextButton("Get Cards", skin);
        getCards.setSize(100,40);
        getCards.setVisible(false);

        //simulationButton1 = new TextButton("Start Simulation", skin);
        cardImage.setSize(250,333);
        cardImage.setPosition(-50, -80);

        Group group = new Group();
        group.addActor(cardImage);
        group.addActor(cardName);
        group.addActor(cost);
        group.addActor(attack);
        group.addActor(health);
        group.addActor(cardDescription);
        //group.addActor(turnEndButton);
        //group.setScale(0.02f, 0.02f);
        group.setPosition(1600,500);

        turnEndButton.setPosition(1600, 300);
        getMoney.setPosition(1600, 250);
        getCards.setPosition(1600, 200);

        //simulationButton1.setPosition(1600, 350);
        turnEndButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                //Gdx.graphics.setContinuousRendering(false);
                if (!table.isInputBlocked()) {
                    turnEndButton.setVisible(false);
                    table.blockInput();
                    table.Simulate();
                    getCards.setVisible(true);
                    getMoney.setVisible(true);
                }
                //Gdx.graphics.setContinuousRendering(true);
            }
        });

        getMoney.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                table.addPlayer1Money();
                getCards.setVisible(false);
                getMoney.setVisible(false);
                resource1.setText(String.valueOf(table.getPlayer1Money()));
                turnEndButton.setVisible(true);
            }
        });

        getCards.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                table.addPlayer1Cards();
                getCards.setVisible(false);
                getMoney.setVisible(false);
                turnEndButton.setVisible(true);
            }
        });

        //simulationButton1.addListener(new ClickListener() {
        //    @Override
        //    public void clicked(InputEvent e, float x, float y) {
        //table.blockInput();
        //table.Simulate1();
        //table.unlockInput();
        //    }
        //});
        stage.addActor(winScreen);
        stage.addActor(group);
        stage.addActor(turnEndButton);
        stage.addActor(getMoney);
        stage.addActor(getCards);
        stage.addActor(resource1);
        stage.addActor(resource2);
        //stage.addActor(simulationButton1);
        //Label cardName = new Label("ЯРТА", new Skin("ui/uiskin.json"));
        //stage.addActor(cardName);
        gameStarted = true;
    }

    @Override
    public void resize(int width, int height) {
        extendViewport.update(width, height);
    }

    @Override
    public boolean keyDown(int keycode) {
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (gameStarted) {
            Vector3 touchPos = new Vector3(screenX, screenY, 0);
            camera.unproject(touchPos);
            Vector2 touch = new Vector2(touchPos.x, touchPos.y);
            Card selectedCard = table.lookCard(touch);
            if (selectedCard != null) {
                //System.out.println(selectedCard.getName());
                cardImage.setDrawable(new SpriteDrawable(new Sprite(selectedCard.getImage())));
                cardName.setText(selectedCard.getName());
                cardDescription.setText(selectedCard.getDescription());
                if (selectedCard instanceof PlayableCard)
                    cost.setText(((PlayableCard) selectedCard).getPrice());
                else
                    cost.setText("");
                if (selectedCard instanceof UnitCard)
                    attack.setText(((UnitCard) selectedCard).getAttack());
                else
                    attack.setText("");
                if (selectedCard instanceof IAlive)
                    health.setText(((IAlive) selectedCard).getHealth());
                else
                    health.setText("");

            }
            resource1.setText(String.valueOf(table.getPlayer1Money()));
            resource2.setText(String.valueOf(table.getPlayer2Money()));
            //System.out.println(String.valueOf(touch.x) + " "+ String.valueOf(touch.y));
        }
        return false;

    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }
}
