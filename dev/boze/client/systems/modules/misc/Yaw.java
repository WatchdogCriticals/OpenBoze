/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.hud.Custom;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class Yaw
extends Custom {
    public static final Yaw Q;
    private final DecimalFormat R;
    private static final long S;
    private static final Map W;

    public Yaw() {
        long l = S ^ 0x164C16FB0DDEL;
        long l2 = l ^ 0x1CC820C33032L;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Yaw", "Shows your current yaw", (char)n);
        this.R = new DecimalFormat("#.#");
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kH.d>";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String e(Object[] var1_1) {
        block11: {
            block12: {
                block13: {
                    block10: {
                        var2_2 = (Long)var1_1[0];
                        var5_3 = Yaw.l.player.getYRot() % 360.0f;
                        var4_4 = ZkmStringPool.a("r", (long)7837117928830858950L, (long)var2_2);
                        
                        cfr_temp_0 = var5_3 - 180.0f;
                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        if (var2_2 < 0L || var4_4 == null) break block10;
                        if (v0 > 0) {
                        }
                        ** GOTO lbl-1000
                    
                        var5_3 -= 360.0f;
                        
                        v2 = var4_4;
                        if (var2_2 < 0L) break block11;
                        if (v2 != null) break block12;
                    
lbl-1000:
                        // 2 sources

                        {
                            v5 = var5_3;
                            if (var2_2 < 0L) break block13;
                            cfr_temp_1 = v5 - -180.0f;
                            v0 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                        }
                    }
                    
                    if (v0 >= 0) break block12;
                    v6 = var5_3;
                    v7 = 360.0f;
                
                    v5 = v6 + v7;
                }
                var5_3 = v5;
            }
            v2 = this.R.format(var5_3);
        }
        return v2;
    }

    static {
        S = 12999948440869L;
        W = new HashMap(13);
        Q = new Yaw();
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

