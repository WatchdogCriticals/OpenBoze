/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;

public class SlotComponent1
implements MinecraftAccessor {
    public static boolean a;
    public static boolean b;
    private static final long c;
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ModuleState11 moduleState11) {
        Packet packet;
        long l;
        block7: {
            l = c ^ 0x41B3692DE16AL;
            Packet packet2 = moduleState11.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-58614624009215040L, (long)l);
            
            packet = packet2;
            if (callSite == null) break block7;
        
            {
                if (!(packet instanceof ServerboundContainerClickPacket)) return;
            }
            packet = packet2;
        }
        ServerboundContainerClickPacket serverboundContainerClickPacket = (ServerboundContainerClickPacket)packet;
        
        Object[] objectArray = new Object[(int)e];
        objectArray[0] = SlotComponent1.l.player.tickCount;
        objectArray[1] = (int)ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-236015876576205977L, (long)l);
        objectArray[2] = (int)ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-188285257192330704L, (long)l);
        objectArray[3] = (short)ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-258317010497328228L, (long)l);
        objectArray[4] = (byte)ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-235278515829297302L, (long)l);
        objectArray[5] = ZkmStringPool.a("\u00fd", (Object)serverboundContainerClickPacket, (long)-73469522634402940L, (long)l);
        System.out.printf("[Inventory @ %d] syncId: %d | revision: %d | slot: %d | button: %d | actionType: %s \n", objectArray);
        if (!b) return;
        new Exception().printStackTrace();
        return;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 127569999436022L;
        long l = c ^ 0x3BD21F661457L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -979430590868910893L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                b = false;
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

