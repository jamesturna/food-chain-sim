package cz.cvut.fel.omo.food;

public class Orange extends Fruit{
    public Orange(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.ORANGE;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Orange]";
    }
}
