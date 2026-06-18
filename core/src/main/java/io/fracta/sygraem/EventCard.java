package io.fracta.sygraem;

public abstract class EventCard extends PlayableCard{

    //private boolean isNegative;
    public EventCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image, price);
    }

    @Override
    public abstract void action(Board board);

    /*@Override
    public void setRow(CardRow row) {
        if (row instanceof UnitRow) {
            if (this.row != null)
                this.getRow().minusCount();
            this.row = row;
            ((UnitRow)this.row).setEventCard(this);
            //super.setPosition(row.getPosition().x - 100, row.getPosition().y);
            //row.plusCount();
        }
        else
            super.setRow(row);
    }*/
}
