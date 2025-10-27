package cz.cvut.fel.omo.channel;


public class ChannelCaretaker {
    private Stack<Memento> mementos;
    
    public ChannelCaretaker(AbstractChannel channel){
        this.channel = channel;
    }
    
    protected void addMemento(Memento memento){
        mementos.push(memento);
    }
    
    protected Memento getMemento(){
        if(!mementos.empty())
            return mementos.pop();
        else
            return null;
    }
}
