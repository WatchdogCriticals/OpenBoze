/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.PacketHelper5;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.YC2wNbState;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayDeque;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketHelper10 {
    public static final PacketHelper10 a;
    private final ArrayDeque b = new ArrayDeque();
    private static final long c;
    private static final long d;
    private static final long e;

    private PacketHelper10() {
    }

    /*
     * Unable to fully structure code
     */
    private static boolean a(Object[] var0) {
        block5: {
            var3_1 = (ServerboundPlayerActionPacket)var0[0];
            var1_2 = (Long)var0[1];
            var1_2 = PacketHelper10.c ^ var1_2;
            var4_3 = ZkmStringPool.a("r", (long)-6961485299172720252L, (long)var1_2);
            
            v0 = PacketHelper5.a[ZkmStringPool.a("\u00fd", (Object)var3_1, (long)-6951855431444885445L, (long)var1_2).ordinal()];
            if (var4_3 != false) break block5;
        
            {
                ** switch (v0)
            }
lbl-1000:
            // 1 sources

            {
                case 1: 
                case 2: 
                case 3: {
                    v0 = true;
                    break;
                }
lbl16:
                // 1 sources

                default: {
                    v0 = false;
                }
            }
        }
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        long l3 = l - e;
        CallSite callSite = ZkmStringPool.a("r", (long)-3317537736573022446L, (long)l2);
        while (!this.b.isEmpty()) {
            block6: {
                Long l4;
                
                l4 = (Long)this.b.peekFirst();
                if (callSite != false) break block6;
            
                {
                    if (l4 > l3) break;
                }
                l4 = this.b.pollFirst();
            }
            if (callSite == false) continue;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Could not resolve type clashes
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x3CCEA28F82L;
        ArrayDeque arrayDeque = PacketHelper10.a.b;
        synchronized (arrayDeque) {
            boolean bl;
            block7: {
                block8: {
                    CallSite callSite = ZkmStringPool.a("r", (long)86684940475850708L, (long)l);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = System.currentTimeMillis();
                    a.a(objectArray2);
                    bl = PacketHelper10.a.b.size() + n2;
                    if (callSite != false) break block7;
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)167852032604124965L, (long)l);
                        }
                    }
                    
                    if (bl > (int)d) break block8;
                    bl = true;
                    break block7;
                
                }
                bl = false;
            }
            return bl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void b(Object[] objectArray) {
        ArrayDeque arrayDeque = PacketHelper10.a.b;
        synchronized (arrayDeque) {
            PacketHelper10.a.b.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(YC2wNbState yC2wNbState) {
        Packet packet;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block13: {
            long l4 = l3 = c ^ 0x5BC81E5955D6L;
            l2 = l4 ^ 0x5C6D81B6CEF6L;
            l = l4 ^ 0x376DF29E8060L;
            Packet packet2 = yC2wNbState.c;
            callSite = ZkmStringPool.a("r", (long)1015177434136517842L, (long)l3);
            packet = packet2;
            if (callSite == false) break block13;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)988086956041582791L, (long)l3);
                }
            }
            
            if (!(packet instanceof ServerboundPlayerActionPacket)) return;
            packet = packet2;
        
        }
        ServerboundPlayerActionPacket serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)packet;
        
        if (callSite == false) {
            return;
        }
    
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = serverboundPlayerActionPacket;
        if (!PacketHelper10.a(objectArray)) {
            return;
        }
    
        long l5 = System.currentTimeMillis();
        ArrayDeque arrayDeque = this.b;
        synchronized (arrayDeque) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = l5;
            this.a(objectArray);
            this.b.addLast(l5);
            return;
        }
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        PacketHelper10.b(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 81654849625924L;
        long l = c ^ 0x11F0B38E0D4AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 2911994573080924169L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = -874650037080827209L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new PacketHelper10();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

