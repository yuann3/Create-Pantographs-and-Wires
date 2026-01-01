package de.mrjulsen.paw.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.mrjulsen.wires.WireClientNetwork;
import net.minecraft.client.renderer.chunk.RenderRegionCache;
import net.minecraft.client.renderer.chunk.RenderRegionCache.ChunkInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;

/**
 * Fixes rendering of wires in empty chunks
 *
 * TODO: Verify this mixin still works in Minecraft 1.21.1
 * The RenderRegionCache class may have been refactored
 * See: https://docs.neoforged.net/primer/docs/1.21/
 *
 * Changes in 1.21:
 * - RenderRegionCache#createRegion now only takes SectionPos parameter
 * - The isAllEmpty method signature may have changed
 */
@Mixin(RenderRegionCache.class)
public class RenderRegionCacheMixin {

    // TODO: Verify isAllEmpty method still exists with this exact signature
    // The method parameters and return type may have changed in 1.21.1
    @Inject(method = "isAllEmpty", at = @At(value = "HEAD"), cancellable = true)
    private static void isEmpty(BlockPos start, BlockPos end, int sectionX, int sectionZ, ChunkInfo[][] chunkInfos, CallbackInfoReturnable<Boolean> cir) {
        int sectionY = SectionPos.blockToSectionCoord(start.getY());
        SectionPos pos = SectionPos.of(sectionX + 1, sectionY + 1, sectionZ + 1);
        if (WireClientNetwork.hasConnectionsInSection(pos)) {
            cir.setReturnValue(false);
        }
    }
}
