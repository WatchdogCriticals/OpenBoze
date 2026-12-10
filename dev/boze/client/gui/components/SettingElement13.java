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

import dev.boze.api.option.ModeOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor8;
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
public class SettingElement13
extends GuiHelper5
implements MinecraftAccessor {
    private final ModeOption m;
    public boolean n = false;
    private static final Map q = new HashMap(13);

    public SettingElement13(ModeOption modeOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(modeOption, guiHelper4, d, d2, d3, d4);
        this.m = modeOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        String string;
        ClientAccessor23 clientAccessor23;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        String string2;
        ClientAccessor23 clientAccessor232;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        String string3;
        ClientAccessor23 clientAccessor233;
        double d19;
        double d20;
        int n;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block52: {
            double d21;
            double d22;
            double d23;
            double d24;
            double d25;
            long l6;
            block55: {
                block53: {
                    double d26;
                    double d27;
                    double d28;
                    double d29;
                    double d30;
                    double d31;
                    double d32;
                    block51: {
                        block50: {
                            double d33;
                            double d34;
                            block49: {
                                block48: {
                                    block45: {
                                        double d35;
                                        block47: {
                                            double d36;
                                            long l7;
                                            block46: {
                                                boolean bl2;
                                                double d37;
                                                double d38;
                                                double d39;
                                                double d40;
                                                String string4;
                                                ClientAccessor23 clientAccessor234;
                                                boolean bl3;
                                                long l8;
                                                long l9;
                                                block54: {
                                                    block44: {
                                                        l5 = (Long)objectArray[0];
                                                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                        int n2 = (Integer)objectArray[2];
                                                        int n3 = (Integer)objectArray[3];
                                                        float f = ((Float)objectArray[4]).floatValue();
                                                        long l10 = l5;
                                                        l4 = l10 ^ 0x78A65755D918L;
                                                        l6 = l10 ^ 0x673732B58DD8L;
                                                        l9 = l10 ^ 0x7AA03220802L;
                                                        l3 = l10 ^ 0x2E058EC17720L;
                                                        l8 = l10 ^ 0x357FA65B455L;
                                                        l2 = l10 ^ 0x28D5457A569FL;
                                                        l = l10 ^ 0x67DB84E8A30EL;
                                                        long l11 = l10 ^ 0L;
                                                        l7 = l10 ^ 0x4D0181A88C0DL;
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l5);
                                                        this.g = SettingElement13.a(objectArray2);
                                                        CallSite callSite = ZkmStringPool.a("r", (long)1645763996055601478L, (long)l5);
                                                        
                                                        Object[] objectArray3 = new Object[5];
                                                        objectArray3[4] = Float.valueOf(f);
                                                        objectArray3[3] = n3;
                                                        objectArray3[2] = n2;
                                                        objectArray3[1] = guiGraphicsExtractor;
                                                        objectArray3[0] = l11;
                                                        super.a(objectArray3);
                                                        if (!(this.g < 18.0)) break block44;
                                                    
                                                        bl3 = true;
                                                        break block54;
                                                    }
                                                    bl3 = false;
                                                }
                                                bl = bl3;
                                                
                                                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l5);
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
                                                clientAccessor234 = ClientAccessor23.a(objectArray5);
                                                string4 = this.b;
                                                d40 = this.d + 6.0 * a;
                                                d39 = this.e;
                                                d38 = this.g;
                                                d37 = bl ? 0.5 : 0.25;
                                            
                                                Object[] objectArray6 = new Object[1];
                                                objectArray6[0] = l2;
                                                Object[] objectArray7 = new Object[1];
                                                objectArray7[0] = l4;
                                                Object[] objectArray8 = new Object[5];
                                                objectArray8[4] = l;
                                                objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
                                                objectArray8[2] = d39 + d38 * d37 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0;
                                                objectArray8[1] = d40;
                                                objectArray8[0] = string4;
                                                clientAccessor234.j(objectArray8);
                                                d34 = 0.0;
                                                
                                                Object[] objectArray9 = new Object[2];
                                                objectArray9[1] = this.m;
                                                objectArray9[0] = l8;
                                                bl2 = ClientAccessor8.a(objectArray9);
                                            
                                                {
                                                    if (!bl2) break block45;
                                                    d35 = this.g / (bl ? 9.0 : 18.0);
                                                }
                                                d36 = this.d + this.f - a * 6.0 - d35;
                                                
                                                
                                                if (!this.n) break block46;
                                            
                                                Object[] objectArray10 = new Object[8];
                                                objectArray10[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
                                                objectArray10[6] = l6;
                                                objectArray10[5] = d35 / 2.0;
                                                objectArray10[4] = 15;
                                                objectArray10[3] = d35 * 5.0;
                                                objectArray10[2] = d35;
                                                objectArray10[1] = this.e + d35 * 2.0;
                                                objectArray10[0] = d36;
                                                FloatState5.n(objectArray10);
                                                break block47;
                                            
                                            }
                                            Object[] objectArray11 = new Object[5];
                                            objectArray11[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
                                            objectArray11[3] = d35;
                                            objectArray11[2] = this.e + d35 * 2.0;
                                            objectArray11[1] = d36;
                                            objectArray11[0] = l7;
                                            FloatState5.p(objectArray11);
                                            Object[] objectArray12 = new Object[5];
                                            objectArray12[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
                                            objectArray12[3] = d35;
                                            objectArray12[2] = this.e + d35 * 4.0;
                                            objectArray12[1] = d36;
                                            objectArray12[0] = l7;
                                            FloatState5.p(objectArray12);
                                            Object[] objectArray13 = new Object[5];
                                            objectArray13[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
                                            objectArray13[3] = d35;
                                            objectArray13[2] = this.e + d35 * 6.0;
                                            objectArray13[1] = d36;
                                            objectArray13[0] = l7;
                                            FloatState5.p(objectArray13);
                                        }
                                        d34 = a * 6.0 + d35 / 2.0;
                                    }
                                    n = 6;
                                    
                                    if (!bl) break block48;
                                    Object[] objectArray14 = new Object[1];
                                    objectArray14[0] = l2;
                                    Object[] objectArray15 = new Object[2];
                                    objectArray15[1] = this.b;
                                    objectArray15[0] = l3;
                                    d33 = this.d + 6.0 * a + ClientAccessor23.a(objectArray14).f(objectArray15);
                                    break block49;
                                
                                }
                                d33 = this.d;
                            }
                            d20 = d33;
                            
                            if (!bl) break block50;
                            Object[] objectArray16 = new Object[1];
                            objectArray16[0] = l2;
                            Object[] objectArray17 = new Object[2];
                            objectArray17[1] = this.b;
                            objectArray17[0] = l3;
                            d32 = this.f - (6.0 * a + ClientAccessor23.a(objectArray16).f(objectArray17) + d34);
                            break block51;
                        
                        }
                        d32 = this.f;
                    }
                    d19 = d32;
                    
                    if (!Gui.x.a1.a().booleanValue()) break block52;
                
                    {
                        d25 = d20 + 6.0 * a;
                        d31 = this.e;
                        d30 = this.g;
                        d29 = bl ? 0.0 : 0.5;
                    }
                    
                    d24 = d31 + d30 * d29 + a;
                    d28 = d19;
                    d27 = 12.0;
                    d26 = a;
                
                    {
                        d23 = d28 - d27 * d26;
                        d22 = this.g;
                        if (!bl) break block53;
                    }
                    d21 = 1.0;
                    break block55;
                }
                d21 = 0.5;
            }
            Object[] objectArray18 = new Object[8];
            objectArray18[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)l5);
            objectArray18[6] = l6;
            objectArray18[5] = a * 4.0;
            objectArray18[4] = 15;
            objectArray18[3] = d22 * d21 - a * 2.0;
            objectArray18[2] = d23;
            objectArray18[1] = d24;
            objectArray18[0] = d25;
            FloatState5.n(objectArray18);
            n = 10;
        }
        
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l2;
        clientAccessor233 = ClientAccessor23.a(objectArray19);
        string3 = "<";
        d18 = d20 + (double)n * a;
        d17 = this.e;
        d16 = this.g;
        d15 = bl ? 0.5 : 0.75;
    
        
        d14 = d17 + d16 * d15;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l2;
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l4;
        d13 = ClientAccessor23.a(objectArray20).h(objectArray21);
        d12 = 2.0;
    
        {
            Object[] objectArray22 = new Object[5];
            objectArray22[4] = l;
            objectArray22[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l5);
            objectArray22[2] = d14 - d13 / d12;
            objectArray22[1] = d18;
            objectArray22[0] = string3;
            clientAccessor233.j(objectArray22);
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l2;
            clientAccessor232 = ClientAccessor23.a(objectArray23);
            string2 = this.m.getModeName();
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l2;
            Object[] objectArray25 = new Object[2];
            objectArray25[1] = this.m.getModeName();
            objectArray25[0] = l3;
            d11 = d20 + d19 * 0.5 - ClientAccessor23.a(objectArray24).f(objectArray25) * 0.5;
            d10 = this.e;
            d9 = this.g;
            d8 = bl ? 0.5 : 0.75;
        }
        
        d7 = d10 + d9 * d8;
        Object[] objectArray26 = new Object[1];
        objectArray26[0] = l2;
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l4;
        d6 = ClientAccessor23.a(objectArray26).h(objectArray27);
        d5 = 2.0;
    
        {
            Object[] objectArray28 = new Object[5];
            objectArray28[4] = l;
            objectArray28[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l5);
            objectArray28[2] = d7 - d6 / d5;
            objectArray28[1] = d11;
            objectArray28[0] = string2;
            clientAccessor232.j(objectArray28);
            Object[] objectArray29 = new Object[1];
            objectArray29[0] = l2;
            clientAccessor23 = ClientAccessor23.a(objectArray29);
            string = ">";
            Object[] objectArray30 = new Object[1];
            objectArray30[0] = l2;
            Object[] objectArray31 = new Object[2];
            objectArray31[1] = ">";
            objectArray31[0] = l3;
            d4 = d20 + d19 - (double)n * a - ClientAccessor23.a(objectArray30).f(objectArray31);
            d3 = this.e;
            d2 = this.g;
            d = bl ? 0.5 : 0.75;
        }
        Object[] objectArray32 = new Object[1];
        objectArray32[0] = l2;
        Object[] objectArray33 = new Object[1];
        objectArray33[0] = l4;
        Object[] objectArray34 = new Object[5];
        objectArray34[4] = l;
        objectArray34[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1426161919793847617L, (long)l5);
        objectArray34[2] = d3 + d2 * d - ClientAccessor23.a(objectArray32).h(objectArray33) / 2.0;
        objectArray34[1] = d4;
        objectArray34[0] = string;
        clientAccessor23.j(objectArray34);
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
        block26: {
            block27: {
                block28: {
                    var3_2 = (Double)var1_1[0];
                    var5_3 = (Double)var1_1[1];
                    var7_4 = (Long)var1_1[2];
                    var2_5 = (Integer)var1_1[3];
                    v0 = var7_4;
                    var9_6 = v0 ^ 135202893088832L;
                    var11_7 = v0 ^ 20136100732976L;
                    var13_8 = v0 ^ 0L;
                    var15_9 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                    
                    v1 = new Object[7];
                    v1[6] = this.g;
                    v1[5] = this.f;
                    v1[4] = var9_6;
                    v1[3] = this.e;
                    v1[2] = this.d;
                    v1[1] = var5_3;
                    v1[0] = var3_2;
                    v2 = SettingElement13.f(v1);
                
                    {
                        if (!v2) break block26;
                        if (var2_5 != 0) break block27;
                    }
                    this.k.a(new Object[0]);
                    var16_10 = this.m.getModes();
                    var17_11 = var16_10.indexOf(this.m.getModeName());
                    
                    if (var3_2 >= this.d + this.f * 0.5) {
                    }
                    ** GOTO lbl55
                
                    var18_12 = (var17_11 + 1) % var16_10.size();
                    var19_14 = (String)var16_10.get(var18_12);
                    
                    this.m.setValueByName(var19_14);
                    break block28;
lbl55:
                    // 1 sources

                    v7 = (var17_11 - 1 + var16_10.size()) % var16_10.size();
                
                    var18_13 = v7;
                    var19_15 = (String)var16_10.get(var18_13);
                    this.m.setValueByName(var19_15);
                }
                SettingElement13.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            
            
            if (var2_5 != 1) break block26;
        
        
            {
                v14 = new Object[2];
                v14[1] = this.m;
                v14[0] = var11_7;
                if (!ClientAccessor8.a(v14)) break block26;
            }
            this.k.a(new Object[0]);
            this.n = this.n == false;
            return true;
        }
        v15 = new Object[4];
        v15[3] = var2_5;
        v15[2] = var13_8;
        v15[1] = var5_3;
        v15[0] = var3_2;
        return super.a(v15);
    }
}

