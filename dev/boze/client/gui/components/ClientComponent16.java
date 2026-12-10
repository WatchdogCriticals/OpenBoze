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
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.popups.SetPopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.SliderOption;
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
public class ClientComponent16
extends GuiHelper3
implements MinecraftAccessor {
    private final SliderOption m;
    private double n = 0.0;

    public ClientComponent16(SliderOption sliderOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(sliderOption, guiHelper4, d, d2, d3, d4);
        this.m = sliderOption;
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
        block34: {
            var5_2 = (Long)var1_1[0];
            var3_3 = (GuiGraphicsExtractor)var1_1[1];
            var2_4 = (Integer)var1_1[2];
            var7_5 = (Integer)var1_1[3];
            var4_6 = ((Float)var1_1[4]).floatValue();
            v0 = var5_2;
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
            var28_17 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var5_2);
            
            v1 = this;
        
            {
                v6 = new Object[1];
                v6[0] = var20_13;
                if (!v1.m.d(v6)) ** GOTO lbl289
                v7 = new Object[1];
                v7[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var5_2) + 4);
                this.g = ClientComponent16.a(v7);
                v8 = new Object[5];
                v8[4] = Float.valueOf(var4_6);
                v8[3] = var7_5;
                v8[2] = var2_4;
                v8[1] = var3_3;
                v8[0] = var10_8;
                super.a(v8);
                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var5_2);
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
                v11 = new Object[1];
                v11[0] = var22_14;
                v12 = new Object[1];
                v12[0] = var8_7;
                v13 = new Object[5];
                v13[4] = var24_15;
                v13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                v13[2] = this.e + this.g * 0.33 - ClientAccessor23.a(v11).h(v12) / 2.0;
                v13[1] = this.d + 6.0 * ClientComponent16.a;
                v13[0] = this.b;
                ClientAccessor23.a(v10).j(v13);
                this.n = 0.0;
                v14 = this;
            }
            v15 = new Object[1];
            v15[0] = var18_12;
            if (v14.m.b(v15)) {
                block33: {
                    block32: {
                        var29_18 = this.g / 18.0;
                        var31_20 = this.d + this.f - ClientComponent16.a * 6.0 - var29_18;
                        
                        
                        if (!this.m.c(new Object[0])) break block32;
                    
                        v17 = new Object[8];
                        v17[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                        v17[6] = var12_9;
                        v17[5] = var29_18 / 2.0;
                        v17[4] = 15;
                        v17[3] = var29_18 * 5.0;
                        v17[2] = var29_18;
                        v17[1] = this.e + var29_18 * 2.0;
                        v17[0] = var31_20;
                        FloatState5.n(v17);
                        break block33;
                    
                    }
                    v20 = new Object[5];
                    v20[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v20[3] = var29_18;
                    v20[2] = this.e + var29_18 * 2.0;
                    v20[1] = var31_20;
                    v20[0] = var26_16;
                    FloatState5.p(v20);
                    v21 = new Object[5];
                    v21[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v21[3] = var29_18;
                    v21[2] = this.e + var29_18 * 4.0;
                    v21[1] = var31_20;
                    v21[0] = var26_16;
                    FloatState5.p(v21);
                    v22 = new Object[5];
                    v22[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v22[3] = var29_18;
                    v22[2] = this.e + var29_18 * 6.0;
                    v22[1] = var31_20;
                    v22[0] = var26_16;
                    FloatState5.p(v22);
                }
                this.n = ClientComponent16.a * 6.0 + var29_18 / 2.0;
            }
            var29_19 = new DecimalFormat("#.###");
            var30_21 = var29_19.format(this.m.a(new Object[0]));
            
            v23 = this.m.a(new Object[0]);
            v24 = 0.0;
        
            {
                if (!(v23 >= v24)) break block34;
                v29 = var30_21;
            }
            if (v29.startsWith("-")) {
                var30_21 = var30_21.substring(1);
            }
        }
        v30 = new Object[1];
        v30[0] = var22_14;
        v31 = new Object[1];
        v31[0] = var22_14;
        v32 = new Object[2];
        v32[1] = var30_21;
        v32[0] = var16_11;
        v33 = new Object[1];
        v33[0] = var22_14;
        v34 = new Object[1];
        v34[0] = var8_7;
        v35 = new Object[5];
        v35[4] = var24_15;
        v35[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v35[2] = this.e + this.g * 0.25 - ClientAccessor23.a(v33).h(v34) / 2.0;
        v35[1] = this.d + this.f - 6.0 * ClientComponent16.a - this.n - ClientAccessor23.a(v31).f(v32);
        v35[0] = var30_21;
        ClientAccessor23.a(v30).j(v35);
        v36 = new Object[1];
        v36[0] = var22_14;
        v37 = new Object[1];
        v37[0] = var22_14;
        v38 = new Object[1];
        v38[0] = var8_7;
        v39 = new Object[5];
        v39[4] = var24_15;
        v39[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v39[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v37).h(v38) / 2.0;
        v39[1] = this.d + 6.0 * ClientComponent16.a;
        v39[0] = "-";
        ClientAccessor23.a(v36).j(v39);
        v40 = new Object[1];
        v40[0] = var22_14;
        v41 = new Object[1];
        v41[0] = var22_14;
        v42 = new Object[2];
        v42[1] = "+";
        v42[0] = var16_11;
        v43 = new Object[1];
        v43[0] = var22_14;
        v44 = new Object[1];
        v44[0] = var8_7;
        v45 = new Object[5];
        v45[4] = var24_15;
        v45[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v45[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v43).h(v44) / 2.0;
        v45[1] = this.d + this.f - 6.0 * ClientComponent16.a - ClientAccessor23.a(v41).f(v42);
        v45[0] = "+";
        ClientAccessor23.a(v40).j(v45);
        v46 = new Object[8];
        v46[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var5_2);
        v46[6] = var12_9;
        v46[5] = ClientComponent16.a;
        v46[4] = 15;
        v46[3] = ClientComponent16.a * 2.0;
        v46[2] = this.f - 24.0 * ClientComponent16.a;
        v46[1] = this.e + this.g * 0.75 - ClientComponent16.a;
        v46[0] = this.d + 12.0 * ClientComponent16.a;
        FloatState5.n(v46);
        
        v47 = new Object[8];
        v47[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var5_2);
        v47[6] = var12_9;
        v47[5] = ClientComponent16.a;
        v47[4] = 15;
        v47[3] = ClientComponent16.a * 2.0;
        v47[2] = (this.f - 26.0 * ClientComponent16.a) * Mth.clamp((double)((this.m.a(new Object[0]) - this.m.p) / (this.m.q - this.m.p)), (double)0.0, (double)1.0) + ClientComponent16.a * 2.0;
        v47[1] = this.e + this.g * 0.75 - ClientComponent16.a;
        v47[0] = this.d + 12.0 * ClientComponent16.a;
        FloatState5.n(v47);
        return;
lbl289:
        // 1 sources

        v48 = this;
    
        v48.g = 0.0;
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
        block59: {
            block60: {
                var2_2 = (Double)var1_1[0];
                var4_3 = (Double)var1_1[1];
                var6_4 = (Long)var1_1[2];
                var8_5 = (Integer)var1_1[3];
                v0 = var6_4;
                var9_6 = v0 ^ 116143969914237L;
                var11_7 = v0 ^ 119002350674597L;
                var13_8 = v0 ^ 73481714927895L;
                var15_9 = v0 ^ 135202893088832L;
                var17_10 = v0 ^ 69278787527493L;
                var19_11 = v0 ^ 53431551140041L;
                var21_12 = v0 ^ 131933274035283L;
                var23_13 = v0 ^ 44134408863756L;
                var25_14 = v0 ^ 85852200628034L;
                var27_15 = v0 ^ 63578170082042L;
                var29_16 = v0 ^ 0L;
                var31_17 = v0 ^ 19681506088266L;
                var33_18 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var6_4);
                
                v1 = new Object[7];
                v1[6] = this.g;
                v1[5] = this.f;
                v1[4] = var15_9;
                v1[3] = this.e;
                v1[2] = this.d;
                v1[1] = var4_3;
                v1[0] = var2_2;
                v2 = ClientComponent16.f(v1);
            
                {
                    if (!v2) break block59;
                    v10 = new Object[1];
                    v10[0] = var23_13;
                    v11 = this.m.d(v10);
                }
                if (!v11) break block59;
                this.k.a(new Object[0]);
                if (var8_5 != 0) ** GOTO lbl235
                v12 = new Object[7];
                v12[6] = ClientComponent16.a * 10.0;
                v12[5] = this.f - 24.0 * ClientComponent16.a;
                v12[4] = var15_9;
                v12[3] = this.e + this.g * 0.75 - ClientComponent16.a * 5.0;
                v12[2] = this.d + 12.0 * ClientComponent16.a;
                v12[1] = var4_3;
                v12[0] = var2_2;
                if (ClientComponent16.f(v12)) {
                    var34_19 = var2_2 - (this.d + 12.0 * ClientComponent16.a);
                    var36_22 = var34_19 / (this.f - 24.0 * ClientComponent16.a);
                    var36_22 *= this.m.q - this.m.p;
                    v13 = new Object[3];
                    v13[2] = this.m.r;
                    v13[1] = var36_22 += this.m.p;
                    v13[0] = var21_12;
                    v14 = new Object[2];
                    v14[1] = var25_14;
                    v14[0] = LongState15.a(v13);
                    this.m.c(v14);
                    return true;
                }
                v15 = new Object[1];
                v15[0] = var27_15;
                v16 = new Object[1];
                v16[0] = var9_6;
                v17 = new Object[1];
                v17[0] = var27_15;
                v18 = new Object[2];
                v18[1] = "-";
                v18[0] = var17_10;
                v19 = new Object[1];
                v19[0] = var27_15;
                v20 = new Object[1];
                v20[0] = var9_6;
                v21 = new Object[7];
                v21[6] = ClientAccessor23.a(v19).h(v20) + 2.0 * ClientComponent16.a;
                v21[5] = ClientAccessor23.a(v17).f(v18) + 2.0 * ClientComponent16.a;
                v21[4] = var15_9;
                v21[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v15).h(v16) / 2.0 - ClientComponent16.a;
                v21[2] = this.d + 5.0 * ClientComponent16.a;
                v21[1] = var4_3;
                v21[0] = var2_2;
                
                
                if (!ClientComponent16.f(v21)) ** GOTO lbl163
            
            
                {
                    v25 = new Object[2];
                    v25[1] = var11_7;
                    v25[0] = 340;
                    var34_20 = ClientComponent112.a(v25) != false ? this.m.r * 10.0 : this.m.r;
                }
                
                v26 = new Object[2];
                v26[1] = var25_14;
                v26[0] = Mth.clamp((double)(this.m.a(new Object[0]) - var34_20), (double)this.m.p, (double)this.m.q);
                this.m.c(v26);
                ClientComponent16.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                break block59;
lbl163:
                // 1 sources

                v27 = new Object[1];
                v27[0] = var27_15;
                v28 = new Object[2];
                v28[1] = "+";
                v28[0] = var17_10;
                v29 = new Object[1];
                v29[0] = var27_15;
                v30 = new Object[1];
                v30[0] = var9_6;
                v31 = new Object[1];
                v31[0] = var27_15;
                v32 = new Object[2];
                v32[1] = "+";
                v32[0] = var17_10;
                v33 = new Object[1];
                v33[0] = var27_15;
                v34 = new Object[1];
                v34[0] = var9_6;
                v35 = new Object[7];
                v35[6] = ClientAccessor23.a(v33).h(v34) + 2.0 * ClientComponent16.a;
                v35[5] = ClientAccessor23.a(v31).f(v32) + 2.0 * ClientComponent16.a;
                v35[4] = var15_9;
                v35[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v29).h(v30) / 2.0 - ClientComponent16.a;
                v35[2] = this.d + this.f - 7.0 * ClientComponent16.a - ClientAccessor23.a(v27).f(v28);
                v35[1] = var4_3;
                v35[0] = var2_2;
                v36 = ClientComponent16.f(v35);
            
                
                
                if (!v36) break block59;
            
            
                {
                    v41 = new Object[2];
                    v41[1] = var11_7;
                    v41[0] = 340;
                    var34_21 = ClientComponent112.a(v41) != false ? this.m.r * 10.0 : this.m.r;
                }
                
                v42 = new Object[2];
                v42[1] = var25_14;
                v42[0] = Mth.clamp((double)(this.m.a(new Object[0]) + var34_21), (double)this.m.p, (double)this.m.q);
                this.m.c(v42);
                ClientComponent16.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                break block59;
lbl235:
                // 1 sources

                v43 = var8_5;
            
                
                v45 = 1;
            
                {
                    if (v43 != v45) break block60;
                    v51 = new Object[1];
                    v51[0] = var19_11;
                    v52 = this.m.b(v51);
                }
                if (v52) {
                    this.m.c(new Object[]{this.m.c(new Object[0]) == false});
                    return true;
                }
            }
            
            v53 = 2;
        
            
            if (var8_5 == v53) {
                v55 = new Object[2];
                v55[1] = var31_17;
                v55[0] = new SetPopup2(var13_8, this.m);
                ClickGuiScreen.j.a(v55);
            }
        
        }
        v57 = new Object[4];
        v57[3] = var8_5;
        v57[2] = var29_16;
        v57[1] = var4_3;
        v57[0] = var2_2;
        return super.a(v57);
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
        block16: {
            long l;
            double d;
            double d2;
            int n2;
            double d3;
            double d4;
            block17: {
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
                long l6 = l3 ^ 0x71F5C6DB0871L;
                long l7 = l3 ^ 0x17C314F3A73FL;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
                
                n = n2;
                if (callSite == null) break block16;
            
                {
                    if (n != 0) break block17;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    bl = this.m.d(objectArray2);
                }
                if (bl) {
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = a * 10.0;
                    objectArray3[5] = this.f - 24.0 * a;
                    objectArray3[4] = l4;
                    objectArray3[3] = this.e + this.g * 0.75 - a * 5.0;
                    objectArray3[2] = this.d + 12.0 * a;
                    objectArray3[1] = d3;
                    objectArray3[0] = d4;
                    boolean bl2 = ClientComponent16.f(objectArray3);
                    if (bl2) {
                        this.k.a(new Object[0]);
                        double d5 = d4 - (this.d + 12.0 * a);
                        double d6 = d5 / (this.f - 24.0 * a);
                        d6 *= this.m.q - this.m.p;
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = this.m.r;
                        objectArray4[1] = d6 += this.m.p;
                        objectArray4[0] = l5;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l7;
                        objectArray5[0] = LongState15.a(objectArray4);
                        this.m.c(objectArray5);
                        this.k.a(new Object[0]);
                        return true;
                    }
                }
            }
            Object[] objectArray6 = new Object[6];
            objectArray6[5] = l;
            objectArray6[4] = d;
            objectArray6[3] = d2;
            objectArray6[2] = n2;
            objectArray6[1] = d3;
            objectArray6[0] = d4;
            n = super.b(objectArray6) ? 1 : 0;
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

