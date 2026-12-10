/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.ClientData45;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper10 {
    private static final long a = 16915934438224L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        double d2;
        block8: {
            long l = (Long)objectArray[0];
            Player player = (Player)objectArray[1];
            Vec3 vec3 = (Vec3)objectArray[2];
            l = a ^ l;
            d2 = player.getGravity();
            CallSite callSite = ZkmStringPool.a("r", (long)-722732838759026966L, (long)l);
            
            d = vec3.y;
            if (callSite == null) return d;
        
            {
                if (!(d <= 0.0) || !player.hasEffect(MobEffects.SLOW_FALLING)) break block8;
                return Math.min(d2, 0.01);
            }
        }
        d = d2;
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 a(Object[] var0) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        var6_1 = (Vec3)var0[0];
                        var7_2 = (Vec3)var0[1];
                        var1_3 = (Long)var0[2];
                        var3_4 = ((Float)var0[3]).floatValue();
                        var4_5 = (Double)var0[4];
                        var1_3 = EntityHelper10.a ^ var1_3;
                        var9_6 = var3_4 * 0.017453292f;
                        var10_7 = Math.sqrt(var7_2.x * var7_2.x + var7_2.z * var7_2.z);
                        var8_8 = ZkmStringPool.a("r", (long)-9067355350726059720L, (long)var1_3);
                        var12_9 = var6_1.horizontalDistance();
                        var14_10 = Mth.square((double)Math.cos(var9_6));
                        var6_1 = var6_1.add(0.0, var4_5 * (-1.0 + var14_10 * 0.75), 0.0);
                        
                        cfr_temp_0 = var6_1.y - 0.0;
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        if (var8_8 == null) break block19;
                    
                        {
                            if (v0 >= 0) break block20;
                            cfr_temp_1 = var10_7 - 0.0;
                            ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) goto lbl32
                        }
lbl-1000:
                        // 1 sources

                        {
                            var16_11 = var6_1.y * -0.1 * var14_10;
                            var6_1 = var6_1.add(var7_2.x * var16_11 / var10_7, var16_11, var7_2.z * var16_11 / var10_7);
                        }
                    }
                    v0 = (cfr_temp_2 = var9_6 - 0.0f) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                }
                
                if (var8_8 == null) break block21;
            
                {
                    if (v0 >= 0) break block22;
                    cfr_temp_3 = var10_7 - 0.0;
                    ** if ((cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1)) <= 0) goto lbl51
                }
lbl-1000:
                // 1 sources

                {
                    var16_11 = var12_9 * (double)(-Mth.sin((double)var9_6)) * 0.04;
                    var6_1 = var6_1.add(-var7_2.x * var16_11 / var10_7, var16_11 * 3.2, -var7_2.z * var16_11 / var10_7);
                }
            }
            v0 = (cfr_temp_4 = var10_7 - 0.0) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
        }
        if (v0 > 0) {
            var6_1 = var6_1.add((var7_2.x / var10_7 * var12_9 - var6_1.x) * 0.1, 0.0, (var7_2.z / var10_7 * var12_9 - var6_1.z) * 0.1);
        }
        return var6_1.multiply(0.9900000095367432, 0.9800000190734863, 0.9900000095367432);
    }

    public static ClientData45 a(Object[] objectArray) {
        Vec3 vec3;
        CallSite callSite;
        double[] dArray;
        double[] dArray2;
        long l;
        double d;
        long l2;
        Vec3 vec32;
        block5: {
            vec32 = (Vec3)objectArray[0];
            Vec3 vec33 = (Vec3)objectArray[1];
            Vec3 vec34 = (Vec3)objectArray[2];
            l2 = (Long)objectArray[3];
            float f = ((Float)objectArray[4]).floatValue();
            double d2 = (Double)objectArray[5];
            double d3 = (Double)objectArray[6];
            d = (Double)objectArray[7];
            long l3 = l2 = a ^ l2;
            l = l3 ^ 0x63801F96D019L;
            long l4 = l3 ^ 0x35F4C9234E0FL;
            dArray2 = new double[3];
            dArray = new double[3];
            callSite = ZkmStringPool.a("r", (long)-5803606310492801945L, (long)l2);
            for (int i = 0; i < 3; ++i) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = i;
                objectArray2[1] = vec33;
                objectArray2[0] = l;
                double d4 = EntityHelper10.e(objectArray2);
                vec3 = vec34;
                if (callSite != null) {
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = i;
                    objectArray3[1] = vec3;
                    objectArray3[0] = l;
                    double d5 = EntityHelper10.e(objectArray3);
                    double d6 = Math.min(-0.05, d4) + Math.min(-0.05, d5);
                    double d7 = Math.max(0.05, d4) + Math.max(0.05, d5);
                    dArray2[i] = Math.max(-d3, d6 * d3);
                    dArray[i] = Math.min(d3, d7 * d3);
                    continue;
                }
                break block5;
            }
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = d2;
            objectArray4[3] = Float.valueOf(f);
            objectArray4[2] = l4;
            objectArray4[1] = vec33;
            objectArray4[0] = vec32;
            vec3 = EntityHelper10.a(objectArray4);
        }
        Vec3 vec35 = vec3;
        double[] dArray3 = new double[3];
        double[] dArray4 = new double[3];
        int n = 0;
        while (n < 3) {
            block6: {
                block7: {
                    double d8;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = n;
                    objectArray5[1] = vec35;
                    objectArray5[0] = l;
                    double d9 = EntityHelper10.e(objectArray5);
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = n;
                    objectArray6[1] = vec32;
                    objectArray6[0] = l;
                    double d10 = EntityHelper10.e(objectArray6);
                    
                    dArray3[n] = d9 + Math.min(0.0, dArray2[n] - d10);
                    dArray4[n] = d9 + Math.max(0.0, dArray[n] - d10);
                    int n2 = n;
                    dArray3[n2] = dArray3[n2] + d;
                    int n3 = n;
                    dArray4[n3] = dArray4[n3] - d;
                    if (callSite == null) break block6;
                    if (!(dArray3[n] > dArray4[n])) break block7;
                
                    dArray3[n] = d8 = (dArray3[n] + dArray4[n]) * 0.5;
                    dArray4[n] = d8;
                }
                ++n;
            }
            if (callSite != null) continue;
        }
        return new ClientData45(dArray3[0], dArray3[1], dArray3[2], dArray4[0], dArray4[1], dArray4[2]);
    }

    public static Vec3 b(Object[] objectArray) {
        ClientData45 clientData45 = (ClientData45)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        return new Vec3(Mth.clamp((double)vec3.x, (double)clientData45.bQ(), (double)clientData45.bT()), Mth.clamp((double)vec3.y, (double)clientData45.bR(), (double)clientData45.bU()), Mth.clamp((double)vec3.z, (double)clientData45.bS(), (double)clientData45.bV()));
    }

    public static Vec3 c(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        ClientData45 clientData45 = (ClientData45)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        int n2 = (Integer)objectArray[3];
        double d = (Double)objectArray[4];
        int n3 = (Integer)objectArray[5];
        double d2 = (Double)objectArray[6];
        long l2 = l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        long l3 = l2 ^ 0x4D32B4CBB1A7L;
        long l4 = l2 ^ 0x329A0B2DF074L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l4;
        objectArray2[2] = d;
        objectArray2[1] = clientData45;
        objectArray2[0] = vec3;
        Vec3 vec32 = EntityHelper10.d(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l3;
        objectArray3[1] = clientData45;
        objectArray3[0] = vec32;
        double d3 = EntityHelper10.b(objectArray3);
        
        if (d3 <= 1.0E-9) {
            return null;
        }
    
        Vec3 vec33 = vec32.scale(Math.min(d3, d2));
        return new Vec3(Mth.clamp((double)vec33.x, (double)clientData45.bQ(), (double)clientData45.bT()), Mth.clamp((double)vec33.y, (double)clientData45.bR(), (double)clientData45.bU()), Mth.clamp((double)vec33.z, (double)clientData45.bS(), (double)clientData45.bV()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Vec3 d(Object[] objectArray) {
        double d;
        double d2;
        Vec3 vec3;
        double d3;
        long l;
        Vec3 vec32;
        block16: {
            block17: {
                vec32 = (Vec3)objectArray[0];
                ClientData45 clientData45 = (ClientData45)objectArray[1];
                double d4 = (Double)objectArray[2];
                l = (Long)objectArray[3];
                long l2 = (l = a ^ l) ^ 0x6669786FCC71L;
                d3 = Math.toRadians(d4);
                CallSite callSite = ZkmStringPool.a("r", (long)-7778247739458564324L, (long)l);
                
                if (d3 <= 1.0E-6) {
                    return vec32;
                }
            
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l2;
                objectArray2[2] = clientData45.bT();
                objectArray2[1] = clientData45.bQ();
                objectArray2[0] = vec32.x;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l2;
                objectArray3[2] = clientData45.bU();
                objectArray3[1] = clientData45.bR();
                objectArray3[0] = vec32.y;
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l2;
                objectArray4[2] = clientData45.bV();
                objectArray4[1] = clientData45.bS();
                objectArray4[0] = vec32.z;
                Vec3 vec33 = new Vec3(EntityHelper10.d(objectArray2), EntityHelper10.d(objectArray3), EntityHelper10.d(objectArray4));
                double d5 = vec33.length();
                
                if (d5 <= 1.0E-9) {
                    return vec32;
                }
            
                vec3 = vec33.scale(1.0 / d5);
                d2 = Math.acos(Mth.clamp((double)vec3.dot(vec32), (double)-1.0, (double)1.0));
                
                d = d2 == d3 ? 0 : (d2 < d3 ? -1 : 1);
                if (callSite == null) break block16;
            
                if (d > 0) break block17;
                return vec3;
            }
            
            double d6 = d2 - Math.PI;
            d = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
        
        }
        
        if (d >= 0) {
            return vec32;
        }
    
        double d7 = d3 / d2;
        double d8 = Math.sin(d2);
        return vec32.scale(Math.sin((1.0 - d7) * d2) / d8).add(vec3.scale(Math.sin(d7 * d2) / d8));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double b(Object[] objectArray) {
        double d;
        double d2;
        block5: {
            double d3;
            block6: {
                Vec3 vec3 = (Vec3)objectArray[0];
                ClientData45 clientData45 = (ClientData45)objectArray[1];
                long l = (Long)objectArray[2];
                long l2 = (l = a ^ l) ^ 0x2D2F788D63EBL;
                d3 = Double.MAX_VALUE;
                CallSite callSite = ZkmStringPool.a("r", (long)-3036161391725637937L, (long)l);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = clientData45.bT();
                objectArray2[2] = clientData45.bQ();
                objectArray2[1] = l2;
                objectArray2[0] = vec3.x;
                d3 = Math.min(d3, EntityHelper10.c(objectArray2));
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = clientData45.bU();
                objectArray3[2] = clientData45.bR();
                objectArray3[1] = l2;
                objectArray3[0] = vec3.y;
                d3 = Math.min(d3, EntityHelper10.c(objectArray3));
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = clientData45.bV();
                objectArray4[2] = clientData45.bS();
                objectArray4[1] = l2;
                objectArray4[0] = vec3.z;
                d3 = Math.min(d3, EntityHelper10.c(objectArray4));
                
                d2 = d3;
                d = Double.MAX_VALUE;
                if (callSite == null) break block5;
            
                if (d2 != d) break block6;
                return 0.0;
            }
            d2 = 0.0;
            d = d3;
        }
        double d4 = Math.max(d2, d);
        return d4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double c(Object[] objectArray) {
        double d;
        double d2;
        block24: {
            double d3;
            double d4;
            block25: {
                double d5;
                CallSite callSite;
                long l;
                block22: {
                    block23: {
                        double d6;
                        double d7;
                        d4 = (Double)objectArray[0];
                        l = (Long)objectArray[1];
                        d3 = (Double)objectArray[2];
                        double d8 = (Double)objectArray[3];
                        l = a ^ l;
                        callSite = ZkmStringPool.a("r", (long)-3069694623023755660L, (long)l);
                        
                        double d9 = d4 - 0.05;
                        d5 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                        if (callSite == null) break block22;
                    
                        {
                            if (d5 <= 0) break block23;
                            d7 = d8;
                            d6 = 0.0;
                        }
                        if (d7 <= d6) {
                            return 0.0;
                        }
                        double d10 = d8 / d4;
                        return d10;
                    }
                    
                    double d11 = d4 - -0.05;
                    d5 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                
                }
                
                if (d5 >= 0) return Double.MAX_VALUE;
            
                {
                    d2 = d3;
                    d = 0.0;
                    if (callSite == null) break block24;
                    if (!(d2 >= d)) break block25;
                }
                return 0.0;
            }
            d2 = d3;
            d = d4;
        }
        double d12 = d2 / d;
        return d12;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double d(Object[] objectArray) {
        double d;
        long l;
        double d2;
        double d3;
        block9: {
            double d4;
            block10: {
                d4 = (Double)objectArray[0];
                d3 = (Double)objectArray[1];
                d2 = (Double)objectArray[2];
                l = (Long)objectArray[3];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4264757044298047549L, (long)l);
                
                double d5 = d4 - 0.05;
                d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                if (callSite == null) break block9;
            
                if (d <= 0) break block10;
                return d2;
            }
            
            double d6 = d4 - -0.05;
            d = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
        
        }
        
        if (d >= 0) return Mth.clamp((double)0.0, (double)d3, (double)d2);
        return d3;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static double e(Object[] objectArray) {
        double d;
        int n;
        Vec3 vec3;
        long l;
        block8: {
            int n2;
            block9: {
                l = (Long)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                n2 = (Integer)objectArray[2];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2034534313055864622L, (long)l);
                
                n = n2;
                if (callSite == null) break block8;
            
                {
                    if (n != 0) break block9;
                }
                d = vec3.x;
                return d;
            }
            n = n2;
        }
        
        if (n == 1) {
            d = vec3.y;
            return d;
        }
    
        d = vec3.z;
        return d;
    }
}

