package io.fracta.sygraem;

import com.badlogic.gdx.graphics.Texture;

public abstract class PlayableCard extends Card {
    private final int price;
    private CardRow row;

    public PlayableCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image);
        this.price = price;
    }
    public void setRow(CardRow row) {
        //if (this.row != null)
            //this.row.minusCount();
        if (this.row != null)
            this.row.removeCard(this);
        this.row = row;
        if (this instanceof EventCard && this.row instanceof UnitRow)
            ((UnitRow)this.row).setEventCard((EventCard) this);
        else this.row.addCard(this);

    }
    public CardRow getRow() {
        return row;
    }
    public int getPrice() {
        return price;
    }
    public abstract void action(Board enemy);
}
