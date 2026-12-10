/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.api.util.ColorABGR
 *  net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView
 *  net.caffeinemc.mods.sodium.client.world.LevelSlice
 *  net.minecraft.client.color.block.BlockTintSource
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import java.security.Key;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets={"net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl$DefaultRenderContext"}, remap=false)
public abstract class FluidRendererImplDefaultRenderContextMixin {
    private static final long a = 81141776833966L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getColorProvider"}, at={@At(value="HEAD")}, cancellable=true)
    private void onGetColorProvider(Fluid fluid, BlockTintSource blockTintSource, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x1BA975379A62L;
        
        if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)4707307522943576270L, (long)l) == false) return;
    
        {
            if (WorldTweaks.x.ac.a() == false) return;
            if (!fluid.defaultFluidState().is(FluidTags.LAVA)) return;
        }
        callbackInfoReturnable.setReturnValue(this::setLavaTint);
    }

    @Unique
    private void setLavaTint(LevelSlice levelSlice, BlockPos blockPos, BlockPos.MutableBlockPos mutableBlockPos, FluidState fluidState, ModelQuadView modelQuadView, int[] nArray, boolean bl) {
        long l;
        long l2 = l = a ^ 0x29FD5DE57629L;
        long l3 = l2 ^ 0x5EE9903617ACL;
        long l4 = l2 ^ 0x155CDD15DB57L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(WorldTweaks.x.ad.a((Object[])new Object[0]).c);
        objectArray2[0] = l4;
        Arrays.fill(nArray, ColorABGR.withAlpha((int)WorldTweaks.x.ad.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2), (int)((int)b)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x10526E53AF85L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -764871674239286578L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

