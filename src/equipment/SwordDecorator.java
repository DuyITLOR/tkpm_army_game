package equipment;
import core.Soldier;
public final class SwordDecorator extends EquipmentDecorator {
    private static final int SWORD_BONUS = 6;
    private int durability = 3; // Sword breaks after 3 uses

    public SwordDecorator(Soldier wrapped) {
        super(wrapped);
    }

    @Override
    public int hit() {
        if (durability <= 0) {
            System.out.println("SwordDecorator.hit() -> Sword is broken, no attack bonus!");
            return wrapped.hit();
        }

        durability--;
        System.out.println("SwordDecorator.hit() -> add " + SWORD_BONUS + " attack (Sword durability left: " + durability + ")");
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
        if (durability <= 0) {
            return wrapped.describe() + " + Sword(Broken)";
        }
        return wrapped.describe() + " + Sword(Durability: " + durability + ")";
    }

    @Override
    public String equipmentType() {
        return "sword";
    }
}
