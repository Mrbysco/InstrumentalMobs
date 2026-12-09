package com.mrbysco.instrumentalmobs;

import com.mrbysco.instrumentalmobs.client.ClientHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class InstrumentalMobsNeoForgeClient {

	public InstrumentalMobsNeoForgeClient(IEventBus eventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		ClientHandler.ENTITY_RENDERS.register(eventBus);
	}
}