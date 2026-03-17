package character;

import java.util.Set;

import core.BaseSoldier;

public final class Horseman extends BaseSoldier {
    public Horseman(String name) {
        super(name, 14, 28);
    }

    public Horseman(String name, String eraName, Set<String> allowedEquipment) {
        super(name, 14, 28, eraName, allowedEquipment);
    }

    @Override
    public String describe() {
        return "Horseman(" + getName() + ")";
    }

    @Override
    public void accept(visitor.SoldierVisitor visitor) {
        visitor.visit(this);
    }
}
