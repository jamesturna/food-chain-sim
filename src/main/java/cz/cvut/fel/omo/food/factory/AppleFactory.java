package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Apple;
import cz.cvut.fel.omo.food.Fruit;

public class AppleFactory extends AbstractFruitFactory{
    public AppleFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Fruit makeFruit(int amount) {
        return new Apple(amount, certificate);
    }
}
