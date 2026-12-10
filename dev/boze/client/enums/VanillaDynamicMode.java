/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class VanillaDynamicMode
extends Enum {
    public static final VanillaDynamicMode Normal;
    public static final VanillaDynamicMode Vanilla;
    public static final VanillaDynamicMode Dynamic;
    private static final /* synthetic */ VanillaDynamicMode[] a;

    public static VanillaDynamicMode[] values() {
        return (VanillaDynamicMode[])a.clone();
    }

    public static VanillaDynamicMode valueOf(String string) {
        return Enum.valueOf(VanillaDynamicMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaDynamicMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaDynamicMode[] a(Object[] objectArray) {
        return new VanillaDynamicMode[]{Normal, Vanilla, Dynamic};
    }

    static {
        long l = 0x3234715348B3L ^ 0x2FE81731E215L;
        if (ZkmStringPool.a("r", (long)-6047467061197083663L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new String[5], (long)-5787182679651379019L, (long)l);
        }
        Normal = new VanillaDynamicMode("Normal", 0);
        Vanilla = new VanillaDynamicMode("Vanilla", 1);
        Dynamic = new VanillaDynamicMode("Dynamic", 2);
        a = VanillaDynamicMode.a(new Object[0]);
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

