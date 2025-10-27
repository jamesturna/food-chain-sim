package cz.cvut.fel.omo.food.factory;

import cz.cvut.fel.omo.food.Beef;
import cz.cvut.fel.omo.food.Meat;

public class BeefFactory extends AbstractMeatFactory{
    public BeefFactory(String certificate) {
        super(certificate);
    }

    @Override
    public Meat makeMeat(int amount) {
        return new Beef(amount, certificate);
    }
}
