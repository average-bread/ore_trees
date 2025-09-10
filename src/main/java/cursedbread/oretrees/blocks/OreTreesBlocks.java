package cursedbread.oretrees.blocks;

import cursedbread.oretrees.OreTreesMain;
import net.minecraft.core.block.*;
import net.minecraft.core.block.material.Material;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.data.tag.Tag;
import net.minecraft.core.sound.BlockSounds;
import turniplabs.halplibe.helper.BlockBuilder;

import static net.minecraft.core.item.tool.ItemToolPickaxe.miningLevels;

public class OreTreesBlocks {
	public static int blockID;

	public static Block<?> LOG_COAL;
	public static Block<?> LOG_DIAMOND;
	public static Block<?> LOG_IRON;
	public static Block<?> LOG_GOLD;
	public static Block<?> LOG_REDSTONE;
	public static Block<?> LOG_LAPIS;
	public static Block<?> LOG_NETHERCOAL;
	public static Block<?> LOG_OLIVINE;
	public static Block<?> LOG_QUARTZ;
	public static Block<?> LOG_STEEL;
	public static Block<?> LOG_GLOWSTONE;

	public static Block<?> LEAVES_COAL;
	public static Block<?> LEAVES_DIAMOND;
	public static Block<?> LEAVES_IRON;
	public static Block<?> LEAVES_GOLD;
	public static Block<?> LEAVES_REDSTONE;
	public static Block<?> LEAVES_LAPIS;
	public static Block<?> LEAVES_NETHERCOAL;
	public static Block<?> LEAVES_OLIVINE;
	public static Block<?> LEAVES_QUARTZ;
	public static Block<?> LEAVES_STEEL;
	public static Block<?> LEAVES_GLOWSTONE;

	public static Block<?> SAPLING_COAL;
	public static Block<?> SAPLING_DIAMOND;
	public static Block<?> SAPLING_IRON;
	public static Block<?> SAPLING_GOLD;
	public static Block<?> SAPLING_REDSTONE;
	public static Block<?> SAPLING_LAPIS;
	public static Block<?> SAPLING_NETHERCOAL;
	public static Block<?> SAPLING_OLIVINE;
	public static Block<?> SAPLING_QUARTZ;
	public static Block<?> SAPLING_STEEL;
	public static Block<?> SAPLING_GLOWSTONE;


	private void initializeBlockDetails() {

	}

	public void initilizeBlocks() {
		LOG_COAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.coal",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_DIAMOND = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.diamond",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_IRON = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.iron",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_GOLD = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.gold",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_REDSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.redstone",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_LAPIS = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.lapis",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_NETHERCOAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.nethercoal",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(0.625F);
		LOG_OLIVINE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.olivine",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_QUARTZ = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.quartz",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_STEEL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.METAL)
			.setHardness(2.0F)
			.setResistance(2000.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.steel",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange();
		LOG_GLOWSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.WOOD)
			.setHardness(2.0F)
			.addTags(BlockTags.FENCES_CONNECT, BlockTags.MINEABLE_BY_AXE)
			.build("log.glowstone",
				blockID++,
				BlockLogicLog::new)
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(1.0F);

		LEAVES_COAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.coal",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_COAL))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_DIAMOND = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.diamond",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_DIAMOND))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_IRON = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.iron",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_IRON))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_GOLD = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.gold",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_GOLD))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_REDSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.redstone",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_REDSTONE))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_LAPIS = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.lapis",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_LAPIS))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_NETHERCOAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.nethercoal",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_NETHERCOAL))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(0.625F);
		LEAVES_OLIVINE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.olivine",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_OLIVINE))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_QUARTZ = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.quartz",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_QUARTZ))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_STEEL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.METAL)
			.setHardness(0.2F)
			.setResistance(2000.0F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.steel",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_STEEL))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightBlock(1);
		LEAVES_GLOWSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.2F)
			.addTags(BlockTags.SHEARS_DO_SILK_TOUCH, BlockTags.MINEABLE_BY_AXE, BlockTags.MINEABLE_BY_HOE, BlockTags.MINEABLE_BY_SWORD, BlockTags.MINEABLE_BY_SHEARS)
			.build("leaves.glowstone",
				blockID++,
				b -> new BlockLogicLeavesBase(b, Material.leaves, SAPLING_GLOWSTONE))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(1.0F);

		SAPLING_COAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.coal",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_COAL, LEAVES_COAL))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_DIAMOND = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.diamond",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_DIAMOND, LEAVES_DIAMOND))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_IRON = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.iron",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_IRON, LEAVES_IRON))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_GOLD = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.gold",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_GOLD, LEAVES_GOLD))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_REDSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.redstone",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_REDSTONE, LEAVES_REDSTONE))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_LAPIS = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.lapis",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_LAPIS, LEAVES_LAPIS))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_NETHERCOAL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.nethercoal",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_NETHERCOAL, LEAVES_NETHERCOAL))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(0.625F);
		SAPLING_OLIVINE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.olivine",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_OLIVINE, LEAVES_OLIVINE))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_QUARTZ = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.quartz",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_QUARTZ, LEAVES_QUARTZ))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_STEEL = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.METAL)
			.setHardness(0.0F)
			.setResistance(2000.0F)
			.addTags(BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.steel",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_STEEL, LEAVES_STEEL))
			.withDisabledNeighborNotifyOnMetadataChange();
		SAPLING_GLOWSTONE = new BlockBuilder(OreTreesMain.MOD_ID)
			.setBlockSound(BlockSounds.GRASS)
			.setHardness(0.0F)
			.addTags(BlockTags.BROKEN_BY_FLUIDS, BlockTags.PLANTABLE_IN_JAR)
			.build("sapling.glowstone",
				blockID++,
				b -> new BlockLogicSaplingCustom(b, LOG_GLOWSTONE, LEAVES_GLOWSTONE))
			.withDisabledNeighborNotifyOnMetadataChange()
			.withLightEmission(1.0F);

		initializeBlockDetails();
	}
}
