/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.SwapType;
import java.util.function.Predicate;

public interface IInventory {
    public int find(Predicate var1);

    public int findInHotbar(Predicate var1);

    public boolean swapToSlot(int var1, SwapType var2);

    public void swapBack();
}

