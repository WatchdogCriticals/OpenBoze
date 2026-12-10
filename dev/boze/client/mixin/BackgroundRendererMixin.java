/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  net.minecraft.client.Camera
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.fog.FogRenderer
 *  net.minecraft.client.renderer.fog.FogRenderer$FogMode
 *  net.minecraft.core.Holder
 *  net.minecraft.world.entity.LivingEntity
 *  org.joml.Vector4f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.systems.modules.render.XRay;
import dev.boze.client.utils.state.IntState5;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={FogRenderer.class})
public class BackgroundRendererMixin {
    @Shadow
    @Final
    private GpuBuffer emptyBuffer;
    @Shadow
    @Final
    public static int FOG_UBO_SIZE;
    private static final long a;

    @Redirect(method={"computeFogColor"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l = a ^ 0x155ACEDBDB64L;
        long l2 = l ^ 0x3A4918917D32L;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = holder;
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)6557547122389929835L, (long)l) != false) {
            return false;
        }
    
        return livingEntity.hasEffect(holder);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getBuffer"}, at={@At(value="HEAD")}, cancellable=true)
    private void getFogBuffer$HEAD(FogRenderer.FogMode fogMode, CallbackInfoReturnable callbackInfoReturnable) {
        block5: {
            long l = a ^ 0x33217494442AL;
            long l2 = l ^ 0x49C4CF483975L;
            
            if (ZkmStringPool.a("\u00fd", (Object)XRay.x, (Object)new Object[0], (long)-4142274354554278114L, (long)l) != false) break block5;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("r", (Object)objectArray, (long)-4151762341895579378L, (long)l) == false) return;
            }
        }
        callbackInfoReturnable.setReturnValue((Object)this.emptyBuffer.slice(0L, (long)FOG_UBO_SIZE));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"computeFogColor"}, at={@At(value="HEAD")}, cancellable=true)
    private void getFogColor$HEAD(Camera camera, float f, ClientLevel clientLevel, int n, float f2, Vector4f vector4f, CallbackInfo callbackInfo) {
        block6: {
            long l;
            long l2 = l = a ^ 0x40EAFFD3E533L;
            long l3 = l2 ^ 0x75D94A4DD2EL;
            long l4 = l2 ^ 0x3A0F440F986CL;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)7465521913647025671L, (long)l) == false) break block6;
        
            {
                if (!WorldTweaks.x.N.a().booleanValue()) break block6;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)7455860839082358807L, (long)l) == false) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                IntState5 intState5 = WorldTweaks.x.O.a((Object[])new Object[0]).b.a(objectArray2);
                vector4f.set((float)intState5.d / 255.0f, (float)intState5.e / 255.0f, (float)intState5.f / 255.0f, WorldTweaks.x.O.a((Object[])new Object[0]).c);
                callbackInfo.cancel();
            }
        }
    }

    static {
        a = 133521614865462L;
    }
}

