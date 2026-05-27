package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.IAlive;
import io.fracta.sygraem.Table;
import io.fracta.sygraem.UnitCard;

public class Excalibur extends UnitCard {

    public Excalibur() {
        super("Excalibur ", "The great weapon of Arthur\nDoes a piercing attack so can damage a few units\nAttacks only once", Table.Fractions.PEOPLE, "excalibur.jpg", 0, 999, 15);
    }

    @Override
    public void action(Board enemy) {
        int restDamage = getAttack();
        while (restDamage > 0) {
            IAlive target = enemy.getTarget();
            attack(target);
            restDamage -= target.getHealth();
        }
        getDamage(999);
    }

    @Override
    public void returnCard() {
        this.setRow(this.getRow().getBoard().getSecretRow());
    }
}
