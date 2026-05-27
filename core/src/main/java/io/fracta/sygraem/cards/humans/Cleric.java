package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.*;

public class Cleric extends UnitCard {
    public Cleric() {
        super("Cleric", "Deals x2 damage upon unholy creatures", Table.Fractions.PEOPLE, "cleric.jpeg", 3, 5, 4);
    }

    @Override
    public void dealDamage(IAlive enemy) {
        if (((Card)enemy).getFraction() == Table.Fractions.ZOGME)
            enemy.getDamage(getAttack() * 2);
        else
            super.dealDamage(enemy);
    }
}
