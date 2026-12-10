/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class ExcludeMode
extends Enum {
    public static final ExcludeMode Normal;
    public static final ExcludeMode Exclude;
    public static final ExcludeMode Only;
    private static final ExcludeMode[] a;

    public static ExcludeMode[] values() {
        return (ExcludeMode[])a.clone();
    }

    public static ExcludeMode valueOf(String string) {
        return Enum.valueOf(ExcludeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ExcludeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ExcludeMode[] a(Object[] objectArray) {
        return new ExcludeMode[]{Normal, Exclude, Only};
    }

    static {
        long l = 0x6ABEBE0F8E95L ^ 0x5D222EBE8CB0L;
        Normal = new ExcludeMode("Normal", 0);
        Exclude = new ExcludeMode("Exclude", 1);
        Only = new ExcludeMode("Only", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)364472378631846610L, (long)l);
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

