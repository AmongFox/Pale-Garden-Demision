package amongfox.palegardendimension;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@Mod(PaleGardenDimension.MODID)
public class PaleGardenDimension {
    public static final String MODID = "palegardendimension";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static final Identifier BOOST_ID = Identifier.fromNamespaceAndPath(MODID, "creaking_boost");

    public PaleGardenDimension(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
        LOGGER.info("Pale Garden Dimension loaded!");
    }

    @SubscribeEvent
    public void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getEntity() instanceof Creaking creaking)) return;

        Identifier dim = creaking.level().dimension().identifier();
        if (!dim.getNamespace().equals("pale_garden_dimension") || !dim.getPath().equals("overworld")) return;

        AttributeInstance speed = creaking.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speed != null && speed.getModifier(BOOST_ID) == null) {
            speed.addPermanentModifier(new AttributeModifier(BOOST_ID, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        AttributeInstance health = creaking.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
        if (health != null && health.getModifier(BOOST_ID) == null) {
            health.addPermanentModifier(new AttributeModifier(BOOST_ID, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
            creaking.setHealth(creaking.getMaxHealth());
        }

        AttributeInstance attack = creaking.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attack != null && attack.getModifier(BOOST_ID) == null) {
            attack.addPermanentModifier(new AttributeModifier(BOOST_ID, 0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }
    }
}
