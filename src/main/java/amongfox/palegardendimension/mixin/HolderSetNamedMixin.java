package amongfox.palegardendimension.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(net.minecraft.core.HolderSet.Named.class)
public abstract class HolderSetNamedMixin<T> {

    @Unique
    private static final Identifier palegarden$VANILLA_ID =
            Identifier.fromNamespaceAndPath("minecraft", "pale_garden");
    @Unique
    private static final Identifier palegarden$CUSTOM_ID =
            Identifier.fromNamespaceAndPath("pale_garden_dimension", "pale_garden_no_lakes");

    @Shadow @Final
    private HolderOwner<T> owner;

    @Shadow
    private List<Holder<T>> contents;

    @Inject(method = "bind", at = @At("RETURN"))
    private void palegarden$afterBind(List<Holder<T>> entries, CallbackInfo ci) {
        if (!(this.owner instanceof Registry<?> registry)) return;

        boolean hasVanilla = false;
        for (Holder<T> entry : entries) {
            if (entry.is(palegarden$VANILLA_ID)) {
                hasVanilla = true;
                break;
            }
        }
        if (!hasVanilla) return;

        registry.get(palegarden$CUSTOM_ID).ifPresent(customHolderUnchecked -> {
            @SuppressWarnings("unchecked")
            Holder<T> customHolder = (Holder<T>) customHolderUnchecked;
            boolean alreadyPresent = false;
            for (Holder<T> h : this.contents) {
                if (h.is(palegarden$CUSTOM_ID)) {
                    alreadyPresent = true;
                    break;
                }
            }
            if (!alreadyPresent) {
                this.contents = new ArrayList<>(this.contents);
                this.contents.add(customHolder);
            }
        });
    }
}
