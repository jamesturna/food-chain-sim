package cz.cvut.fel.omo.food.state;

public class SupplyingState extends State{
    public SupplyingState(Context context) {
        super(context);
    }

    @Override
    public void changeToNextState() {
        context.setState(new RetailingState(context));
    }
}
