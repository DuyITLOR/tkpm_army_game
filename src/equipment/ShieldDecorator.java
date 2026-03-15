package equipment;
import core.Soldier;
public final class ShieldDecorator extends EquipmentDecorator {
    private static final int SHIELD_BLOCK = 4;

    public ShieldDecorator(Soldier wrapped) {
        super(wrapped);
    }

    @Override
    public int hit() {
        System.out.println("ShieldDecorator.hit() -> shield adds no attack bonus");
        return wrapped.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        int reducedStrength = Math.max(0, strength - SHIELD_BLOCK);
        System.out.println("ShieldDecorator.wardOff(" + strength + ") -> reduce incoming damage to " + reducedStrength);
        return wrapped.wardOff(reducedStrength);
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + Shield";
    }
}
