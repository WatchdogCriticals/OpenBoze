/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 */
package dev.boze.client.utils;

import java.util.List;
import net.minecraft.core.BlockPos;

public record BlockHelper12(BlockPos b8, List b9, double b_) {
    public BlockHelper12 {
        blockPos = blockPos.immutable();
        list = list.stream().map(BlockPos::immutable).toList();
    }
}

