/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.damagesource.DamageSource
 */
package dev.boze.client.mixininterfaces;

import net.minecraft.world.damagesource.DamageSource;

public interface IOtherClientPlayerEntity {
    default public boolean doDamage(DamageSource damageSource, float f) {
        return true;
    }

    default public boolean returnDamage(DamageSource damageSource, float f) {
        return this.doDamage(damageSource, f);
    }

    default public boolean shouldDamage() {
        return false;
    }

    public boolean hasMoved();
}

