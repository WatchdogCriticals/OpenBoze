/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.LinkedList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;

public class ClientComponent54
implements MinecraftAccessor {
    private LinkedList a = new LinkedList();
    private static final long b = 128087228547360L;

    /*
     * Unable to fully structure code
     */
    public void a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = ClientComponent54.b ^ var2_2;
        var4_3 = ZkmStringPool.a("r", (long)-9021086554942225256L, (long)var2_2);
        while (!this.a.isEmpty()) {
            ((Runnable)this.a.poll()).run();
lbl7:
            // 2 sources

            ** while (var4_3 == false)
lbl8:
            // 1 sources

        }
lbl9:
        // 2 sources

        if (var2_2 < 0L) ** GOTO lbl7
    }

    public void b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = vec3;
        ClientComponent54 clientComponent54 = this;
        this.a.add(() -> {
            long l = b ^ 0x465FF26E42DBL;
            long l2 = l ^ 0x6BC32FCE004DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = vec32;
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5011316802124553870L, (long)l);
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (Vec3)var1_1[1];
        var2_2 = ClientComponent54.b ^ var2_2;
        var6_4 = ClientComponent54.l.level.entitiesForRendering().iterator();
        var5_5 = ZkmStringPool.a("r", (long)4946918468766150639L, (long)var2_2);
        while (var6_4.hasNext()) {
            block21: {
                block25: {
                    block24: {
                        block23: {
                            block22: {
                                block20: {
                                    var7_6 = (Entity)var6_4.next();
                                    
                                    v0 = var7_6 instanceof EndCrystal;
                                    if (var5_5 != false) break block20;
                                
                                    {
                                        if (v0 == 0) break block21;
                                        v4 = var7_6;
                                        v5 = var5_5;
                                        if (var2_2 <= 0L) ** GOTO lbl34
                                        if (v5 != false) break block22;
                                    }
                                    cfr_temp_0 = v4.position().distanceTo(var4_3) - 6.0;
                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                }
                                if (v0 > 0) break block21;
                                v4 = var7_6;
                            }
                            
                            v5 = var5_5;
lbl34:
                            // 2 sources

                            if (v5 != false) break block23;
                            if (v4 == null) break block21;
                        
                            v4 = var7_6;
                        }
                        var8_7 = (IEndCrystalEntity)v4;
                        
                        v7 = var5_5;
                        if (var2_2 >= 0L) {
                            if (v7 != false) break block24;
                        }
                        ** GOTO lbl59
                    
                        {
                            if (!((double)(System.currentTimeMillis() - var8_7.getLastAttackTime()) > ZkmStringPool.a("r", (Object)new Object[0], (long)5153072103788860133L, (long)var2_2).c.a)) ** GOTO lbl60
                        }
                        var8_7.setHitsSinceLastAttack(1);
                    }
                    
                    if (var2_2 < 0L) break block25;
                    v7 = var5_5;
lbl59:
                    // 2 sources

                    if (v7 == false) break block25;
lbl60:
                    // 2 sources

                    var8_7.setHitsSinceLastAttack(var8_7.getHitsSinceLastAttack() + 1);
                
                }
                var8_7.setLastAttackTime(System.currentTimeMillis());
            }
            if (var5_5 == false) continue;
        }
    }
}

