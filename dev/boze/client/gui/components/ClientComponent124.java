/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent124
implements MinecraftAccessor {
    private static Module a;
    private static int b;
    private static final long c;
    private static final long d;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block44: {
            var2_1 = (Module)var0[0];
            var3_2 = (Integer)var0[1];
            var4_3 = (Long)var0[2];
            var1_4 = (Integer)var0[3];
            var4_3 = ClientComponent124.c ^ var4_3;
            var6_5 = ZkmStringPool.a("r", (long)2390033841625877098L, (long)var4_3);
            
            v0 = var1_4;
            if (var6_5 == null) return (boolean)v0;
        
            {
                if (v0 < 0) return (boolean)0;
                ** if (var1_4 <= (int)ClientComponent124.d) goto lbl23
            }
lbl22:
            // 1 sources

            return (boolean)0;
lbl23:
            // 1 sources

            
            
            if (ClientComponent124.b == -1) break block44;
        
        
            {
                if (ClientComponent124.a == null) break block44;
            }
            if (ClientComponent124.a != var2_1) {
                if (ZkmStringPool.a("\u00fd", (Object)ClientComponent124.a, (Object)new Object[0], (long)2519918288945351525L, (long)var4_3) != false) {
                    if (ClientComponent124.b > var3_2) {
                        return false;
                    }
                }
            }
        }
        ClientComponent124.a = var2_1;
        ClientComponent124.b = var3_2;
        
        v14 = var1_4;
    
        
        if (ClientComponent124.l.player.getInventory().getSelectedSlot() == v14) return true;
        ((KeyBindingAccessor)ClientComponent124.l.options.keyHotbarSlots[var1_4]).setClickCount(1);
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block6: {
            block5: {
                Module module = (Module)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8240991413146327325L, (long)l);
                
                if (callSite == null) break block5;
            
                {
                    if (a != module) break block6;
                }
                a = null;
            }
            b = -1;
        }
    }

    public static Module a(Object[] objectArray) {
        return a;
    }

    public static int a(Object[] objectArray) {
        return b;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 139430146966493L;
        long l = c ^ 0x60B2FB2A1258L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2045644392189550838L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = null;
                b = -1;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

