package visitor;

import character.Horseman;
import character.Infantryman;
import core.Soldier;
import equipment.EquipmentDecorator;
import group.SoldierGroup;
import proxy.SoldierProxy;

public class DisplayVisitor implements SoldierVisitor {
    private int indentLevel = 0;

    private String getIndent() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indentLevel; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    @Override
    public void visit(SoldierGroup group) {
        System.out.println(getIndent() + "[Group] " + group.getName() + " (Size: " + group.getChildren().size() + ")");
        indentLevel++;
        for (Soldier child : group.getChildren()) {
            child.accept(this);
        }
        indentLevel--;
    }

    @Override
    public void visit(Infantryman infantryman) {
        System.out.println(getIndent() + "[Soldier] " + infantryman.describe());
    }

    @Override
    public void visit(Horseman horseman) {
        System.out.println(getIndent() + "[Soldier] " + horseman.describe());
    }

    @Override
    public void visit(SoldierProxy proxy) {
        // Skip proxy node - let traversal continue through chain to base soldier
    }

    @Override
    public void visit(EquipmentDecorator decorator) {
        // Skip decorator nodes - only show base soldiers with their final decorated description
    }
}
