package com.custybeam.customfov;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v1.ClientCommandManager;

public class CustomFovClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        new CustomFovCommand(ClientCommandManager.DISPATCHER);
    }
}