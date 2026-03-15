package equipment;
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
}
