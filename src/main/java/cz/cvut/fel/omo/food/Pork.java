package cz.cvut.fel.omo.food;

public class Pork extends Meat{
    public Pork(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.PORK;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Pork]";
    }
}
