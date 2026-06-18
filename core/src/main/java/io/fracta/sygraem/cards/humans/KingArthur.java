package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.CardRow;
import io.fracta.sygraem.Leader;
import io.fracta.sygraem.Table;

public class KingArthur extends Leader {
    public KingArthur() {
        super("King Arthur", "Summons his sword, which deals 15 piercing damage", Table.Fractions.PEOPLE, "kingarthur.png", 32);
    }

    @Override
    public void leaderAction(CardRow row) {
        Excalibur ex = new Excalibur();
        //row.getBoard().addCard(ex);
        ex.setRow(row.getBoard().getFirstRow());
    }
}
