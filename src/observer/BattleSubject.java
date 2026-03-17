package observer;

public interface BattleSubject {
    void attach(BattleObserver observer);
    void detach(BattleObserver observer);
    void notifyDeath();
}
