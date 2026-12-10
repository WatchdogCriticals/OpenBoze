/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.GameType
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent88
implements MinecraftAccessor {
    private static final AtomicInteger a;
    private static final long b;

    public static int a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-3944244069957522204L, (long)l);
        block0: while (true) {
            int n2;
            n = n2 = a.getAndDecrement();
            do {
                if (n == 0) continue block0;
                n = n2;
            } while (callSite == null);
            break;
        }
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float a(Object[] objectArray) {
        LivingEntity livingEntity;
        LivingEntity livingEntity2;
        block5: {
            livingEntity2 = (LivingEntity)objectArray[0];
            long l = (Long)objectArray[1];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1972264448516128506L, (long)l);
            
            livingEntity = livingEntity2;
            if (callSite == null) return livingEntity.getHealth() + livingEntity2.getAbsorptionAmount();
        
            if (livingEntity != null) break block5;
            return 0.0f;
        }
        livingEntity = livingEntity2;
        return livingEntity.getHealth() + livingEntity2.getAbsorptionAmount();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int b(Object[] objectArray) {
        PlayerInfo playerInfo;
        PlayerInfo playerInfo2;
        block12: {
            ClientPacketListener clientPacketListener;
            CallSite callSite;
            long l;
            Player player;
            block10: {
                block11: {
                    player = (Player)objectArray[0];
                    l = (Long)objectArray[1];
                    l = b ^ l;
                    callSite = ZkmStringPool.a("r", (long)747347260668014584L, (long)l);
                    
                    clientPacketListener = ClientComponent88.l.getConnection();
                    if (callSite == null) break block10;
                
                    if (clientPacketListener != null) break block11;
                    return 0;
                }
                clientPacketListener = ClientComponent88.l.getConnection();
            }
            playerInfo2 = clientPacketListener.getPlayerInfo(player.getUUID());
            
            playerInfo = playerInfo2;
            if (callSite == null) return playerInfo.getLatency();
        
            if (playerInfo != null) break block12;
            return 0;
        }
        playerInfo = playerInfo2;
        return playerInfo.getLatency();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static GameType a(Object[] objectArray) {
        PlayerInfo playerInfo;
        PlayerInfo playerInfo2;
        block8: {
            Player player = (Player)objectArray[0];
            long l = (Long)objectArray[1];
            l = b ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2754362028791972766L, (long)l);
            
            if (player == null) {
                return null;
            }
        
            playerInfo2 = ClientComponent88.l.getConnection().getPlayerInfo(player.getUUID());
            
            playerInfo = playerInfo2;
            if (callSite == null) return playerInfo.getGameMode();
        
            if (playerInfo != null) break block8;
            return null;
        }
        playerInfo = playerInfo2;
        return playerInfo.getGameMode();
    }

    static {
        b = 107921018010433L;
        a = new AtomicInteger(-1);
    }
}

