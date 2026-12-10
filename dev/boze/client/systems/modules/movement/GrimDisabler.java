/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class GrimDisabler
extends Module {
    public static final GrimDisabler x;
    private static final long y;
    private static final Map B;

    private GrimDisabler() {
        long l = y ^ 0x4096BBFAC0B1L;
        long l2 = l ^ 0x5518BE41A8F5L;
        super("GrimDisabler", "Grim V3 disabler", HudGraphMode.Movement, l2);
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
            long l4 = l3 = y ^ 0x79A0E8A449B5L;
            l2 = l4 ^ 0x47A4BF2A2C25L;
            l = l4 ^ 0xAC5F0C9190L;
            Packet packet2 = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-1849963938843031133L, (long)l3);
            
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
        y = 108067131795848L;
        B = new HashMap(13);
        x = new GrimDisabler();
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

