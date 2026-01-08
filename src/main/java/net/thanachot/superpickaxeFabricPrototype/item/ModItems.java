package net.thanachot.superpickaxeFabricPrototype.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.thanachot.superpickaxeFabricPrototype.SuperpickaxeFabricPrototype;
import net.thanachot.superpickaxeFabricPrototype.item.custom.SuperPickaxeItem;

public class ModItems {

    public static final Item SUPER_NETHERITE_PICKAXE = registerItem("super_netherite_pickaxe",
            new SuperPickaxeItem(new Item.Settings()
                    .pickaxe(ToolMaterial.NETHERITE, 7f, -1.4f)
                    .registryKey(createKey("super_netherite_pickaxe"))));

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(SUPER_NETHERITE_PICKAXE);
        });
    }

    private static RegistryKey<Item> createKey(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(SuperpickaxeFabricPrototype.MOD_ID, name));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(SuperpickaxeFabricPrototype.MOD_ID, name), item);
    }
}
