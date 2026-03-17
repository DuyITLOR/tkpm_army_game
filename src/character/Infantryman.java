package character;

import java.util.Set;

import core.BaseSoldier;

public final class Infantryman extends BaseSoldier {
    public Infantryman(String name) {
        super(name, 10, 24);
    }

    public Infantryman(String name, String eraName, Set<String> allowedEquipment) {
        super(name, 10, 24, eraName, allowedEquipment);
    }

    @Override
    public String describe() {
        return "Infantryman(" + getName() + ")";
    }

    @Override
    public void accept(visitor.SoldierVisitor visitor) {
        visitor.visit(this);
    }
}
