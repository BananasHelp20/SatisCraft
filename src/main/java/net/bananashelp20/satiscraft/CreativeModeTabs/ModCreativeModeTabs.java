package net.bananashelp20.satiscraft.CreativeModeTabs;

import net.bananashelp20.satiscraft.SatisCraft;
import net.bananashelp20.satiscraft.RegistryClass;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SatisCraft.MOD_ID);

//    public static final Supplier<CreativeModeTab> SATISCRAFT_INGREDIENTS_TAB = CREATIVE_MODE_TABS.register("forger_mod_ingredients_tab",
//            () -> CreativeModeTab.builder()
//                    .icon(() -> new ItemStack(RegistryClass.getDisplayItemForSatisIngredientsTab()))
//                    .title(Component.translatable("creativetab.forgermod.forger_ingredients_tab"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        ItemLike[] ingredientTabRegister = RegistryClass.getIngredientTabRegister();
//                        for (int i = 0; i < ingredientTabRegister.length; i++) {
//                            output.accept(ingredientTabRegister[i]);
//                        }
//                    }).build());
//
//    public static final Supplier<CreativeModeTab> SATISCRAFT_WEAPONS_TAB = CREATIVE_MODE_TABS.register("satiscraft_weapons_tab",
//            () -> CreativeModeTab.builder()
//                    .icon(() -> new ItemStack(RegistryClass.getDisplayItemForSatisWeaponsTab()))
//                    .title(Component.translatable("creativetab.forgermod.forger_weapons_tab"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        ItemLike[] weaponTabRegister = RegistryClass.getWeaponTabRegister();
//                        for (int i = 0; i < weaponTabRegister.length; i++) {
//                            output.accept(weaponTabRegister[i]);
//                        }
//                    }).build());
//
//    public static final Supplier<CreativeModeTab> SATISCRAFT_ITEMS_TAB = CREATIVE_MODE_TABS.register("satiscraft_items_tab",
//            () -> CreativeModeTab.builder()
//                    .icon(() -> new ItemStack(RegistryClass.getDisplayItemForSatisItemsTab()))
//                    .title(Component.translatable("creativetab.forgermod.forger_items_tab"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        ItemLike[] itemTabRegister = RegistryClass.getItemTabRegister();
//                        for (int i = 0; i < itemTabRegister.length; i++) {
//                            output.accept(itemTabRegister[i]);
//                        }
//                    }).build());
//
//    public static final Supplier<CreativeModeTab> SATISCRAFT_MISCELLANEOUS_TAB = CREATIVE_MODE_TABS.register("satiscraft_miscellaneous_tab",
//            () -> CreativeModeTab.builder()
//                    .icon(() -> new ItemStack(RegistryClass.getDisplayItemForSatisMiscellaneousTab()))
//                    .title(Component.translatable("creativetab.forgermod.forger_miscellaneous_tab"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        ItemLike[] miscellaneousTabRegister = RegistryClass.getMiscellaneousTabRegister();
//                        for (int i = 0; i < miscellaneousTabRegister.length; i++) {
//                            output.accept(miscellaneousTabRegister[i]);
//                        }
//                    }).build());
//
//    public static final Supplier<CreativeModeTab> SATISCRAFT_BLOCKS_TAB = CREATIVE_MODE_TABS.register("satiscraft_blocks_tab",
//            () -> CreativeModeTab.builder()
//                    .icon(() -> new ItemStack(RegistryClass.getDisplayItemForSatisBlocksTab()))
//                    .title(Component.translatable("creativetab.forgermod.forger_blocks_tab"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        ItemLike[] blocksTabRegister = RegistryClass.getBlocksTabRegister();
//                        for (int i = 0; i < blocksTabRegister.length; i++) {
//                            output.accept(blocksTabRegister[i]);
//                        }
//                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
