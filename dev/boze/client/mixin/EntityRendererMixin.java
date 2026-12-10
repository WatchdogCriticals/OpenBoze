/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.state.EntityRenderState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.systems.modules.render.FullBright;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.RenderHelper2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderer.class})
public abstract class EntityRendererMixin {
    private static final long a = 5000218426681L;

    @Inject(method={"extractRenderState"}, at={@At(value="HEAD")})
    private void getAndUpdateRenderState$HEAD(Entity entity, EntityRenderState entityRenderState, float f, CallbackInfo callbackInfo) {
        ((IEntityRenderState)entityRenderState).boze$setEntity(entity);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void updateRenderState$TAIL(Entity entity, EntityRenderState entityRenderState, float f, CallbackInfo callbackInfo) {
        long l = a ^ 0x7D06D2EBFA9FL;
        long l2 = l ^ 0x3761B1262F42L;
        
        if (!entityRenderState.isInvisible) return;
    
        {
            if (entity == Minecraft.getInstance().player) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)-4447280590790016560L, (long)l) == false) return;
        }
        entityRenderState.isInvisible = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"getNameTag"}, at={@At(value="HEAD")}, cancellable=true)
    private void getDisplayName$HEAD(Entity entity, CallbackInfoReturnable callbackInfoReturnable) {
        block11: {
            long l = a ^ 0x46482BBE56A9L;
            
            if (RenderHelper2.b) break block11;
        
            {
                if (ModuleHelper4.m) break block11;
                if (!(entity instanceof Player)) return;
            }
            if (ZkmStringPool.a("\u00fd", (Object)Nametags.x, (Object)new Object[0], (long)7858684460968723602L, (long)l) == false) return;
        }
        callbackInfoReturnable.setReturnValue(null);
    }

    @Inject(method={"getSkyLightLevel"}, at={@At(value="RETURN")}, cancellable=true)
    private void onGetSkyLight(CallbackInfoReturnable callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue((Object)Math.max(FullBright.C, callbackInfoReturnable.getReturnValueI()));
    }

    @ModifyReturnValue(method={"getBlockLightLevel"}, at={@At(value="RETURN")})
    private int onGetBlockLight(int n) {
        return Math.max(FullBright.C, n);
    }

    @ModifyExpressionValue(method={"extractRenderState"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/Level;getBrightness(Lnet/minecraft/world/level/LightLayer;Lnet/minecraft/core/BlockPos;)I")})
    private int onGetLightLevel(int n) {
        return Math.max(FullBright.C, n);
    }
}

