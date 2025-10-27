package cz.cvut.fel.omo.food.state;

public class GrowingState extends State{
    public GrowingState(Context context) {
        super(context);
    }

    @Override
    public void changeToNextState() {
        context.setState(new ProcessingState(context));
    }
}
