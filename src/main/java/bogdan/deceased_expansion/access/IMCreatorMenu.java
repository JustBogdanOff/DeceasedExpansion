package bogdan.deceased_expansion.access;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;

public interface IMCreatorMenu {
    default void redoMenu(Container container, Inventory inventory){
        dead$clearSlots();
        dead$setContainer(container);
        dead$reInitSlots(container);
        dead$reInitPlayerInventory(inventory);
    }
    void dead$reInitPlayerInventory(Inventory inventory);
    void dead$clearSlots();
    void dead$reInitSlots(Container container);
    void dead$setContainer(Container container);
    Container dead$getContainer();
}
