package de.mrjulsen.paw.neoforge.compat;

// TODO: Update for Embeddium NeoForge 1.21.1 API
// The Embeddium API may have changed significantly
public class EmbeddiumCompat {

    public static void register() {
        // Embeddium/Sodium compatibility for custom wire rendering
        // This needs to be updated when Embeddium 1.21.1 API is confirmed
        // ChunkMeshEvent.BUS.addListener(EmbeddiumCompat::meshAppendEvent);
    }

    // static void meshAppendEvent(ChunkMeshEvent event) {
    //     if (WireClientNetwork.hasConnectionsInSection(event.getSectionOrigin())) {
    //         event.addMeshAppender(c -> {
    //             WireRenderer.renderConnectionsInSection(c.vertexConsumerProvider(), c.sodiumBuildBuffers(), c.blockRenderView(), c.sectionOrigin());
    //         });
    //     }
    // }
}
