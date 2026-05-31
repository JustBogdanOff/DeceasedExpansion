package bogdan.deceased_expansion.content.minecraft;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AllowedTicketTypesConfig {
    public static Set<String> allowedTypeSubstrings = new HashSet<>(Arrays.asList(
            "poi",
            "portal",
            "light",
            "full",
            "chunky",
            "ftbchunks",
            "betterchunkloading"
    ));
}
