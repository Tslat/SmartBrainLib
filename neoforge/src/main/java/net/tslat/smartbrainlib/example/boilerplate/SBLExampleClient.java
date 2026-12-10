package net.tslat.smartbrainlib.example.boilerplate;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.tslat.smartbrainlib.SBLConstants;

/// Client-code boilerplate class for example implementations for `SmartBrainLib`
public final class SBLExampleClient {
	public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, SBLConstants.MOD_ID);

	/// Perform initial setup
	public static void init(IEventBus eventBus) {
		ENTITY_RENDERERS.register(eventBus);
		ENTITY_RENDERERS.register("sbl_skeleton", () -> (EntityRendererProvider)SkeletonRenderer::new);
	}
}
