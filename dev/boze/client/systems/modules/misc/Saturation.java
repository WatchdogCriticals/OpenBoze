/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.hud.Custom;
import java.util.HashMap;
import java.util.Map;

public class Saturation
extends Custom {
    public static final Saturation Q;
    private final ToggleOption R;
    private static final long S;
    private static final Map W;

    public Saturation() {
        long l = S ^ 0x5C988891BC16L;
        long l2 = l ^ 0x7D602768F8CEL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Saturation", "Shows your current saturation level\n", (char)n);
        this.R = new ToggleOption("ShowPrefix", false, "Show prefix (Saturation)");
    }

    @Override
    public String d(Object[] objectArray) {
        String string;
        block4: {
            block3: {
                long l = (Long)objectArray[0];
                
                int n = this.R.a().booleanValue();
                if (l > 0L) {
                    if (n == 0) break block3;
                    n = 8287;
                }
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kF.d>";
                break block4;
            
            }
            string = "";
        }
        return string;
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kF.e>", Float.valueOf(Saturation.l.player.getFoodData().getSaturationLevel()));
    }

    static {
        S = 35933047909393L;
        W = new HashMap(13);
        Q = new Saturation();
    }

    private static String d(byte[] byArray) {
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

