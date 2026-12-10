/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState15;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent111
implements MinecraftAccessor {
    private final float[] a = new float[20];
    private final int[] b = new int[20];
    private int c = 0;
    private long d = -1L;
    private int e = 0;
    private static final long f = 55736778504782L;
    private static final Map i = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block25: {
            block26: {
                block24: {
                    var4_2 = (Integer)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var5_4 = (var2_3 = ClientComponent111.f ^ var2_3) ^ 99288535100024L;
                    var8_5 = System.currentTimeMillis();
                    var7_6 = ZkmStringPool.a("r", (long)-2260491336853646239L, (long)var2_3);
                    
                    cfr_temp_0 = this.d - 0L;
                    v0 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                
                    {
                        if (v0 == false) break block24;
                        cfr_temp_1 = var8_5 - this.d - 0L;
                        ** if ((cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) <= 0) goto lbl30
                    }
lbl-1000:
                    // 1 sources

                    {
                        v5 = new Object[1];
                        v5[0] = var5_4;
                        this.b(v5);
                    }
                }
                
                cfr_temp_2 = this.d - 0L;
                v6 = cfr_temp_2 == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
            
                if (v6 != false) {
                    var10_7 = var8_5 - this.d;
                    var11_8 = this.c % this.a.length;
                    
                    this.a[var11_8] = var10_7;
                    this.b[var11_8] = var4_2;
                    v8 = this;
                    if (var2_3 < 0L) break block25;
                
                    {
                        if (v8.e >= this.a.length) break block26;
                    }
                    ++this.e;
                }
            }
            ++this.c;
            v8 = this;
        }
        
        v8.d = var8_5;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(Object[] var1_1) {
        block40: {
            var2_2 = (Long)var1_1[0];
            var2_2 = ClientComponent111.f ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)-6513261908735504036L, (long)var2_2);
            
            cfr_temp_0 = this.d - -1L;
            v0 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
        
            {
                if (v0 == false) break block40;
                cfr_temp_1 = System.currentTimeMillis() - this.d - 1000L;
                ** if ((cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) <= 0) goto lbl24
            }
lbl23:
            // 1 sources

            return 0.0f;
        }
        
        if (this.e < 1) {
            return 0.0f;
        }
    
        var5_4 = 0.0f;
        var6_5 = 0;
        var7_6 = 0;
        for (var8_7 = 0; var8_7 < Math.min(this.e, this.a.length); ++var8_7) {
            block41: {
                var9_9 = (this.c - 1 - var8_7) % this.a.length;
                
                
                v6 = var9_9;
            
            
                {
                    if (v6 >= 0) break block41;
                }
                var9_9 = var9_9 + this.a.length;
            }
            var10_11 = this.a[var9_9];
            var11_12 = this.b[var9_9];
            
            
            if (!(var10_11 > 0.0f)) continue;
        
        
            {
                if (var11_12 <= 0) continue;
            }
            var5_4 += var10_11;
            var6_5 += var11_12;
            ++var7_6;
        }
        
        
        if (var7_6 < true) return 0.0f;
    
    
        {
            cfr_temp_2 = var5_4 - 0.0f;
            v16 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
        }
        
        if (v16 <= 0) {
            return 0.0f;
        }
    
        var8_8 = var5_4 / 1000.0f;
        var9_10 = (float)var6_5 / var8_8;
        v18 = new Object[2];
        v18[1] = 1;
        v18[0] = Float.valueOf(var9_10);
        return LongState15.a(v18);
    }

    public void b(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            int n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)-5721972966392937385L, (long)l);
            block2: while (n < this.a.length) {
                
                this.a[n] = 0.0f;
                this.b[n] = 0;
                ++n;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            
            }
            this.c = 0;
            this.d = 0L;
            this.e = 0;
        }
    }
}

