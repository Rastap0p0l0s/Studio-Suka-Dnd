package net.mcreator.sukastudiodnd.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DeeplsateDraconiumOreBlock extends Block {
	public DeeplsateDraconiumOreBlock() {
		super(BlockBehaviour.Properties.of().strength(4.5f, 3f).requiresCorrectToolForDrops());
	}
}