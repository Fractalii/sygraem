package io.fracta.sygraem.cards.zommes;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.StructureCard;
import io.fracta.sygraem.Table;

public class Zraveyard extends StructureCard {
    public Zraveyard() {
        super("Zraveyard", "Gives additional card every turn", Table.Fractions.ZOGME, "zraveyard.jpg", 4);
    }

    @Override
    public void action(Board enemy) {
        try {
            this.getRow().getBoard().getRandomCard();
        }
        catch (IllegalArgumentException ex) {}
    }
}
