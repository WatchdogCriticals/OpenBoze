/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;

public class PortalGodMode
extends Module {
    public static final PortalGodMode x;
    private ServerboundAcceptTeleportationPacket y;
    private static final long z;
    private static final Map C;

    public PortalGodMode() {
        long l = z ^ 0x682F81EFF6D3L;
        long l2 = l ^ 0x5B8CE3B00AFAL;
        super("PortalGodMode", "Makes you invincible after going through a portal", HudGraphMode.Misc, l2);
        this.y = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        ClientPacketListener clientPacketListener;
        block6: {
            long l = z ^ 0x30E515943C65L;
            CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l);
            
            if (this.y == null) return;
        
            {
                clientPacketListener = PortalGodMode.l.getConnection();
                if (callSite == null) break block6;
            }
            if (clientPacketListener == null) {
                return;
            }
            clientPacketListener = PortalGodMode.l.getConnection();
        }
        clientPacketListener.send((Packet)this.y);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        block6: {
            ModuleState11 moduleState112;
            block5: {
                long l = z ^ 0x6902FF8C1C40L;
                CallSite callSite = ZkmStringPool.a("r", (long)2780077761276568763L, (long)l);
                
                moduleState112 = moduleState11;
                if (callSite == null) break block5;
            
                {
                    if (!(moduleState112.c instanceof ServerboundAcceptTeleportationPacket)) break block6;
                }
                moduleState112 = moduleState11;
            }
            moduleState112.b(new Object[]{true});
            this.y = (ServerboundAcceptTeleportationPacket)moduleState11.c;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        Packet packet;
        long l;
        long l2;
        long l3;
        block7: {
            long l4 = l3 = z ^ 0x12781C00DB3DL;
            l2 = l4 ^ 0xA512C6A2AC0L;
            l = l4 ^ 0x4D59CC4C9775L;
            Packet packet2 = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-2168014259754720314L, (long)l3);
            
            packet = packet2;
            if (callSite == null) break block7;
        
            {
                if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
            }
            packet = packet2;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) return;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = clientboundPlayerPositionPacket;
        PacketHelper6.a(objectArray2);
        return;
    
    }

    static {
        z = 75197107682789L;
        C = new HashMap(13);
        x = new PortalGodMode();
    }

    private static String b(byte[] byArray) {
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

