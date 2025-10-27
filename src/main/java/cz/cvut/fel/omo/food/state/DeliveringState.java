package cz.cvut.fel.omo.food.state;

public class DeliveringState extends State{
    public DeliveringState(Context context) {
        super(context);
    }

    @Override
    public void changeToNextState() {
        context.setState(new BoughtState(context));
    }
}
