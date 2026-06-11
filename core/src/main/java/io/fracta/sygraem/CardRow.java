package io.fracta.sygraem;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Random;

public class CardRow {
    private final ArrayList<PlayableCard> cards = new ArrayList<>();
    //private Vector2 position;
    //private boolean isHidden = false;
    //private int count = 0;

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

    public void Update() {
        for(int i = 0; i < cards.size(); i++) {
            cards.get(i).setPosition(bounds.x + i * 100, bounds.y);
        }
    }
    public void renderCards(Batch batch) {
        cards.forEach(card -> card.render(batch));
    }

    /*public void setPosition(Vector2 position) {
        this.position = position;
    }*/

    public Vector2 getPosition() {
        return new Vector2(bounds.x, bounds.y);
    }

    public int getCount() {
        return cards.size();
    }
    //public void plusCount() {
    //    count += 1;
    //}

    //public void minusCount() {
    //    count -= 1;
    //}

    public boolean isHand() {
        return isHand;
    }

    /*public void hide() {
        isHidden = true;
    }*/
    public void addCard(PlayableCard card) {
        cards.add(card);
        Update();
    }
    public void removeCard(PlayableCard card) {
        cards.remove(card);
        Update();
    }
    public void dispose() {
        cards.forEach(Card::dispose);
    }
    public Board getBoard() {
        return board;
    }
    /*public void resetCount() {
        count = 0;
    }*/

    public Rectangle getBounds() {
        return bounds;
    }
    public PlayableCard getRandomCard() {
        return cards.get(new Random().nextInt(cards.size()));
    }
    public boolean hasCards() {
        return !cards.isEmpty();
    }
    public ArrayList<PlayableCard> getCards() {
        return new ArrayList<>(cards);
    }
    public PlayableCard lookCard(Vector2 pos) {
        for (PlayableCard card: cards) {
            if (card.getBounds().contains(pos))
                return card;
        }
        return null;
    }
}
