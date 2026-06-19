package com.call13.spice.core.registry;

import com.call13.spice.Spice;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Spice.MODID);

    public static final DeferredItem<Item> BAKED_APPLE = ITEMS.registerSimpleItem("baked_apple", new Item.Properties().food(new FoodProperties.Builder()
            .alwaysEdible().nutrition(6).saturationModifier(5f).build()));

    public static <T extends Item> DeferredItem<T> registerItem(String name, final Supplier<T> supplier){
        DeferredItem<T> item = ITEMS.register(name, supplier);
        return item;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}