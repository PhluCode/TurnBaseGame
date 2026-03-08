package barrier;

public class FortressBarrier extends Barrier {

    public FortressBarrier(int hp) {
        super(hp);
    }


    @Override
    public int absorbDamage(int damage) {

        int reducedDamage = (int)(damage * 0.6); // ลดดาเมจ 40%

        int absorbed = Math.min(hp, reducedDamage);
        hp -= absorbed;

        return reducedDamage - absorbed;
    }

}
