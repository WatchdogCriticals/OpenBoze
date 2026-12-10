/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.entity.layers.CapeLayer
 *  net.minecraft.client.renderer.entity.state.AvatarRenderState
 *  net.minecraft.core.ClientAsset$ResourceTexture
 *  net.minecraft.core.ClientAsset$Texture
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
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={CapeLayer.class})
public class CapeFeatureRendererMixin {
    private static final long a = 95224343307282L;

    @ModifyExpressionValue(method={"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/PlayerSkin;cape()Lnet/minecraft/core/ClientAsset$Texture;")})
    private ClientAsset.Texture boze$onRender$modifyCapeTexture(ClientAsset.Texture texture, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, AvatarRenderState avatarRenderState, float f, float f2) {
        Entity entity;
        long l = a ^ 0x517C1A80B4D3L;
        long l2 = l ^ 0x15B18E316AF3L;
        if (UserAgentFileHelper.a() && (entity = ((IEntityRenderState)avatarRenderState).boze$getEntity()) instanceof Player) {
            Player player = (Player)entity;
            entity = player.getGameProfile();
            
            if (entity == null) {
                return texture;
            }
        
            Object[] objectArray = new Object[2];
            objectArray[1] = entity.id().toString();
            objectArray[0] = l2;
            Identifier identifier = UserAgentFileHelper.a(objectArray);
            
            if (identifier != null) {
                return new ClientAsset.ResourceTexture(identifier, identifier);
            }
        
        }
        return texture;
    }
}

