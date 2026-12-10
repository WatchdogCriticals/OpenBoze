/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent26
extends GuiHelper3
implements MinecraftAccessor {
    private final ModeOption m;
    private static final long n = 73243672523880L;
    private static final Map q = new HashMap(13);

    public ClientComponent26(ModeOption modeOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(modeOption, guiHelper4, d, d2, d3, d4);
        this.m = modeOption;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block70: {
            block69: {
                block68: {
                    block67: {
                        block62: {
                            block66: {
                                block65: {
                                    block64: {
                                        block63: {
                                            block61: {
                                                block60: {
                                                    block59: {
                                                        block58: {
                                                            block54: {
                                                                block57: {
                                                                    block56: {
                                                                        block55: {
                                                                            block71: {
                                                                                block53: {
                                                                                    var2_2 = (Long)var1_1[0];
                                                                                    var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                    var5_4 = (Integer)var1_1[2];
                                                                                    var6_5 = (Integer)var1_1[3];
                                                                                    var7_6 = ((Float)var1_1[4]).floatValue();
                                                                                    v0 = var2_2;
                                                                                    var8_7 = v0 ^ 132655825148184L;
                                                                                    var10_8 = v0 ^ 0L;
                                                                                    var12_9 = v0 ^ 113486771621336L;
                                                                                    var14_10 = v0 ^ 8426778396674L;
                                                                                    var16_11 = v0 ^ 50601404757792L;
                                                                                    var18_12 = v0 ^ 36967721219244L;
                                                                                    var20_13 = v0 ^ 62828401087593L;
                                                                                    var22_14 = v0 ^ 44896458790559L;
                                                                                    var24_15 = v0 ^ 114192525337358L;
                                                                                    var26_16 = v0 ^ 84668865612813L;
                                                                                    var28_17 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var2_2);
                                                                                    
                                                                                    v1 = new Object[1];
                                                                                    v1[0] = var20_13;
                                                                                    if (!this.m.d(v1)) ** GOTO lbl405
                                                                                    ** GOTO lbl29
                                                                                
                                                                                    v8 = true;
                                                                                    break block71;
                                                                                }
                                                                                v8 = false;
                                                                            }
                                                                            var29_18 = v8;
                                                                            
                                                                            this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var2_2);
                                                                            v9 = new Object[6];
                                                                            v9[5] = this.j;
                                                                            v9[4] = this.g;
                                                                            v9[3] = this.f;
                                                                            v9[2] = this.e;
                                                                            v9[1] = var14_10;
                                                                            v9[0] = this.d;
                                                                            FloatState5.g(v9);
                                                                            v10 = new Object[1];
                                                                            v10[0] = var22_14;
                                                                            v11 = ClientAccessor23.a(v10);
                                                                            v12 = this.b;
                                                                            v13 = this.d + 6.0 * ClientComponent26.a;
                                                                            v14 = this.e;
                                                                            v15 = this.g;
                                                                            v16 = var29_18 != false ? 0.5 : 0.25;
                                                                        
                                                                            v18 = new Object[1];
                                                                            v18[0] = var22_14;
                                                                            v19 = new Object[1];
                                                                            v19[0] = var8_7;
                                                                            v20 = new Object[5];
                                                                            v20[4] = var24_15;
                                                                            v20[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                                                                            v20[2] = v14 + v15 * v16 - ClientAccessor23.a(v18).h(v19) / 2.0;
                                                                            v20[1] = v13;
                                                                            v20[0] = v12;
                                                                            v11.j(v20);
                                                                            var30_19 = 0.0;
                                                                            
                                                                            v21 = new Object[1];
                                                                            v21[0] = var18_12;
                                                                            if (!this.m.b(v21)) break block54;
                                                                            ** GOTO lbl112
                                                                        
                                                                        }
                                                                        v25 = 18.0;
                                                                    }
                                                                    var32_20 = v23 / v25;
                                                                    var34_22 = this.d + this.f - ClientComponent26.a * 6.0 - var32_20;
                                                                    
                                                                    
                                                                    if (this.m.c(new Object[0])) {
                                                                    }
                                                                    ** GOTO lbl155
                                                                
                                                                    v28 = new Object[8];
                                                                    v28[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                                                                    v28[6] = var12_9;
                                                                    v28[5] = var32_20 / 2.0;
                                                                    v28[4] = 15;
                                                                    v28[3] = var32_20 * 5.0;
                                                                    v28[2] = var32_20;
                                                                    v28[1] = this.e + var32_20 * 2.0;
                                                                    v28[0] = var34_22;
                                                                    FloatState5.n(v28);
                                                                    break block57;
                                                                
                                                                    v33 = new Object[5];
                                                                    v33[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                                                                    v33[3] = var32_20;
                                                                    v33[2] = this.e + var32_20 * 6.0;
                                                                    v33[1] = var34_22;
                                                                    v33[0] = var26_16;
                                                                    FloatState5.p(v33);
                                                                }
                                                                var30_19 = ClientComponent26.a * 6.0 + var32_20 / 2.0;
                                                            }
                                                            var32_21 = 6;
                                                            
                                                            if (!var29_18) break block58;
                                                            v34 = new Object[1];
                                                            v34[0] = var22_14;
                                                            v35 = new Object[2];
                                                            v35[1] = this.b;
                                                            v35[0] = var16_11;
                                                            v36 = this.d + 6.0 * ClientComponent26.a + ClientAccessor23.a(v34).f(v35);
                                                            break block59;
                                                        
                                                        }
                                                        v36 = this.d;
                                                    }
                                                    var33_23 = v36;
                                                    
                                                    if (!var29_18) break block60;
                                                    v38 = new Object[1];
                                                    v38[0] = var22_14;
                                                    v39 = new Object[2];
                                                    v39[1] = this.b;
                                                    v39[0] = var16_11;
                                                    v40 = this.f - (6.0 * ClientComponent26.a + ClientAccessor23.a(v38).f(v39) + var30_19);
                                                    break block61;
                                                
                                                }
                                                v40 = this.f;
                                            }
                                            var35_24 = v40;
                                            
                                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)1480222299775705355L, (long)var2_2) == false) break block62;
                                            v42 = var33_23 + 6.0 * ClientComponent26.a;
                                            v43 = this.e;
                                            v44 = this.g;
                                            if (!var29_18) break block63;
                                            ** GOTO lbl241
                                        
                                        }
                                        v46 = 0.5;
                                    }
                                    
                                    v48 = v43 + v44 * v46 + ClientComponent26.a;
                                    v49 = var35_24 - 12.0 * ClientComponent26.a;
                                    v50 = this.g;
                                    if (!var29_18) break block65;
                                    ** GOTO lbl257
                                
                                }
                                v52 = 0.5;
                            }
                            v54 = new Object[8];
                            v54[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var2_2);
                            v54[6] = var12_9;
                            v54[5] = ClientComponent26.a * 4.0;
                            v54[4] = 15;
                            v54[3] = v50 * v52 - ClientComponent26.a * 2.0;
                            v54[2] = v49;
                            v54[1] = v48;
                            v54[0] = v42;
                            FloatState5.n(v54);
                            var32_21 = 10;
                        }
                        
                        v55 = new Object[1];
                        v55[0] = var22_14;
                        v56 = ClientAccessor23.a(v55);
                        v57 = "<";
                        v58 = var33_23 + (double)var32_21 * ClientComponent26.a;
                        v59 = this.e;
                        v60 = this.g;
                        v61 = var29_18 != false ? 0.5 : 0.75;
                    
                        
                        v63 = new Object[1];
                        v63[0] = var22_14;
                        v64 = new Object[1];
                        v64[0] = var8_7;
                        v65 = new Object[5];
                        v65[4] = var24_15;
                        v65[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
                        v65[2] = v59 + v60 * v61 - ClientAccessor23.a(v63).h(v64) / 2.0;
                        v65[1] = v58;
                        v65[0] = v57;
                        v56.j(v65);
                        v66 = new Object[1];
                        v66[0] = var22_14;
                        v67 = ClientAccessor23.a(v66);
                        v68 = this.m.a().name();
                        v69 = new Object[1];
                        v69[0] = var22_14;
                        v70 = new Object[2];
                        v70[1] = this.m.a().name();
                        v70[0] = var16_11;
                        v71 = var33_23 + var35_24 * 0.5 - ClientAccessor23.a(v69).f(v70) * 0.5;
                        v72 = this.e;
                        v73 = this.g;
                        if (!var29_18) break block67;
                        ** GOTO lbl334
                    
                    }
                    v75 = 0.75;
                }
                
                v77 = new Object[1];
                v77[0] = var22_14;
                v78 = new Object[1];
                v78[0] = var8_7;
                v79 = new Object[5];
                v79[4] = var24_15;
                v79[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v79[2] = v72 + v73 * v75 - ClientAccessor23.a(v77).h(v78) / 2.0;
                v79[1] = v71;
                v79[0] = v68;
                v67.j(v79);
                v80 = new Object[1];
                v80[0] = var22_14;
                v81 = ClientAccessor23.a(v80);
                v82 = ">";
                v83 = new Object[1];
                v83[0] = var22_14;
                v84 = new Object[2];
                v84[1] = ">";
                v84[0] = var16_11;
                v85 = var33_23 + var35_24 - (double)var32_21 * ClientComponent26.a - ClientAccessor23.a(v83).f(v84);
                v86 = this.e;
                v87 = this.g;
                if (!var29_18) break block69;
                ** GOTO lbl379
            
            }
            v89 = 0.75;
        }
        
        v91 = new Object[1];
        v91[0] = var22_14;
        v92 = new Object[1];
        v92[0] = var8_7;
        v93 = new Object[5];
        v93[4] = var24_15;
        v93[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
        v93[2] = v86 + v87 * v89 - ClientAccessor23.a(v91).h(v92) / 2.0;
        v93[1] = v85;
        v93[0] = v82;
        v81.j(v93);
        return;
lbl405:
        // 1 sources

        v94 = this;
    
        v94.g = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        block49: {
            block52: {
                block51: {
                    block50: {
                        block53: {
                            var2_2 = (Double)var1_1[0];
                            var4_3 = (Double)var1_1[1];
                            var6_4 = (Long)var1_1[2];
                            var8_5 = (Integer)var1_1[3];
                            v0 = var6_4;
                            var9_6 = v0 ^ 21182894296931L;
                            var11_7 = v0 ^ 135202893088832L;
                            var13_8 = v0 ^ 24574822483302L;
                            var15_9 = v0 ^ 53431551140041L;
                            var17_10 = v0 ^ 44134408863756L;
                            var19_11 = v0 ^ 14259630061534L;
                            var21_12 = v0 ^ 0L;
                            var23_13 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var6_4);
                            
                            v1 = new Object[1];
                            v1[0] = var17_10;
                            v2 = this.m.d(v1);
                        
                            {
                                if (!v2) break block49;
                                v8 = new Object[7];
                                v8[6] = this.g;
                                v8[5] = this.f;
                                v8[4] = var11_7;
                                v8[3] = this.e;
                                v8[2] = this.d;
                                v8[1] = var4_3;
                                v8[0] = var2_2;
                                v9 = ClientComponent26.f(v8);
                            }
                            if (!v9) break block49;
                            if (var8_5 != 0) break block52;
                            this.k.a(new Object[0]);
                            v10 = new Object[2];
                            v10[1] = this.m.a().toString();
                            v10[0] = var9_6;
                            var24_14 = this.m.a(v10);
                            
                            cfr_temp_0 = var2_2 - (this.d + this.f * 0.5);
                            v11 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        
                            {
                                if (v11 < 0) ** GOTO lbl-1000
                                v17 = this;
                            }
                            v18 = new Object[2];
                            v18[1] = var24_14 + 1;
                            v18[0] = var13_8;
                            if (!v17.g(v18)) break block53;
                            v19 = new Object[2];
                            v19[1] = var19_11;
                            v19[0] = ((Enum[])this.m.a().getClass().getEnumConstants())[var24_14 + 1];
                            this.m.a(v19);
                            break block51;
                        }
                        
                        v20 = new Object[2];
                        v20[1] = var19_11;
                        v20[0] = ((Enum[])this.m.a().getClass().getEnumConstants())[0];
                        this.m.a(v20);
                    
lbl-1000:
                        // 1 sources

                        {
                            v23 = this;
                        }
                        v24 = new Object[2];
                        v24[1] = var24_14 - 1;
                        v24[0] = var13_8;
                        
                        if (!v23.g(v24)) break block50;
                        v25 = new Object[2];
                        v25[1] = var19_11;
                        v25[0] = ((Enum[])this.m.a().getClass().getEnumConstants())[var24_14 - 1];
                        this.m.a(v25);
                        break block51;
                    
                    }
                    v28 = new Object[2];
                    v28[1] = var19_11;
                    v28[0] = ((Enum[])this.m.a().getClass().getEnumConstants())[((Enum[])this.m.a().getClass().getEnumConstants()).length - 1];
                    this.m.a(v28);
                }
                ClientComponent26.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            
            
            if (var8_5 != 1) break block49;
        
        
            {
                v34 = new Object[1];
                v34[0] = var15_9;
                if (!this.m.b(v34)) break block49;
            }
            this.k.a(new Object[0]);
            this.m.c(new Object[]{this.m.c(new Object[0]) == false});
            return true;
        }
        v35 = new Object[4];
        v35[3] = var8_5;
        v35[2] = var21_12;
        v35[1] = var4_3;
        v35[0] = var2_2;
        return super.a(v35);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            int n2 = (Integer)objectArray[1];
            l = ClientComponent26.n ^ l;
            callSite = ZkmStringPool.a("r", (long)-5495050832858307539L, (long)l);
            
            n = n2;
            if (callSite == null) break block7;
        
            {
                if (n > ((Enum[])this.m.a().getClass().getEnumConstants()).length - 1) return 0 != 0;
            }
            n = n2;
        }
        
        if (callSite == null) return n != 0;
        if (n < 0) return 0 != 0;
        return 1 != 0;
    
    }
}

