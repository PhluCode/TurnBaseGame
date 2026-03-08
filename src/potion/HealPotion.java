package potion;

public class HealPotion extends Potion {

    private int healAmount;

    public HealPotion(int healAmount, int uses) {
        super("Heal Potion", uses);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Character user, Character target) {

        if(!canUse()) {
            System.out.println("No potion left!");
            return;
        }

        user.heal(healAmount);

        consumeUse();

        System.out.println(name + " used. Remaining: " + usesLeft);
    }
}
