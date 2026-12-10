/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers
 *  net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector
 *  net.caffeinemc.mods.sodium.client.world.LevelSlice
 *  net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.XRay;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FluidRendererImpl.class}, remap=false)
public class FluidRendererImplMixin {
    private static final long a = 12631365481802L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRender(LevelSlice levelSlice, BlockState blockState, FluidState fluidState, BlockPos blockPos, BlockPos blockPos2, TranslucentGeometryCollector translucentGeometryCollector, ChunkBuildBuffers chunkBuildBuffers, CallbackInfo callbackInfo) {
        boolean bl;
        long l;
        block16: {
            block15: {
                long l2;
                block14: {
                    l = a ^ 0x6A2A9D81E9EDL;
                    l2 = l ^ 0x1F48E6A04D8FL;
                    Search search = Search.x;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[0], (long)-7333966362980600923L, (long)l) == false || ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[]{fluidState.createLegacyBlock().getBlock()}, (long)-7217347065030306819L, (long)l) == false) break block14;
                
                    Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                    
                    if (Minecraft.getInstance().player == null) break block14;
                
                    {
                        if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(search.C.a(new Object[0]) * search.C.a(new Object[0])))) break block14;
                    }
                    search.J.add(new BlockPos((Vec3i)blockPos));
                }
                
                if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-7333966362980600923L, (long)l) == false) break block15;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = fluidState.createLegacyBlock().getBlock();
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)-7452450558945413925L, (long)l) != false) break block15;
                }
                bl = true;
                break block16;
            }
            bl = false;
        }
        boolean bl2 = bl;
        
        if (!bl2) return;
        callbackInfo.cancel();
        return;
    
    }
}

