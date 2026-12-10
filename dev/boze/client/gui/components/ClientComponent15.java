/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.popups.MinPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState15;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent15
extends GuiHelper3
implements MinecraftAccessor {
    private final RangeSliderOption m;
    private int n = -1;
    private double o = 0.0;

    public ClientComponent15(RangeSliderOption rangeSliderOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(rangeSliderOption, guiHelper4, d, d2, d3, d4);
        this.m = rangeSliderOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block41: {
            block40: {
                var4_2 = (Long)var1_1[0];
                var3_3 = (GuiGraphicsExtractor)var1_1[1];
                var7_4 = (Integer)var1_1[2];
                var2_5 = (Integer)var1_1[3];
                var6_6 = ((Float)var1_1[4]).floatValue();
                v0 = var4_2;
                var8_7 = v0 ^ 132655825148184L;
                var10_8 = v0 ^ 0L;
                var12_9 = v0 ^ 75380555541093L;
                var14_10 = v0 ^ 129171557723844L;
                var16_11 = v0 ^ 113486771621336L;
                var18_12 = v0 ^ 8426778396674L;
                var20_13 = v0 ^ 50601404757792L;
                var22_14 = v0 ^ 36967721219244L;
                var24_15 = v0 ^ 62828401087593L;
                var26_16 = v0 ^ 44896458790559L;
                var28_17 = v0 ^ 114192525337358L;
                var30_18 = v0 ^ 84668865612813L;
                var32_19 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var4_2);
                
                v1 = this;
            
                {
                    v6 = new Object[1];
                    v6[0] = var24_15;
                    if (!v1.m.d(v6)) ** GOTO lbl327
                    v7 = new Object[1];
                    v7[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var4_2) + 4);
                    this.g = ClientComponent15.a(v7);
                    v8 = new Object[5];
                    v8[4] = Float.valueOf(var6_6);
                    v8[3] = var2_5;
                    v8[2] = var7_4;
                    v8[1] = var3_3;
                    v8[0] = var10_8;
                    super.a(v8);
                    this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var4_2);
                    v9 = new Object[6];
                    v9[5] = this.j;
                    v9[4] = this.g;
                    v9[3] = this.f;
                    v9[2] = this.e;
                    v9[1] = var18_12;
                    v9[0] = this.d;
                    FloatState5.g(v9);
                    v10 = new Object[1];
                    v10[0] = var26_16;
                    v11 = new Object[1];
                    v11[0] = var26_16;
                    v12 = new Object[1];
                    v12[0] = var8_7;
                    v13 = new Object[5];
                    v13[4] = var28_17;
                    v13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                    v13[2] = this.e + this.g * 0.33 - ClientAccessor23.a(v11).h(v12) / 2.0;
                    v13[1] = this.d + 6.0 * ClientComponent15.a;
                    v13[0] = this.b;
                    ClientAccessor23.a(v10).j(v13);
                    this.o = 0.0;
                    v14 = this;
                }
                v15 = new Object[1];
                v15[0] = var22_14;
                if (v14.m.b(v15)) {
                    block39: {
                        block38: {
                            var33_20 = this.g / 18.0;
                            var35_22 = this.d + this.f - ClientComponent15.a * 6.0 - var33_20;
                            
                            
                            if (!this.m.c(new Object[0])) break block38;
                        
                            v17 = new Object[8];
                            v17[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                            v17[6] = var16_11;
                            v17[5] = var33_20 / 2.0;
                            v17[4] = 15;
                            v17[3] = var33_20 * 5.0;
                            v17[2] = var33_20;
                            v17[1] = this.e + var33_20 * 2.0;
                            v17[0] = var35_22;
                            FloatState5.n(v17);
                            break block39;
                        
                        }
                        v20 = new Object[5];
                        v20[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v20[3] = var33_20;
                        v20[2] = this.e + var33_20 * 2.0;
                        v20[1] = var35_22;
                        v20[0] = var30_18;
                        FloatState5.p(v20);
                        v21 = new Object[5];
                        v21[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v21[3] = var33_20;
                        v21[2] = this.e + var33_20 * 4.0;
                        v21[1] = var35_22;
                        v21[0] = var30_18;
                        FloatState5.p(v21);
                        v22 = new Object[5];
                        v22[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v22[3] = var33_20;
                        v22[2] = this.e + var33_20 * 6.0;
                        v22[1] = var35_22;
                        v22[0] = var30_18;
                        FloatState5.p(v22);
                    }
                    this.o = ClientComponent15.a * 6.0 + var33_20 / 2.0;
                }
                var33_21 = new DecimalFormat("#.###");
                v23 = new Object[1];
                v23[0] = var12_9;
                var34_24 = var33_21.format(this.m.a()[this.m.a(v23)]);
                
                v24 = new Object[1];
                v24[0] = var12_9;
                cfr_temp_0 = this.m.a()[this.m.a(v24)] - 0.0;
                v25 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            
                {
                    if (v25 < 0) break block40;
                    v29 = var34_24.startsWith("-");
                }
                if (v29) {
                    var34_24 = var34_24.substring(1);
                }
            }
            v30 = new Object[1];
            v30[0] = var14_10;
            var35_23 = var33_21.format(this.m.a()[this.m.b(v30)]);
            
            v31 = new Object[1];
            v31[0] = var14_10;
            cfr_temp_1 = this.m.a()[this.m.b(v31)] - 0.0;
            v32 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        
            {
                if (v32 < 0) break block41;
                v36 = var35_23.startsWith("-");
            }
            if (v36) {
                var35_23 = var35_23.substring(1);
            }
        }
        var36_25 = var34_24 + "-" + var35_23;
        v37 = new Object[1];
        v37[0] = var26_16;
        v38 = new Object[1];
        v38[0] = var26_16;
        v39 = new Object[2];
        v39[1] = var36_25;
        v39[0] = var20_13;
        v40 = new Object[1];
        v40[0] = var26_16;
        v41 = new Object[1];
        v41[0] = var8_7;
        v42 = new Object[5];
        v42[4] = var28_17;
        v42[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
        v42[2] = this.e + this.g * 0.25 - ClientAccessor23.a(v40).h(v41) / 2.0;
        v42[1] = this.d + this.f - 6.0 * ClientComponent15.a - this.o - ClientAccessor23.a(v38).f(v39);
        v42[0] = var36_25;
        ClientAccessor23.a(v37).j(v42);
        v43 = new Object[1];
        v43[0] = var26_16;
        v44 = new Object[1];
        v44[0] = var26_16;
        v45 = new Object[1];
        v45[0] = var8_7;
        v46 = new Object[5];
        v46[4] = var28_17;
        v46[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
        v46[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v44).h(v45) / 2.0;
        v46[1] = this.d + 6.0 * ClientComponent15.a;
        v46[0] = "-";
        ClientAccessor23.a(v43).j(v46);
        v47 = new Object[1];
        v47[0] = var26_16;
        v48 = new Object[1];
        v48[0] = var26_16;
        v49 = new Object[2];
        v49[1] = "+";
        v49[0] = var20_13;
        v50 = new Object[1];
        v50[0] = var26_16;
        v51 = new Object[1];
        v51[0] = var8_7;
        v52 = new Object[5];
        v52[4] = var28_17;
        v52[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
        v52[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v50).h(v51) / 2.0;
        v52[1] = this.d + this.f - 6.0 * ClientComponent15.a - ClientAccessor23.a(v48).f(v49);
        v52[0] = "+";
        ClientAccessor23.a(v47).j(v52);
        v53 = new Object[8];
        v53[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var4_2);
        v53[6] = var16_11;
        v53[5] = ClientComponent15.a;
        v53[4] = 15;
        v53[3] = ClientComponent15.a * 2.0;
        v53[2] = this.f - 24.0 * ClientComponent15.a;
        v53[1] = this.e + this.g * 0.75 - ClientComponent15.a;
        v53[0] = this.d + 12.0 * ClientComponent15.a;
        FloatState5.n(v53);
        v54 = new Object[1];
        v54[0] = var12_9;
        var37_26 = Mth.clamp((double)((this.m.a()[this.m.a(v54)] - this.m.q) / (this.m.r - this.m.q)), (double)0.0, (double)1.0);
        v55 = new Object[1];
        v55[0] = var14_10;
        var39_27 = Mth.clamp((double)((this.m.a()[this.m.b(v55)] - this.m.q) / (this.m.r - this.m.q)), (double)0.0, (double)1.0);
        
        v56 = new Object[8];
        v56[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var4_2);
        v56[6] = var16_11;
        v56[5] = ClientComponent15.a;
        v56[4] = 15;
        v56[3] = ClientComponent15.a * 2.0;
        v56[2] = (this.f - 26.0 * ClientComponent15.a) * (var39_27 - var37_26) + ClientComponent15.a * 2.0;
        v56[1] = this.e + this.g * 0.75 - ClientComponent15.a;
        v56[0] = this.d + 12.0 * ClientComponent15.a + var37_26 * (this.f - 26.0 * ClientComponent15.a);
        FloatState5.n(v56);
        return;
lbl327:
        // 1 sources

        v57 = this;
    
        v57.g = 0.0;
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
        block78: {
            block81: {
                block82: {
                    block80: {
                        block83: {
                            block79: {
                                var2_2 = (Double)var1_1[0];
                                var4_3 = (Double)var1_1[1];
                                var6_4 = (Long)var1_1[2];
                                var8_5 = (Integer)var1_1[3];
                                v0 = var6_4;
                                var9_6 = v0 ^ 116143969914237L;
                                var11_7 = v0 ^ 47866986225902L;
                                var13_8 = v0 ^ 94048248954368L;
                                var15_9 = v0 ^ 110486684449441L;
                                var17_10 = v0 ^ 135202893088832L;
                                var19_11 = v0 ^ 69278787527493L;
                                var21_12 = v0 ^ 53431551140041L;
                                var23_13 = v0 ^ 131933274035283L;
                                var25_14 = v0 ^ 44134408863756L;
                                var27_15 = v0 ^ 63578170082042L;
                                var29_16 = v0 ^ 0L;
                                var31_17 = v0 ^ 19681506088266L;
                                var33_18 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var6_4);
                                
                                v1 = new Object[7];
                                v1[6] = this.g;
                                v1[5] = this.f;
                                v1[4] = var17_10;
                                v1[3] = this.e;
                                v1[2] = this.d;
                                v1[1] = var4_3;
                                v1[0] = var2_2;
                                v2 = ClientComponent15.f(v1);
                            
                                {
                                    if (!v2) break block78;
                                    v10 = new Object[1];
                                    v10[0] = var25_14;
                                    v11 = this.m.d(v10);
                                }
                                if (!v11) break block78;
                                this.k.a(new Object[0]);
                                if (var8_5 != 0) break block82;
                                v12 = new Object[7];
                                v12[6] = ClientComponent15.a * 10.0;
                                v12[5] = this.f - 24.0 * ClientComponent15.a;
                                v12[4] = var17_10;
                                v12[3] = this.e + this.g * 0.75 - ClientComponent15.a * 5.0;
                                v12[2] = this.d + 12.0 * ClientComponent15.a;
                                v12[1] = var4_3;
                                v12[0] = var2_2;
                                if (!ClientComponent15.f(v12)) break block83;
                                var34_19 = var2_2 - (this.d + 12.0 * ClientComponent15.a);
                                var36_20 = var34_19 / (this.f - 24.0 * ClientComponent15.a);
                                var38_21 = this.m.r - this.m.q;
                                v13 = new Object[1];
                                v13[0] = var13_8;
                                var40_22 = (this.m.a()[this.m.a(v13)] - this.m.q) / var38_21;
                                v14 = new Object[1];
                                v14[0] = var15_9;
                                var42_23 = (this.m.a()[this.m.b(v14)] - this.m.q) / var38_21;
                                var44_24 = var42_23 - var40_22;
                                
                                cfr_temp_0 = var36_20 - (var40_22 + var44_24 * 0.15);
                                v15 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                            
                                {
                                    if (v15 > 0) break block79;
                                    cfr_temp_1 = var36_20 - (var42_23 - var44_24 * 0.15);
                                    ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) >= 0) goto lbl140
                                }
lbl-1000:
                                // 1 sources

                                {
                                    v21 = new Object[1];
                                    v21[0] = var13_8;
                                    this.n = this.m.a(v21);
                                    v22 = new Object[1];
                                    v22[0] = var13_8;
                                    v23 = new Object[3];
                                    v23[2] = this.m.s;
                                    v23[1] = var36_20 * var38_21 + this.m.q;
                                    v23[0] = var23_13;
                                    v24 = new Object[2];
                                    v24[1] = LongState15.a(v23);
                                    v24[0] = this.m.a(v22);
                                    this.m.a(v24);
                                    return true;
                                }
                            }
                            
                            
                            if (!(var36_20 >= var42_23 - var44_24 * 0.15)) ** GOTO lbl183
                        
                        
                            {
                                cfr_temp_2 = var36_20 - (var40_22 + var44_24 * 0.15);
                                v28 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                            }
                            
                            if (v28 > 0) {
                                v29 = new Object[1];
                                v29[0] = var15_9;
                                this.n = this.m.b(v29);
                                v30 = new Object[1];
                                v30[0] = var15_9;
                                v31 = new Object[3];
                                v31[2] = this.m.s;
                                v31[1] = var36_20 * var38_21 + this.m.q;
                                v31[0] = var23_13;
                                v32 = new Object[2];
                                v32[1] = LongState15.a(v31);
                                v32[0] = this.m.b(v30);
                                this.m.a(v32);
                            }
                            ** GOTO lbl183
                        
                            
                            return true;
lbl183:
                            // 2 sources

                            this.n = -2;
                            return true;
                        
                        }
                        v35 = new Object[1];
                        v35[0] = var27_15;
                        v36 = new Object[1];
                        v36[0] = var9_6;
                        v37 = new Object[1];
                        v37[0] = var27_15;
                        v38 = new Object[2];
                        v38[1] = "-";
                        v38[0] = var19_11;
                        v39 = new Object[1];
                        v39[0] = var27_15;
                        v40 = new Object[1];
                        v40[0] = var9_6;
                        v41 = new Object[7];
                        v41[6] = ClientAccessor23.a(v39).h(v40) + 2.0 * ClientComponent15.a;
                        v41[5] = ClientAccessor23.a(v37).f(v38) + 2.0 * ClientComponent15.a;
                        v41[4] = var17_10;
                        v41[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v35).h(v36) / 2.0 - ClientComponent15.a;
                        v41[2] = this.d + 5.0 * ClientComponent15.a;
                        v41[1] = var4_3;
                        v41[0] = var2_2;
                        
                        
                        if (!ClientComponent15.f(v41)) break block80;
                    
                        v43 = new Object[2];
                        v43[1] = Mth.clamp((double)(this.m.a()[0] - this.m.s), (double)this.m.q, (double)this.m.r);
                        v43[0] = 0;
                        this.m.a(v43);
                        v44 = new Object[2];
                        v44[1] = Mth.clamp((double)(this.m.a()[1] - this.m.s), (double)this.m.q, (double)this.m.r);
                        v44[0] = 1;
                        this.m.a(v44);
                        ClientComponent15.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        break block78;
                    
                    }
                    v47 = new Object[1];
                    v47[0] = var27_15;
                    v48 = new Object[2];
                    v48[1] = "+";
                    v48[0] = var19_11;
                    v49 = new Object[1];
                    v49[0] = var27_15;
                    v50 = new Object[1];
                    v50[0] = var9_6;
                    v51 = new Object[1];
                    v51[0] = var27_15;
                    v52 = new Object[2];
                    v52[1] = "+";
                    v52[0] = var19_11;
                    v53 = new Object[1];
                    v53[0] = var27_15;
                    v54 = new Object[1];
                    v54[0] = var9_6;
                    v55 = new Object[7];
                    v55[6] = ClientAccessor23.a(v53).h(v54) + 2.0 * ClientComponent15.a;
                    v55[5] = ClientAccessor23.a(v51).f(v52) + 2.0 * ClientComponent15.a;
                    v55[4] = var17_10;
                    v55[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v49).h(v50) / 2.0 - ClientComponent15.a;
                    v55[2] = this.d + this.f - 7.0 * ClientComponent15.a - ClientAccessor23.a(v47).f(v48);
                    v55[1] = var4_3;
                    v55[0] = var2_2;
                    
                    
                    if (!ClientComponent15.f(v55)) ** GOTO lbl362
                
                    v57 = new Object[2];
                    v57[1] = Mth.clamp((double)(this.m.a()[0] + this.m.s), (double)this.m.q, (double)this.m.r);
                    v57[0] = 0;
                    this.m.a(v57);
                    v58 = new Object[2];
                    v58[1] = Mth.clamp((double)(this.m.a()[1] + this.m.s), (double)this.m.q, (double)this.m.r);
                    v58[0] = 1;
                    this.m.a(v58);
                    ClientComponent15.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                
                }
                
                v61 = 1;
            
                {
                    if (var8_5 != v61) break block81;
                    v67 = new Object[1];
                    v67[0] = var21_12;
                    v68 = this.m.b(v67);
                }
                if (v68) {
                    this.m.c(new Object[]{this.m.c(new Object[0]) == false});
                    return true;
                }
            }
            
            v69 = 2;
        
            
            if (var8_5 == v69) {
                v71 = new Object[2];
                v71[1] = var31_17;
                v71[0] = new MinPopup(var11_7, this.m);
                ClickGuiScreen.j.a(v71);
                return true;
            }
        
        }
        v73 = new Object[4];
        v73[3] = var8_5;
        v73[2] = var29_16;
        v73[1] = var4_3;
        v73[0] = var2_2;
        return super.a(v73);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l;
        double d;
        double d2;
        int n;
        double d3;
        double d4;
        block28: {
            boolean bl;
            int n2;
            d4 = (Double)objectArray[0];
            d3 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d2 = (Double)objectArray[3];
            d = (Double)objectArray[4];
            long l2 = (Long)objectArray[5];
            long l3 = l2;
            long l4 = l3 ^ 0x23217172003DL;
            long l5 = l3 ^ 0x2E280AF69C2EL;
            long l6 = l3 ^ 0x71F5C6DB0871L;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
            
            n2 = n;
        
            {
                if (n2 != 0) break block28;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                bl = this.m.d(objectArray2);
            }
            if (bl) {
                if (this.n != -1) {
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = a * 10.0;
                    objectArray3[5] = this.f - 24.0 * a;
                    objectArray3[4] = l4;
                    objectArray3[3] = this.e + this.g * 0.75 - a * 5.0;
                    objectArray3[2] = this.d + 12.0 * a;
                    objectArray3[1] = d3;
                    objectArray3[0] = d4;
                    boolean bl2 = ClientComponent15.f(objectArray3);
                    if (bl2) {
                        this.k.a(new Object[0]);
                        if (this.n == -2) {
                            double d5 = d2 / (this.f - 24.0 * a);
                            d5 *= this.m.r - this.m.q;
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = this.m.s;
                            objectArray4[1] = this.m.a()[0] + d5;
                            objectArray4[0] = l5;
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = Mth.clamp((double)LongState15.a(objectArray4), (double)this.m.q, (double)this.m.r);
                            objectArray5[0] = 0;
                            this.m.a(objectArray5);
                            Object[] objectArray6 = new Object[3];
                            objectArray6[2] = this.m.s;
                            objectArray6[1] = this.m.a()[1] + d5;
                            objectArray6[0] = l5;
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = Mth.clamp((double)LongState15.a(objectArray6), (double)this.m.q, (double)this.m.r);
                            objectArray7[0] = 1;
                            this.m.a(objectArray7);
                        } else {
                            double d6 = d4 - (this.d + 12.0 * a);
                            double d7 = d6 / (this.f - 24.0 * a);
                            d7 *= this.m.r - this.m.q;
                            Object[] objectArray8 = new Object[3];
                            objectArray8[2] = this.m.s;
                            objectArray8[1] = d7 += this.m.q;
                            objectArray8[0] = l5;
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = LongState15.a(objectArray8);
                            objectArray9[0] = this.n;
                            this.m.a(objectArray9);
                        }
                        this.k.a(new Object[0]);
                        return true;
                    }
                }
            }
        }
        Object[] objectArray10 = new Object[6];
        objectArray10[5] = l;
        objectArray10[4] = d;
        objectArray10[3] = d2;
        objectArray10[2] = n;
        objectArray10[1] = d3;
        objectArray10[0] = d4;
        return super.b(objectArray10);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

