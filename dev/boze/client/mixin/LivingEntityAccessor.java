/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package dev.boze.client.mixin;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={LivingEntity.class})
public interface LivingEntityAccessor {
    @Invoker(value="jumpInLiquid")
    public void swimUpwards(TagKey var1);

    @Accessor(value="noJumpDelay")
    public int getJumpCooldown();

    @Accessor(value="noJumpDelay")
    public void setJumpCooldown(int var1);

    @Accessor(value="attackStrengthTicker")
    public int getTicksSinceLastAttack();
}

