package equipment;

import core.BaseSoldier;
import core.Soldier;

public abstract class EquipmentDecorator implements Soldier {
    protected final Soldier wrapped;

    protected EquipmentDecorator(Soldier wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public int hit() {
        System.out.println(describe() + ".hit() -> delegate to " + wrapped.describe());
        return wrapped.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        System.out.println(describe() + ".wardOff(" + strength + ") -> delegate to " + wrapped.describe());
        return wrapped.wardOff(strength);
    }

    @Override
    public String describe() {
        return wrapped.describe();
    }

    public Soldier getWrapped() {
        return wrapped;
    }

    public abstract String equipmentType();

    @Override
    public Soldier addEquipment(String equipmentType) {
        return BaseSoldier.equipWith(this, equipmentType);
    }

    @Override
    public void accept(visitor.SoldierVisitor visitor) {
        visitor.visit(this);
        wrapped.accept(visitor);
    }

    @Override
    public boolean isBaseSoldier() {
        return false;
    }
}
