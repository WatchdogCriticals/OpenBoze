/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundLoginPacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ServerClientMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.systems.modules.hud.Custom;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;

public class OnlineTime
extends Custom {
    public static final OnlineTime Q;
    private final ModeOption R;
    private static final long S;
    private long T;
    private static final long U;
    private static final Map cb;

    public OnlineTime() {
        long l = U ^ 0x4EBD30262427L;
        long l2 = l ^ 0x72C24CB1572FL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "OnlineTime", "Shows how long you've been online", (char)n);
        this.R = new ModeOption("Mode", ServerClientMode.Server, "What to track\n - Server: Time since joining the current server\n - Client: Time since opening Minecraft\n");
        this.T = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            block5: {
                OnlineTime onlineTime;
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)-409139694471651241L, (long)l);
                
                onlineTime = this;
                if (callSite == null) break block5;
            
                {
                    if (onlineTime.T != 0L) break block6;
                }
                onlineTime = this;
            }
            onlineTime.T = System.currentTimeMillis();
        }
    }

    @EventHandler
    public void a(ModuleState10 moduleState10) {
        long l = U ^ 0x4FBFCD78BBB2L;
        
        if (moduleState10.c instanceof ClientboundLoginPacket) {
            this.T = System.currentTimeMillis();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        block7: {
            block6: {
                OnlineTime onlineTime;
                block5: {
                    l4 = (Long)objectArray[0];
                    l3 = l4 ^ 0x77724D376F8EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5946967145411037315L, (long)l4);
                    
                    l2 = System.currentTimeMillis();
                    onlineTime = this;
                    if (callSite == null) break block5;
                
                    {
                        if (onlineTime.R.a() != ServerClientMode.Server) break block6;
                    }
                    onlineTime = this;
                }
                l = onlineTime.T;
                break block7;
            }
            l = S;
        }
        long l5 = l2 - l;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = l5;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)-5856387747696657325L, (long)l4);
    }

    @Override
    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.e>";
    }

    private static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = U ^ l2;
        long l3 = l / 0L;
        long l4 = l3 / 0L;
        long l5 = l3 % 0L / 0L;
        long l6 = l3 % 0L;
        
        if (l4 > 0L) {
            return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.a>", l4, l5, l6);
        }
    
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kB.a>", l5, l6);
    }

    static {
        U = 67248515472321L;
        cb = new HashMap(13);
        Q = new OnlineTime();
        S = System.currentTimeMillis();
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

