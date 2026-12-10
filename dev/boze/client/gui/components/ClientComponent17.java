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
import dev.boze.client.gui.popups.SetPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ValueSetting9;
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
public class ClientComponent17
extends GuiHelper3
implements MinecraftAccessor {
    private final ValueSetting9 m;
    private double n = 0.0;

    public ClientComponent17(ValueSetting9 valueSetting9, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(valueSetting9, guiHelper4, d, d2, d3, d4);
        this.m = valueSetting9;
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
            var2_2 = (Long)var1_1[0];
            var5_3 = (GuiGraphicsExtractor)var1_1[1];
            var6_4 = (Integer)var1_1[2];
            var7_5 = (Integer)var1_1[3];
            var4_6 = ((Float)var1_1[4]).floatValue();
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
            
            v1 = this;
        
            {
                v6 = new Object[1];
                v6[0] = var20_13;
                if (!v1.m.d(v6)) ** GOTO lbl288
                v7 = new Object[1];
                v7[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var2_2) + 4);
                this.g = ClientComponent17.a(v7);
                v8 = new Object[5];
                v8[4] = Float.valueOf(var4_6);
                v8[3] = var7_5;
                v8[2] = var6_4;
                v8[1] = var5_3;
                v8[0] = var10_8;
                super.a(v8);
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
                v11 = new Object[1];
                v11[0] = var22_14;
                v12 = new Object[1];
                v12[0] = var8_7;
                v13 = new Object[5];
                v13[4] = var24_15;
                v13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                v13[2] = this.e + this.g * 0.33 - ClientAccessor23.a(v11).h(v12) / 2.0;
                v13[1] = this.d + 6.0 * ClientComponent17.a;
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
                        var31_20 = this.d + this.f - ClientComponent17.a * 6.0 - var29_18;
                        
                        
                        if (!this.m.c(new Object[0])) break block32;
                    
                        v17 = new Object[8];
                        v17[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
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
                    v20[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                    v20[3] = var29_18;
                    v20[2] = this.e + var29_18 * 2.0;
                    v20[1] = var31_20;
                    v20[0] = var26_16;
                    FloatState5.p(v20);
                    v21 = new Object[5];
                    v21[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                    v21[3] = var29_18;
                    v21[2] = this.e + var29_18 * 4.0;
                    v21[1] = var31_20;
                    v21[0] = var26_16;
                    FloatState5.p(v21);
                    v22 = new Object[5];
                    v22[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                    v22[3] = var29_18;
                    v22[2] = this.e + var29_18 * 6.0;
                    v22[1] = var31_20;
                    v22[0] = var26_16;
                    FloatState5.p(v22);
                }
                this.n = ClientComponent17.a * 6.0 + var29_18 / 2.0;
            }
            var29_19 = new DecimalFormat("#.###");
            var30_21 = var29_19.format(this.m.a(new Object[0]));
            
            v23 = this;
        
            {
                if (!(v23.m.a(new Object[0]).floatValue() >= 0.0f)) break block34;
                v28 = var30_21;
            }
            if (v28.startsWith("-")) {
                var30_21 = var30_21.substring(1);
            }
        }
        v29 = new Object[1];
        v29[0] = var22_14;
        v30 = new Object[1];
        v30[0] = var22_14;
        v31 = new Object[2];
        v31[1] = var30_21;
        v31[0] = var16_11;
        v32 = new Object[1];
        v32[0] = var22_14;
        v33 = new Object[1];
        v33[0] = var8_7;
        v34 = new Object[5];
        v34[4] = var24_15;
        v34[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v34[2] = this.e + this.g * 0.25 - ClientAccessor23.a(v32).h(v33) / 2.0;
        v34[1] = this.d + this.f - 6.0 * ClientComponent17.a - this.n - ClientAccessor23.a(v30).f(v31);
        v34[0] = var30_21;
        ClientAccessor23.a(v29).j(v34);
        v35 = new Object[1];
        v35[0] = var22_14;
        v36 = new Object[1];
        v36[0] = var22_14;
        v37 = new Object[1];
        v37[0] = var8_7;
        v38 = new Object[5];
        v38[4] = var24_15;
        v38[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v38[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v36).h(v37) / 2.0;
        v38[1] = this.d + 6.0 * ClientComponent17.a;
        v38[0] = "-";
        ClientAccessor23.a(v35).j(v38);
        v39 = new Object[1];
        v39[0] = var22_14;
        v40 = new Object[1];
        v40[0] = var22_14;
        v41 = new Object[2];
        v41[1] = "+";
        v41[0] = var16_11;
        v42 = new Object[1];
        v42[0] = var22_14;
        v43 = new Object[1];
        v43[0] = var8_7;
        v44 = new Object[5];
        v44[4] = var24_15;
        v44[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v44[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v42).h(v43) / 2.0;
        v44[1] = this.d + this.f - 6.0 * ClientComponent17.a - ClientAccessor23.a(v40).f(v41);
        v44[0] = "+";
        ClientAccessor23.a(v39).j(v44);
        v45 = new Object[8];
        v45[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var2_2);
        v45[6] = var12_9;
        v45[5] = ClientComponent17.a;
        v45[4] = 15;
        v45[3] = ClientComponent17.a * 2.0;
        v45[2] = this.f - 24.0 * ClientComponent17.a - this.n;
        v45[1] = this.e + this.g * 0.75 - ClientComponent17.a;
        v45[0] = this.d + 12.0 * ClientComponent17.a;
        FloatState5.n(v45);
        
        v46 = new Object[8];
        v46[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var2_2);
        v46[6] = var12_9;
        v46[5] = ClientComponent17.a;
        v46[4] = 15;
        v46[3] = ClientComponent17.a * 2.0;
        v46[2] = (this.f - 26.0 * ClientComponent17.a) * (double)Mth.clamp((float)((this.m.a(new Object[0]).floatValue() - this.m.p) / (this.m.q - this.m.p)), (float)0.0f, (float)1.0f) + ClientComponent17.a * 2.0;
        v46[1] = this.e + this.g * 0.75 - ClientComponent17.a;
        v46[0] = this.d + 12.0 * ClientComponent17.a;
        FloatState5.n(v46);
        return;
lbl288:
        // 1 sources

        v47 = this;
    
        v47.g = 0.0;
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
        block58: {
            block59: {
                block60: {
                    var3_2 = (Double)var1_1[0];
                    var5_3 = (Double)var1_1[1];
                    var7_4 = (Long)var1_1[2];
                    var2_5 = (Integer)var1_1[3];
                    v0 = var7_4;
                    var9_6 = v0 ^ 116143969914237L;
                    var11_7 = v0 ^ 119002350674597L;
                    var13_8 = v0 ^ 83430779341143L;
                    var15_9 = v0 ^ 135202893088832L;
                    var17_10 = v0 ^ 69278787527493L;
                    var19_11 = v0 ^ 53431551140041L;
                    var21_12 = v0 ^ 44134408863756L;
                    var23_13 = v0 ^ 63578170082042L;
                    var25_14 = v0 ^ 128562603833904L;
                    var27_15 = v0 ^ 0L;
                    var29_16 = v0 ^ 19681506088266L;
                    var31_17 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                    
                    v1 = new Object[7];
                    v1[6] = this.g;
                    v1[5] = this.f;
                    v1[4] = var15_9;
                    v1[3] = this.e;
                    v1[2] = this.d;
                    v1[1] = var5_3;
                    v1[0] = var3_2;
                    v2 = ClientComponent17.f(v1);
                
                    {
                        if (!v2) break block58;
                        v10 = new Object[1];
                        v10[0] = var21_12;
                        v11 = this.m.d(v10);
                    }
                    if (!v11) break block58;
                    this.k.a(new Object[0]);
                    if (var2_5 != 0) break block60;
                    v12 = new Object[7];
                    v12[6] = ClientComponent17.a * 8.0;
                    v12[5] = this.f - 24.0 * ClientComponent17.a - this.n;
                    v12[4] = var15_9;
                    v12[3] = this.e + this.g * 0.75 - ClientComponent17.a * 4.0;
                    v12[2] = this.d + 12.0 * ClientComponent17.a;
                    v12[1] = var5_3;
                    v12[0] = var3_2;
                    if (!ClientComponent17.f(v12)) ** GOTO lbl97
                    var32_18 = var3_2 - (this.d + 12.0 * ClientComponent17.a);
                    var34_21 = var32_18 / (this.f - 24.0 * ClientComponent17.a - this.n);
                    var34_21 *= (double)(this.m.q - this.m.p);
                    var34_21 += (double)this.m.p;
                    
                    v13 = new Object[3];
                    v13[2] = var25_14;
                    v13[1] = Float.valueOf(this.m.r);
                    v13[0] = Float.valueOf((float)var34_21);
                    this.m.c(new Object[]{Float.valueOf(LongState15.b(v13))});
                    return true;
lbl97:
                    // 1 sources

                    v14 = new Object[1];
                    v14[0] = var23_13;
                    v15 = new Object[1];
                    v15[0] = var9_6;
                    v16 = new Object[1];
                    v16[0] = var23_13;
                    v17 = new Object[2];
                    v17[1] = "-";
                    v17[0] = var17_10;
                    v18 = new Object[1];
                    v18[0] = var23_13;
                    v19 = new Object[1];
                    v19[0] = var9_6;
                    v20 = new Object[7];
                    v20[6] = ClientAccessor23.a(v18).h(v19) + 2.0 * ClientComponent17.a;
                    v20[5] = ClientAccessor23.a(v16).f(v17) + 2.0 * ClientComponent17.a;
                    v20[4] = var15_9;
                    v20[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v14).h(v15) / 2.0 - ClientComponent17.a;
                    v20[2] = this.d + 5.0 * ClientComponent17.a;
                    v20[1] = var5_3;
                    v20[0] = var3_2;
                    v21 = ClientComponent17.f(v20);
                
                    
                    
                    if (!v21) ** GOTO lbl158
                
                
                    {
                        v26 = new Object[2];
                        v26[1] = var11_7;
                        v26[0] = 340;
                        var32_19 = ClientComponent112.a(v26) != false ? this.m.r * 10.0f : this.m.r;
                    }
                    
                    this.m.c(new Object[]{Float.valueOf(Mth.clamp((float)(this.m.a(new Object[0]).floatValue() - var32_19), (float)this.m.p, (float)this.m.q))});
                    ClientComponent17.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
lbl158:
                    // 1 sources

                    v27 = new Object[1];
                    v27[0] = var23_13;
                    v28 = new Object[2];
                    v28[1] = "+";
                    v28[0] = var17_10;
                    v29 = new Object[1];
                    v29[0] = var23_13;
                    v30 = new Object[1];
                    v30[0] = var9_6;
                    v31 = new Object[1];
                    v31[0] = var23_13;
                    v32 = new Object[2];
                    v32[1] = "+";
                    v32[0] = var17_10;
                    v33 = new Object[1];
                    v33[0] = var23_13;
                    v34 = new Object[1];
                    v34[0] = var9_6;
                    v35 = new Object[7];
                    v35[6] = ClientAccessor23.a(v33).h(v34) + 2.0 * ClientComponent17.a;
                    v35[5] = ClientAccessor23.a(v31).f(v32) + 2.0 * ClientComponent17.a;
                    v35[4] = var15_9;
                    v35[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v29).h(v30) / 2.0 - ClientComponent17.a;
                    v35[2] = this.d + this.f - 7.0 * ClientComponent17.a - ClientAccessor23.a(v27).f(v28);
                    v35[1] = var5_3;
                    v35[0] = var3_2;
                    v36 = ClientComponent17.f(v35);
                
                    
                    
                    if (v36 == false) return true;
                
                
                    {
                        v41 = new Object[2];
                        v41[1] = var11_7;
                        v41[0] = 340;
                        var32_20 = ClientComponent112.a(v41) != false ? this.m.r * 10.0f : this.m.r;
                    }
                    this.m.c(new Object[]{Float.valueOf(Mth.clamp((float)(this.m.a(new Object[0]).floatValue() + var32_20), (float)this.m.p, (float)this.m.q))});
                    ClientComponent17.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                v42 = 1;
            
                {
                    if (var2_5 != v42) break block59;
                    v48 = new Object[1];
                    v48[0] = var19_11;
                    v49 = this.m.b(v48);
                }
                if (v49) {
                    this.m.c(new Object[]{this.m.c(new Object[0]) == false});
                    return true;
                }
            }
            
            v50 = 2;
        
            
            if (var2_5 == v50) {
                v52 = new Object[2];
                v52[1] = var29_16;
                v52[0] = new SetPopup3(var13_8, this.m);
                ClickGuiScreen.j.a(v52);
            }
        
        }
        v54 = new Object[4];
        v54[3] = var2_5;
        v54[2] = var27_15;
        v54[1] = var5_3;
        v54[0] = var3_2;
        return super.a(v54);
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
                long l5 = l3 ^ 0x71F5C6DB0871L;
                l = l3 ^ 0L;
                long l6 = l3 ^ 0x2D3B414D724DL;
                CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
                
                n = n2;
                if (callSite == null) break block16;
            
                {
                    if (n != 0) break block17;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    bl = this.m.d(objectArray2);
                }
                if (bl) {
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = a * 8.0;
                    objectArray3[5] = this.f - 24.0 * a - this.n;
                    objectArray3[4] = l4;
                    objectArray3[3] = this.e + this.g * 0.75 - a * 4.0;
                    objectArray3[2] = this.d + 12.0 * a;
                    objectArray3[1] = d3;
                    objectArray3[0] = d4;
                    if (ClientComponent17.f(objectArray3)) {
                        this.k.a(new Object[0]);
                        double d5 = d4 - (this.d + 12.0 * a);
                        double d6 = d5 / (this.f - 24.0 * a - this.n);
                        d6 *= (double)(this.m.q - this.m.p);
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = l6;
                        objectArray4[1] = Float.valueOf(this.m.r);
                        objectArray4[0] = Float.valueOf((float)(d6 += (double)this.m.p));
                        this.m.c(new Object[]{Float.valueOf(LongState15.b(objectArray4))});
                        this.k.a(new Object[0]);
                        return true;
                    }
                }
            }
            Object[] objectArray5 = new Object[6];
            objectArray5[5] = l;
            objectArray5[4] = d;
            objectArray5[3] = d2;
            objectArray5[2] = n2;
            objectArray5[1] = d3;
            objectArray5[0] = d4;
            n = super.b(objectArray5) ? 1 : 0;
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

