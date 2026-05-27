package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.Table;
import io.fracta.sygraem.UnitCard;
import io.fracta.sygraem.UnitRow;

public class BannerMan extends UnitCard {
    public BannerMan() {
        super("Bannerman", "Doubles the row's attack", Table.Fractions.PEOPLE, "bannerman.png", 3, 4, 1);
    }
    @Override
    public void action(Board enemy) {
        ((UnitRow)this.getRow()).addBoost(2);
        super.action(enemy);
    }
}
