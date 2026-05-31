package bogdan.deceased_expansion.mixins;

import bogdan.deceased_expansion.DeceasedMain;
import net.minecraftforge.fml.loading.FMLPaths;
import org.spongepowered.asm.service.MixinService;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public final class DeceasedEarlyConfig {
    public static final boolean CONVERT;
    public static final boolean NO_SPLIT;
    public static final boolean MERGE;
    private static final HashMap<String, Boolean> config;

    static{
        config = loadConfig();
        CONVERT = config.get("convert") || Boolean.getBoolean("dead.convert");
        NO_SPLIT = config.get("no_split") || Boolean.getBoolean("dead.no_split");
        MERGE = config.get("merge") || Boolean.getBoolean("dead.merge");
    }

    private static HashMap<String, Boolean> loadConfig(){
        var logger = MixinService.getService().getLogger("mixin.dc++");

        HashMap<String, Boolean> result = new HashMap<>();
        result.put("convert", false);
        result.put("no_split", false);
        result.put("merge", false);
        Path configPath = FMLPaths.CONFIGDIR.get().resolve(DeceasedMain.MODID + ".cfg");

        if (!configPath.toFile().exists()) {
            try{
                if(!configPath.toFile().createNewFile()){
                    logger.error("Unable to create config file");
                    return result;
                }
            } catch (IOException ignore) {
                logger.error("An error occurred while trying to create config file");
            }
        }

        try (var reader = Files.newBufferedReader(configPath)) {
            reader.lines().filter(line -> !line.startsWith("#")).forEach(line -> {
                boolean value = Boolean.parseBoolean(line.substring(line.indexOf('=') + 1).strip());
                if(line.contains("convert")) {
                    result.put("convert", value);
                }

                if(line.contains("no_split")) {
                    result.put("no_split", value);
                }

                if(line.contains("merge")) {
                    result.put("merge", value);
                }
            });

            try (var writer = new FileWriter(configPath.toFile())) {
                writer.flush();
                writer.write("""
                            # Setting this to 'true' will convert most container blocks found in buildings into player-instanced containers\s
                            convert=%s\s
                            # Setting this to 'true' will prevent splitting items when building loot tables, preventing over-fills\s
                            no_split=%s\s
                            # Setting this to 'true' will merge items rolled in loot tables, potentially preventing over-fills\s
                            merge=%s""".formatted(result.get("convert"), result.get("no_split"), result.get("merge"))
                );
            } catch (IOException ignore) {
                logger.error("Unable to retrieve config file");
            }
        } catch (IOException ignore) {
            logger.error("Unable to retrieve config file");
        }

        return result;
    }
}
