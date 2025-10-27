package cz.cvut.fel.omo.channel;

public class Memento {
    private final List<Block> chain;
    
    public Memento(List<Block> chain){
        this.chain = chain;
    }
    
    protected getChain(){
        return chain;
    }
}
