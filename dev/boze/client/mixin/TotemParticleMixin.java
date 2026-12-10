/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.TotemParticle
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import net.minecraft.client.particle.TotemParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={TotemParticle.class})
public class TotemParticleMixin {
    private static final long a = 100747744227386L;

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/particle/TotemParticle;setColor(FFF)V", ordinal=0))
    private void setColorYellow(TotemParticle totemParticle, float f, float f2, float f3) {
        block2: {
            long l = a ^ 0x6BF8AFE221D5L;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-7534287444681703699L, (long)l) == false || !WorldTweaks.x.ak.a().booleanValue()) break block2;
        
            f = WorldTweaks.x.al.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.am.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.am.a(new Object[0]).floatValue() * WorldTweaks.x.al.a(new Object[0]).floatValue());
            f2 = WorldTweaks.x.an.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.ao.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.ao.a(new Object[0]).floatValue() * WorldTweaks.x.an.a(new Object[0]).floatValue());
            f3 = WorldTweaks.x.ap.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.aq.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.aq.a(new Object[0]).floatValue() * WorldTweaks.x.ap.a(new Object[0]).floatValue());
        }
        totemParticle.setColor(f, f2, f3);
    }

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/particle/TotemParticle;setColor(FFF)V", ordinal=1))
    private void setColorGreen(TotemParticle totemParticle, float f, float f2, float f3) {
        block2: {
            long l = a ^ 0x3125C83D8F1L;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)7950187695155595209L, (long)l) == false || !WorldTweaks.x.ak.a().booleanValue()) break block2;
        
            f = WorldTweaks.x.ar.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.as.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.as.a(new Object[0]).floatValue() * WorldTweaks.x.ar.a(new Object[0]).floatValue());
            f2 = WorldTweaks.x.at.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.au.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.au.a(new Object[0]).floatValue() * WorldTweaks.x.at.a(new Object[0]).floatValue());
            f3 = WorldTweaks.x.av.a(new Object[0]).floatValue() * (1.0f - WorldTweaks.x.aw.a(new Object[0]).floatValue()) + WorldTweaks.x.ax.nextFloat() * (WorldTweaks.x.aw.a(new Object[0]).floatValue() * WorldTweaks.x.av.a(new Object[0]).floatValue());
        }
        totemParticle.setColor(f, f2, f3);
    }
}

