/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class CrawlAnyMode
extends Enum {
    public static final CrawlAnyMode Off;
    public static final CrawlAnyMode Crawl;
    public static final CrawlAnyMode Any;
    public static final CrawlAnyMode Protocol;
    private static final CrawlAnyMode[] a;

    public static CrawlAnyMode[] values() {
        return (CrawlAnyMode[])a.clone();
    }

    public static CrawlAnyMode valueOf(String string) {
        return Enum.valueOf(CrawlAnyMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CrawlAnyMode() {
        void var2_-1;
        void var1_-1;
    }

    private static CrawlAnyMode[] a(Object[] objectArray) {
        return new CrawlAnyMode[]{Off, Crawl, Any, Protocol};
    }

    static {
        long l = 0x4023F8E035CBL ^ 0x1ABB1A082072L;
        Off = new CrawlAnyMode("Off", 0);
        Crawl = new CrawlAnyMode("Crawl", 1);
        Any = new CrawlAnyMode("Any", 2);
        Protocol = new CrawlAnyMode("Protocol", 3);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)1374753324916338494L, (long)l);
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

