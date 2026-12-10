/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.IncomingOutgoingMode;
import dev.boze.client.settings.PacketListOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class PacketCanceller
extends Module {
    public static final PacketCanceller x;
    public final PacketListOption y;
    public final PacketListOption z;
    private static final long A;
    private static final Map D;

    private PacketCanceller() {
        long l = A ^ 0xAC7D727D27L;
        long l2 = l ^ 0x67D3EB054DB7L;
        super("PacketCanceller", "Cancel specific packets\nUse '.packetcanceller add <incoming/outgoing> <packet>' to add packets\nUse '.packetcanceller del <incoming/outgoing> <packet>' to remove packets\nUse '.packetcanceller list <incoming/outgoing>' to list all packets\nUse '.packetcanceller clear <incoming/outgoing>' to clear all packets\n", HudGraphMode.Misc, l2);
        this.y = new PacketListOption("Incoming", "Packets to cancel when received", IncomingOutgoingMode.INCOMING);
        this.z = new PacketListOption("Outgoing", "Packets to cancel when sent", IncomingOutgoingMode.OUTGOING);
    }

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        long l = A ^ 0x62AC2B6F372L;
        
        if (this.y.b(new Object[0]).contains(moduleState10.c.getClass())) {
            moduleState10.a(new Object[0]);
        }
    
    }

    @EventHandler
    private void a(ModuleState11 moduleState11) {
        long l = A ^ 0x1522F2AEDE16L;
        
        if (this.z.b(new Object[0]).contains(moduleState11.c.getClass())) {
            moduleState11.a(new Object[0]);
        }
    
    }

    static {
        A = 18385761792348L;
        D = new HashMap(13);
        x = new PacketCanceller();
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

