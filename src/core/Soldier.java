package core;

public interface Soldier {
    int hit();

    boolean wardOff(int strength);

    String describe();

    Soldier addEquipment(String equipmentType);

    default Soldier addShield() {
        return addEquipment("shield");
    }

    default Soldier addSword() {
        return addEquipment("sword");
    }

    void accept(visitor.SoldierVisitor visitor);

    boolean isBaseSoldier();
}