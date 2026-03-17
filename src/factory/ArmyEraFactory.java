package factory;

import core.Soldier;

public interface ArmyEraFactory {
    Soldier createInfantryman(String name);

    Soldier createHorseman(String name);

    String getEraName();
}