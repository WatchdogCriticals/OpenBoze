/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;

public class ModuleState2
extends ModuleHelper {
    private static final ModuleState2 c = new ModuleState2();
    public double d;

    public static ModuleState2 a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        c.b(new Object[]{false});
        ModuleState2.c.d = d;
        return c;
    }
}

