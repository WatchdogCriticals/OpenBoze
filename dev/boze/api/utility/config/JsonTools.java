/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.config;

import dev.boze.api.addon.Addon;
import dev.boze.api.internal.Instances;
import dev.boze.api.utility.config.Serializable;
import dev.boze.client.core.ZkmStringPool;

public final class JsonTools {
    private static int[] b;

    public static boolean saveObject(Addon addon, String string, Serializable serializable) {
        return Instances.getJson().saveObject(addon, string, serializable);
    }

    public static Serializable loadObject(Addon addon, String string, Serializable serializable) {
        return Instances.getJson().loadObject(addon, string, serializable);
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        long l = 0x7E9134497A25L ^ 0x6CBC17746B86L;
        if (ZkmStringPool.a("r", (long)1675833493010941655L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new int[3], (long)1318395943732679850L, (long)l);
        }
    }
}

