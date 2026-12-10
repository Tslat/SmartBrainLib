package net.tslat.smartbrainlib.example.boilerplate;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.core.Registry;
import net.tslat.smartbrainlib.SBLConstants;

/// Client-code boilerplate class for example implementations for `SmartBrainLib`
public class SBLExampleClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		if (SBLConstants.PLATFORM.isDevEnv())
			Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, SBLConstants.id("sbl_skeleton"), (EntityRendererProvider)SkeletonRenderer::new);
	}
}
