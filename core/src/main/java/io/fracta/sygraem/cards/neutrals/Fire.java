package io.fracta.sygraem.cards.neutrals;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.EventCard;
import io.fracta.sygraem.Table;
import io.fracta.sygraem.UnitRow;

public class Fire extends EventCard {
    public Fire() {
        super("Fire", "Halves the row's attack", Table.Fractions.NEUTRAL, "fire.jpg", 3);
    }

    @Override
    public void action(Board board) {
        ((UnitRow)this.getRow()).addBoost(0.5f);
    }
}
