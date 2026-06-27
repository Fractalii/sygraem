package io.fracta.sygraem.utility;

public interface GameEventListener {
    void onResourceChanged(int player, int amount);
    void onGameEnd(boolean won);
}
