/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  org.joml.Vector3d
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.render.Trails;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.util.Mth;
import org.joml.Vector3d;

public class ModuleHelper3 {
    public final List a;
    private final List b;
    public int c;
    public final Trails d;
    private static final long e = 79763216592909L;

    public ModuleHelper3(Trails trails) {
        Trails trails2 = trails;
        Objects.requireNonNull(trails2);
        this.d = trails2;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = -1;
    }

    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = e ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-1357194279189748047L, (long)l);
            block2: while (iterator.hasNext()) {
                Vector3d vector3d = (Vector3d)iterator.next();
                
                this.d.F.a(new Object[]{vector3d});
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == false) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l <= 0L);
                break;
            
            }
            this.a.clear();
            this.b.clear();
            this.c = -1;
        }
    }

    private void b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        this.a.add(vector3d);
        this.b.add(System.currentTimeMillis());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        block39: {
            var6_2 = (RenderHelper)var1_1[0];
            var4_3 = (StringState9)var1_1[1];
            var5_4 = (Boolean)var1_1[2];
            var2_5 = (Long)var1_1[3];
            v0 = var2_5 = ModuleHelper3.e ^ var2_5;
            var7_6 = v0 ^ 34929534018562L;
            var9_7 = v0 ^ 79051892589129L;
            var11_8 = v0 ^ 90389585979923L;
            var13_9 = v0 ^ 87415062128619L;
            var15_10 = v0 ^ 127312493866315L;
            var17_11 = ZkmStringPool.a("r", (long)3769700636011096076L, (long)var2_5);
            
            v1 = this.a.size();
            if (var17_11 != false) break block39;
            if (v1 == 0) {
                return;
            }
        
            v1 = 1;
        }
        var18_12 = v1;
        do {
            block48: {
                block47: {
                    block43: {
                        block46: {
                            block44: {
                                block45: {
                                    block42: {
                                        block40: {
                                            block41: {
                                                block49: {
                                                    block50: {
                                                        block51: {
                                                            if (var18_12 >= this.a.size()) return;
                                                            var19_13 = 0.0f;
                                                            var20_14 = 0.0f;
                                                            
                                                            v3 = this.c;
                                                            if (var2_5 <= 0L) break block40;
                                                            v4 = -1;
                                                            if (var17_11 != false) break block41;
                                                        
                                                            {
                                                                if (v3 == v4) ** GOTO lbl77
                                                                if (this.b.size() <= var18_12) break block42;
                                                            }
                                                            v11 = (float)(System.currentTimeMillis() - (Long)this.b.get(var18_12 - 1)) / (this.d.B.a(new Object[0]).floatValue() * 1000.0f);
                                                            if (var2_5 <= 0L) break block49;
                                                            v12 = 1.0f;
                                                            if (var2_5 <= 0L) break block50;
                                                            if (!(v11 > v12)) break block51;
                                                            this.a.remove(var18_12 - 1);
                                                            this.b.remove(var18_12 - 1);
                                                            break block47;
                                                        }
                                                        var19_13 = Mth.clamp((float)((float)(System.currentTimeMillis() - (Long)this.b.get(var18_12 - 1)) / (this.d.B.a(new Object[0]).floatValue() * 1000.0f)), (float)0.0f, (float)1.0f);
                                                        v13 = System.currentTimeMillis() - (Long)this.b.get(var18_12);
                                                        v12 = this.d.B.a(new Object[0]).floatValue() * 1000.0f;
                                                    }
                                                    v11 = Mth.clamp((float)(v13 / v12), (float)0.0f, (float)1.0f);
                                                }
                                                var20_14 = v11;
                                                
                                                block52: {
                                                    v14 /* !! */  = (int)var17_11;
                                                    if (var2_5 > 0L) {
                                                        if (v14 /* !! */  == 0) break block42;
                                                    }
                                                    break block52;
lbl77:
                                                    // 2 sources

                                                    v14 /* !! */  = var18_12;
                                                }
                                                v4 = 1;
                                            
                                            }
                                            var19_13 = (float)(v14 /* !! */  - v4) / (float)this.a.size();
                                            v3 = var18_12;
                                        }
                                        var20_14 = (float)v3 / (float)this.a.size();
                                    }
                                    if (!var5_4) ** GOTO lbl195
                                    var22_16 = var4_3.b;
                                    
                                    v16 = var17_11;
                                    if (var2_5 < 0L) ** GOTO lbl220
                                    if (v16 != false) break block43;
                                    if (var22_16 instanceof ISO88591CryptoHelper2) {
                                    }
                                    ** GOTO lbl195
                                
                                    var21_15 = (ISO88591CryptoHelper2)var22_16;
                                    var22_17 = var19_13 * var21_15.g * 2.5f % 1.0f;
                                    var23_18 = var20_14 * var21_15.g * 2.5f % 1.0f;
                                    v18 = new Object[2];
                                    v18[1] = var15_10;
                                    v18[0] = Float.valueOf(var22_17);
                                    var24_19 = var21_15.b(v18);
                                    v19 = new Object[2];
                                    v19[1] = var15_10;
                                    v19[0] = Float.valueOf(var23_18);
                                    var25_20 = var21_15.b(v19);
                                    
                                    v20 = new Object[1];
                                    v20[0] = var9_7;
                                    this.d.H.a(v20);
                                    v21 = new Object[1];
                                    v21[0] = var11_8;
                                    this.d.H.b.h(v21);
                                    v22 = this.d.H;
                                    v23 = new Object[12];
                                    v23[11] = Float.valueOf(var4_3.c);
                                    v23[10] = Float.valueOf(var4_3.c);
                                    v23[9] = var25_20;
                                    v23[8] = var24_19;
                                    v23[7] = ((Vector3d)this.a.get((int)var18_12)).z;
                                    v23[6] = ((Vector3d)this.a.get((int)var18_12)).y;
                                    v23[5] = ((Vector3d)this.a.get((int)var18_12)).x;
                                    v23[4] = var13_9;
                                    v23[3] = ((Vector3d)this.a.get((int)(var18_12 - 1))).z;
                                    v23[2] = ((Vector3d)this.a.get((int)(var18_12 - 1))).y;
                                    v23[1] = ((Vector3d)this.a.get((int)(var18_12 - 1))).x;
                                    v24 = v23;
                                    v23[0] = this.d.H.b;
                                    if (var2_5 <= 0L) break block44;
                                    v22.w(v24);
                                    v22 = this.d.I;
                                    if (var17_11 != false) break block45;
                                
                                    {
                                        if (v22 == null) break block46;
                                    }
                                    v27 = new Object[1];
                                    v27[0] = var9_7;
                                    this.d.I.a(v27);
                                    v28 = new Object[1];
                                    v28[0] = var11_8;
                                    this.d.I.b.h(v28);
                                    v22 = this.d.I;
                                }
                                v29 = new Object[12];
                                v29[11] = Float.valueOf(var4_3.c);
                                v29[10] = Float.valueOf(var4_3.c);
                                v29[9] = var25_20;
                                v29[8] = var24_19;
                                v29[7] = ((Vector3d)this.a.get((int)var18_12)).z;
                                v29[6] = ((Vector3d)this.a.get((int)var18_12)).y;
                                v29[5] = ((Vector3d)this.a.get((int)var18_12)).x;
                                v29[4] = var13_9;
                                v29[3] = ((Vector3d)this.a.get((int)(var18_12 - 1))).z;
                                v29[2] = ((Vector3d)this.a.get((int)(var18_12 - 1))).y;
                                v29[1] = ((Vector3d)this.a.get((int)(var18_12 - 1))).x;
                                v24 = v29;
                                v29[0] = this.d.I.b;
                            }
                            v22.w(v24);
                        }
                        
                        if (var2_5 <= 0L) break block43;
                        if (var17_11 == false) break block47;
lbl195:
                        // 3 sources

                        v30 = new Object[10];
                        v30[9] = Float.valueOf(1.0f - var20_14);
                        v30[8] = Float.valueOf(1.0f - var19_13);
                        v30[7] = var4_3.b;
                        v30[6] = ((Vector3d)this.a.get((int)var18_12)).z;
                        v30[5] = var7_6;
                        v30[4] = ((Vector3d)this.a.get((int)var18_12)).y;
                        v30[3] = ((Vector3d)this.a.get((int)var18_12)).x;
                        v30[2] = ((Vector3d)this.a.get((int)(var18_12 - 1))).z;
                        v30[1] = ((Vector3d)this.a.get((int)(var18_12 - 1))).y;
                        v30[0] = ((Vector3d)this.a.get((int)(var18_12 - 1))).x;
                        this.d.H.p(v30);
                    
                    }
                    
                    v16 = var17_11;
lbl220:
                    // 2 sources

                    if (var2_5 < 0L) continue;
                    if (v16 != false) break block48;
                
                    {
                        if (this.d.I == null) break block47;
                    }
                    v34 = new Object[10];
                    v34[9] = Float.valueOf(1.0f - var20_14);
                    v34[8] = Float.valueOf(1.0f - var19_13);
                    v34[7] = var4_3.b;
                    v34[6] = ((Vector3d)this.a.get((int)var18_12)).z;
                    v34[5] = var7_6;
                    v34[4] = ((Vector3d)this.a.get((int)var18_12)).y;
                    v34[3] = ((Vector3d)this.a.get((int)var18_12)).x;
                    v34[2] = ((Vector3d)this.a.get((int)(var18_12 - 1))).z;
                    v34[1] = ((Vector3d)this.a.get((int)(var18_12 - 1))).y;
                    v34[0] = ((Vector3d)this.a.get((int)(var18_12 - 1))).x;
                    this.d.I.p(v34);
                }
                ++var18_12;
            }
            v16 = var17_11;
        } while (v16 == false);
    }
}

