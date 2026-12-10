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

import dev.boze.api.option.SliderOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.popups.SetPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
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
public class SettingElement3
extends GuiHelper5
implements MinecraftAccessor {
    private final SliderOption m;
    private double n = 0.0;
    public boolean o = false;

    public SettingElement3(SliderOption sliderOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(sliderOption, guiHelper4, d, d2, d3, d4);
        this.m = sliderOption;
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
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block26: {
            String string2;
            double d;
            double d2;
            block23: {
                double d3;
                block25: {
                    double d4;
                    long l7;
                    block24: {
                        SettingElement3 settingElement3;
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
                        CallSite callSite = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l6);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l6) + 4);
                        this.g = SettingElement3.a(objectArray2);
                        Object[] objectArray3 = new Object[5];
                        objectArray3[4] = Float.valueOf(f);
                        objectArray3[3] = n2;
                        objectArray3[2] = n;
                        objectArray3[1] = guiGraphicsExtractor;
                        objectArray3[0] = l11;
                        super.a(objectArray3);
                        CallSite callSite2 = callSite;
                        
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
                        this.n = 0.0;
                        settingElement3 = this;
                    
                        {
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = settingElement3.m;
                            objectArray9[0] = l10;
                            if (!ClientAccessor8.a(objectArray9)) break block23;
                        }
                        d3 = this.g / 18.0;
                        d4 = this.d + this.f - a * 6.0 - d3;
                        
                        
                        if (!this.o) break block24;
                    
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
                        break block25;
                    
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
                this.n = a * 6.0 + d3 / 2.0;
            }
            DecimalFormat decimalFormat = new DecimalFormat("#.###");
            string = decimalFormat.format(this.m.getValue());
            
            d2 = this.m.getValue();
            d = 0.0;
        
            {
                if (!(d2 >= d)) break block26;
                string2 = string;
            }
            if (string2.startsWith("-")) {
                string = string.substring(1);
            }
        }
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l2;
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = string;
        objectArray16[0] = l3;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l2;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[5];
        objectArray19[4] = l;
        objectArray19[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l6);
        objectArray19[2] = this.e + this.g * 0.25 - ClientAccessor23.a(objectArray17).h(objectArray18) / 2.0;
        objectArray19[1] = this.d + this.f - 6.0 * a - this.n - ClientAccessor23.a(objectArray15).f(objectArray16);
        objectArray19[0] = string;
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
        Object[] objectArray31 = new Object[8];
        objectArray31[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l6);
        objectArray31[6] = l4;
        objectArray31[5] = a;
        objectArray31[4] = 15;
        objectArray31[3] = a * 2.0;
        objectArray31[2] = (this.f - 26.0 * a) * Mth.clamp((double)((this.m.getValue() - this.m.min) / (this.m.max - this.m.min)), (double)0.0, (double)1.0) + a * 2.0;
        objectArray31[1] = this.e + this.g * 0.75 - a;
        objectArray31[0] = this.d + 12.0 * a;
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
        block53: {
            block54: {
                var3_2 = (Double)var1_1[0];
                var5_3 = (Double)var1_1[1];
                var7_4 = (Long)var1_1[2];
                var2_5 = (Integer)var1_1[3];
                v0 = var7_4;
                var9_6 = v0 ^ 116143969914237L;
                var11_7 = v0 ^ 119002350674597L;
                var13_8 = v0 ^ 37217778749381L;
                var15_9 = v0 ^ 135202893088832L;
                var17_10 = v0 ^ 69278787527493L;
                var19_11 = v0 ^ 131933274035283L;
                var21_12 = v0 ^ 20136100732976L;
                var23_13 = v0 ^ 63578170082042L;
                var25_14 = v0 ^ 0L;
                var27_15 = v0 ^ 19681506088266L;
                var29_16 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                
                v1 = new Object[7];
                v1[6] = this.g;
                v1[5] = this.f;
                v1[4] = var15_9;
                v1[3] = this.e;
                v1[2] = this.d;
                v1[1] = var5_3;
                v1[0] = var3_2;
                v2 = SettingElement3.f(v1);
            
                {
                    if (!v2) break block53;
                    this.k.a(new Object[0]);
                    if (var2_5 != 0) ** GOTO lbl210
                }
                v8 = new Object[7];
                v8[6] = SettingElement3.a * 10.0;
                v8[5] = this.f - 24.0 * SettingElement3.a;
                v8[4] = var15_9;
                v8[3] = this.e + this.g * 0.75 - SettingElement3.a * 5.0;
                v8[2] = this.d + 12.0 * SettingElement3.a;
                v8[1] = var5_3;
                v8[0] = var3_2;
                if (SettingElement3.f(v8)) {
                    var30_17 = var3_2 - (this.d + 12.0 * SettingElement3.a);
                    var32_20 = var30_17 / (this.f - 24.0 * SettingElement3.a);
                    var32_20 *= this.m.max - this.m.min;
                    v9 = new Object[3];
                    v9[2] = this.m.step;
                    v9[1] = var32_20 += this.m.min;
                    v9[0] = var19_11;
                    this.m.setValue(LongState15.a(v9));
                    return true;
                }
                v10 = new Object[1];
                v10[0] = var23_13;
                v11 = new Object[1];
                v11[0] = var9_6;
                v12 = new Object[1];
                v12[0] = var23_13;
                v13 = new Object[2];
                v13[1] = "-";
                v13[0] = var17_10;
                v14 = new Object[1];
                v14[0] = var23_13;
                v15 = new Object[1];
                v15[0] = var9_6;
                v16 = new Object[7];
                v16[6] = ClientAccessor23.a(v14).h(v15) + 2.0 * SettingElement3.a;
                v16[5] = ClientAccessor23.a(v12).f(v13) + 2.0 * SettingElement3.a;
                v16[4] = var15_9;
                v16[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v10).h(v11) / 2.0 - SettingElement3.a;
                v16[2] = this.d + 5.0 * SettingElement3.a;
                v16[1] = var5_3;
                v16[0] = var3_2;
                
                
                if (!SettingElement3.f(v16)) ** GOTO lbl142
            
            
                {
                    v20 = new Object[2];
                    v20[1] = var11_7;
                    v20[0] = 340;
                    var30_18 = ClientComponent112.a(v20) != false ? this.m.step * 10.0 : this.m.step;
                }
                
                this.m.setValue(Mth.clamp((double)(this.m.getValue() - var30_18), (double)this.m.min, (double)this.m.max));
                SettingElement3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                break block53;
lbl142:
                // 1 sources

                v21 = new Object[1];
                v21[0] = var23_13;
                v22 = new Object[2];
                v22[1] = "+";
                v22[0] = var17_10;
                v23 = new Object[1];
                v23[0] = var23_13;
                v24 = new Object[1];
                v24[0] = var9_6;
                v25 = new Object[1];
                v25[0] = var23_13;
                v26 = new Object[2];
                v26[1] = "+";
                v26[0] = var17_10;
                v27 = new Object[1];
                v27[0] = var23_13;
                v28 = new Object[1];
                v28[0] = var9_6;
                v29 = new Object[7];
                v29[6] = ClientAccessor23.a(v27).h(v28) + 2.0 * SettingElement3.a;
                v29[5] = ClientAccessor23.a(v25).f(v26) + 2.0 * SettingElement3.a;
                v29[4] = var15_9;
                v29[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v23).h(v24) / 2.0 - SettingElement3.a;
                v29[2] = this.d + this.f - 7.0 * SettingElement3.a - ClientAccessor23.a(v21).f(v22);
                v29[1] = var5_3;
                v29[0] = var3_2;
                v30 = SettingElement3.f(v29);
            
                
                
                if (!v30) break block53;
            
            
                {
                    v35 = new Object[2];
                    v35[1] = var11_7;
                    v35[0] = 340;
                    var30_19 = ClientComponent112.a(v35) != false ? this.m.step * 10.0 : this.m.step;
                }
                
                this.m.setValue(Mth.clamp((double)(this.m.getValue() + var30_19), (double)this.m.min, (double)this.m.max));
                SettingElement3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                break block53;
lbl210:
                // 1 sources

                v36 = var2_5;
            
                
                v38 = 1;
            
                {
                    if (v36 != v38) break block54;
                    v44 = new Object[2];
                    v44[1] = this.m;
                    v44[0] = var21_12;
                    v45 = ClientAccessor8.a(v44);
                }
                if (v45) {
                    this.k.a(new Object[0]);
                    this.o = this.o == false;
                    return true;
                }
            }
            
            v46 = 2;
        
            
            if (var2_5 == v46) {
                v48 = new Object[2];
                v48[1] = var27_15;
                v48[0] = new SetPopup(var13_8, this.m);
                ClickGuiScreen.j.a(v48);
                return true;
            }
        
        }
        v50 = new Object[4];
        v50[3] = var2_5;
        v50[2] = var25_14;
        v50[1] = var5_3;
        v50[0] = var3_2;
        return super.a(v50);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        int n;
        block9: {
            long l;
            double d;
            double d2;
            int n2;
            double d3;
            double d4;
            block10: {
                boolean bl;
                d4 = (Double)objectArray[0];
                d3 = (Double)objectArray[1];
                n2 = (Integer)objectArray[2];
                d2 = (Double)objectArray[3];
                d = (Double)objectArray[4];
                long l2 = (Long)objectArray[5];
                long l3 = l2;
                long l4 = l3 ^ 0x23217172003DL;
                long l5 = l3 ^ 0x2E280AF69C2EL;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
                
                n = n2;
                if (callSite == null) break block9;
            
                {
                    if (n != 0) break block10;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = a * 10.0;
                    objectArray2[5] = this.f - 24.0 * a;
                    objectArray2[4] = l4;
                    objectArray2[3] = this.e + this.g * 0.75 - a * 5.0;
                    objectArray2[2] = this.d + 12.0 * a;
                    objectArray2[1] = d3;
                    objectArray2[0] = d4;
                    bl = SettingElement3.f(objectArray2);
                }
                if (bl) {
                    this.k.a(new Object[0]);
                    double d5 = d4 - (this.d + 12.0 * a);
                    double d6 = d5 / (this.f - 24.0 * a);
                    d6 *= this.m.max - this.m.min;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = this.m.step;
                    objectArray3[1] = d6 += this.m.min;
                    objectArray3[0] = l5;
                    this.m.setValue(LongState15.a(objectArray3));
                    this.k.a(new Object[0]);
                    return true;
                }
            }
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = l;
            objectArray4[4] = d;
            objectArray4[3] = d2;
            objectArray4[2] = n2;
            objectArray4[1] = d3;
            objectArray4[0] = d4;
            n = super.b(objectArray4) ? 1 : 0;
        }
        return n != 0;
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

