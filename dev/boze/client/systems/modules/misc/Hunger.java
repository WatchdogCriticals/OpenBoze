/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.hud.Custom;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class Hunger
extends Custom {
    public static final Hunger Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private static final long T;
    private static final Map ab;

    public Hunger() {
        long l = T ^ 0x7DCF7DB1E6CAL;
        long l2 = l ^ 0x6839883542CEL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Hunger", "Shows your current hunger level\n", (char)n);
        this.R = new ToggleOption("ShowPrefix", false, "Show prefix (Hunger)");
        this.S = new ToggleOption("SatWhenFull", false, "Show saturation when hunger is full");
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
                    n = 4043;
                }
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.d>";
                break block4;
            
            }
            string = "";
        }
        return string;
    }

    @Override
    public String e(Object[] objectArray) {
        float f;
        block8: {
            boolean bl;
            block7: {
                boolean bl2;
                CallSite callSite;
                long l;
                block5: {
                    block6: {
                        l = (Long)objectArray[0];
                        f = Hunger.l.player.getFoodData().getFoodLevel();
                        callSite = ZkmStringPool.a("r", (long)7837117928830858950L, (long)l);
                        
                        bl2 = Hunger.l.player.getFoodData().needsFood();
                        if (callSite == null) break block5;
                        if (bl2) break block6;
                    
                        bl2 = true;
                        break block5;
                    }
                    bl2 = false;
                }
                boolean bl3 = bl2;
                
                bl = this.S.a();
                if (callSite == null) break block7;
                if (!bl) break block8;
            
                bl = bl3;
            }
            if (bl) {
                float f2 = f + Hunger.l.player.getFoodData().getSaturationLevel();
                return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.e>", Float.valueOf(f2));
            }
        }
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.e>", Float.valueOf(f));
    }

    static {
        T = 22677611056333L;
        ab = new HashMap(13);
        Q = new Hunger();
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

