package bogdan.deceased_expansion;

import net.minecraftforge.common.ForgeConfigSpec;

public class DeceasedCommonConfig {
    public static final ForgeConfigSpec COMMON_SPEC;

    static {
        var builder = new ForgeConfigSpec.Builder();

        COMMON_SPEC = builder.build();
    }
}
