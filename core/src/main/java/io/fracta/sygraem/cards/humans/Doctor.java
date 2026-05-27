package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.*;

public class Doctor extends UnitCard {
    public Doctor() {
        super("Doctor", "Heals everyone in the row by 2 every turn", Table.Fractions.PEOPLE, "doctor.png", 4, 8, 0);
    }

    @Override
    public void action(Board enemy) {
        for (PlayableCard card: this.getRow().getBoard().getRowCards(this.getRow())) {
            ((IAlive)card).getHeal(2);
        }
    }
}
