package io.fracta.sygraem.cards.zommes;

import io.fracta.sygraem.*;

public class Plague extends EventCard {
    public Plague() {
        super("Plague", "Every turn deals 2 damage to every unit in the enemy's row", Table.Fractions.ZOGME, "plague.png", 6);
    }

    @Override
    public void action(Board board) {
        for (PlayableCard card: getRow().getCards()) {
            ((IAlive)card).getDamage(2);
        }
    }
}
