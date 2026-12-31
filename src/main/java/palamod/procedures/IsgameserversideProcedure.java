package palamod.procedures;

import net.neoforged.fml.loading.FMLEnvironment;

public class IsgameserversideProcedure {
	public static boolean execute() {
		boolean exit = false;
		boolean debug = false;
		if (FMLEnvironment.getDist().isDedicatedServer()) {
			exit = true;
		} else if (FMLEnvironment.getDist().isClient()) {
			exit = false;
		}
		return exit;
	}
}