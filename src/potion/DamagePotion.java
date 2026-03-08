package potion;

public class DamagePotion extends Potion {

    private int damage;

    public DamagePotion(int damage, int uses) {
        super("Damage Potion", uses);
        this.damage = damage;
    }

    @Override
    public void use(Character user, Character target) {

        if(!canUse()) {
            System.out.println("No potion left!");
            return;
        }

        target.takeDamage(damage);

        consumeUse();

        System.out.println(name + " used. Remaining: " + usesLeft);
    }
}
