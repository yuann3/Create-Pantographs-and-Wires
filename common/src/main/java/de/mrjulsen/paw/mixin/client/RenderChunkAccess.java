package de.mrjulsen.paw.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.blaze3d.vertex.BufferBuilder;

import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;

// TODO: In Minecraft 1.21.1, the beginLayer method no longer exists or has been refactored
// The chunk rendering system was overhauled with the introduction of SectionCompiler
// This accessor may no longer be needed as the rendering flow has changed
// See: https://docs.neoforged.net/primer/docs/1.21/
@Mixin(RenderSection.class)
public interface RenderChunkAccess {
	// DISABLED: beginLayer method not found in 1.21.1
	// The BufferBuilder system was refactored in 1.21 with ByteBufferBuilder
	// and the compile flow now goes through SectionCompiler
	// @Invoker
	// void invokeBeginLayer(BufferBuilder pBuilder);
}
