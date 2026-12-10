/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ServerData
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent136;
import dev.boze.client.gui.components.ClientComponent137;
import dev.boze.client.utils.access.ClientAccessor28;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ServerData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class HypixelGenericMode
extends Enum
implements MinecraftAccessor {
    public static final HypixelGenericMode Hypixel;
    public static final HypixelGenericMode Generic;
    private ClientAccessor28 a;
    private static final /* synthetic */ HypixelGenericMode[] b;
    private static final long d;
    private static final Map g;

    public static HypixelGenericMode[] values() {
        return (HypixelGenericMode[])b.clone();
    }

    public static HypixelGenericMode valueOf(String string) {
        return Enum.valueOf(HypixelGenericMode.class, string);
    }

    public ClientAccessor28 a(Object[] objectArray) {
        return this.a;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HypixelGenericMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static HypixelGenericMode a(Object[] objectArray) {
        ServerData serverData;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4056843851209272598L, (long)l);
                
                serverData = HypixelGenericMode.l.getCurrentServer();
                if (callSite != false) break block7;
            
                if (serverData != null) break block8;
                return Generic;
            }
            serverData = HypixelGenericMode.l.getCurrentServer();
        }
        
        if (!serverData.ip.contains("hypixel")) return Generic;
        return Hypixel;
    
    }

    private static HypixelGenericMode[] a(Object[] objectArray) {
        return new HypixelGenericMode[]{Hypixel, Generic};
    }

    static {
        d = 6337786204660L;
        long l = d ^ 0x5D61BF38F999L;
        g = new HashMap(13);
        ZkmStringPool.a("r", (boolean)true, (long)3196537353310750965L, (long)l);
        Hypixel = new HypixelGenericMode("Hypixel", 0, (ClientAccessor28)new ClientComponent137());
        Generic = new HypixelGenericMode("Generic", 1, (ClientAccessor28)new ClientComponent136());
        b = HypixelGenericMode.a(new Object[0]);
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

