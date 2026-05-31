package bogdan.deceased_expansion.mixins.lootr.zombie_extreme;

import bogdan.deceased_expansion.access.IMCreatorBE;
import bogdan.deceased_expansion.access.IMCreatorMenu;
import bogdan.deceased_expansion.mixins.lootr.minecraft.AbstractContainerMenuAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import noobanidus.mods.lootr.api.inventory.ILootrInventory;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import zombie_extreme.world.inventory.*;

import java.util.Map;

@SuppressWarnings("unused")
@Mixin(value = {
        BirdsnestGUIMenu.class,
        BlackOpsCargoGUIMenu.class,
        CupboardGUIMenu.class,
        DeadBodyGUIMenu.class,
        DecomposingBackpackGUIMenu.class,
        FridgeGUIMenu.class,
        MedicalBoxGUIMenu.class,
        MilitaryCargoGUIMenu.class,
        NightStandGUIMenu.class,
        ToolBoxGUIMenu.class,
        TrashBucketGUIMenu.class,
        VendingMachineGUIMenu.class
})
public abstract class ContainerMenusMixin extends AbstractContainerMenu implements ILootrInventory, IMCreatorMenu {
    @Shadow(remap = false) private BlockEntity boundBlockEntity;

    protected ContainerMenusMixin(@Nullable MenuType<?> pMenuType, int pContainerId) {
        super(pMenuType, pContainerId);
    }

    public BaseContainerBlockEntity getBlockEntity(Level level) {
        return !level.isClientSide() ? (BaseContainerBlockEntity) boundBlockEntity : null;
    }

    public BlockPos getPos(){
        return boundBlockEntity.getBlockPos();
    }

    public NonNullList<ItemStack> getInventoryContents() {
        return ((IMCreatorBE) boundBlockEntity).dead$getItems();
    }

    public void dead$setContainer(Container container){
        this.dead$container = container;
    }

    public Container dead$getContainer(){
        return this.dead$container;
    }

    @Unique private Container dead$container;
    @Shadow(remap = false) @Final private Map<Integer, Slot> customSlots;

    public void dead$clearSlots(){
        slots.clear();
        ((AbstractContainerMenuAccess) this).dead$getLastSlots().clear();
        ((AbstractContainerMenuAccess) this).dead$getRemoteSlots().clear();
        customSlots.clear();
    }

    @Mixin(value = BirdsnestGUIMenu.class, remap = false)
    private abstract static class BirdsnestGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected BirdsnestGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container) {
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 61, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 79, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 97, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 35)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 35)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 35)));
        }
    }

    @Mixin(value = BlackOpsCargoGUIMenu.class, remap = false)
    private abstract static class BlackOpsCargoGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected BlackOpsCargoGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }

    @Mixin(value = CupboardGUIMenu.class, remap = false)
    private abstract static class CupboardGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected CupboardGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 52, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 70, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 88, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 106, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 52, 35)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 70, 35)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 88, 35)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 106, 35)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 52, 53)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 70, 53)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 88, 53)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 106, 53)));
        }
    }

    @Mixin(value = DeadBodyGUIMenu.class, remap = false)
    private abstract static class DeadBodyGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected DeadBodyGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }

    @Mixin(value = DecomposingBackpackGUIMenu.class, remap = false)
    private abstract static class DecomposingBackpackGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected DecomposingBackpackGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }

    @Mixin(value = FridgeGUIMenu.class, remap = false)
    private abstract static class FridgeGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected FridgeGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 26)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 26)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 26)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 26)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 26)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 26)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 26)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 26)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 26)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 44)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 44)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 44)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 44)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 44)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 44)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 44)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 44)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 44)));
        }
    }

    @Mixin(value = MedicalBoxGUIMenu.class, remap = false)
    private abstract static class MedicalBoxGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MedicalBoxGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
        }
    }

    @Mixin(value = MilitaryCargoGUIMenu.class, remap = false)
    private abstract static class MilitaryCargoGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MilitaryCargoGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }

    @Mixin(value = NightStandGUIMenu.class, remap = false)
    private abstract static class NightStandGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected NightStandGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }


    @Mixin(value = ToolBoxGUIMenu.class, remap = false)
    private abstract static class ToolBoxGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected ToolBoxGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 26)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 26)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 26)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 26)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 26)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 26)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 26)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 26)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 26)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 44)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 44)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 44)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 44)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 44)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 44)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 44)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 44)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 44)));
        }
    }

    @Mixin(value = TrashBucketGUIMenu.class, remap = false)
    private abstract static class TrashBucketGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected TrashBucketGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 61, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 79, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 97, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 35)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 35)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 35)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 61, 53)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 79, 53)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 97, 53)));
        }
    }

    @Mixin(value = VendingMachineGUIMenu.class, remap = false)
    private abstract static class VendingMachineGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected VendingMachineGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 53)));
        }
    }
}
