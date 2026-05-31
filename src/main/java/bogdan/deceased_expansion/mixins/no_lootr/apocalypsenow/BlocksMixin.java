package bogdan.deceased_expansion.mixins.no_lootr.apocalypsenow;

import bogdan.deceased_expansion.access.IInteractable;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.mcreator.apocalypsenow.block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = {
        AcaciacrateBlock.class, AcaciaPlanksStashBlock.class, BirchcrateBlock.class,
        BirchPlanksStashBlock.class, BlackpetrolbarrelBlock.class, BluepetrolbarrelBlock.class,
        BrownpetrolbarrelBlock.class, CarboardboxBlock.class, CherrycrateBlock.class,
        CherryPlanksStashBlock.class, CokevendingmachineBlock.class, CorpseclothBlock.class,
        CorpsesackBlock.class, CyanpetrolbarrelBlock.class, DarkcrateBlock.class,
        DarkPlanksStashBlock.class, DesertmilitarystorageBlock.class, EmptymarketshelvesBlock.class,
        GraypetrolbarrelBlock.class, GreenpetrolbarrelBlock.class, IceBlock.class,
        IroncrateBlock.class, IronlockerBlock.class, IronsafeBlock.class,
        JunglecrateBlock.class, JunglePlanksStashBlock.class, LargeshelvesBlock.class,
        LargeshelvesfillBlock.class, LightbluepetrolbarrelBlock.class, LigthgraypetrolbarrelBlock.class,
        LimepetrolbarrelBlock.class, MagazineBoxesBlock.class, MagentapetrolbarrelBlock.class,
        MangrovecrateBlock.class, MangrovePlanksStashBlock.class, MarketfridgeBlock.class,
        MarketshelvesBlock.class, MechanicsToolChestBlock.class, MedicalBoxBlock.class,
        MedicalStorageBlock.class, MedicineboxesBlock.class, MetalShelvesBlock.class,
        MetalshelvesfiveBlock.class, MetalshelvesoneBlock.class, MetalshelvesthreeBlock.class,
        MetalShevelstwoBlock.class, MetelshelvesfourBlock.class, MilitaryboxBlock.class,
        MilitarystorageBlock.class, OakPlanksStashBlock.class, OrangepetrolbarrelBlock.class,
        PalletStorageBlock.class, PetrolbarrelBlock.class, PinkpetrolbarrelBlock.class,
        PorpsivendingmachineBlock.class, PurplepetrolbarrelBlock.class,
        RedpetrolbarrelBlock.class, SedexboxBlock.class, SprucecrateBlock.class,
        SprucePlanksStashBlock.class, Trashcan1Block.class, TrashcanBlock.class,
        TrashcannBlock.class, WashingmachineBlock.class, WhitepetrolbarrelBlock.class,
        WoodencrateBlock.class, YellowpetrolbarrelBlock.class
})
abstract class BlocksMixin implements IInteractable {
    @WrapMethod(
            method = "use"
    )
    private InteractionResult dead$mcreatorIsWeird(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit, Operation<InteractionResult> original) {
        if (world.isClientSide()) {
            return InteractionResult.SUCCESS;
        } else {
            if (world.getBlockEntity(pos) instanceof MenuProvider menuProvider) {
                entity.openMenu(menuProvider);
            }

            return InteractionResult.CONSUME;
        }
    }
}
