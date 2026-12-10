/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.entity.PositionMoveRotation
 *  net.minecraft.world.entity.Relative
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.PlayerPositionLookS2CPacketAccessor;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;

public class PacketHelper6 {
    private static final Minecraft a;
    private static final long c;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            PositionMoveRotation positionMoveRotation = new PositionMoveRotation(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8984355886043492612L, (long)l).position(), ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8984355886043492612L, (long)l).deltaMovement(), PacketHelper6.a.player.getYRot(), PacketHelper6.a.player.getXRot());
            HashSet hashSet = new HashSet(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-9113140977114018792L, (long)l));
            hashSet.remove(Relative.X_ROT);
            CallSite callSite = ZkmStringPool.a("r", (long)-9084288313703660971L, (long)l);
            hashSet.remove(Relative.Y_ROT);
            ((PlayerPositionLookS2CPacketAccessor)clientboundPlayerPositionPacket).boze$setChange(positionMoveRotation);
            CallSite callSite2 = callSite;
            
            ((PlayerPositionLookS2CPacketAccessor)clientboundPlayerPositionPacket).boze$setRelatives(hashSet);
            if (callSite2 != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-9162666028101569949L, (long)l) == false ? 1 : 0) != 0, (long)-9135638129327438922L, (long)l);
            }
        }
    }

    static {
        c = 99441062048838L;
        long l = c ^ 0x34A2CB47FD90L;
        a = Minecraft.getInstance();
        ZkmStringPool.a("r", (int)0, (long)1065296926580660613L, (long)l);
    }
}

