/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  org.joml.Vector3d
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3d;

public class ClientComponent106
implements MinecraftAccessor {
    private static final long a = 33673318687286L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vector3d a(Object[] var0) {
        block18: {
            block19: {
                var1_1 = (LivingEntity)var0[0];
                var3_2 = (Long)var0[1];
                var2_3 = (Integer)var0[2];
                var5_4 = (Vector3d)var0[3];
                var3_2 = ClientComponent106.a ^ var3_2;
                var6_5 = ZkmStringPool.a("r", (long)3626082539769424192L, (long)var3_2);
                
                v0 = var1_1.getDeltaMovement().length();
                v1 = 0.0;
                if (var6_5 == null) break block18;
            
                {
                    if (v0 != v1) break block19;
                    return var5_4.set(0.0, 0.0, 0.0);
                }
            }
            v0 = var1_1.getX();
            v1 = var1_1.xo;
        }
        var7_6 = v0 - v1;
        var9_7 = var1_1.getY() - var1_1.yo;
        var11_8 = var1_1.getZ() - var1_1.zo;
        var13_9 = 0.0;
        var15_10 = 0.0;
        var17_11 = 0.0;
        var19_12 = 0;
        do {
            block20: {
                block23: {
                    block21: {
                        block24: {
                            block22: {
                                if (var19_12 >= var2_3) return var5_4.set(var1_1.getX() + var13_9, var1_1.getY() + var15_10, var1_1.getZ() + var17_11);
                                var20_13 = var13_9 + var7_6;
                                var22_14 = var15_10 + var9_7;
                                var24_15 = var17_11 + var11_8;
                                
                                v4 = var6_5;
                                if (var3_2 < 0L) continue;
                                if (v4 == null) break block20;
                            
                                {
                                    if (ClientComponent106.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(var20_13, var22_14, var24_15))) break block21;
                                    v8 = ClientComponent106.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(0.0, var22_14, 0.0));
                                    if (var6_5 == null) break block22;
                                }
                                if (!v8) ** GOTO lbl58
                                var20_13 = var13_9;
                                var24_15 = var17_11;
                                
                                if (var3_2 <= 0L) break block23;
                                break block21;
lbl58:
                                // 1 sources

                                v8 = ClientComponent106.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(var20_13, 0.0, var22_14));
                            
                            }
                            if (!v8) break block24;
                            var22_14 = var15_10;
                            if (var3_2 < 0L) break block23;
                            if (var6_5 != null) break block21;
                        }
                        var20_13 = var13_9;
                        var22_14 = var15_10;
                        var24_15 = var17_11;
                    }
                    var13_9 = var20_13;
                    var15_10 = var22_14;
                    var17_11 = var24_15;
                    var9_7 -= 0.0784;
                }
                ++var19_12;
            }
            v4 = var6_5;
        } while (v4 != null);
        return var5_4.set(var1_1.getX() + var13_9, var1_1.getY() + var15_10, var1_1.getZ() + var17_11);
    }
}

