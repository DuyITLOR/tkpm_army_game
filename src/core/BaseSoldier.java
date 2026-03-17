package core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import equipment.ConfiguredEquipmentDecorator;
import observer.BattleObserver;
import observer.BattleSubject;
import observer.DeathCountObserver;
import observer.DeathNotifierObserver;

public abstract class BaseSoldier implements Soldier, BattleSubject {
    private static final Map<String, Function<Soldier, Soldier>> EQUIPMENT_BUILDERS =
        new HashMap<>();

    static {
        registerEquipment("shield", equipment.ShieldDecorator::new);
        registerEquipment("sword", equipment.SwordDecorator::new);
        registerEquipment("spear", soldier -> new ConfiguredEquipmentDecorator(soldier, "spear", "Spear", 4, 0, 4));
        registerEquipment("armor", soldier -> new ConfiguredEquipmentDecorator(soldier, "armor", "Armor", 0, 5, 5));
        registerEquipment("rifle", soldier -> new ConfiguredEquipmentDecorator(soldier, "rifle", "Rifle", 8, 0, 6));
        registerEquipment("grenade", soldier -> new ConfiguredEquipmentDecorator(soldier, "grenade", "Grenade", 12, 0, 1));
        registerEquipment("helmet", soldier -> new ConfiguredEquipmentDecorator(soldier, "helmet", "Helmet", 0, 3, 5));
        registerEquipment("laser_sword", soldier -> new ConfiguredEquipmentDecorator(soldier, "laser_sword", "LaserSword", 10, 0, 7));
        registerEquipment("bio_weapon", soldier -> new ConfiguredEquipmentDecorator(soldier, "bio_weapon", "BioWeapon", 13, 0, 5));
        registerEquipment("nano_armor", soldier -> new ConfiguredEquipmentDecorator(soldier, "nano_armor", "NanoArmor", 0, 8, 7));
    }

    private final String name;
    private final int attackPower;
    private final String eraName;
    private final Set<String> allowedEquipment;
    private int vitality;
    private boolean alive;
    private final List<BattleObserver> observers = new ArrayList<>();

    protected BaseSoldier(String name, int attackPower, int vitality) {
        this(name, attackPower, vitality, "Default", new HashSet<String>());
        this.allowedEquipment.add("shield");
        this.allowedEquipment.add("sword");
    }

    protected BaseSoldier(String name, int attackPower, int vitality, String eraName, Set<String> allowedEquipment) {
        this.name = name;
        this.attackPower = attackPower;
        this.eraName = eraName;
        this.allowedEquipment = new HashSet<>();
        for (String equipmentType : allowedEquipment) {
            this.allowedEquipment.add(normalizeType(equipmentType));
        }
        this.vitality = vitality;
        this.alive = true;
        
        // Auto-attach global singletons for event tracking
        attach(DeathCountObserver.getInstance());
        attach(DeathNotifierObserver.getInstance());
    }

    protected String getName() {
        return name;
    }

    protected String getEraName() {
        return eraName;
    }

    public static void registerEquipment(String equipmentType, Function<Soldier, Soldier> builder) {
        EQUIPMENT_BUILDERS.put(normalizeType(equipmentType), builder);
    }

    public static Soldier equipWith(Soldier soldier, String equipmentType) {
        String normalizedType = normalizeType(equipmentType);
        BaseSoldier baseSoldier = findBaseSoldier(soldier);
        if (baseSoldier != null && !baseSoldier.supportsEquipment(normalizedType)) {
            throw new IllegalArgumentException(
                baseSoldier.describe() + " belongs to era " + baseSoldier.getEraName()
                    + " and cannot use equipment " + normalizedType
            );
        }

        Function<Soldier, Soldier> builder = EQUIPMENT_BUILDERS.get(normalizedType);
        if (builder == null) {
            throw new IllegalArgumentException("Unsupported equipment type: " + equipmentType);
        }
        return builder.apply(soldier);
    }

    private static String normalizeType(String equipmentType) {
        return equipmentType.trim().toLowerCase(Locale.ROOT);
    }

    private static BaseSoldier findBaseSoldier(Soldier soldier) {
        Soldier current = soldier;
        while (current instanceof equipment.EquipmentDecorator) {
            current = ((equipment.EquipmentDecorator) current).getWrapped();
        }

        if (current instanceof BaseSoldier) {
            return (BaseSoldier) current;
        }
        return null;
    }

    public boolean supportsEquipment(String equipmentType) {
        return allowedEquipment.contains(normalizeType(equipmentType));
    }

    @Override
    public int hit() {
        System.out.println(describe() + ".hit() -> base attack " + attackPower);
        return attackPower;
    }

    @Override
    public boolean wardOff(int strength) {
        System.out.println(describe() + ".wardOff(" + strength + ") -> vitality " + vitality);

        if (!alive) {
            System.out.println(describe() + " is already dead");
            return false;
        }

        vitality -= strength;
        alive = vitality > 0;
        System.out.println(describe() + " after defense -> vitality " + vitality + ", alive=" + alive);
        
        if (!alive) {
            notifyDeath();
        }
        return alive;
    }

    @Override
    public Soldier addEquipment(String equipmentType) {
        return equipWith(this, equipmentType);
    }

    @Override
    public boolean isBaseSoldier() {
        return true;
    }

    @Override
    public void attach(BattleObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(BattleObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyDeath() {
        for (BattleObserver observer : observers) {
            observer.onSoldierDeath(this.name);
        }
    }
}
