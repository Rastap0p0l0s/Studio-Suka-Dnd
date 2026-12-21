package net.mcreator.sukastudiodnd.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DeepslateFrostOreBlock extends Block {
	public DeepslateFrostOreBlock() {
		super(BlockBehaviour.Properties.of().strength(4.5f, 3f).requiresCorrectToolForDrops());
	}
}