package cz.cvut.fel.omo.transaction;

import cz.cvut.fel.omo.food.Food;
import cz.cvut.fel.omo.party.AbstractParty;

public class ProcessTransaction extends AbstractTransaction{
    public ProcessTransaction(AbstractParty sender, AbstractParty receiver, Food food) {
        super(sender, receiver, food);
    }

    @Override
    public String toString() {
        return getSender() + " sending to " + getReceiver() + " " + getFood() +
                " in " + getChannel();
    }
}
