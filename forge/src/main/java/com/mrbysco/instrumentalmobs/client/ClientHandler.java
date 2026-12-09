package com.mrbysco.instrumentalmobs.client;

import com.mrbysco.instrumentalmobs.Constants;
import com.mrbysco.instrumentalmobs.client.render.CymbalHuskRenderer;
import com.mrbysco.instrumentalmobs.client.render.DrumZombieRenderer;
import com.mrbysco.instrumentalmobs.client.render.FrenchHornCreeperRenderer;
import com.mrbysco.instrumentalmobs.client.render.MaracaSpiderRenderer;
import com.mrbysco.instrumentalmobs.client.render.MicrophoneGhastRenderer;
import com.mrbysco.instrumentalmobs.client.render.TrumpetSkeletonRenderer;
import com.mrbysco.instrumentalmobs.client.render.TubaEndermanRenderer;
import com.mrbysco.instrumentalmobs.client.render.XylophoneSkeletonRenderer;
import com.mrbysco.instrumentalmobs.registration.InstrumentalEntities;
import com.mrbysco.instrumentalmobs.registration.RegistryObject;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ClientHandler {
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Constants.MOD_ID);

	public static DeferredHolder<?, ?> XYLOPHONE_SKELETON = registerRenderer(InstrumentalEntities.XYLOPHONE_SKELETON, XylophoneSkeletonRenderer::new);
	public static DeferredHolder<?, ?> TRUMPET_SKELETON = registerRenderer(InstrumentalEntities.TRUMPET_SKELETON, TrumpetSkeletonRenderer::new);
	public static DeferredHolder<?, ?> TUBA_ENDERMAN = registerRenderer(InstrumentalEntities.TUBA_ENDERMAN, TubaEndermanRenderer::new);
	public static DeferredHolder<?, ?> FRENCH_HORN_CREEPER = registerRenderer(InstrumentalEntities.FRENCH_HORN_CREEPER, FrenchHornCreeperRenderer::new);
	public static DeferredHolder<?, ?> DRUM_ZOMBIE = registerRenderer(InstrumentalEntities.DRUM_ZOMBIE, DrumZombieRenderer::new);
	public static DeferredHolder<?, ?> CYMBAL_HUSK = registerRenderer(InstrumentalEntities.CYMBAL_HUSK, CymbalHuskRenderer::new);
	public static DeferredHolder<?, ?> MARACA_SPIDER = registerRenderer(InstrumentalEntities.MARACA_SPIDER, MaracaSpiderRenderer::new);
	public static DeferredHolder<?, ?> MICROPHONE_GHAST = registerRenderer(InstrumentalEntities.MICROPHONE_GHAST, MicrophoneGhastRenderer::new);
	public static DeferredHolder<?, ?> SOUND_WAVE = registerRenderer(InstrumentalEntities.SOUND_WAVE, ThrownItemRenderer::new);
	public static DeferredHolder<?, ?> MICROPHONE_WAVE = registerRenderer(InstrumentalEntities.MICROPHONE_WAVE, ThrownItemRenderer::new);

	public static <E extends Entity> DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<E>> registerRenderer(
			RegistryObject<? extends EntityType<? extends E>> registryObject, EntityRendererProvider<E> provider) {
		return ENTITY_RENDERS.register(registryObject.getId().getPath(), () -> provider);
	}
}