/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.client.model.object.crystal.EndCrystalModel
 *  net.minecraft.client.renderer.entity.state.EndCrystalRenderState
 *  net.minecraft.util.Mth
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={EndCrystalModel.class})
public class EndCrystalEntityModelMixin {
    private static final long a = 33446120247681L;

    @ModifyExpressionValue(method={"setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/EndCrystalRenderer;getY(F)F")})
    private float setAngles$getYOffset(float f, EndCrystalRenderState endCrystalRenderState) {
        block2: {
            long l = a ^ 0x4C0CC46299D1L;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)5678959152489260882L, (long)l) == false || !WorldTweaks.x.G.a().booleanValue()) break block2;
        
            float f2 = Mth.sin((double)(endCrystalRenderState.ageInTicks * 0.2f)) / 2.0f + 0.5f;
            f2 = (f2 * f2 + f2) * 0.4f * WorldTweaks.x.K.a(new Object[0]).floatValue();
            return f2 - 1.4f;
        }
        return f;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyExpressionValue(method={"setupAnim(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;)V"}, at={@At(value="FIELD", target="Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;ageInTicks:F", ordinal=0)})
    private float setAngles$age(float f) {
        long l = a ^ 0x6854AA531911L;
        
        if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-3598495834479335534L, (long)l) == false) return f;
    
        if (!WorldTweaks.x.G.a().booleanValue()) return f;
        return f * WorldTweaks.x.J.a(new Object[0]).floatValue();
    }
}

