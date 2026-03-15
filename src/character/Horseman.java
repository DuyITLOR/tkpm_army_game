package character;
import core.BaseSoldier;

public final class Horseman extends BaseSoldier {
    public Horseman(String name) {
        super(name, 14, 28);
    }

    @Override
    public String describe() {
        return "Horseman(" + getName() + ")";
    }
}
