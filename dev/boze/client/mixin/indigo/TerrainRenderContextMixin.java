/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter
 *  net.fabricmc.fabric.impl.client.indigo.renderer.render.AltModelBlockRendererImpl
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.client.renderer.block.dispatch.BlockStateModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin.indigo;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.XRay;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.impl.client.indigo.renderer.render.AltModelBlockRendererImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={AltModelBlockRendererImpl.class}, remap=false)
public class TerrainRenderContextMixin {
    private static final long a = 137603387421793L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateBlock"}, at={@At(value="HEAD")}, cancellable=true)
    private void onBufferModel(QuadEmitter quadEmitter, float f, float f2, float f3, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, BlockState blockState, BlockStateModel blockStateModel, long l, CallbackInfo callbackInfo) {
        long l2;
        long l3;
        block12: {
            l3 = a ^ 0x12C1884BC966L;
            l2 = l3 ^ 0x11F94261EC2FL;
            Search search = Search.x;
            
            if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[0], (long)4294334812927365637L, (long)l3) == false || ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[]{blockState.getBlock()}, (long)4212796002176381533L, (long)l3) == false) break block12;
        
            Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
            
            if (Minecraft.getInstance().player == null) break block12;
        
            {
                if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(search.C.a(new Object[0]) * search.C.a(new Object[0])))) break block12;
            }
            search.J.add(new BlockPos((Vec3i)blockPos));
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)4294334812927365637L, (long)l3) == false) return;
    
        {
            Object[] objectArray = new Object[2];
            objectArray[1] = blockState.getBlock();
            objectArray[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)4121810716613416315L, (long)l3) != false) return;
        }
        callbackInfo.cancel();
    }
}

