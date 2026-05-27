package io.fracta.sygraem;

import com.badlogic.gdx.graphics.Texture;

public abstract class PlayableCard extends Card {
    private final int price;
    protected CardRow row;

    public PlayableCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image);
        this.price = price;
    }
    public void setRow(CardRow row) {
        //if (this.row != null)
            //this.row.minusCount();
        this.row = row;
        super.setPosition(row.getPosition().x + row.getCount() * 100, row.getPosition().y);
        row.plusCount();
    }
    public CardRow getRow() {
        return row;
    }
    public int getPrice() {
        return price;
    }
    public abstract void action(Board enemy);
}
