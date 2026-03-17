package proxy;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import core.Soldier;
import equipment.EquipmentDecorator;

public class SoldierProxy implements Soldier {
    private Soldier realSoldier;
    private final Set<String> equippedTypes;

    public SoldierProxy(Soldier realSoldier) {
        this.realSoldier = realSoldier;
        this.equippedTypes = new HashSet<>();
        collectExistingEquipment(realSoldier);
    }

    @Override
    public int hit() {
        return realSoldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        return realSoldier.wardOff(strength);
    }

    @Override
    public String describe() {
        return realSoldier.describe();
    }

    @Override
    public Soldier addEquipment(String equipmentType) {
        String normalizedType = normalizeType(equipmentType);

        if (equippedTypes.contains(normalizedType)) {
            System.out.println("[Proxy] " + realSoldier.describe() + " already has " + normalizedType + ". Request ignored.");
            return this;
        }

        this.realSoldier = realSoldier.addEquipment(normalizedType);
        this.equippedTypes.add(normalizedType);
        System.out.println("[Proxy] Equipping " + normalizedType + " to " + realSoldier.describe());
        return this;
    }

    @Override
    public Soldier addShield() {
        return addEquipment("shield");
    }

    @Override
    public Soldier addSword() {
        return addEquipment("sword");
    }

    private void collectExistingEquipment(Soldier soldier) {
        Soldier current = soldier;
        while (current instanceof EquipmentDecorator) {
            EquipmentDecorator decorator = (EquipmentDecorator) current;
            equippedTypes.add(normalizeType(decorator.equipmentType()));
            current = decorator.getWrapped();
        }
    }

    private String normalizeType(String equipmentType) {
        return equipmentType.trim().toLowerCase(Locale.ROOT);
    }

    @Override
    public boolean isBaseSoldier() {
        return false;
    }

    @Override
    public void accept(visitor.SoldierVisitor visitor) {
        visitor.visit(this);
        realSoldier.accept(visitor);
    }
}
