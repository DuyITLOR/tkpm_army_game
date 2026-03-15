package equipment;
import core.Soldier;
public final class SwordDecorator extends EquipmentDecorator {
    private static final int SWORD_BONUS = 6;

    public SwordDecorator(Soldier wrapped) {
        super(wrapped);
    }

    @Override
    public int hit() {
        System.out.println("SwordDecorator.hit() -> add " + SWORD_BONUS + " attack");
        int totalAttack = wrapped.hit() + SWORD_BONUS;
        System.out.println("SwordDecorator.hit() -> total attack " + totalAttack);
        return totalAttack;
    }

    @Override
    public boolean wardOff(int strength) {
        System.out.println("SwordDecorator.wardOff() -> sword gives no defense bonus");
        return wrapped.wardOff(strength);
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + Sword";
    }
}
