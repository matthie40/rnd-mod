package net.matt.rnd;

import net.fabricmc.api.ModInitializer;

import net.matt.rnd.block.ModBlocks;
import net.matt.rnd.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Rnd implements ModInitializer {
	public static final String MOD_ID = "rnd";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

	}
}