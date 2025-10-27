package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Fruit;
import cz.cvut.fel.omo.food.Orange;

public class OrangeFactory extends AbstractFruitFactory{
    public OrangeFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Fruit makeFruit(int amount) {
        return new Orange(amount, certificate);
    }
}
