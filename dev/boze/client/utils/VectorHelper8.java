/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class VectorHelper8 {
    private static final long a = 77527651749820L;

    public static double a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        double d = Mth.clamp((double)vec3.x(), (double)aABB.minX, (double)aABB.maxX);
        double d2 = Mth.clamp((double)vec3.y(), (double)aABB.minY, (double)aABB.maxY);
        double d3 = Mth.clamp((double)vec3.z(), (double)aABB.minZ, (double)aABB.maxZ);
        double d4 = d - vec3.x();
        double d5 = d2 - vec3.y();
        double d6 = d3 - vec3.z();
        return Math.sqrt(d4 * d4 + d5 * d5 + d6 * d6);
    }

    public static Vec3 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        return new Vec3(Mth.clamp((double)vec3.x(), (double)aABB.minX, (double)aABB.maxX), Mth.clamp((double)vec3.y(), (double)aABB.minY, (double)aABB.maxY), Mth.clamp((double)vec3.z(), (double)aABB.minZ, (double)aABB.maxZ));
    }

    public static Vec3 b(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        AABB aABB2 = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x5D94096C5C61L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = aABB2.maxX;
        objectArray2[3] = aABB2.minX;
        objectArray2[2] = aABB.maxX;
        objectArray2[1] = aABB.minX;
        objectArray2[0] = l2;
        double d = VectorHelper8.b(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = aABB2.maxY;
        objectArray3[3] = aABB2.minY;
        objectArray3[2] = aABB.maxY;
        objectArray3[1] = aABB.minY;
        objectArray3[0] = l2;
        double d2 = VectorHelper8.b(objectArray3);
        Object[] objectArray4 = new Object[5];
        objectArray4[4] = aABB2.maxZ;
        objectArray4[3] = aABB2.minZ;
        objectArray4[2] = aABB.maxZ;
        objectArray4[1] = aABB.minZ;
        objectArray4[0] = l2;
        double d3 = VectorHelper8.b(objectArray4);
        return new Vec3(d, d2, d3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double b(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        long l;
        block9: {
            block10: {
                l = (Long)objectArray[0];
                d4 = (Double)objectArray[1];
                double d5 = (Double)objectArray[2];
                d3 = (Double)objectArray[3];
                d2 = (Double)objectArray[4];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2364435928158501826L, (long)l);
                
                d = d5 == d3 ? 0 : (d5 < d3 ? -1 : 1);
                if (callSite == null) break block9;
            
                if (d >= 0) break block10;
                return d3;
            }
            
            d = d4 == d2 ? 0 : (d4 > d2 ? 1 : -1);
        
        }
        
        if (d <= 0) return Mth.clamp((double)d4, (double)d3, (double)d2);
        return d2;
    
    }
}

