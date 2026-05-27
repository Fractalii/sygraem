package io.fracta.sygraem.cards.humans;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.StructureCard;
import io.fracta.sygraem.Table;

public class Port extends StructureCard {
    public Port() {
        super("Port", "Gives 2 extra coins every turn", Table.Fractions.PEOPLE, "port.png", 4);
    }

    @Override
    public void action(Board enemy) {
        getRow().getBoard().getLeader().addMoney(2);
    }
}
