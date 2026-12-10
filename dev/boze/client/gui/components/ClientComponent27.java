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
import dev.boze.client.enums.IconsBindMode;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState18;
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
public class ClientComponent27
extends GuiHelper3
implements MinecraftAccessor {
    private final Module m;
    private boolean n = false;
    private static final Map r = new HashMap(13);

    public ClientComponent27(Module module, GuiHelper4 guiHelper4, double d, double d2, long l, double d3, double d4) {
        super(new KeybindSetting("Bind", module.i, "Bind for " + module.c), guiHelper4, d, d2, d3, d4);
        this.m = module;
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
        block59: {
            block64: {
                block58: {
                    block63: {
                        block57: {
                            block62: {
                                block56: {
                                    block61: {
                                        block55: {
                                            block60: {
                                                block54: {
                                                    block53: {
                                                        block52: {
                                                            block49: {
                                                                block51: {
                                                                    block50: {
                                                                        block48: {
                                                                            block47: {
                                                                                var2_2 = (Long)var1_1[0];
                                                                                var5_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                var7_4 = (Integer)var1_1[2];
                                                                                var4_5 = (Integer)var1_1[3];
                                                                                var6_6 = ((Float)var1_1[4]).floatValue();
                                                                                v0 = var2_2;
                                                                                var8_7 = v0 ^ 132655825148184L;
                                                                                var10_8 = v0 ^ 0L;
                                                                                var12_9 = v0 ^ 82925836061265L;
                                                                                var14_10 = v0 ^ 113486771621336L;
                                                                                var16_11 = v0 ^ 8426778396674L;
                                                                                var18_12 = v0 ^ 50601404757792L;
                                                                                var20_13 = v0 ^ 118682146462757L;
                                                                                var22_14 = v0 ^ 44896458790559L;
                                                                                var24_15 = v0 ^ 114192525337358L;
                                                                                var26_16 = ZkmStringPool.a("r", (long)1645763996055601478L, (long)var2_2);
                                                                                
                                                                                
                                                                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var2_2) == IconsBindMode.Bind) break block47;
                                                                            
                                                                            
                                                                                {
                                                                                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)1575492768409104507L, (long)var2_2) != IconsBindMode.Icons) break block48;
                                                                                }
                                                                            }
                                                                            this.g = 0.0;
                                                                            return;
                                                                        }
                                                                        v4 = new Object[1];
                                                                        v4[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)var2_2);
                                                                        this.g = ClientComponent27.a(v4);
                                                                        v5 = new Object[5];
                                                                        v5[4] = Float.valueOf(var6_6);
                                                                        v5[3] = var4_5;
                                                                        v5[2] = var7_4;
                                                                        v5[1] = var5_3;
                                                                        v5[0] = var10_8;
                                                                        super.a(v5);
                                                                        this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)var2_2);
                                                                        v6 = new Object[6];
                                                                        v6[5] = this.j;
                                                                        v6[4] = this.g;
                                                                        v6[3] = this.f;
                                                                        v6[2] = this.e;
                                                                        v6[1] = var16_11;
                                                                        v6[0] = this.d;
                                                                        FloatState5.g(v6);
                                                                        v7 = new Object[1];
                                                                        v7[0] = var22_14;
                                                                        v8 = new Object[1];
                                                                        v8[0] = var22_14;
                                                                        v9 = new Object[1];
                                                                        v9[0] = var8_7;
                                                                        v10 = new Object[5];
                                                                        v10[4] = var24_15;
                                                                        v10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                                                                        v10[2] = this.e + this.g / 2.0 - ClientAccessor23.a(v8).h(v9) / 2.0;
                                                                        v10[1] = this.d + 6.0 * ClientComponent27.a;
                                                                        v10[0] = this.b;
                                                                        ClientAccessor23.a(v7).j(v10);
                                                                        var27_17 = 0.0;
                                                                        
                                                                        if (this.n) {
                                                                        }
                                                                        ** GOTO lbl92
                                                                    
                                                                        var29_18 = "...";
                                                                        
                                                                        break block49;
lbl92:
                                                                        // 1 sources

                                                                        v12 = this.m.i.a(new Object[0]);
                                                                    
                                                                        
                                                                        if (v12 == -1) {
                                                                        }
                                                                        ** GOTO lbl105
                                                                    
                                                                        var29_18 = " ";
                                                                        
                                                                        break block49;
lbl105:
                                                                        // 1 sources

                                                                        v15 = this.m.i.c(new Object[0]);
                                                                    
                                                                        
                                                                        
                                                                        if (!v15) break block50;
                                                                    
                                                                        v18 = new Object[2];
                                                                        v18[1] = this.m.i.a(new Object[0]);
                                                                        v18[0] = var12_9;
                                                                        v19 = LongState18.a(v18);
                                                                        break block51;
                                                                    
                                                                    }
                                                                    v19 = LongState18.b(new Object[]{this.m.i.a(new Object[0])});
                                                                }
                                                                var29_18 = v19;
                                                            }
                                                            
                                                            if (this.m.i.a(new Object[0]) != -1) break block52;
                                                            v21 = new Object[1];
                                                            v21[0] = var22_14;
                                                            v22 = new Object[1];
                                                            v22[0] = var8_7;
                                                            v23 = ClientAccessor23.a(v21).h(v22) - ClientComponent27.a * 2.0;
                                                            break block53;
                                                        
                                                        }
                                                        v25 = new Object[1];
                                                        v25[0] = var22_14;
                                                        v26 = new Object[2];
                                                        v26[1] = var29_18;
                                                        v26[0] = var18_12;
                                                        v23 = ClientAccessor23.a(v25).f(v26);
                                                    }
                                                    var30_19 = v23;
                                                    v27 = new Object[1];
                                                    v27[0] = var22_14;
                                                    v28 = new Object[1];
                                                    v28[0] = var8_7;
                                                    var32_20 = ClientAccessor23.a(v27).h(v28);
                                                    var34_21 = Math.max(var30_19, var32_20);
                                                    
                                                    v29 = this.d + this.f - var27_17;
                                                    v30 = var34_21;
                                                    v31 = ClientComponent27.a;
                                                    if (!(var34_21 > var30_19)) break block54;
                                                
                                                    v33 = 2;
                                                    break block60;
                                                }
                                                v33 = 4;
                                            }
                                            
                                            v34 = v29 - (v30 + v31 * (double)v33) - ClientComponent27.a * 6.0;
                                            v35 = this.e + this.g * 0.5 - (var32_20 * 0.5 + ClientComponent27.a);
                                            v36 = var34_21;
                                            v37 = ClientComponent27.a;
                                            if (!(var34_21 > var30_19)) break block55;
                                        
                                            v39 = 2;
                                            break block61;
                                        }
                                        v39 = 4;
                                    }
                                    
                                    v40 = new Object[8];
                                    v40[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1425202703806834796L, (long)var2_2);
                                    v40[6] = var14_10;
                                    v40[5] = ClientComponent27.a * 4.0;
                                    v40[4] = 15;
                                    v40[3] = var32_20 + ClientComponent27.a * 2.0;
                                    v40[2] = v36 + v37 * (double)v39;
                                    v40[1] = v35;
                                    v40[0] = v34;
                                    FloatState5.n(v40);
                                    v41 = new Object[1];
                                    v41[0] = var22_14;
                                    v42 = ClientAccessor23.a(v41);
                                    v43 = var29_18;
                                    v44 = this.d + this.f - var27_17;
                                    v45 = var34_21;
                                    v46 = ClientComponent27.a;
                                    if (!(var34_21 > var30_19)) break block56;
                                
                                    v48 = 2;
                                    break block62;
                                }
                                v48 = 4;
                            }
                            
                            v49 = new Object[5];
                            v49[4] = var24_15;
                            v49[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
                            v49[2] = this.e + this.g * 0.5 - var32_20 * 0.5;
                            v49[1] = v44 - (v45 + v46 * (double)v48) * 0.5 - ClientComponent27.a * 6.0 - var30_19 / 2.0;
                            v49[0] = v43;
                            v42.j(v49);
                            v50 = var7_4;
                            v51 = var4_5;
                            v52 = this.d + this.f - var27_17;
                            v53 = var34_21;
                            v54 = ClientComponent27.a;
                            if (!(var34_21 > var30_19)) break block57;
                        
                            v56 = 2;
                            break block63;
                        }
                        v56 = 4;
                    }
                    
                    v57 = v52 - (v53 + v54 * (double)v56) - ClientComponent27.a * 6.0;
                    v58 = this.e + this.g * 0.5 - (var32_20 * 0.5 + ClientComponent27.a);
                    v59 = var34_21;
                    v60 = ClientComponent27.a;
                    if (!(var34_21 > var30_19)) break block58;
                
                    v62 = 2;
                    break block64;
                }
                v62 = 4;
            }
            
            v63 = new Object[7];
            v63[6] = var32_20 + ClientComponent27.a * 2.0;
            v63[5] = v59 + v60 * (double)v62;
            v63[4] = var20_13;
            v63[3] = v58;
            v63[2] = v57;
            v63[1] = v51;
            v63[0] = v50;
            v64 = ClientComponent27.f(v63);
        
            {
                if (!v64) break block59;
            }
            ClickGuiScreen.j.o = IBeamMode.IBeam;
        }
        
        
        if (ZkmStringPool.a("\u00fd", (Object)this.m, (Object)new Object[0], (long)1539788745260027419L, (long)var2_2) == false) return;
    
        v68 = this.n;
    
        
        if (v68 != false) return;
    
        {
            v72 = new Object[1];
            v72[0] = var22_14;
            v73 = ClientAccessor23.a(v72);
            v74 = "_";
            v75 = this.d + this.f;
            v76 = var34_21;
            v77 = ClientComponent27.a;
            v78 = var34_21 > var30_19 ? 2 : 4;
        }
        v79 = new Object[1];
        v79[0] = var22_14;
        v80 = new Object[2];
        v80[1] = "_";
        v80[0] = var18_12;
        v81 = new Object[5];
        v81[4] = var24_15;
        v81[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)var2_2);
        v81[2] = this.e + this.g * 0.5 - var32_20 * 0.5;
        v81[1] = v75 - (v76 + v77 * (double)v78) * 0.5 - ClientComponent27.a * 6.0 - ClientAccessor23.a(v79).f(v80) / 2.0;
        v81[0] = v74;
        v73.j(v81);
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
        block32: {
            long l;
            int n;
            double d;
            double d2;
            block33: {
                long l2;
                block34: {
                    boolean bl2;
                    d2 = (Double)objectArray[0];
                    d = (Double)objectArray[1];
                    l2 = (Long)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l3 = l2;
                    long l4 = l3 ^ 0x7AF7606A4840L;
                    l = l3 ^ 0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
                    
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)l2) == IconsBindMode.Bind) {
                        return false;
                    }
                
                    
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.g;
                    objectArray2[5] = this.f;
                    objectArray2[4] = l4;
                    objectArray2[3] = this.e;
                    objectArray2[2] = this.d;
                    objectArray2[1] = d;
                    objectArray2[0] = d2;
                    bl = ClientComponent27.f(objectArray2);
                    if (callSite == null) break block32;
                
                    {
                        if (!bl) break block33;
                        bl2 = this.n;
                    }
                    if (bl2) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = n;
                        objectArray3[0] = false;
                        this.m.i.b(objectArray3);
                        this.n = false;
                        BooleanState6.a = false;
                        return true;
                    }
                    
                    
                    if (n != 0) break block34;
                
                
                    {
                        if (BooleanState6.a) break block34;
                    }
                    this.n = true;
                    BooleanState6.a = true;
                    ClientComponent27.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block33;
            
            
                {
                    ZkmStringPool.a("\u00fd", (Object)this.m, (Object)new Object[]{ZkmStringPool.a("\u00fd", (Object)this.m, (Object)new Object[0], (long)88801726191786622L, (long)l2) == false}, (long)34186533012337696L, (long)l2);
                }
                ClientComponent27.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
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
        block13: {
            long l;
            int n;
            int n2;
            int n3;
            block14: {
                block16: {
                    block15: {
                        long l2 = (Long)objectArray[0];
                        n3 = (Integer)objectArray[1];
                        n2 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        l = l2 ^ 0L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)l2);
                        
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2347130808110318901L, (long)l2) == IconsBindMode.Bind) {
                            return false;
                        }
                    
                        
                        bl = this.n;
                        if (callSite == null) break block13;
                    
                        {
                            if (!bl) break block14;
                            if (n3 != 256) break block15;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = -1;
                        objectArray2[0] = true;
                        this.m.i.b(objectArray2);
                        break block16;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = n3;
                    objectArray3[0] = true;
                    this.m.i.b(objectArray3);
                }
                this.n = false;
                BooleanState6.a = false;
                return true;
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = n;
            objectArray4[2] = n2;
            objectArray4[1] = n3;
            objectArray4[0] = l;
            bl = super.d(objectArray4);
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

