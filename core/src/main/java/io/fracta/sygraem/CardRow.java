package io.fracta.sygraem;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

public class CardRow {
    //private ArrayList<Card> cards = new ArrayList<>();
    //private Vector2 position;
    //private boolean isHidden = false;
    private int count = 0;

    private final Rectangle bounds = new Rectangle();
    //private boolean isPlayable = false;
    private boolean isHand = false;

    private final Board board;
    public CardRow(Vector2 position, Board board, boolean isHand) {
        this(position, board);
        this.isHand = isHand;
    }
    public CardRow(Vector2 position, Board board) {
        this.bounds.setPosition(position);
        bounds.setSize(950, 120);
        this.board = board;
    }

    /*public void Update() {
        for(int i = 0; i < cards.size(); i++) {
            cards.get(i).setPosition(position.x + i * 90, position.y);
        }
        /*cards.forEach(card -> {

            card.setPosition(position.x, position.y);
        });*/
    //}
    /*public void renderCards(Batch batch) {
        if (!isHidden)
            cards.forEach(card -> card.render(batch));
    }*/

    /*public void setPosition(Vector2 position) {
        this.position = position;
    }*/

    public Vector2 getPosition() {
        return new Vector2(bounds.x, bounds.y);
    }

    public int getCount() {
        return count;
    }
    public void plusCount() {
        count += 1;
    }

    public void minusCount() {
        count -= 1;
    }

    public boolean isHand() {
        return isHand;
    }

    /*public void hide() {
        isHidden = true;
    }*/
    /*public void addCard(Card card) {
        cards.add(card);
        Update();
    }*/
    /*public void dispose() {
        cards.forEach(Card::dispose);
    }*/
    public Board getBoard() {
        return board;
    }
    public void resetCount() {
        count = 0;
    }

    public Rectangle getBounds() {
        return bounds;
    }
}
