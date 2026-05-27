package io.fracta.sygraem.cards.zommes;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.IAlive;
import io.fracta.sygraem.Table;
import io.fracta.sygraem.UnitCard;

import java.util.Random;

public class TeleZomme extends UnitCard {
    public TeleZomme() {
        super("TeleZomme", "The attacked unit may skip the next turn by being hypnotised by the screen", Table.Fractions.ZOGME, "telezomme.jpg", 3, 6, 2);
    }

    @Override
    public void dealDamage(IAlive enemy) {
        if (enemy instanceof UnitCard) {
            Random random = new Random();
            int hypnosis = random.nextInt(2);
            if(hypnosis == 1)
                ((UnitCard) enemy).hypnotise();
        }

        super.dealDamage(enemy);
    }
}
