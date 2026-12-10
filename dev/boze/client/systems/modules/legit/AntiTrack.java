/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.systems.modules.Module;
import java.util.HashMap;
import java.util.Map;

public class AntiTrack
extends Module {
    public static final AntiTrack x;
    private static final long y;
    private static final Map B;

    private AntiTrack() {
        long l = y ^ 0x5E4F099BF55L;
        long l2 = l ^ 0x35CCC9FBF5E4L;
        super("AntiTrack", "Prevents servers from tracking you across accounts/IPs\nBy using a new cache directory for each account\nThis makes it harder for servers to track you across different accounts/IPs\n", HudGraphMode.Legit, l2);
    }

    static {
        y = 79093632174973L;
        B = new HashMap(13);
        x = new AntiTrack();
    }

    private static String b(byte[] byArray) {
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

