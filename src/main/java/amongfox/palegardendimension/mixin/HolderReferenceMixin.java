package amongfox.palegardendimension.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collection;
import java.util.Set;

@Mixin(Holder.Reference.class)
public abstract class HolderReferenceMixin<T> {

    @Unique
    private static final Identifier palegarden$VANILLA_ID =
            Identifier.fromNamespaceAndPath("minecraft", "pale_garden");
    @Unique
    private static final Identifier palegarden$CUSTOM_ID =
            Identifier.fromNamespaceAndPath("pale_garden_dimension", "pale_garden_no_lakes");
    @Unique
    private static final Identifier palegarden$BIOME_REGISTRY_ID =
            Registries.BIOME.identifier();

    @Shadow @Final
    private HolderOwner<T> owner;

    @Shadow
    public abstract ResourceKey<T> key();

    @Shadow
    private Set<TagKey<T>> tags;

    @Inject(method = "bindTags", at = @At("RETURN"))
    private void palegarden$afterBindTags(Collection<TagKey<T>> tagKeys, CallbackInfo ci) {
        ResourceKey<T> key = this.key();
        if (key == null) return;
        if (!key.registry().equals(palegarden$BIOME_REGISTRY_ID)) return;
        if (!key.identifier().equals(palegarden$VANILLA_ID)) return;

        if (this.owner instanceof Registry<?> registry) {
            registry.get(palegarden$CUSTOM_ID).ifPresent(customHolder -> {
                try {
                    var field = customHolder.getClass().getDeclaredField("tags");
                    field.setAccessible(true);
                    field.set(customHolder, Set.copyOf(this.tags));
                } catch (ReflectiveOperationException ignored) {
                }
            });
        }
    }
}
