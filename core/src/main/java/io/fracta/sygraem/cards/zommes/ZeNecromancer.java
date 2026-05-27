package io.fracta.sygraem.cards.zommes;

import io.fracta.sygraem.*;

import java.util.ArrayList;

public class ZeNecromancer extends Leader {
    public ZeNecromancer() {
        super("Ze Necromancer", "The evil leader of the dead\nResurrects up 3 three random units with half of their health", Table.Fractions.ZOGME, "necromancer.png", 50);
    }

    @Override
    public void leaderAction(CardRow row) {
        ArrayList<PlayableCard> freeCards = row.getBoard().getRowCards(row.getBoard().getBaseRow());
        freeCards.addAll(row.getBoard().getRowCards(row.getBoard().getHand()));
        int counter = 0;
        for (PlayableCard card: freeCards) {
            if (card instanceof UnitCard) {
                ((UnitCard) card).getDamage(((UnitCard) card).getMaxHealth() / 2);
                card.setRow(row.getBoard().getSecondRow());
                counter += 1;
                if (counter >= 3)
                    break;
            }
        }
    }
}
