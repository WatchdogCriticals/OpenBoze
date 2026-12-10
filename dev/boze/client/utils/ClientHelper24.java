/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ClientHelper24 {
    public final int a;
    public Vector3d b;
    public long c;
    private static final long d = 140353390324724L;
    private static final long e;

    public ClientHelper24(int n, Vector3d vector3d) {
        this.a = n;
        this.b = new Vector3d((Vector3dc)vector3d);
        this.c = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        double d;
        block9: {
            CallSite callSite;
            long l;
            block7: {
                long l2;
                block8: {
                    l = (Long)objectArray[0];
                    Vector3d vector3d = (Vector3d)objectArray[1];
                    l = ClientHelper24.d ^ l;
                    double d2 = this.b.distance((Vector3dc)vector3d);
                    l2 = System.currentTimeMillis() - this.c;
                    callSite = ZkmStringPool.a("r", (long)7055524912879987313L, (long)l);
                    
                    double d3 = d2 - 1.0;
                    d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    if (callSite == false) break block7;
                
                    {
                        if (d < 0) break block8;
                    }
                    this.b.set((Vector3dc)vector3d);
                    this.c = System.currentTimeMillis();
                    return false;
                }
                long l3 = l2 - e;
                d = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
            }
            
            if (callSite == false) return (boolean)d;
            if (d <= 0) break block9;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x1D2877D146CEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6797660538489096750L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

