/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.render;

import dev.boze.api.internal.Instances;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public final class ColorMaker {
    private static final long a = 134306447781798L;
    private static final Map d = new HashMap(13);

    private ColorMaker() {
    }

    public static ClientColor get(String string) {
        return Instances.getColors().getColor(string);
    }

    public static ClientColor staticColor(String string, int n, int n2, int n3) {
        return Instances.getColors().staticColor(string, n, n2, n3);
    }

    public static ClientColor staticColor(String string, int n) {
        return ColorMaker.staticColor(string, n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF);
    }

    public static ClientColor staticColor(int n, int n2, int n3) {
        return Instances.getColors().staticColor("_default", n, n2, n3);
    }

    public static ClientColor staticColor(int n) {
        return Instances.getColors().staticColor("_default", n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF);
    }

    public static ClientColor changingColor(String string, boolean bl, boolean bl2, float f, int[] nArray) {
        return Instances.getColors().changingColor(string, bl, bl2, f, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor changingColor(String string, boolean bl, float f, int[] nArray) {
        return ColorMaker.changingColor(string, bl, false, f, nArray);
    }

    public static ClientColor changingColor(String string, int[] nArray) {
        return ColorMaker.changingColor(string, false, false, 0.2f, nArray);
    }

    public static ClientColor changingColor(boolean bl, boolean bl2, float f, int[] nArray) {
        return Instances.getColors().changingColor("_default", bl, bl2, f, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor changingColor(boolean bl, float f, int[] nArray) {
        return ColorMaker.changingColor(bl, false, f, nArray);
    }

    public static ClientColor changingColor(int[] nArray) {
        return ColorMaker.changingColor(false, false, 0.2f, nArray);
    }

    public static ClientColor gradientColor(String string, boolean bl, boolean bl2, float f, float f2, float f3, int[] nArray) {
        return Instances.getColors().gradientColor(string, bl, bl2, f, f2, f3, ColorMaker.toPackedArray(nArray));
    }

    public static ClientColor gradientColor(String string, boolean bl, float f, float f2, float f3, int[] nArray) {
        return ColorMaker.gradientColor(string, bl, false, f, f2, f3, nArray);
    }

    public static ClientColor gradientColor(String string, int[] nArray) {
        return ColorMaker.gradientColor(string, false, false, 0.0f, 1.0f, 0.0f, nArray);
    }

    public static ClientColor register(String string, ClientColor clientColor) {
        return Instances.getColors().registerColor(string, clientColor);
    }

    public static int pack(int n, int n2, int n3) {
        return (n & 0xFF) << 16 | (n2 & 0xFF) << 8 | n3 & 0xFF;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int[] toPackedArray(int[] nArray) {
        block13: {
            long l;
            block12: {
                int n;
                l = a ^ 0x10666622AE3L;
                CallSite callSite = ZkmStringPool.a("r", (long)4835537662233570877L, (long)l);
                try {
                    if (nArray == null) throw new IllegalArgumentException("At least one color must be provided");
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4685197680255644516L, (long)l);
                }
                try {
                    n = nArray.length;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4685197680255644516L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)4685197680255644516L, (long)l);
                    }
                }
                if (n != 0) break block12;
                throw new IllegalArgumentException("At least one color must be provided");
            }
            try {
                if (nArray.length % 3 != 0) break block13;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4685197680255644516L, (long)l);
            }
            int[] nArray2 = new int[nArray.length / 3];
            int n = 0;
            int n2 = 0;
            while (n < nArray.length) {
                try {
                    nArray2[n2] = ColorMaker.pack(nArray[n], nArray[n + 1], nArray[n + 2]);
                    n += 3;
                    ++n2;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4685197680255644516L, (long)l);
                }
            }
            return nArray2;
        }
        int[] nArray3 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray3, 0, nArray.length);
        return nArray3;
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

