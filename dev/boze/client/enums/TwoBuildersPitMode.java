/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.BlockPos;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TwoBuildersPitMode
extends Enum
implements MinecraftAccessor {
    public static final TwoBuildersPitMode TwoBuilders;
    public static final TwoBuildersPitMode Pit;
    public static final TwoBuildersPitMode Generic;
    private static final TwoBuildersPitMode[] a;
    private static final long c;
    private static final Map f;

    public static TwoBuildersPitMode[] values() {
        return (TwoBuildersPitMode[])a.clone();
    }

    public static TwoBuildersPitMode valueOf(String string) {
        return Enum.valueOf(TwoBuildersPitMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TwoBuildersPitMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block8: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = TwoBuildersPitMode.c ^ var1_1) ^ 52572363367182L;
            v0 = new Object[1];
            v0[0] = var3_2;
            var6_3 = TwoBuildersPitMode.a(v0);
            var5_4 = ZkmStringPool.a("r", (long)-2377444214192234914L, (long)var1_1);
            
            v1 = var6_3 == TwoBuildersPitMode.TwoBuilders;
        
            
            v3 = var5_4;
            if (var1_1 >= 0L) {
                if (v3 == false) break block8;
            }
            ** GOTO lbl26
        
            {
                v3 = ZkmStringPool.a("r", (long)-2587069850097668436L, (long)var1_1);
lbl26:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v3 == false), (long)-2451933054922006663L, (long)var1_1);
            }
        }
        return v1;
    }

    public static boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x40D9B08EB2CAL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = TwoBuildersPitMode.a(objectArray2) == Pit;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l;
        block32: {
            Minecraft minecraft;
            Minecraft minecraft2;
            Minecraft minecraft3;
            l = (Long)objectArray[0];
            long l2 = (l = c ^ l) ^ 0x21EE2E4BFBE4L;
            CallSite callSite = ZkmStringPool.a("r", (long)570709391670724276L, (long)l);
            
            minecraft3 = TwoBuildersPitMode.l;
        
            {
                if (minecraft3.player == null) return false;
            }
            
            
            if (TwoBuildersPitMode.l.level == null) return false;
        
            minecraft2 = TwoBuildersPitMode.l;
        
            
            if (minecraft2.getConnection() == null) {
                return false;
            }
        
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (TwoBuildersPitMode.a(objectArray2) != TwoBuilders) {
                return false;
            }
        
            
            minecraft = TwoBuildersPitMode.l;
        
            {
                if (minecraft.player.isSpectator()) break block32;
                return false;
            }
        }
        for (PlayerInfo playerInfo : TwoBuildersPitMode.l.getConnection().getListedOnlinePlayers()) {
            
            if (playerInfo.getProfile().id().equals(TwoBuildersPitMode.l.player.getUUID())) continue;
            return false;
        
        }
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int n = TwoBuildersPitMode.l.player.getBlockX();
        int n2 = TwoBuildersPitMode.l.player.getBlockZ();
        int n3 = TwoBuildersPitMode.l.level.getMinY() + TwoBuildersPitMode.l.level.getHeight();
        int n4 = TwoBuildersPitMode.l.level.getMinY();
        while (n4 < n3) {
            block33: {
                
                mutableBlockPos.set(n, n4, n2);
            
                {
                    if (TwoBuildersPitMode.l.level.getBlockState((BlockPos)mutableBlockPos).isAir()) break block33;
                    return false;
                }
            }
            ++n4;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static TwoBuildersPitMode a(Object[] objectArray) {
        boolean bl;
        long l;
        block14: {
            block15: {
                ServerData serverData;
                CallSite callSite;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        l = c ^ l;
                        callSite = ZkmStringPool.a("r", (long)9111934062722529403L, (long)l);
                        
                        serverData = TwoBuildersPitMode.l.getCurrentServer();
                        if (callSite == false) break block12;
                    
                        if (serverData != null) break block13;
                        return Generic;
                    }
                    serverData = TwoBuildersPitMode.l.getCurrentServer();
                }
                
                bl = serverData.ip.contains("2b2t");
                if (callSite == false) break block14;
            
                if (!bl) break block15;
                return TwoBuilders;
            }
            bl = TwoBuildersPitMode.l.getCurrentServer().ip.contains("crystalpvp");
        }
        
        if (!bl) return Generic;
        return Pit;
    
    }

    private static TwoBuildersPitMode[] a(Object[] objectArray) {
        return new TwoBuildersPitMode[]{TwoBuilders, Pit, Generic};
    }

    static {
        c = 78750497866522L;
        long l = c ^ 0x32ED27D7D722L;
        f = new HashMap(13);
        ZkmStringPool.a("r", (int)31, (long)5968167558101219988L, (long)l);
        TwoBuilders = new TwoBuildersPitMode("TwoBuilders", 0);
        Pit = new TwoBuildersPitMode("Pit", 1);
        Generic = new TwoBuildersPitMode("Generic", 2);
        a = TwoBuildersPitMode.a(new Object[0]);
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

