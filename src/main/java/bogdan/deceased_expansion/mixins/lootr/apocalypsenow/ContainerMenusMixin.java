package bogdan.deceased_expansion.mixins.lootr.apocalypsenow;

import bogdan.deceased_expansion.access.IMCreatorBE;
import bogdan.deceased_expansion.access.IMCreatorMenu;
import bogdan.deceased_expansion.mixins.lootr.minecraft.AbstractContainerMenuAccess;
import net.mcreator.apocalypsenow.world.inventory.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import noobanidus.mods.lootr.api.inventory.ILootrInventory;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;

import java.util.Map;

@Mixin(value = {
        AlicepackGUIMenu.class, CardboardGUIMenu.class, CorpseclothguiMenu.class, CorpsesackGUIMenu.class,
        CrateGUIMenu.class, HiddenstashplanksGUIMenu.class, IceGUIMenu.class, IronlockerboxguiMenu.class,
        IronsafeboxGUIMenu.class, LargeshelvesGUIMenu.class, MagazineboxesGUIMenu.class, MarketfridgeGUIMenu.class,
        MarketshelvesGUIMenu.class, MechanicstoolchestguiMenu.class, MedicalcrateboxGUIMenu.class,
        MedicalcrateGUIMenu.class, MedicineboxesGUIMenu.class, MilitarycrateGUIMenu.class, MilitarystorageGUIMenu.class,
        PalletstorageguiMenu.class, SedexGUIMenu.class, SuplyshelvesboxGUIMenu.class, SuplyshelvesGUIMenu.class,
        TrashcanguiMenu.class, TrashGUIMenu.class, VendingMachineGUIMenu.class, WashingmachineGUIMenu.class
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
        this.slots.clear();
        ((AbstractContainerMenuAccess) this).dead$getLastSlots().clear();
        ((AbstractContainerMenuAccess) this).dead$getRemoteSlots().clear();
        customSlots.clear();
    }

    @Mixin(value = AlicepackGUIMenu.class, remap = false)
    private abstract static class AlicepackGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected AlicepackGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 35 + sj * 18, 156 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 35 + si * 18, 214));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 34, 132)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 52, 132)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 70, 132)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 88, 132)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 106, 132)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 124, 132)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 142, 132)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 160, 132)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 178, 132)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 34, 114)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 52, 114)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 70, 114)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 88, 114)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 106, 114)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 124, 114)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 142, 114)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 160, 114)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 178, 114)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 34, 96)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 52, 96)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 70, 96)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 88, 96)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 106, 96)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 124, 96)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 142, 96)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 160, 96)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 178, 96)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 34, 78)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 52, 78)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 70, 78)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 88, 78)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 106, 78)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 124, 78)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 142, 78)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 160, 78)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 178, 78)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 34, 60)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 52, 60)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 70, 60)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 88, 60)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 106, 60)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 124, 60)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 142, 60)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 160, 60)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 178, 60)));
            this.customSlots.put(45, this.addSlot(new Slot(container, 45, 34, 42)));
            this.customSlots.put(46, this.addSlot(new Slot(container, 46, 52, 42)));
            this.customSlots.put(47, this.addSlot(new Slot(container, 47, 70, 42)));
            this.customSlots.put(48, this.addSlot(new Slot(container, 48, 88, 42)));
            this.customSlots.put(49, this.addSlot(new Slot(container, 49, 106, 42)));
            this.customSlots.put(50, this.addSlot(new Slot(container, 50, 124, 42)));
            this.customSlots.put(51, this.addSlot(new Slot(container, 51, 142, 42)));
            this.customSlots.put(52, this.addSlot(new Slot(container, 52, 160, 42)));
            this.customSlots.put(53, this.addSlot(new Slot(container, 53, 178, 42)));
            this.customSlots.put(54, this.addSlot(new Slot(container, 54, 34, 24)));
            this.customSlots.put(55, this.addSlot(new Slot(container, 55, 52, 24)));
            this.customSlots.put(56, this.addSlot(new Slot(container, 56, 70, 24)));
            this.customSlots.put(57, this.addSlot(new Slot(container, 57, 88, 24)));
            this.customSlots.put(58, this.addSlot(new Slot(container, 58, 106, 24)));
            this.customSlots.put(59, this.addSlot(new Slot(container, 59, 124, 24)));
            this.customSlots.put(60, this.addSlot(new Slot(container, 60, 142, 24)));
            this.customSlots.put(61, this.addSlot(new Slot(container, 61, 160, 24)));
            this.customSlots.put(62, this.addSlot(new Slot(container, 62, 178, 24)));
            this.customSlots.put(63, this.addSlot(new Slot(container, 63, 16, 132)));
            this.customSlots.put(64, this.addSlot(new Slot(container, 64, 16, 114)));
            this.customSlots.put(65, this.addSlot(new Slot(container, 65, 16, 96)));
            this.customSlots.put(66, this.addSlot(new Slot(container, 66, 16, 78)));
            this.customSlots.put(67, this.addSlot(new Slot(container, 67, 16, 60)));
            this.customSlots.put(68, this.addSlot(new Slot(container, 68, 16, 42)));
            this.customSlots.put(69, this.addSlot(new Slot(container, 69, 16, 24)));
            this.customSlots.put(70, this.addSlot(new Slot(container, 70, 196, 132)));
            this.customSlots.put(71, this.addSlot(new Slot(container, 71, 196, 114)));
            this.customSlots.put(72, this.addSlot(new Slot(container, 72, 196, 96)));
            this.customSlots.put(73, this.addSlot(new Slot(container, 73, 196, 78)));
            this.customSlots.put(74, this.addSlot(new Slot(container, 74, 196, 60)));
            this.customSlots.put(75, this.addSlot(new Slot(container, 75, 196, 42)));
            this.customSlots.put(76, this.addSlot(new Slot(container, 76, 196, 24)));
            this.customSlots.put(77, this.addSlot(new Slot(container, 77, 205, 168)));
            this.customSlots.put(78, this.addSlot(new Slot(container, 78, 205, 186)));
            this.customSlots.put(79, this.addSlot(new Slot(container, 79, 205, 204)));
            this.customSlots.put(80, this.addSlot(new Slot(container, 80, 7, 168)));
            this.customSlots.put(81, this.addSlot(new Slot(container, 81, 7, 186)));
            this.customSlots.put(82, this.addSlot(new Slot(container, 82, 7, 204)));
        }
    }
    @Mixin(value = CardboardGUIMenu.class, remap = false)
    private abstract static class CardboardGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected CardboardGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = CorpseclothguiMenu.class, remap = false)
    private abstract static class CorpseclothguiMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected CorpseclothguiMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 26, 16)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 44, 16)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 62, 16)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 80, 16)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 98, 16)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 116, 16)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 134, 16)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 26, 34)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 44, 34)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 62, 34)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 80, 34)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 98, 34)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 116, 34)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 134, 34)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 26, 52)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 44, 52)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 62, 52)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 80, 52)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 98, 52)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 116, 52)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 134, 52)));
        }
    }
    @Mixin(value = CorpsesackGUIMenu.class, remap = false)
    private abstract static class CorpsesackGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected CorpsesackGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 26, 16)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 44, 16)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 62, 16)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 80, 16)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 98, 16)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 116, 16)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 134, 16)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 26, 34)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 44, 34)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 62, 34)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 80, 34)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 98, 34)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 116, 34)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 134, 34)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 26, 52)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 44, 52)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 62, 52)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 80, 52)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 98, 52)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 116, 52)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 134, 52)));
        }
    }
    @Mixin(value = CrateGUIMenu.class, remap = false)
    private abstract static class CrateGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected CrateGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = HiddenstashplanksGUIMenu.class, remap = false)
    private abstract static class HiddenstashplanksGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected HiddenstashplanksGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = IceGUIMenu.class, remap = false)
    private abstract static class IceGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected IceGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = IronlockerboxguiMenu.class, remap = false)
    private abstract static class IronlockerboxguiMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected IronlockerboxguiMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 119 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 8 + si * 18, 177));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 26, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 44, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 62, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 80, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 98, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 116, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 134, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 26, 35)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 44, 35)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 62, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 80, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 98, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 116, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 134, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 26, 53)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 44, 53)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 62, 53)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 80, 53)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 98, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 116, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 134, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 26, 71)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 44, 71)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 62, 71)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 80, 71)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 98, 71)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 116, 71)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 134, 71)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 26, 89)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 44, 89)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 62, 89)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 80, 89)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 98, 89)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 116, 89)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 134, 89)));
        }
    }
    @Mixin(value = IronsafeboxGUIMenu.class, remap = false)
    private abstract static class IronsafeboxGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected IronsafeboxGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 26, 16)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 44, 16)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 62, 16)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 80, 16)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 98, 16)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 116, 16)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 134, 16)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 26, 34)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 44, 34)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 62, 34)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 80, 34)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 98, 34)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 116, 34)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 134, 34)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 26, 52)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 44, 52)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 62, 52)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 80, 52)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 98, 52)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 116, 52)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 134, 52)));
        }
    }
    @Mixin(value = LargeshelvesGUIMenu.class, remap = false)
    private abstract static class LargeshelvesGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected LargeshelvesGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 23 + sj * 18, 130 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 23 + si * 18, 188));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(54, this.addSlot(new Slot(container, 54, 185, 95)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 23, 23)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 41, 23)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 59, 23)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 77, 23)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 95, 23)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 113, 23)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 131, 23)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 149, 23)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 167, 23)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 185, 23)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 5, 41)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 23, 41)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 41, 41)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 59, 41)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 77, 41)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 95, 41)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 113, 41)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 131, 41)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 149, 41)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 167, 41)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 185, 41)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 5, 59)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 23, 59)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 41, 59)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 59, 59)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 77, 59)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 95, 59)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 113, 59)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 131, 59)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 149, 59)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 167, 59)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 185, 59)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 5, 77)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 23, 77)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 41, 77)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 59, 77)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 77, 77)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 95, 77)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 113, 77)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 131, 77)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 149, 77)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 167, 77)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 185, 77)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 5, 95)));
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 5, 23)));
            this.customSlots.put(46, this.addSlot(new Slot(container, 46, 41, 95)));
            this.customSlots.put(47, this.addSlot(new Slot(container, 47, 59, 95)));
            this.customSlots.put(48, this.addSlot(new Slot(container, 48, 77, 95)));
            this.customSlots.put(49, this.addSlot(new Slot(container, 49, 95, 95)));
            this.customSlots.put(50, this.addSlot(new Slot(container, 50, 113, 95)));
            this.customSlots.put(51, this.addSlot(new Slot(container, 51, 131, 95)));
            this.customSlots.put(52, this.addSlot(new Slot(container, 52, 149, 95)));
            this.customSlots.put(45, this.addSlot(new Slot(container, 45, 23, 95)));
            this.customSlots.put(53, this.addSlot(new Slot(container, 53, 167, 95)));
        }
    }
    @Mixin(value = MagazineboxesGUIMenu.class, remap = false)
    private abstract static class MagazineboxesGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MagazineboxesGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 22)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 22)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 22)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 22)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 22)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 22)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 40)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 40)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 40)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 40)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 40)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 40)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 40)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 40)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 40)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 58)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 58)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 58)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 58)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 58)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 58)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 58)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 58)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 58)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 7, 76)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 25, 76)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 43, 76)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 61, 76)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 79, 76)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 97, 76)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 115, 76)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 133, 76)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 151, 76)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 7, 94)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 25, 94)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 43, 94)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 61, 94)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 79, 94)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 97, 94)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 115, 94)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 133, 94)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 151, 94)));
        }
    }
    @Mixin(value = MarketfridgeGUIMenu.class, remap = false)
    private abstract static class MarketfridgeGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MarketfridgeGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = MarketshelvesGUIMenu.class, remap = false)
    private abstract static class MarketshelvesGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MarketshelvesGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = MechanicstoolchestguiMenu.class, remap = false)
    private abstract static class MechanicstoolchestguiMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MechanicstoolchestguiMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 22)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 22)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 22)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 22)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 22)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 22)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 40)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 40)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 40)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 40)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 40)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 40)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 40)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 40)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 40)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 58)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 58)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 58)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 58)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 58)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 58)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 58)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 58)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 58)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 7, 76)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 25, 76)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 43, 76)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 61, 76)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 79, 76)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 97, 76)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 115, 76)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 133, 76)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 151, 76)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 7, 94)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 25, 94)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 43, 94)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 61, 94)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 79, 94)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 97, 94)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 115, 94)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 133, 94)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 151, 94)));
        }
    }
    @Mixin(value = MedicalcrateboxGUIMenu.class, remap = false)
    private abstract static class MedicalcrateboxGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MedicalcrateboxGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = MedicalcrateGUIMenu.class, remap = false)
    private abstract static class MedicalcrateGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MedicalcrateGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 62, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 80, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 98, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 40)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 40)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 40)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 62, 58)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 80, 58)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 98, 58)));
        }
    }
    @Mixin(value = MedicineboxesGUIMenu.class, remap = false)
    private abstract static class MedicineboxesGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MedicineboxesGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 22)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 22)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 22)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 22)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 22)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 22)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 40)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 40)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 40)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 40)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 40)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 40)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 40)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 40)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 40)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 58)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 58)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 58)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 58)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 58)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 58)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 58)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 58)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 58)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 7, 76)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 25, 76)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 43, 76)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 61, 76)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 79, 76)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 97, 76)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 115, 76)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 133, 76)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 151, 76)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 7, 94)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 25, 94)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 43, 94)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 61, 94)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 79, 94)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 97, 94)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 115, 94)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 133, 94)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 151, 94)));
        }
    }
    @Mixin(value = MilitarycrateGUIMenu.class, remap = false)
    private abstract static class MilitarycrateGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MilitarycrateGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = MilitarystorageGUIMenu.class, remap = false)
    private abstract static class MilitarystorageGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected MilitarystorageGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 22)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 22)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 22)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 22)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 22)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 22)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 40)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 40)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 40)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 40)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 40)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 40)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 40)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 40)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 40)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 58)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 58)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 58)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 58)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 58)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 58)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 58)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 58)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 58)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 7, 76)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 25, 76)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 43, 76)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 61, 76)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 79, 76)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 97, 76)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 115, 76)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 133, 76)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 151, 76)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 7, 94)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 25, 94)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 43, 94)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 61, 94)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 79, 94)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 97, 94)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 115, 94)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 133, 94)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 151, 94)));
        }
    }
    @Mixin(value = PalletstorageguiMenu.class, remap = false)
    private abstract static class PalletstorageguiMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected PalletstorageguiMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 43, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 61, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 79, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 97, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 115, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 43, 35)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 61, 35)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 79, 35)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 97, 35)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 115, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 53)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 53)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 53)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 53)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 53)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 53)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 53)));
        }
    }
    @Mixin(value = SedexGUIMenu.class, remap = false)
    private abstract static class SedexGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected SedexGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = SuplyshelvesboxGUIMenu.class, remap = false)
    private abstract static class SuplyshelvesboxGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected SuplyshelvesboxGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 7, 22)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 25, 22)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 43, 22)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 61, 22)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 79, 22)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 97, 22)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 115, 22)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 133, 22)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 151, 22)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 7, 40)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 25, 40)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 43, 40)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 61, 40)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 79, 40)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 97, 40)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 115, 40)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 133, 40)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 151, 40)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 7, 58)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 25, 58)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 43, 58)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 61, 58)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 79, 58)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 97, 58)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 115, 58)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 133, 58)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 151, 58)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 7, 76)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 25, 76)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 43, 76)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 61, 76)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 79, 76)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 97, 76)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 115, 76)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 133, 76)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 151, 76)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 7, 94)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 25, 94)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 43, 94)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 61, 94)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 79, 94)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 97, 94)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 115, 94)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 133, 94)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 151, 94)));
        }
    }
    @Mixin(value = SuplyshelvesGUIMenu.class, remap = false)
    private abstract static class SuplyshelvesGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected SuplyshelvesGUIMenuMixin(MenuType<?> menuType, int id){
            super(menuType, id);
        }

        public void dead$reInitPlayerInventory(Inventory inv){
            for(int si = 0; si < 3; ++si) {
                for(int sj = 0; sj < 9; ++sj) {
                    this.addSlot(new Slot(inv, sj + (si + 1) * 9, 7 + sj * 18, 129 + si * 18));
                }
            }

            for(int si = 0; si < 9; ++si) {
                this.addSlot(new Slot(inv, si, 7 + si * 18, 187));
            }
        }

        @Shadow @Final private Map<Integer, Slot> customSlots;

        public void dead$reInitSlots(Container container){
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 132, 12)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 60, 12)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 78, 12)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 96, 12)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 114, 12)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 132, 30)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 114, 30)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 78, 30)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 96, 30)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 60, 30)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 132, 48)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 60, 48)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 78, 48)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 96, 48)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 114, 48)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 132, 66)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 60, 66)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 78, 66)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 96, 66)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 114, 66)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 132, 84)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 60, 84)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 78, 84)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 96, 84)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 114, 84)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 132, 102)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 60, 102)));
            this.customSlots.put(27, this.addSlot(new Slot(container, 27, 78, 102)));
            this.customSlots.put(28, this.addSlot(new Slot(container, 28, 96, 102)));
            this.customSlots.put(29, this.addSlot(new Slot(container, 29, 114, 102)));
            this.customSlots.put(30, this.addSlot(new Slot(container, 30, 150, 102)));
            this.customSlots.put(31, this.addSlot(new Slot(container, 31, 150, 84)));
            this.customSlots.put(32, this.addSlot(new Slot(container, 32, 150, 66)));
            this.customSlots.put(33, this.addSlot(new Slot(container, 33, 150, 48)));
            this.customSlots.put(34, this.addSlot(new Slot(container, 34, 150, 30)));
            this.customSlots.put(35, this.addSlot(new Slot(container, 35, 150, 12)));
            this.customSlots.put(36, this.addSlot(new Slot(container, 36, 42, 102)));
            this.customSlots.put(37, this.addSlot(new Slot(container, 37, 24, 102)));
            this.customSlots.put(38, this.addSlot(new Slot(container, 38, 6, 102)));
            this.customSlots.put(39, this.addSlot(new Slot(container, 39, 42, 84)));
            this.customSlots.put(40, this.addSlot(new Slot(container, 40, 24, 84)));
            this.customSlots.put(41, this.addSlot(new Slot(container, 41, 6, 84)));
            this.customSlots.put(42, this.addSlot(new Slot(container, 42, 42, 66)));
            this.customSlots.put(43, this.addSlot(new Slot(container, 43, 24, 66)));
            this.customSlots.put(44, this.addSlot(new Slot(container, 44, 6, 66)));
        }
    }
    @Mixin(value = TrashcanguiMenu.class, remap = false)
    private abstract static class TrashcanguiMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected TrashcanguiMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 26, 16)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 44, 16)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 62, 16)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 80, 16)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 98, 16)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 116, 16)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 134, 16)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 26, 34)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 44, 34)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 62, 34)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 80, 34)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 98, 34)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 116, 34)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 134, 34)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 26, 52)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 44, 52)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 62, 52)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 80, 52)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 98, 52)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 116, 52)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 134, 52)));
        }
    }
    @Mixin(value = TrashGUIMenu.class, remap = false)
    private abstract static class TrashGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected TrashGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 8, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 26, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 44, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 62, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 80, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 98, 17)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 116, 17)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 134, 17)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 152, 17)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 8, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 26, 35)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 44, 35)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 62, 35)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 80, 35)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 98, 35)));
            this.customSlots.put(15, this.addSlot(new Slot(container, 15, 116, 35)));
            this.customSlots.put(16, this.addSlot(new Slot(container, 16, 134, 35)));
            this.customSlots.put(17, this.addSlot(new Slot(container, 17, 152, 35)));
            this.customSlots.put(18, this.addSlot(new Slot(container, 18, 8, 53)));
            this.customSlots.put(19, this.addSlot(new Slot(container, 19, 26, 53)));
            this.customSlots.put(20, this.addSlot(new Slot(container, 20, 44, 53)));
            this.customSlots.put(21, this.addSlot(new Slot(container, 21, 62, 53)));
            this.customSlots.put(22, this.addSlot(new Slot(container, 22, 80, 53)));
            this.customSlots.put(23, this.addSlot(new Slot(container, 23, 98, 53)));
            this.customSlots.put(24, this.addSlot(new Slot(container, 24, 116, 53)));
            this.customSlots.put(25, this.addSlot(new Slot(container, 25, 134, 53)));
            this.customSlots.put(26, this.addSlot(new Slot(container, 26, 152, 53)));
        }
    }
    @Mixin(value = WashingmachineGUIMenu.class, remap = false)
    private abstract static class WashingmachineGUIMenuMixin extends AbstractContainerMenu implements IMCreatorMenu {
        protected WashingmachineGUIMenuMixin(MenuType<?> menuType, int id){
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
            this.customSlots.put(0, this.addSlot(new Slot(container, 0, 43, 17)));
            this.customSlots.put(1, this.addSlot(new Slot(container, 1, 61, 17)));
            this.customSlots.put(2, this.addSlot(new Slot(container, 2, 79, 17)));
            this.customSlots.put(3, this.addSlot(new Slot(container, 3, 97, 17)));
            this.customSlots.put(4, this.addSlot(new Slot(container, 4, 115, 17)));
            this.customSlots.put(5, this.addSlot(new Slot(container, 5, 43, 35)));
            this.customSlots.put(6, this.addSlot(new Slot(container, 6, 61, 35)));
            this.customSlots.put(7, this.addSlot(new Slot(container, 7, 79, 35)));
            this.customSlots.put(8, this.addSlot(new Slot(container, 8, 97, 35)));
            this.customSlots.put(9, this.addSlot(new Slot(container, 9, 115, 35)));
            this.customSlots.put(10, this.addSlot(new Slot(container, 10, 43, 53)));
            this.customSlots.put(11, this.addSlot(new Slot(container, 11, 61, 53)));
            this.customSlots.put(12, this.addSlot(new Slot(container, 12, 79, 53)));
            this.customSlots.put(13, this.addSlot(new Slot(container, 13, 97, 53)));
            this.customSlots.put(14, this.addSlot(new Slot(container, 14, 115, 53)));
        }
    }
}
