package io.fracta.sygraem;

public abstract class StructureCard extends PlayableCard {
    public StructureCard(String name, String description, Table.Fractions fraction, String image, int price) {
        super(name, description, fraction, image, price);
    }

    @Override public CardRow selectAIRow(Board self, Board opponent) {
        return self.getThirdRow();
    }
    @Override public boolean canBePlacedOn(CardRow row, Board owner, Board opponent) {
        return row == owner.getThirdRow();
    }
}
