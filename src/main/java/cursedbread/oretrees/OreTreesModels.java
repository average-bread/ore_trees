package cursedbread.oretrees;

import cursedbread.oretrees.blocks.OreTreesBlocks;
import net.minecraft.client.render.EntityRenderDispatcher;
import net.minecraft.client.render.TileEntityRenderDispatcher;
import net.minecraft.client.render.block.color.BlockColorDispatcher;
import net.minecraft.client.render.block.model.BlockModelAxisAligned;
import net.minecraft.client.render.block.model.BlockModelCrossedSquares;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.BlockModelLeaves;
import net.minecraft.client.render.item.model.ItemModelDispatcher;
import net.minecraft.core.util.helper.Side;
import turniplabs.halplibe.helper.ModelHelper;
import turniplabs.halplibe.util.ModelEntrypoint;

public class OreTreesModels implements ModelEntrypoint {
	@Override
	public void initBlockModels(BlockModelDispatcher dispatcher) {
		{
			ModelHelper.setBlockModel(OreTreesBlocks.LOG_COAL,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_COAL)
				.setTex(0, "oretrees:block/log/coal_side", Side.sides)
				.setTex(0, "oretrees:block/log/coal_top", Side.TOP)
				.setTex(0, "oretrees:block/log/coal_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_DIAMOND,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_DIAMOND)
				.setTex(0, "oretrees:block/log/diamond_side", Side.sides)
				.setTex(0, "oretrees:block/log/diamond_top", Side.TOP)
				.setTex(0, "oretrees:block/log/diamond_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_IRON,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_IRON)
				.setTex(0, "oretrees:block/log/iron_side", Side.sides)
				.setTex(0, "oretrees:block/log/iron_top", Side.TOP)
				.setTex(0, "oretrees:block/log/iron_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_GOLD,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_GOLD)
				.setTex(0, "oretrees:block/log/gold_side", Side.sides)
				.setTex(0, "oretrees:block/log/gold_top", Side.TOP)
				.setTex(0, "oretrees:block/log/gold_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_REDSTONE,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_REDSTONE)
				.setTex(0, "oretrees:block/log/redstone_side", Side.sides)
				.setTex(0, "oretrees:block/log/redstone_top", Side.TOP)
				.setTex(0, "oretrees:block/log/redstone_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_LAPIS,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_LAPIS)
				.setTex(0, "oretrees:block/log/lapis_side", Side.sides)
				.setTex(0, "oretrees:block/log/lapis_top", Side.TOP)
				.setTex(0, "oretrees:block/log/lapis_top", Side.BOTTOM)
		);
		ModelHelper.setBlockModel(OreTreesBlocks.LOG_NETHERCOAL,
			() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_NETHERCOAL)
				.setTex(0, "oretrees:block/log/nethercoal_side", Side.sides)
				.setTex(0, "oretrees:block/log/nethercoal_top", Side.TOP)
				.setTex(0, "oretrees:block/log/nethercoal_top", Side.BOTTOM)
		);
			ModelHelper.setBlockModel(OreTreesBlocks.LOG_OLIVINE,
				() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_OLIVINE)
					.setTex(0, "oretrees:block/log/olivine_side", Side.sides)
					.setTex(0, "oretrees:block/log/olivine_top", Side.TOP)
					.setTex(0, "oretrees:block/log/olivine_top", Side.BOTTOM)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LOG_QUARTZ,
				() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_QUARTZ)
					.setTex(0, "oretrees:block/log/quartz_side", Side.sides)
					.setTex(0, "oretrees:block/log/quartz_top", Side.TOP)
					.setTex(0, "oretrees:block/log/quartz_top", Side.BOTTOM)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LOG_STEEL,
				() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_STEEL)
					.setTex(0, "oretrees:block/log/steel_side", Side.sides)
					.setTex(0, "oretrees:block/log/steel_top", Side.TOP)
					.setTex(0, "oretrees:block/log/steel_top", Side.BOTTOM)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LOG_GLOWSTONE,
				() -> new BlockModelAxisAligned(OreTreesBlocks.LOG_GLOWSTONE)
					.setTex(0, "oretrees:block/log/glowstone_side", Side.sides)
					.setTex(0, "oretrees:block/log/glowstone_top", Side.TOP)
					.setTex(0, "oretrees:block/log/glowstone_top", Side.BOTTOM)
			);
		}

		{
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_COAL,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_COAL, "oretrees:block/leaves/coal")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_DIAMOND,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_DIAMOND, "oretrees:block/leaves/diamond")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_IRON,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_IRON, "oretrees:block/leaves/iron")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_GOLD,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_GOLD, "oretrees:block/leaves/gold")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_REDSTONE,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_REDSTONE, "oretrees:block/leaves/redstone")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_LAPIS,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_LAPIS, "oretrees:block/leaves/lapis")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_NETHERCOAL,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_NETHERCOAL, "oretrees:block/leaves/nethercoal")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_OLIVINE,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_OLIVINE, "oretrees:block/leaves/olivine")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_QUARTZ,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_QUARTZ, "oretrees:block/leaves/quartz")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_STEEL,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_STEEL, "oretrees:block/leaves/steel")
			);
			ModelHelper.setBlockModel(OreTreesBlocks.LEAVES_GLOWSTONE,
				() -> new BlockModelLeaves(OreTreesBlocks.LEAVES_GLOWSTONE, "oretrees:block/leaves/glowstone")
			);
		}

		{
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_COAL,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_COAL)
					.setTex(0, "oretrees:block/sapling/coal", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_DIAMOND,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_DIAMOND)
					.setTex(0, "oretrees:block/sapling/diamond", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_IRON,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_IRON)
					.setTex(0, "oretrees:block/sapling/iron", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_GOLD,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_GOLD)
					.setTex(0, "oretrees:block/sapling/gold", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_REDSTONE,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_REDSTONE)
					.setTex(0, "oretrees:block/sapling/redstone", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_LAPIS,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_LAPIS)
					.setTex(0, "oretrees:block/sapling/lapis", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_NETHERCOAL,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_NETHERCOAL)
					.setTex(0, "oretrees:block/sapling/nethercoal", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_OLIVINE,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_OLIVINE)
					.setTex(0, "oretrees:block/sapling/olivine", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_QUARTZ,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_QUARTZ)
					.setTex(0, "oretrees:block/sapling/quartz", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_STEEL,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_STEEL)
					.setTex(0, "oretrees:block/sapling/steel", Side.sides)
			);
			ModelHelper.setBlockModel(OreTreesBlocks.SAPLING_GLOWSTONE,
				() -> new BlockModelCrossedSquares(OreTreesBlocks.SAPLING_GLOWSTONE)
					.setTex(0, "oretrees:block/sapling/glowstone", Side.sides)
			);
		}
	}

	@Override
	public void initItemModels(ItemModelDispatcher dispatcher) {

	}

	@Override
	public void initEntityModels(EntityRenderDispatcher dispatcher) {

	}

	@Override
	public void initTileEntityModels(TileEntityRenderDispatcher dispatcher) {

	}

	@Override
	public void initBlockColors(BlockColorDispatcher dispatcher) {

	}
}
