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

import dev.boze.api.option.BindOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.ClientAccessor8;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState18;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement11
extends GuiHelper5
implements MinecraftAccessor {
    private final BindOption m;
    private boolean n = false;
    public boolean o = false;

    public SettingElement11(BindOption bindOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(bindOption, guiHelper4, d, d2, d3, d4);
        this.m = bindOption;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block52: {
            block47: {
                block51: {
                    block46: {
                        block50: {
                            block45: {
                                block49: {
                                    block44: {
                                        block48: {
                                            block43: {
                                                block42: {
                                                    block41: {
                                                        block38: {
                                                            block40: {
                                                                block39: {
                                                                    block35: {
                                                                        block37: {
                                                                            block36: {
                                                                                var6_2 = (Long)var1_1[0];
                                                                                var5_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                var3_4 = (Integer)var1_1[2];
                                                                                var2_5 = (Integer)var1_1[3];
                                                                                var4_6 = ((Float)var1_1[4]).floatValue();
                                                                                v0 = var6_2;
                                                                                var8_7 = v0 ^ 132655825148184L;
                                                                                var10_8 = v0 ^ 82925836061265L;
                                                                                var12_9 = v0 ^ 113486771621336L;
                                                                                var14_10 = v0 ^ 8426778396674L;
                                                                                var16_11 = v0 ^ 50601404757792L;
                                                                                var18_12 = v0 ^ 118682146462757L;
                                                                                var20_13 = v0 ^ 3676398007381L;
                                                                                var22_14 = v0 ^ 44896458790559L;
                                                                                var24_15 = v0 ^ 114192525337358L;
                                                                                var26_16 = v0 ^ 0L;
                                                                                var28_17 = v0 ^ 84668865612813L;
                                                                                v1 = new Object[1];
                                                                                v1[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var6_2);
                                                                                this.g = SettingElement11.a(v1);
                                                                                v2 = new Object[5];
                                                                                v2[4] = Float.valueOf(var4_6);
                                                                                v2[3] = var2_5;
                                                                                v2[2] = var3_4;
                                                                                v2[1] = var5_3;
                                                                                v2[0] = var26_16;
                                                                                super.a(v2);
                                                                                v3 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var6_2);
                                                                                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var6_2);
                                                                                v4 = new Object[6];
                                                                                v4[5] = this.j;
                                                                                v4[4] = this.g;
                                                                                v4[3] = this.f;
                                                                                v4[2] = this.e;
                                                                                v4[1] = var14_10;
                                                                                v4[0] = this.d;
                                                                                FloatState5.g(v4);
                                                                                var30_18 = v3;
                                                                                v5 = new Object[1];
                                                                                v5[0] = var22_14;
                                                                                v6 = new Object[1];
                                                                                v6[0] = var22_14;
                                                                                v7 = new Object[1];
                                                                                v7[0] = var8_7;
                                                                                v8 = new Object[5];
                                                                                v8[4] = var24_15;
                                                                                v8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                                                                                v8[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v6).h(v7) / 2.0;
                                                                                v8[1] = this.d + 6.0 * SettingElement11.a;
                                                                                v8[0] = this.b;
                                                                                ClientAccessor23.a(v5).j(v8);
                                                                                var31_19 = 0.0;
                                                                                
                                                                                v9 = new Object[2];
                                                                                v9[1] = this.m;
                                                                                v9[0] = var20_13;
                                                                                if (!ClientAccessor8.a(v9)) break block35;
                                                                            
                                                                                var33_20 = this.g / 9.0;
                                                                                var35_22 = this.d + this.f - SettingElement11.a * 6.0 - var33_20;
                                                                                
                                                                                
                                                                                if (!this.o) break block36;
                                                                            
                                                                                v12 = new Object[8];
                                                                                v12[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                                                                                v12[6] = var12_9;
                                                                                v12[5] = var33_20 / 2.0;
                                                                                v12[4] = 15;
                                                                                v12[3] = var33_20 * 5.0;
                                                                                v12[2] = var33_20;
                                                                                v12[1] = this.e + var33_20 * 2.0;
                                                                                v12[0] = var35_22;
                                                                                FloatState5.n(v12);
                                                                                break block37;
                                                                            
                                                                            }
                                                                            v15 = new Object[5];
                                                                            v15[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                                                                            v15[3] = var33_20;
                                                                            v15[2] = this.e + var33_20 * 2.0;
                                                                            v15[1] = var35_22;
                                                                            v15[0] = var28_17;
                                                                            FloatState5.p(v15);
                                                                            v16 = new Object[5];
                                                                            v16[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                                                                            v16[3] = var33_20;
                                                                            v16[2] = this.e + var33_20 * 4.0;
                                                                            v16[1] = var35_22;
                                                                            v16[0] = var28_17;
                                                                            FloatState5.p(v16);
                                                                            v17 = new Object[5];
                                                                            v17[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                                                                            v17[3] = var33_20;
                                                                            v17[2] = this.e + var33_20 * 6.0;
                                                                            v17[1] = var35_22;
                                                                            v17[0] = var28_17;
                                                                            FloatState5.p(v17);
                                                                        }
                                                                        var31_19 = SettingElement11.a * 6.0 + var33_20 / 2.0;
                                                                    }
                                                                    
                                                                    v18 = this.n;
                                                                
                                                                    if (!v18) ** GOTO lbl156
                                                                    var33_21 = "...";
                                                                    
                                                                    break block38;
lbl156:
                                                                    // 1 sources

                                                                    v20 = this;
                                                                
                                                                    var34_23 = v20.m.getValue();
                                                                    
                                                                    if (var34_23.getBind() == -1) {
                                                                    }
                                                                    ** GOTO lbl170
                                                                
                                                                    var33_21 = " ";
                                                                    
                                                                    break block38;
lbl170:
                                                                    // 1 sources

                                                                    v23 = var34_23.isButton();
                                                                
                                                                    
                                                                    
                                                                    if (!v23) break block39;
                                                                
                                                                    v26 = LongState18.b(new Object[]{this.m.getValue().getBind()});
                                                                    break block40;
                                                                
                                                                }
                                                                v28 = new Object[2];
                                                                v28[1] = this.m.getValue().getBind();
                                                                v28[0] = var10_8;
                                                                v26 = LongState18.a(v28);
                                                            }
                                                            var33_21 = v26;
                                                        }
                                                        
                                                        if (this.m.getValue().getBind() != -1) break block41;
                                                        v29 = new Object[1];
                                                        v29[0] = var22_14;
                                                        v30 = new Object[1];
                                                        v30[0] = var8_7;
                                                        v31 = ClientAccessor23.a(v29).h(v30) - SettingElement11.a * 2.0;
                                                        break block42;
                                                    
                                                    }
                                                    v33 = new Object[1];
                                                    v33[0] = var22_14;
                                                    v34 = new Object[2];
                                                    v34[1] = var33_21;
                                                    v34[0] = var16_11;
                                                    v31 = ClientAccessor23.a(v33).f(v34);
                                                }
                                                var34_24 = v31;
                                                v35 = new Object[1];
                                                v35[0] = var22_14;
                                                v36 = new Object[1];
                                                v36[0] = var8_7;
                                                var36_25 = ClientAccessor23.a(v35).h(v36);
                                                var38_26 = Math.max(var34_24, var36_25);
                                                
                                                v37 = this.d + this.f - var31_19;
                                                v38 = var38_26;
                                                v39 = SettingElement11.a;
                                                if (!(var38_26 > var34_24)) break block43;
                                            
                                                v41 = 2;
                                                break block48;
                                            }
                                            v41 = 4;
                                        }
                                        
                                        v42 = v37 - (v38 + v39 * (double)v41) - SettingElement11.a * 6.0;
                                        v43 = this.e + this.g * 0.5 - (var36_25 * 0.5 + SettingElement11.a);
                                        v44 = var38_26;
                                        v45 = SettingElement11.a;
                                        if (!(var38_26 > var34_24)) break block44;
                                    
                                        v47 = 2;
                                        break block49;
                                    }
                                    v47 = 4;
                                }
                                
                                v48 = new Object[8];
                                v48[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var6_2);
                                v48[6] = var12_9;
                                v48[5] = SettingElement11.a * 4.0;
                                v48[4] = 15;
                                v48[3] = var36_25 + SettingElement11.a * 2.0;
                                v48[2] = v44 + v45 * (double)v47;
                                v48[1] = v43;
                                v48[0] = v42;
                                FloatState5.n(v48);
                                v49 = new Object[1];
                                v49[0] = var22_14;
                                v50 = ClientAccessor23.a(v49);
                                v51 = var33_21;
                                v52 = this.d + this.f - var31_19;
                                v53 = var38_26;
                                v54 = SettingElement11.a;
                                if (!(var38_26 > var34_24)) break block45;
                            
                                v56 = 2;
                                break block50;
                            }
                            v56 = 4;
                        }
                        
                        v57 = new Object[5];
                        v57[4] = var24_15;
                        v57[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var6_2);
                        v57[2] = this.e + this.g * 0.5 - var36_25 * 0.5;
                        v57[1] = v52 - (v53 + v54 * (double)v56) * 0.5 - SettingElement11.a * 6.0 - var34_24 / 2.0;
                        v57[0] = v51;
                        v50.j(v57);
                        v58 = var3_4;
                        v59 = var2_5;
                        v60 = this.d + this.f - var31_19;
                        v61 = var38_26;
                        v62 = SettingElement11.a;
                        if (!(var38_26 > var34_24)) break block46;
                    
                        v64 = 2;
                        break block51;
                    }
                    v64 = 4;
                }
                
                v65 = v60 - (v61 + v62 * (double)v64) - SettingElement11.a * 6.0;
                v66 = this.e + this.g * 0.5 - (var36_25 * 0.5 + SettingElement11.a);
                v67 = var38_26;
                v68 = SettingElement11.a;
                if (!(var38_26 > var34_24)) break block47;
            
                v70 = 2;
                break block52;
            }
            v70 = 4;
        }
        
        v71 = new Object[7];
        v71[6] = var36_25 + SettingElement11.a * 2.0;
        v71[5] = v67 + v68 * (double)v70;
        v71[4] = var18_12;
        v71[3] = v66;
        v71[2] = v65;
        v71[1] = v59;
        v71[0] = v58;
        if (SettingElement11.f(v71) == false) return;
        ClickGuiScreen.j.o = IBeamMode.IBeam;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block38: {
            long l;
            int n;
            double d;
            double d2;
            block39: {
                long l2;
                long l3;
                block40: {
                    boolean bl2;
                    d2 = (Double)objectArray[0];
                    d = (Double)objectArray[1];
                    l3 = (Long)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l4 = l3;
                    long l5 = l4 ^ 0x7AF7606A4840L;
                    l2 = l4 ^ 0x12504D21A030L;
                    l = l4 ^ 0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l3);
                    
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.g;
                    objectArray2[5] = this.f;
                    objectArray2[4] = l5;
                    objectArray2[3] = this.e;
                    objectArray2[2] = this.d;
                    objectArray2[1] = d;
                    objectArray2[0] = d2;
                    bl = SettingElement11.f(objectArray2);
                    if (callSite == null) break block38;
                
                    {
                        if (!bl) break block39;
                        bl2 = this.n;
                    }
                    if (bl2) {
                        Bind bind;
                        bind(n != 0, n);
                        this.m.setValue(bind);
                        this.n = false;
                        BooleanState6.a = false;
                        return true;
                    }
                    
                    
                    if (n != 0) break block40;
                
                
                    {
                        if (BooleanState6.a) break block40;
                    }
                    this.n = true;
                    BooleanState6.a = true;
                    SettingElement11.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block39;
            
            
                {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = this.m;
                    objectArray3[0] = l2;
                    if (!ClientAccessor8.a(objectArray3)) break block39;
                }
                this.k.a(new Object[0]);
                this.o = !this.o;
                return true;
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = n;
            objectArray4[2] = l;
            objectArray4[1] = d;
            objectArray4[0] = d2;
            bl = super.a(objectArray4);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        boolean bl;
        block10: {
            long l;
            int n;
            int n2;
            int n3;
            block11: {
                block13: {
                    block12: {
                        long l2 = (Long)objectArray[0];
                        n3 = (Integer)objectArray[1];
                        n2 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        l = l2 ^ 0L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)l2);
                        
                        bl = this.n;
                        if (callSite == null) break block10;
                    
                        {
                            if (!bl) break block11;
                            if (n3 != 256) break block12;
                        }
                        this.m.setValue(new Bind(false, -1));
                        break block13;
                    }
                    this.m.setValue(new Bind(false, n3));
                }
                this.n = false;
                BooleanState6.a = false;
                return true;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = n2;
            objectArray2[1] = n3;
            objectArray2[0] = l;
            bl = super.d(objectArray2);
        }
        return bl;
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

