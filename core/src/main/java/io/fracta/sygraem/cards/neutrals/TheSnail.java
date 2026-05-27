package io.fracta.sygraem.cards.neutrals;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.Table;
import io.fracta.sygraem.UnitCard;

public class TheSnail extends UnitCard {
    public TheSnail() {
        super("The Snail", "The giant snail found near the Ocean may be used as a shield by different armies", Table.Fractions.NEUTRAL, "thesnail.png", 4, 15, 0);
    }

    @Override
    public void action(Board enemy) {

    }
}
