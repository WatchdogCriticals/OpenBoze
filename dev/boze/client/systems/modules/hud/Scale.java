/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Scale
extends Module {
    public final SliderOption x;
    public final ToggleOption y;
    private double z;
    private double A;
    private double B;
    private double C;
    private double D;
    private double E;
    private boolean F;
    private int G;
    private boolean H;
    private boolean I;
    private static String J;
    private static final long bb;
    private static final Map jb;
    private static final long pb;

    public Scale(short s, int n, int n2, String string, String string2, double d, double d2) {
        long l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)n2 << 48 >>> 48) ^ bb;
        long l2 = l ^ 0x7F4658E9F1B0L;
        this(string, string2, l2, HudGraphMode.Hud, d, d2);
    }

    public Scale(String string, String string2, long l, HudGraphMode hudGraphMode, double d, double d2) {
        long l2 = (l = bb ^ l) ^ 0x2100A7706B31L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        this(string, string2, hudGraphMode, (double)Gui.e(new Object[0]) * 1.5 * GuiHelper4.a, (double)Gui.e(new Object[0]) / 4.0 * GuiHelper4.a, (short)n, 1, n2, d, (short)n3, d2);
    }

    public Scale(String string, String string2, HudGraphMode hudGraphMode, double d, double d2, short s, int n, int n2, double d3, short s2, double d4) {
        long l = ((long)s << 48 | (long)n2 << 32 >>> 16 | (long)s2 << 48 >>> 48) ^ bb;
        long l2 = l ^ 0x6CA70640F359L;
        super(string, string2, hudGraphMode, l2);
        this.x = new SliderOption("Scale", 1.0, 0.5, 1.5, 0.05, "Scale modifier for this HUD module");
        this.y = new ToggleOption("Background", true, "Draw background", () -> false);
        this.F = false;
        this.G = 1;
        this.B = d3;
        this.C = d4;
        this.z = Mth.clamp((double)d, (double)0.0, (double)((double)Scale.l.getWindow().getGuiScaledWidth() / 2.0));
        this.A = Mth.clamp((double)d2, (double)0.0, (double)((double)Scale.l.getWindow().getGuiScaledHeight() / 2.0));
        this.G = n;
    }

    @Override
    public void b(CompoundTag compoundTag) {
        super.b(compoundTag);
        compoundTag.getCompound("settings").ifPresent(this::a);
    }

    @Override
    public CompoundTag b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x106F2075D996L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CompoundTag compoundTag = super.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = compoundTag.getCompoundOrEmpty("settings");
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8823320050647805150L, (long)l);
        return compoundTag;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x7BFFBB086333L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CompoundTag compoundTag = super.e(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = compoundTag;
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4550938799503567239L, (long)l);
        return compoundTag;
    }

    private void e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        compoundTag.putDouble("x", this.z);
        compoundTag.putDouble("y", this.A);
        compoundTag.putInt("a", this.G);
        compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kf.e>", this.H);
        compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kf.e>", this.I);
    }

    @Override
    public Module a(CompoundTag compoundTag) {
        this.z = compoundTag.getDoubleOr("x", this.z);
        this.A = compoundTag.getDoubleOr("y", this.A);
        this.G = compoundTag.getIntOr("a", this.G);
        this.H = compoundTag.getBooleanOr("sX", this.H);
        this.I = compoundTag.getBooleanOr("sY", this.I);
        return super.a(compoundTag);
    }

    public abstract void b(Object[] var1);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        var2_2 = (String)var1_1[0];
                        var4_3 = (Long)var1_1[1];
                        var3_4 = (StringState9)var1_1[2];
                        var6_5 = (Boolean)var1_1[3];
                        v0 = var4_3 = Scale.bb ^ var4_3;
                        var7_6 = v0 ^ 92799936018902L;
                        var9_7 = v0 ^ 34111181299142L;
                        var11_8 = v0 ^ 137867910125691L;
                        var13_9 = v0 ^ 53297968857947L;
                        var15_10 = v0 ^ 97665807175881L;
                        var17_11 = v0 ^ 129501567027672L;
                        var19_12 = v0 ^ 74745220381734L;
                        var21_13 = v0 ^ 126263852202014L;
                        var23_14 = v0 ^ 10268333100847L;
                        v1 = ZkmStringPool.a("r", (long)188763924795298590L, (long)var4_3);
                        v2 = new Object[1];
                        v2[0] = var13_9;
                        v3 = new Object[3];
                        v3[2] = var6_5;
                        v3[1] = var2_2;
                        v3[0] = var21_13;
                        v4 = new Object[1];
                        v4[0] = ClientAccessor23.a(v2).e(v3) + (double)HUD.x.C.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)179058902602285758L, (long)var4_3);
                        var25_15 = v1;
                        
                        v5 = new Object[1];
                        v5[0] = var13_9;
                        v6 = new Object[2];
                        v6[1] = var23_14;
                        v6[0] = var6_5;
                        v7 = new Object[1];
                        v7[0] = ClientAccessor23.a(v5).g(v6) + (double)HUD.x.D.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)38221646015010032L, (long)var4_3);
                        v8 = HUD.x.ac.a();
                        if (var25_15 == false) break block30;
                    
                        {
                            if (!v8) break block31;
                            v15 = this.y.a();
                        }
                        if (!v15) break block31;
                        v8 = HUD.x.aa.a();
                        v16 = var25_15;
                        if (var4_3 < 0L) ** GOTO lbl100
                        if (v16 == false) break block30;
                        if (v8) {
                            v17 = new Object[1];
                            v17[0] = var15_10;
                            v18 = new Object[1];
                            v18[0] = var11_8;
                            v19 = new Object[1];
                            v19[0] = var7_6;
                            v20 = new Object[7];
                            v20[6] = var19_12;
                            v20[5] = Float.valueOf(1.0f);
                            v20[4] = ISO88591CryptoHelper3.a.b.a(v19);
                            v20[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)23930499340903965L, (long)var4_3);
                            v20[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)111933550598105269L, (long)var4_3);
                            v20[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)118408195900651053L, (long)var4_3);
                            v20[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)204141545126665474L, (long)var4_3);
                            ClientComponent73.a.r(v20);
                        }
                    }
                    v8 = this.y.a();
                }
                
                if (var4_3 <= 0L) break block32;
                v16 = var25_15;
lbl100:
                // 2 sources

                if (v16 == false) break block32;
            
                {
                    if (!v8) break block33;
                }
                v8 = HUD.x.aa.a();
            }
            
            if (v8) {
                v23 = new Object[1];
                v23[0] = var15_10;
                v24 = new Object[1];
                v24[0] = var11_8;
                v25 = new Object[6];
                v25[5] = HUD.x.ab.a(new Object[0]);
                v25[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)23930499340903965L, (long)var4_3);
                v25[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)111933550598105269L, (long)var4_3);
                v25[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)118408195900651053L, (long)var4_3);
                v25[1] = var9_7;
                v25[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)204141545126665474L, (long)var4_3);
                FloatState5.g(v25);
            }
        
        }
        v27 = new Object[1];
        v27[0] = var13_9;
        v28 = new Object[1];
        v28[0] = var15_10;
        v29 = new Object[1];
        v29[0] = var11_8;
        v30 = new Object[6];
        v30[5] = var6_5;
        v30[4] = var3_4;
        v30[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)118408195900651053L, (long)var4_3) + (double)HUD.x.D.a(new Object[0]).intValue());
        v30[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)204141545126665474L, (long)var4_3) + (double)HUD.x.C.a(new Object[0]).intValue());
        v30[1] = var2_2;
        v30[0] = var17_11;
        ClientAccessor23.a(v27).i(v30);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] var1_1) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        var7_2 = (String)var1_1[0];
                        var5_3 = (String)var1_1[1];
                        var2_4 = (Long)var1_1[2];
                        var8_5 = (StringState9)var1_1[3];
                        var4_6 = (StringState9)var1_1[4];
                        var6_7 = (Boolean)var1_1[5];
                        v0 = var2_4 = Scale.bb ^ var2_4;
                        var9_8 = v0 ^ 133341601021965L;
                        var11_9 = v0 ^ 55141090976797L;
                        var13_10 = v0 ^ 30275304201023L;
                        var15_11 = v0 ^ 88250676208032L;
                        var17_12 = v0 ^ 32271570287232L;
                        var19_13 = v0 ^ 129687582255378L;
                        var21_14 = v0 ^ 97750353801219L;
                        var23_15 = v0 ^ 121883986281981L;
                        var25_16 = v0 ^ 105513152217541L;
                        var27_17 = v0 ^ 40090862827252L;
                        v1 = new Object[1];
                        v1[0] = var17_12;
                        v2 = new Object[3];
                        v2[2] = var6_7;
                        v2[1] = var7_2 + " " + var5_3;
                        v2[0] = var25_16;
                        v3 = new Object[1];
                        v3[0] = ClientAccessor23.a(v1).e(v2) + (double)HUD.x.C.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-313272581824119963L, (long)var2_4);
                        v4 = ZkmStringPool.a("r", (long)-340669475715093819L, (long)var2_4);
                        v5 = new Object[1];
                        v5[0] = var17_12;
                        v6 = new Object[2];
                        v6[1] = var27_17;
                        v6[0] = var6_7;
                        v7 = new Object[1];
                        v7[0] = ClientAccessor23.a(v5).g(v6) + (double)HUD.x.D.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-478253186120979157L, (long)var2_4);
                        var29_18 = v4;
                        
                        v8 = HUD.x.ac.a();
                        if (var29_18 == false) break block30;
                    
                        {
                            if (!v8) break block31;
                            v15 = this.y.a();
                        }
                        if (!v15) break block31;
                        v8 = HUD.x.aa.a();
                        v16 = var29_18;
                        if (var2_4 <= 0L) ** GOTO lbl104
                        if (v16 == false) break block30;
                        if (v8) {
                            v17 = new Object[1];
                            v17[0] = var19_13;
                            v18 = new Object[1];
                            v18[0] = var15_11;
                            v19 = new Object[1];
                            v19[0] = var9_8;
                            v20 = new Object[7];
                            v20[6] = var23_15;
                            v20[5] = Float.valueOf(1.0f);
                            v20[4] = ISO88591CryptoHelper3.a.b.a(v19);
                            v20[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-464388042221101114L, (long)var2_4);
                            v20[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-552104542387121810L, (long)var2_4);
                            v20[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-540565542208221194L, (long)var2_4);
                            v20[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-356227989398657831L, (long)var2_4);
                            ClientComponent73.a.r(v20);
                        }
                    }
                    v8 = this.y.a();
                }
                
                if (var2_4 <= 0L) break block32;
                v16 = var29_18;
lbl104:
                // 2 sources

                if (v16 == false) break block32;
            
                {
                    if (!v8) break block33;
                }
                v8 = HUD.x.aa.a();
            }
            
            if (v8) {
                v23 = new Object[1];
                v23[0] = var19_13;
                v24 = new Object[1];
                v24[0] = var15_11;
                v25 = new Object[6];
                v25[5] = HUD.x.ab.a(new Object[0]);
                v25[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-464388042221101114L, (long)var2_4);
                v25[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-552104542387121810L, (long)var2_4);
                v25[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-540565542208221194L, (long)var2_4);
                v25[1] = var11_9;
                v25[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-356227989398657831L, (long)var2_4);
                FloatState5.g(v25);
            }
        
        }
        v27 = new Object[1];
        v27[0] = var17_12;
        v28 = new Object[1];
        v28[0] = var19_13;
        v29 = new Object[1];
        v29[0] = var15_11;
        v30 = new Object[6];
        v30[5] = var6_7;
        v30[4] = var8_5;
        v30[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-540565542208221194L, (long)var2_4) + (double)HUD.x.D.a(new Object[0]).intValue());
        v30[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-356227989398657831L, (long)var2_4) + (double)HUD.x.C.a(new Object[0]).intValue());
        v30[1] = var7_2;
        v30[0] = var21_14;
        ClientAccessor23.a(v27).i(v30);
        v31 = new Object[1];
        v31[0] = var17_12;
        v32 = new Object[1];
        v32[0] = var19_13;
        v33 = new Object[1];
        v33[0] = var17_12;
        v34 = new Object[2];
        v34[1] = var7_2 + " ";
        v34[0] = var13_10;
        v35 = new Object[1];
        v35[0] = var15_11;
        v36 = new Object[6];
        v36[5] = var6_7;
        v36[4] = var4_6;
        v36[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)-540565542208221194L, (long)var2_4) + (double)HUD.x.D.a(new Object[0]).intValue());
        v36[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-356227989398657831L, (long)var2_4) + (double)HUD.x.C.a(new Object[0]).intValue() + ClientAccessor23.a(v33).f(v34));
        v36[1] = var5_3;
        v36[0] = var21_14;
        ClientAccessor23.a(v31).i(v36);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] var1_1) {
        block39: {
            block38: {
                block36: {
                    block37: {
                        var5_2 = (String)var1_1[0];
                        var2_3 = (String)var1_1[1];
                        var10_4 = (String)var1_1[2];
                        var4_5 = (StringState9)var1_1[3];
                        var9_6 = (StringState9)var1_1[4];
                        var3_7 = (StringState9)var1_1[5];
                        var8_8 = (Boolean)var1_1[6];
                        var6_9 = (Long)var1_1[7];
                        v0 = var6_9 = Scale.bb ^ var6_9;
                        var11_10 = v0 ^ 41646252323292L;
                        var13_11 = v0 ^ 121496268953036L;
                        var15_12 = v0 ^ 78269337610990L;
                        var17_13 = v0 ^ 14181762125937L;
                        var19_14 = v0 ^ 72564741999441L;
                        var21_15 = v0 ^ 45448179325123L;
                        var23_16 = v0 ^ 4680504394194L;
                        var25_17 = v0 ^ 55511771051052L;
                        var27_18 = v0 ^ 3643023896596L;
                        var29_19 = v0 ^ 132838598051621L;
                        v1 = ZkmStringPool.a("r", (long)-3849189770387334380L, (long)var6_9);
                        v2 = new Object[1];
                        v2[0] = var19_14;
                        v3 = new Object[3];
                        v3[2] = var8_8;
                        v3[1] = var5_2 + " " + var2_3 + " " + var10_4;
                        v3[0] = var27_18;
                        v4 = new Object[1];
                        v4[0] = ClientAccessor23.a(v2).e(v3) + (double)HUD.x.C.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-3857803011899209036L, (long)var6_9);
                        v5 = new Object[1];
                        v5[0] = var19_14;
                        v6 = new Object[2];
                        v6[1] = var29_19;
                        v6[0] = var8_8;
                        v7 = new Object[1];
                        v7[0] = ClientAccessor23.a(v5).g(v6) + (double)HUD.x.D.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-3995330704931070726L, (long)var6_9);
                        var31_20 = v1;
                        
                        v8 /* !! */  = HUD.x.ac.a();
                        if (var31_20 == false) break block36;
                    
                        {
                            if (!v8 /* !! */ ) break block37;
                            v15 = this.y.a();
                        }
                        if (!v15) break block37;
                        v8 /* !! */  = HUD.x.aa.a();
                        v16 = var31_20;
                        if (var6_9 < 0L) ** GOTO lbl106
                        if (v16 == false) break block36;
                        if (v8 /* !! */ ) {
                            v17 = new Object[1];
                            v17[0] = var21_15;
                            v18 = new Object[1];
                            v18[0] = var17_13;
                            v19 = new Object[1];
                            v19[0] = var11_10;
                            v20 = new Object[7];
                            v20[6] = var25_17;
                            v20[5] = Float.valueOf(1.0f);
                            v20[4] = ISO88591CryptoHelper3.a.b.a(v19);
                            v20[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4008356295430574569L, (long)var6_9);
                            v20[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3924927213653008193L, (long)var6_9);
                            v20[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-3913951167883968985L, (long)var6_9);
                            v20[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-3828288238002940664L, (long)var6_9);
                            ClientComponent73.a.r(v20);
                        }
                    }
                    v8 /* !! */  = this.y.a();
                }
                
                if (var6_9 < 0L) break block38;
                v16 = var31_20;
lbl106:
                // 2 sources

                if (v16 == false) break block38;
            
                {
                    if (!v8 /* !! */ ) break block39;
                }
                v8 /* !! */  = HUD.x.aa.a();
            }
            
            if (var6_9 > 0L) {
                if (v8 /* !! */ ) {
                    v23 = new Object[1];
                    v23[0] = var21_15;
                    v24 = new Object[1];
                    v24[0] = var17_13;
                    v25 = new Object[6];
                    v25[5] = HUD.x.ab.a(new Object[0]);
                    v25[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4008356295430574569L, (long)var6_9);
                    v25[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3924927213653008193L, (long)var6_9);
                    v25[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-3913951167883968985L, (long)var6_9);
                    v25[1] = var13_11;
                    v25[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-3828288238002940664L, (long)var6_9);
                    FloatState5.g(v25);
                }
            }
            ** GOTO lbl225
        
        }
        
        v27 = new Object[1];
        v27[0] = var19_14;
        v28 = new Object[1];
        v28[0] = var21_15;
        v29 = new Object[1];
        v29[0] = var17_13;
        v30 = new Object[6];
        v30[5] = var8_8;
        v30[4] = var4_5;
        v30[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-3913951167883968985L, (long)var6_9) + (double)HUD.x.D.a(new Object[0]).intValue());
        v30[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-3828288238002940664L, (long)var6_9) + (double)HUD.x.C.a(new Object[0]).intValue());
        v30[1] = var5_2;
        v30[0] = var23_16;
        ClientAccessor23.a(v27).i(v30);
        v31 = new Object[1];
        v31[0] = var19_14;
        v32 = new Object[1];
        v32[0] = var21_15;
        v33 = new Object[1];
        v33[0] = var19_14;
        v34 = new Object[2];
        v34[1] = var5_2 + " ";
        v34[0] = var15_12;
        v35 = new Object[1];
        v35[0] = var17_13;
        v36 = new Object[6];
        v36[5] = var8_8;
        v36[4] = var9_6;
        v36[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)-3913951167883968985L, (long)var6_9) + (double)HUD.x.D.a(new Object[0]).intValue());
        v36[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-3828288238002940664L, (long)var6_9) + (double)HUD.x.C.a(new Object[0]).intValue() + ClientAccessor23.a(v33).f(v34));
        v36[1] = var2_3;
        v36[0] = var23_16;
        ClientAccessor23.a(v31).i(v36);
        v37 = new Object[1];
        v37[0] = var19_14;
        v38 = new Object[1];
        v38[0] = var21_15;
        v39 = new Object[1];
        v39[0] = var19_14;
        v40 = new Object[2];
        v40[1] = var5_2 + " " + var2_3 + " ";
        v40[0] = var15_12;
        v41 = new Object[1];
        v41[0] = var17_13;
        v42 = new Object[6];
        v42[5] = var8_8;
        v42[4] = var3_7;
        v42[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-3913951167883968985L, (long)var6_9) + (double)HUD.x.D.a(new Object[0]).intValue());
        v42[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-3828288238002940664L, (long)var6_9) + (double)HUD.x.C.a(new Object[0]).intValue() + ClientAccessor23.a(v39).f(v40));
        v42[1] = var10_4;
        v42[0] = var23_16;
        ClientAccessor23.a(v37).i(v42);
        v8 /* !! */  = ZkmStringPool.a("r", (long)-3894393004626537860L, (long)var6_9);
lbl225:
        // 2 sources

        if (var6_9 > 0L) {
            if (v8 /* !! */  == false) return;
            v8 /* !! */  = ++var31_20;
        }
        ZkmStringPool.a("r", (int)v8 /* !! */ , (long)-3976115311828782486L, (long)var6_9);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        var7_2 = (Integer)var1_1[0];
                        var10_3 = (String)var1_1[1];
                        var4_4 = (String)var1_1[2];
                        var5_5 = (String)var1_1[3];
                        var2_6 = (StringState9)var1_1[4];
                        var9_7 = (Integer)var1_1[5];
                        var6_8 = (Integer)var1_1[6];
                        var3_9 = (StringState9)var1_1[7];
                        var8_10 = (StringState9)var1_1[8];
                        var11_11 = (Boolean)var1_1[9];
                        v0 = var12_12 = ((long)var7_2 << 32 | (long)var9_7 << 48 >>> 32 | (long)var6_8 << 48 >>> 48) ^ Scale.bb;
                        var14_13 = v0 ^ 21022971080727L;
                        var16_14 = v0 ^ 97299285513223L;
                        var18_15 = v0 ^ 125145896905509L;
                        var20_16 = v0 ^ 63890831348154L;
                        var22_17 = v0 ^ 130846296230554L;
                        var24_18 = v0 ^ 34823431248136L;
                        var26_19 = v0 ^ 55798326034457L;
                        var28_20 = v0 ^ 4959006275047L;
                        var30_21 = v0 ^ 59023480025567L;
                        var32_22 = v0 ^ 85962325051118L;
                        v1 = new Object[1];
                        v1[0] = var22_17;
                        v2 = new Object[3];
                        v2[2] = var11_11;
                        v2[1] = var10_3 + var4_4 + var5_5;
                        v2[0] = var30_21;
                        v3 = new Object[1];
                        v3[0] = ClientAccessor23.a(v1).e(v2) + (double)HUD.x.C.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-8377431533375812737L, (long)var12_12);
                        v4 = ZkmStringPool.a("r", (long)-8403760118581912865L, (long)var12_12);
                        v5 = new Object[1];
                        v5[0] = var22_17;
                        v6 = new Object[2];
                        v6[1] = var32_22;
                        v6[0] = var11_11;
                        v7 = new Object[1];
                        v7[0] = ClientAccessor23.a(v5).g(v6) + (double)HUD.x.D.a(new Object[0]).intValue() * 2.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8554995299050513103L, (long)var12_12);
                        var34_23 = v4;
                        
                        v8 = HUD.x.ac.a();
                        if (var34_23 == false) break block30;
                    
                        {
                            if (!v8) break block31;
                            v15 = this.y.a();
                        }
                        if (!v15) break block31;
                        v8 = HUD.x.aa.a();
                        v16 = var34_23;
                        if (var9_7 > 0) ** GOTO lbl108
                        if (v16 == false) break block30;
                        if (v8) {
                            v17 = new Object[1];
                            v17[0] = var24_18;
                            v18 = new Object[1];
                            v18[0] = var20_16;
                            v19 = new Object[1];
                            v19[0] = var14_13;
                            v20 = new Object[7];
                            v20[6] = var28_20;
                            v20[5] = Float.valueOf(1.0f);
                            v20[4] = ISO88591CryptoHelper3.a.b.a(v19);
                            v20[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8533120824989536292L, (long)var12_12);
                            v20[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8625258049082711692L, (long)var12_12);
                            v20[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-8618221899066458132L, (long)var12_12);
                            v20[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-8425101447105014589L, (long)var12_12);
                            ClientComponent73.a.r(v20);
                        }
                    }
                    v8 = this.y.a();
                }
                
                if (var7_2 < 0) break block32;
                v16 = var34_23;
lbl108:
                // 2 sources

                if (v16 == false) break block32;
            
                {
                    if (!v8) break block33;
                }
                v8 = HUD.x.aa.a();
            }
            
            if (v8) {
                v23 = new Object[1];
                v23[0] = var24_18;
                v24 = new Object[1];
                v24[0] = var20_16;
                v25 = new Object[6];
                v25[5] = HUD.x.ab.a(new Object[0]);
                v25[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8533120824989536292L, (long)var12_12);
                v25[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8625258049082711692L, (long)var12_12);
                v25[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-8618221899066458132L, (long)var12_12);
                v25[1] = var16_14;
                v25[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-8425101447105014589L, (long)var12_12);
                FloatState5.g(v25);
            }
        
        }
        v27 = new Object[1];
        v27[0] = var22_17;
        v28 = new Object[1];
        v28[0] = var24_18;
        v29 = new Object[1];
        v29[0] = var20_16;
        v30 = new Object[6];
        v30[5] = var11_11;
        v30[4] = var2_6;
        v30[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-8618221899066458132L, (long)var12_12) + (double)HUD.x.D.a(new Object[0]).intValue());
        v30[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-8425101447105014589L, (long)var12_12) + (double)HUD.x.C.a(new Object[0]).intValue());
        v30[1] = var10_3;
        v30[0] = var26_19;
        ClientAccessor23.a(v27).i(v30);
        v31 = new Object[1];
        v31[0] = var22_17;
        v32 = new Object[1];
        v32[0] = var24_18;
        v33 = new Object[1];
        v33[0] = var22_17;
        v34 = new Object[2];
        v34[1] = var10_3;
        v34[0] = var18_15;
        v35 = new Object[1];
        v35[0] = var20_16;
        v36 = new Object[6];
        v36[5] = var11_11;
        v36[4] = var3_9;
        v36[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)-8618221899066458132L, (long)var12_12) + (double)HUD.x.D.a(new Object[0]).intValue());
        v36[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-8425101447105014589L, (long)var12_12) + (double)HUD.x.C.a(new Object[0]).intValue() + ClientAccessor23.a(v33).f(v34));
        v36[1] = var4_4;
        v36[0] = var26_19;
        ClientAccessor23.a(v31).i(v36);
        v37 = new Object[1];
        v37[0] = var22_17;
        v38 = new Object[1];
        v38[0] = var24_18;
        v39 = new Object[1];
        v39[0] = var22_17;
        v40 = new Object[2];
        v40[1] = var10_3 + var4_4;
        v40[0] = var18_15;
        v41 = new Object[1];
        v41[0] = var20_16;
        v42 = new Object[6];
        v42[5] = var11_11;
        v42[4] = var8_10;
        v42[3] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-8618221899066458132L, (long)var12_12) + (double)HUD.x.D.a(new Object[0]).intValue());
        v42[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-8425101447105014589L, (long)var12_12) + (double)HUD.x.C.a(new Object[0]).intValue() + ClientAccessor23.a(v39).f(v40));
        v42[1] = var5_5;
        v42[0] = var26_19;
        ClientAccessor23.a(v37).i(v42);
    }

    /*
     * Exception decompiling
     */
    public void x(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static double a(Object[] objectArray) {
        return HUD.x.B.a(new Object[0]) * (double)Math.min(l.getWindow().getGuiScaledWidth(), l.getWindow().getGuiScaledHeight());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block42: {
            block43: {
                block40: {
                    block41: {
                        block38: {
                            block39: {
                                block36: {
                                    block37: {
                                        block34: {
                                            block35: {
                                                var2_2 = (Double)var1_1[0];
                                                var4_3 = (Long)var1_1[1];
                                                var6_4 = (Double)var1_1[2];
                                                v0 = var4_3 = Scale.bb ^ var4_3;
                                                var8_5 = v0 ^ 24293960900065L;
                                                var10_6 = v0 ^ 113594786858748L;
                                                var12_7 = v0 ^ 56797328676179L;
                                                var14_8 = v0 ^ 137688652183146L;
                                                var16_9 = v0 ^ 130736932874472L;
                                                var19_10 = ZkmStringPool.a("r", (Object)new Object[0], (long)-4081047189674153262L, (long)var4_3);
                                                var18_11 = ZkmStringPool.a("r", (long)-4185050272179041038L, (long)var4_3);
                                                
                                                cfr_temp_0 = var2_2 - (0.0 + var19_10);
                                                v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var18_11 != false) break block34;
                                                if (v1 >= 0) break block35;
                                            
                                                var2_2 = (double)var19_10;
                                            }
                                            v1 = (cfr_temp_1 = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3) - ((double)Scale.l.getWindow().getGuiScaledWidth() - var19_10)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                        }
                                        
                                        v3 = var18_11;
                                        if (var4_3 >= 0L) {
                                            if (v3 != false) break block36;
                                            if (v1 <= 0) break block37;
                                        }
                                        ** GOTO lbl41
                                    
                                        var2_2 = (double)Scale.l.getWindow().getGuiScaledWidth() - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3) - var19_10;
                                    }
                                    v1 = (cfr_temp_2 = var6_4 - (0.0 + var19_10)) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                }
                                
                                v3 = var18_11;
lbl41:
                                // 2 sources

                                if (var4_3 > 0L) {
                                    if (v3 != false) break block38;
                                    if (v1 >= 0) break block39;
                                }
                                ** GOTO lbl54
                            
                                var6_4 = (double)var19_10;
                            }
                            v1 = (cfr_temp_3 = var6_4 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3) - ((double)Scale.l.getWindow().getGuiScaledHeight() - var19_10)) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                        }
                        
                        v3 = var18_11;
lbl54:
                        // 2 sources

                        if (var4_3 > 0L) {
                            if (v3 != false) break block40;
                            if (v1 <= 0) break block41;
                        }
                        ** GOTO lbl67
                    
                        var6_4 = (double)Scale.l.getWindow().getGuiScaledHeight() - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3) - var19_10;
                    }
                    v1 = (double)HUD.x.H.a().booleanValue();
                }
                
                v3 = var18_11;
lbl67:
                // 2 sources

                if (v3 != false) break block42;
                if (v1 != false) break block43;
            
                for (Module var22_13 : ZkmStringPool.a("r", (Object)new Object[0], (long)-4219222352431689708L, (long)var4_3).a) {
                    block45: {
                        block46: {
                            block48: {
                                block47: {
                                    block49: {
                                        block44: {
                                            
                                            v1 = (double)(var22_13 instanceof Scale);
                                            v8 = var18_11;
                                            if (var4_3 > 0L) {
                                                if (v8 != false) break block42;
                                            }
                                            ** GOTO lbl92
                                        
                                            {
                                                v8 = var18_11;
lbl92:
                                                // 2 sources

                                                if (v8 != false) break block44;
                                                if (var4_3 <= 0L) break block45;
                                                if (v1 == false) break block46;
                                            }
                                            v13 = var22_13;
                                            if (var18_11 != false) break block49;
                                            v14 = ZkmStringPool.a("\u00fd", (Object)v13, (Object)new Object[0], (long)-4109283005537128603L, (long)var4_3);
                                        }
                                        if (v14 == false) break block46;
                                        v13 = var22_13;
                                    }
                                    var23_14 = (Scale)v13;
                                    
                                    v15 = new Object[1];
                                    v15[0] = var12_7;
                                    v16 = new Object[1];
                                    v16[0] = var8_5;
                                    v17 = new Object[1];
                                    v17[0] = var12_7;
                                    v18 = new Object[1];
                                    v18[0] = var8_5;
                                    v19 = new Object[9];
                                    v19[8] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3);
                                    v19[7] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3);
                                    v19[6] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-4305792143533739081L, (long)var4_3);
                                    v19[5] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-4084999208761075560L, (long)var4_3);
                                    v19[4] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3);
                                    v19[3] = var14_8;
                                    v19[2] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3);
                                    v19[1] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)v16, (long)-4305792143533739081L, (long)var4_3);
                                    v19[0] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)v15, (long)-4084999208761075560L, (long)var4_3);
                                    v20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-4201477675089297779L, (long)var4_3);
                                    v21 = var18_11;
                                    if (var4_3 > 0L) {
                                        if (v21 != false) break block47;
                                    }
                                    ** GOTO lbl178
                                
                                    {
                                        if (v20 /* !! */  != false) break block46;
                                    }
                                    v24 = new Object[1];
                                    v24[0] = var12_7;
                                    v25 = new Object[1];
                                    v25[0] = var8_5;
                                    v26 = new Object[9];
                                    v26[8] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3);
                                    v26[7] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3);
                                    v26[6] = var6_4;
                                    v26[5] = var2_2;
                                    v26[4] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)new Object[0], (long)-4193009779525491833L, (long)var4_3);
                                    v26[3] = var14_8;
                                    v26[2] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)new Object[0], (long)-4316768948906431185L, (long)var4_3);
                                    v26[1] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)v25, (long)-4305792143533739081L, (long)var4_3);
                                    v26[0] = (double)ZkmStringPool.a("\u00fd", (Object)var23_14, (Object)v24, (long)-4084999208761075560L, (long)var4_3);
                                    v20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-4201477675089297779L, (long)var4_3);
                                }
                                
                                v21 = var18_11;
lbl178:
                                // 2 sources

                                if (v21 != false) break block48;
                                if (v20 /* !! */  == false) break block46;
                            
                                v20 /* !! */  = (CallSite)true;
                            }
                            return (boolean)v20 /* !! */ ;
                        }
                        v28 = var18_11;
                    }
                    if (v28 == false) continue;
                }
            }
            v29 = new Object[2];
            v29[1] = var2_2;
            v29[0] = var10_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-4154217295899137583L, (long)var4_3);
            v30 = new Object[2];
            v30[1] = var16_9;
            v30[0] = var6_4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)-4238859307530654037L, (long)var4_3);
            v1 = (double)false;
        }
        return (boolean)v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block73: {
            block72: {
                block70: {
                    block71: {
                        block68: {
                            block69: {
                                block66: {
                                    block67: {
                                        block74: {
                                            block75: {
                                                block65: {
                                                    var2_2 = (Double)var1_1[0];
                                                    var4_3 = (Double)var1_1[1];
                                                    var6_4 = (Double)var1_1[2];
                                                    var8_5 = (Long)var1_1[3];
                                                    var10_6 = (Double)var1_1[4];
                                                    var12_7 = (Double)var1_1[5];
                                                    var14_8 = (Double)var1_1[6];
                                                    var16_9 = (Double)var1_1[7];
                                                    var18_10 = (Double)var1_1[8];
                                                    var8_5 = Scale.bb ^ var8_5;
                                                    var20_11 = ZkmStringPool.a("r", (long)-7509891581707778489L, (long)var8_5);
                                                    
                                                    cfr_temp_0 = var6_4 - 0.0;
                                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    if (var20_11 == false) return (boolean)v0;
                                                
                                                    {
                                                        if (v0 <= 0) break block65;
                                                        cfr_temp_1 = var10_6 - 0.0;
                                                        if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1)) <= 0) break block65;
                                                    }
                                                    cfr_temp_2 = var16_9 - 0.0;
                                                    if ((cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1)) <= 0) break block65;
                                                    cfr_temp_3 = var18_10 - 0.0;
                                                    v8 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    v9 = var20_11;
                                                    if (var8_5 < 0L) ** GOTO lbl61
                                                    if (v9 == false) break block74;
                                                    if (v8 > 0) break block75;
                                                }
                                                v0 = (double)false;
                                                return (boolean)v0;
                                            }
                                            var10_6 += var4_3;
                                            var16_9 += var12_7;
                                            var18_10 += var14_8;
                                            cfr_temp_4 = (var6_4 += var2_2) - var2_2;
                                            v8 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                        }
                                        
                                        v9 = var20_11;
lbl61:
                                        // 2 sources

                                        if (v9 == false) break block66;
                                    
                                        {
                                            if (v8 < 0) break block67;
                                            v8 = var6_4 == var12_7 ? 0 : (var6_4 > var12_7 ? 1 : -1);
                                            v14 = var20_11;
                                            if (var8_5 <= 0L) ** GOTO lbl85
                                            if (v14 == false) break block66;
                                        }
                                        if (v8 <= 0) break block73;
                                    }
                                    v8 = var10_6 == var4_3 ? 0 : (var10_6 < var4_3 ? -1 : 1);
                                }
                                
                                v14 = var20_11;
lbl85:
                                // 2 sources

                                if (v14 == false) break block68;
                            
                                {
                                    if (v8 < 0) break block69;
                                    v8 = var10_6 == var14_8 ? 0 : (var10_6 > var14_8 ? 1 : -1);
                                    v19 = var20_11;
                                    if (var8_5 < 0L) ** GOTO lbl109
                                    if (v19 == false) break block68;
                                }
                                if (v8 <= 0) break block73;
                            }
                            v8 = var16_9 == var12_7 ? 0 : (var16_9 < var12_7 ? -1 : 1);
                        }
                        
                        v19 = var20_11;
lbl109:
                        // 2 sources

                        if (v19 == false) break block70;
                    
                        {
                            if (v8 < 0) break block71;
                            v8 = var16_9 == var2_2 ? 0 : (var16_9 > var2_2 ? 1 : -1);
                            v24 = var20_11;
                            if (var8_5 <= 0L) ** GOTO lbl133
                            if (v24 == false) break block70;
                        }
                        if (v8 <= 0) break block73;
                    }
                    v8 = var18_10 == var14_8 ? 0 : (var18_10 < var14_8 ? -1 : 1);
                }
                
                v24 = var20_11;
lbl133:
                // 2 sources

                if (v24 == false) return (boolean)v8;
            
                {
                    if (v8 < 0) break block72;
                    if ((var18_10 == var4_3 ? 0 : (var18_10 > var4_3 ? 1 : -1)) <= 0) break block73;
                }
            }
            v8 = (double)true;
            return (boolean)v8;
        }
        v8 = (double)false;
        return (boolean)v8;
    }

    /*
     * Exception decompiling
     */
    public double b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public double c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x4BA502ED81E1L;
        long l4 = l2 ^ 0x2498F50580D1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l4;
        objectArray3[2] = (double)Scale.l.getWindow().getGuiScaledWidth();
        objectArray3[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-581533048764703019L, (long)l);
        objectArray3[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1125870775242387756L, (long)l);
        return (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-708764036965576591L, (long)l);
    }

    private static double e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)-3251843001768362160L, (long)l);
        return Math.max((double)callSite, Math.min(d, d3 - d2 - callSite));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double f(Object[] objectArray) {
        int n;
        long l;
        long l2;
        block11: {
            block12: {
                l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x4CEF49DAADEEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-3361428055231178688L, (long)l2);
                
                n = this.H;
                if (callSite != false) break block11;
            
                if (n == 0) break block12;
                return (double)Scale.l.getWindow().getGuiScaledWidth() * 0.5 - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3412117122245264995L, (long)l2) * 0.5;
            }
            
            n = this.G;
        
        }
        switch (n) {
            case 1: 
            case 3: {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                return (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3355392507458729230L, (long)l2) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3281094606045584307L, (long)l2));
            }
            case 2: 
            case 4: {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                return (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3355392507458729230L, (long)l2) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3281094606045584307L, (long)l2) - this.B);
            }
        }
        return 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void y(Object[] var1_1) {
        block48: {
            block46: {
                block47: {
                    block41: {
                        block44: {
                            block45: {
                                block42: {
                                    block43: {
                                        block39: {
                                            block40: {
                                                block37: {
                                                    block38: {
                                                        var2_2 = (Long)var1_1[0];
                                                        var4_3 = (Double)var1_1[1];
                                                        v0 = var2_2 = Scale.bb ^ var2_2;
                                                        var6_4 = v0 ^ 133758122343860L;
                                                        var8_5 = v0 ^ 100454958127369L;
                                                        var11_6 = ZkmStringPool.a("r", (Object)new Object[0], (long)2812597518568475271L, (long)var2_2);
                                                        var10_7 = ZkmStringPool.a("r", (long)2833216130280339153L, (long)var2_2);
                                                        
                                                        cfr_temp_0 = var4_3 - (0.0 + var11_6);
                                                        v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        if (var10_7 == false) break block37;
                                                        if (v1 >= 0) break block38;
                                                    
                                                        var4_3 = (double)var11_6;
                                                    }
                                                    v1 = (cfr_temp_1 = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - ((double)Scale.l.getWindow().getGuiScaledWidth() - var11_6)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                }
                                                
                                                if (var10_7 == false) break block39;
                                                if (v1 <= 0) break block40;
                                            
                                                var4_3 = (double)Scale.l.getWindow().getGuiScaledWidth() - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - var11_6;
                                            }
                                            
                                            v4 = new Object[1];
                                            v4[0] = var6_4;
                                            v5 = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)2624384057637999586L, (long)var2_2) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2709478592660767698L, (long)var2_2) / 2.0);
                                            if (var2_2 < 0L) break block41;
                                            cfr_temp_2 = v5 - (double)((float)Scale.l.getWindow().getGuiScaledHeight() / 2.0f);
                                            v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        
                                        }
                                        if (v1 <= 0) ** GOTO lbl111
                                        var13_8 = Math.abs(var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) * 0.5 - (double)Scale.l.getWindow().getGuiScaledWidth() * 0.5);
                                        
                                        cfr_temp_3 = var13_8 - 0.03 * (double)Scale.l.getWindow().getGuiScaledWidth();
                                        v7 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                        if (var2_2 < 0L || var10_7 == false) break block42;
                                    
                                        {
                                            if (v7 /* !! */  >= 0) break block43;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)2720293926650228166L, (long)var2_2);
                                            v11 = new Object[1];
                                            v11[0] = var8_5;
                                            v12 = new Object[1];
                                            v12[0] = var4_3 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)2704508305092951573L, (long)var2_2);
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)2710236420990061980L, (long)var2_2);
                                            this.H = true;
                                            v7 /* !! */  = (double)var10_7;
                                            if (var2_2 >= 0L) {
                                                if (v7 /* !! */  != false) break block44;
                                            }
                                            ** GOTO lbl110
                                        }
                                    }
                                    v7 /* !! */  = (cfr_temp_4 = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) / 2.0 - (double)((float)Scale.l.getWindow().getGuiScaledWidth() / 2.0f)) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                }
                                
                                if (var2_2 >= 0L) {
                                    if (v7 /* !! */  <= 0) break block45;
                                }
                                ** GOTO lbl94
                            
                                {
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{4}, (long)2720293926650228166L, (long)var2_2);
                                    v15 = new Object[1];
                                    v15[0] = var8_5;
                                    v16 = new Object[1];
                                    v16[0] = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)2704508305092951573L, (long)var2_2);
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)2710236420990061980L, (long)var2_2);
                                    this.H = false;
                                    v7 /* !! */  = (double)var10_7;
lbl94:
                                    // 2 sources

                                    if (var2_2 > 0L) {
                                        if (v7 /* !! */  != false) break block44;
                                    }
                                    ** GOTO lbl110
                                }
                            }
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)2720293926650228166L, (long)var2_2);
                            v17 = new Object[1];
                            v17[0] = var8_5;
                            v18 = new Object[1];
                            v18[0] = var4_3 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)2704508305092951573L, (long)var2_2);
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)2710236420990061980L, (long)var2_2);
                            this.H = false;
                        }
                        
                        v7 /* !! */  = (double)var10_7;
lbl110:
                        // 3 sources

                        if (v7 /* !! */  != false) return;
lbl111:
                        // 2 sources

                        v19 = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) * 0.5;
                        v20 = (double)Scale.l.getWindow().getGuiScaledWidth() * 0.5;
                    
                        v5 = Math.abs(v19 - v20);
                    }
                    var13_8 = v5;
                    
                    cfr_temp_5 = var13_8 - 0.03 * (double)Scale.l.getWindow().getGuiScaledWidth();
                    v22 /* !! */  = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                    if (var2_2 <= 0L || var10_7 == false) break block46;
                
                    {
                        if (v22 /* !! */  >= 0) break block47;
                    }
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)2720293926650228166L, (long)var2_2);
                    v26 = new Object[1];
                    v26[0] = var8_5;
                    v27 = new Object[1];
                    v27[0] = var4_3 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)2704508305092951573L, (long)var2_2);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)2710236420990061980L, (long)var2_2);
                    this.H = true;
                    return;
                }
                cfr_temp_6 = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) / 2.0 - (double)((float)Scale.l.getWindow().getGuiScaledWidth() / 2.0f);
                v22 /* !! */  = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            
            if (var2_2 > 0L) {
                if (v22 /* !! */  <= 0) break block48;
            }
            ** GOTO lbl167
        
            {
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)2720293926650228166L, (long)var2_2);
                v30 = new Object[1];
                v30[0] = var8_5;
                v31 = new Object[1];
                v31[0] = var4_3 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2612842313047084410L, (long)var2_2) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)2704508305092951573L, (long)var2_2);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)2710236420990061980L, (long)var2_2);
                this.H = false;
                v22 /* !! */  = (double)var10_7;
lbl167:
                // 2 sources

                if (v22 /* !! */  != false) return;
            }
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)2720293926650228166L, (long)var2_2);
        v32 = new Object[1];
        v32[0] = var8_5;
        v33 = new Object[1];
        v33[0] = var4_3 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)2704508305092951573L, (long)var2_2);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)2710236420990061980L, (long)var2_2);
        this.H = false;
    }

    public double g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x128BD74C863L;
        long l4 = l2 ^ 0x467B39D4BD3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l3;
        objectArray3[2] = (double)Scale.l.getWindow().getGuiScaledHeight();
        objectArray3[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4717677682898134833L, (long)l);
        objectArray3[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4750028828576283277L, (long)l);
        return (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-4711940118474581821L, (long)l);
    }

    /*
     * Exception decompiling
     */
    private double h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] var1_1) {
        block48: {
            block46: {
                block47: {
                    block41: {
                        block44: {
                            block45: {
                                block42: {
                                    block43: {
                                        block39: {
                                            block40: {
                                                block37: {
                                                    block38: {
                                                        var2_2 = (Double)var1_1[0];
                                                        var4_3 = (Long)var1_1[1];
                                                        v0 = var4_3 = Scale.bb ^ var4_3;
                                                        var6_4 = v0 ^ 12588477366030L;
                                                        var8_5 = v0 ^ 85355994110738L;
                                                        var11_6 = ZkmStringPool.a("r", (Object)new Object[0], (long)656482372647216275L, (long)var4_3);
                                                        var10_7 = ZkmStringPool.a("r", (long)840705257375859379L, (long)var4_3);
                                                        
                                                        cfr_temp_0 = var2_2 - (0.0 + var11_6);
                                                        v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        if (var10_7 != false) break block37;
                                                        if (v1 >= 0) break block38;
                                                    
                                                        var2_2 = (double)var11_6;
                                                    }
                                                    v1 = (cfr_temp_1 = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - ((double)Scale.l.getWindow().getGuiScaledHeight() - var11_6)) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                }
                                                
                                                if (var10_7 != false) break block39;
                                                if (v1 <= 0) break block40;
                                            
                                                var2_2 = (double)Scale.l.getWindow().getGuiScaledHeight() - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - var11_6;
                                            }
                                            
                                            v4 = new Object[1];
                                            v4[0] = var8_5;
                                            v5 = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)652552272825784025L, (long)var4_3) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)744993389074850670L, (long)var4_3) / 2.0);
                                            if (var4_3 < 0L) break block41;
                                            cfr_temp_2 = v5 - (double)((float)Scale.l.getWindow().getGuiScaledWidth() / 2.0f);
                                            v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        
                                        }
                                        if (v1 <= 0) ** GOTO lbl111
                                        var13_8 = Math.abs(var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) * 0.5 - (double)Scale.l.getWindow().getGuiScaledHeight() * 0.5);
                                        
                                        cfr_temp_3 = var13_8 - 0.03 * (double)Scale.l.getWindow().getGuiScaledHeight();
                                        v7 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                        if (var4_3 <= 0L || var10_7 != false) break block42;
                                    
                                        {
                                            if (v7 /* !! */  >= 0) break block43;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)852444072533132242L, (long)var4_3);
                                            v11 = new Object[1];
                                            v11[0] = var6_4;
                                            v12 = new Object[1];
                                            v12[0] = var2_2 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)606831480862666508L, (long)var4_3);
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)776632179947711387L, (long)var4_3);
                                            this.I = true;
                                            v7 /* !! */  = (double)var10_7;
                                            if (var4_3 > 0L) {
                                                if (v7 /* !! */  == false) break block44;
                                            }
                                            ** GOTO lbl110
                                        }
                                    }
                                    v7 /* !! */  = (cfr_temp_4 = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) / 2.0 - (double)((float)Scale.l.getWindow().getGuiScaledHeight() / 2.0f)) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                }
                                
                                if (var4_3 > 0L) {
                                    if (v7 /* !! */  <= 0) break block45;
                                }
                                ** GOTO lbl94
                            
                                {
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{4}, (long)852444072533132242L, (long)var4_3);
                                    v15 = new Object[1];
                                    v15[0] = var6_4;
                                    v16 = new Object[1];
                                    v16[0] = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)606831480862666508L, (long)var4_3);
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)776632179947711387L, (long)var4_3);
                                    this.I = false;
                                    v7 /* !! */  = (double)var10_7;
lbl94:
                                    // 2 sources

                                    if (var4_3 > 0L) {
                                        if (v7 /* !! */  == false) break block44;
                                    }
                                    ** GOTO lbl110
                                }
                            }
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{2}, (long)852444072533132242L, (long)var4_3);
                            v17 = new Object[1];
                            v17[0] = var6_4;
                            v18 = new Object[1];
                            v18[0] = var2_2 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)606831480862666508L, (long)var4_3);
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)776632179947711387L, (long)var4_3);
                            this.I = false;
                        }
                        
                        v7 /* !! */  = (double)var10_7;
lbl110:
                        // 3 sources

                        if (v7 /* !! */  == false) return;
lbl111:
                        // 2 sources

                        v19 = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) * 0.5;
                        v20 = (double)Scale.l.getWindow().getGuiScaledHeight() * 0.5;
                    
                        v5 = Math.abs(v19 - v20);
                    }
                    var13_8 = v5;
                    
                    cfr_temp_5 = var13_8 - 0.03 * (double)Scale.l.getWindow().getGuiScaledHeight();
                    v22 /* !! */  = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                    if (var4_3 <= 0L || var10_7 != false) break block46;
                
                    {
                        if (v22 /* !! */  >= 0) break block47;
                    }
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)852444072533132242L, (long)var4_3);
                    v26 = new Object[1];
                    v26[0] = var6_4;
                    v27 = new Object[1];
                    v27[0] = var2_2 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)606831480862666508L, (long)var4_3);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)776632179947711387L, (long)var4_3);
                    this.I = true;
                    return;
                }
                cfr_temp_6 = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) / 2.0 - (double)((float)Scale.l.getWindow().getGuiScaledHeight() / 2.0f);
                v22 /* !! */  = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
            }
            
            if (var4_3 > 0L) {
                if (v22 /* !! */  <= 0) break block48;
            }
            ** GOTO lbl167
        
            {
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{3}, (long)852444072533132242L, (long)var4_3);
                v30 = new Object[1];
                v30[0] = var6_4;
                v31 = new Object[1];
                v31[0] = var2_2 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)832622615461375430L, (long)var4_3) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)606831480862666508L, (long)var4_3);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)776632179947711387L, (long)var4_3);
                this.I = false;
                v22 /* !! */  = (double)var10_7;
lbl167:
                // 2 sources

                if (v22 /* !! */  == false) return;
            }
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{1}, (long)852444072533132242L, (long)var4_3);
        v32 = new Object[1];
        v32[0] = var6_4;
        v33 = new Object[1];
        v33[0] = var2_2 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)606831480862666508L, (long)var4_3);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)776632179947711387L, (long)var4_3);
        this.I = false;
    }

    public double i(Object[] objectArray) {
        return this.z;
    }

    public void A(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.z = d;
    }

    public double j(Object[] objectArray) {
        return this.A;
    }

    public void B(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.A = d;
    }

    public void C(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.I = bl;
    }

    public double k(Object[] objectArray) {
        return this.B;
    }

    public void D(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.B = d;
    }

    public double l(Object[] objectArray) {
        return this.C;
    }

    public void E(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.C = d;
    }

    public double m(Object[] objectArray) {
        return this.D;
    }

    public void F(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.D = d;
    }

    public double n(Object[] objectArray) {
        return this.E;
    }

    public void G(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.E = d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-8653472465642352911L, (long)l);
        
        bl = Scale.l.gui.screen() instanceof ClickGuiScreen;
        if (callSite != false) return bl;
    
        if (!bl) return false;
        return this.F;
    }

    public void H(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.F = bl;
    }

    public int a(Object[] objectArray) {
        return this.G;
    }

    public void I(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        this.G = n;
    }

    /*
     * Exception decompiling
     */
    public double o(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        block20: {
            block22: {
                block21: {
                    block19: {
                        var1_1 = (Double)var0[0];
                        var3_2 = (Double)var0[1];
                        var5_3 = (Double)var0[2];
                        var7_4 = (Double)var0[3];
                        var9_5 = (Long)var0[4];
                        var11_6 = (Double)var0[5];
                        var13_7 = (Double)var0[6];
                        var9_5 = Scale.bb ^ var9_5;
                        var15_8 = ZkmStringPool.a("r", (long)3985026525188275796L, (long)var9_5);
                        
                        v0 = var1_1 == var5_3 ? 0 : (var1_1 > var5_3 ? 1 : -1);
                        if (var15_8 != false) break block19;
                    
                        {
                            if (v0 < 0) break block20;
                        }
                        cfr_temp_0 = var1_1 - (var5_3 + var11_6);
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var15_8;
                    if (var9_5 > 0L) {
                        if (v3 != false) break block21;
                    }
                    ** GOTO lbl40
                
                    {
                        if (v0 > 0) break block20;
                    }
                    v0 = var3_2 == var7_4 ? 0 : (var3_2 > var7_4 ? 1 : -1);
                }
                
                v3 = var15_8;
lbl40:
                // 2 sources

                if (var9_5 >= 0L) {
                    if (v3 != false) break block22;
                }
                ** GOTO lbl55
            
                {
                    if (v0 < 0) break block20;
                }
                cfr_temp_1 = var3_2 - (var7_4 + var13_7);
                v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
            }
            
            v3 = var15_8;
lbl55:
            // 2 sources

            if (v3 != false) return (boolean)v0;
            if (v0 > 0) break block20;
        
            v0 = (double)true;
            return (boolean)v0;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    /*
     * Exception decompiling
     */
    public boolean e(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void J(Object[] objectArray) {
        block11: {
            Object object;
            Scale scale;
            long l;
            block12: {
                block13: {
                    Object object2;
                    block10: {
                        l = (Long)objectArray[0];
                        double d = (Double)objectArray[1];
                        double d2 = (Double)objectArray[2];
                        int n = (Integer)objectArray[3];
                        long l2 = (l = bb ^ l) ^ 0x3187EA5D6F0EL;
                        CallSite callSite = ZkmStringPool.a("r", (long)5521636928529390880L, (long)l);
                        
                        object2 = n;
                        if (callSite == false) break block10;
                    
                        {
                            if (object2 != 0) break block11;
                            scale = this;
                            object = callSite;
                            if (l < 0L) break block12;
                            if (!object) break block13;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        object2 = ZkmStringPool.a("\u00fd", (Object)scale, (Object)objectArray2, (long)5698816430442184140L, (long)l);
                    }
                    if (object2 == 0) break block11;
                    scale = this;
                }
                object = false;
            }
            ZkmStringPool.a("\u00fd", (Object)scale, (Object)new Object[]{object}, (long)5502701151658745756L, (long)l);
        }
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = bb ^ 0x4EEE1EF86190L;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)compoundTag, (long)-4439666759453715645L, (long)l);
    }

    public static void b(String string) {
        J = string;
    }

    public static String c() {
        return J;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 9821606487721L;
        long l = bb ^ 0x69D9E934C098L;
        jb = new HashMap(13);
        ZkmStringPool.a("r", null, (long)7149494790003462278L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1163810865108335243L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                pb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

