package barrier;

import java.util.Random;

public class IronDomeBarrier extends Barrier {

    Random rand = new Random();

    public IronDomeBarrier(int hp) {
        super(hp);
    }

    @Override
    public int absorbDamage(int damage) {

        if(rand.nextBoolean()) {

            System.out.println("Iron Dome intercepted the attack!");
            return 0;

        } else {

            int absorbed = Math.min(hp, damage);
            hp -= absorbed;

            return damage - absorbed;
        }
    }
}
