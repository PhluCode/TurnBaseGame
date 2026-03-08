package barrier;

public class WallBarrier extends Barrier {

    public WallBarrier(int hp) {
        super(hp);
    }

    @Override
    public int absorbDamage(int damage) {

        int absorbed = Math.min(hp, damage);

        hp -= absorbed;

        return damage - absorbed;
    }
}
