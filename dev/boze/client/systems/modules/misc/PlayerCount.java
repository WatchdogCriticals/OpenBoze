/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientPacketListener
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.hud.Custom;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientPacketListener;

public class PlayerCount
extends Custom {
    public static final PlayerCount Q;
    private static final long R;
    private static final Map U;

    public PlayerCount() {
        long l = R ^ 0x17D082B14DF1L;
        long l2 = l ^ 0x486992548720L;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "PlayerCount", "Shows the number of players on the server", (char)n);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String d(Object[] objectArray) {
        ClientPacketListener clientPacketListener;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)-5946967145411037315L, (long)l);
            
            clientPacketListener = PlayerCount.l.getConnection();
            if (callSite == null) return String.valueOf(clientPacketListener.getOnlinePlayers().size());
        
            if (clientPacketListener != null) break block5;
            return "1";
        }
        clientPacketListener = l.getConnection();
        return String.valueOf(clientPacketListener.getOnlinePlayers().size());
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kD.e>";
    }

    static {
        R = 104384609575448L;
        U = new HashMap(13);
        Q = new PlayerCount();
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

