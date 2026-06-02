package io.fracta.sygraem;

import com.badlogic.gdx.graphics.Texture;

public abstract class Leader extends Card implements IAlive {
    private final int maxHealth;
    private int health;
    private int resource = 5;
    private boolean canUseAction = true;


    public Leader(String name, String description, Table.Fractions fraction, String image, int maxHealth) {
        super(name, description, fraction, image);
        this.maxHealth = maxHealth;
        health = maxHealth;
    }

    public int getMoney() {
        return resource;
    }
    public void reduceMoney(int price) {
        resource -= price;
    }
    @Override
    public void getDamage(int damage) {
        health = Math.max(health - (damage / 2), 0);
    }
    @Override
    public int getMaxHealth() {
        return maxHealth;
    }
    public void addMoney(int money) {
        resource += money;
    }

    @Override
    public void getHeal(int heal) {
        health = Math.min(health + heal, maxHealth);
    }

    @Override
    public int getHealth() {
        return health;
    }
    public void preAction(CardRow row) {
        if (canUseAction) {
            leaderAction(row);
            canUseAction = false;
        }
    }
    public void leaderAction(CardRow row) {

    }
}
