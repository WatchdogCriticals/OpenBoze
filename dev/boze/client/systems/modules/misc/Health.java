/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.graph.FromZero;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Health
extends FromZero {
    public static final Health U;
    private static final long V;
    private static final Map Y;

    public Health() {
        long l;
        long l2 = l = V ^ 0x76601D4245E3L;
        long l3 = l2 ^ 0x4772F159ABB5L;
        long l4 = l2 ^ 0x189B385C19E6L;
        super("Health", l4, "Graphs your health");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l3;
        this.K.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2;
        block5: {
            l2 = V ^ 0x3C7BAF1430CAL;
            l = l2 ^ 0x227F7A336DB2L;
            CallSite callSite = ZkmStringPool.a("r", (long)7717049952299632172L, (long)l2);
            
            if (callSite != null) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)(Health.l.player.getHealth() + Health.l.player.getAbsorptionAmount());
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7658375040576339597L, (long)l2);
    }

    static {
        V = 58773770362385L;
        Y = new HashMap(13);
        U = new Health();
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

