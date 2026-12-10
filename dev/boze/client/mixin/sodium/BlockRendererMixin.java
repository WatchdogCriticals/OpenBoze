/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.caffeinemc.mods.sodium.api.util.ColorABGR
 *  net.caffeinemc.mods.sodium.api.util.ColorARGB
 *  net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.dispatch.BlockStateModel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin.sodium;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.systems.modules.render.XRay;
import dev.boze.client.utils.state.IntState5;
import net.caffeinemc.mods.sodium.api.util.ColorABGR;
import net.caffeinemc.mods.sodium.api.util.ColorARGB;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockRenderer.class}, remap=false)
public class BlockRendererMixin {
    private static final long a = 118725743346282L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"renderModel"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderModel(BlockStateModel blockStateModel, BlockState blockState, BlockPos blockPos, BlockPos blockPos2, CallbackInfo callbackInfo) {
        boolean bl;
        long l;
        block14: {
            block13: {
                long l2;
                block12: {
                    l = a ^ 0x6A517D611C45L;
                    l2 = l ^ 0x7FB5038FCF07L;
                    Search search = Search.x;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[0], (long)1779173154817519917L, (long)l) == false || ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[]{blockState.getBlock()}, (long)1828098509027840373L, (long)l) == false) break block12;
                
                    Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                    
                    if (Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(search.C.a(new Object[0]) * search.C.a(new Object[0]))) {
                        search.J.add(new BlockPos((Vec3i)blockPos));
                    }
                
                }
                
                if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)1779173154817519917L, (long)l) == false) break block13;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = blockState.getBlock();
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)1881364787481949779L, (long)l) != false) break block13;
                }
                bl = true;
                break block14;
            }
            bl = false;
        }
        boolean bl2 = bl;
        
        if (!bl2) return;
        callbackInfo.cancel();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"bufferQuad"}, at=@At(value="INVOKE", target="Lnet/caffeinemc/mods/sodium/api/util/ColorARGB;toABGR(I)I"))
    private int setColor(int n) {
        boolean bl;
        long l;
        block7: {
            boolean bl2;
            block6: {
                long l2 = a ^ 0x294B34FD1935L;
                l = l2 ^ 0x7C694E24A774L;
                
                if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)2143897678995731549L, (long)l2) == false) break block6;
            
                {
                    if (!WorldTweaks.x.Y.a().booleanValue()) break block6;
                }
                bl2 = true;
                break block7;
            }
            bl2 = bl = false;
        }
        if (bl) {
            int n2 = ColorARGB.unpackAlpha((int)n);
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            IntState5 intState5 = WorldTweaks.x.Z.a((Object[])new Object[0]).b.a(objectArray);
            return ColorABGR.pack((int)intState5.d, (int)intState5.e, (int)intState5.f, (int)n2);
        }
        return ColorARGB.toABGR((int)n);
    }
}

