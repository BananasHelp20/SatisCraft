package net.bananashelp20.satiscraft.block;

import net.bananashelp20.satiscraft.SatisCraft;
import net.bananashelp20.satiscraft.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SatisCraft.MOD_ID);

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static DeferredBlock<Block> createSimpleBlock(String name, float destroyTime, int explosionResistance, SoundType sound) {
        return registerBlock(name, () -> new Block(BlockBehaviour.Properties.of()
                        .strength(destroyTime, explosionResistance)
                        .sound(sound)
                        .requiresCorrectToolForDrops()
                )
        );
    }

    public static DeferredBlock<Block> createBlockWithDescription(String name, float destroyTime, int explosionTime, SoundType sound, String descriptionName) {
        return registerBlock(name,
                () -> new Block(BlockBehaviour.Properties.of()
                        .strength(destroyTime, explosionTime)
                        .sound(sound)
                        .requiresCorrectToolForDrops()) {
                    @Override
                    public void appendHoverText(ItemStack pStack, Item.TooltipContext pContext, List<Component> pTooltipComponents, TooltipFlag pTooltipFlag) {
                        pTooltipComponents.add(Component.translatable(descriptionName));
                        super.appendHoverText(pStack, pContext, pTooltipComponents, pTooltipFlag);
                    }
                }
        );
    }

    //simple blocks

    //non-block blocks and special blocks

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
