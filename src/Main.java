import core.Soldier;
import group.SoldierGroup;
import proxy.SoldierProxy;
import character.Infantryman;
import character.Horseman;
import factory.ArmyEraFactory;
import factory.MedievalArmyFactory;
import factory.SciFiArmyFactory;
import factory.WorldWarArmyFactory;
import visitor.CountVisitor;
import visitor.DisplayVisitor;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        System.out.println("=== TEST COMPOSITE PATTERN ===");
        
        // Create individual Soldiers (Wrapped in Proxy to enforce equipment rules)
        Soldier s1 = new SoldierProxy(new Infantryman("John"));
        Soldier s2 = new SoldierProxy(new Infantryman("Doe"));
        Soldier s3 = new SoldierProxy(new Horseman("Knight"));

        // Create Squad 1
        SoldierGroup squad1 = new SoldierGroup("Squad 1");
        squad1.add(s1);
        squad1.add(s2);

        // Create Squad 2
        SoldierGroup squad2 = new SoldierGroup("Squad 2");
        squad2.add(s3);

        // Create Army (Composite of Groups)
        SoldierGroup army = new SoldierGroup("Army");
        army.add(squad1);
        army.add(squad2);
        
        System.out.println("\n--- The Army structure ---");
        System.out.println(army.describe());

        System.out.println("\n--- Equipping the entire Army with Shields ---");
        army.addEquipment("shield");
        
        System.out.println("\n--- Equipping the entire Army with Swords ---");
        army.addEquipment("sword");

        System.out.println("\n--- Army Attacks! ---");
        int totalDamage = army.hit();
        System.out.println("Total Army Damage: " + totalDamage);

        System.out.println("\n--- Army Defends against 90 damage ---");
        boolean survived = army.wardOff(90);
        System.out.println("Army Survived: " + survived);
        
        System.out.println("\n--- Checking individual member status via another hit ---");
        army.hit();

        System.out.println("\n=== TEST VISITOR PATTERN ===");
        
        System.out.println("Executing CountVisitor...");
        CountVisitor countVisitor = new CountVisitor();
        army.accept(countVisitor);
        countVisitor.printResult();

        System.out.println("\nExecuting DisplayVisitor...");
        DisplayVisitor displayVisitor = new DisplayVisitor();
        army.accept(displayVisitor);

        System.out.println("\n=== TEST OBSERVER PATTERN ===");
        observer.DeathCountObserver countObserverA = observer.DeathCountObserver.getInstance();
        observer.DeathCountObserver countObserverB = observer.DeathCountObserver.getInstance();
        observer.DeathNotifierObserver notifierObserverA = observer.DeathNotifierObserver.getInstance();
        observer.DeathNotifierObserver notifierObserverB = observer.DeathNotifierObserver.getInstance();

        System.out.println(
            "DeathCountObserver singleton check: " + (countObserverA == countObserverB)
        );
        System.out.println(
            "DeathNotifierObserver singleton check: " + (notifierObserverA == notifierObserverB)
        );
        System.out.println("Dealing a fatal blow to the entire army (1000 damage)...");
        army.wardOff(1000);
        
        System.out.println("Final casualty count via DeathCountObserver: " + countObserverA.getDeathCount());

        System.out.println("\n=== TEST ABSTRACT FACTORY PATTERN ===");
        ArmyEraFactory medievalFactory = new MedievalArmyFactory();
        ArmyEraFactory worldWarFactory = new WorldWarArmyFactory();
        ArmyEraFactory sciFiFactory = new SciFiArmyFactory();

        Soldier medievalInfantry = medievalFactory.createInfantryman("Arthur");
        Soldier worldWarHorseman = worldWarFactory.createHorseman("Rider1918");
        Soldier sciFiInfantry = sciFiFactory.createInfantryman("Nova");

        medievalInfantry.addEquipment("sword");
        medievalInfantry.addEquipment("armor");
        worldWarHorseman.addEquipment("rifle");
        worldWarHorseman.addEquipment("helmet");
        sciFiInfantry.addEquipment("laser_sword");
        sciFiInfantry.addEquipment("nano_armor");

        System.out.println("Medieval soldier: " + medievalInfantry.describe());
        System.out.println("WorldWar soldier: " + worldWarHorseman.describe());
        System.out.println("ScienceFiction soldier: " + sciFiInfantry.describe());

        try {
            medievalInfantry.addEquipment("laser_sword");
        } catch (IllegalArgumentException error) {
            System.out.println("Compatibility check works: " + error.getMessage());
        }
    }
}
