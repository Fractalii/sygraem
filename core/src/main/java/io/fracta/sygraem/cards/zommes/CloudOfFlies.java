package io.fracta.sygraem.cards.zommes;

import io.fracta.sygraem.*;

public class CloudOfFlies extends EventCard {
    public CloudOfFlies() {
        super("Cloud of flies", "Decreases attack of the enemy's row by 1", Table.Fractions.ZOGME, "cloudofflies.png", 1);
    }

    @Override
    public void action(Board board) {
        ((UnitRow)this.getRow()).addBonus(-1);
    }
}
