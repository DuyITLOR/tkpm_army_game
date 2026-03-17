package visitor;

import character.Horseman;
import character.Infantryman;
import core.Soldier;
import equipment.EquipmentDecorator;
import group.SoldierGroup;
import proxy.SoldierProxy;

public class CountVisitor implements SoldierVisitor {
    private int infantryCount = 0;
    private int horsemanCount = 0;

    @Override
    public void visit(Infantryman infantryman) {
        infantryCount++;
    }

    @Override
    public void visit(Horseman horseman) {
        horsemanCount++;
    }

    @Override
    public void visit(SoldierGroup group) {
        // Traverse children to count soldiers
        for (Soldier child : group.getChildren()) {
            child.accept(this);
        }
    }

    @Override
    public void visit(SoldierProxy proxy) {
        // Traversal is handled by proxy.accept()
    }

    @Override
    public void visit(EquipmentDecorator decorator) {
        // Traversal is handled by decorator.accept()
    }

    public void printResult() {
        int totalSoldiers = infantryCount + horsemanCount;
        System.out.println("\n=== ARMY COMPOSITION ===");
        System.out.println("Total Soldiers: " + totalSoldiers);
        System.out.println("  - Infantryman: " + infantryCount);
        System.out.println("  - Horseman: " + horsemanCount);
        System.out.println("========================");
    }
}
