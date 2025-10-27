package cz.cvut.fel.omo.food;

public class Potato extends Vegetable{
    public Potato(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.POTATO;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Potato]";
    }
}
