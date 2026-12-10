/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.systems.modules.hud.Custom;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class Pitch
extends Custom {
    public static final Pitch Q;
    private final DecimalFormat R;
    private static final long S;
    private static final Map W;

    public Pitch() {
        long l = S ^ 0x2E2EDDCA4108L;
        long l2 = l ^ 0x1F1A3E70F831L;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Pitch", "Shows your current pitch", (char)n);
        this.R = new DecimalFormat("#.#");
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kC.d>";
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.R.format(Pitch.l.player.getXRot());
    }

    static {
        S = 53197948162544L;
        W = new HashMap(13);
        Q = new Pitch();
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

