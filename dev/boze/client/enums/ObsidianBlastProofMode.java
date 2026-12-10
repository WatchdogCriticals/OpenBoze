/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

public final class ObsidianBlastProofMode
extends Enum {
    public static final ObsidianBlastProofMode Obsidian = new ObsidianBlastProofMode("Obsidian", 0);
    public static final ObsidianBlastProofMode BlastProof = new ObsidianBlastProofMode("BlastProof", 1);
    public static final ObsidianBlastProofMode Custom = new ObsidianBlastProofMode("Custom", 2);
    private static final ObsidianBlastProofMode[] a = ObsidianBlastProofMode.a(new Object[0]);

    public static ObsidianBlastProofMode[] values() {
        return (ObsidianBlastProofMode[])a.clone();
    }

    public static ObsidianBlastProofMode valueOf(String string) {
        return Enum.valueOf(ObsidianBlastProofMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ObsidianBlastProofMode() {
        void var2_-1;
        void var1_-1;
    }

    private static ObsidianBlastProofMode[] a(Object[] objectArray) {
        return new ObsidianBlastProofMode[]{Obsidian, BlastProof, Custom};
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

