/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.enums.FireLiquidMode;
import dev.boze.client.utils.ModuleHelper;

public class ModuleState27
extends ModuleHelper {
    private static ModuleState27 c = new ModuleState27();
    public FireLiquidMode d;

    public static ModuleState27 a(Object[] objectArray) {
        FireLiquidMode fireLiquidMode = (FireLiquidMode)((Object)objectArray[0]);
        ModuleState27.c.d = fireLiquidMode;
        c.b(new Object[]{false});
        return c;
    }
}

