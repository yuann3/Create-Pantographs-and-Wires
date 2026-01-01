package de.mrjulsen.paw.neoforge;

import de.mrjulsen.paw.PantographsAndWires;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(PantographsAndWires.MOD_ID)
public class PantographsAndWiresNeoForge {
    public PantographsAndWiresNeoForge(IEventBus modEventBus) {
        PantographsAndWires.load();
        PantographsAndWires.REGISTRATE.registerEventListeners(modEventBus);
        PantographsAndWires.init();
    }
}
