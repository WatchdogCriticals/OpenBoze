/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.client.renderer.block.BlockQuadOutput
 *  net.minecraft.client.renderer.block.ModelBlockRenderer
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
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.XRay;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ModelBlockRenderer.class})
public abstract class BlockModelRendererMixin {
    private static final long a = 57029669717711L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateBlock"}, at={@At(value="HEAD")})
    private void onRender(BlockQuadOutput blockQuadOutput, float f, float f2, float f3, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, BlockState blockState, BlockStateModel blockStateModel, long l, CallbackInfo callbackInfo) {
        long l2 = a ^ 0x5FDDFEC50E38L;
        Search search = Search.x;
        
        if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[0], (long)-8185141522390472715L, (long)l2) == false) return;
        if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[]{blockState.getBlock()}, (long)-8104552706891053139L, (long)l2) == false) return;
    
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        
        if (Minecraft.getInstance().player == null) return;
    
        {
            if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(search.C.a(new Object[0]) * search.C.a(new Object[0])))) return;
        }
        search.J.add(new BlockPos((Vec3i)blockPos));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselateAmbientOcclusion", "tesselateFlat"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSmooth(BlockQuadOutput blockQuadOutput, float f, float f2, float f3, List list, BlockAndTintGetter blockAndTintGetter, BlockState blockState, BlockPos blockPos, CallbackInfo callbackInfo) {
        boolean bl;
        long l;
        block8: {
            block7: {
                l = a ^ 0x2BB2DF563B35L;
                long l2 = l ^ 0x66721D4E6CD2L;
                
                if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-4943266522504195336L, (long)l) == false) break block7;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = blockState.getBlock();
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)-5057847455412152954L, (long)l) != false) break block7;
                }
                bl = true;
                break block8;
            }
            bl = false;
        }
        boolean bl2 = bl;
        
        if (!bl2) return;
        callbackInfo.cancel();
        return;
    
    }
}

