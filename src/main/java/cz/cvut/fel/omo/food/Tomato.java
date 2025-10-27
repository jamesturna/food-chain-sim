package cz.cvut.fel.omo.food;

public class Tomato extends Vegetable{
    public Tomato(int amount, String certificate) {
        super(amount, certificate);
        this.type = FoodType.TOMATO;
    }

    @Override
    public String toString() {
        return "[" + getAmount() + "kg of Tomato]";
    }
}
