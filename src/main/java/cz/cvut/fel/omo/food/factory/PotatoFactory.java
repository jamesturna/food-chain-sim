package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Potato;
import cz.cvut.fel.omo.food.Vegetable;

public class PotatoFactory extends AbstractVegetableFactory {
    public PotatoFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Vegetable makeVegetable(int amount) {
        return new Potato(amount, certificate);
    }
}
