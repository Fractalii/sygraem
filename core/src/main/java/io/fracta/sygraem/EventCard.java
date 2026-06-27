package io.fracta.sygraem;

import java.util.Random;

public abstract class EventCard extends PlayableCard{

    //private boolean isNegative;
    public EventCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image, price);
    }

    @Override public CardRow selectAIRow(Board self, Board opponent) {
        return new Random().nextBoolean() ? opponent.getFirstRow() : opponent.getSecondRow();
    }
    @Override
    protected void onRowAssigned(CardRow row) {
        if (row instanceof UnitRow)
            ((UnitRow)row).setEventCard(this);
        else
            super.onRowAssigned(row);
    }
    @Override public boolean canBePlacedOn(CardRow row, Board owner, Board opponent) {
        return opponent.hasRow(row) && row instanceof UnitRow;
    }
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
