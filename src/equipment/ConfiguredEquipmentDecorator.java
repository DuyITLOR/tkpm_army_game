package equipment;

import core.Soldier;

public final class ConfiguredEquipmentDecorator extends EquipmentDecorator {
    private final String type;
    private final String displayName;
    private final int attackBonus;
    private final int defenseBonus;
    private int durability;

    public ConfiguredEquipmentDecorator(
        Soldier wrapped,
        String type,
        String displayName,
        int attackBonus,
        int defenseBonus,
        int durability
    ) {
        super(wrapped);
        this.type = type;
        this.displayName = displayName;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.durability = durability;
    }

    @Override
    public int hit() {
        if (attackBonus <= 0) {
            System.out.println(displayName + ".hit() -> no attack bonus");
            return wrapped.hit();
        }

        if (durability <= 0) {
            System.out.println(displayName + ".hit() -> equipment is broken, no attack bonus!");
            return wrapped.hit();
        }

        durability--;
        int totalAttack = wrapped.hit() + attackBonus;
        System.out.println(displayName + ".hit() -> add " + attackBonus + " attack (durability left: " + durability + ")");
        System.out.println(displayName + ".hit() -> total attack " + totalAttack);
        return totalAttack;
    }

    @Override
    public boolean wardOff(int strength) {
        if (defenseBonus <= 0) {
            System.out.println(displayName + ".wardOff() -> no defense bonus");
            return wrapped.wardOff(strength);
        }

        if (durability <= 0) {
            System.out.println(displayName + ".wardOff() -> equipment is broken, no defense bonus!");
            return wrapped.wardOff(strength);
        }

        durability--;
        int reducedStrength = Math.max(0, strength - defenseBonus);
        System.out.println(
            displayName + ".wardOff(" + strength + ") -> reduce incoming damage to "
                + reducedStrength + " (durability left: " + durability + ")"
        );
        return wrapped.wardOff(reducedStrength);
    }

    @Override
    public String describe() {
        if (durability <= 0) {
            return wrapped.describe() + " + " + displayName + "(Broken)";
        }
        return wrapped.describe() + " + " + displayName + "(Durability: " + durability + ")";
    }

    @Override
    public String equipmentType() {
        return type;
    }
}