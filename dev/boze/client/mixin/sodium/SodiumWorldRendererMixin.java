/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer
 *  net.caffeinemc.mods.sodium.client.util.FogParameters
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.XRay;
import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import net.caffeinemc.mods.sodium.client.util.FogParameters;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={SodiumWorldRenderer.class}, remap=false)
public class SodiumWorldRendererMixin {
    @Unique
    private static final FogParameters NO_FOG;
    private static final long a;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @ModifyVariable(method={"setupTerrain"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private FogParameters modifyFogParameters(FogParameters fogParameters) {
        long l = a ^ 0x26B844D46732L;
        long l2 = l ^ 0x71F6EC4B57FDL;
        
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-6337805637965610602L, (long)l) != false) return NO_FOG;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-6275271199568480378L, (long)l) == false) return fogParameters;
        return NO_FOG;
    }

    static {
        a = 93205071645094L;
        NO_FOG = new FogParameters(0.0f, 0.0f, 0.0f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
    }
}

