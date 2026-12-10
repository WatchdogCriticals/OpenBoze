/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.utils.access.ClientAccessor25;

public final class NCPGrimMode2
extends Enum {
    public static final NCPGrimMode2 NCP = new NCPGrimMode2("NCP", 0, (ClientAccessor25)ClientComponent89.a, NCPGrimMode4.NCP, SequentialVanillaMode.Sequential);
    public static final NCPGrimMode2 Grim = new NCPGrimMode2("Grim", 1, (ClientAccessor25)ClientComponent96.a, NCPGrimMode4.Grim, SequentialVanillaMode.Sequential);
    public static final NCPGrimMode2 Ghost = new NCPGrimMode2("Ghost", 2, (ClientAccessor25)ClientComponent95.a, NCPGrimMode4.Grim, SequentialVanillaMode.Vanilla);
    public final ClientAccessor25 ac;
    public final NCPGrimMode4 interactMode;
    public final SequentialVanillaMode type;
    private static final NCPGrimMode2[] a = NCPGrimMode2.a(new Object[0]);

    public static NCPGrimMode2[] values() {
        return (NCPGrimMode2[])a.clone();
    }

    public static NCPGrimMode2 valueOf(String string) {
        return Enum.valueOf(NCPGrimMode2.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NCPGrimMode2(SequentialVanillaMode sequentialVanillaMode) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.ac = sequentialVanillaMode;
        this.interactMode = var4_2;
        this.type = var5_3;
    }

    private static NCPGrimMode2[] a(Object[] objectArray) {
        return new NCPGrimMode2[]{NCP, Grim, Ghost};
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

