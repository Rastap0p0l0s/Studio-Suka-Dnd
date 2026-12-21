package net.mcreator.sukastudiodnd.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class VoidliteOreBlock extends Block {
	public VoidliteOreBlock() {
		super(BlockBehaviour.Properties.of().strength(4.5f, 3f).requiresCorrectToolForDrops());
	}
}