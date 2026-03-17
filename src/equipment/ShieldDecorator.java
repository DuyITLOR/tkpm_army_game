package equipment;
import core.Soldier;
public final class ShieldDecorator extends EquipmentDecorator {
    private static final int SHIELD_BLOCK = 4;
    private int durability = 2; // Shield breaks after 2 uses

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
        if (durability <= 0) {
            System.out.println("ShieldDecorator.wardOff() -> Shield is broken, no defense bonus!");
            return wrapped.wardOff(strength);
        }

        durability--;
        int reducedStrength = Math.max(0, strength - SHIELD_BLOCK);
        System.out.println("ShieldDecorator.wardOff(" + strength + ") -> reduce incoming damage to " + reducedStrength + " (Shield durability left: " + durability + ")");
        return wrapped.wardOff(reducedStrength);
    }

    @Override
    public String describe() {
        if (durability <= 0) {
            return wrapped.describe() + " + Shield(Broken)";
        }
        return wrapped.describe() + " + Shield(Durability: " + durability + ")";
    }

    @Override
    public String equipmentType() {
        return "shield";
    }
}
