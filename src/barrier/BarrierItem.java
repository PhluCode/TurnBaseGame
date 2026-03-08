package barrier;

import items.Item;

public class BarrierItem extends Item {

    private String barrierType;
    private int barrierHp;

    public BarrierItem(String name, String barrierType, int barrierHp, int uses) {
        super(name, uses);
        this.barrierType = barrierType;
        this.barrierHp = barrierHp;
    }

    @Override
    public void use(Character user, Character target) {

        if(!canUse()) {
            System.out.println("No barrier item left!");
            return;
        }

        Barrier barrier = null;

        switch(barrierType) {

            case "WallBarrier":
                barrier = new WallBarrier(barrierHp);
                break;

            case "FortressBarrier":
                barrier = new FortressBarrier(barrierHp);
                break;

            case "ReflectBarrier":
                barrier = new ReflectBarrier(barrierHp);
                break;

            case "IronDomeBarrier":
                barrier = new IronDomeBarrier(barrierHp);
                break;
        }

        user.setBarrier(barrier);

        consumeUse();

        System.out.println(name + " activated! Remaining uses: " + usesLeft);
    }
}