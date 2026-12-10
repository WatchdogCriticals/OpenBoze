/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class GuiHelper14 {
    private static final long a = 50202265049297L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            double d = (Double)objectArray[0];
            double d2 = (Double)objectArray[1];
            double d3 = (Double)objectArray[2];
            ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[3];
            long l = (Long)objectArray[4];
            long l2 = l = a ^ l;
            long l3 = l2 ^ 0x70F09962DBE9L;
            long l4 = l2 ^ 0x229C8C5623E4L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            double d4 = GuiIcon.DELETE.a(objectArray2);
            double d5 = d + GuiHelper4.a * 4.0;
            CallSite callSite = ZkmStringPool.a("r", (long)-3802537340692318495L, (long)l);
            double d6 = d2 + d3 * 0.5 - d4 * 0.5;
            
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = Float.valueOf(1.0f);
            objectArray3[5] = clientComponent79;
            objectArray3[4] = d4;
            objectArray3[3] = l3;
            objectArray3[2] = d4;
            objectArray3[1] = d6;
            objectArray3[0] = d5;
            FloatState5.j(objectArray3);
            if (ZkmStringPool.a("r", (long)-3805060242259887739L, (long)l) != false) break block5;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)-4029540280482315118L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block5: {
            String string = (String)objectArray[0];
            double d = (Double)objectArray[1];
            double d2 = (Double)objectArray[2];
            double d3 = (Double)objectArray[3];
            long l = (Long)objectArray[4];
            long l2 = l = a ^ l;
            long l3 = l2 ^ 0x785C2110CE2BL;
            long l4 = l2 ^ 0x282F333F41ACL;
            long l5 = l2 ^ 0x6721F2ADB43DL;
            long l6 = l2 ^ 0xF54481BEAE3L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            double d4 = GuiIcon.DELETE.a(objectArray2);
            double d5 = d + GuiHelper4.a * 4.0 + d4 + GuiHelper4.a * 4.0;
            CallSite callSite = ZkmStringPool.a("r", (long)161427718979583974L, (long)l);
            
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l4;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l3;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = l5;
            objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)282221440278492963L, (long)l);
            objectArray6[2] = d2 + d3 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
            objectArray6[1] = d5;
            objectArray6[0] = string;
            ClientAccessor23.a(objectArray3).j(objectArray6);
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)218776298677131393L, (long)l) == false ? 1 : 0) != 0, (long)276551756043059543L, (long)l);
            }
        }
    }

    public static void c(Object[] objectArray) {
        CallSite callSite;
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6 = (Double)objectArray[0];
        double d7 = (Double)objectArray[1];
        double d8 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        double d9 = (Double)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        long l2 = (l = a ^ l) ^ 0x2E3A4C227BAEL;
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = (int)b;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)-2205470635680660589L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = bl ? ZkmStringPool.a("r", (Object)new Object[0], (long)-2138738500197131038L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)-2071447148601340501L, (long)l);
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l2;
        objectArray2[5] = d;
        objectArray2[4] = n;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = d4;
        objectArray2[0] = d5;
        FloatState5.n(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6675BD22211L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8438590209546403482L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

