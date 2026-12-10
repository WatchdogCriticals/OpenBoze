/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IMath;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState17;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MathImpl
implements IMath,
MinecraftAccessor {
    private static final long a = 99378393030779L;

    @Override
    public float[] calculateRotation(Vec3 vec3, Vec3 vec32) {
        float[] fArray;
        long l = a ^ 0x3A8C163FB20EL;
        double d = vec32.x - vec3.x;
        double d2 = vec32.y - vec3.y;
        double d3 = vec32.z - vec3.z;
        double d4 = Math.sqrt(d * d + d3 * d3);
        float f = (float)Math.toDegrees(Math.atan2(d3, d)) - 90.0f;
        float f2 = (float)(-Math.toDegrees(Math.atan2(d2, d4)));
        CallSite callSite = ZkmStringPool.a("r", (long)1646687095992578892L, (long)l);
        f = this.normalizeAngle(f);
        
        float[] fArray2 = new float[2];
        fArray2[0] = f;
        fArray = fArray2;
        fArray2[1] = f2;
        if (ZkmStringPool.a("r", (long)1678024138991461885L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new String[1], (long)1490210787091728417L, (long)l);
        }
    
        return fArray;
    }

    @Override
    public Vec3 getRotationVector(float f, float f2) {
        double d = Math.toRadians(f);
        double d2 = Math.toRadians(f2);
        double d3 = -Math.sin(d) * Math.cos(d2);
        double d4 = -Math.sin(d2);
        double d5 = Math.cos(d) * Math.cos(d2);
        return new Vec3(d3, d4, d5);
    }

    @Override
    public float normalizeAngle(float f) {
        float f2;
        block5: {
            long l;
            block6: {
                l = a ^ 0x2DBD20777C99L;
                f %= 360.0f;
                CallSite callSite = ZkmStringPool.a("r", (long)-2860592799503106597L, (long)l);
                
                float f3 = f - 180.0f;
                f2 = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                if (callSite == null) break block5;
                if (f2 <= 0) break block6;
            
                f -= 360.0f;
            }
            
            float f4 = f - -180.0f;
            f2 = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
        
        }
        if (f2 < 0) {
            f += 360.0f;
        }
        return f;
    }

    @Override
    public Vec3 yawToVector(float f, double d) {
        double d2 = Math.toRadians(f);
        double d3 = -Math.sin(d2) * d;
        double d4 = Math.cos(d2) * d;
        return new Vec3(d3, 0.0, d4);
    }

    @Override
    public Vec3 getDirectionalSpeed(double d) {
        long l = a ^ 0x712DF8137D48L;
        long l2 = l ^ 0x1246F4C9B01EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l2;
        return ClientComponent94.c(objectArray);
    }

    @Override
    public double lerp(double d, double d2, double d3) {
        return d2 + (d3 - d2) * d;
    }

    @Override
    public float lerp(float f, float f2, float f3) {
        return f2 + (f3 - f2) * f;
    }

    @Override
    public Vec3 lerp(double d, Vec3 vec3, Vec3 vec32) {
        double d2 = this.lerp(d, vec3.x, vec32.x);
        double d3 = this.lerp(d, vec3.y, vec32.y);
        double d4 = this.lerp(d, vec3.z, vec32.z);
        return new Vec3(d2, d3, d4);
    }

    @Override
    public double bringCloser(double d, double d2, double d3) {
        long l = a ^ 0x617FCF64F707L;
        long l2 = l ^ 0x6F7D36DD737FL;
        Object[] objectArray = new Object[4];
        objectArray[3] = l2;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        return ClientComponent99.b(objectArray);
    }

    @Override
    public double clamp(double d, double d2, double d3) {
        return Mth.clamp((double)d, (double)d2, (double)d3);
    }

    @Override
    public int clamp(int n, int n2, int n3) {
        return Mth.clamp((int)n, (int)n2, (int)n3);
    }

    @Override
    public Vec3 clampToBox(Vec3 vec3, AABB aABB) {
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = vec3;
        return EntityHelper12.a(objectArray);
    }

    @Override
    public Vec3 closestPointToBox(Vec3 vec3, AABB aABB) {
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = vec3;
        return ClientComponent99.a(objectArray);
    }

    @Override
    public Vec3 normalize(Vec3 vec3) {
        Vec3 vec32;
        long l = a ^ 0x29B6B4E9C589L;
        double d = vec3.length();
        
        vec32 = d > 0.0 ? vec3.scale(1.0 / d) : Vec3.ZERO;
    
        return vec32;
    }

    @Override
    public double dotProduct(Vec3 vec3, Vec3 vec32) {
        return vec3.x * vec32.x + vec3.y * vec32.y + vec3.z * vec32.z;
    }

    @Override
    public Vec3 crossProduct(Vec3 vec3, Vec3 vec32) {
        double d = vec3.y * vec32.z - vec3.z * vec32.y;
        double d2 = vec3.z * vec32.x - vec3.x * vec32.z;
        double d3 = vec3.x * vec32.y - vec3.y * vec32.x;
        return new Vec3(d, d2, d3);
    }

    @Override
    public double distance(Vec3 vec3, Vec3 vec32) {
        return vec3.distanceTo(vec32);
    }

    @Override
    public double degreesToRadians(double d) {
        return Math.toRadians(d);
    }

    @Override
    public double radiansToDegrees(double d) {
        return Math.toDegrees(d);
    }

    @Override
    public double angleDifference(double d, double d2) {
        double d3;
        block7: {
            double d4;
            block6: {
                long l = a ^ 0x59A017BF4AFAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1283994163526005832L, (long)l);
                for (d4 = d2 - d; d4 > 180.0; d4 -= 360.0) {
                    
                    if (callSite != null) {
                        continue;
                    }
                    break block6;
                
                }
                while (d4 < -180.0) {
                    d3 = d4 + 360.0;
                    if (callSite != null) {
                        d4 = d3;
                        continue;
                    }
                    break block7;
                }
            }
            d3 = d4;
        }
        return d3;
    }

    @Override
    public Vec3 findClosestPointOnBox(AABB aABB, Vec3 vec3) {
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = aABB;
        return ClientComponent99.c(objectArray);
    }

    @Override
    public Vec3 getBestAimPoint(AABB aABB) {
        long l = a ^ 0x4F382F16ABCAL;
        long l2 = l ^ 0x1A3AF874A146L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = aABB;
        return ClientComponent99.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isPointInBox(Vec3 vec3, AABB aABB) {
        double d;
        block28: {
            CallSite callSite;
            long l;
            block32: {
                block31: {
                    block30: {
                        block29: {
                            block27: {
                                l = a ^ 0x3C10B0EE5445L;
                                callSite = ZkmStringPool.a("r", (long)-1112050815632501497L, (long)l);
                                
                                double d2 = vec3.x - aABB.minX;
                                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                if (callSite == null) break block27;
                            
                                {
                                    if (d < 0) break block28;
                                }
                                double d3 = vec3.x - aABB.maxX;
                                d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                            }
                            
                            if (callSite == null) break block29;
                        
                            {
                                if (d > 0) break block28;
                            }
                            double d4 = vec3.y - aABB.minY;
                            d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        }
                        
                        if (callSite == null) break block30;
                    
                        {
                            if (d < 0) break block28;
                        }
                        double d5 = vec3.y - aABB.maxY;
                        d = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    }
                    
                    if (callSite == null) break block31;
                
                    {
                        if (d > 0) break block28;
                    }
                    double d6 = vec3.z - aABB.minZ;
                    d = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                }
                
                if (callSite == null) break block32;
            
                {
                    if (d < 0) break block28;
                }
                double d7 = vec3.z - aABB.maxZ;
                d = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
            }
            
            if (callSite == null) return (boolean)d;
            if (d > 0) break block28;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    @Override
    public double fastSin(double d) {
        long l = a ^ 0x3B5CE71EBDFEL;
        long l2 = l ^ 0x5E224C4832EBL;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l2;
        return LongState17.b(objectArray);
    }

    @Override
    public double fastCos(double d) {
        long l = a ^ 0x2E4EEAACFC48L;
        long l2 = l ^ 0x73DE1F7EDFB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = d;
        objectArray[0] = l2;
        return LongState17.c(objectArray);
    }
}

