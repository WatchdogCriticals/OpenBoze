/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundSetTimePacket
 *  net.minecraft.util.Mth
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ISO88591PacketHelper {
    private static final float[] a;
    private static int b;
    private static long c;
    private static final long d;
    private static final long[] e;
    private static final Long[] f;
    private static final Map g;

    @EventHandler
    public static void a(ModuleState10 moduleState10) {
        long l = d ^ 0x7E8E947B7A25L;
        long l2 = l ^ 0x3C07A225DDBCL;
        
        if (moduleState10.c instanceof ClientboundSetTimePacket) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            ISO88591PacketHelper.b(objectArray);
        }
    
    }

    public static void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        b = 0;
        c = 0L;
        Arrays.fill(a, 0.0f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        float f = 0.0f;
        float f2 = 0.0f;
        CallSite callSite = ZkmStringPool.a("r", (long)7264899131685410160L, (long)l);
        float[] fArray = a;
        int n = fArray.length;
        int n2 = 0;
        while (n2 < n) {
            boolean bl;
            block9: {
                float f3;
                float f4;
                float f5 = fArray[n2];
                
                if (callSite == null) break block9;
            
                {
                    f4 = f5;
                    f3 = 0.0f;
                }
                if (f4 > f3) {
                    f2 += f5;
                    f += 1.0f;
                }
                ++n2;
            }
            if (callSite != null) continue;
            
            bl = ZkmStringPool.a("r", (long)7394362101970877718L, (long)l) == false;
        
            ZkmStringPool.a("r", (boolean)bl, (long)7368364660951377088L, (long)l);
            return Mth.clamp((float)(f2 / f), (float)0.0f, (float)20.0f);
        }
        return Mth.clamp((float)(f2 / f), (float)0.0f, (float)20.0f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = d ^ l;
        float f = 20.0f;
        float[] fArray = a;
        int n = fArray.length;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)2012856688513411661L, (long)l);
        while (true) {
            block16: {
                float f2;
                float f3;
                float f4;
                if (n2 >= n) {
                    return Mth.clamp((float)f, (float)0.0f, (float)20.0f);
                }
                float f5 = fArray[n2];
                
                
                f4 = f5;
                f3 = 0.0f;
            
            
                {
                    if (!(f4 > f3)) break block16;
                    f2 = f5;
                }
                if (f2 < f) {
                    f = f5;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float c(Object[] objectArray) {
        float f;
        float f2;
        long l;
        block22: {
            l = (Long)objectArray[0];
            l = d ^ l;
            float f3 = 0.0f;
            float[] fArray = a;
            int n = fArray.length;
            int n2 = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)3352726158001463077L, (long)l);
            block16: while (n2 < n) {
                f2 = fArray[n2];
                do {
                    CallSite callSite2;
                    block20: {
                        block21: {
                            block23: {
                                float f4 = f2;
                                
                                callSite2 = callSite;
                                if (l < 0L) break block20;
                                if (callSite2 == null) break block21;
                            
                                {
                                    f2 = f4;
                                    f = 0.0f;
                                    if (l <= 0L || callSite == null) break block22;
                                    if (!(f2 > f)) break block23;
                                }
                                float f5 = f4;
                                if (f5 > f3) {
                                    f3 = f4;
                                }
                            }
                            ++n2;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block16;
                    f2 = f3;
                } while (l <= 0L);
            }
            f = 0.0f;
        }
        
        float f6 = Mth.clamp((float)f2, (float)f, (float)20.0f);
        Object object = ZkmStringPool.a("r", (long)3227762404329060163L, (long)l);
        if (l >= 0L) {
            if (object == false) return f6;
            object = 2;
        }
        ZkmStringPool.a("r", (Object)new int[object], (long)3446365385232203197L, (long)l);
        return f6;
    
    }

    public static float d(Object[] objectArray) {
        try {
            return Mth.clamp((float)a[a.length - 1], (float)0.0f, (float)20.0f);
        }
        catch (Exception exception) {
            return 20.0f;
        }
    }

    public static void b(Object[] objectArray) {
        long l;
        block2: {
            block3: {
                long l2 = (Long)objectArray[0];
                l2 = d ^ l2;
                CallSite callSite = ZkmStringPool.a("r", (long)-6785207337287364492L, (long)l2);
                
                l = c;
                if (callSite == null) break block2;
                if (l == -1L) break block3;
            
                float f = (float)(System.currentTimeMillis() - c) / 1000.0f;
                ISO88591PacketHelper.a[ISO88591PacketHelper.b % ISO88591PacketHelper.a.length] = Mth.clamp((float)(20.0f / f), (float)0.0f, (float)20.0f);
                ++b;
            }
            l = System.currentTimeMillis();
        }
        c = l;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 33652239652063L;
        long l = d ^ 0x36D551CD6377L;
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
        long l2 = 2178772578695829627L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        g = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00b6\u00c9\u00a1v\u00d8\u00f3\u0010V,\u00c6Oy2c\u000fZ";
        int n2 = "\u00b6\u00c9\u00a1v\u00d8\u00f3\u0010V,\u00c6Oy2c\u000fZ".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l4 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l4 >>> 56), (byte)(l4 >>> 48), (byte)(l4 >>> 40), (byte)(l4 >>> 32), (byte)(l4 >>> 24), (byte)(l4 >>> 16), (byte)(l4 >>> 8), (byte)l4});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        e = lArray;
        f = new Long[2];
        a = new float[(int)l3];
        b = 0;
    }
}

