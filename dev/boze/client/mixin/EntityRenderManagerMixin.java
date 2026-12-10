/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.culling.Frustum
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 *  net.minecraft.client.renderer.entity.state.EntityRenderState
 *  net.minecraft.client.renderer.entity.state.LivingEntityRenderState
 *  net.minecraft.client.renderer.state.level.CameraRenderState
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PlayersLivingMode;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.RemotePlayerSubclass;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderDispatcher.class})
public class EntityRenderManagerMixin {
    private static final long a = 99345224726862L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"shouldRender"}, at={@At(value="HEAD")}, cancellable=true)
    private void shouldRender(Entity entity, Frustum frustum, double d, double d2, double d3, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x392D92872D7BL;
        long l2 = l ^ 0x33270DFE96E8L;
        
        if (!(entity instanceof LivingEntity)) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)5788652619043710673L, (long)l) == false) return;
            if (!(((LivingEntity)entity).getHealth() <= 0.0f)) return;
        }
        callbackInfoReturnable.setReturnValue((Object)false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"submit"}, at={@At(value="HEAD")}, cancellable=true)
    private void render(EntityRenderState var1_1, CameraRenderState var2_2, double var3_3, double var5_4, double var7_5, PoseStack var9_6, SubmitNodeCollector var10_7, CallbackInfo var11_8) {
        block24: {
            block25: {
                v0 = var12_9 = EntityRenderManagerMixin.a ^ 121456094885467L;
                var14_10 = v0 ^ 58878918750569L;
                var16_11 = v0 ^ 95373812370983L;
                var18_12 = ((IEntityRenderState)var1_1).boze$getEntity();
                
                if (var18_12 == null) {
                    var11_8.cancel();
                    return;
                }
            
                
                v2 = new Object[2];
                v2[1] = var18_12;
                v2[0] = var14_10;
                if (ZkmStringPool.a("r", (Object)v2, (long)5230883525140845963L, (long)var12_9) != false) {
                    var11_8.cancel();
                    return;
                }
            
                v4 = new Object[1];
                v4[0] = var16_11;
                var19_13 = ZkmStringPool.a("r", (Object)v4, (long)5268928200796431654L, (long)var12_9);
                var20_14 = false;
                if (!(var18_12 instanceof RemotePlayerSubclass)) ** GOTO lbl-1000
                var21_15 = (RemotePlayerSubclass)var18_12;
                if (var21_15.a) {
                    var20_14 = true;
                } else lbl-1000:
                // 2 sources

                {
                    
                    if (var19_13 == PlayersLivingMode.Off) break block24;
                
                    {
                        if (var18_12 == Minecraft.getInstance().player) break block24;
                    }
                    if (var19_13 == PlayersLivingMode.All) {
                        var20_14 = true;
                    } else {
                        
                        if (var19_13 != PlayersLivingMode.Living || !(var18_12 instanceof LivingEntity)) break block25;
                    
                        var20_14 = true;
                    }
                }
                break block24;
            }
            
            if (var19_13 != PlayersLivingMode.Players || !(var18_12 instanceof Player)) break block24;
        
            var20_14 = true;
        }
        
        if (var20_14 == false) return;
    
        {
            if (var18_12.getBoundingBox().contains(Minecraft.getInstance().getCameraEntity().position()) == false) return;
        }
        var11_8.cancel();
    }

    @WrapWithCondition(method={"submit"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/SubmitNodeCollector;submitShadow(Lcom/mojang/blaze3d/vertex/PoseStack;FLjava/util/List;)V")})
    private boolean render$submitShadowPieces(SubmitNodeCollector submitNodeCollector, PoseStack poseStack, float f, List list) {
        return !ModuleHelper4.m;
    }

    @Inject(method={"extractEntity"}, at={@At(value="RETURN")})
    private void boze$onRenderUpdateRenderState(Entity entity, float f, CallbackInfoReturnable callbackInfoReturnable) {
        Object object;
        if (entity != null && entity == Minecraft.getInstance().player && (object = callbackInfoReturnable.getReturnValue()) instanceof LivingEntityRenderState) {
            LivingEntityRenderState livingEntityRenderState = (LivingEntityRenderState)object;
            if (!ClientComponent81.f && !Options.L) {
                float f2 = Mth.rotLerp((float)f, (float)ClientComponent81.o, (float)ClientComponent81.n);
                float f3 = Mth.rotLerp((float)f, (float)ClientComponent81.k, (float)ClientComponent81.i);
                livingEntityRenderState.bodyRot = f2;
                livingEntityRenderState.yRot = Mth.wrapDegrees((float)(f3 - f2));
                livingEntityRenderState.xRot = Mth.lerp((float)f, (float)ClientComponent81.m, (float)ClientComponent81.j);
            }
        }
    }
}

