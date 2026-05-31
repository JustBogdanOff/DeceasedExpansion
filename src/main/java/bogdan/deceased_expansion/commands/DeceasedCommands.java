package bogdan.deceased_expansion.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class DeceasedCommands {
    public void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context) {
        if(Boolean.getBoolean("dead.rtp"))
            RTPCommand.register(dispatcher);
    }

    @SubscribeEvent
    public void registerCommand(RegisterCommandsEvent event){
        register(event.getDispatcher(), event.getBuildContext());
    }
}
