package net.matt.rnd.item;


import net.matt.rnd.Rnd;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class ModItems {

    public static final Identifier COCAINE_POWDER_ID = Identifier.of(Rnd.MOD_ID, "cocaine_powder");

    public static final Item COCAINE_POWDER = registerItem("cocaine_powder",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, COCAINE_POWDER_ID))));

    public static final Identifier COCA_LEAF_ID = Identifier.of(Rnd.MOD_ID, "coca_leaf");

    public static final Item COCA_LEAF = registerItem("coca_leaf",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, COCA_LEAF_ID))));

    public static final Identifier GASOLINE_ID = Identifier.of(Rnd.MOD_ID, "gasoline");

    public static final Item GASOLINE = registerItem("gasoline",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, GASOLINE_ID))));

    public static final Identifier GASOLINE_BASE_ID = Identifier.of(Rnd.MOD_ID, "gasoline_base");

    public static final Item GASOLINE_BASE = registerItem("gasoline_base",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, GASOLINE_BASE_ID))));

    public static final Identifier CRACK_COCAINE_ID = Identifier.of(Rnd.MOD_ID, "crack_cocaine");

    public static final Item CRACK_COCAINE = registerItem("crack_cocaine",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, CRACK_COCAINE_ID))));

    public static final Identifier WET_LEAVES_ID = Identifier.of(Rnd.MOD_ID, "wet_leaves");

    public static final Item WET_LEAVES = registerItem("wet_leaves",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, WET_LEAVES_ID))));

    public static final Identifier WET_MIXTURE_ID = Identifier.of(Rnd.MOD_ID, "wet_mixture");

    public static final Item WET_MIXTURE = registerItem("wet_mixture",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, WET_MIXTURE_ID))));

    public static final Identifier FILTER_ID = Identifier.of(Rnd.MOD_ID, "filter");

    public static final Item FILTER = registerItem("filter",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, FILTER_ID))));

    public static final Identifier RAW_COCAINE_ID = Identifier.of(Rnd.MOD_ID, "raw_cocaine");

    public static final Item RAW_COCAINE = registerItem("raw_cocaine",
            new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, RAW_COCAINE_ID))));



    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Rnd.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Rnd.LOGGER.info("Registering Mod Items for " + Rnd.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(COCAINE_POWDER);
            fabricItemGroupEntries.add(COCA_LEAF);
            fabricItemGroupEntries.add(GASOLINE);
            fabricItemGroupEntries.add(CRACK_COCAINE);
            fabricItemGroupEntries.add(GASOLINE_BASE);
            fabricItemGroupEntries.add(WET_LEAVES);
            fabricItemGroupEntries.add(WET_MIXTURE);
            fabricItemGroupEntries.add(RAW_COCAINE);
            fabricItemGroupEntries.add(FILTER);
        });

    }
}
