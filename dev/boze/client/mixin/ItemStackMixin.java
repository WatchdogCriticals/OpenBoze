/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.utils.ItemHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ItemStack.class})
public class ItemStackMixin {
    @Inject(method={"finishUsingItem"}, at={@At(value="HEAD")})
    private void onFinishUsing(Level level, LivingEntity livingEntity, CallbackInfoReturnable callbackInfoReturnable) {
        if (livingEntity == MinecraftAccessor.l.player) {
            Bootstrap.d.post(ItemHelper.a(new Object[]{(ItemStack)this}));
        }
    }
}

