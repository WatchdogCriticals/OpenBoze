/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.LongState21;
import java.util.function.Function;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ObsidianWebsMode
extends Enum {
    public static final ObsidianWebsMode Obsidian;
    public static final ObsidianWebsMode Webs;
    public static final ObsidianWebsMode BlastProof;
    private final String a;
    private final Function b;
    private static final ObsidianWebsMode[] c;

    public static ObsidianWebsMode[] values() {
        return (ObsidianWebsMode[])c.clone();
    }

    public static ObsidianWebsMode valueOf(String string) {
        return Enum.valueOf(ObsidianWebsMode.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private ObsidianWebsMode() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
        this.b = var4_1;
    }

    public Function a(Object[] objectArray) {
        return this.b;
    }

    public String toString() {
        return this.a;
    }

    private static ObsidianWebsMode[] a(Object[] objectArray) {
        return new ObsidianWebsMode[]{Obsidian, Webs, BlastProof};
    }

    static {
        long l = 0x5C2635FD2A37L ^ 0x3539B9919B3FL;
        Obsidian = new ObsidianWebsMode("Obsidian", 0, "Obsidian", LongState21.c);
        Webs = new ObsidianWebsMode("Webs", 1, "Webs", LongState21.b);
        BlastProof = new ObsidianWebsMode("BlastProof", 2, "BlastProof", LongState21.d);
        c = ZkmStringPool.a("r", (Object)new Object[0], (long)-5458509261628953648L, (long)l);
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

