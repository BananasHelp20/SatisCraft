package net.bananashelp20.satiscraft.datagen;

import net.bananashelp20.satiscraft.SatisCraft;
import net.bananashelp20.satiscraft.block.ModBlocks;
import net.bananashelp20.satiscraft.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {

    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SatisCraft.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)

        ;

        tag(BlockTags.MINEABLE_WITH_AXE)

        ;

        tag(BlockTags.MINEABLE_WITH_HOE)

        ;

        tag(BlockTags.MINEABLE_WITH_SHOVEL)

        ;

        tag(BlockTags.NEEDS_IRON_TOOL)

        ;

        tag(BlockTags.NEEDS_DIAMOND_TOOL)

        ;
    }
}
