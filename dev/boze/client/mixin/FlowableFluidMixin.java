/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.material.FlowingFluid
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.utils.state.ModuleState19;
import java.util.Iterator;
import net.minecraft.world.level.material.FlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={FlowingFluid.class})
public class FlowableFluidMixin {
    @Redirect(method={"getFlow"}, at=@At(value="INVOKE", target="Ljava/util/Iterator;hasNext()Z", ordinal=0))
    public boolean onGetVelocity(Iterator iterator) {
        ModuleState19 moduleState19 = Bootstrap.d.post(ModuleState19.a(new Object[]{true}));
        if (moduleState19.a(new Object[0])) {
            return false;
        }
        return iterator.hasNext();
    }
}

