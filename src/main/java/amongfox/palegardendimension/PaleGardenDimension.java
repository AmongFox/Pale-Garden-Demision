package amongfox.palegardendimension;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

@Mod(PaleGardenDimension.MODID)
public class PaleGardenDimension {
    public static final String MODID = "palegardendimension";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PaleGardenDimension(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Pale Garden Dimension loaded!");
    }
}
