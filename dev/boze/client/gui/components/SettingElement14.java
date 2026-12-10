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

import dev.boze.api.addon.AddonModule;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.enums.IconsBindMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState18;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement14
extends GuiHelper5
implements MinecraftAccessor {
    private final AddonModule m;
    private boolean n = false;

    public SettingElement14(AddonModule addonModule, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(addonModule.getBindOption(), guiHelper4, d, d2, d3, d4);
        this.m = addonModule;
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
        block51: {
            block46: {
                block50: {
                    block45: {
                        block49: {
                            block44: {
                                block48: {
                                    block43: {
                                        block47: {
                                            block42: {
                                                block41: {
                                                    block40: {
                                                        block37: {
                                                            block39: {
                                                                block38: {
                                                                    block36: {
                                                                        block35: {
                                                                            var4_2 = (Long)var1_1[0];
                                                                            var3_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                            var7_4 = (Integer)var1_1[2];
                                                                            var6_5 = (Integer)var1_1[3];
                                                                            var2_6 = ((Float)var1_1[4]).floatValue();
                                                                            v0 = var4_2;
                                                                            var8_7 = v0 ^ 132655825148184L;
                                                                            var10_8 = v0 ^ 82925836061265L;
                                                                            var12_9 = v0 ^ 113486771621336L;
                                                                            var14_10 = v0 ^ 8426778396674L;
                                                                            var16_11 = v0 ^ 50601404757792L;
                                                                            var18_12 = v0 ^ 118682146462757L;
                                                                            var20_13 = v0 ^ 44896458790559L;
                                                                            var22_14 = v0 ^ 114192525337358L;
                                                                            var24_15 = v0 ^ 0L;
                                                                            var26_16 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var4_2);
                                                                            
                                                                            
                                                                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var4_2) == IconsBindMode.Bind) break block35;
                                                                        
                                                                        
                                                                            {
                                                                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var4_2) != IconsBindMode.Icons) break block36;
                                                                            }
                                                                        }
                                                                        this.g = 0.0;
                                                                        return;
                                                                    }
                                                                    v4 = new Object[1];
                                                                    v4[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var4_2);
                                                                    this.g = SettingElement14.a(v4);
                                                                    v5 = new Object[5];
                                                                    v5[4] = Float.valueOf(var2_6);
                                                                    v5[3] = var6_5;
                                                                    v5[2] = var7_4;
                                                                    v5[1] = var3_3;
                                                                    v5[0] = var24_15;
                                                                    super.a(v5);
                                                                    this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var4_2);
                                                                    v6 = new Object[6];
                                                                    v6[5] = this.j;
                                                                    v6[4] = this.g;
                                                                    v6[3] = this.f;
                                                                    v6[2] = this.e;
                                                                    v6[1] = var14_10;
                                                                    v6[0] = this.d;
                                                                    FloatState5.g(v6);
                                                                    v7 = new Object[1];
                                                                    v7[0] = var20_13;
                                                                    v8 = new Object[1];
                                                                    v8[0] = var20_13;
                                                                    v9 = new Object[1];
                                                                    v9[0] = var8_7;
                                                                    v10 = new Object[5];
                                                                    v10[4] = var22_14;
                                                                    v10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                                                                    v10[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v8).h(v9) / 2.0;
                                                                    v10[1] = this.d + 6.0 * SettingElement14.a;
                                                                    v10[0] = this.b;
                                                                    ClientAccessor23.a(v7).j(v10);
                                                                    var27_17 = 0.0;
                                                                    
                                                                    if (this.n) {
                                                                    }
                                                                    ** GOTO lbl92
                                                                
                                                                    var29_18 = "...";
                                                                    
                                                                    break block37;
lbl92:
                                                                    // 1 sources

                                                                    v12 = this.m.getBind().getBind();
                                                                
                                                                    
                                                                    if (v12 == -1) {
                                                                    }
                                                                    ** GOTO lbl105
                                                                
                                                                    var29_18 = " ";
                                                                    
                                                                    break block37;
lbl105:
                                                                    // 1 sources

                                                                    v15 = this.m.getBind().isButton();
                                                                
                                                                    
                                                                    
                                                                    if (!v15) break block38;
                                                                
                                                                    v18 = LongState18.b(new Object[]{this.m.getBind().getBind()});
                                                                    break block39;
                                                                
                                                                }
                                                                v20 = new Object[2];
                                                                v20[1] = this.m.getBind().getBind();
                                                                v20[0] = var10_8;
                                                                v18 = LongState18.a(v20);
                                                            }
                                                            var29_18 = v18;
                                                        }
                                                        
                                                        if (this.m.getBind().getBind() != -1) break block40;
                                                        v21 = new Object[1];
                                                        v21[0] = var20_13;
                                                        v22 = new Object[1];
                                                        v22[0] = var8_7;
                                                        v23 = ClientAccessor23.a(v21).h(v22) - SettingElement14.a * 2.0;
                                                        break block41;
                                                    
                                                    }
                                                    v25 = new Object[1];
                                                    v25[0] = var20_13;
                                                    v26 = new Object[2];
                                                    v26[1] = var29_18;
                                                    v26[0] = var16_11;
                                                    v23 = ClientAccessor23.a(v25).f(v26);
                                                }
                                                var30_19 = v23;
                                                v27 = new Object[1];
                                                v27[0] = var20_13;
                                                v28 = new Object[1];
                                                v28[0] = var8_7;
                                                var32_20 = ClientAccessor23.a(v27).h(v28);
                                                var34_21 = Math.max(var30_19, var32_20);
                                                
                                                v29 = this.d + this.f - var27_17;
                                                v30 = var34_21;
                                                v31 = SettingElement14.a;
                                                if (!(var34_21 > var30_19)) break block42;
                                            
                                                v33 = 2;
                                                break block47;
                                            }
                                            v33 = 4;
                                        }
                                        
                                        v34 = v29 - (v30 + v31 * (double)v33) - SettingElement14.a * 6.0;
                                        v35 = this.e + this.g * 0.5 - (var32_20 * 0.5 + SettingElement14.a);
                                        v36 = var34_21;
                                        v37 = SettingElement14.a;
                                        if (!(var34_21 > var30_19)) break block43;
                                    
                                        v39 = 2;
                                        break block48;
                                    }
                                    v39 = 4;
                                }
                                
                                v40 = new Object[8];
                                v40[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var4_2);
                                v40[6] = var12_9;
                                v40[5] = SettingElement14.a * 4.0;
                                v40[4] = 15;
                                v40[3] = var32_20 + SettingElement14.a * 2.0;
                                v40[2] = v36 + v37 * (double)v39;
                                v40[1] = v35;
                                v40[0] = v34;
                                FloatState5.n(v40);
                                v41 = new Object[1];
                                v41[0] = var20_13;
                                v42 = ClientAccessor23.a(v41);
                                v43 = var29_18;
                                v44 = this.d + this.f - var27_17;
                                v45 = var34_21;
                                v46 = SettingElement14.a;
                                if (!(var34_21 > var30_19)) break block44;
                            
                                v48 = 2;
                                break block49;
                            }
                            v48 = 4;
                        }
                        
                        v49 = new Object[5];
                        v49[4] = var22_14;
                        v49[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var4_2);
                        v49[2] = this.e + this.g * 0.5 - var32_20 * 0.5;
                        v49[1] = v44 - (v45 + v46 * (double)v48) * 0.5 - SettingElement14.a * 6.0 - var30_19 / 2.0;
                        v49[0] = v43;
                        v42.j(v49);
                        v50 = var7_4;
                        v51 = var6_5;
                        v52 = this.d + this.f - var27_17;
                        v53 = var34_21;
                        v54 = SettingElement14.a;
                        if (!(var34_21 > var30_19)) break block45;
                    
                        v56 = 2;
                        break block50;
                    }
                    v56 = 4;
                }
                
                v57 = v52 - (v53 + v54 * (double)v56) - SettingElement14.a * 6.0;
                v58 = this.e + this.g * 0.5 - (var32_20 * 0.5 + SettingElement14.a);
                v59 = var34_21;
                v60 = SettingElement14.a;
                if (!(var34_21 > var30_19)) break block46;
            
                v62 = 2;
                break block51;
            }
            v62 = 4;
        }
        
        v63 = new Object[7];
        v63[6] = var32_20 + SettingElement14.a * 2.0;
        v63[5] = v59 + v60 * (double)v62;
        v63[4] = var18_12;
        v63[3] = v58;
        v63[2] = v57;
        v63[1] = v51;
        v63[0] = v50;
        if (SettingElement14.f(v63) == false) return;
        ClickGuiScreen.j.o = IBeamMode.IBeam;
        return;
    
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
        block32: {
            block33: {
                block31: {
                    block30: {
                        var3_2 = (Double)var1_1[0];
                        var5_3 = (Double)var1_1[1];
                        var7_4 = (Long)var1_1[2];
                        var2_5 = (Integer)var1_1[3];
                        v0 = var7_4;
                        var9_6 = v0 ^ 135202893088832L;
                        var11_7 = v0 ^ 0L;
                        var13_8 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                        
                        v1 = ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4);
                        v2 = IconsBindMode.Bind;
                        if (var13_8 == null) break block30;
                    
                        {
                            if (v1 == v2) ** GOTO lbl27
                        }
                        v1 = ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4);
                        v2 = IconsBindMode.Icons;
                    }
                    
                    if (v1 != v2) break block31;
lbl27:
                    // 2 sources

                    return false;
                
                }
                
                v6 = new Object[7];
                v6[6] = this.g;
                v6[5] = this.f;
                v6[4] = var9_6;
                v6[3] = this.e;
                v6[2] = this.d;
                v6[1] = var5_3;
                v6[0] = var3_2;
                v7 = SettingElement14.f(v6);
                if (var13_8 == null) break block32;
            
                {
                    if (!v7) break block33;
                    v12 = this.n;
                }
                if (v12) {
                    this.m.setBind(new Bind(true, var2_5));
                    this.n = false;
                    BooleanState6.a = false;
                    return true;
                }
                
                
                if (var2_5 != 0) break block33;
            
            
                {
                    if (BooleanState6.a) break block33;
                }
                this.n = true;
                BooleanState6.a = true;
                SettingElement14.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            v17 = new Object[4];
            v17[3] = var2_5;
            v17[2] = var11_7;
            v17[1] = var5_3;
            v17[0] = var3_2;
            v7 = super.a(v17);
        }
        return v7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block19: {
            block21: {
                block20: {
                    block18: {
                        var3_2 = (Long)var1_1[0];
                        var5_3 = (Integer)var1_1[1];
                        var2_4 = (Integer)var1_1[2];
                        var6_5 = (Integer)var1_1[3];
                        var7_6 = var3_2 ^ 0L;
                        var9_7 = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)var3_2);
                        
                        v0 = ZkmStringPool.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)var3_2);
                        v1 = IconsBindMode.Bind;
                    
                        {
                            if (v0 == v1) ** GOTO lbl21
                        }
                        
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)var3_2) != IconsBindMode.Icons) break block18;
lbl21:
                        // 2 sources

                        return false;
                    
                    }
                    
                    v5 = this.n;
                
                    {
                        if (!v5) break block19;
                        if (var5_3 != 256) break block20;
                    }
                    this.m.setBind(new Bind(false, -1));
                    break block21;
                }
                this.m.setBind(new Bind(false, var5_3));
            }
            this.n = false;
            BooleanState6.a = false;
            return true;
        }
        v10 = new Object[4];
        v10[3] = var6_5;
        v10[2] = var2_4;
        v10[1] = var5_3;
        v10[0] = var7_6;
        return super.d(v10);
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

