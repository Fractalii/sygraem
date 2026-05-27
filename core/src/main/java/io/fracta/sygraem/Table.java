package io.fracta.sygraem;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import io.fracta.sygraem.cards.humans.*;
import io.fracta.sygraem.cards.neutrals.Fire;
import io.fracta.sygraem.cards.neutrals.TheSnail;
import io.fracta.sygraem.cards.zommes.*;

import java.util.ArrayList;
import java.util.Random;

public class Table {
    private final Board player1;
    private final Board player2;
    private int round = 0;
    private boolean inputBlocked = false;
    private final ArrayList<PlayableCard> cardsSet1 = new ArrayList<>();
    private final ArrayList<PlayableCard> cardsSet2 = new ArrayList<>();
    private Card selectedCard = null;
        private final Main main;

        public enum Fractions {
            PEOPLE,
            ZOGME,
            NEUTRAL
        }

    public Table(Main main) {
            //player1.setRowPositions(100, 50);
            createSets();
        /*ArrayList<PlayableCard> cards = new ArrayList<>();
        cards.add(new Zomba());
        cards.add(new Zomba());
        cards.add(new Zomba());
        cards.add(new Zomba());*/
            this.main = main;
            int center = 500;
            player1 = new Board(new KingArthur(), cardsSet2,false, new Vector2(center, 526), new Vector2(center, 394), new Vector2(center, 258), new Vector2(center - 100, 104));
            player2 = new Board(new ZeNecromancer(), cardsSet1,true, new Vector2(center, 675), new Vector2(center, 810), new Vector2(center, 950), new Vector2(1000, 950));
            player1.getLeader().setPosition(140, 120);
            player2.getLeader().setPosition(140, 870);
        }

        public void RenderCards(Batch batch) {
        player1.renderRows(batch);
        player2.renderRows(batch);
    }
    public void dispose() {
        player1.dispose();
        player2.dispose();
    }
    public Card lookCard(Vector2 touchPos) {
        Card newSelectedCard = player1.lookCard(touchPos);
        if (newSelectedCard == null) {
            newSelectedCard = player2.lookCard(touchPos);
        }

        /*if (newSelectedCard instanceof Leader) {
            selectedCard = null;
            return newSelectedCard;
        }*/


        if (newSelectedCard == null && selectedCard != null) {
            CardRow selectedRow;
            if (selectedCard instanceof EventCard)
                selectedRow = player2.lookRow(touchPos);
            else
                selectedRow = player1.lookRow(touchPos);

            if (selectedRow != null && !selectedRow.isHand() && !inputBlocked) {
                if (selectedCard instanceof Leader && selectedCard == player1.getLeader())
                    ((Leader)selectedCard).leaderAction(selectedRow);
                else if (selectedCard instanceof PlayableCard && ((PlayableCard)selectedCard).getRow().isHand() && ((selectedCard instanceof UnitCard && selectedRow instanceof UnitRow) || (selectedCard instanceof StructureCard && selectedRow == player1.getThirdRow()) || (selectedCard instanceof EventCard && selectedRow != player2.getThirdRow())))
                    player1.placeCard(selectedRow, (PlayableCard)selectedCard);
            }
        }
        if (newSelectedCard != null)
            selectedCard = newSelectedCard;

        return selectedCard;
    }
    private void createSets() {
        //cardsSet1.add(new Zomba());
        cardsSet1.add(new Plague());
        cardsSet1.add(new Zraveyard());
        cardsSet1.add(new Zomba());
        cardsSet1.add(new Zormilla());
        cardsSet1.add(new CloudOfFlies());
        cardsSet1.add(new Zomba());
        cardsSet1.add(new Zomba());
        cardsSet1.add(new CloudOfFlies());
        cardsSet1.add(new TeleZomme());
        cardsSet1.add(new TeleZomme());
        cardsSet1.add(new TheSnail());
        cardsSet1.add(new Skeleton());
        cardsSet1.add(new Skeleton());
        cardsSet1.add(new Zraveyard());

        cardsSet2.add(new Doctor());
        cardsSet2.add(new BannerMan());
        cardsSet2.add(new BannerMan());
        cardsSet2.add(new Knight());
        cardsSet2.add(new Knight());
        cardsSet2.add(new Knight());
        cardsSet2.add(new FireMage());
        cardsSet2.add(new FireMage());
        cardsSet2.add(new Cavalryman());
        cardsSet2.add(new Cavalryman());
        cardsSet2.add(new TheSnail());
        cardsSet2.add(new Cleric());
        cardsSet2.add(new Peasant());
        cardsSet2.add(new Peasant());
        cardsSet2.add(new Fire());
        cardsSet2.add(new Port());
    }
    public void blockInput() {
        inputBlocked = true;
    }

    public void unlockInput() {
        inputBlocked = false;
    }
    public void Simulate() {
        new Thread(new Runnable() {
            public void run() {
                player2.playCards(player1);
                Random random = new Random();
                int player = random.nextInt(2);
                if (player == 0) {
                    player1.Simulate1(player2);
                    player2.Simulate1(player1);
                    player2.Simulate23(player1);
                    player1.Simulate23(player2);
                }
                else {
                    player2.Simulate1(player1);
                    player1.Simulate1(player2);
                    player1.Simulate23(player2);
                    player2.Simulate23(player1);
                }

                if (player2.getLeader().getMoney() > player2.getRowCards(player2.getHand()).size()) {
                    player2.turnEndCards();
                }
                else {
                    player2.turnEndMoney();
                }
                main.set1Resource(player1.getLeader().getMoney());
                main.set2Resource(player2.getLeader().getMoney());

                if (player1.getLeader().getHealth() == 0){
                    main.youLoose();
                    return;
                } else if (player2.getLeader().getHealth() == 0) {
                    main.youWin();
                    return;
                }

                if (round == 10)
                    player2.getLeader().leaderAction(player2.getSecondRow());

                round += 1;

                unlockInput();
            }
        }).start();


        /*new Thread(new Runnable() {
            public void run() {
                player1.Simulate(player2);
            }
        }).start();
        new Thread(new Runnable() {
            public void run() {
                player2.Simulate(player1);
            }
        }).start();*/
    }

    public int getPlayer1Money() {
        return player1.getLeader().getMoney();
    }
    public int getPlayer2Money() {
        return player2.getLeader().getMoney();
    }

    public void addPlayer1Money() {
        player1.turnEndMoney();
    }
    /*public void addPlayer2Money(int money) {
        player2.getLeader().addMoney(money);
    }*/
    public boolean isInputBlocked() {
        return inputBlocked;
    }
    public void addPlayer1Cards() {
        player1.turnEndCards();
    }
    /*public void addPlayer2RandomCard() {
        player2.getRandomCard();
    }*/
}
