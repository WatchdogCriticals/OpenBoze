/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.InteractionMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public interface IInteraction {
    public boolean place(InteractionMode var1, BlockHitResult var2, InteractionHand var3);

    public boolean isEmpty(BlockPos var1);

    public boolean canBreak(BlockPos var1);

    public BlockHitResult breakCast(BlockPos var1, double var2, boolean var4);

    public boolean breakBlock(BlockPos var1, double var2, boolean var4);
}

