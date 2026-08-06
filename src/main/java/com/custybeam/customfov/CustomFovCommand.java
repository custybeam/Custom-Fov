package com.custybeam.customfov;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.fabricmc.fabric.api.client.command.v1.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v1.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.TextComponent;

public class CustomFovCommand {
    public CustomFovCommand(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal("fov")
                .then(ClientCommandManager.argument("value", DoubleArgumentType.doubleArg())
                        .executes(context -> {
                            double newFov = DoubleArgumentType.getDouble(context, "value");

                            Minecraft.getInstance().options.fov = newFov;
                            Minecraft.getInstance().options.save();

                            context.getSource().sendFeedback(new TextComponent("FOV set to " + newFov));

                            return 1;
                        })
                )
        );
    }
}