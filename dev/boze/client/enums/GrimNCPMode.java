/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent65;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.utils.PacketHelper4;
import dev.boze.client.utils.PacketHelper9;
import java.lang.invoke.CallSite;

public final class GrimNCPMode
extends Enum {
    public static final GrimNCPMode Grim;
    public static final GrimNCPMode NCP;
    private ClientComponent65 a;
    private static final /* synthetic */ GrimNCPMode[] b;
    private static final long c;

    public static GrimNCPMode[] values() {
        return (GrimNCPMode[])b.clone();
    }

    public static GrimNCPMode valueOf(String string) {
        return Enum.valueOf(GrimNCPMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GrimNCPMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent65 a(Object[] objectArray) {
        ClientComponent65 clientComponent65;
        block11: {
            block12: {
                long l = (Long)objectArray[0];
                BoatFly boatFly = (BoatFly)objectArray[1];
                long l2 = (l = c ^ l) ^ 0xBA9D65DD50BL;
                CallSite callSite = ZkmStringPool.a("r", (long)1364363727546362553L, (long)l);
                
                clientComponent65 = this.a;
                if (callSite != false) break block11;
            
                {
                    if (clientComponent65 != null) break block12;
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new PacketHelper9(boatFly, l2);
                    case 1 -> new PacketHelper4(boatFly);
                };
            }
            clientComponent65 = this.a;
        }
        return clientComponent65;
    }

    private static /* synthetic */ GrimNCPMode[] a(Object[] objectArray) {
        return new GrimNCPMode[]{Grim, NCP};
    }

    static {
        c = 29475544516659L;
        long l = c ^ 0x11B5EA1BF1C5L;
        Grim = new GrimNCPMode("Grim", 0);
        NCP = new GrimNCPMode("NCP", 1);
        b = ZkmStringPool.a("r", (Object)new Object[0], (long)-4881391783709704949L, (long)l);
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

