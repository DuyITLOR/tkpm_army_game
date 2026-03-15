package character;
import core.BaseSoldier;

public final class Infantryman extends BaseSoldier {
    public Infantryman(String name) {
        super(name, 10, 24);
    }

    @Override
    public String describe() {
        return "Infantryman(" + getName() + ")";
    }
}
