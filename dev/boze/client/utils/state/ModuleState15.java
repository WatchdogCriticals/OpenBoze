/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.utils.ModuleHelper;

public class ModuleState15
extends ModuleHelper {
    private static final ModuleState15 c = new ModuleState15();
    public float d;
    public float e;

    public static ModuleState15 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        ModuleState15.c.d = f;
        ModuleState15.c.e = f2;
        c.b(new Object[]{false});
        return c;
    }
}

