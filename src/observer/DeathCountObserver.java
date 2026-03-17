package observer;

public final class DeathCountObserver implements BattleObserver {
    private static final DeathCountObserver INSTANCE = new DeathCountObserver();
    private static boolean initialized = false;
    private int deathCount = 0;

    private DeathCountObserver() {
        if (initialized) {
            throw new IllegalStateException("Use getInstance() instead of creating DeathCountObserver directly");
        }
        initialized = true;
    }

    public static DeathCountObserver getInstance() {
        return INSTANCE;
    }

    @Override
    public void onSoldierDeath(String soldierName) {
        deathCount++;
        System.out.println("[DeathCountObserver] RIP! Total casualties so far: " + deathCount);
    }
    
    public int getDeathCount() {
        return deathCount;
    }
}
