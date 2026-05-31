package bogdan.deceased_expansion;

import bogdan.deceased_expansion.content.items.PitySlipItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class DeceasedRegistry {
    public static void init(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DeceasedMain.MODID);
    public static final RegistryObject<Item> PITY_SLIP = ITEMS.register("pity_slip", PitySlipItem::new);
}
