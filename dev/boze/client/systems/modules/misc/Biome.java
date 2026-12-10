/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.hud.Custom;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;

public class Biome
extends Custom {
    public static final Biome Q;
    private static final long R;
    private static final Map U;

    public Biome() {
        long l = R ^ 0x39F55DC68C5L;
        long l2 = l ^ 0x1FB87929F17FL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Biome", "Shows your current biome", (char)n);
    }

    @Override
    public String d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5975498557984654381L, (long)l);
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/ku.e>";
    }

    private String f(Object[] objectArray) {
        BlockPos blockPos = Biome.l.player.blockPosition();
        Holder holder = Biome.l.level.getBiome(blockPos);
        return (String)holder.unwrap().map(resourceKey -> {
            long l = R ^ 0x2FA677534BCEL;
            long l2 = l ^ 0x27D1FD070B82L;
            Object[] objectArray = new Object[2];
            objectArray[1] = resourceKey.identifier().getPath();
            objectArray[0] = l2;
            return ZkmStringPool.a("r", (Object)objectArray, (long)-57396403340900641L, (long)l);
        }, biome -> "Unknown");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] var0) {
        block14: {
            var1_1 = (Long)var0[0];
            var3_2 = (String)var0[1];
            var1_1 = Biome.R ^ var1_1;
            var5_3 = new StringBuilder();
            var6_4 = true;
            var4_5 = ZkmStringPool.a("r", (long)5028348571643928525L, (long)var1_1);
            var7_6 = 0;
            while (var7_6 < var3_2.length()) {
                block16: {
                    block17: {
                        block15: {
                            v0 = var3_2;
                            if (var4_5 == null) break block14;
                            var8_7 = v0.charAt(var7_6);
                            
                            if (var1_1 <= 0L) break block15;
                            v1 = var8_7;
                        
                            {
                                if (v1 != '\u0000') ** GOTO lbl-1000
                            }
                            var5_3.append('\u0000');
                            var6_4 = true;
                        }
                        
                        v4 = var4_5;
                        if (var1_1 <= 0L) break block16;
                        if (v4 != null) break block17;
                    
lbl-1000:
                        // 2 sources

                        {
                            var5_3.append(var6_4 != false ? Character.toUpperCase(var8_7) : var8_7);
                        }
                        var6_4 = false;
                    }
                    ++var7_6;
                    v4 = var4_5;
                }
                if (v4 != null) continue;
            }
            v0 = var5_3.toString();
        }
        return v0;
    }

    static {
        R = 32374717067635L;
        U = new HashMap(13);
        Q = new Biome();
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

