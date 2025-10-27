package cz.cvut.fel.omo.party;

import cz.cvut.fel.omo.food.Food;
import cz.cvut.fel.omo.transaction.*;

public class Logistic extends AbstractParty{
    public Logistic(int id, double marginRate) {
        super(id, marginRate);
    }

    @Override
    public boolean isMyTransaction(AbstractTransaction transaction) {
        if(transaction.getFood() == null){
            return transaction instanceof PaymentTransaction &&
                   registeredChannels.contains(transaction.getChannel().getType()) &&
                   transaction.getReceiver() == this;
        }else {
            return transaction instanceof DeliverTransaction &&
                   registeredChannels.contains(transaction.getChannel().getType()) &&
                   registeredFoods.contains(transaction.getFood().getType()) &&
                   transaction.getReceiver() == this;
        }
    }

    @Override
    public AbstractTransaction makeTransaction(AbstractParty sender, AbstractParty receiver, Food food) {
        return new BuyTransaction(sender, receiver, food);
    }

    @Override
    public String toString() {
        return "[Logistic " + getId() + "]";
    }
}
