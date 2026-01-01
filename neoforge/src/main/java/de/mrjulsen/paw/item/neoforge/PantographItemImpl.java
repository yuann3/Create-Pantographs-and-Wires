package de.mrjulsen.paw.item.neoforge;

import de.mrjulsen.paw.PantographsAndWires;
import de.mrjulsen.paw.item.PantographItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import software.bernie.geckolib.model.DefaultedBlockGeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PantographItemImpl extends PantographItem {

    protected PantographItemImpl(Block block, Properties properties, boolean expanded) {
        super(block, properties, expanded);
    }

    public static PantographItem create(Block block, Properties properties, boolean expanded) {
        return new PantographItemImpl(block, properties, expanded);
    }

    // In NeoForge 1.21.1, client item extensions are registered differently
    // GeckoLib 4.7+ for NeoForge handles this through the GeoItem interface
    public GeoItemRenderer<PantographItem> createRenderer() {
        return new GeoItemRenderer<>(new DefaultedBlockGeoModel<>(ResourceLocation.fromNamespaceAndPath(PantographsAndWires.MOD_ID, "pantograph")));
    }
}
