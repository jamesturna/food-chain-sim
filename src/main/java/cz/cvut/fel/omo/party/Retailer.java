package cz.cvut.fel.omo.party;

import cz.cvut.fel.omo.food.Food;
import cz.cvut.fel.omo.transaction.*;

public class Retailer extends AbstractParty{
    public Retailer(int id, double marginRate) {
        super(id, marginRate);
    }

    @Override
    public boolean isMyTransaction(AbstractTransaction transaction) {
        if(transaction.getFood() == null){
            return transaction instanceof PaymentTransaction &&
                   registeredChannels.contains(transaction.getChannel().getType()) &&
                   transaction.getReceiver() == this;
        }else {
            return transaction instanceof RetailTransaction &&
                   registeredChannels.contains(transaction.getChannel().getType()) &&
                   registeredFoods.contains(transaction.getFood().getType()) &&
                   transaction.getReceiver() == this;
        }
    }

    @Override
    public AbstractTransaction makeTransaction(AbstractParty sender, AbstractParty receiver, Food food) {
        return new DeliverTransaction(sender, receiver, food);
    }

    @Override
    public String toString() {
        return "[Retailer " + getId() + "]";
    }
}
