package cz.cvut.fel.omo.transaction;

import cz.cvut.fel.omo.channel.AbstractChannel;
import cz.cvut.fel.omo.food.Food;
import cz.cvut.fel.omo.party.AbstractParty;
import cz.cvut.fel.omo.party.Key;

import java.sql.Timestamp;

public abstract class AbstractTransaction {
    private final AbstractParty sender;
    private final AbstractParty receiver;
    private final Timestamp timestamp;
    private final Food food;
    private final Key signature;

    private AbstractChannel channel;

    public AbstractTransaction(AbstractParty sender, AbstractParty receiver, Food food) {
        this.sender = sender;
        this.receiver = receiver;
        this.timestamp = new Timestamp(System.currentTimeMillis());
        this.food = food;
        if(sender != null){
            signature = sender.getSignature();
        }else{
            signature = null;
        }
    }

    public boolean isValid(){
        if(sender == null) return true;
        return signature.equals(sender.getSignature());
    }

    public void setChannel(AbstractChannel channel) {
        this.channel = channel;
    }

    public AbstractParty getReceiver() {
        return receiver;
    }

    public AbstractChannel getChannel(){
        return channel;
    }

    public AbstractParty getSender() {
        return sender;
    }

    public Food getFood() {
        return food;
    }

    public abstract String toString();
}
