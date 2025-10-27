package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Vegetable;

public abstract class AbstractVegetableFactory {
    protected String certificate;

    public AbstractVegetableFactory(String certificate) {
        this.certificate = certificate;
    }

    public abstract Vegetable makeVegetable(int amount);
}
