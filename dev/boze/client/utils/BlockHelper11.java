/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 */
package dev.boze.client.utils;

import java.util.List;
import net.minecraft.core.BlockPos;

public record BlockHelper11(List b3, List b4, List b5, boolean b6, boolean b7) {
    public BlockHelper11 {
        list = list.stream().map(BlockPos::immutable).toList();
        list2 = list2.stream().map(BlockPos::immutable).toList();
        list3 = List.copyOf(list3);
    }
}

