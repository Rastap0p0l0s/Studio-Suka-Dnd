package net.mcreator.sukastudiodnd.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class FrostOreBlockBlock extends Block {
	public FrostOreBlockBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.COPPER).strength(5f, 6f).requiresCorrectToolForDrops());
	}
}