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
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.ActivePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import dev.boze.client.utils.state.LongState18;
import java.lang.invoke.CallSite;
import java.util.Collections;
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
public class ClosePopup
extends ClientComponent33 {
    private final ClientComponent103 g;
    private final OptionBaseSubclass h;
    private String i;
    private int j;
    private double k;
    private double m;
    private double n;
    private int o;
    private boolean p;
    private int q;
    private String r;
    private int s;
    private double t;
    private double u;
    private double v;
    private double w;
    private static final long x = 38786727759748L;
    private static final Map B = new HashMap(13);

    public ClosePopup(long l, ClientComponent103 clientComponent103, OptionBaseSubclass optionBaseSubclass) {
        long l2 = (l = x ^ l) ^ 0x4B1ED79B0627L;
        super(l2, clientComponent103.a, 0.8, 0.4);
        this.j = 0;
        this.o = 0;
        this.p = false;
        this.q = -1;
        this.r = "";
        this.s = 0;
        this.g = clientComponent103;
        this.h = optionBaseSubclass;
        this.i = "";
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = x ^ l) ^ 0xE922279609AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l2;
        return GuiIcon.EXPAND_LESS.a(objectArray2) + GuiIcon.EXPAND_MORE.a(objectArray3) + GuiIcon.EDIT.a(objectArray4) + GuiIcon.DELETE.a(objectArray5) + GuiHelper4.a * 9.0;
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
        block119: {
            block118: {
                block122: {
                    block117: {
                        block121: {
                            block116: {
                                block120: {
                                    block115: {
                                        block114: {
                                            block113: {
                                                block110: {
                                                    block112: {
                                                        block111: {
                                                            block109: {
                                                                block108: {
                                                                    block107: {
                                                                        block106: {
                                                                            block101: {
                                                                                block100: {
                                                                                    block99: {
                                                                                        var7_2 = (GuiGraphicsExtractor)var1_1[0];
                                                                                        var2_3 = (Integer)var1_1[1];
                                                                                        var4_4 = (Integer)var1_1[2];
                                                                                        var5_5 = (Long)var1_1[3];
                                                                                        var3_6 = ((Float)var1_1[4]).floatValue();
                                                                                        v0 = var5_5;
                                                                                        var8_7 = v0 ^ 87078027153642L;
                                                                                        var10_8 = v0 ^ 137437153444771L;
                                                                                        var12_9 = v0 ^ 37103067606224L;
                                                                                        var14_10 = v0 ^ 51173655529774L;
                                                                                        var16_11 = v0 ^ 42339036301574L;
                                                                                        var18_12 = v0 ^ 93588402096449L;
                                                                                        var20_13 = v0 ^ 1123000807447L;
                                                                                        var22_14 = v0 ^ 69031529875794L;
                                                                                        var24_15 = v0 ^ 24114508290876L;
                                                                                        var26_16 = v0 ^ 95987187140872L;
                                                                                        var28_17 = v0 ^ 4179746247775L;
                                                                                        var30_18 = v0 ^ 88661194441770L;
                                                                                        var32_19 = v0 ^ 135646634517984L;
                                                                                        var34_20 = v0 ^ 28113638850258L;
                                                                                        var36_21 = v0 ^ 90160928939021L;
                                                                                        var38_22 = v0 ^ 34366127333229L;
                                                                                        var40_23 = v0 ^ 88303409638140L;
                                                                                        var42_24 = v0 ^ 61821892129826L;
                                                                                        FloatState5.c(new Object[0]);
                                                                                        v1 = ZkmStringPool.a("r", (long)-7138452083972944744L, (long)var5_5);
                                                                                        v2 = new Object[1];
                                                                                        v2[0] = var38_22;
                                                                                        v3 = new Object[2];
                                                                                        v3[1] = var16_11;
                                                                                        v3[0] = GuiHelper4.a * 0.5;
                                                                                        ClientAccessor23.a(v2).k(v3);
                                                                                        var53_25 = v1;
                                                                                        
                                                                                        v4 = new Object[2];
                                                                                        v4[1] = var18_12;
                                                                                        v4[0] = GuiHelper4.a * 0.4;
                                                                                        LongState10.b(v4);
                                                                                        v5 = this.b;
                                                                                        v6 = this.c;
                                                                                        v7 = this.d;
                                                                                        v8 = this.e;
                                                                                        v9 = 15;
                                                                                        v10 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) != false ? GuiHelper4.a * 6.0 : 0.0;
                                                                                    
                                                                                        
                                                                                        v12 = new Object[8];
                                                                                        v12[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)var5_5);
                                                                                        v12[6] = var30_18;
                                                                                        v12[5] = v10;
                                                                                        v12[4] = v9;
                                                                                        v12[3] = v8;
                                                                                        v12[2] = v7;
                                                                                        v12[1] = v6;
                                                                                        v12[0] = v5;
                                                                                        FloatState5.n(v12);
                                                                                    
                                                                                        {
                                                                                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)var5_5) == false) break block99;
                                                                                            v16 = ClickGuiScreen.j.b;
                                                                                            v17 = this.b;
                                                                                            v18 = this.c;
                                                                                            v19 = this.d;
                                                                                            v20 = this.e;
                                                                                            v21 = 15;
                                                                                            v22 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) != false ? GuiHelper4.a * 6.0 : 0.0;
                                                                                        }
                                                                                        v23 = new Object[1];
                                                                                        v23[0] = var32_19;
                                                                                        var44_26 = 1.0f;
                                                                                        var45_28 = ISO88591CryptoHelper3.a.b.a(v23);
                                                                                        var46_29 = v22;
                                                                                        var48_30 = v21;
                                                                                        var49_31 = v20;
                                                                                        var51_32 = v19;
                                                                                        v24 = new Object[9];
                                                                                        v24[8] = Float.valueOf(var44_26);
                                                                                        v24[7] = var45_28;
                                                                                        v24[6] = var46_29;
                                                                                        v24[5] = var48_30;
                                                                                        v24[4] = var49_31;
                                                                                        v24[3] = var51_32;
                                                                                        v24[2] = var22_14;
                                                                                        v24[1] = v18;
                                                                                        v24[0] = v17;
                                                                                        v16.o(v24);
                                                                                    }
                                                                                    v25 = new Object[1];
                                                                                    v25[0] = var38_22;
                                                                                    v26 = new Object[1];
                                                                                    v26[0] = var38_22;
                                                                                    v27 = new Object[2];
                                                                                    v27[1] = this.g.a;
                                                                                    v27[0] = var34_20;
                                                                                    v28 = new Object[5];
                                                                                    v28[4] = var40_23;
                                                                                    v28[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                    v28[2] = this.c + GuiHelper4.a * 6.0;
                                                                                    v28[1] = this.b + this.d * 0.5 - ClientAccessor23.a(v26).f(v27) * 0.5;
                                                                                    v28[0] = this.g.a;
                                                                                    ClientAccessor23.a(v25).j(v28);
                                                                                    v29 = new Object[1];
                                                                                    v29[0] = var38_22;
                                                                                    v30 = new Object[1];
                                                                                    v30[0] = var8_7;
                                                                                    this.k = this.c + GuiHelper4.a * 12.0 + ClientAccessor23.a(v29).h(v30);
                                                                                    v31 = new Object[1];
                                                                                    v31[0] = var38_22;
                                                                                    v32 = new Object[1];
                                                                                    v32[0] = var8_7;
                                                                                    this.m = this.e - GuiHelper4.a * 48.0 - ClientAccessor23.a(v31).h(v32) * 3.0;
                                                                                    this.n = (this.m - GuiHelper4.a * 34.0) / 12.0;
                                                                                    
                                                                                    v33 = this.b + GuiHelper4.a * 12.0;
                                                                                    v34 = this.k;
                                                                                    v35 = this.d - GuiHelper4.a * 24.0;
                                                                                    v36 = this.m;
                                                                                    v37 = 15;
                                                                                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) == false) break block100;
                                                                                    v38 = GuiHelper4.a * 6.0;
                                                                                    break block101;
                                                                                
                                                                                }
                                                                                v38 = 0.0;
                                                                            }
                                                                            v40 = new Object[8];
                                                                            v40[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)var5_5);
                                                                            v40[6] = var30_18;
                                                                            v40[5] = v38;
                                                                            v40[4] = v37;
                                                                            v40[3] = v36;
                                                                            v40[2] = v35;
                                                                            v40[1] = v34;
                                                                            v40[0] = v33;
                                                                            FloatState5.n(v40);
                                                                            v41 = new Object[1];
                                                                            v41[0] = var24_15;
                                                                            var54_33 = this.a(v41);
                                                                            for (var56_34 = 0; var56_34 < Math.min(this.g.d.size(), 12); var67_37 -= GuiHelper4.a * 3.0 + GuiIcon.EXPAND_LESS.a(v42), ++var56_34) {
                                                                                block104: {
                                                                                    block102: {
                                                                                        block103: {
                                                                                            var57_47 = var56_34 + this.o;
                                                                                            var58_49 = this.b + GuiHelper4.a * 18.0;
                                                                                            var60_51 = this.k + (double)var56_34 * (this.n + GuiHelper4.a * 2.0) + GuiHelper4.a * 6.0;
                                                                                            var62_52 = this.d - GuiHelper4.a * 36.0;
                                                                                            v43 = new Object[1];
                                                                                            v43[0] = var12_9;
                                                                                            var64_35 = var60_51 + this.n * 0.5 - LongState10.a(v43) * 0.5;
                                                                                            
                                                                                            v44 = var57_47;
                                                                                        
                                                                                            {
                                                                                                var66_36 = v44 == this.q;
                                                                                            }
                                                                                            
                                                                                            v47 = var58_49;
                                                                                            v48 = var60_51;
                                                                                            v49 = var62_52;
                                                                                            v50 = this.n;
                                                                                            v51 = 15;
                                                                                            v52 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) != false ? GuiHelper4.a * 2.0 : 0.0;
                                                                                        
                                                                                            
                                                                                            v54 = var66_36 != false ? ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)var5_5) : ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var5_5);
                                                                                        
                                                                                            
                                                                                            v56 = new Object[8];
                                                                                            v56[7] = v54;
                                                                                            v56[6] = var30_18;
                                                                                            v56[5] = v52;
                                                                                            v56[4] = v51;
                                                                                            v56[3] = v50;
                                                                                            v56[2] = v49;
                                                                                            v56[1] = v48;
                                                                                            v56[0] = v47;
                                                                                            FloatState5.n(v56);
                                                                                            v57 = var66_36;
                                                                                        
                                                                                            {
                                                                                                if (!v57) break block102;
                                                                                            }
                                                                                            var67_38 = Mth.clamp((int)this.s, (int)0, (int)this.r.length());
                                                                                            var68_40 = this.r.substring(0, var67_38);
                                                                                            var69_42 = this.r.substring(var67_38);
                                                                                            var70_43 = var58_49 + GuiHelper4.a * 6.0;
                                                                                            v60 = new Object[1];
                                                                                            v60[0] = var38_22;
                                                                                            v61 = new Object[1];
                                                                                            v61[0] = var8_7;
                                                                                            var72_44 = var60_51 + this.n * 0.5 - ClientAccessor23.a(v60).h(v61) * 0.5;
                                                                                            v62 = new Object[1];
                                                                                            v62[0] = var38_22;
                                                                                            v63 = new Object[2];
                                                                                            v63[1] = var68_40;
                                                                                            v63[0] = var34_20;
                                                                                            var74_45 = ClientAccessor23.a(v62).f(v63);
                                                                                            v64 = new Object[1];
                                                                                            v64[0] = var38_22;
                                                                                            v65 = new Object[2];
                                                                                            v65[1] = "|";
                                                                                            v65[0] = var34_20;
                                                                                            var76_46 = ClientAccessor23.a(v64).f(v65);
                                                                                            
                                                                                            v66 = new Object[1];
                                                                                            v66[0] = var38_22;
                                                                                            v67 = new Object[5];
                                                                                            v67[4] = var40_23;
                                                                                            v67[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                            v67[2] = var72_44;
                                                                                            v67[1] = var70_43;
                                                                                            v67[0] = var68_40;
                                                                                            ClientAccessor23.a(v66).j(v67);
                                                                                        
                                                                                            {
                                                                                                if (System.currentTimeMillis() % 1500L >= 750L) break block103;
                                                                                            }
                                                                                            v70 = new Object[1];
                                                                                            v70[0] = var38_22;
                                                                                            v71 = new Object[5];
                                                                                            v71[4] = var40_23;
                                                                                            v71[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                            v71[2] = var72_44;
                                                                                            v71[1] = var70_43 + var74_45;
                                                                                            v71[0] = "|";
                                                                                            ClientAccessor23.a(v70).j(v71);
                                                                                        }
                                                                                        v72 = new Object[1];
                                                                                        v72[0] = var38_22;
                                                                                        v73 = new Object[5];
                                                                                        v73[4] = var40_23;
                                                                                        v73[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                        v73[2] = var72_44;
                                                                                        v73[1] = var70_43 + var74_45 + var76_46;
                                                                                        v73[0] = var69_42;
                                                                                        ClientAccessor23.a(v72).j(v73);
                                                                                        
                                                                                        break block104;
                                                                                    
                                                                                    }
                                                                                    v76 = new Object[1];
                                                                                    v76[0] = var38_22;
                                                                                    v77 = new Object[1];
                                                                                    v77[0] = var38_22;
                                                                                    v78 = new Object[1];
                                                                                    v78[0] = var8_7;
                                                                                    v79 = new Object[5];
                                                                                    v79[4] = var40_23;
                                                                                    v79[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                    v79[2] = var60_51 + this.n * 0.5 - ClientAccessor23.a(v77).h(v78) * 0.5;
                                                                                    v79[1] = var58_49 + GuiHelper4.a * 6.0;
                                                                                    v79[0] = (String)this.g.d.get(var57_47);
                                                                                    ClientAccessor23.a(v76).j(v79);
                                                                                }
                                                                                var67_37 = var58_49 + var62_52 - GuiHelper4.a * 6.0;
                                                                                v80 = new Object[1];
                                                                                v80[0] = var42_24;
                                                                                var67_37 -= GuiIcon.DELETE.a(v80);
                                                                                v81 = new Object[4];
                                                                                v81[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                v81[2] = var36_21;
                                                                                v81[1] = var64_35;
                                                                                v81[0] = var67_37;
                                                                                GuiIcon.DELETE.a(v81);
                                                                                v82 = new Object[1];
                                                                                v82[0] = var42_24;
                                                                                var67_37 -= GuiHelper4.a * 3.0 + GuiIcon.EDIT.a(v82);
                                                                                
                                                                                if (var66_36) {
                                                                                    v83 = new Object[4];
                                                                                    v83[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                    v83[2] = var36_21;
                                                                                    v83[1] = var64_35;
                                                                                    v83[0] = var67_37;
                                                                                    GuiIcon.SAVE.a(v83);
                                                                                }
                                                                            
                                                                                v86 = new Object[4];
                                                                                v86[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                v86[2] = var36_21;
                                                                                v86[1] = var64_35;
                                                                                v86[0] = var67_37;
                                                                                GuiIcon.EDIT.a(v86);
                                                                                v87 = new Object[1];
                                                                                v87[0] = var42_24;
                                                                                var67_37 -= GuiHelper4.a * 3.0 + GuiIcon.EXPAND_MORE.a(v87);
                                                                                v88 = new Object[4];
                                                                                v88[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                v88[2] = var36_21;
                                                                                v88[1] = var64_35;
                                                                                v88[0] = var67_37;
                                                                                GuiIcon.EXPAND_MORE.a(v88);
                                                                                v42 = new Object[1];
                                                                                v42[0] = var42_24;
                                                                                v89 = new Object[4];
                                                                                v89[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                                v89[2] = var36_21;
                                                                                v89[1] = var64_35;
                                                                                v89[0] = var67_37;
                                                                                GuiIcon.EXPAND_LESS.a(v89);
                                                                            }
                                                                            
                                                                            v90 = this.b + GuiHelper4.a * 12.0;
                                                                            v91 = this.k + this.m + GuiHelper4.a * 6.0;
                                                                            v92 = this.d - GuiHelper4.a * 24.0;
                                                                            v93 = new Object[1];
                                                                            v93[0] = var38_22;
                                                                            v94 = new Object[1];
                                                                            v94[0] = var8_7;
                                                                            v95 = ClientAccessor23.a(v93).h(v94) + GuiHelper4.a * 12.0;
                                                                            v96 = 15;
                                                                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) == false) break block106;
                                                                            v97 = GuiHelper4.a * 6.0;
                                                                            break block107;
                                                                        
                                                                        }
                                                                        v97 = 0.0;
                                                                    }
                                                                    v99 = new Object[8];
                                                                    v99[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)var5_5);
                                                                    v99[6] = var30_18;
                                                                    v99[5] = v97;
                                                                    v99[4] = v96;
                                                                    v99[3] = v95;
                                                                    v99[2] = v92;
                                                                    v99[1] = v91;
                                                                    v99[0] = v90;
                                                                    FloatState5.n(v99);
                                                                    v100 = new Object[1];
                                                                    v100[0] = var42_24;
                                                                    v101 = new Object[1];
                                                                    v101[0] = var38_22;
                                                                    v102 = new Object[1];
                                                                    v102[0] = var8_7;
                                                                    v103 = new Object[1];
                                                                    v103[0] = var12_9;
                                                                    v104 = new Object[4];
                                                                    v104[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                    v104[2] = var36_21;
                                                                    v104[1] = this.k + this.m + GuiHelper4.a * 12.0 + ClientAccessor23.a(v101).h(v102) * 0.5 - LongState10.a(v103) * 0.5;
                                                                    v104[0] = this.b + GuiHelper4.a * 12.0 + this.d - GuiHelper4.a * 30.0 - GuiIcon.ADD.a(v100);
                                                                    GuiIcon.ADD.a(v104);
                                                                    var56_34 = Mth.clamp((int)this.j, (int)0, (int)this.i.length());
                                                                    var57_48 = this.i.substring(0, var56_34);
                                                                    var58_50 = this.i.substring(var56_34);
                                                                    var59_53 = this.b + GuiHelper4.a * 18.0;
                                                                    v105 = new Object[1];
                                                                    v105[0] = var38_22;
                                                                    v106 = new Object[1];
                                                                    v106[0] = var8_7;
                                                                    v107 = new Object[1];
                                                                    v107[0] = var38_22;
                                                                    v108 = new Object[1];
                                                                    v108[0] = var8_7;
                                                                    var61_54 = this.k + this.m + GuiHelper4.a * 6.0 + (ClientAccessor23.a(v105).h(v106) + GuiHelper4.a * 12.0) * 0.5 - ClientAccessor23.a(v107).h(v108) * 0.5;
                                                                    v109 = new Object[1];
                                                                    v109[0] = var38_22;
                                                                    v110 = new Object[2];
                                                                    v110[1] = var57_48;
                                                                    v110[0] = var34_20;
                                                                    var63_55 = ClientAccessor23.a(v109).f(v110);
                                                                    v111 = new Object[1];
                                                                    v111[0] = var38_22;
                                                                    v112 = new Object[2];
                                                                    v112[1] = "|";
                                                                    v112[0] = var34_20;
                                                                    var65_56 = ClientAccessor23.a(v111).f(v112);
                                                                    
                                                                    v113 = new Object[1];
                                                                    v113[0] = var38_22;
                                                                    v114 = new Object[5];
                                                                    v114[4] = var40_23;
                                                                    v114[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                    v114[2] = var61_54;
                                                                    v114[1] = var59_53;
                                                                    v114[0] = var57_48;
                                                                    ClientAccessor23.a(v113).j(v114);
                                                                    v115 = this.q;
                                                                    v116 = -1;
                                                                
                                                                    {
                                                                        if (v115 != v116) break block108;
                                                                        cfr_temp_0 = System.currentTimeMillis() % 1500L - 750L;
                                                                        ** if ((cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) >= 0) goto lbl566
                                                                    }
lbl-1000:
                                                                    // 1 sources

                                                                    {
                                                                        v121 = new Object[1];
                                                                        v121[0] = var38_22;
                                                                        v122 = new Object[5];
                                                                        v122[4] = var40_23;
                                                                        v122[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                        v122[2] = var61_54;
                                                                        v122[1] = var59_53 + var63_55;
                                                                        v122[0] = "|";
                                                                        ClientAccessor23.a(v121).j(v122);
                                                                    }
                                                                }
                                                                v123 = new Object[1];
                                                                v123[0] = var38_22;
                                                                v124 = new Object[5];
                                                                v124[4] = var40_23;
                                                                v124[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                                                                v124[2] = var61_54;
                                                                v124[1] = var59_53 + var63_55 + var65_56;
                                                                v124[0] = var58_50;
                                                                ClientAccessor23.a(v123).j(v124);
                                                                
                                                                v125 = -1;
                                                            
                                                                
                                                                if (this.q != v125) break block109;
                                                            
                                                                {
                                                                    v132 = new Object[1];
                                                                    v132[0] = var38_22;
                                                                    v133 = new Object[1];
                                                                    v133[0] = var8_7;
                                                                    v134 = new Object[7];
                                                                    v134[6] = ClientAccessor23.a(v132).h(v133) + GuiHelper4.a * 12.0;
                                                                    v134[5] = this.d - GuiHelper4.a * 24.0;
                                                                    v134[4] = var28_17;
                                                                    v134[3] = this.k + this.m + GuiHelper4.a * 6.0;
                                                                    v134[2] = this.b + GuiHelper4.a * 12.0;
                                                                    v134[1] = (double)var4_4;
                                                                    v134[0] = (double)var2_3;
                                                                    if (!ClosePopup.e(v134)) break block109;
                                                                }
                                                                v135 = new Object[1];
                                                                v135[0] = var38_22;
                                                                v136 = new Object[1];
                                                                v136[0] = var8_7;
                                                                v137 = new Object[7];
                                                                v137[6] = GuiHelper4.a * 16.0;
                                                                v137[5] = GuiHelper4.a * 16.0;
                                                                v137[4] = var28_17;
                                                                v137[3] = this.k + this.m + GuiHelper4.a * 4.0 + ClientAccessor23.a(v135).h(v136) * 0.5;
                                                                v137[2] = this.b + GuiHelper4.a * 12.0 + (this.d - GuiHelper4.a * 42.0);
                                                                v137[1] = (double)var4_4;
                                                                v137[0] = (double)var2_3;
                                                                if (!ClosePopup.e(v137)) {
                                                                    ClickGuiScreen.j.o = IBeamMode.IBeam;
                                                                }
                                                            }
                                                            
                                                            if (this.p) {
                                                            }
                                                            ** GOTO lbl659
                                                        
                                                            var67_39 = "...";
                                                            
                                                            break block110;
lbl659:
                                                            // 1 sources

                                                            v139 = this.g.b.a(new Object[0]);
                                                        
                                                            
                                                            if (v139 == -1) {
                                                            }
                                                            ** GOTO lbl672
                                                        
                                                            var67_39 = " ";
                                                            
                                                            break block110;
lbl672:
                                                            // 1 sources

                                                            v142 = this.g.b.c(new Object[0]);
                                                        
                                                            
                                                            
                                                            if (!v142) break block111;
                                                        
                                                            v145 = new Object[2];
                                                            v145[1] = this.g.b.a(new Object[0]);
                                                            v145[0] = var10_8;
                                                            v146 = LongState18.a(v145);
                                                            break block112;
                                                        
                                                        }
                                                        v146 = LongState18.b(new Object[]{this.g.b.a(new Object[0])});
                                                    }
                                                    var67_39 = v146;
                                                }
                                                
                                                if (this.g.b.a(new Object[0]) != -1) break block113;
                                                v148 = new Object[1];
                                                v148[0] = var38_22;
                                                v149 = new Object[1];
                                                v149[0] = var8_7;
                                                v150 = ClientAccessor23.a(v148).h(v149) - GuiHelper4.a * 2.0;
                                                break block114;
                                            
                                            }
                                            v152 = new Object[1];
                                            v152[0] = var38_22;
                                            v153 = new Object[2];
                                            v153[1] = var67_39;
                                            v153[0] = var34_20;
                                            v150 = ClientAccessor23.a(v152).f(v153);
                                        }
                                        var68_41 = v150;
                                        v154 = new Object[1];
                                        v154[0] = var38_22;
                                        v155 = new Object[1];
                                        v155[0] = var8_7;
                                        var70_43 = ClientAccessor23.a(v154).h(v155);
                                        var72_44 = Math.max(var68_41, var70_43);
                                        
                                        v156 = this;
                                        v157 = this.b + this.d;
                                        v158 = var72_44;
                                        v159 = GuiHelper4.a;
                                        if (!(var72_44 > var68_41)) break block115;
                                    
                                        v161 = 4;
                                        break block120;
                                    }
                                    v161 = 6;
                                }
                                
                                v162 = v156.t = v157 - (v158 + v159 * (double)v161) - GuiHelper4.a * 12.0;
                                v163 = this.u = this.c + this.e - var70_43 - GuiHelper4.a * 12.0;
                                v164 = this;
                                v165 = var72_44;
                                v166 = GuiHelper4.a;
                                if (!(var72_44 > var68_41)) break block116;
                            
                                v168 = 4;
                                break block121;
                            }
                            v168 = 6;
                        }
                        
                        v164.v = v165 + v166 * (double)v168;
                        this.w = var70_43 + GuiHelper4.a * 6.0;
                        v169 = new Object[8];
                        v169[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var5_5);
                        v169[6] = var30_18;
                        v169[5] = GuiHelper4.a * 4.0;
                        v169[4] = 15;
                        v169[3] = this.w;
                        v169[2] = v164.v;
                        v169[1] = v163;
                        v169[0] = v162;
                        FloatState5.n(v169);
                        v170 = new Object[1];
                        v170[0] = var38_22;
                        v171 = ClientAccessor23.a(v170);
                        v172 = var67_39;
                        v173 = this.b + this.d;
                        v174 = var72_44;
                        v175 = GuiHelper4.a;
                        if (!(var72_44 > var68_41)) break block117;
                    
                        v177 = 4;
                        break block122;
                    }
                    v177 = 6;
                }
                v178 = new Object[5];
                v178[4] = var40_23;
                v178[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                v178[2] = this.c + this.e - var70_43 - GuiHelper4.a * 9.0;
                v178[1] = v173 - (v174 + v175 * (double)v177) * 0.5 - GuiHelper4.a * 12.0 - var68_41 / 2.0;
                v178[0] = v172;
                v171.j(v178);
                var44_27 = this.w;
                var46_29 = this.v;
                
                v179 = new Object[7];
                v179[6] = var44_27;
                v179[5] = var46_29;
                v179[4] = var28_17;
                v179[3] = this.u;
                v179[2] = this.t;
                v179[1] = (double)var4_4;
                v179[0] = (double)var2_3;
                if (ClosePopup.e(v179)) {
                    ClickGuiScreen.j.o = IBeamMode.IBeam;
                }
            
                v181 = new Object[1];
                v181[0] = var38_22;
                v182 = new Object[1];
                v182[0] = var38_22;
                v183 = new Object[2];
                v183[1] = "Bind: ";
                v183[0] = var34_20;
                v184 = new Object[5];
                v184[4] = var40_23;
                v184[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
                v184[2] = this.c + this.e - var70_43 - GuiHelper4.a * 9.0;
                v184[1] = this.t - GuiHelper4.a * 6.0 - ClientAccessor23.a(v182).f(v183);
                v184[0] = "Bind: ";
                ClientAccessor23.a(v181).j(v184);
                v185 = new Object[1];
                v185[0] = var38_22;
                v186 = new Object[2];
                v186[1] = "Close";
                v186[0] = var34_20;
                v187 = this.b + this.d * 0.5 - ClientAccessor23.a(v185).f(v186) * 0.5 - GuiHelper4.a * 3.0;
                v188 = new Object[1];
                v188[0] = var38_22;
                v189 = new Object[1];
                v189[0] = var8_7;
                v190 = this.c + this.e - ClientAccessor23.a(v188).h(v189) - GuiHelper4.a * 12.0;
                v191 = new Object[1];
                v191[0] = var38_22;
                v192 = new Object[2];
                v192[1] = "Close";
                v192[0] = var34_20;
                v193 = ClientAccessor23.a(v191).f(v192) + GuiHelper4.a * 6.0;
                v194 = new Object[1];
                v194[0] = var38_22;
                v195 = new Object[1];
                v195[0] = var8_7;
                
                v196 = ClientAccessor23.a(v194).h(v195) + GuiHelper4.a * 6.0;
                v197 = 15;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var5_5) == false) break block118;
                v198 = GuiHelper4.a * 6.0;
                break block119;
            
            }
            v198 = 0.0;
        }
        v200 = new Object[8];
        v200[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var5_5);
        v200[6] = var30_18;
        v200[5] = v198;
        v200[4] = v197;
        v200[3] = v196;
        v200[2] = v193;
        v200[1] = v190;
        v200[0] = v187;
        FloatState5.n(v200);
        v201 = new Object[1];
        v201[0] = var38_22;
        v202 = new Object[1];
        v202[0] = var38_22;
        v203 = new Object[2];
        v203[1] = "Close";
        v203[0] = var34_20;
        v204 = new Object[1];
        v204[0] = var38_22;
        v205 = new Object[1];
        v205[0] = var8_7;
        v206 = new Object[5];
        v206[4] = var40_23;
        v206[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var5_5);
        v206[2] = this.c + this.e - ClientAccessor23.a(v204).h(v205) - GuiHelper4.a * 9.0;
        v206[1] = this.b + this.d * 0.5 - ClientAccessor23.a(v202).f(v203) * 0.5;
        v206[0] = "Close";
        ClientAccessor23.a(v201).j(v206);
        v207 = new Object[1];
        v207[0] = var26_16;
        FloatState5.d(v207);
        v208 = new Object[1];
        v208[0] = var38_22;
        v209 = new Object[1];
        v209[0] = var14_10;
        ClientAccessor23.a(v208).n(v209);
        v210 = new Object[1];
        v210[0] = var20_13;
        LongState10.d(v210);
    }

    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            long l;
            int n;
            double d;
            double d2;
            block3: {
                d2 = (Double)objectArray[0];
                long l2 = (Long)objectArray[1];
                d = (Double)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x33D12717C883L;
                long l5 = l3 ^ 0x7E4DC576387EL;
                long l6 = l3 ^ 0xC72BA452786L;
                l = l3 ^ 0L;
                long l7 = l3 ^ 0x530A22B3250FL;
                long l8 = l3 ^ 0x62C195F3B34CL;
                long l9 = l3 ^ 0x7C85912C1C36L;
                long l10 = l3 ^ 0x49FED94F0164L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1094829742150311751L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.e;
                objectArray2[5] = this.d;
                objectArray2[4] = l5;
                objectArray2[3] = this.c;
                objectArray2[2] = this.b;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl = ClosePopup.e(objectArray2);
                if (callSite != false) break block2;
                if (!bl) break block3;
            
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l8;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l10;
                objectArray4[1] = true;
                objectArray4[0] = GuiHelper4.a * 0.5;
                ClientAccessor23.a(objectArray3).j(objectArray4);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = GuiHelper4.a * 0.4;
                objectArray5[0] = l4;
                LongState10.c(objectArray5);
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n;
                objectArray6[2] = l6;
                objectArray6[1] = d;
                objectArray6[0] = d2;
                boolean bl2 = this.f(objectArray6);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l8;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l7;
                ClientAccessor23.a(objectArray7).n(objectArray8);
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l9;
                LongState10.d(objectArray9);
                return bl2;
            }
            Object[] objectArray10 = new Object[4];
            objectArray10[3] = n;
            objectArray10[2] = d;
            objectArray10[1] = l;
            objectArray10[0] = d2;
            bl = super.a(objectArray10);
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        var3_2 = (Double)var1_1[0];
        var5_3 = (Double)var1_1[1];
        var7_4 = (Long)var1_1[2];
        var2_5 = (Integer)var1_1[3];
        v0 = var7_4 = ClosePopup.x ^ var7_4;
        var9_6 = v0 ^ 32463522387145L;
        var11_7 = v0 ^ 112588023470778L;
        var13_8 = v0 ^ 126488220412147L;
        var15_9 = v0 ^ 89583388872828L;
        var17_10 = v0 ^ 82623781993201L;
        var19_11 = v0 ^ 85717121751886L;
        var21_12 = v0 ^ 139764756032344L;
        var23_13 = v0 ^ 117162038751233L;
        var25_14 = v0 ^ 111879964085502L;
        var27_15 = ZkmStringPool.a("r", (long)-7491516663354230072L, (long)var7_4);
        
        v1 = new Object[1];
        v1[0] = var19_11;
        v2 = new Object[2];
        v2[1] = "Close";
        v2[0] = var17_10;
        v3 = new Object[1];
        v3[0] = var19_11;
        v4 = new Object[1];
        v4[0] = var9_6;
        v5 = new Object[1];
        v5[0] = var19_11;
        v6 = new Object[2];
        v6[1] = "Close";
        v6[0] = var17_10;
        v7 = new Object[1];
        v7[0] = var19_11;
        v8 = new Object[1];
        v8[0] = var9_6;
        v9 = new Object[7];
        v9[6] = ClientAccessor23.a(v7).h(v8) + GuiHelper4.a * 6.0;
        v9[5] = ClientAccessor23.a(v5).f(v6) + GuiHelper4.a * 6.0;
        v9[4] = var15_9;
        v9[3] = this.c + this.e - ClientAccessor23.a(v3).h(v4) - GuiHelper4.a * 12.0;
        v9[2] = this.b + this.d * 0.5 - ClientAccessor23.a(v1).f(v2) * 0.5 - GuiHelper4.a * 3.0;
        v9[1] = var5_3;
        v9[0] = var3_2;
        v10 = ClosePopup.e(v9);
        if (!v10) ** GOTO lbl83
        ** GOTO lbl67
    
        
        if (!v16) ** GOTO lbl-1000
        ** GOTO lbl236
    
lbl-1000:
        // 1 sources

        {
            block125: {
                v19 = new Object[1];
                v19[0] = var19_11;
                v20 = new Object[1];
                v20[0] = var9_6;
                v21 = new Object[7];
                v21[6] = GuiHelper4.a * 16.0;
                v21[5] = GuiHelper4.a * 16.0;
                v21[4] = var15_9;
                v21[3] = this.k + this.m + GuiHelper4.a * 4.0 + ClientAccessor23.a(v19).h(v20) * 0.5;
                v21[2] = this.b + GuiHelper4.a * 12.0 + (this.d - GuiHelper4.a * 42.0);
                v21[1] = var5_3;
                v21[0] = var3_2;
                v22 = ClosePopup.e(v21);
                
                
                if (v22) {
                }
                ** GOTO lbl162
            
                v24 = this.i.length();
                ** GOTO lbl142
            
                
                
                if (v30 == false) return true;
            
                v33 = this.p;
                ** GOTO lbl192
            
            }
            
            
            if (var2_5 != 0) return true;
        
            v39 = BooleanState6.a;
            ** GOTO lbl219
        
lbl236:
            // 2 sources

            for (var28_16 = 0; var28_16 < Math.min(this.g.d.size(), 12); ++var28_16) {
                block132: {
                    block130: {
                        block131: {
                            block128: {
                                block129: {
                                    block126: {
                                        block127: {
                                            var29_17 = var28_16 + this.o;
                                            var30_18 = this.b + GuiHelper4.a * 18.0;
                                            var32_19 = this.k + (double)var28_16 * (this.n + GuiHelper4.a * 2.0) + GuiHelper4.a * 6.0;
                                            var34_20 = this.d - GuiHelper4.a * 36.0;
                                            v44 = new Object[1];
                                            v44[0] = var13_8;
                                            var36_21 = var32_19 + this.n * 0.5 - LongState10.a(v44) * 0.5;
                                            v45 = new Object[1];
                                            v45[0] = var13_8;
                                            var38_22 = LongState10.a(v45);
                                            var40_23 = var30_18 + var34_20 - GuiHelper4.a * 6.0;
                                            v46 = new Object[1];
                                            v46[0] = var23_13;
                                            var42_24 = var40_23 - GuiIcon.DELETE.a(v46);
                                            
                                            v47 = new Object[1];
                                            v47[0] = var23_13;
                                            v48 = new Object[7];
                                            v48[6] = var38_22;
                                            v48[5] = GuiIcon.DELETE.a(v47);
                                            v48[4] = var15_9;
                                            v48[3] = var36_21;
                                            v48[2] = var42_24;
                                            v48[1] = var5_3;
                                            v48[0] = var3_2;
                                            v49 = ClosePopup.e(v48);
                                            ** GOTO lbl279
                                        
                                            
                                            if (v57 > v59) {
                                                // empty if block
                                            }
                                        
                                        }
                                        this.g.d.remove(var29_17);
                                        ClosePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                        return true;
                                    }
                                    v62 = new Object[1];
                                    v62[0] = var23_13;
                                    var44_25 = var42_24 - GuiHelper4.a * 3.0 - GuiIcon.EDIT.a(v62);
                                    
                                    v63 = new Object[1];
                                    v63[0] = var23_13;
                                    v64 = new Object[7];
                                    v64[6] = var38_22;
                                    v64[5] = GuiIcon.EDIT.a(v63);
                                    v64[4] = var15_9;
                                    v64[3] = var36_21;
                                    v64[2] = var44_25;
                                    v64[1] = var5_3;
                                    v64[0] = var3_2;
                                    if (!ClosePopup.e(v64)) break block128;
                                    ** GOTO lbl355
                                
                                    v72.s = this.r.length();
                                }
                                ClosePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                return true;
                            }
                            v74 = new Object[1];
                            v74[0] = var23_13;
                            var46_26 = var44_25 - GuiHelper4.a * 3.0 - GuiIcon.EXPAND_MORE.a(v74);
                            
                            v75 = new Object[1];
                            v75[0] = var23_13;
                            v76 = new Object[7];
                            v76[6] = var38_22;
                            v76[5] = GuiIcon.EXPAND_MORE.a(v75);
                            v76[4] = var15_9;
                            v76[3] = var36_21;
                            v76[2] = var46_26;
                            v76[1] = var5_3;
                            v76[0] = var3_2;
                            if (!ClosePopup.e(v76)) break block130;
                            ** GOTO lbl420
                        
                            if (v88 == v89) {
                                this.q = var29_17;
                            }
                        }
                        ClosePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        return true;
                    }
                    v91 = new Object[1];
                    v91[0] = var23_13;
                    var48_27 = var46_26 - GuiHelper4.a * 3.0 - GuiIcon.EXPAND_LESS.a(v91);
                    
                    
                    v92 = new Object[1];
                    v92[0] = var23_13;
                    v93 = new Object[7];
                    v93[6] = var38_22;
                    v93[5] = GuiIcon.EXPAND_LESS.a(v92);
                    v93[4] = var15_9;
                    v93[3] = var36_21;
                    v93[2] = var48_27;
                    v93[1] = var5_3;
                    v93[0] = var3_2;
                    if (!ClosePopup.e(v93)) continue;
                
                    v95 = var29_17;
                    ** GOTO lbl502
                
                    if (v105 == v106) {
                        this.q = var29_17;
                    }
                }
                ClosePopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            ** try [egrp 53[TRYBLOCK] [84 : 2166->2350)] { 
lbl544:
            // 1 sources

            return true;
        }
lbl545:
        // 1 sources

        catch (MatchException v108) {
            throw ZkmStringPool.a("r", (Object)v108, (long)-7468352632956803883L, (long)var7_4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean c(Object[] objectArray) {
        boolean bl;
        block5: {
            long l;
            double d;
            double d2;
            double d3;
            block6: {
                d3 = (Double)objectArray[0];
                long l2 = (Long)objectArray[1];
                d2 = (Double)objectArray[2];
                d = (Double)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x10EB98212FDAL;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1771589758769809635L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.m;
                objectArray2[5] = this.d - GuiHelper4.a * 24.0;
                objectArray2[4] = l4;
                objectArray2[3] = this.k;
                objectArray2[2] = this.b + GuiHelper4.a * 12.0;
                objectArray2[1] = d2;
                objectArray2[0] = d3;
                bl = ClosePopup.e(objectArray2);
                if (callSite != false) break block5;
            
                {
                    if (!bl) break block6;
                }
                this.o = (int)Mth.clamp((double)((double)this.o - d), (double)0.0, (double)Mth.clamp((int)(this.g.d.size() - 12), (int)0, (int)this.g.d.size()));
                return true;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = d;
            objectArray3[2] = d2;
            objectArray3[1] = l;
            objectArray3[0] = d3;
            bl = super.c(objectArray3);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @NONE, blocks:[112, 119, 91, 92, 93, 94, 111] lbl253 : CommentStatement: empty catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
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
    @Override
    public void d(Object[] objectArray) {
        ClosePopup closePopup;
        block7: {
            char c;
            block8: {
                long l = (Long)objectArray[0];
                c = ((Integer)objectArray[1]).intValue();
                CallSite callSite = ZkmStringPool.a("r", (long)-511857635420825051L, (long)l);
                
                closePopup = this;
                if (callSite == false) break block7;
            
                {
                    if (closePopup.q < 0) break block8;
                }
                this.r = this.r.substring(0, this.s) + c + this.r.substring(this.s);
                ++this.s;
                return;
            }
            this.i = this.i.substring(0, this.j) + c + this.i.substring(this.j);
            closePopup = this;
        }
        ++closePopup.j;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block22: {
            var2_2 = (Long)var1_1[0];
            var2_2 = ClosePopup.x ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)-3606811344034521723L, (long)var2_2);
            
            v0 = this;
        
            {
                if (v0.q < 0) break block22;
                ** if (this.q >= this.g.d.size()) goto lbl35
            }
lbl-1000:
            // 1 sources

            {
                if (this.r.length() > 0) {
                    this.g.d.set(this.q, this.r);
                } else {
                    this.g.d.remove(this.q);
                }
            }
        }
        this.q = -1;
        this.r = "";
        this.s = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$keyPressed$0(int var1_1) {
        var2_2 = ClosePopup.x ^ 20349917189275L;
        var4_3 = var2_2 ^ 118259415410202L;
        var7_4 = (char)var1_1;
        var6_5 = ZkmStringPool.a("r", (long)-7044918564985418164L, (long)var2_2);
        
        v0 = var7_4;
    
        {
            if (v0 != '\n') ** GOTO lbl30
        }
        
        
        if (this.i.length() <= 0) return;
    
        this.g.d.add(this.i);
    
        
        this.i = "";
        this.j = 0;
        return;
lbl30:
        // 1 sources

        v5 = new Object[2];
        v5[1] = (int)var7_4;
        v5[0] = var4_3;
        this.d(v5);
        return;
    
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

