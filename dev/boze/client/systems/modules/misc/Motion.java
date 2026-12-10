/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.graph.FromZero;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Motion
extends FromZero {
    public static final Motion U;
    private final ToggleOption V;
    private static final long W;
    private static final Map ab;

    public Motion() {
        long l = W ^ 0x1797B29B4773L;
        long l2 = l ^ 0x7BE1A44E4BD2L;
        super("Motion", l2, "Graphs your speed");
        this.V = new ToggleOption("Vertical", true, "Graph y velocity");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Motion motion;
        double d;
        double d2;
        long l;
        long l2;
        block10: {
            block11: {
                l2 = W ^ 0x32620A51BE71L;
                l = l2 ^ 0x2EEBECBDB3ADL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5402221001384847309L, (long)l2);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                d2 = Motion.l.player.getX() - Motion.l.player.xo;
                double d3 = Motion.l.player.getY() - Motion.l.player.yo;
                d = Motion.l.player.getZ() - Motion.l.player.zo;
                
                motion = this;
                if (callSite != null) break block10;
            
                {
                    if (!motion.V.a().booleanValue()) break block11;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = Math.sqrt(d2 * d2 + d3 * d3 + d * d);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5451872251294261102L, (long)l2);
                return;
            }
            motion = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = Math.sqrt(d2 * d2 + d * d);
        ZkmStringPool.a("\u00fd", (Object)motion, (Object)objectArray, (long)-5451872251294261102L, (long)l2);
    }

    static {
        W = 61544305987253L;
        ab = new HashMap(13);
        U = new Motion();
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

