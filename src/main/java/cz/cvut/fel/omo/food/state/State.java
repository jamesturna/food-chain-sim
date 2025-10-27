package cz.cvut.fel.omo.food.state;

public abstract class State {
    protected Context context;
    private int period;

    public State(Context context) {
        this.context = context;
        this.period = 2;
    }

    public void timeLapseTick(){
        period--;
    }

    public int getPeriod() {
        return period;
    }

    public abstract void changeToNextState();
}
