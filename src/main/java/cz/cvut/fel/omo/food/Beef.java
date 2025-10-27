package cz.cvut.fel.omo.food;

public class Beef extends Meat{
    public Beef(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.BEEF;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Beef]";
    }
}
