package cz.cvut.fel.omo.party;

import cz.cvut.fel.omo.channel.AbstractChannel;
import cz.cvut.fel.omo.channel.ChannelType;
import cz.cvut.fel.omo.channel.PaymentChannel;
import cz.cvut.fel.omo.food.Food;
import cz.cvut.fel.omo.food.FoodType;
import cz.cvut.fel.omo.transaction.AbstractTransaction;
import cz.cvut.fel.omo.transaction.PaymentTransaction;
import org.javamoney.moneta.Money;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.money.MonetaryAmount;

public abstract class AbstractParty{
    private final int id;
    private final double marginRate;
    private String partyReport;
    private AbstractParty successor;
    protected HashSet<ChannelType> registeredChannels;
    protected HashSet<FoodType> registeredFoods;
    private MonetaryAmount balance;
    private final List<AbstractTransaction> openTransactions;
    private final Key signingKey;

    public AbstractParty(int id, double marginRate) {
        this.id = id;
        this.marginRate = marginRate;
        this.registeredChannels = new HashSet<>();
        this.registeredFoods = new HashSet<>();
        this.openTransactions = new ArrayList<>();
        this.balance = Money.of(1000, "EUR");
        this.partyReport = "Party " + id + ": margin rate = " + marginRate + "\n";
        this.signingKey = new Key(this);
    }

    public Key getSignature(){
        return signingKey;
    }

    public int getId() {
        return id;
    }

    public void setSuccessor(AbstractParty successor){
        this.successor = successor;
    }

    public List<AbstractTransaction> getOpenTransactions() {
        return openTransactions;
    }

    public void registerChannel(ChannelType channel){
        registeredChannels.add(channel);
    }

    public void unregisterChannel(AbstractChannel channel){
        registeredChannels.remove(channel.getType());
    }

    public void registerFood(FoodType food) {
        registeredFoods.add(food);
    }

    public void unregisterFood(Food food){
        registeredFoods.remove(food.getType());
    }

    public void updatePartyReport(String event){
        partyReport += event + "\n";
    }

    public String getPartyReport() {
        return partyReport;
    }

    public double getMarginRate() {
        return marginRate;
    }

    public MonetaryAmount getBalance() {
        return balance;
    }

    public abstract boolean isMyTransaction(AbstractTransaction transaction);

    public abstract AbstractTransaction makeTransaction(AbstractParty sender, AbstractParty receiver, Food food);

    public void processPendingTransactions(List<AbstractTransaction> transactions){
        List<AbstractTransaction> myTransactions = transactions
                .stream()
                .filter(t -> isMyTransaction(t))
                .toList();

        transactions.removeAll(myTransactions);

        myTransactions.forEach(t -> {
            if(t instanceof PaymentTransaction){
                balance = balance.add(((PaymentTransaction) t).getAmount());
                PaymentChannel.getInstance().addBlock(t);
            }else{
                //pay for food if sender is known
                if(t.getSender() != null){
                    if(t.getFood().updateTransactionCertificate(t.getSender(), this.getSignature())){
                        double price = t.getFood().getPrice() *
                               t.getFood().getAmount() *
                               t.getSender().getMarginRate();
                        balance = balance.subtract(Money.of(price, "EUR"));
                        PaymentChannel.getInstance().addPendingTransaction(new PaymentTransaction(this, t.getSender(), price));
                        updatePartyReport(t.getFood().toString());
                        // TODO update food report
                        openTransactions.add(t);
                    }else{
                        t.getChannel().updateSecurityReport(t.getSender(), t.getFood());
                    }  
                }
            }
        });


        if(successor == null){
            if(!transactions.isEmpty()){
                transactions.get(0).getChannel().setPendingTransactions(transactions);
            }
        }else {
            successor.processPendingTransactions(transactions);
        }
    }

    public void work(){
        List<AbstractTransaction> closedTransactions = new ArrayList();
        openTransactions
                .stream()
                .forEach(t -> {
                    t.getFood().timeLapseTick();
                    if(t.getFood().getFoodStatePeriod() == 0){
                        t.getFood().nextState();
                        t.getFood().getChannel().addPendingTransaction(makeTransaction(this, successor, t.getFood()));
                        closedTransactions.add(t);
                    }
                });
        closedTransactions.forEach(t -> {
            t.getChannel().addBlock(t);
        });
        openTransactions.removeAll(closedTransactions);
    }

    public abstract String toString();
}
