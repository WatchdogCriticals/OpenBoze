/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent102
implements MinecraftAccessor {
    private static final long a = 125638608129384L;

    public static Vec3 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return entity.position().add(0.0, (double)entity.getEyeHeight(entity.getPose()), 0.0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static float[] a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        Vec3 vec3;
        block5: {
            block6: {
                vec3 = (Vec3)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = a ^ l2) ^ 0x31EFA1866015L;
                CallSite callSite = ZkmStringPool.a("r", (long)3405417973996778576L, (long)l2);
                
                localPlayer = ClientComponent102.l.player;
                if (callSite == null) break block5;
            
                if (localPlayer != null) break block6;
                return new float[]{0.0f, 0.0f};
            }
            localPlayer = ClientComponent102.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = vec3;
        objectArray2[0] = ClientComponent102.a(new Object[]{localPlayer});
        return ClientComponent102.b(objectArray2);
    }

    /*
     * Unable to fully structure code
     */
    public static float[] b(Object[] var0) {
        block7: {
            var3_1 = (Vec3)var0[0];
            var4_2 = (Vec3)var0[1];
            var1_3 = (Long)var0[2];
            var1_3 = ClientComponent102.a ^ var1_3;
            var6_4 = var4_2.x - var3_1.x;
            var8_5 = (var4_2.y - var3_1.y) * -1.0;
            var10_6 = var4_2.z - var3_1.z;
            var12_7 = Mth.sqrt((float)((float)(var6_4 * var6_4 + var10_6 * var10_6)));
            var5_8 = ZkmStringPool.a("r", (long)-4449773920684140243L, (long)var1_3);
            var14_9 = (float)Mth.wrapDegrees((double)(Math.toDegrees(Math.atan2(var10_6, var6_4)) - 90.0));
            var15_10 = (float)Mth.wrapDegrees((double)Math.toDegrees(Math.atan2(var8_5, var12_7)));
            
            if (var15_10 > 90.0f) {
            }
            ** GOTO lbl22
        
            var15_10 = 90.0f;
            
            break block7;
lbl22:
            // 1 sources

            cfr_temp_0 = var15_10 - -90.0f;
            v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
        
            
            if (v1 >= 0) break block7;
        
            var15_10 = -90.0f;
        }
        return new float[]{var14_9, var15_10};
    }
}

