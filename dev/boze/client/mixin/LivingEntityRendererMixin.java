/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.LivingEntityRenderer
 *  net.minecraft.client.renderer.entity.state.LivingEntityRenderState
 *  net.minecraft.client.renderer.feature.ModelFeatureRenderer$CrumblingOverlay
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.RenderHelper2;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LivingEntityRenderer.class})
public abstract class LivingEntityRendererMixin {
    @Unique
    private LivingEntity current = null;
    private static final long a = 85844207589021L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void onHasLabel(LivingEntity livingEntity, double d, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x2058D5051EDAL;
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-3541927799376386235L, (long)l) == false) return;
    
        {
            if (Minecraft.getInstance().gui.hud.isHidden()) return;
        }
        callbackInfoReturnable.setReturnValue((Object)true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WrapWithCondition(method={"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V")})
    private boolean render$render(SubmitNodeCollector submitNodeCollector, Model model, Object object, PoseStack poseStack, RenderType renderType, int n, int n2, int n3, TextureAtlasSprite textureAtlasSprite, int n4, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        block6: {
            long l;
            long l2 = l = a ^ 0x5D8C5B2D8356L;
            long l3 = l2 ^ 0x760F2394A00DL;
            long l4 = l2 ^ 0x2D47F549E9E0L;
            long l5 = l2 ^ 0x74DA8D67AE01L;
            long l6 = l2 ^ 0x107D62411E35L;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)6004695482926791369L, (long)l) == false) break block6;
        
            {
                if (this.current == null) break block6;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l3;
            objectArray[0] = this.current;
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)objectArray, (long)6004218217217100180L, (long)l) != false) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l6;
                objectArray2[0] = this.current;
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)objectArray2, (long)5820745689981154857L, (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l5;
                objectArray4[0] = (int)b;
                submitNodeCollector.submitModel(model, object, poseStack, renderType, n, n2, ((StringState9)((Object)callSite)).b.a(objectArray3).g(objectArray4), textureAtlasSprite, n4, null);
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyReturnValue(method={"isBodyVisible"}, at={@At(value="RETURN")})
    private boolean isVisible$chams(boolean bl, LivingEntityRenderState livingEntityRenderState) {
        long l = a ^ 0x3078EF242B3FL;
        long l2 = l ^ 0x1EFC641C3ABCL;
        
        if (bl) {
            return true;
        }
    
        
        if (!ModuleHelper4.m) {
            return false;
        }
    
        Entity entity = ((IEntityRenderState)livingEntityRenderState).boze$getEntity();
        
        if (entity == null) return false;
    
        {
            if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)-342947235015175520L, (long)l) == false) return false;
            if (Chams.x.R.a() == false) return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = entity;
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-482732491772296377L, (long)l) == false) return false;
        return true;
    }

    @Inject(method={"shouldRenderLayers"}, at={@At(value="HEAD")}, cancellable=true)
    private void shouldRenderFeatures$HEAD(LivingEntityRenderState livingEntityRenderState, CallbackInfoReturnable callbackInfoReturnable) {
        if (RenderHelper2.b || Chams.y) {
            callbackInfoReturnable.setReturnValue((Object)false);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(LivingEntityRenderState livingEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block20: {
            long l;
            long l2;
            block19: {
                long l3 = l2 = a ^ 0x3EA3DF04A14CL;
                long l4 = l3 ^ 0x4000BE79B8CCL;
                l = l3 ^ 0x4B138BB36E0AL;
                
                if (((IEntityRenderState)livingEntityRenderState).boze$getEntity() == null) {
                    callbackInfo.cancel();
                    return;
                }
            
                
                this.current = (LivingEntity)((IEntityRenderState)livingEntityRenderState).boze$getEntity();
                if (RenderHelper2.b) break block19;
            
                {
                    if (ModuleHelper4.m) break block19;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l4;
                    objectArray[0] = ((IEntityRenderState)livingEntityRenderState).boze$getEntity();
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)8268609147155153928L, (long)l2) == false) break block19;
                }
                callbackInfo.cancel();
                return;
            }
            Entity entity = ((IEntityRenderState)livingEntityRenderState).boze$getEntity();
            
            if (RenderHelper2.b) break block20;
        
            {
                if (ModuleHelper4.m) break block20;
                Object[] objectArray = new Object[2];
                objectArray[1] = entity;
                objectArray[0] = l;
                if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)8226757410702706542L, (long)l2) == false) break block20;
            }
            callbackInfo.cancel();
            return;
        }
    }

    @Inject(method={"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"}, at={@At(value="TAIL")})
    private void updateRenderState$TAIL(LivingEntity livingEntity, LivingEntityRenderState livingEntityRenderState, float f, CallbackInfo callbackInfo) {
        if (livingEntity != null && livingEntity == Minecraft.getInstance().player && !ClientComponent81.f && !Options.L) {
            float f2 = Mth.rotLerp((float)f, (float)ClientComponent81.o, (float)ClientComponent81.n);
            float f3 = Mth.rotLerp((float)f, (float)ClientComponent81.k, (float)ClientComponent81.i);
            livingEntityRenderState.bodyRot = f2;
            livingEntityRenderState.yRot = Mth.wrapDegrees((float)(f3 - f2));
            livingEntityRenderState.xRot = Mth.lerp((float)f, (float)ClientComponent81.m, (float)ClientComponent81.j);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x48ED1A164476L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 9175530970141385724L;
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

