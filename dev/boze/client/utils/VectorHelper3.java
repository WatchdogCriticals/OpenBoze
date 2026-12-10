/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.DataRecord25;
import dev.boze.client.utils.state.LongState22;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class VectorHelper3 {
    private static final long a = 117983865125836L;

    public static Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LongState22 longState22 = (LongState22)objectArray[1];
        l = a ^ l;
        double d = Math.toRadians((double)ZkmStringPool.a("\u00fd", (Object)longState22, (long)-7661863592988046591L, (long)l));
        double d2 = Math.toRadians((double)ZkmStringPool.a("\u00fd", (Object)longState22, (long)-7625077000478523522L, (long)l));
        double d3 = Math.cos(d2);
        return new Vec3(-Math.sin(d) * d3, -Math.sin(d2), Math.cos(d) * d3);
    }

    public static LongState22 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = vec3.normalize();
        double d = Math.sqrt(vec32.x * vec32.x + vec32.z * vec32.z);
        return new LongState22(Math.toDegrees(Math.atan2(-vec32.x, vec32.z)), Math.toDegrees(Math.atan2(-vec32.y, d)));
    }

    public static Vec3 b(Object[] objectArray) {
        LongState22 longState22 = (LongState22)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l2 = (l = a ^ l) ^ 0x7979DB4F6349L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = longState22;
        objectArray2[0] = l2;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)5621153312889565274L, (long)l).scale(1.5).add(vec3);
    }

    public static Vec3 c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LongState22 longState22 = (LongState22)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        Vec3 vec32 = (Vec3)objectArray[3];
        long l2 = (l = a ^ l) ^ 0x3652D4B822F1L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = longState22;
        objectArray2[0] = l2;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)1133242500878545378L, (long)l).add(vec32).scale(1.5).add(vec3);
    }

    public static Vec3 d(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        return vec3.add(0.0, -0.03, 0.0).scale((double)0.99f);
    }

    public static Vec3 e(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        return vec3.scale(1.0101010003706326).add(0.0, 0.03, 0.0);
    }

    public static Vec3 f(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        l = a ^ l;
        
        if (n <= 0) {
            return vec3;
        }
    
        double d = 0.99f;
        double d2 = Math.pow(d, n);
        double d3 = d * (1.0 - d2) / (1.0 - d);
        double d4 = d / (1.0 - d) * ((double)n - d3);
        return vec3.add(vec32.scale(d3)).add(0.0, -0.03 * d4, 0.0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static Vec3 g(Object[] var0) {
        block3: {
            var4_1 = (Vec3)var0[0];
            var1_2 = (Long)var0[1];
            var3_3 = (Integer)var0[2];
            var1_2 = VectorHelper3.a ^ var1_2;
            var6_4 = var4_1;
            var7_5 = 0;
            var5_6 = ZkmStringPool.a("r", (long)5081477394981283249L, (long)var1_2);
            while (var7_5 < var3_3) {
                v0 /* !! */  = ZkmStringPool.a("r", (Object)new Object[]{var6_4}, (long)5170284045763564756L, (long)var1_2);
                if (var5_6 != false) {
                    var6_4 = v0 /* !! */ ;
                    ++var7_5;
lbl14:
                    // 2 sources

                    ** while (var5_6 == false)
lbl15:
                    // 1 sources

                    continue;
                }
                break block3;
            }
lbl17:
            // 2 sources

            if (var1_2 < 0L) ** GOTO lbl14
            v0 /* !! */  = var6_4;
        }
        return v0 /* !! */ ;
    }

    public static double a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return Math.max(0.0f, Math.min(0.3f, (float)(n - 2) / 20.0f));
    }

    public static DataRecord25 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        l = a ^ l;
        double d2 = 0.15625;
        return ZkmStringPool.a("\u00fd", (Object)new DataRecord25(vec3.x - d2, vec3.y + -0.15, vec3.z - d2, vec3.x + d2, vec3.y + -0.15 + 0.3125, vec3.z + d2), (double)d, (long)-6737042807108640813L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List a(Object[] objectArray) {
        ArrayList<Vec3> arrayList;
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        l = a ^ l;
        ArrayList<Vec3> arrayList2 = new ArrayList<Vec3>(n + 1);
        Vec3 vec33 = vec3;
        CallSite callSite = ZkmStringPool.a("r", (long)-6631634788140389479L, (long)l);
        Object object = vec32;
        arrayList2.add(vec33);
        CallSite callSite2 = callSite;
        int n2 = 0;
        block2: while (n2 < n) {
            object = ZkmStringPool.a("r", (Object)new Object[]{object}, (long)-6830326787458681002L, (long)l);
            vec33 = vec33.add(object);
            
            do {
                if (l >= 0L) {
                    arrayList = arrayList2;
                    if (callSite2 != false) return arrayList;
                    arrayList.add(vec33);
                    ++n2;
                }
                if (callSite2 == false) continue block2;
            } while (l < 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List b(Object[] objectArray) {
        ArrayList<Vec3> arrayList;
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        l = a ^ l;
        ArrayList<Vec3> arrayList2 = new ArrayList<Vec3>(n + 1);
        Vec3 vec33 = vec3;
        CallSite callSite = ZkmStringPool.a("r", (long)-2376504600580417686L, (long)l);
        arrayList2.add(vec33);
        int n2 = 0;
        CallSite callSite2 = callSite;
        block2: while (n2 < n) {
            vec33 = vec33.add(vec32);
            
            do {
                if (l > 0L) {
                    arrayList = arrayList2;
                    if (callSite2 != false) return arrayList;
                    arrayList.add(vec33);
                    ++n2;
                }
                if (callSite2 == false) continue block2;
            } while (l <= 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }
}

