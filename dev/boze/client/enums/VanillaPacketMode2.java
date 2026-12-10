/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class VanillaPacketMode2
extends Enum {
    public static final VanillaPacketMode2 Vanilla = new VanillaPacketMode2("Vanilla", 0);
    public static final VanillaPacketMode2 Packet = new VanillaPacketMode2("Packet", 1);
    private static final /* synthetic */ VanillaPacketMode2[] a;

    public static VanillaPacketMode2[] values() {
        return (VanillaPacketMode2[])a.clone();
    }

    public static VanillaPacketMode2 valueOf(String string) {
        return Enum.valueOf(VanillaPacketMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaPacketMode2() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaPacketMode2[] a(Object[] objectArray) {
        return new VanillaPacketMode2[]{Vanilla, Packet};
    }

    static {
        a = VanillaPacketMode2.a(new Object[0]);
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

