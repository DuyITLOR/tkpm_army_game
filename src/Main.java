import core.Soldier;
import equipment.ShieldDecorator;
import equipment.SwordDecorator;
import character.Infantryman;
import character.Horseman;


public final class Main {
    public static void main(String[] args) {
        Soldier[] soldiers = {
            new SwordDecorator(new ShieldDecorator(new Infantryman("DuyITLOR"))),
            new ShieldDecorator(new Horseman("NBL"))
        };

        for (Soldier soldier : soldiers) {
            System.out.println("\n=== " + soldier.describe() + " ===");
            
            int attack = soldier.hit();
            System.out.println(">> Attack result: " + attack);
            
            boolean survived = soldier.wardOff(12);
            System.out.println(">> Survived defense: " + survived);
        }
    }
}
