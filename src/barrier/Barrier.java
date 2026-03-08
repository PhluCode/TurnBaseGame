package barrier;

public abstract class Barrier {

    protected int hp;

    public Barrier(int hp) {
        this.hp = hp;
    }

    public abstract int absorbDamage(int damage);

    public boolean isDestroyed() {
        return hp <= 0;
    }

    public int getHp() {
        return hp;
    }
}
