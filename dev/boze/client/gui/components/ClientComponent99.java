/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent99
implements MinecraftAccessor {
    private static final long a = 21625250259895L;

    public static double a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        return d / ((1.0 / d2 - 2.0) * (1.0 - d) + 1.0);
    }

    public static Vec3 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        return new Vec3(Mth.clamp((double)vec3.x(), (double)aABB.minX, (double)aABB.maxX), Mth.clamp((double)vec3.y(), (double)aABB.minY, (double)aABB.maxY), Mth.clamp((double)vec3.z(), (double)aABB.minZ, (double)aABB.maxZ));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 b(Object[] objectArray) {
        Vec3 vec3;
        AABB aABB;
        block23: {
            double d;
            long l;
            block24: {
                double d2;
                CallSite callSite;
                block22: {
                    aABB = (AABB)objectArray[0];
                    l = (Long)objectArray[1];
                    l = a ^ l;
                    vec3 = ClientComponent99.l.player.getEyePosition();
                    callSite = ZkmStringPool.a("r", (long)-8186045574807005833L, (long)l);
                    
                    double d3 = aABB.minX - vec3.x;
                    d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                    if (callSite == null) break block22;
                
                    {
                        if (d2 >= 0) break block23;
                        double d4 = vec3.x - aABB.maxX;
                        d2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                    }
                }
                
                if (d2 >= 0) break block23;
            
                {
                    double d5 = aABB.minZ - vec3.z;
                    d = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    if (callSite == null) break block24;
                    if (d >= 0) break block23;
                }
                double d6 = vec3.z - aABB.maxZ;
                d = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
            }
            
            if (d < 0) {
                return new Vec3(aABB.minX + (aABB.maxX - aABB.minX) / 2.0, Math.max(aABB.minY, Math.min(vec3.y, aABB.maxY)), aABB.minZ + (aABB.maxZ - aABB.minZ) / 2.0);
            }
        
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return ClientComponent99.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static double b(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        block5: {
            d5 = (Double)objectArray[0];
            d4 = (Double)objectArray[1];
            d3 = (Double)objectArray[2];
            long l = (Long)objectArray[3];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)40824780716497795L, (long)l);
            
            d2 = d5;
            d = d4;
            if (callSite == null) return Math.max(d2, d);
        
            if (!(d2 < d)) break block5;
            return Math.min(d5 + d3, d4);
        }
        d2 = d5 - d3;
        d = d4;
        return Math.max(d2, d);
    }

    public static Vec3 c(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = vec3;
        return EntityHelper12.a(objectArray2);
    }
}

