/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixin.HandledScreenMixin;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={InventoryScreen.class})
public abstract class InventoryScreenMixin
extends HandledScreenMixin {
    @Inject(method={"extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V"}, at={@At(value="HEAD")})
    private static void onDrawEntityPre(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, int n3, int n4, int n5, float f, float f2, float f3, LivingEntity livingEntity, CallbackInfo callbackInfo) {
        ClientComponent81.f = true;
    }

    @Inject(method={"extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V"}, at={@At(value="TAIL")})
    private static void onDrawEntityPost(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, int n3, int n4, int n5, float f, float f2, float f3, LivingEntity livingEntity, CallbackInfo callbackInfo) {
        ClientComponent81.f = false;
    }
}

