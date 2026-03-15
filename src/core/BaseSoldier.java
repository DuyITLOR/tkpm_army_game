package core;
public abstract class BaseSoldier implements Soldier {
    private final String name;
    private final int attackPower;
    private int vitality;
    private boolean alive;

    protected BaseSoldier(String name, int attackPower, int vitality) {
        this.name = name;
        this.attackPower = attackPower;
        this.vitality = vitality;
        this.alive = true;
    }

    protected String getName() {
        return name;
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
        return alive;
    }
}
