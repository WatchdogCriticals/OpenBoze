/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class WindPearlMode
extends Enum {
    public static final WindPearlMode Wind;
    public static final WindPearlMode Pearl;
    private static final WindPearlMode[] a;
    private static String b;

    public static WindPearlMode[] values() {
        return (WindPearlMode[])a.clone();
    }

    public static WindPearlMode valueOf(String string) {
        return Enum.valueOf(WindPearlMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WindPearlMode() {
        void var2_-1;
        void var1_-1;
    }

    private static WindPearlMode[] a(Object[] objectArray) {
        return new WindPearlMode[]{Wind, Pearl};
    }

    static {
        long l = 0x256C971050A4L ^ 0x49AFC450B319L;
        if (ZkmStringPool.a("r", (long)-1924199004204077980L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)"t9GaNc", (long)-2006594752913380854L, (long)l);
        }
        Wind = new WindPearlMode("Wind", 0);
        Pearl = new WindPearlMode("Pearl", 1);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-1950873344607438656L, (long)l);
    }

    public static void b(String string) {
        b = string;
    }

    public static String b() {
        return b;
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

