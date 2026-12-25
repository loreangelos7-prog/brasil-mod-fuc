package br.mod;

import net.fabricmc.api.ModInitializer;

public class BrasilMod implements ModInitializer {
    public static final String ID = "brasil";

    @Override
    public void onInitialize() {
        ModEntities.init();
        ModItems.init();
    }
}
