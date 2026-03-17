package observer;

public final class DeathNotifierObserver implements BattleObserver {
    private static final DeathNotifierObserver INSTANCE = new DeathNotifierObserver();
    private static boolean initialized = false;

    private DeathNotifierObserver() {
        if (initialized) {
            throw new IllegalStateException("Use getInstance() instead of creating DeathNotifierObserver directly");
        }
        initialized = true;
    }

    public static DeathNotifierObserver getInstance() {
        return INSTANCE;
    }

    @Override
    public void onSoldierDeath(String soldierName) {
        System.out.println("[DeathNotifierObserver] Soldier '" + soldierName + "' has died in battle. Preparing apology email for their friends/family...");
    }
}
