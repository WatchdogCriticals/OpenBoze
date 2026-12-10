/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.LightCoordsUtil$BrightnessGetter
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package dev.boze.client.mixin;

import dev.boze.client.systems.modules.render.FullBright;
import net.minecraft.util.LightCoordsUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={LightCoordsUtil.BrightnessGetter.class})
public interface BrightnessGetterMixin {
    @ModifyVariable(method={"lambda$static$0"}, at=@At(value="STORE"), ordinal=0)
    private static int getLightmapCoordinatesModifySkyLight(int n) {
        return Math.max(FullBright.C, n);
    }

    @ModifyVariable(method={"lambda$static$0"}, at=@At(value="STORE"), ordinal=1)
    private static int getLightmapCoordinatesModifyBlockLight(int n) {
        return Math.max(FullBright.C, n);
    }
}

