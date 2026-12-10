/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.EndCrystalRenderer
 *  net.minecraft.client.renderer.entity.state.EndCrystalRenderState
 *  net.minecraft.client.renderer.feature.ModelFeatureRenderer$CrumblingOverlay
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.resources.Identifier
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.WorldTweaks;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.RenderHelper2;
import dev.boze.client.utils.state.StringState9;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={EndCrystalRenderer.class})
public class EndCrystalEntityRendererMixin {
    private static final long a = 130713928587657L;
    private static final long b;

    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V")})
    private void render$scale(EndCrystalRenderState endCrystalRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        block2: {
            long l = a ^ 0x5BCAECE76D7EL;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-5590998976673571851L, (long)l) == false || !WorldTweaks.x.G.a().booleanValue()) break block2;
        
            float f = WorldTweaks.x.I.a(new Object[0]).floatValue();
            poseStack.scale(f, f, f);
        }
    }

    @WrapWithCondition(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/resources/Identifier;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V")})
    private boolean render$render(SubmitNodeCollector submitNodeCollector, Model model, Object object, PoseStack poseStack, Identifier identifier, int n, int n2, int n3, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
        block2: {
            long l;
            long l2 = l = a ^ 0xD55426E2F8DL;
            long l3 = l2 ^ 0x456FF0324A2FL;
            long l4 = l2 ^ 0x1CF2881C0DCEL;
            
            if (ZkmStringPool.a("\u00fd", (Object)WorldTweaks.x, (Object)new Object[0], (long)-1109118532353402618L, (long)l) == false || !WorldTweaks.x.G.a().booleanValue()) break block2;
        
            StringState9 stringState9 = WorldTweaks.x.H.a(new Object[0]);
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = (int)b;
            submitNodeCollector.submitModel(model, object, poseStack, model.renderType(identifier), n, n2, stringState9.b.a(objectArray).g(objectArray2), null, n3, crumblingOverlay);
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void render$HEAD(EndCrystalRenderState endCrystalRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState, CallbackInfo callbackInfo) {
        long l;
        long l2;
        block20: {
            long l3;
            block19: {
                long l4 = l2 = a ^ 0x395F5D845C58L;
                long l5 = l4 ^ 0x7F0D20C14ACCL;
                l = l4 ^ 0x2F2ACA8442CFL;
                l3 = l4 ^ 0x741E150B9C0AL;
                
                if (((IEntityRenderState)endCrystalRenderState).boze$getEntity() == null) {
                    callbackInfo.cancel();
                    return;
                }
            
                
                if (RenderHelper2.b) break block19;
            
                {
                    if (ModuleHelper4.m) break block19;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l5;
                    objectArray[0] = ((IEntityRenderState)endCrystalRenderState).boze$getEntity();
                    if (ZkmStringPool.a("r", (Object)objectArray, (long)-9169259330434599416L, (long)l2) == false) break block19;
                }
                callbackInfo.cancel();
                return;
            }
            
            if (RenderHelper2.b) break block20;
        
            {
                if (ModuleHelper4.m) break block20;
                Object[] objectArray = new Object[2];
                objectArray[1] = ((IEntityRenderState)endCrystalRenderState).boze$getEntity();
                objectArray[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-9211146247081577106L, (long)l2) == false) break block20;
            }
            callbackInfo.cancel();
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = ((IEntityRenderState)endCrystalRenderState).boze$getEntity();
        objectArray[0] = l;
        ClientComponent81.e = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)objectArray, (long)-9133356610825487564L, (long)l2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3BA7E8F1359L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3539126449777455910L;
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

