package cursedbread.oretrees;

import cursedbread.oretrees.blocks.OreTreesBlocks;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.Items;
import turniplabs.halplibe.helper.RecipeBuilder;
import turniplabs.halplibe.util.RecipeEntrypoint;

public class OreTreesCrafts implements RecipeEntrypoint {
	@Override
	public void initNamespaces() {
		RecipeBuilder.initNameSpace(OreTreesMain.MOD_ID);
		RecipeBuilder.getRecipeNamespace(OreTreesMain.MOD_ID);
	}

	Block[] ingr = {
		Blocks.BLOCK_COAL,
		Blocks.BLOCK_DIAMOND,
		Blocks.BLOCK_IRON,
		Blocks.BLOCK_GOLD,
		Blocks.BLOCK_REDSTONE,
		Blocks.BLOCK_LAPIS,
		Blocks.BLOCK_NETHER_COAL,
		Blocks.BLOCK_OLIVINE,
		Blocks.BLOCK_QUARTZ,
		Blocks.BLOCK_STEEL,
		Blocks.GLOWSTONE,
	};

	Block[] res = {
		OreTreesBlocks.SAPLING_COAL,
		OreTreesBlocks.SAPLING_DIAMOND,
		OreTreesBlocks.SAPLING_IRON,
		OreTreesBlocks.SAPLING_GOLD,
		OreTreesBlocks.SAPLING_REDSTONE,
		OreTreesBlocks.SAPLING_LAPIS,
		OreTreesBlocks.SAPLING_NETHERCOAL,
		OreTreesBlocks.SAPLING_OLIVINE,
		OreTreesBlocks.SAPLING_QUARTZ,
		OreTreesBlocks.SAPLING_STEEL,
		OreTreesBlocks.SAPLING_GLOWSTONE,
	};

	Block[] smeltingr = {
		OreTreesBlocks.LOG_COAL,
		OreTreesBlocks.LOG_DIAMOND,
		OreTreesBlocks.LOG_IRON,
		OreTreesBlocks.LOG_GOLD,
		OreTreesBlocks.LOG_REDSTONE,
		OreTreesBlocks.LOG_NETHERCOAL,
		OreTreesBlocks.LOG_OLIVINE,
		OreTreesBlocks.LOG_QUARTZ,
		OreTreesBlocks.LOG_STEEL,
		OreTreesBlocks.LOG_GLOWSTONE,
	};

	Item[] smeltres = {
		Items.COAL,
		Items.DIAMOND,
		Items.INGOT_IRON,
		Items.INGOT_GOLD,
		Items.DUST_REDSTONE,
		Items.NETHERCOAL,
		Items.OLIVINE,
		Items.QUARTZ,
		Items.INGOT_STEEL,
		Items.DUST_GLOWSTONE,
	};

	Block[] plankingr = {
		OreTreesBlocks.LOG_COAL,
		OreTreesBlocks.LOG_DIAMOND,
		OreTreesBlocks.LOG_IRON,
		OreTreesBlocks.LOG_GOLD,
		OreTreesBlocks.LOG_REDSTONE,
		OreTreesBlocks.LOG_LAPIS,
		OreTreesBlocks.LOG_NETHERCOAL,
		OreTreesBlocks.LOG_OLIVINE,
		OreTreesBlocks.LOG_QUARTZ,
		OreTreesBlocks.LOG_STEEL,
		OreTreesBlocks.LOG_GLOWSTONE,
	};

	int[] plankres = {
		15,
		3,
		0,
		4,
		14,
		11,
		1,
		5,
		6,
		15,
		4,
	};

	@Override
	public void onRecipesReady() {
		for (int i = 0; i < res.length; i++){
			RecipeBuilder.Shaped(OreTreesMain.MOD_ID)
				.setShape("XXX", "XSX", "XXX")
				.addInput('X', ingr[i])
				.addInput('S', Blocks.SAPLING_OAK)
				.create(res[i].getKey(), new ItemStack(res[i]));
		}

		for (int i = 0; i < smeltres.length; i++){
			RecipeBuilder.Furnace(OreTreesMain.MOD_ID)
				.setInput(smeltingr[i])
				.create(smeltingr[i].getKey(), new ItemStack(smeltres[i]));
		}

		RecipeBuilder.Furnace(OreTreesMain.MOD_ID)
			.setInput(OreTreesBlocks.LOG_LAPIS)
			.create(OreTreesBlocks.LOG_LAPIS.getKey(), new ItemStack(Items.DYE, 1, 4));

		for  (int i = 0; i < plankres.length; i++){
			RecipeBuilder.Shapeless(OreTreesMain.MOD_ID)
				.addInput(plankingr[i])
				.create(plankingr[i].getKey()+"planks", new ItemStack(Blocks.PLANKS_OAK_PAINTED, 4, plankres[i]));
		}
	}
}
