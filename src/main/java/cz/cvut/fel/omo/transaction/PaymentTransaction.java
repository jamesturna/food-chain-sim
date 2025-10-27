package cz.cvut.fel.omo.transaction;

import cz.cvut.fel.omo.party.AbstractParty;
import org.javamoney.moneta.Money;

import javax.money.MonetaryAmount;

public class PaymentTransaction extends AbstractTransaction{
    private MonetaryAmount amount;

    public PaymentTransaction(AbstractParty sender, AbstractParty receiver, double amount) {
        super(sender, receiver, null);
        this.amount = Money.of(amount, "EUR");
    }

    public MonetaryAmount getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return getSender() + " paying to " + getReceiver() + " " + getAmount() +
                " in " + getChannel();
    }
}
