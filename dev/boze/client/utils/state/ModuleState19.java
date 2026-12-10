/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;

public class ModuleState19
extends ModuleHelper {
    private static final ModuleState19 c = new ModuleState19();
    public boolean d;

    public static ModuleState19 a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        ModuleState19.c.d = bl;
        c.b(new Object[]{false});
        return c;
    }
}

