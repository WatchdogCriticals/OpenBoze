/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 */
package dev.boze.api.internal.interfaces;

import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;

public interface IAutoMine {
    public boolean addTask(BlockPos var1, boolean var2, double var3);

    public boolean addActiveTask(BlockPos var1, boolean var2, double var3);

    public boolean addToQueue(BlockPos var1, boolean var2, double var3);

    public boolean canAddTask();

    public int getActiveTaskCount();

    public int getQueueSize();

    public void setCanBreak(BiPredicate var1);

    public void resetCanBreak();
}

