/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.layers.WingsLayer
 *  net.minecraft.client.renderer.entity.state.HumanoidRenderState
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import dev.boze.client.utils.UserAgentFileHelper;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={WingsLayer.class})
public abstract class ElytraFeatureRendererMixin {
    private static final long a = 94797261462513L;

    @ModifyExpressionValue(method={"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/entity/layers/WingsLayer;getPlayerElytraTexture(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)Lnet/minecraft/resources/Identifier;")})
    private Identifier boze$onRender$modifyGetTexture(Identifier identifier, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, HumanoidRenderState humanoidRenderState, float f, float f2) {
        Entity entity;
        long l = a ^ 0x3D026115160FL;
        long l2 = l ^ 0x79636594B7CCL;
        if (UserAgentFileHelper.a() && (entity = ((IEntityRenderState)humanoidRenderState).boze$getEntity()) instanceof Player) {
            Player player = (Player)entity;
            entity = player.getGameProfile();
            
            if (entity == null) {
                return identifier;
            }
        
            Object[] objectArray = new Object[2];
            objectArray[1] = entity.id().toString();
            objectArray[0] = l2;
            Identifier identifier2 = UserAgentFileHelper.a(objectArray);
            
            if (identifier2 != null) {
                return identifier2;
            }
        
        }
        return identifier;
    }
}

