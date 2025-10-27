package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Tomato;
import cz.cvut.fel.omo.food.Vegetable;

public class TomatoFactory extends AbstractVegetableFactory {
    public TomatoFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Vegetable makeVegetable(int amount) {
        return new Tomato(amount, certificate);
    }
}
