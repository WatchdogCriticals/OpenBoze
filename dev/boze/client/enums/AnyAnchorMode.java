/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class AnyAnchorMode
extends Enum {
    public static final AnyAnchorMode Any;
    public static final AnyAnchorMode Anchor;
    public static final AnyAnchorMode Totem;
    public static final AnyAnchorMode Gapple;
    public static final AnyAnchorMode Crystal;
    public static final AnyAnchorMode Sword;
    public static final AnyAnchorMode Slot;
    private static final AnyAnchorMode[] a;
    private static final long b;

    public static AnyAnchorMode[] values() {
        return (AnyAnchorMode[])a.clone();
    }

    public static AnyAnchorMode valueOf(String string) {
        return Enum.valueOf(AnyAnchorMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AnyAnchorMode() {
        void var2_-1;
        void var1_-1;
    }

    private static AnyAnchorMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        AnyAnchorMode[] anyAnchorModeArray = new AnyAnchorMode[]{};
        anyAnchorModeArray[0] = Any;
        anyAnchorModeArray[1] = Anchor;
        anyAnchorModeArray[2] = Totem;
        anyAnchorModeArray[3] = Gapple;
        anyAnchorModeArray[4] = Crystal;
        anyAnchorModeArray[5] = Sword;
        anyAnchorModeArray[0] = Slot;
        return anyAnchorModeArray;
    }

    static {
        b = 10921306802073L;
        long l = b ^ 0x5DEA81D27366L;
        long l2 = l ^ 0x134C4687647BL;
        Any = new AnyAnchorMode("Any", 0);
        Anchor = new AnyAnchorMode("Anchor", 1);
        Totem = new AnyAnchorMode("Totem", 2);
        Gapple = new AnyAnchorMode("Gapple", 3);
        Crystal = new AnyAnchorMode("Crystal", 4);
        Sword = new AnyAnchorMode("Sword", 5);
        Slot = new AnyAnchorMode("Slot", 6);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = ZkmStringPool.a("r", (Object)objectArray, (long)-5485445131069230088L, (long)l);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

