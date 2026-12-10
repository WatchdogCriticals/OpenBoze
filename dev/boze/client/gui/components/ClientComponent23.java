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
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.utils.access.ClientAccessor23;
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
public class ClientComponent23
extends GuiHelper3
implements MinecraftAccessor {
    private final KeybindSetting m;
    private boolean n = false;

    public ClientComponent23(KeybindSetting keybindSetting, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(keybindSetting, guiHelper4, d, d2, d3, d4);
        this.m = keybindSetting;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] var1_1) {
        block59: {
            block54: {
                block58: {
                    block53: {
                        block57: {
                            block52: {
                                block56: {
                                    block51: {
                                        block55: {
                                            block50: {
                                                block49: {
                                                    block48: {
                                                        block45: {
                                                            block47: {
                                                                block46: {
                                                                    block42: {
                                                                        block44: {
                                                                            block43: {
                                                                                var3_2 = (Long)var1_1[0];
                                                                                var6_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                var2_4 = (Integer)var1_1[2];
                                                                                var5_5 = (Integer)var1_1[3];
                                                                                var7_6 = ((Float)var1_1[4]).floatValue();
                                                                                v0 = var3_2;
                                                                                var8_7 = v0 ^ 132655825148184L;
                                                                                var10_8 = v0 ^ 0L;
                                                                                var12_9 = v0 ^ 82925836061265L;
                                                                                var14_10 = v0 ^ 113486771621336L;
                                                                                var16_11 = v0 ^ 8426778396674L;
                                                                                var18_12 = v0 ^ 50601404757792L;
                                                                                var20_13 = v0 ^ 118682146462757L;
                                                                                var22_14 = v0 ^ 36967721219244L;
                                                                                var24_15 = v0 ^ 62828401087593L;
                                                                                var26_16 = v0 ^ 44896458790559L;
                                                                                var28_17 = v0 ^ 114192525337358L;
                                                                                var30_18 = v0 ^ 84668865612813L;
                                                                                var32_19 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var3_2);
                                                                                
                                                                                v1 = new Object[1];
                                                                                v1[0] = var24_15;
                                                                                if (this.m.d(v1)) {
                                                                                }
                                                                                ** GOTO lbl356
                                                                            
                                                                                v3 = new Object[1];
                                                                                v3[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var3_2);
                                                                                this.g = ClientComponent23.a(v3);
                                                                                v4 = new Object[5];
                                                                                v4[4] = Float.valueOf(var7_6);
                                                                                v4[3] = var5_5;
                                                                                v4[2] = var2_4;
                                                                                v4[1] = var6_3;
                                                                                v4[0] = var10_8;
                                                                                super.a(v4);
                                                                                this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var3_2);
                                                                                v5 = new Object[6];
                                                                                v5[5] = this.j;
                                                                                v5[4] = this.g;
                                                                                v5[3] = this.f;
                                                                                v5[2] = this.e;
                                                                                v5[1] = var16_11;
                                                                                v5[0] = this.d;
                                                                                FloatState5.g(v5);
                                                                                v6 = new Object[1];
                                                                                v6[0] = var26_16;
                                                                                v7 = new Object[1];
                                                                                v7[0] = var26_16;
                                                                                v8 = new Object[1];
                                                                                v8[0] = var8_7;
                                                                                v9 = new Object[5];
                                                                                v9[4] = var28_17;
                                                                                v9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                                v9[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v7).h(v8) / 2.0;
                                                                                v9[1] = this.d + 6.0 * ClientComponent23.a;
                                                                                v9[0] = this.b;
                                                                                ClientAccessor23.a(v6).j(v9);
                                                                                var33_20 = 0.0;
                                                                                
                                                                                v10 = new Object[1];
                                                                                v10[0] = var22_14;
                                                                                if (!this.m.b(v10)) break block42;
                                                                            
                                                                                var35_21 = this.g / 9.0;
                                                                                var37_23 = this.d + this.f - ClientComponent23.a * 6.0 - var35_21;
                                                                                
                                                                                
                                                                                if (!this.m.c(new Object[0])) break block43;
                                                                            
                                                                                v13 = new Object[8];
                                                                                v13[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                                v13[6] = var14_10;
                                                                                v13[5] = var35_21 / 2.0;
                                                                                v13[4] = 15;
                                                                                v13[3] = var35_21 * 5.0;
                                                                                v13[2] = var35_21;
                                                                                v13[1] = this.e + var35_21 * 2.0;
                                                                                v13[0] = var37_23;
                                                                                FloatState5.n(v13);
                                                                                break block44;
                                                                            
                                                                            }
                                                                            v16 = new Object[5];
                                                                            v16[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                            v16[3] = var35_21;
                                                                            v16[2] = this.e + var35_21 * 2.0;
                                                                            v16[1] = var37_23;
                                                                            v16[0] = var30_18;
                                                                            FloatState5.p(v16);
                                                                            v17 = new Object[5];
                                                                            v17[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                            v17[3] = var35_21;
                                                                            v17[2] = this.e + var35_21 * 4.0;
                                                                            v17[1] = var37_23;
                                                                            v17[0] = var30_18;
                                                                            FloatState5.p(v17);
                                                                            v18 = new Object[5];
                                                                            v18[4] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                                                                            v18[3] = var35_21;
                                                                            v18[2] = this.e + var35_21 * 6.0;
                                                                            v18[1] = var37_23;
                                                                            v18[0] = var30_18;
                                                                            FloatState5.p(v18);
                                                                        }
                                                                        var33_20 = ClientComponent23.a * 6.0 + var35_21 / 2.0;
                                                                    }
                                                                    
                                                                    if (this.n) {
                                                                    }
                                                                    ** GOTO lbl163
                                                                
                                                                    var35_22 = "...";
                                                                    
                                                                    break block45;
lbl163:
                                                                    // 1 sources

                                                                    v20 = this.m.a(new Object[0]).a(new Object[0]);
                                                                
                                                                    
                                                                    if (v20 == -1) {
                                                                    }
                                                                    ** GOTO lbl176
                                                                
                                                                    var35_22 = " ";
                                                                    
                                                                    break block45;
lbl176:
                                                                    // 1 sources

                                                                    v23 = this.m.a(new Object[0]).c(new Object[0]);
                                                                
                                                                    
                                                                    
                                                                    if (!v23) break block46;
                                                                
                                                                    v26 = new Object[2];
                                                                    v26[1] = this.m.a(new Object[0]).a(new Object[0]);
                                                                    v26[0] = var12_9;
                                                                    v27 = LongState18.a(v26);
                                                                    break block47;
                                                                
                                                                }
                                                                v27 = LongState18.b(new Object[]{this.m.a(new Object[0]).a(new Object[0])});
                                                            }
                                                            var35_22 = v27;
                                                        }
                                                        
                                                        if (this.m.a(new Object[0]).a(new Object[0]) != -1) break block48;
                                                        v29 = new Object[1];
                                                        v29[0] = var26_16;
                                                        v30 = new Object[1];
                                                        v30[0] = var8_7;
                                                        v31 = ClientAccessor23.a(v29).h(v30) - ClientComponent23.a * 2.0;
                                                        break block49;
                                                    
                                                    }
                                                    v33 = new Object[1];
                                                    v33[0] = var26_16;
                                                    v34 = new Object[2];
                                                    v34[1] = var35_22;
                                                    v34[0] = var18_12;
                                                    v31 = ClientAccessor23.a(v33).f(v34);
                                                }
                                                var36_24 = v31;
                                                v35 = new Object[1];
                                                v35[0] = var26_16;
                                                v36 = new Object[1];
                                                v36[0] = var8_7;
                                                var38_25 = ClientAccessor23.a(v35).h(v36);
                                                var40_26 = Math.max(var36_24, var38_25);
                                                
                                                v37 = this.d + this.f - var33_20;
                                                v38 = var40_26;
                                                v39 = ClientComponent23.a;
                                                if (!(var40_26 > var36_24)) break block50;
                                            
                                                v41 = 2;
                                                break block55;
                                            }
                                            v41 = 4;
                                        }
                                        
                                        v42 = v37 - (v38 + v39 * (double)v41) - ClientComponent23.a * 6.0;
                                        v43 = this.e + this.g * 0.5 - (var38_25 * 0.5 + ClientComponent23.a);
                                        v44 = var40_26;
                                        v45 = ClientComponent23.a;
                                        if (!(var40_26 > var36_24)) break block51;
                                    
                                        v47 = 2;
                                        break block56;
                                    }
                                    v47 = 4;
                                }
                                
                                v48 = new Object[8];
                                v48[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var3_2);
                                v48[6] = var14_10;
                                v48[5] = ClientComponent23.a * 4.0;
                                v48[4] = 15;
                                v48[3] = var38_25 + ClientComponent23.a * 2.0;
                                v48[2] = v44 + v45 * (double)v47;
                                v48[1] = v43;
                                v48[0] = v42;
                                FloatState5.n(v48);
                                v49 = new Object[1];
                                v49[0] = var26_16;
                                v50 = ClientAccessor23.a(v49);
                                v51 = var35_22;
                                v52 = this.d + this.f - var33_20;
                                v53 = var40_26;
                                v54 = ClientComponent23.a;
                                if (!(var40_26 > var36_24)) break block52;
                            
                                v56 = 2;
                                break block57;
                            }
                            v56 = 4;
                        }
                        
                        v57 = new Object[5];
                        v57[4] = var28_17;
                        v57[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var3_2);
                        v57[2] = this.e + this.g * 0.5 - var38_25 * 0.5;
                        v57[1] = v52 - (v53 + v54 * (double)v56) * 0.5 - ClientComponent23.a * 6.0 - var36_24 / 2.0;
                        v57[0] = v51;
                        v50.j(v57);
                        v58 = var2_4;
                        v59 = var5_5;
                        v60 = this.d + this.f - var33_20;
                        v61 = var40_26;
                        v62 = ClientComponent23.a;
                        if (!(var40_26 > var36_24)) break block53;
                    
                        v64 = 2;
                        break block58;
                    }
                    v64 = 4;
                }
                
                v65 = v60 - (v61 + v62 * (double)v64) - ClientComponent23.a * 6.0;
                v66 = this.e + this.g * 0.5 - (var38_25 * 0.5 + ClientComponent23.a);
                v67 = var40_26;
                v68 = ClientComponent23.a;
                if (!(var40_26 > var36_24)) break block54;
            
                v70 = 2;
                break block59;
            }
            v70 = 4;
        }
        
        v71 = new Object[7];
        v71[6] = var38_25 + ClientComponent23.a * 2.0;
        v71[5] = v67 + v68 * (double)v70;
        v71[4] = var20_13;
        v71[3] = v66;
        v71[2] = v65;
        v71[1] = v59;
        v71[0] = v58;
        if (ClientComponent23.f(v71)) {
            ClickGuiScreen.j.o = IBeamMode.IBeam;
        }
    
        
        return;
lbl356:
        // 1 sources

        v73 = this;
    
        v73.g = 0.0;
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
        block41: {
            long l;
            int n;
            double d;
            double d2;
            block42: {
                long l2;
                long l3;
                block43: {
                    boolean bl2;
                    d2 = (Double)objectArray[0];
                    d = (Double)objectArray[1];
                    l3 = (Long)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l4 = l3;
                    long l5 = l4 ^ 0x7AF7606A4840L;
                    l2 = l4 ^ 0x309880A020C9L;
                    long l6 = l4 ^ 0x2823D7C3400CL;
                    l = l4 ^ 0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l3);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    bl = this.m.d(objectArray2);
                    if (callSite == null) break block41;
                
                    {
                        if (!bl) break block42;
                        Object[] objectArray3 = new Object[7];
                        objectArray3[6] = this.g;
                        objectArray3[5] = this.f;
                        objectArray3[4] = l5;
                        objectArray3[3] = this.e;
                        objectArray3[2] = this.d;
                        objectArray3[1] = d;
                        objectArray3[0] = d2;
                        bl2 = ClientComponent23.f(objectArray3);
                    }
                    if (!bl2) break block42;
                    if (this.n) {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = n;
                        objectArray4[0] = false;
                        this.m.a(new Object[0]).b(objectArray4);
                        this.n = false;
                        BooleanState6.a = false;
                        return true;
                    }
                    
                    
                    if (n != 0) break block43;
                
                
                    {
                        if (BooleanState6.a) break block43;
                    }
                    this.n = true;
                    BooleanState6.a = true;
                    ClientComponent23.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block42;
            
            
                {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l2;
                    if (!this.m.b(objectArray5)) break block42;
                }
                this.m.c(new Object[]{!this.m.c(new Object[0])});
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = l;
            objectArray6[1] = d;
            objectArray6[0] = d2;
            bl = super.a(objectArray6);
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
                        this.m.c(new Object[]{ClientComponent113.a(new Object[0])});
                        break block13;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = n3;
                    objectArray2[0] = true;
                    this.m.a(new Object[0]).b(objectArray2);
                }
                this.n = false;
                BooleanState6.a = false;
                return true;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = n2;
            objectArray3[1] = n3;
            objectArray3[0] = l;
            bl = super.d(objectArray3);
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

