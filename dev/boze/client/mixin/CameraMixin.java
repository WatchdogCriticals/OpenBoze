/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.client.Camera
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.Holder
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.material.FogType
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4f
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.render.CameraClip;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.MotionCamera;
import dev.boze.client.systems.modules.render.Trajectories;
import dev.boze.client.systems.modules.render.ViewTweaks;
import dev.boze.client.systems.modules.render.Zoom;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.state.FloatState2;
import java.lang.invoke.CallSite;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={Camera.class})
public abstract class CameraMixin {
    @Shadow
    private boolean detached;
    @Shadow
    private float depthFar;
    @Unique
    private float tickDelta;
    private static final long a = 105190935460277L;

    @Shadow
    public abstract float getMaxZoom(float var1);

    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;move(FFF)V", ordinal=0))
    private void onUpdateMoveBy(Args args) {
        float f;
        CameraMixin cameraMixin;
        int n;
        Args args2;
        long l = a ^ 0x78F66621A054L;
        
        args2 = args;
        n = 0;
        cameraMixin = this;
        f = ZkmStringPool.a("\u00fd", (Object)CameraClip.x, (Object)new Object[0], (long)-2342220933317855517L, (long)l) != false ? CameraClip.x.z.a(new Object[0]).floatValue() : 4.0f;
    
        args2.set(n, (Object)Float.valueOf(-cameraMixin.getMaxZoom(f)));
    }

    @ModifyReturnValue(method={"calculateFov"}, at={@At(value="RETURN")})
    private float boze$modifyFov(float f) {
        FloatState2 floatState2 = Bootstrap.d.post(FloatState2.a(new Object[]{Float.valueOf(f)}));
        return floatState2.b;
    }

    @ModifyReturnValue(method={"createProjectionMatrixForCulling"}, at={@At(value="RETURN")})
    private Matrix4f boze$widenCullingProjection(Matrix4f matrix4f) {
        long l = a ^ 0x49FF84DC2242L;
        long l2 = l ^ 0xC94DD9DEB19L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = Float.valueOf(this.depthFar);
        objectArray[0] = matrix4f;
        return ZkmStringPool.a("\u00fd", (Object)ViewTweaks.x, (Object)objectArray, (long)6342484938437855061L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyReturnValue(method={"getFluidInCamera"}, at={@At(value="RETURN")})
    private FogType boze$underwaterFluid(FogType fogType) {
        FogType fogType2;
        block5: {
            long l = a ^ 0x8DE526F8D03L;
            long l2 = l ^ 0x3E131CA9FEE3L;
            
            if (fogType != FogType.WATER) break block5;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("r", (Object)objectArray, (long)-1018885887869182850L, (long)l) == false) break block5;
            }
            fogType2 = FogType.NONE;
            return fogType2;
        }
        fogType2 = fogType;
        return fogType2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getMaxZoom"}, at={@At(value="HEAD")}, cancellable=true)
    private void onClipToSpace(float f, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x3A60BFC14B93L;
        
        if (ZkmStringPool.a("\u00fd", (Object)CameraClip.x, (Object)new Object[0], (long)3799209521930968356L, (long)l) == false) return;
    
        {
            if (CameraClip.x.y.a() == false) return;
        }
        callbackInfoReturnable.setReturnValue((Object)Float.valueOf(f));
    }

    @Inject(method={"alignWithEntity"}, at={@At(value="HEAD")})
    private void onUpdateHead(float f, CallbackInfo callbackInfo) {
        this.tickDelta = f;
    }

    @Inject(method={"alignWithEntity"}, at={@At(value="TAIL")})
    private void onUpdateTail(float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x30FF03A1FE05L;
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-9137932897190500174L, (long)l) != false) {
            this.detached = true;
        }
    
    }

    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setPosition(DDD)V"))
    private void onUpdateSetPosArgs(Args args) {
        block6: {
            long l;
            long l2;
            block5: {
                l2 = a ^ 0x626BF45F7AF9L;
                l = l2 ^ 0x5A5FBA24F30CL;
                
                if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)419917668710362190L, (long)l2) == false) break block5;
                args.set(0, (Object)((double)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)479392938740629885L, (long)l2)));
                args.set(1, (Object)((double)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)557716859509749860L, (long)l2)));
                args.set(2, (Object)((double)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)571889038673309483L, (long)l2)));
                break block6;
            
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (ZkmStringPool.a("\u00fd", (Object)MotionCamera.x, (Object)objectArray, (long)508946650141402072L, (long)l2) != false) {
                args.set(0, (Object)((double)ZkmStringPool.a("\u00fd", (Object)MotionCamera.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)371427511458309186L, (long)l2)));
                args.set(1, (Object)((double)ZkmStringPool.a("\u00fd", (Object)MotionCamera.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)419535736910892121L, (long)l2)));
                args.set(2, (Object)((double)ZkmStringPool.a("\u00fd", (Object)MotionCamera.x, (Object)new Object[]{Float.valueOf(this.tickDelta)}, (long)453063648438953753L, (long)l2)));
            }
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"alignWithEntity"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setRotation(FF)V"))
    private void onUpdateSetRotationArgs(Args args) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        block20: {
            LocalPlayer localPlayer;
            long l11 = l10 = a ^ 0x720DB6CC3C72L;
            l9 = l11 ^ 0x3A9DA8C7D1A0L;
            l8 = l11 ^ 0x421A7A7750B4L;
            l7 = l11 ^ 0x6CC48511CD0AL;
            l6 = l11 ^ 0x2B6915DC2D80L;
            l5 = l11 ^ 0x4540C434F427L;
            l4 = l11 ^ 0x450AD87E306AL;
            l3 = l11 ^ 0x7CBF145F40AEL;
            l2 = l11 ^ 0x5D78F0ABFB25L;
            l = l11 ^ 0x7F831032BFA3L;
            
            if (ZkmStringPool.a("\u00fd", (Object)Trajectories.x, (Object)new Object[0], (long)4852849064883481285L, (long)l10) == false) break block20;
        
            if (Trajectories.x.H.a().booleanValue() && ZkmStringPool.a("\u00fd", (Object)Zoom.x, (Object)new Object[0], (long)4852849064883481285L, (long)l10) != false && ZkmStringPool.a("\u00fd", (Object)Trajectories.x, (Object)new Object[0], (long)4813631623068062869L, (long)l10) != null && (localPlayer = Minecraft.getInstance().player) != null) {
                double d = Mth.lerp((double)this.tickDelta, (double)localPlayer.xo, (double)localPlayer.getX());
                double d2 = Mth.lerp((double)this.tickDelta, (double)localPlayer.yo, (double)localPlayer.getY()) + (double)localPlayer.getEyeHeight(localPlayer.getPose());
                double d3 = Mth.lerp((double)this.tickDelta, (double)localPlayer.zo, (double)localPlayer.getZ());
                Vec3 vec3 = new Vec3(d, d2, d3);
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)Trajectories.x, (Object)new Object[0], (long)4813631623068062869L, (long)l10);
                Object[] objectArray = new Object[2];
                objectArray[1] = callSite;
                objectArray[0] = vec3;
                ClientComponent11 clientComponent11 = VectorHelper.a(objectArray);
                args.set(0, (Object)Float.valueOf(clientComponent11.a(new Object[0])));
                args.set(1, (Object)Float.valueOf(clientComponent11.b(new Object[0])));
                return;
            }
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)new Object[0], (long)4852849064883481285L, (long)l10) != false) {
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(this.tickDelta);
            objectArray[0] = l6;
            args.set(0, (Object)Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)objectArray, (long)4691953862300092621L, (long)l10)));
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = Float.valueOf(this.tickDelta);
            args.set(1, (Object)Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)objectArray2, (long)4617318399973335984L, (long)l10)));
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l9;
        if (GhostRotations.x.a(objectArray)) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l5;
            objectArray3[0] = Float.valueOf(this.tickDelta);
            args.set(0, (Object)Float.valueOf(GhostRotations.x.b(objectArray3)));
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l4;
            objectArray4[0] = Float.valueOf(this.tickDelta);
            args.set(1, (Object)Float.valueOf(GhostRotations.x.a(objectArray4)));
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)4852849064883481285L, (long)l10) != false) {
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(this.tickDelta);
            objectArray[0] = l7;
            args.set(0, (Object)Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray, (long)4750174763321702483L, (long)l10)));
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = Float.valueOf(this.tickDelta);
            objectArray5[0] = l8;
            args.set(1, (Object)Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)objectArray5, (long)4630819439294093844L, (long)l10)));
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)4657118419895208870L, (long)l10) == false) return;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = Float.valueOf(this.tickDelta);
        objectArray6[0] = l3;
        args.set(0, (Object)Float.valueOf((float)ZkmStringPool.a("r", (Object)objectArray6, (long)4810096006571873314L, (long)l10)));
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasBlindnessOrDarkness$hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l;
        long l2;
        block10: {
            long l3 = l2 = a ^ 0x5B3EDF09442CL;
            long l4 = l3 ^ 0x6B4F57DED83CL;
            l = l3 ^ 0x70785461D768L;
            
            if (holder != MobEffects.BLINDNESS) break block10;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)4306434933572415633L, (long)l2) == false) break block10;
            return false;
        }
        
        if (holder != MobEffects.DARKNESS) return livingEntity.hasEffect(holder);
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)4263384592264966358L, (long)l2) == false) return livingEntity.hasEffect(holder);
        return false;
    }
}

