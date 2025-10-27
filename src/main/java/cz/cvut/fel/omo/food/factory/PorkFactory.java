package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Meat;
import cz.cvut.fel.omo.food.Pork;

public class PorkFactory extends AbstractMeatFactory{
    public PorkFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Meat makeMeat(int amount) {
        return new Pork(amount, certificate);
    }
}
