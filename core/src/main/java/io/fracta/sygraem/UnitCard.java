package io.fracta.sygraem;

import java.util.Random;

public abstract class UnitCard extends PlayableCard implements IAlive {

    private final int maxHealth;
    private int health;
    private final int attack;
    private int boost = 1;
    private boolean isHypnotised = false;

    public UnitCard(String name, String description, Table.Fractions fraction, String image, int price, int maxHealth, int attack) {
        super(name, description, fraction, image, price);
        this.maxHealth = maxHealth;
        health = maxHealth;
        this.attack = attack;
    }
    public void attack(IAlive enemy) {
        this.visualMove(((Card)enemy).getPosition());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {}
        dealDamage(enemy);
        this.visualMove(getPosition());
    }

    public void dealDamage(IAlive enemy) {
        enemy.getDamage(getAttack());
    }
    public void getDamage(int damage) {
        health = Math.max(health - damage, 0);
        if (health == 0) {
            //CardRow oldRow = this.getRow();
            returnCard();
            //oldRow.getBoard().orderCards(oldRow);
            health = maxHealth;
        }
    }
    public void returnCard() {
        this.setRow(this.getRow().getBoard().getBaseRow());
    }
    public void getHeal(int heal) {
        health = Math.min(health + heal, maxHealth);
    }
    //public void OnDeath() {};

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        if (getRow() instanceof UnitRow)
            return Math.max((int)(attack * boost * ((UnitRow)getRow()).getBoost() + ((UnitRow)getRow()).getBonus()),0);
        return attack;
    }
    @Override
    public void action(Board enemy) {
        if (isHypnotised) {
            isHypnotised = false;
            return;
        }
        attack(enemy.getTarget());
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public void hypnotise() {
        isHypnotised = true;
    }
    @Override public CardRow selectAIRow(Board self, Board opponent) {
        return new Random().nextBoolean() ? self.getFirstRow() : self.getSecondRow();
    }
    @Override public boolean canBePlacedOn(CardRow row, Board owner, Board opponent) {
        return owner.hasRow(row) && row instanceof UnitRow;
    }
}
