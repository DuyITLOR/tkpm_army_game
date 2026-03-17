package visitor;

import character.Horseman;
import character.Infantryman;
import equipment.EquipmentDecorator;
import group.SoldierGroup;
import proxy.SoldierProxy;

public interface SoldierVisitor {
    void visit(Infantryman infantryman);
    void visit(Horseman horseman);
    void visit(SoldierGroup group);
    void visit(SoldierProxy proxy);
    void visit(EquipmentDecorator decorator);
}
