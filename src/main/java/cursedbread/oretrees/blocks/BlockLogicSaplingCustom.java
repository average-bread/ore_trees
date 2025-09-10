package cursedbread.oretrees.blocks;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogicSaplingBase;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.world.World;
import net.minecraft.core.world.generate.feature.WorldFeature;
import net.minecraft.core.world.generate.feature.tree.WorldFeatureTree;
import net.minecraft.core.world.generate.feature.tree.WorldFeatureTreeFancy;

import java.util.Random;

public class BlockLogicSaplingCustom extends BlockLogicSaplingBase {
	Block<?> log;
	Block<?> leaves;
	public BlockLogicSaplingCustom(Block<?> block, Block<?> log, Block<?> leaves) {
		super(block);
		this.log = log;
		this.leaves = leaves;
	}

	public void growTree(World world, int x, int y, int z, Random random) {
		WorldFeature treeSmall = new WorldFeatureTree(this.leaves.id(), this.log.id(), 4);
		world.setBlock(x, y, z, 0);
		if (!((WorldFeature)treeSmall).place(world, random, x, y, z)) {
			world.setBlock(x, y, z, this.id());
		}
	}
}
