/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment
 *  net.minecraft.core.Holder
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={MobEffectFogEnvironment.class})
public abstract class StatusEffectFogModifierMixin {
    private static final long a = 66983672343281L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"isApplicable"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean hasStatusEffect(LivingEntity livingEntity, Holder holder) {
        long l;
        long l2;
        block10: {
            long l3 = l2 = a ^ 0x2A10168D1A3DL;
            long l4 = l3 ^ 0x7921EBF31569L;
            l = l3 ^ 0x6216E84C1A3DL;
            
            if (holder != MobEffects.BLINDNESS) break block10;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("r", (Object)objectArray, (long)-678190111467799100L, (long)l2) == false) break block10;
            return false;
        }
        
        if (holder != MobEffects.DARKNESS) return livingEntity.hasEffect(holder);
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (ZkmStringPool.a("r", (Object)objectArray, (long)-684679237243863677L, (long)l2) == false) return livingEntity.hasEffect(holder);
        return false;
    }
}

