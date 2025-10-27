package cz.cvut.fel.omo.food;

public class Apple extends Fruit{
    public Apple(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.APPLE;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Apple]";
    }
}
