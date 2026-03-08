package items;

public abstract class Item {
    protected String name;
    protected int usesLeft;

    public Item(String name, int usesLeft) {
        this.name = name;
        this.usesLeft = usesLeft;
    }

    public boolean canUse() {
        return usesLeft > 0;
    }

    protected void consumeUse() {
        usesLeft--;
    }

    public abstract void use(Character user, Character target);
}