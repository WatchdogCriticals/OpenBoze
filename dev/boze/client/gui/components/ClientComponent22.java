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
import dev.boze.client.gui.popups.SetPopup4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ValueSetting2;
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
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent22
extends GuiHelper3
implements MinecraftAccessor {
    private final ValueSetting2 m;
    private double n = 0.0;
    private static final Map q = new HashMap(13);

    public ClientComponent22(ValueSetting2 valueSetting2, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(valueSetting2, guiHelper4, d, d2, d3, d4);
        this.m = valueSetting2;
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
        block31: {
            var5_2 = (Long)var1_1[0];
            var3_3 = (GuiGraphicsExtractor)var1_1[1];
            var7_4 = (Integer)var1_1[2];
            var2_5 = (Integer)var1_1[3];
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
                v5 = new Object[1];
                v5[0] = var20_13;
                if (!v1.m.d(v5)) ** GOTO lbl284
                v6 = new Object[1];
                v6[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var5_2) + 4);
                this.g = ClientComponent22.a(v6);
                v7 = new Object[5];
                v7[4] = Float.valueOf(var4_6);
                v7[3] = var2_5;
                v7[2] = var7_4;
                v7[1] = var3_3;
                v7[0] = var10_8;
                super.a(v7);
                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var5_2);
                v8 = new Object[6];
                v8[5] = this.j;
                v8[4] = this.g;
                v8[3] = this.f;
                v8[2] = this.e;
                v8[1] = var14_10;
                v8[0] = this.d;
                FloatState5.g(v8);
                v9 = new Object[1];
                v9[0] = var22_14;
                v10 = new Object[1];
                v10[0] = var22_14;
                v11 = new Object[1];
                v11[0] = var8_7;
                v12 = new Object[5];
                v12[4] = var24_15;
                v12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                v12[2] = this.e + this.g * 0.33 - ClientAccessor23.a(v10).h(v11) / 2.0;
                v12[1] = this.d + 6.0 * ClientComponent22.a;
                v12[0] = this.b;
                ClientAccessor23.a(v9).j(v12);
                this.n = 0.0;
                v13 = this.m;
            }
            v14 = new Object[1];
            v14[0] = var18_12;
            if (v13.b(v14)) {
                block30: {
                    block29: {
                        var29_18 = this.g / 18.0;
                        var31_20 = this.d + this.f - ClientComponent22.a * 6.0 - var29_18;
                        
                        
                        if (!this.m.c(new Object[0])) break block29;
                    
                        v16 = new Object[8];
                        v16[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                        v16[6] = var12_9;
                        v16[5] = var29_18 / 2.0;
                        v16[4] = 15;
                        v16[3] = var29_18 * 5.0;
                        v16[2] = var29_18;
                        v16[1] = this.e + var29_18 * 2.0;
                        v16[0] = var31_20;
                        FloatState5.n(v16);
                        break block30;
                    
                    }
                    v19 = new Object[5];
                    v19[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v19[3] = var29_18;
                    v19[2] = this.e + var29_18 * 2.0;
                    v19[1] = var31_20;
                    v19[0] = var26_16;
                    FloatState5.p(v19);
                    v20 = new Object[5];
                    v20[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v20[3] = var29_18;
                    v20[2] = this.e + var29_18 * 4.0;
                    v20[1] = var31_20;
                    v20[0] = var26_16;
                    FloatState5.p(v20);
                    v21 = new Object[5];
                    v21[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
                    v21[3] = var29_18;
                    v21[2] = this.e + var29_18 * 6.0;
                    v21[1] = var31_20;
                    v21[0] = var26_16;
                    FloatState5.p(v21);
                }
                this.n = ClientComponent22.a * 6.0 + var29_18 / 2.0;
            }
            var29_19 = this.m.a(new Object[0]).toString();
            
            v22 = this;
        
            {
                if (v22.m.a(new Object[0]) < 0) break block31;
                v27 = var29_19;
            }
            if (v27.startsWith("-")) {
                var29_19 = var29_19.substring(1);
            }
        }
        v28 = new Object[1];
        v28[0] = var22_14;
        v29 = new Object[1];
        v29[0] = var22_14;
        v30 = new Object[2];
        v30[1] = var29_19;
        v30[0] = var16_11;
        v31 = new Object[1];
        v31[0] = var22_14;
        v32 = new Object[1];
        v32[0] = var8_7;
        v33 = new Object[5];
        v33[4] = var24_15;
        v33[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v33[2] = this.e + this.g * 0.25 - ClientAccessor23.a(v31).h(v32) / 2.0;
        v33[1] = this.d + this.f - 6.0 * ClientComponent22.a - this.n - ClientAccessor23.a(v29).f(v30);
        v33[0] = var29_19;
        ClientAccessor23.a(v28).j(v33);
        v34 = new Object[1];
        v34[0] = var22_14;
        v35 = new Object[1];
        v35[0] = var22_14;
        v36 = new Object[1];
        v36[0] = var8_7;
        v37 = new Object[5];
        v37[4] = var24_15;
        v37[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v37[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v35).h(v36) / 2.0;
        v37[1] = this.d + 6.0 * ClientComponent22.a;
        v37[0] = "-";
        ClientAccessor23.a(v34).j(v37);
        v38 = new Object[1];
        v38[0] = var22_14;
        v39 = new Object[1];
        v39[0] = var22_14;
        v40 = new Object[2];
        v40[1] = "+";
        v40[0] = var16_11;
        v41 = new Object[1];
        v41[0] = var22_14;
        v42 = new Object[1];
        v42[0] = var8_7;
        v43 = new Object[5];
        v43[4] = var24_15;
        v43[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var5_2);
        v43[2] = this.e + this.g * 0.7 - ClientAccessor23.a(v41).h(v42) / 2.0;
        v43[1] = this.d + this.f - 6.0 * ClientComponent22.a - ClientAccessor23.a(v39).f(v40);
        v43[0] = "+";
        ClientAccessor23.a(v38).j(v43);
        v44 = new Object[8];
        v44[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1452381910723177108L, (long)var5_2);
        v44[6] = var12_9;
        v44[5] = ClientComponent22.a;
        v44[4] = 15;
        v44[3] = ClientComponent22.a * 2.0;
        v44[2] = this.f - 24.0 * ClientComponent22.a;
        v44[1] = this.e + this.g * 0.75 - ClientComponent22.a;
        v44[0] = this.d + 12.0 * ClientComponent22.a;
        FloatState5.n(v44);
        
        v45 = new Object[8];
        v45[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)var5_2);
        v45[6] = var12_9;
        v45[5] = ClientComponent22.a;
        v45[4] = 15;
        v45[3] = ClientComponent22.a * 2.0;
        v45[2] = (this.f - 26.0 * ClientComponent22.a) * Mth.clamp((double)((double)(this.m.a(new Object[0]) - this.m.p) / (double)(this.m.q - this.m.p)), (double)0.0, (double)1.0) + ClientComponent22.a * 2.0;
        v45[1] = this.e + this.g * 0.75 - ClientComponent22.a;
        v45[0] = this.d + 12.0 * ClientComponent22.a;
        FloatState5.n(v45);
        return;
lbl284:
        // 1 sources

        v46 = this;
    
        v46.g = 0.0;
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
        block64: {
            block65: {
                block66: {
                    var3_2 = (Double)var1_1[0];
                    var5_3 = (Double)var1_1[1];
                    var7_4 = (Long)var1_1[2];
                    var2_5 = (Integer)var1_1[3];
                    v0 = var7_4;
                    var9_6 = v0 ^ 116143969914237L;
                    var11_7 = v0 ^ 119002350674597L;
                    var13_8 = v0 ^ 71847550572711L;
                    var15_9 = v0 ^ 135202893088832L;
                    var17_10 = v0 ^ 69278787527493L;
                    var19_11 = v0 ^ 53431551140041L;
                    var21_12 = v0 ^ 44134408863756L;
                    var23_13 = v0 ^ 63578170082042L;
                    var25_14 = v0 ^ 0L;
                    var27_15 = v0 ^ 78895932300867L;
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
                    v2 = ClientComponent22.f(v1);
                
                    {
                        if (!v2) break block64;
                        v10 = new Object[1];
                        v10[0] = var21_12;
                        v11 = this.m.d(v10);
                    }
                    if (!v11) break block64;
                    this.k.a(new Object[0]);
                    if (var2_5 != 0) break block66;
                    v12 = new Object[7];
                    v12[6] = ClientComponent22.a * 10.0;
                    v12[5] = this.f - 24.0 * ClientComponent22.a;
                    v12[4] = var15_9;
                    v12[3] = this.e + this.g * 0.75 - ClientComponent22.a * 5.0;
                    v12[2] = this.d + 12.0 * ClientComponent22.a;
                    v12[1] = var5_3;
                    v12[0] = var3_2;
                    if (!ClientComponent22.f(v12)) ** GOTO lbl96
                    var32_18 = var3_2 - (this.d + 12.0 * ClientComponent22.a);
                    var34_21 = var32_18 / (this.f - 24.0 * ClientComponent22.a);
                    var34_21 *= (double)(this.m.q - this.m.p);
                    var34_21 += (double)this.m.p;
                    
                    v13 = new Object[2];
                    v13[1] = var13_8;
                    v13[0] = (int)var34_21;
                    this.m.c(v13);
                    return true;
lbl96:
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
                    v20[6] = ClientAccessor23.a(v18).h(v19) + 2.0 * ClientComponent22.a;
                    v20[5] = ClientAccessor23.a(v16).f(v17) + 2.0 * ClientComponent22.a;
                    v20[4] = var15_9;
                    v20[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v14).h(v15) / 2.0 - ClientComponent22.a;
                    v20[2] = this.d + 5.0 * ClientComponent22.a;
                    v20[1] = var5_3;
                    v20[0] = var3_2;
                    v21 = ClientComponent22.f(v20);
                
                    
                    
                    if (!v21) ** GOTO lbl164
                
                
                    {
                        v27 = new Object[2];
                        v27[1] = var11_7;
                        v27[0] = 340;
                        var32_19 = ClientComponent112.a(v27) != false ? this.m.r * 10 : this.m.r;
                    }
                    
                    v28 = new Object[2];
                    v28[1] = var13_8;
                    v28[0] = Mth.clamp((int)(this.m.a(new Object[0]) - var32_19), (int)this.m.p, (int)this.m.q);
                    this.m.c(v28);
                    ClientComponent22.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
lbl164:
                    // 1 sources

                    v29 = new Object[1];
                    v29[0] = var23_13;
                    v30 = new Object[2];
                    v30[1] = "+";
                    v30[0] = var17_10;
                    v31 = new Object[1];
                    v31[0] = var23_13;
                    v32 = new Object[1];
                    v32[0] = var9_6;
                    v33 = new Object[1];
                    v33[0] = var23_13;
                    v34 = new Object[2];
                    v34[1] = "+";
                    v34[0] = var17_10;
                    v35 = new Object[1];
                    v35[0] = var23_13;
                    v36 = new Object[1];
                    v36[0] = var9_6;
                    v37 = new Object[7];
                    v37[6] = ClientAccessor23.a(v35).h(v36) + 2.0 * ClientComponent22.a;
                    v37[5] = ClientAccessor23.a(v33).f(v34) + 2.0 * ClientComponent22.a;
                    v37[4] = var15_9;
                    v37[3] = this.e + this.g * 0.7 - ClientAccessor23.a(v31).h(v32) / 2.0 - ClientComponent22.a;
                    v37[2] = this.d + this.f - 6.0 * ClientComponent22.a - ClientAccessor23.a(v29).f(v30);
                    v37[1] = var5_3;
                    v37[0] = var3_2;
                    v38 = ClientComponent22.f(v37);
                
                    
                    
                    if (v38 == false) return true;
                
                
                    {
                        v44 = new Object[2];
                        v44[1] = var11_7;
                        v44[0] = 340;
                        var32_20 = ClientComponent112.a(v44) != false ? this.m.r * 10 : this.m.r;
                    }
                    v45 = new Object[2];
                    v45[1] = var13_8;
                    v45[0] = Mth.clamp((int)(this.m.a(new Object[0]) + var32_20), (int)this.m.p, (int)this.m.q);
                    this.m.c(v45);
                    ClientComponent22.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                v46 = 1;
            
                {
                    if (var2_5 != v46) break block65;
                    v52 = new Object[1];
                    v52[0] = var19_11;
                    v53 = this.m.b(v52);
                }
                if (v53) {
                    this.m.c(new Object[]{this.m.c(new Object[0]) == false});
                    return true;
                }
            }
            
            v54 = 2;
        
            
            if (var2_5 == v54) {
                v56 = new Object[2];
                v56[1] = var29_16;
                v56[0] = new SetPopup4(var27_15, this.m);
                ClickGuiScreen.j.a(v56);
            }
        
        }
        v58 = new Object[4];
        v58[3] = var2_5;
        v58[2] = var25_14;
        v58[1] = var5_3;
        v58[0] = var3_2;
        return super.a(v58);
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
                long l4 = l3 ^ 0x188E5EA290DAL;
                long l5 = l3 ^ 0x23217172003DL;
                long l6 = l3 ^ 0x71F5C6DB0871L;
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
                    objectArray3[4] = l5;
                    objectArray3[3] = this.e + this.g * 0.75 - a * 5.0;
                    objectArray3[2] = this.d + 12.0 * a;
                    objectArray3[1] = d3;
                    objectArray3[0] = d4;
                    boolean bl2 = ClientComponent22.f(objectArray3);
                    if (bl2) {
                        this.k.a(new Object[0]);
                        double d5 = d4 - (this.d + 12.0 * a);
                        double d6 = d5 / (this.f - 24.0 * a);
                        d6 *= (double)(this.m.q - this.m.p);
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l4;
                        objectArray4[0] = (int)(d6 += (double)this.m.p);
                        this.m.c(objectArray4);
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
}

