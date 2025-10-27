package cz.cvut.fel.omo.food.state;

public class ProcessingState extends State{
    public ProcessingState(Context context) {
        super(context);
    }

    @Override
    public void changeToNextState() {
        context.setState(new SupplyingState(context));
    }
}
