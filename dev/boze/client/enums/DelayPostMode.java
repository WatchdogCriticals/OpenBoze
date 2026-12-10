/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class DelayPostMode
extends Enum {
    public static final DelayPostMode Off;
    public static final DelayPostMode On;
    public static final DelayPostMode Delay;
    public static final DelayPostMode Post;
    private static final DelayPostMode[] a;

    public static DelayPostMode[] values() {
        return (DelayPostMode[])a.clone();
    }

    public static DelayPostMode valueOf(String string) {
        return Enum.valueOf(DelayPostMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DelayPostMode() {
        void var2_-1;
        void var1_-1;
    }

    private static DelayPostMode[] a(Object[] objectArray) {
        return new DelayPostMode[]{Off, On, Delay, Post};
    }

    static {
        long l = 0x3344FFCC0632L ^ 0x41BF61424F13L;
        Off = new DelayPostMode("Off", 0);
        On = new DelayPostMode("On", 1);
        Delay = new DelayPostMode("Delay", 2);
        Post = new DelayPostMode("Post", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5541669039599809254L, (long)l);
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

