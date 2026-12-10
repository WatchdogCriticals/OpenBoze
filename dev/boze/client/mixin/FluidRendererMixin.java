/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.block.BlockAndTintGetter
 *  net.minecraft.client.renderer.block.FluidRenderer
 *  net.minecraft.client.renderer.block.FluidRenderer$Output
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Search;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.systems.modules.render.XRay;
import dev.boze.client.utils.state.IntState5;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FluidRenderer.class})
public abstract class FluidRendererMixin {
    @Unique
    private boolean boze$isLava;
    private static final long a = 76603834426764L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tesselate"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRender(BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, FluidRenderer.Output output, BlockState blockState, FluidState fluidState, CallbackInfo callbackInfo) {
        boolean bl;
        block27: {
            block25: {
                boolean bl2;
                long l;
                block26: {
                    block24: {
                        long l2;
                        block23: {
                            l = a ^ 0x4D4BCBB95242L;
                            l2 = l ^ 0x76FEF0C366E6L;
                            Search search = Search.x;
                            
                            if (ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[0], (long)-5669489024486369076L, (long)l) == false || ZkmStringPool.a("\u00fd", (Object)search, (Object)new Object[]{fluidState.createLegacyBlock().getBlock()}, (long)-5710638392232232812L, (long)l) == false) break block23;
                        
                            Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
                            
                            if (Minecraft.getInstance().player == null) break block23;
                        
                            {
                                if (!(Minecraft.getInstance().player.getEyePosition().distanceToSqr(vec3) <= (double)(search.C.a(new Object[0]) * search.C.a(new Object[0])))) break block23;
                            }
                            search.J.add(new BlockPos((Vec3i)blockPos));
                        }
                        
                        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-5669489024486369076L, (long)l) == false) break block24;
                    
                        {
                            Object[] objectArray = new Object[2];
                            objectArray[1] = fluidState.createLegacyBlock().getBlock();
                            objectArray[0] = l2;
                            if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)-5477791094785269838L, (long)l) != false) break block24;
                        }
                        bl2 = true;
                        break block26;
                    }
                    bl2 = false;
                }
                boolean bl3 = bl2;
                
                if (bl3) {
                    callbackInfo.cancel();
                }
            
                
                FluidRendererMixin fluidRendererMixin = this;
                if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-5669489024486369076L, (long)l) == false) break block25;
            
                {
                    if (!WorldTweaks.x.ac.a().booleanValue() || !fluidState.is(FluidTags.LAVA)) break block25;
                }
                bl = true;
                break block27;
            }
            bl = false;
        }
        fluidRendererMixin.boze$isLava = bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @WrapOperation(method={"tesselate"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/block/FluidRenderer;isFaceOccludedByNeighbor(Lnet/minecraft/core/Direction;FLnet/minecraft/world/level/block/state/BlockState;)Z")})
    private boolean tesselate$isFaceOccludedByNeighbor(Direction direction, float f, BlockState blockState, Operation operation, @Local(argsOnly=true) FluidState fluidState) {
        long l = a ^ 0x17753DD2E632L;
        long l2 = l ^ 0x2CC006A8D296L;
        
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)369778936506756284L, (long)l) == false) return (Boolean)operation.call(new Object[]{direction, Float.valueOf(f), blockState});
    
        Object[] objectArray = new Object[2];
        objectArray[1] = fluidState.createLegacyBlock().getBlock();
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)objectArray, (long)543422882192894914L, (long)l) == false) return (Boolean)operation.call(new Object[]{direction, Float.valueOf(f), blockState});
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArg(method={"tesselate"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/renderer/block/FluidRenderer;addFace(Lcom/mojang/blaze3d/vertex/VertexConsumer;FFFFFFFFFFFFFFFFFFFFIIZ)V"), index=23)
    private boolean tesselate$underwaterBackFace(boolean bl, @Local(argsOnly=true) FluidState fluidState) {
        long l = a ^ 0x567725361735L;
        long l2 = l ^ 0x7ABA7FF1F8ECL;
        
        if (!bl) return false;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)-588999550530872719L, (long)l) == false) return true;
            if (fluidState.is(FluidTags.WATER)) return false;
        }
        return true;
    }

    @Inject(method={"vertex"}, at={@At(value="HEAD")}, cancellable=true)
    private void onVertex(VertexConsumer vertexConsumer, float f, float f2, float f3, int n, float f4, float f5, int n2, CallbackInfo callbackInfo) {
        long l = a ^ 0x79A0F3C29AD3L;
        long l2 = l ^ 0x2D3CC8FC374L;
        if (this.boze$isLava) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            IntState5 intState5 = WorldTweaks.x.ad.a((Object[])new Object[0]).b.a(objectArray);
            this.setLavaTint(vertexConsumer, f, f2, f3, intState5.d, intState5.e, intState5.f, f4, f5, n2);
            callbackInfo.cancel();
        }
    }

    @Unique
    private void setLavaTint(VertexConsumer vertexConsumer, float f, float f2, float f3, int n, int n2, int n3, float f4, float f5, int n4) {
        vertexConsumer.addVertex(f, f2, f3).setColor(n, n2, n3, (int)b).setUv(f4, f5).setLight(n4).setNormal(0.0f, 1.0f, 0.0f);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x47581AB7D86L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6157332357077722751L;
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

