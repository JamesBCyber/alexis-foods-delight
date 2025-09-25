package xyz.jamesbcyber.alexis_foods_delight;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Alexis_foods_delight.MODID)
public class Alexis_foods_delight {
    public static final String MODID = "alexis_foods_delight";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Alexis_foods_delight() {
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }
}
