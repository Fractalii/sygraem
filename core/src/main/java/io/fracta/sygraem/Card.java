package io.fracta.sygraem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public abstract class Card {
    private final String name;
    private final String description;
    private final Table.Fractions fraction;
    private final Texture image;
    private final static Texture back = new Texture("cardFront.png");
    private final Vector2 position = new Vector2(0,0);
    private final Rectangle bounds = new Rectangle();
    private Vector2 newPosition = new Vector2(0,0);
    //private boolean isMoving = false;
    private final Vector2 direction = new Vector2();

    public Card(String name, String description, Table.Fractions fraction, String image) {
        this.name = name;
        this.description = description;
        this.fraction = fraction;
        this.image = combineTextures(back,new Texture(image));
        bounds.setSize(90, 120);
    }

    public void render(Batch batch) {
        if (isMoving()) {
            float delta = Gdx.graphics.getDeltaTime();

            direction.set(newPosition).sub(position);
            float distance = direction.len();
            if (distance > 10) {
                direction.nor();
                position.mulAdd(direction, 2000 * delta);
            } else
                position.set(newPosition);
        }

        batch.draw(image, position.x, position.y,
            bounds.width,bounds.height);
    }
    public void setPosition(float x, float y) {
        //position.set(x, y);
        //bounds = new Rectangle(x, y, 90, 120);
        bounds.setPosition(x, y);
        newPosition.x = x;
        newPosition.y = y;
    }
    public void dispose() {
        image.dispose();
        back.dispose();
    }
    public String getName() {
        return name;
    }
    public static Texture combineTextures(Texture texture1, Texture texture2) {
        texture1.getTextureData().prepare();
        Pixmap pixmap1 = texture1.getTextureData().consumePixmap();

        texture2.getTextureData().prepare();
        Pixmap pixmap2 = texture2.getTextureData().consumePixmap();
        pixmap1.drawPixmap(pixmap2, 0, 0);
        pixmap1.drawPixmap(
            pixmap2,
            0, 0,
            pixmap2.getWidth(), pixmap2.getHeight(),
            0, 0,
            700,
            933
        );
        texture1.getTextureData().prepare();
        pixmap1.drawPixmap(texture1.getTextureData().consumePixmap(), 0, 0);
        Texture textureResult = new Texture(pixmap1);

        pixmap1.dispose();
        pixmap2.dispose();

        return textureResult;
    }
    public Texture getImage() {
        return image;
    }
    public void visualMove(Vector2 pos) {
        newPosition = pos;
    }
    public Vector2 getPosition() {
        return new Vector2(bounds.x, bounds.y);
    }
    public boolean isMoving() {
        return position.x != newPosition.x || position.y != newPosition.y;
    }
    public Table.Fractions getFraction() {
        return fraction;
    }
    public String getDescription() {
        return description;
    }
    public boolean contains(Vector2 pos) {
        return bounds.contains(pos);
    }
}
