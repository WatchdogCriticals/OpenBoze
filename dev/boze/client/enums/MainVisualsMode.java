/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class MainVisualsMode
extends Enum {
    public static final MainVisualsMode Main;
    public static final MainVisualsMode Visuals;
    public static final MainVisualsMode Client;
    private static final /* synthetic */ MainVisualsMode[] a;

    public static MainVisualsMode[] values() {
        return (MainVisualsMode[])a.clone();
    }

    public static MainVisualsMode valueOf(String string) {
        return Enum.valueOf(MainVisualsMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MainVisualsMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ MainVisualsMode[] a(Object[] objectArray) {
        return new MainVisualsMode[]{Main, Visuals, Client};
    }

    static {
        long l = 0x2312FE3B863AL ^ 0x7C6892CE070BL;
        Main = new MainVisualsMode("Main", 0);
        Visuals = new MainVisualsMode("Visuals", 1);
        Client = new MainVisualsMode("Client", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)-8911486958228044834L, (long)l);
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

