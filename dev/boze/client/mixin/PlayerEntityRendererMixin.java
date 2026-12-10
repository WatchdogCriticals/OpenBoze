/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.player.AvatarRenderer
 *  net.minecraft.client.renderer.entity.state.AvatarRenderState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.utils.RenderHelper2;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={AvatarRenderer.class})
public class PlayerEntityRendererMixin {
    @Inject(method={"shouldRenderLayers"}, at={@At(value="HEAD")}, cancellable=true)
    private void shouldRenderFeatures$HEAD(AvatarRenderState avatarRenderState, CallbackInfoReturnable callbackInfoReturnable) {
        if (RenderHelper2.b || Chams.y) {
            callbackInfoReturnable.setReturnValue((Object)false);
        }
    }
}

