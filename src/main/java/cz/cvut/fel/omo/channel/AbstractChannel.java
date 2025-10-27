package cz.cvut.fel.omo.channel;

import cz.cvut.fel.omo.transaction.AbstractTransaction;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractChannel {
    protected ChannelType type;
    private List<AbstractTransaction> pendingTransactions;
    private final List<Block> chain;
    private String securityReport;
    private final ChannelCaretaker caretaker;

    public AbstractChannel() {
        this.pendingTransactions = new ArrayList<>();
        this.chain = new ArrayList<>();
        this.chain.add(createGenesisBlock()); //add genesis block
        this.securityReport = "";
        this.caretaker = new ChannelCaretaker();
        setMemento();
    }

    private Block createGenesisBlock(){
        return new Block(null, "0");
    }

    private Block getLatestBlock(){
        return chain.get(chain.size() - 1);
    }

    public List<AbstractTransaction> getPendingTransactions() {
        return pendingTransactions;
    }

    public void setPendingTransactions(List<AbstractTransaction> pendingTransactions) {
        this.pendingTransactions = pendingTransactions;
    }

    public ChannelType getType() {
        return type;
    }

    public void addPendingTransaction(AbstractTransaction transaction){
        if(transaction.isValid()) {
            transaction.setChannel(this);
            if (transaction.getFood() != null) {
                transaction.getFood().setChannel(this);
            }
            this.pendingTransactions.add(transaction);
        }
    }

    public void addBlock(AbstractTransaction transaction){
        if(isChainValid()){
            chain.add(new Block(transaction, getLatestBlock().getHash()));
            setMemento();
        }else{
            loadMemento();
        }
        
    }

    public boolean isChainValid(){
        for(int i = 1; i < chain.size(); i++){
            Block previous = chain.get(i - 1);
            Block current = chain.get(i);
            //if(!current.hasValidTransaction()) return false;
            if(!previous.getHash().equals(current.getPreviousHash())) return false;
            if(!current.calculateHash().equals(current.getHash())) return false;
        }
        return true;
    }

    public List<Block> getChain() {
        return chain;
    }
    
    private void setMemento(){
        caretaker.addMemento(new Memento(chain));
    }
    
    private void loadMemento(){
        Memento mem = caretaker.getMemento();
        if(mem != null)
            chain = mem.getChain();
    }
    
    public void updateSecurityReport(AbstractParty party, Food food){
        securityReport += "Double spending attempt for " + party +
                " for " + food + "\n";
    }

    @Override
    public String toString() {
        return "AbstractChannel{" +
                "type=" + type +
                '}';
    }
}
