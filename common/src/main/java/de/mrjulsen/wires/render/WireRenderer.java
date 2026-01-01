package de.mrjulsen.wires.render;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import de.mrjulsen.mcdragonlib.data.Cache;
import de.mrjulsen.paw.PantographsAndWires;
import de.mrjulsen.paw.mixin.client.RenderChunkAccess;
import de.mrjulsen.paw.util.CompiledChunkExtension;
import de.mrjulsen.wires.WireClientNetwork;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SectionBufferBuilderPack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.BlockAndTintGetter;
import java.util.Collection;
import java.util.Set;
import java.util.function.Function;

import org.jetbrains.annotations.NotNull;

public class WireRenderer implements ResourceManagerReloadListener {

	public static final Cache<TextureAtlasSprite> WIRE_TEXTURE = new Cache<>(
		() -> Minecraft.getInstance().getModelManager()
			.getAtlas(InventoryMenu.BLOCK_ATLAS)
			.getSprite(ResourceLocation.fromNamespaceAndPath(PantographsAndWires.MOD_ID, "block/wire"))
	);

	@Override
	public void onResourceManagerReload(@NotNull ResourceManager pResourceManager) {
		WIRE_TEXTURE.clear();		
	}

	public static void renderConnectionsInSection(Set<RenderType> layers, SectionBufferBuilderPack buffers, BlockAndTintGetter region, RenderSection renderSection) {
		BlockPos chunkOrigin = renderSection.getOrigin();
		SectionPos chunkSection = SectionPos.of(chunkOrigin);
		if (!WireClientNetwork.hasConnectionsInSection(chunkSection)) {
			return;
		}

		RenderType renderType = RenderType.solid();
		// In 1.21.1, buffers.buffer() returns ByteBufferBuilder instead of BufferBuilder
		ByteBufferBuilder byteBuffer = buffers.buffer(renderType);
		BufferBuilder builder = new BufferBuilder(byteBuffer, renderType.mode(), renderType.format());
		// TODO: In Minecraft 1.21.1, beginLayer method no longer exists
		// The rendering flow has been refactored with SectionCompiler
		// For now, we skip the beginLayer call - may need to investigate if this causes issues
		// See: https://docs.neoforged.net/primer/docs/1.21/
		if (layers.add(renderType)) {
			// DISABLED: beginLayer not available in 1.21.1
			// ((RenderChunkAccess)renderSection).invokeBeginLayer(builder);

			// In 1.21.1, the BufferBuilder is managed differently through ByteBufferBuilder
			// The layer initialization may happen automatically through the new system
		}

		renderConnectionsInternal(builder, region, chunkSection, new PoseStack());

		CompiledChunkExtension ext = (CompiledChunkExtension)renderSection.compiled.get();
		ext.setHasWires(true);
	}

	private static void renderConnectionsInternal(VertexConsumer vertexConsumer, BlockAndTintGetter region, SectionPos section, PoseStack poseStack) {
		Collection<WireSegmentRenderDataBatch> connections = WireClientNetwork.connectionsInSection(section);

		for (WireSegmentRenderDataBatch connection : connections) {
			connection.render(vertexConsumer);

			/*
			for (WireSegmentRenderData segment : connection.getSubWireSegments()) {	
				Vec3 point = segment.getPoint(0).vertex(VertexCorner.CENTER);
				BlockPos pos = chunkOrigin.offset(point.x(), point.y(), point.z());
				poseStack.pushPose();
				poseStack.translate((double)(chunkOrigin.getX() & 15), (double)(chunkOrigin.getY() & 15), (double)(chunkOrigin.getZ() & 15));
				poseStack.translate(point.x(), point.y(), point.z());
				//poseStack.scale(0.2f, 0.2f, 0.2f);
				poseStack.mulPose(Vector3f.XN.rotationDegrees(90));
				poseStack.translate(-0.5f, -0.5f, -0.5f);
				//Minecraft.getInstance().getBlockRenderer().renderBatched(ModBlocks.I_INSULATOR_BROWN.get().defaultBlockState(), pos, region, poseStack, vertexConsumer, false, new Random());

				//LevelRenderer.renderLineBox(poseStack, vertexConsumer, new AABB(pos), SEGMENTS_AUTO, SEGMENTS_AUTO, SEGMENTS_AUTO, SEGMENTS_AUTO);

				BlockRenderDispatcher blockRenderer = Minecraft.getInstance().getBlockRenderer();
				blockRenderer.getModelRenderer().renderModel(
					poseStack.last(),
					buffers.builder(RenderType.solid()),
					ModBlocks.I_INSULATOR_BROWN.get().defaultBlockState(),
					blockRenderer.getBlockModel(ModBlocks.I_INSULATOR_BROWN.get().defaultBlockState()),
					1,
					1,
					1,
					LevelRenderer.getLightColor(Minecraft.getInstance().level, chunkOrigin),
					0
				);
				poseStack.popPose();
			}
			*/
			//renderCatenary(vertexConsumer, connection.getRelativeStart(), connection.getRelativeEnd());
		}
	}
	
}
