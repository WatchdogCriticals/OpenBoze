/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState11;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper11 {
    private static final long a = 138348878462945L;

    public static IntState5 a(Object[] objectArray) {
        IntState5 intState5 = (IntState5)objectArray[0];
        IntState5 intState52 = (IntState5)objectArray[1];
        double d = (Double)objectArray[2];
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d;
        objectArray2[1] = (double)intState52.d;
        objectArray2[0] = (double)intState5.d;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d;
        objectArray3[1] = (double)intState52.e;
        objectArray3[0] = (double)intState5.e;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = (double)intState52.f;
        objectArray4[0] = (double)intState5.f;
        return new IntState5((int)EntityHelper11.a(objectArray2), (int)EntityHelper11.a(objectArray3), (int)EntityHelper11.a(objectArray4));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static IntState5 b(Object[] var0) {
        block13: {
            var4_1 = (Long)var0[0];
            var6_2 = (IntState5)var0[1];
            var3_3 = (IntState5)var0[2];
            var1_4 = (Double)var0[3];
            v0 = var4_1 = EntityHelper11.a ^ var4_1;
            var7_5 = v0 ^ 33536497283188L;
            var9_6 = v0 ^ 22296926240526L;
            v1 = new Object[4];
            v1[3] = var6_2.f;
            v1[2] = var7_5;
            v1[1] = var6_2.e;
            v1[0] = var6_2.d;
            var12_7 = LongState11.a(v1);
            v2 = new Object[4];
            v2[3] = var3_3.f;
            v2[2] = var7_5;
            v2[1] = var3_3.e;
            v2[0] = var3_3.d;
            var13_8 = LongState11.a(v2);
            var11_9 = ZkmStringPool.a("r", (long)-2422262001775803024L, (long)var4_1);
            
            cfr_temp_0 = var13_8[0] - var12_7[0] - 0.5f;
            v3 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
        
            {
                if (v3 <= 0) ** GOTO lbl-1000
            }
            var12_7[0] = var12_7[0] + 1.0f;
            break block13;
lbl-1000:
            // 1 sources

            {
                cfr_temp_1 = var12_7[0] - var13_8[0] - 0.5f;
                v8 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
            }
            
            if (v8 > 0) {
                var13_8[0] = var13_8[0] + 1.0f;
            }
        
        }
        v10 = new Object[3];
        v10[2] = var1_4;
        v10[1] = (double)var13_8[0];
        v10[0] = (double)var12_7[0];
        v11 = new Object[3];
        v11[2] = var1_4;
        v11[1] = (double)var13_8[1];
        v11[0] = (double)var12_7[1];
        v12 = new Object[3];
        v12[2] = var1_4;
        v12[1] = (double)var13_8[2];
        v12[0] = (double)var12_7[2];
        v13 = new Object[4];
        v13[3] = EntityHelper11.a(v12);
        v13[2] = EntityHelper11.a(v11);
        v13[1] = EntityHelper11.a(v10) * 360.0;
        v13[0] = var9_6;
        var14_10 = LongState11.a(v13);
        return new IntState5(var14_10[0], var14_10[1], var14_10[2]);
    }

    public static Vec3 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x2E4B5130B2E6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entity;
        double[] dArray = EntityHelper11.a(objectArray2);
        return new Vec3(dArray[0], dArray[1], dArray[2]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double[] a(Object[] var0) {
        block18: {
            block19: {
                var3_1 = (Entity)var0[0];
                var1_2 = (Long)var0[1];
                var1_2 = EntityHelper11.a ^ var1_2;
                var4_3 = ZkmStringPool.a("r", (long)-4780457046519748934L, (long)var1_2);
                
                v0 = var3_1.xo;
                v1 = 0.0;
                if (var4_3 == null) break block18;
            
                {
                    if (v0 != v1) break block19;
                    ** if (var3_1.yo != 0.0 || var3_1.zo != 0.0) goto lbl33
                }
lbl-1000:
                // 1 sources

                {
                    var3_1.xo = var3_1.getX();
                    var3_1.yo = var3_1.getY();
                    var3_1.zo = var3_1.getZ();
                }
            }
            v0 = var3_1.xOld;
            v1 = var3_1.getX();
        }
        v8 = new Object[3];
        v8[2] = (double)Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
        v8[1] = v1;
        v8[0] = v0;
        var5_4 = EntityHelper11.a(v8);
        v9 = new Object[3];
        v9[2] = (double)Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
        v9[1] = var3_1.getY();
        v9[0] = var3_1.yOld;
        var7_5 = EntityHelper11.a(v9);
        v10 = new Object[3];
        v10[2] = (double)Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
        v10[1] = var3_1.getZ();
        v10[0] = var3_1.zOld;
        var9_6 = EntityHelper11.a(v10);
        return new double[]{var5_4, var7_5, var9_6};
    }

    public static Vec3 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = a ^ l) ^ 0x12CEC61C1DD4L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Minecraft.getInstance().player;
        objectArray2[0] = l2;
        return EntityHelper11.c(objectArray2);
    }

    public static Vec3 c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x6CF59B84BD4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entity;
        Vec3 vec3 = EntityHelper11.a(objectArray2);
        return vec3.add(0.0, (double)entity.getEyeHeight(entity.getPose()), 0.0);
    }

    public static AABB a(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        AABB aABB2 = (AABB)objectArray[1];
        double d = (Double)objectArray[2];
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d;
        objectArray2[1] = aABB2.minX;
        objectArray2[0] = aABB.minX;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = d;
        objectArray3[1] = aABB2.minY;
        objectArray3[0] = aABB.minY;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = aABB2.minZ;
        objectArray4[0] = aABB.minZ;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = d;
        objectArray5[1] = aABB2.maxX;
        objectArray5[0] = aABB.maxX;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = d;
        objectArray6[1] = aABB2.maxY;
        objectArray6[0] = aABB.maxY;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = d;
        objectArray7[1] = aABB2.maxZ;
        objectArray7[0] = aABB.maxZ;
        return new AABB(EntityHelper11.a(objectArray2), EntityHelper11.a(objectArray3), EntityHelper11.a(objectArray4), EntityHelper11.a(objectArray5), EntityHelper11.a(objectArray6), EntityHelper11.a(objectArray7));
    }

    public static double a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        return d * (1.0 - d3) + d2 * d3;
    }
}

