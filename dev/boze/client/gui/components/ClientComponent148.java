/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BlockHelper10;
import dev.boze.client.utils.VectorHelper9;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent148
implements MinecraftAccessor {
    private static final long a = 60722110309824L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static VectorHelper9 a(Object[] var0) {
        block21: {
            var5_1 = (Long)var0[0];
            var7_2 = (ArrayList)var0[1];
            var1_3 = (Double)var0[2];
            var3_4 = (Double)var0[3];
            v0 = var5_1 = ClientComponent148.a ^ var5_1;
            var8_5 = v0 ^ 139600341624707L;
            var10_6 = v0 ^ 119392907760728L;
            var13_7 = new VectorHelper9(ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(0)}));
            var12_8 = ZkmStringPool.a("r", (long)-4568651466885660753L, (long)var5_1);
            var14_9 = ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(0)}).subtract(ClientComponent148.l.player.position());
            
            cfr_temp_0 = var14_9.length() - 0.01;
            v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        
            {
                if (v1 <= 0) break block21;
            }
            var13_7.a(new Object[]{var14_9});
        }
        
        v4 = var7_2.size();
    
        
        if (v4 < 2) {
            return var13_7;
        }
    
        var15_10 = ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(1)}).subtract(ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(0)}));
        for (var16_11 = 1; var16_11 < var7_2.size() - 1; ++var16_11) {
            var17_12 = ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(var16_11)});
            var18_13 = ClientComponent148.a(new Object[]{(BlockHelper10)var7_2.get(var16_11 + 1)});
            var19_14 = var18_13.subtract(var17_12);
            
            v7 = var15_10;
            v8 = var19_14;
        
            {
                v11 = new Object[3];
                v11[2] = var8_5;
                v11[1] = v8;
                v11[0] = v7;
                if (ClientComponent148.a(v11)) ** GOTO lbl60
            }
            var13_7.a(new Object[]{var15_10});
            var15_10 = var19_14;
            
            continue;
lbl60:
            // 1 sources

            v12 = var15_10;
            v13 = var19_14;
        
            var15_10 = v12.add(v13);
        }
        
        if (var15_10.length() > 0.0) {
            var13_7.a(new Object[]{var15_10});
        }
    
        v16 = new Object[3];
        v16[2] = var10_6;
        v16[1] = var3_4;
        v16[0] = var1_3;
        var13_7.b(v16);
        return var13_7;
    }

    private static Vec3 a(Object[] objectArray) {
        BlockHelper10 blockHelper10 = (BlockHelper10)((Object)objectArray[0]);
        return new Vec3((double)blockHelper10.getX() + 0.5, (double)blockHelper10.getY(), (double)blockHelper10.getZ() + 0.5);
    }

    private static boolean a(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                Vec3 vec3 = (Vec3)objectArray[0];
                Vec3 vec32 = (Vec3)objectArray[1];
                long l = (Long)objectArray[2];
                l = a ^ l;
                Vec3 vec33 = vec3.normalize();
                Vec3 vec34 = vec32.normalize();
                CallSite callSite = ZkmStringPool.a("r", (long)-9017426376665121300L, (long)l);
                
                double d2 = vec33.dot(vec34) - 0.99;
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite == null) break block2;
                if (d <= 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }
}

