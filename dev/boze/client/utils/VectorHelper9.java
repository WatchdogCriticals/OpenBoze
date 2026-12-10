/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class VectorHelper9 {
    public final Vec3 a;
    public final ArrayList b;
    public final ArrayList c;
    public int d = 0;
    private static final long e = 30925182557738L;

    public VectorHelper9(Vec3 vec3) {
        this.a = vec3;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public void a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        this.b.add(vec3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        var2_2 = (Double)var1_1[0];
        var4_3 = (Double)var1_1[1];
        var6_4 = (Long)var1_1[2];
        var6_4 = VectorHelper9.e ^ var6_4;
        var9_5 = this.b.iterator();
        var8_6 = ZkmStringPool.a("r", (long)-8436769305145100835L, (long)var6_4);
        block24: while (true) {
            block29: {
                if (!var9_5.hasNext()) {
                    return;
                }
                var10_7 = (Vec3)var9_5.next();
                var11_8 = 0.0;
                
                v0 = this.c;
            
                {
                    if (v0.isEmpty()) break block29;
                }
                var13_9 = (Vec3)this.c.get(this.c.size() - 1);
                var11_8 -= var13_9.length();
            }
            var13_9 = var10_7;
            var14_10 = var10_7.normalize();
            var15_11 = false;
            while (true) {
                block32: {
                    block34: {
                        block33: {
                            block31: {
                                block30: {
                                    if (!(var13_9.length() > 0.0)) continue block24;
                                    
                                    
                                    if (var15_11) break block30;
                                
                                
                                    {
                                        cfr_temp_0 = var11_8 - var4_3;
                                        ** if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1)) >= 0) goto lbl44
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        var11_8 += var2_2;
                                    }
                                }
                                var11_8 = Mth.clamp((double)var11_8, (double)0.0, (double)var4_3);
                                var16_12 = var14_10.scale(var11_8);
                                
                                if (!(var16_12.length() >= var13_9.length())) break block31;
                            
                                var16_12 = var13_9;
                            }
                            
                            if (!(var11_8 > var2_2)) break block32;
                        
                            var19_14 = 0.0;
                            for (var17_13 = var11_8; var17_13 > 0.0; var19_14 += var17_13, var17_13 -= var2_2) {
                                
                                continue;
                            
                            }
                            
                            if (!(var19_14 > var13_9.length())) break block33;
                        
                            v10 = true;
                            break block34;
                        }
                        v10 = false;
                    }
                    var15_11 = v10;
                    
                    if (!var15_11) break block32;
                
                    var11_8 -= var2_2;
                    var11_8 = Math.max(var11_8, var2_2);
                    var16_12 = var14_10.scale(var11_8);
                    
                    if (!(var16_12.length() >= var13_9.length())) break block32;
                
                    var16_12 = var13_9;
                }
                this.c.add(var16_12);
                var13_9 = var13_9.subtract(var16_12);
            }
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Vec3 a(Object[] objectArray) {
        VectorHelper9 vectorHelper9;
        block5: {
            long l = (Long)objectArray[0];
            l = e ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)3367820229858005387L, (long)l);
            
            vectorHelper9 = this;
            if (callSite == null) return (Vec3)vectorHelper9;
        
            if (vectorHelper9.d < this.c.size()) break block5;
            return null;
        }
        vectorHelper9 = this.c.get(this.d++);
        return (Vec3)vectorHelper9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = e ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-1266104946845003430L, (long)l);
        
        n = this.d;
        if (callSite == null) return n != 0;
    
        if (n >= this.c.size() - 1) return 0 != 0;
        return 1 != 0;
    }
}

