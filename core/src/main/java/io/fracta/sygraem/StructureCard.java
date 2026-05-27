package io.fracta.sygraem;

public class StructureCard extends PlayableCard {
    public StructureCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image, price);
    }

    @Override
    public void action(Board enemy) {

    }
}
