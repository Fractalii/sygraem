package io.fracta.sygraem;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

public class GameRow extends CardRow{
    public GameRow(Vector2 position, Board board) {
        super(position, board);
    }

    public void simulate(Board enemy) {
        for (PlayableCard card: getCards()) {
            card.action(enemy);
        }
    }
}
