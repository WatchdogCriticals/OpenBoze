/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.InteractionMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public interface IRayCasting {
    public BlockHitResult cast(BlockPos var1, InteractionMode var2, double var3, double var5, boolean var7, boolean var8);

    public BlockHitResult raycast(Vec3 var1, Vec3 var2);
}

