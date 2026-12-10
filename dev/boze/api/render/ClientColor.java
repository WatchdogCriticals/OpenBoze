/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.core.ZkmStringPool;

public abstract class ClientColor {
    public abstract String getIdentifier();

    public abstract ClientColor copy();

    public abstract void choose(ClientColorBinding var1);

    public abstract void unchoose(ClientColorBinding var1);

    public abstract void delete();

    public abstract int getRed();

    public abstract int getGreen();

    public abstract int getBlue();

    public abstract int getPacked();

    static {
        long l = 0x2353EC00AE9AL ^ 0x4E77397ECBDCL;
        if (ZkmStringPool.a("r", (long)7115939882628375764L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)6970728918523821686L, (long)l);
        }
    }
}

