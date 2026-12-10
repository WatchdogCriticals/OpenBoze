/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class FlatTallMode
extends Enum {
    public static final FlatTallMode Flat;
    public static final FlatTallMode Tall;
    public static final FlatTallMode Top;
    public static final FlatTallMode Above;
    public static final FlatTallMode Feet;
    public static final FlatTallMode Head;
    public static final FlatTallMode FlatCover;
    public static final FlatTallMode DoubleTop;
    public static final FlatTallMode DoubleHead;
    private static final FlatTallMode[] a;
    private static final long b;

    public static FlatTallMode[] values() {
        return (FlatTallMode[])a.clone();
    }

    public static FlatTallMode valueOf(String string) {
        return Enum.valueOf(FlatTallMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FlatTallMode() {
        void var2_-1;
        void var1_-1;
    }

    private static FlatTallMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return new FlatTallMode[]{Flat, Tall, Top, Above, Feet, Head, FlatCover, DoubleTop, DoubleHead};
    }

    static {
        b = 51836143926256L;
        long l = b ^ 0x4F0D1B441600L;
        long l2 = l ^ 0x772F2C29D443L;
        Flat = new FlatTallMode("Flat", 0);
        Tall = new FlatTallMode("Tall", 1);
        Top = new FlatTallMode("Top", 2);
        Above = new FlatTallMode("Above", 3);
        Feet = new FlatTallMode("Feet", 4);
        Head = new FlatTallMode("Head", 5);
        FlatCover = new FlatTallMode("FlatCover", 6);
        DoubleTop = new FlatTallMode("DoubleTop", 7);
        DoubleHead = new FlatTallMode("DoubleHead", 8);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = FlatTallMode.a(objectArray);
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

