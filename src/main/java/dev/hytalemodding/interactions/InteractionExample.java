package dev.hytalemodding.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInteraction;

public class InteractionExample extends SimpleInteraction{
	public static final BuilderCodec<InteractionExample> CODEC = BuilderCodec.builder(InteractionExample.class, InteractionExample::new, SimpleInteraction.CODEC)
		.build();

}
