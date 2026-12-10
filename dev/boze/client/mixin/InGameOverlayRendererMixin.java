/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.ScreenEffectRenderer
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.enums.FireLiquidMode;
import dev.boze.client.utils.state.ModuleState27;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ScreenEffectRenderer.class})
public class InGameOverlayRendererMixin {
    @Inject(method={"submitFire"}, at={@At(value="HEAD")}, cancellable=true)
    private static void renderFireOverlay$HEAD(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, TextureAtlasSprite textureAtlasSprite, CallbackInfo callbackInfo) {
        ModuleState27 moduleState27 = Bootstrap.d.post(ModuleState27.a(new Object[]{FireLiquidMode.Fire}));
        if (moduleState27.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"submitWater"}, at={@At(value="HEAD")}, cancellable=true)
    private static void renderUnderwaterOverlay$HEAD(Minecraft minecraft, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CallbackInfo callbackInfo) {
        ModuleState27 moduleState27 = Bootstrap.d.post(ModuleState27.a(new Object[]{FireLiquidMode.Liquid}));
        if (moduleState27.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"submitBlockSprite"}, at={@At(value="HEAD")}, cancellable=true)
    private static void renderInWallOverlay$HEAD(TextureAtlasSprite textureAtlasSprite, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int n, CallbackInfo callbackInfo) {
        ModuleState27 moduleState27 = Bootstrap.d.post(ModuleState27.a(new Object[]{FireLiquidMode.Wall}));
        if (moduleState27.a(new Object[0])) {
            callbackInfo.cancel();
        }
    }
}

