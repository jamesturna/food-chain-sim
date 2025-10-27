package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Meat;

public abstract class AbstractMeatFactory {
    protected String certificate;

    public AbstractMeatFactory(String certificate) {
        this.certificate = certificate;
    }

    public abstract Meat makeMeat(int amount);
}
