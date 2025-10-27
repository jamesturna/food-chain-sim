package cz.cvut.fel.omo.party;

public class Key {
    private AbstractParty owner;

    public Key(AbstractParty owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Key{" +
                "owner=" + owner +
                '}';
    }
}
