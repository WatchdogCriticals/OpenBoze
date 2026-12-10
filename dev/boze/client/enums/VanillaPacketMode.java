/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class VanillaPacketMode
extends Enum {
    public static final VanillaPacketMode Vanilla = new VanillaPacketMode("Vanilla", 0);
    public static final VanillaPacketMode Packet = new VanillaPacketMode("Packet", 1);
    private static final VanillaPacketMode[] a = VanillaPacketMode.a(new Object[0]);

    public static VanillaPacketMode[] values() {
        return (VanillaPacketMode[])a.clone();
    }

    public static VanillaPacketMode valueOf(String string) {
        return Enum.valueOf(VanillaPacketMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaPacketMode() {
        void var2_-1;
        void var1_-1;
    }

    private static VanillaPacketMode[] a(Object[] objectArray) {
        return new VanillaPacketMode[]{Vanilla, Packet};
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

