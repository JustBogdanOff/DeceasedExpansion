package bogdan.deceased_expansion;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(DeceasedMain.MODID)
public class DeceasedMain {
    public static final String MODID = "deceased_expansion";
    public static final Logger LOGGER = LoggerFactory.getLogger("dc++");

    public DeceasedMain(FMLJavaModLoadingContext ctx) {
        DeceasedRegistry.init(ctx.getModEventBus());
    }
}
