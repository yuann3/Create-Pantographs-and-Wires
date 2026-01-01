package de.mrjulsen.paw.mixin.client;

import java.util.Set;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.mrjulsen.paw.PantographsAndWires;
import de.mrjulsen.wires.render.WireRenderer;
import net.minecraft.client.renderer.SectionBufferBuilderPack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.chunk.RenderChunkRegion;
import net.minecraft.world.level.BlockAndTintGetter;

/**
 * @see ImmersiveEngineering
 *
 * TODO: This mixin may need updating for Minecraft 1.21.1
 * The chunk rendering system was refactored with SectionCompiler in 1.21
 * See: https://docs.neoforged.net/primer/docs/1.21/
 *
 * Changes in 1.21:
 * - BufferBuilder system refactored with ByteBufferBuilder
 * - SectionCompiler now handles chunk region compilation
 * - RenderRegionCache#createRegion now only takes SectionPos
 *
 * This mixin targets the inner class RebuildTask which may have:
 * - Different field names/aliases
 * - Changed compile() method signature
 * - Different injection points
 */
@Mixin(targets = "net.minecraft.client.renderer.chunk.SectionRenderDispatcher$RenderSection$RebuildTask")
public class RebuildTaskMixin {

	private BlockAndTintGetter paw$region;
	private Set<RenderType> paw$layers;

	// TODO: Verify this shadow field still exists in 1.21.1
	// The aliases may have changed with the rendering refactor
	@Shadow(aliases = {"field_20839", "f_112859_", "this$1"})
	@Final
	private RenderSection paw$self;

	// TODO: Verify RandomSource.create() is still called in compile() method
	@ModifyVariable(method = "compile", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;create()Lnet/minecraft/util/RandomSource;"))
	public Set<RenderType> paw$extractLayers(Set<RenderType> set) {
		paw$layers = set;
		return set;
	}

	// TODO: Verify RenderChunkRegion.getBlockState() is still called in compile() method
	// The compile flow may have changed with SectionCompiler
	@ModifyVariable(method = "compile", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/chunk/RenderChunkRegion;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;", ordinal = 0))
	public RenderChunkRegion paw$extractRegion(RenderChunkRegion set) {
		paw$region = set;
		return set;
	}

	// TODO: Verify Set.iterator() is still a valid injection point in 1.21.1
	@Inject(method = "compile", at = @At(value = "INVOKE", target = "Ljava/util/Set;iterator()Ljava/util/Iterator;", remap = false))
	public void paw$addConnectionQuads(float pX, float pY, float pZ, SectionBufferBuilderPack pBuffers, CallbackInfoReturnable<?> cir) {
		if (!PantographsAndWires.isEmbeddiumLoaded()) {
			WireRenderer.renderConnectionsInSection(this.paw$layers, pBuffers, this.paw$region, paw$self);
		}
		this.paw$region = null;
		this.paw$layers = null;
	}
}