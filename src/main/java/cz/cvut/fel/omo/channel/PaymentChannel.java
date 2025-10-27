package cz.cvut.fel.omo.channel;

public class PaymentChannel extends AbstractChannel{
    private static PaymentChannel instance;
    private PaymentChannel() {
        this.type = ChannelType.PAYMENT;
    }

    public static PaymentChannel getInstance() {
        if(instance == null){
            instance = new PaymentChannel();
        }
        return instance;
    }
}
