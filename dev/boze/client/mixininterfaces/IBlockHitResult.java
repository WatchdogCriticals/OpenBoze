/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.mixininterfaces;

import net.minecraft.world.phys.Vec3;

public interface IBlockHitResult {
    public void boze$setAttack(Vec3 var1);

    public Vec3 boze$getAttack();
}

