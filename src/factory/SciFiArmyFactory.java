package factory;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import character.Horseman;
import character.Infantryman;
import core.Soldier;
import proxy.SoldierProxy;

public final class SciFiArmyFactory implements ArmyEraFactory {
    private static final Set<String> ALLOWED_EQUIPMENT = new HashSet<>(
        Arrays.asList("laser_sword", "bio_weapon", "nano_armor")
    );

    @Override
    public Soldier createInfantryman(String name) {
        return new SoldierProxy(new Infantryman(name, getEraName(), ALLOWED_EQUIPMENT));
    }

    @Override
    public Soldier createHorseman(String name) {
        return new SoldierProxy(new Horseman(name, getEraName(), ALLOWED_EQUIPMENT));
    }

    @Override
    public String getEraName() {
        return "ScienceFiction";
    }
}