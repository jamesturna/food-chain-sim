package cz.cvut.fel.omo.food.state;

public class RetailingState extends State{
    public RetailingState(Context context) {
        super(context);
    }

    @Override
    public void changeToNextState() {
        context.setState(new DeliveringState(context));
    }
}
