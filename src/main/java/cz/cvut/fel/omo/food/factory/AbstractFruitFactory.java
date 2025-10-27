package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Fruit;

public abstract class AbstractFruitFactory {
    protected String certificate;

    public AbstractFruitFactory(String certificate) {
        this.certificate = certificate;
    }

    public abstract Fruit makeFruit(int amount);
}
