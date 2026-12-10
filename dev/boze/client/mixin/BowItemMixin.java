/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.misc.SoundFX;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BowItem.class})
public abstract class BowItemMixin {
    private static final long a = 128344404868908L;

    @Inject(method={"releaseUsing"}, at={@At(value="HEAD")})
    private void onStoppedUsingBow(ItemStack itemStack, Level level, LivingEntity livingEntity, int n, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x52230C460FB4L;
        long l2 = l ^ 0x616C68C3F1D1L;
        
        if (ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)new Object[0], (long)3893295618336169882L, (long)l) != false) {
            Object[] objectArray = new Object[3];
            objectArray[2] = n;
            objectArray[1] = l2;
            objectArray[0] = itemStack;
            ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)objectArray, (long)3807200133941168231L, (long)l);
        }
    
    }
}

