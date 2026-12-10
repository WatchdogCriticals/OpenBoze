/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 */
package dev.boze.client.utils;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.systems.modules.combat.PearlPhase;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class TeleportedToPacketHelper {
    private static final long a = 111223550055264L;
    private static final Map d = new HashMap(13);
    private static final long e;

    private TeleportedToPacketHelper() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ModuleState10 moduleState10) {
        block11: {
            block12: {
                Packet packet;
                CallSite callSite;
                long l;
                long l2;
                long l3;
                long l4;
                block10: {
                    long l5 = l4 = a ^ 0x47FDDBDF93B7L;
                    l3 = l5 ^ 0x7E989B604CCFL;
                    l2 = l5 ^ 0x39907B46F17AL;
                    l = l5 ^ 0x3E48E7B66C2CL;
                    Packet packet2 = moduleState10.c;
                    callSite = ZkmStringPool.a("r", (long)-8810268417080774677L, (long)l4);
                    
                    packet = packet2;
                    if (callSite != null) break block10;
                
                    {
                        if (!(packet instanceof ClientboundPlayerPositionPacket)) break block11;
                    }
                    packet = packet2;
                }
                ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                
                if (callSite != null) break block12;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    if (!ClientComponent80.a(objectArray)) break block11;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = "Teleported to " + String.format("%.1f, %.1f, %.1f", ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8760270878968968256L, (long)l4).position().x, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8760270878968968256L, (long)l4).position().y, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8760270878968968256L, (long)l4).position().z) + " (pearl landed)";
                ZkmStringPool.a("r", (Object)objectArray, (long)-8911996688621175007L, (long)l4);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = clientboundPlayerPositionPacket;
                PacketHelper6.a(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = System.currentTimeMillis() - e;
                PearlPhase.x.S.b(objectArray3);
            }
            Bootstrap.d.unsubscribe(TeleportedToPacketHelper.class);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x759BA90D338BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3745065800295346641L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

