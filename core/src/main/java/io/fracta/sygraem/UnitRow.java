package io.fracta.sygraem;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;

public class UnitRow extends GameRow {
    private float boost = 1;
    private int bonus = 0;
    private EventCard eventCard;
    public UnitRow(Vector2 position, Board board) {
        super(position, board);
    }
    public void setEventCard(EventCard eventCard) {
        if (this.eventCard != null)
            this.eventCard.setRow(this.getBoard().getSecretRow());
        this.eventCard = eventCard;
        eventCard.setPosition(getBounds().x - 100, getBounds().y);
    }
    public void doEvent() {
        if (eventCard != null)
            eventCard.action(this.getBoard());
    }

    public void addBonus(int bonus) {
        this.bonus += bonus;
    }
    public void addBoost(float boost) {
        this.boost = Math.min(this.boost * boost, 2);
    }
    public void resetEffects() {
        bonus = 0;
        boost = 1;
    }
    public float getBoost() {
        return boost;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public void renderCards(Batch batch) {
        if (eventCard != null)
            eventCard.render(batch);
        super.renderCards(batch);
    }

    @Override
    public PlayableCard lookCard(Vector2 pos) {
        PlayableCard card = super.lookCard(pos);
        if (card == null && eventCard != null && eventCard.getBounds().contains(pos))
            return eventCard;
        return card;
    }
}
