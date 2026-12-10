/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;

public class ModuleState4
extends ModuleHelper {
    private static final ModuleState4 c = new ModuleState4();
    public double d;
    public double e;

    public static ModuleState4 a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        ModuleState4.c.d = d;
        ModuleState4.c.e = d2;
        c.b(new Object[]{false});
        return c;
    }
}

