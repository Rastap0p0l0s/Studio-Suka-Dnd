package net.mcreator.sukastudiodnd;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.minecraft.server.TickTask;

import net.mcreator.sukastudiodnd.init.SukastudiodndModTabs;
import net.mcreator.sukastudiodnd.init.SukastudiodndModItems;
import net.mcreator.sukastudiodnd.init.SukastudiodndModItemExtensions;
import net.mcreator.sukastudiodnd.init.SukastudiodndModFeatures;
import net.mcreator.sukastudiodnd.init.SukastudiodndModBlocks;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.api.ModInitializer;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;

public class SukastudiodndMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger(SukastudiodndMod.class);
	public static final String MODID = "sukastudiodnd";

	@Override
	public void onInitialize() {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		LOGGER.info("Initializing SukastudiodndMod");
		SukastudiodndModBlocks.load();
		SukastudiodndModItems.load();
		SukastudiodndModTabs.load();
		SukastudiodndModFeatures.load();
		SukastudiodndModItemExtensions.load();
		tick();
		new net.mcreator.sukastudiodnd.procedures.FlamesteelOreEntityWalksOnTheBlockProcedure();
		new net.mcreator.sukastudiodnd.procedures.FlamesteelOreBlockDestroyedByPlayerProcedure();
		new net.mcreator.sukastudiodnd.procedures.FlamesteelOreBlockDestroyedByExplosionProcedure();
		// Start of user code block mod init
		// End of user code block mod init
	}

	// Start of user code block mod methods
	// End of user code block mod methods
	private record ScheduledTask(Runnable action, int delay) {
	}

	private record TickTask(int tick, Runnable action) {
	}

	private static final Queue<ScheduledTask> pendingTasks = new ConcurrentLinkedQueue<>();
	private static final PriorityQueue<TickTask> runningTasks = new PriorityQueue<>(Comparator.comparingInt(TickTask::tick));

	public static void queueServerWork(int delay, Runnable action) {
		pendingTasks.add(new ScheduledTask(action, delay));
	}

	private void tick() {
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			int currentTick = server.getTickCount();
			ScheduledTask scheduled;
			while ((scheduled = pendingTasks.poll()) != null) {
				runningTasks.add(new TickTask(currentTick + scheduled.delay(), scheduled.action()));
			}
			while (!runningTasks.isEmpty() && currentTick >= runningTasks.peek().tick()) {
				runningTasks.poll().action().run();
			}
		});
	}
	// Start of user code block mod static methods
	// End of user code block mod static methods
}