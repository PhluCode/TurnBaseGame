package potion;

import items.Item;

public abstract class Potion extends Item {

    public Potion(String name, int uses) {
        super(name, uses);
    }
}
