package barrier;

public class ReflectBarrier extends Barrier {

    public ReflectBarrier(int hp) {
        super(hp);
    }

    @Override
    public int absorbDamage(int damage) {

        int absorbed = Math.min(hp, damage);
        hp -= absorbed;

        int reflect = absorbed / 2;

        System.out.println("Reflected " + reflect + " damage back!");

        return damage - absorbed;
    }
}
