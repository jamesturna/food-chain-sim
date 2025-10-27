package cz.cvut.fel.omo.channel;

import com.google.common.hash.Hashing;
import cz.cvut.fel.omo.transaction.AbstractTransaction;

import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;

public class Block {
    private final String hash;
    private final String previousHash;
    private final AbstractTransaction transaction;
    private final Timestamp timestamp;

    public Block(AbstractTransaction transaction, String previousHash){
        this.transaction = transaction;
        this.timestamp = new Timestamp(System.currentTimeMillis());
        this.previousHash = previousHash;  //previous hash is used to compute current hash!
        this.hash = calculateHash();
    }

    public String calculateHash(){
        return Hashing
                .sha256()
                .hashString(previousHash +
                                        transaction +
                                        timestamp.toString(),
                                        StandardCharsets.UTF_8)
                .toString();
    }

    public boolean hasValidTransaction(){
        return transaction.isValid();
    }

    public String getHash() {
        return hash;
    }

    public String getPreviousHash() {
        return previousHash;
    }
}
