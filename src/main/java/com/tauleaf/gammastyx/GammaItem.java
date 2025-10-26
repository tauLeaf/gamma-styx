package com.tauleaf.gammastyx;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.*;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class GammaItem extends Item {
    private GammaItem(Settings settings) {
        super(settings);
    }

    public static final GammaItem TA_017 = register("ta-017", GammaItem::new, new Item.Settings()
            .rarity(Rarity.EPIC).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)
            .fireproof());
    public static final GammaItem TA_024_1A = register("ta-024-1a", GammaItem::new, new Item.Settings()
            );

    // В еду сначала добавляются эффекты и свойства, а потом уже строится полноценный item из них
    // с помощью метода builder()
    public static final ConsumableComponent POISON_FOOD_CONSUMABLE_COMPONENT = ConsumableComponents.food()
            // The duration is in ticks, 20 ticks = 1 second
            .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance
                    (StatusEffects.POISON, 6 * 20, 1), 1.0f))
            .build();
    public static final FoodComponent POISON_FOOD_COMPONENT = new FoodComponent.Builder()
            .alwaysEdible()
            .build();

    public static final GammaItem N1024_1B = register(
            "n1024-1b",
            GammaItem::new,
            new Item.Settings().food(POISON_FOOD_COMPONENT, POISON_FOOD_CONSUMABLE_COMPONENT)
    );

    public static final ToolMaterial TARIAN_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            455,
            6.0F,
            1.5F,
            22,
            GammaItem.REPAIRS_TARIAN_ARMOR
    );

    public static final TagKey<Item> REPAIRS_TARIAN_ARMOR = TagKey.of(Registries.ITEM.getKey(),
            Identifier.of(GammaStyx.MOD_ID, "repairs_tarian_armor"));

    public static final GammaItem TARIAN_SWORD = register(
            "tarian_sword",
            GammaItem::new,
            new Item.Settings().sword(TARIAN_TOOL_MATERIAL, 1.5f, 6.0f)
    );


    // Это метод для упрощения. Он принимает строковый идентификатор, некоторые настройки товара и фабрику
    // для создания экземпляра Item.
    // Этот метод создаст предмет с указанным идентификатором и зарегистрирует его в реестре предметов игры.
    public static GammaItem register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        // Create the item key.
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(GammaStyx.MOD_ID, name));

        // Create the item instance.
        GammaItem item = (GammaItem) itemFactory.apply(settings.registryKey(itemKey));

        // Register the item.
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    // Метод вызывается в FirstMod, чтобы поля статические прорабатывались и были доступны в основном классе
    public static void initialize() {
        // Get the event for modifying entries in the ingredients group.
        // And register an event handler that adds our suspicious item to the ingredients group.
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register((itemGroup) -> itemGroup.add(TA_017));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register((itemGroup) -> itemGroup.add(TA_024_1A));

        
    }

//    @Override
//    public ActionResult use(World world, PlayerEntity user, Hand hand) {
//        user.playSound(SoundEvents.BLOCK_WOOL_BREAK, 1.0F, 1.0F);
//        return ActionResult.SUCCESS;
//    }
}
