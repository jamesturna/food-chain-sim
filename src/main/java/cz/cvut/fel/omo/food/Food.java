package cz.cvut.fel.omo.food;

import cz.cvut.fel.omo.channel.AbstractChannel;
import cz.cvut.fel.omo.food.state.Context;
import cz.cvut.fel.omo.food.state.GrowingState;
import cz.cvut.fel.omo.food.state.State;
import cz.cvut.fel.omo.party.AbstractParty;
import cz.cvut.fel.omo.party.Key;
import java.util.HashMap;

public abstract class Food implements Context {
    private final int amount;
    private String foodChainReport;
    private final String certificate;
    private HashMap<AbstractParty, Key> transactionCertificate;
    protected FoodType type;
    private State state;
    private AbstractChannel channel;
    private double price = 1.0;

    public Food(int amount, String certificate) {
        this.amount = amount;
        this.certificate = certificate;
        this.state = new GrowingState(this);
        this.foodChainReport = "";
    }
    
    public boolean updateTransactionCertificate(AbstractParty sender, Key signature){
        if(sender != null && signature != null) return false;
        if(transactionCertificate.get(sender) != null){
            return false;
        }
        transactionCertificate.put(sender, signature);
        return true;
    }

    public void updateFoodChainReport(String event){
        foodChainReport += event + "\n";
    }

    public int getAmount() {
        return amount;
    }

    public String getFoodChainReport() {
        return foodChainReport;
    }

    public String getCertificate() {
        return certificate;
    }

    public FoodType getType() {
        return type;
    }

    @Override
    public void setState(State state) {
        this.state = state;
    }

    public void nextState(){
        if(state == null){
            state = new GrowingState(this);
        }
        state.changeToNextState();
    }

    public int getFoodStatePeriod(){
        return state.getPeriod();
    }

    public void timeLapseTick(){
        state.timeLapseTick();
    }

    public AbstractChannel getChannel() {
        return channel;
    }

    public double getPrice() {
        return price;
    }

    public void setChannel(AbstractChannel channel) {
        this.channel = channel;
    }

    public State getState() {
        return state;
    }

    @Override
    public abstract String toString();
}
