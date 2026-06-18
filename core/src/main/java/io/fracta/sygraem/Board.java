package io.fracta.sygraem;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Board {
    private final UnitRow firstRow;
    private final UnitRow secondRow;
    private final GameRow thirdRow;
    private final CardRow secretRow;
    private final Leader leader;
    private final CardRow hand;
    //private final ArrayList<PlayableCard> cards;
    private final Random random = new Random();
    private final CardRow baseRow;

    public Board(Leader leader, ArrayList<PlayableCard> cards, boolean isEnemy, Vector2 position1, Vector2 position2, Vector2 position3, Vector2 position4) {
        this.leader = leader;
        firstRow = new UnitRow(position1, this);
        secondRow = new UnitRow(position2, this);
        thirdRow = new GameRow(position3, this);
        hand = new CardRow(position4, this,true);
        if (isEnemy)
            baseRow = new CardRow(new Vector2(100,1100),this,false);
        else
            baseRow = new CardRow(new Vector2(100,-200),this,false);
        secretRow = new CardRow(new Vector2(1000,-200),this,false);
        cards.forEach(card -> card.setRow(baseRow));
        //firstRow.addCard(cards.get(0));
        //firstRow.addCard(cards.get(3));
        //secondRow.addCard(cards.get(1));
        //thirdRow.addCard(cards.get(2));

        //cards.get(0).setRow(firstRow);
        //cards.get(3).setRow(firstRow);
        //cards.get(1).setRow(secondRow);
        //cards.get(2).setRow(thirdRow);

        //if (isEnemy)
        //    hand.hide();
        //firstRow.setPosition(position1);
        //secondRow.setPosition(position2);
        //thirdRow.setPosition(position3);
        //hand.setPosition(position4);

        getRandomCard();
        getRandomCard();
        getRandomCard();
        //getRowCards(baseRow).get(random.nextInt(getRowCards(baseRow).size())).setRow(hand);
    }

    /*public Board() {
        firstRow = new UnitRow();
        secondRow = new UnitRow();
        thirdRow = new CardRow();
        hand = new CardRow();
    }*/

    public void renderRows(Batch batch) {
        firstRow.renderCards(batch);
        secondRow.renderCards(batch);
        thirdRow.renderCards(batch);
        hand.renderCards(batch);
        baseRow.renderCards(batch);
        secretRow.renderCards(batch);
        //cards.forEach(card -> card.render(batch));
        leader.render(batch);
    }
    //public void setRowPositions(float x, float y/*Vector2 position1, Vector2 position2, Vector2 position3, Vector2 position4*/) {
    //    firstRow.setPosition(new Vector2(x, y));
    //    firstRow.addCard(new Card());
    //    firstRow.Update();
        /*secondRow.setPosition(position2);
        thirdRow.setPosition(position3);
    //    hand.setPosition(position4);*/
    //}
    public void dispose() {
        firstRow.dispose();
        secondRow.dispose();
        thirdRow.dispose();
        hand.dispose();
        secretRow.dispose();
        baseRow.dispose();
        //cards.forEach(Card::dispose);
    }
    public Card lookCard(Vector2 pos) {
        if (leader.contains(pos))
            return leader;
        PlayableCard card;
        card = hand.lookCard(pos);
        if (card == null) {
            card = firstRow.lookCard(pos);
            if (card == null) {
                card = secondRow.lookCard(pos);
                if (card == null)
                    card = thirdRow.lookCard(pos);
            }
        }
        return card;
    }

    public CardRow lookRow(Vector2 touchPos) {
        if (firstRow.getBounds().contains(touchPos)) {
            return firstRow;
        } else if (secondRow.getBounds().contains(touchPos)) {
            return secondRow;
        } else if (thirdRow.getBounds().contains(touchPos)) {
            return thirdRow;
        } else if (hand.getBounds().contains(touchPos)) {
            return hand;
        }
        return null;
    }
    /*public ArrayList<PlayableCard> getRowCards(CardRow row) {
        ArrayList<PlayableCard> nullCards = new ArrayList<>();
        for (PlayableCard card: cards) {
            if (card.getRow() == row) {
                nullCards.add(card);
            }
        }
        return nullCards;
    }*/

    public void placeCard(CardRow row, PlayableCard card) {
        if (leader.getMoney() >= card.getPrice()) {
            //CardRow oldRow = card.getRow();
            card.setRow(row);
            //orderCards(oldRow);
            leader.reduceMoney(card.getPrice());
        }
    }
    public void Simulate1(Board enemy) {
        firstRow.resetEffects();
        firstRow.doEvent();


        //for (PlayableCard card: getRowCards(firstRow)) {
        //    card.action(enemy);
            //moveDelay();
            //new Thread(this::moveDelay);
        //}
        firstRow.simulate(enemy);
        moveDelay();
    }
    public void Simulate23(Board enemy) {
        secondRow.resetEffects();
        secondRow.doEvent();

        //for (PlayableCard card: getRowCards(secondRow)) {
        //    card.action(enemy);
            //new Thread(this::moveDelay);
        //}
        secondRow.simulate(enemy);

        //getRowCards(thirdRow).forEach(card -> card.action(enemy));
        thirdRow.simulate(enemy);
        moveDelay();
    }

    public IAlive getTarget() {
        if (firstRow.hasCards())
            return (UnitCard)firstRow.getRandomCard();
        else if (secondRow.hasCards())
            return (UnitCard)secondRow.getRandomCard();
        return leader;
    }

    public void playCards(Board player) {
        for (PlayableCard card: hand.getCards()) {
            if (leader.getMoney() >= card.getPrice()) {
                if (card instanceof StructureCard) {
                    placeCard(thirdRow, card);
                }
                else {
                    int row = random.nextInt(2);
                    if (card instanceof EventCard) {
                        if (row == 0)
                            placeCard(player.getFirstRow(), card);
                        else
                            placeCard(player.getSecondRow(), card);
                    } else {
                        if (row == 0)
                            placeCard(firstRow, card);
                        else
                            placeCard(secondRow, card);
                    }
                }
                moveDelay();
            }
        }
    }
    public CardRow getBaseRow() {
        return baseRow;
    }
    private void moveDelay() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            //e.printStackTrace();
        }
    }

    public Leader getLeader() {
        return leader;
    }

    public void getRandomCard() {
        if (hand.getCount() < 9)
            baseRow.getRandomCard().setRow(hand);
    }

    public UnitRow getFirstRow() {
        return firstRow;
    }

    public UnitRow getSecondRow() {
        return secondRow;
    }

    public CardRow getHand() {
        return hand;
    }
    public CardRow getThirdRow() {
        return thirdRow;
    }
    /*public void orderCards(CardRow row) {
        row.resetCount();
        for (PlayableCard card2: getRowCards(row)) {
            card2.setRow(row);
        }
    }*/
    public void turnEndCards() {
        try {
            getRandomCard();
            getRandomCard();
        }
        catch (IllegalArgumentException ex) {
            turnEndMoney();
        }
    }
    public void turnEndMoney() {
        getLeader().addMoney(3);
    }
    public CardRow getSecretRow() {
        return secretRow;
    }

}
