package group;

import core.Soldier;
import java.util.ArrayList;
import java.util.List;

public class SoldierGroup implements Soldier {
    private final String name;
    private final List<Soldier> children;

    public SoldierGroup(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void add(Soldier soldier) {
        children.add(soldier);
        System.out.println("[Group " + name + "] added " + soldier.describe());
    }

    public void remove(Soldier soldier) {
        children.remove(soldier);
        System.out.println("[Group " + name + "] removed a soldier");
    }

    @Override
    public int hit() {
        System.out.println(describe() + " is attacking!");
        int totalAttack = 0;
        for (Soldier child : children) {
            totalAttack += child.hit();
        }
        System.out.println(">> [Group " + name + "] Total Attack: " + totalAttack);
        return totalAttack;
    }

    @Override
    public boolean wardOff(int strength) {
        System.out.println(describe() + " is defending against attack of strength " + strength);
        
        List<Soldier> activeDefenders = new ArrayList<>(children);
        
        if (activeDefenders.isEmpty()) {
            System.out.println("[Group " + name + "] has no members to defend!");
            return false;
        }

        int damagePerSoldier = strength / activeDefenders.size();
        int remainder = strength % activeDefenders.size();

        boolean anyAlive = false;
        for (int i = 0; i < activeDefenders.size(); i++) {
            int damageToTake = damagePerSoldier + (i == 0 ? remainder : 0);
            boolean survived = activeDefenders.get(i).wardOff(damageToTake);
            if (survived) {
                anyAlive = true;
            }
        }

        return anyAlive;
    }

    @Override
    public String describe() {
        return "Group(" + name + ", size=" + children.size() + ")";
    }

    @Override
    public Soldier addEquipment(String equipmentType) {
        System.out.println("[Group " + name + "] Equipping all members with " + equipmentType);
        for (int i = 0; i < children.size(); i++) {
            Soldier updatedChild = children.get(i).addEquipment(equipmentType);
            children.set(i, updatedChild); // Update reference in case decorator wraps it
        }
        return this;
    }

    @Override
    public void accept(visitor.SoldierVisitor visitor) {
        visitor.visit(this);
        // Visitors handle their own traversal strategy
    }

    public String getName() {
        return name;
    }

    public List<Soldier> getChildren() {
        return children;
    }

    @Override
    public boolean isBaseSoldier() {
        return false;
    }
}
