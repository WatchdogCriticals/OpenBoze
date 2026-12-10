/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class WSMode
extends Enum {
    public static final WSMode W;
    public static final WSMode S;
    private static final WSMode[] a;

    public static WSMode[] values() {
        return (WSMode[])a.clone();
    }

    public static WSMode valueOf(String string) {
        return Enum.valueOf(WSMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WSMode() {
        void var2_-1;
        void var1_-1;
    }

    private static WSMode[] a(Object[] objectArray) {
        return new WSMode[]{W, S};
    }

    static {
        long l = 0x3AFB2E29921L ^ 0x3A5CE688668EL;
        W = new WSMode("W", 0);
        S = new WSMode("S", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-462000633701621572L, (long)l);
    }
}

