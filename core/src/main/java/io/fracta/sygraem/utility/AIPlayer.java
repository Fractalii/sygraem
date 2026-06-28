package io.fracta.sygraem.utility;

import io.fracta.sygraem.Board;
import io.fracta.sygraem.CardRow;
import io.fracta.sygraem.PlayableCard;

import java.util.Random;

public class AIPlayer {

    public void takeTurn(Board self, Board opponent, int round) {
        if (round == 5)
            self.getLeader().preAction(self.getSecondRow());
        for (PlayableCard card : self.getHand().getCards()) {
            if (self.getLeader().getMoney() >= card.getPrice()) {
                CardRow target = card.selectAIRow(self, opponent);
                self.placeCard(target, card);
                self.onCardPlaced();
            }
        }
    }
    public void onRoundEnded(Board self) {
        if (self.getLeader().getMoney() > self.getHand().getCount()) {
            self.turnEndCards();
        }
        else {
            self.turnEndMoney();
        }
    }
}
