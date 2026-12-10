/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.LivingEntity
 */
package dev.boze.api.internal.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public interface IAutoCrystal {
    public BlockPos getPos();

    public LivingEntity getTarget();

    public double getDamage();

    public float getCPS();

    public float getMainCycleMs();

    public float getAttackCycleMs();
}

