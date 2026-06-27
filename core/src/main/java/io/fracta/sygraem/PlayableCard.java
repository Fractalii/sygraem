package io.fracta.sygraem;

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
        onRowAssigned(row);

    }

    protected void onRowAssigned(CardRow row) {
        row.addCard(this);
    }
    public CardRow getRow() {
        return row;
    }
    public int getPrice() {
        return price;
    }
    public abstract void action(Board enemy);
    public abstract CardRow selectAIRow(Board self, Board opponent);
    public abstract boolean canBePlacedOn(CardRow row, Board owner, Board opponent);
}
