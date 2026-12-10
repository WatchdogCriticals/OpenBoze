/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.BiomeColors
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.core.BlockPos
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BiomeColors.class})
public class BiomeColorsMixin {
    private static final long a = 47027153637209L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageWaterColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetWaterColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x4A4B018115F2L;
        long l3 = l2 ^ 0x5E56DA532680L;
        long l4 = l2 ^ 0x15E39770EA7BL;
        
        if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-7190975735196764759L, (long)l) == false) return;
    
        {
            if (WorldTweaks.x.aa.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(WorldTweaks.x.ab.a((Object[])new Object[0]).c);
        objectArray2[0] = l4;
        callbackInfoReturnable.setReturnValue((Object)WorldTweaks.x.ab.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageGrassColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetGrassColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x5D726F343569L;
        long l3 = l2 ^ 0x496FB4E6061BL;
        long l4 = l2 ^ 0x2DAF9C5CAE0L;
        
        if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-4850497115785161422L, (long)l) == false) return;
    
        {
            if (WorldTweaks.x.ae.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(WorldTweaks.x.af.a((Object[])new Object[0]).c);
        objectArray2[0] = l4;
        callbackInfoReturnable.setReturnValue((Object)WorldTweaks.x.af.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getAverageFoliageColor"}, at={@At(value="HEAD")}, cancellable=true)
    private static void onGetFoliageColor(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        long l;
        long l2 = l = a ^ 0x5769E7247C50L;
        long l3 = l2 ^ 0x43743CF64F22L;
        long l4 = l2 ^ 0x8C171D583D9L;
        
        if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-750244569613738997L, (long)l) == false) return;
    
        {
            if (WorldTweaks.x.ag.a() == false) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(WorldTweaks.x.ah.a((Object[])new Object[0]).c);
        objectArray2[0] = l4;
        callbackInfoReturnable.setReturnValue((Object)WorldTweaks.x.ah.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2));
    }
}

