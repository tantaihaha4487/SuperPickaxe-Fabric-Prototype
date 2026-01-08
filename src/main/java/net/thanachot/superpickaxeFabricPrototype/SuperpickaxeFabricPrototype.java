package net.thanachot.superpickaxeFabricPrototype;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.thanachot.superpickaxeFabricPrototype.event.SuperPickaxeUsageEvent;
import net.thanachot.superpickaxeFabricPrototype.item.ModItems;

public class SuperpickaxeFabricPrototype implements ModInitializer {

    public static final String MOD_ID = "superpickaxe-fabric-prototype";


    @Override
    public void onInitialize() {
        ModItems.registerModItems();

        PlayerBlockBreakEvents.BEFORE.register(new SuperPickaxeUsageEvent());
    }
}
