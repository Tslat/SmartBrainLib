package net.tslat.smartbrainlib.example.boilerplate;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.tslat.smartbrainlib.SBLConstants;

/// Client-code boilerplate class for example implementations for `SmartBrainLib`
@Mod.EventBusSubscriber(value = Dist.CLIENT)
public final class SBLExampleClient {
	public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, SBLConstants.MOD_ID);

	/// Perform initial setup
	public static void init(BusGroup busGroup) {
		ENTITY_RENDERERS.register(busGroup);
		ENTITY_RENDERERS.register("sbl_skeleton", () -> (EntityRendererProvider)SkeletonRenderer::new);
	}
}
