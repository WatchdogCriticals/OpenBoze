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

import dev.boze.api.option.RangeSliderOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor8;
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
public class SettingElement2
extends GuiHelper5
implements MinecraftAccessor {
    private final RangeSliderOption m;
    private int n = -1;
    private double o = 0.0;
    public boolean p = false;

    public SettingElement2(RangeSliderOption rangeSliderOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(rangeSliderOption, guiHelper4, d, d2, d3, d4);
        this.m = rangeSliderOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        String string;
        String string2;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block35: {
            boolean bl;
            double d;
            DecimalFormat decimalFormat;
            block34: {
                boolean bl2;
                double d2;
                block31: {
                    double d3;
                    block33: {
                        double d4;
                        long l7;
                        block32: {
                            SettingElement2 settingElement2;
                            l6 = (Long)objectArray[0];
                            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                            int n = (Integer)objectArray[2];
                            int n2 = (Integer)objectArray[3];
                            float f = ((Float)objectArray[4]).floatValue();
                            long l8 = l6;
                            l5 = l8 ^ 0x78A65755D918L;
                            l4 = l8 ^ 0x673732B58DD8L;
                            long l9 = l8 ^ 0x7AA03220802L;
                            l3 = l8 ^ 0x2E058EC17720L;
                            long l10 = l8 ^ 0x357FA65B455L;
                            l2 = l8 ^ 0x28D5457A569FL;
                            l = l8 ^ 0x67DB84E8A30EL;
                            long l11 = l8 ^ 0L;
                            l7 = l8 ^ 0x4D0181A88C0DL;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l6) + 4);
                            this.g = SettingElement2.a(objectArray2);
                            CallSite callSite = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l6);
                            Object[] objectArray3 = new Object[5];
                            objectArray3[4] = Float.valueOf(f);
                            objectArray3[3] = n2;
                            objectArray3[2] = n;
                            objectArray3[1] = guiGraphicsExtractor;
                            objectArray3[0] = l11;
                            super.a(objectArray3);
                            this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l6);
                            Object[] objectArray4 = new Object[6];
                            objectArray4[5] = this.j;
                            objectArray4[4] = this.g;
                            objectArray4[3] = this.f;
                            objectArray4[2] = this.e;
                            objectArray4[1] = l9;
                            objectArray4[0] = this.d;
                            FloatState5.g(objectArray4);
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l2;
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l2;
                            Object[] objectArray7 = new Object[1];
                            objectArray7[0] = l5;
                            Object[] objectArray8 = new Object[5];
                            objectArray8[4] = l;
                            objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
                            objectArray8[2] = this.e + this.g * 0.33 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0;
                            objectArray8[1] = this.d + 6.0 * a;
                            objectArray8[0] = this.b;
                            ClientAccessor23.a(objectArray5).j(objectArray8);
                            CallSite callSite2 = callSite;
                            
                            this.o = 0.0;
                            settingElement2 = this;
                        
                            {
                                Object[] objectArray9 = new Object[2];
                                objectArray9[1] = settingElement2.m;
                                objectArray9[0] = l10;
                                if (!ClientAccessor8.a(objectArray9)) break block31;
                            }
                            d3 = this.g / 18.0;
                            d4 = this.d + this.f - a * 6.0 - d3;
                            
                            
                            if (!this.p) break block32;
                        
                            Object[] objectArray10 = new Object[8];
                            objectArray10[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
                            objectArray10[6] = l4;
                            objectArray10[5] = d3 / 2.0;
                            objectArray10[4] = 15;
                            objectArray10[3] = d3 * 5.0;
                            objectArray10[2] = d3;
                            objectArray10[1] = this.e + d3 * 2.0;
                            objectArray10[0] = d4;
                            FloatState5.n(objectArray10);
                            break block33;
                        
                        }
                        Object[] objectArray11 = new Object[5];
                        objectArray11[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
                        objectArray11[3] = d3;
                        objectArray11[2] = this.e + d3 * 2.0;
                        objectArray11[1] = d4;
                        objectArray11[0] = l7;
                        FloatState5.p(objectArray11);
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
                        objectArray12[3] = d3;
                        objectArray12[2] = this.e + d3 * 4.0;
                        objectArray12[1] = d4;
                        objectArray12[0] = l7;
                        FloatState5.p(objectArray12);
                        Object[] objectArray13 = new Object[5];
                        objectArray13[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
                        objectArray13[3] = d3;
                        objectArray13[2] = this.e + d3 * 6.0;
                        objectArray13[1] = d4;
                        objectArray13[0] = l7;
                        FloatState5.p(objectArray13);
                    }
                    this.o = a * 6.0 + d3 / 2.0;
                }
                decimalFormat = new DecimalFormat("#.###");
                string2 = decimalFormat.format(this.m.getMin());
                
                double d5 = this.m.getMin() - 0.0;
                d2 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
            
                {
                    if (d2 < 0) break block34;
                    bl2 = string2.startsWith("-");
                }
                if (bl2) {
                    string2 = string2.substring(1);
                }
            }
            string = decimalFormat.format(this.m.getMax());
            
            double d6 = this.m.getMax() - 0.0;
            d = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
        
            {
                if (d < 0) break block35;
                bl = string.startsWith("-");
            }
            if (bl) {
                string = string.substring(1);
            }
        }
        String string3 = string2 + "-" + string;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l2;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = string3;
        objectArray16[0] = l3;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l2;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[5];
        objectArray19[4] = l;
        objectArray19[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
        objectArray19[2] = this.e + this.g * 0.25 - ClientAccessor23.a(objectArray17).h(objectArray18) / 2.0;
        objectArray19[1] = this.d + this.f - 6.0 * a - this.o - ClientAccessor23.a(objectArray15).f(objectArray16);
        objectArray19[0] = string3;
        ClientAccessor23.a(objectArray14).j(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l2;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l2;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l5;
        Object[] objectArray23 = new Object[5];
        objectArray23[4] = l;
        objectArray23[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
        objectArray23[2] = this.e + this.g * 0.7 - ClientAccessor23.a(objectArray21).h(objectArray22) / 2.0;
        objectArray23[1] = this.d + 6.0 * a;
        objectArray23[0] = "-";
        ClientAccessor23.a(objectArray20).j(objectArray23);
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l2;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l2;
        Object[] objectArray26 = new Object[2];
        objectArray26[1] = "+";
        objectArray26[0] = l3;
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l2;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l5;
        Object[] objectArray29 = new Object[5];
        objectArray29[4] = l;
        objectArray29[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
        objectArray29[2] = this.e + this.g * 0.7 - ClientAccessor23.a(objectArray27).h(objectArray28) / 2.0;
        objectArray29[1] = this.d + this.f - 6.0 * a - ClientAccessor23.a(objectArray25).f(objectArray26);
        objectArray29[0] = "+";
        ClientAccessor23.a(objectArray24).j(objectArray29);
        Object[] objectArray30 = new Object[8];
        objectArray30[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)l6);
        objectArray30[6] = l4;
        objectArray30[5] = a;
        objectArray30[4] = 15;
        objectArray30[3] = a * 2.0;
        objectArray30[2] = this.f - 24.0 * a;
        objectArray30[1] = this.e + this.g * 0.75 - a;
        objectArray30[0] = this.d + 12.0 * a;
        FloatState5.n(objectArray30);
        double d = Mth.clamp((double)((this.m.getMin() - this.m.min) / (this.m.max - this.m.min)), (double)0.0, (double)1.0);
        double d7 = Mth.clamp((double)((this.m.getMax() - this.m.min) / (this.m.max - this.m.min)), (double)0.0, (double)1.0);
        Object[] objectArray31 = new Object[8];
        objectArray31[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l6);
        objectArray31[6] = l4;
        objectArray31[5] = a;
        objectArray31[4] = 15;
        objectArray31[3] = a * 2.0;
        objectArray31[2] = (this.f - 26.0 * a) * (d7 - d) + a * 2.0;
        objectArray31[1] = this.e + this.g * 0.75 - a;
        objectArray31[0] = this.d + 12.0 * a + d * (this.f - 26.0 * a);
        FloatState5.n(objectArray31);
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
        block65: {
            block66: {
                block68: {
                    block69: {
                        block67: {
                            var2_2 = (Double)var1_1[0];
                            var4_3 = (Double)var1_1[1];
                            var6_4 = (Long)var1_1[2];
                            var8_5 = (Integer)var1_1[3];
                            v0 = var6_4;
                            var9_6 = v0 ^ 116143969914237L;
                            var11_7 = v0 ^ 135202893088832L;
                            var13_8 = v0 ^ 69278787527493L;
                            var15_9 = v0 ^ 131933274035283L;
                            var17_10 = v0 ^ 20136100732976L;
                            var19_11 = v0 ^ 63578170082042L;
                            var21_12 = v0 ^ 0L;
                            var23_13 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var6_4);
                            
                            v1 = new Object[7];
                            v1[6] = this.g;
                            v1[5] = this.f;
                            v1[4] = var11_7;
                            v1[3] = this.e;
                            v1[2] = this.d;
                            v1[1] = var4_3;
                            v1[0] = var2_2;
                            v2 = SettingElement2.f(v1);
                        
                            {
                                if (!v2) break block65;
                                this.k.a(new Object[0]);
                                if (var8_5 != 0) break block66;
                            }
                            v8 = new Object[7];
                            v8[6] = SettingElement2.a * 10.0;
                            v8[5] = this.f - 24.0 * SettingElement2.a;
                            v8[4] = var11_7;
                            v8[3] = this.e + this.g * 0.75 - SettingElement2.a * 5.0;
                            v8[2] = this.d + 12.0 * SettingElement2.a;
                            v8[1] = var4_3;
                            v8[0] = var2_2;
                            if (!SettingElement2.f(v8)) break block69;
                            var24_14 = var2_2 - (this.d + 12.0 * SettingElement2.a);
                            var26_15 = var24_14 / (this.f - 24.0 * SettingElement2.a);
                            var28_16 = this.m.max - this.m.min;
                            var30_17 = (this.m.getMin() - this.m.min) / var28_16;
                            var32_18 = (this.m.getMax() - this.m.min) / var28_16;
                            var34_19 = var32_18 - var30_17;
                            
                            cfr_temp_0 = var26_15 - (var30_17 + var34_19 * 0.15);
                            v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        
                            {
                                if (v9 > 0) break block67;
                                cfr_temp_1 = var26_15 - (var32_18 - var34_19 * 0.15);
                                ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) >= 0) goto lbl108
                            }
lbl-1000:
                            // 1 sources

                            {
                                this.n = this.m.minIndex();
                                v15 = new Object[3];
                                v15[2] = this.m.step;
                                v15[1] = var26_15 * var28_16 + this.m.min;
                                v15[0] = var15_9;
                                this.m.set(this.n, LongState15.a(v15));
                                return true;
                            }
                        }
                        
                        
                        if (!(var26_15 >= var32_18 - var34_19 * 0.15)) ** GOTO lbl141
                    
                    
                        {
                            cfr_temp_2 = var26_15 - (var30_17 + var34_19 * 0.15);
                            v19 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                        }
                        
                        if (v19 > 0) {
                            this.n = this.m.maxIndex();
                            v20 = new Object[3];
                            v20[2] = this.m.step;
                            v20[1] = var26_15 * var28_16 + this.m.min;
                            v20[0] = var15_9;
                            this.m.set(this.n, LongState15.a(v20));
                        }
                        ** GOTO lbl141
                    
                        
                        return true;
lbl141:
                        // 2 sources

                        this.n = -2;
                        return true;
                    
                    }
                    v23 = new Object[1];
                    v23[0] = var19_11;
                    v24 = new Object[1];
                    v24[0] = var9_6;
                    v25 = new Object[1];
                    v25[0] = var19_11;
                    v26 = new Object[2];
                    v26[1] = "-";
                    v26[0] = var13_8;
                    v27 = new Object[1];
                    v27[0] = var19_11;
                    v28 = new Object[1];
                    v28[0] = var9_6;
                    v29 = new Object[7];
                    v29[6] = ClientAccessor23.a(v27).h(v28) + 2.0 * SettingElement2.a;
                    v29[5] = ClientAccessor23.a(v25).f(v26) + 2.0 * SettingElement2.a;
                    v29[4] = var11_7;
                    v29[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v23).h(v24) / 2.0 - SettingElement2.a;
                    v29[2] = this.d + 5.0 * SettingElement2.a;
                    v29[1] = var4_3;
                    v29[0] = var2_2;
                    
                    
                    if (!SettingElement2.f(v29)) break block68;
                
                    this.m.set(0, this.m.getValue()[0] - this.m.step);
                    this.m.set(1, this.m.getValue()[1] - this.m.step);
                    SettingElement2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    break block65;
                
                }
                v33 = new Object[1];
                v33[0] = var19_11;
                v34 = new Object[2];
                v34[1] = "+";
                v34[0] = var13_8;
                v35 = new Object[1];
                v35[0] = var19_11;
                v36 = new Object[1];
                v36[0] = var9_6;
                v37 = new Object[1];
                v37[0] = var19_11;
                v38 = new Object[2];
                v38[1] = "+";
                v38[0] = var13_8;
                v39 = new Object[1];
                v39[0] = var19_11;
                v40 = new Object[1];
                v40[0] = var9_6;
                v41 = new Object[7];
                v41[6] = ClientAccessor23.a(v39).h(v40) + 2.0 * SettingElement2.a;
                v41[5] = ClientAccessor23.a(v37).f(v38) + 2.0 * SettingElement2.a;
                v41[4] = var11_7;
                v41[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v35).h(v36) / 2.0 - SettingElement2.a;
                v41[2] = this.d + this.f - 7.0 * SettingElement2.a - ClientAccessor23.a(v33).f(v34);
                v41[1] = var4_3;
                v41[0] = var2_2;
                
                
                if (!SettingElement2.f(v41)) ** GOTO lbl285
            
                this.m.set(0, this.m.getValue()[0] + this.m.step);
                this.m.set(1, this.m.getValue()[1] + this.m.step);
                SettingElement2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            
            }
            
            
            if (var8_5 != 1) break block65;
        
        
            {
                v50 = new Object[2];
                v50[1] = this.m;
                v50[0] = var17_10;
                if (!ClientAccessor8.a(v50)) break block65;
            }
            this.p = this.p == false;
            return true;
        }
        v51 = new Object[4];
        v51[3] = var8_5;
        v51[2] = var21_12;
        v51[1] = var4_3;
        v51[0] = var2_2;
        return super.a(v51);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] var1_1) {
        block20: {
            var2_2 = (Double)var1_1[0];
            var4_3 = (Double)var1_1[1];
            var6_4 = (Integer)var1_1[2];
            var7_5 = (Double)var1_1[3];
            var9_6 = (Double)var1_1[4];
            var11_7 = (Long)var1_1[5];
            v0 = var11_7;
            var13_8 = v0 ^ 38626544189501L;
            var15_9 = v0 ^ 50749517503534L;
            var17_10 = v0 ^ 0L;
            var19_11 = ZkmStringPool.a("r", (long)5390427718009085278L, (long)var11_7);
            
            v1 = var6_4;
        
            {
                if (v1 != 0) break block20;
                ** if (this.n == -1) goto lbl92
            }
lbl-1000:
            // 1 sources

            {
                v8 = new Object[7];
                v8[6] = SettingElement2.a * 10.0;
                v8[5] = this.f - 24.0 * SettingElement2.a;
                v8[4] = var13_8;
                v8[3] = this.e + this.g * 0.75 - SettingElement2.a * 5.0;
                v8[2] = this.d + 12.0 * SettingElement2.a;
                v8[1] = var4_3;
                v8[0] = var2_2;
                v9 = SettingElement2.f(v8);
                if (v9) {
                    this.k.a(new Object[0]);
                    if (this.n == -2) {
                        var20_12 = var7_5 / (this.f - 24.0 * SettingElement2.a);
                        var20_12 *= this.m.max - this.m.min;
                        v10 = new Object[3];
                        v10[2] = this.m.step;
                        v10[1] = this.m.getValue()[0] + var20_12;
                        v10[0] = var15_9;
                        this.m.set(0, LongState15.a(v10));
                        v11 = new Object[3];
                        v11[2] = this.m.step;
                        v11[1] = this.m.getValue()[1] + var20_12;
                        v11[0] = var15_9;
                        this.m.set(1, LongState15.a(v11));
                        return true;
                    }
                    var20_13 = var2_2 - (this.d + 12.0 * SettingElement2.a);
                    var22_14 = var20_13 / (this.f - 24.0 * SettingElement2.a);
                    var22_14 *= this.m.max - this.m.min;
                    v12 = new Object[3];
                    v12[2] = this.m.step;
                    v12[1] = var22_14 += this.m.min;
                    v12[0] = var15_9;
                    this.m.set(this.n, LongState15.a(v12));
                    return true;
                }
            }
        }
        v13 = new Object[6];
        v13[5] = var17_10;
        v13[4] = var9_6;
        v13[3] = var7_5;
        v13[2] = var6_4;
        v13[1] = var4_3;
        v13[0] = var2_2;
        return super.b(v13);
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

