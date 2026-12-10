/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent133;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.popups.ManageProxiesPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AddPopup
extends ClientComponent33 {
    private static final String[] g;
    private final OptionBaseSubclass2 h;
    private final ClientComponent133 i;
    private final boolean j;
    private final String[] k;
    private int m;
    private boolean n;
    private static final long o;
    private static final Map r;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AddPopup(ClientComponent133 clientComponent133, long l, short s, OptionBaseSubclass2 optionBaseSubclass2, boolean bl) {
        String string;
        block28: {
            ClientComponent133 clientComponent1332;
            block24: {
                block25: {
                    String string2;
                    CallSite callSite;
                    long l2;
                    block27: {
                        ClientComponent133 clientComponent1333;
                        block22: {
                            block23: {
                                String string3;
                                block26: {
                                    block21: {
                                        int n;
                                        block20: {
                                            String string4;
                                            block19: {
                                                l2 = (l << 16 | (long)s << 48 >>> 48) ^ o;
                                                long l3 = l2 ^ 0x65E2BEBF291BL;
                                                callSite = ZkmStringPool.a("r", (long)-6677006371305045610L, (long)l2);
                                                double d = 0.3;
                                                double d2 = 0.26;
                                                String string5 = bl ? "Add Proxy" : "Edit Proxy";
                                                super(l3, string5, d2, d);
                                                this.k = new String[4];
                                                this.m = -1;
                                                this.n = false;
                                                this.i = clientComponent133;
                                                this.h = optionBaseSubclass2;
                                                this.j = bl;
                                                ClientComponent133 clientComponent1334 = clientComponent133;
                                                if (callSite != false) {
                                                    block18: {
                                                        try {
                                                            if (clientComponent1334.a != null) break block18;
                                                            string4 = "";
                                                            break block19;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l2);
                                                        }
                                                    }
                                                    clientComponent1334 = clientComponent133;
                                                }
                                                string4 = clientComponent1334.a;
                                            }
                                            try {
                                                this.k[0] = string4;
                                                String[] stringArray = this.k;
                                                int n2 = 1;
                                                n = clientComponent133.b;
                                                if (callSite == false) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l2);
                                                }
                                                catch (NumberFormatException numberFormatException2) {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-6765673688153081105L, (long)l2);
                                                }
                                            }
                                            {
                                                if (n <= 0) break block21;
                                            }
                                            n = clientComponent133.b;
                                        }
                                        string3 = Integer.toString(n);
                                        break block26;
                                    }
                                    string3 = "";
                                }
                                try {
                                    stringArray[n2] = string3;
                                    String[] stringArray = this.k;
                                    int n = 2;
                                    clientComponent1333 = clientComponent133;
                                    if (callSite == false) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l2);
                                    }
                                    catch (NumberFormatException numberFormatException3) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-6765673688153081105L, (long)l2);
                                    }
                                }
                                {
                                    if (clientComponent1333.d != null) break block23;
                                }
                                string2 = "";
                                break block27;
                            }
                            clientComponent1333 = clientComponent133;
                        }
                        string2 = clientComponent1333.d;
                    }
                    try {
                        stringArray[n] = string2;
                        String[] stringArray = this.k;
                        int n = 3;
                        clientComponent1332 = clientComponent133;
                        if (callSite == false) break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-6765673688153081105L, (long)l2);
                        }
                        catch (NumberFormatException numberFormatException4) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)-6765673688153081105L, (long)l2);
                        }
                    }
                    {
                        if (clientComponent1332.e != null) break block25;
                    }
                    string = "";
                    break block28;
                }
                clientComponent1332 = clientComponent133;
            }
            string = clientComponent1332.e;
        }
        stringArray[n] = string;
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
        block68: {
            block67: {
                block66: {
                    block65: {
                        block69: {
                            block59: {
                                block58: {
                                    block57: {
                                        var2_2 = (GuiGraphicsExtractor)var1_1[0];
                                        var3_3 = (Integer)var1_1[1];
                                        var6_4 = (Integer)var1_1[2];
                                        var4_5 = (Long)var1_1[3];
                                        var7_6 = ((Float)var1_1[4]).floatValue();
                                        v0 = var4_5;
                                        var8_7 = v0 ^ 87078027153642L;
                                        var10_8 = v0 ^ 69031529875794L;
                                        var12_9 = v0 ^ 95987187140872L;
                                        var14_10 = v0 ^ 4179746247775L;
                                        var16_11 = v0 ^ 88661194441770L;
                                        var18_12 = v0 ^ 135646634517984L;
                                        var20_13 = v0 ^ 28113638850258L;
                                        var22_14 = v0 ^ 51173655529774L;
                                        var24_15 = v0 ^ 34366127333229L;
                                        var26_16 = v0 ^ 88303409638140L;
                                        var28_17 = v0 ^ 42339036301574L;
                                        FloatState5.c(new Object[0]);
                                        v1 = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)var4_5);
                                        v2 = new Object[1];
                                        v2[0] = var24_15;
                                        v3 = new Object[2];
                                        v3[1] = var28_17;
                                        v3[0] = GuiHelper4.a * 0.6;
                                        ClientAccessor23.a(v2).k(v3);
                                        var39_18 = v1;
                                        v4 = new Object[1];
                                        v4[0] = var24_15;
                                        v5 = new Object[1];
                                        v5[0] = var8_7;
                                        var40_19 = ClientAccessor23.a(v4).h(v5);
                                        try {
                                            v6 = this;
                                        }
                                        catch (NumberFormatException v7) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v7, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v8) {
                                                throw ZkmStringPool.a("r", (Object)v8, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                        {
                                            if (v6.n) break block57;
                                        }
                                        v9 = new Object[1];
                                        v9[0] = var40_19;
                                        this.e = this.c(v9);
                                        this.c = (double)AddPopup.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
                                        this.n = true;
                                    }
                                    try {
                                        v10 = this.b;
                                        v11 = this.c;
                                        v12 = this.d;
                                        v13 = this.e;
                                        v14 = 15;
                                        v15 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? GuiHelper4.a * 6.0 : 0.0;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw ZkmStringPool.a("r", (Object)v16, (long)-7104878897577359982L, (long)var4_5);
                                    }
                                    try {
                                        v17 = new Object[8];
                                        v17[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)var4_5);
                                        v17[6] = var16_11;
                                        v17[5] = v15;
                                        v17[4] = v14;
                                        v17[3] = v13;
                                        v17[2] = v12;
                                        v17[1] = v11;
                                        v17[0] = v10;
                                        FloatState5.n(v17);
                                        v18 = ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)var4_5);
                                    }
                                    catch (NumberFormatException v19) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v19, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        catch (NumberFormatException v20) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v20, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v21) {
                                                throw ZkmStringPool.a("r", (Object)v21, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                    }
                                    {
                                        if (v18 == false) break block58;
                                        v22 = ClickGuiScreen.j.b;
                                        v23 = this.b;
                                        v24 = this.c;
                                        v25 = this.d;
                                        v26 = this.e;
                                        v27 = 15;
                                        v28 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? GuiHelper4.a * 6.0 : 0.0;
                                    }
                                    v29 = new Object[1];
                                    v29[0] = var18_12;
                                    var30_20 = 1.0f;
                                    var31_21 = ISO88591CryptoHelper3.a.b.a(v29);
                                    var32_22 = v28;
                                    var34_23 = v27;
                                    var35_24 = v26;
                                    var37_25 = v25;
                                    v30 = new Object[9];
                                    v30[8] = Float.valueOf(var30_20);
                                    v30[7] = var31_21;
                                    v30[6] = var32_22;
                                    v30[5] = var34_23;
                                    v30[4] = var35_24;
                                    v30[3] = var37_25;
                                    v30[2] = var10_8;
                                    v30[1] = v24;
                                    v30[0] = v23;
                                    v22.o(v30);
                                }
                                v31 = new Object[1];
                                v31[0] = var24_15;
                                v32 = new Object[1];
                                v32[0] = var24_15;
                                v33 = new Object[2];
                                v33[1] = this.a;
                                v33[0] = var20_13;
                                v34 = new Object[5];
                                v34[4] = var26_16;
                                v34[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                v34[2] = this.c + GuiHelper4.a * 6.0;
                                v34[1] = this.b + this.d * 0.5 - ClientAccessor23.a(v32).f(v33) * 0.5;
                                v34[0] = this.a;
                                ClientAccessor23.a(v31).j(v34);
                                try {
                                    if (System.currentTimeMillis() % 1500L >= 750L) break block59;
                                }
                                catch (NumberFormatException v35) {
                                    throw ZkmStringPool.a("r", (Object)v35, (long)-7104878897577359982L, (long)var4_5);
                                }
                                v36 = true;
                                break block69;
                            }
                            v36 = false;
                        }
                        var42_26 = v36;
                        for (var43_27 = 0; var43_27 < 4; ++var43_27) {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            block60: {
                                                v37 = new Object[2];
                                                v37[1] = var40_19;
                                                v37[0] = var43_27;
                                                var44_29 = this.a(v37);
                                                var45_31 = var44_29[0];
                                                var47_32 = var44_29[1];
                                                var49_33 = var44_29[2];
                                                var51_34 = var44_29[3];
                                                try {
                                                    v38 = new Object[1];
                                                    v38[0] = var24_15;
                                                    v39 = new Object[5];
                                                    v39[4] = var26_16;
                                                    v39[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                                    v39[2] = var47_32 + var51_34 * 0.5 - var40_19 * 0.5;
                                                    v39[1] = this.b + GuiHelper4.a * 8.0;
                                                    v39[0] = AddPopup.g[var43_27];
                                                    ClientAccessor23.a(v38).j(v39);
                                                }
                                                catch (NumberFormatException v40) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v40, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                    catch (NumberFormatException v41) {
                                                        throw ZkmStringPool.a("r", (Object)v41, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                }
                                                {
                                                    v42 = var45_31;
                                                    v43 = var47_32;
                                                    v44 = var49_33;
                                                    v45 = var51_34;
                                                    v46 = 15;
                                                    v47 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? GuiHelper4.a * 4.0 : 0.0;
                                                }
                                                try {
                                                    v48 = new Object[8];
                                                    v48[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)var4_5);
                                                    v48[6] = var16_11;
                                                    v48[5] = v47;
                                                    v48[4] = v46;
                                                    v48[3] = v45;
                                                    v48[2] = v44;
                                                    v48[1] = v43;
                                                    v48[0] = v42;
                                                    FloatState5.n(v48);
                                                    v49 = var43_27 == 3 ? "*".repeat(this.k[var43_27].length()) : this.k[var43_27];
                                                }
                                                catch (NumberFormatException v50) {
                                                    throw ZkmStringPool.a("r", (Object)v50, (long)-7104878897577359982L, (long)var4_5);
                                                }
                                                var53_35 = v49;
                                                try {
                                                    v51 = var53_35;
                                                    v52 = var43_27;
                                                }
                                                catch (NumberFormatException v53) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v53, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                    catch (NumberFormatException v54) {
                                                        throw ZkmStringPool.a("r", (Object)v54, (long)-7104878897577359982L, (long)var4_5);
                                                    }
                                                }
                                                {
                                                    if (v52 != this.m) break block60;
                                                }
                                                try {
                                                    if (!var42_26) break block60;
                                                    v55 = "|";
                                                    break block61;
                                                }
                                                catch (NumberFormatException v56) {
                                                    throw ZkmStringPool.a("r", (Object)v56, (long)-7104878897577359982L, (long)var4_5);
                                                }
                                            }
                                            v55 = "";
                                        }
                                        var54_36 = v51 + v55;
                                        var55_37 = var45_31 + GuiHelper4.a * 4.0;
                                        var57_38 = var47_32 + var51_34 * 0.5 - var40_19 * 0.5;
                                        try {
                                            if (this.k[var43_27].isEmpty()) {
                                            }
                                            ** GOTO lbl294
                                        }
                                        catch (NumberFormatException v57) {
                                            throw ZkmStringPool.a("r", (Object)v57, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        try {
                                            v58 = this.m;
                                        }
                                        catch (NumberFormatException v59) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v59, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            catch (NumberFormatException v60) {
                                                throw ZkmStringPool.a("r", (Object)v60, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                        }
                                        {
                                            if (var43_27 == v58) ** GOTO lbl294
                                        }
                                        try {
                                            try {
                                                if (var43_27 != 2) {
                                                }
                                                ** GOTO lbl270
                                            }
                                            catch (NumberFormatException v61) {
                                                throw ZkmStringPool.a("r", (Object)v61, (long)-7104878897577359982L, (long)var4_5);
                                            }
                                            v62 = var43_27;
                                            v63 = 3;
                                        }
                                        catch (NumberFormatException v64) {
                                            throw ZkmStringPool.a("r", (Object)v64, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                        try {
                                            if (v62 != v63) break block62;
lbl270:
                                            // 2 sources

                                            v65 = "optional";
                                            break block63;
                                        }
                                        catch (NumberFormatException v66) {
                                            throw ZkmStringPool.a("r", (Object)v66, (long)-7104878897577359982L, (long)var4_5);
                                        }
                                    }
                                    v65 = "required";
                                }
                                var59_39 = v65;
                                try {
                                    v67 = new Object[1];
                                    v67[0] = var24_15;
                                    v68 = new Object[5];
                                    v68[4] = var26_16;
                                    v68[3] = ISO88591CryptoHelper3.L;
                                    v68[2] = var57_38;
                                    v68[1] = var55_37;
                                    v68[0] = var59_39;
                                    ClientAccessor23.a(v67).j(v68);
                                    break block64;
lbl294:
                                    // 2 sources

                                    v69 = new Object[1];
                                    v69[0] = var24_15;
                                    v70 = new Object[5];
                                    v70[4] = var26_16;
                                    v70[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
                                    v70[2] = var57_38;
                                    v70[1] = var55_37;
                                    v70[0] = var54_36;
                                    ClientAccessor23.a(v69).j(v70);
                                }
                                catch (NumberFormatException v71) {
                                    throw ZkmStringPool.a("r", (Object)v71, (long)-7104878897577359982L, (long)var4_5);
                                }
                            }
                            try {
                                v72 = new Object[7];
                                v72[6] = var51_34;
                                v72[5] = var49_33;
                                v72[4] = var14_10;
                                v72[3] = var47_32;
                                v72[2] = var45_31;
                                v72[1] = (double)var6_4;
                                v72[0] = (double)var3_3;
                                if (!AddPopup.e(v72)) continue;
                                ClickGuiScreen.j.o = IBeamMode.IBeam;
                                continue;
                            }
                            catch (NumberFormatException v73) {
                                throw ZkmStringPool.a("r", (Object)v73, (long)-7104878897577359982L, (long)var4_5);
                            }
                        }
                        try {
                            if (!this.j) break block65;
                            v74 = "Add";
                            break block66;
                        }
                        catch (NumberFormatException v75) {
                            throw ZkmStringPool.a("r", (Object)v75, (long)-7104878897577359982L, (long)var4_5);
                        }
                    }
                    v74 = "Save";
                }
                var43_28 = v74;
                var44_30 = var40_19 + GuiHelper4.a * 6.0;
                v76 = new Object[1];
                v76[0] = var40_19;
                var46_40 = this.b(v76);
                v77 = new Object[1];
                v77[0] = var24_15;
                v78 = new Object[2];
                v78[1] = "Cancel";
                v78[0] = var20_13;
                var48_41 = ClientAccessor23.a(v77).f(v78) + GuiHelper4.a * 6.0;
                v79 = new Object[1];
                v79[0] = var24_15;
                v80 = new Object[2];
                v80[1] = var43_28;
                v80[0] = var20_13;
                var50_42 = ClientAccessor23.a(v79).f(v80) + GuiHelper4.a * 6.0;
                try {
                    v81 = this.b + this.d * 0.25 - var48_41 * 0.5;
                    v82 = var46_40;
                    v83 = var48_41;
                    v84 = var44_30;
                    v85 = 15;
                    v86 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) != false ? GuiHelper4.a * 6.0 : 0.0;
                }
                catch (NumberFormatException v87) {
                    throw ZkmStringPool.a("r", (Object)v87, (long)-7104878897577359982L, (long)var4_5);
                }
                try {
                    v88 = new Object[8];
                    v88[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var4_5);
                    v88[6] = var16_11;
                    v88[5] = v86;
                    v88[4] = v85;
                    v88[3] = v84;
                    v88[2] = v83;
                    v88[1] = v82;
                    v88[0] = v81;
                    FloatState5.n(v88);
                    v89 = this.b + this.d * 0.75 - var50_42 * 0.5;
                    v90 = var46_40;
                    v91 = var50_42;
                    v92 = var44_30;
                    v93 = 15;
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)var4_5) == false) break block67;
                    v94 = GuiHelper4.a * 6.0;
                    break block68;
                }
                catch (NumberFormatException v95) {
                    throw ZkmStringPool.a("r", (Object)v95, (long)-7104878897577359982L, (long)var4_5);
                }
            }
            v94 = 0.0;
        }
        v96 = new Object[8];
        v96[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7150375549796519377L, (long)var4_5);
        v96[6] = var16_11;
        v96[5] = v94;
        v96[4] = v93;
        v96[3] = v92;
        v96[2] = v91;
        v96[1] = v90;
        v96[0] = v89;
        FloatState5.n(v96);
        v97 = new Object[1];
        v97[0] = var24_15;
        v98 = new Object[1];
        v98[0] = var24_15;
        v99 = new Object[2];
        v99[1] = "Cancel";
        v99[0] = var20_13;
        v100 = new Object[5];
        v100[4] = var26_16;
        v100[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
        v100[2] = var46_40 + var44_30 * 0.5 - var40_19 * 0.5;
        v100[1] = this.b + this.d * 0.25 - ClientAccessor23.a(v98).f(v99) * 0.5;
        v100[0] = "Cancel";
        ClientAccessor23.a(v97).j(v100);
        v101 = new Object[1];
        v101[0] = var24_15;
        v102 = new Object[1];
        v102[0] = var24_15;
        v103 = new Object[2];
        v103[1] = var43_28;
        v103[0] = var20_13;
        v104 = new Object[5];
        v104[4] = var26_16;
        v104[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)var4_5);
        v104[2] = var46_40 + var44_30 * 0.5 - var40_19 * 0.5;
        v104[1] = this.b + this.d * 0.75 - ClientAccessor23.a(v102).f(v103) * 0.5;
        v104[0] = var43_28;
        ClientAccessor23.a(v101).j(v104);
        v105 = new Object[1];
        v105[0] = var12_9;
        FloatState5.d(v105);
        v106 = new Object[1];
        v106[0] = var24_15;
        v107 = new Object[1];
        v107[0] = var22_14;
        ClientAccessor23.a(v106).n(v107);
    }

    private double a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return this.c + GuiHelper4.a * 6.0 + d + GuiHelper4.a * 6.0;
    }

    private double[] a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = d + GuiHelper4.a * 4.0;
        double d3 = GuiHelper4.a * 4.0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        double d4 = this.a(objectArray2) + (double)n * (d2 + d3);
        double d5 = this.b + this.d * 0.3;
        double d6 = this.b + this.d - GuiHelper4.a * 8.0 - d5;
        return new double[]{d5, d4, d6, d2};
    }

    private double b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = d + GuiHelper4.a * 4.0;
        double d3 = GuiHelper4.a * 4.0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        return this.a(objectArray2) + 4.0 * d2 + 3.0 * d3 + GuiHelper4.a * 8.0;
    }

    private double c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        return this.b(objectArray2) - this.c + (d + GuiHelper4.a * 6.0) + GuiHelper4.a * 8.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l;
        int n;
        double d;
        double d2;
        block23: {
            long l2;
            long l3;
            block26: {
                block25: {
                    double d3;
                    double d4;
                    double d5;
                    long l4;
                    long l5;
                    long l6;
                    block24: {
                        boolean bl;
                        String string;
                        d2 = (Double)objectArray[0];
                        l6 = (Long)objectArray[1];
                        d = (Double)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l7 = l6;
                        long l8 = l7 ^ 0x32B287DC3CCBL;
                        long l9 = l7 ^ 0x6F6C367D02EBL;
                        l5 = l7 ^ 0x7E4DC576387EL;
                        l4 = l7 ^ 0x307E1061F3FDL;
                        long l10 = l7 ^ 0x64115E4892F3L;
                        l = l7 ^ 0L;
                        l3 = l7 ^ 0x530A22B3250FL;
                        l2 = l7 ^ 0x62C195F3B34CL;
                        long l11 = l7 ^ 0x49FED94F0164L;
                        long l12 = l7 ^ 0x4AF512E024FCL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)l6);
                        try {
                            Object[] objectArray2 = new Object[7];
                            objectArray2[6] = this.e;
                            objectArray2[5] = this.d;
                            objectArray2[4] = l5;
                            objectArray2[3] = this.c;
                            objectArray2[2] = this.b;
                            objectArray2[1] = d;
                            objectArray2[0] = d2;
                            if (!AddPopup.e(objectArray2)) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l2;
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = l11;
                        objectArray4[1] = true;
                        objectArray4[0] = GuiHelper4.a * 0.6;
                        ClientAccessor23.a(objectArray3).j(objectArray4);
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l2;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l8;
                        double d6 = ClientAccessor23.a(objectArray5).h(objectArray6);
                        for (int i = 0; i < 4; ++i) {
                            boolean bl2;
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = d6;
                            objectArray7[0] = i;
                            double[] dArray = this.a(objectArray7);
                            try {
                                try {
                                    Object[] objectArray8 = new Object[7];
                                    objectArray8[6] = dArray[3];
                                    objectArray8[5] = dArray[2];
                                    objectArray8[4] = l5;
                                    objectArray8[3] = dArray[1];
                                    objectArray8[2] = dArray[0];
                                    objectArray8[1] = d;
                                    objectArray8[0] = d2;
                                    bl2 = AddPopup.e(objectArray8);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                                }
                                catch (NumberFormatException numberFormatException2) {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-1060848633487300173L, (long)l6);
                                }
                            }
                            {
                                if (!bl2) continue;
                            }
                            this.m = i;
                            Object[] objectArray9 = new Object[1];
                            objectArray9[0] = l2;
                            Object[] objectArray10 = new Object[1];
                            objectArray10[0] = l3;
                            ClientAccessor23.a(objectArray9).n(objectArray10);
                            return true;
                        }
                        try {
                            string = this.j ? "Add" : "Save";
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                        }
                        String string2 = string;
                        d5 = d6 + GuiHelper4.a * 6.0;
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = d6;
                        d4 = this.b(objectArray11);
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l2;
                        Object[] objectArray13 = new Object[2];
                        objectArray13[1] = "Cancel";
                        objectArray13[0] = l10;
                        double d7 = ClientAccessor23.a(objectArray12).f(objectArray13) + GuiHelper4.a * 6.0;
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l2;
                        Object[] objectArray15 = new Object[2];
                        objectArray15[1] = string2;
                        objectArray15[0] = l10;
                        d3 = ClientAccessor23.a(objectArray14).f(objectArray15) + GuiHelper4.a * 6.0;
                        try {
                            Object[] objectArray16 = new Object[7];
                            objectArray16[6] = d5;
                            objectArray16[5] = d7;
                            objectArray16[4] = l5;
                            objectArray16[3] = d4;
                            objectArray16[2] = this.b + this.d * 0.25 - d7 * 0.5;
                            objectArray16[1] = d;
                            objectArray16[0] = d2;
                            bl = AddPopup.e(objectArray16);
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                            }
                            catch (NumberFormatException numberFormatException3) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-1060848633487300173L, (long)l6);
                                }
                                catch (NumberFormatException numberFormatException4) {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)-1060848633487300173L, (long)l6);
                                }
                            }
                        }
                        {
                            if (!bl) break block24;
                        }
                        AddPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        Object[] objectArray17 = new Object[2];
                        objectArray17[1] = l12;
                        objectArray17[0] = new ManageProxiesPopup(this.h, l9);
                        ClickGuiScreen.j.a(objectArray17);
                        break block26;
                    }
                    Object[] objectArray18 = new Object[7];
                    objectArray18[6] = d5;
                    objectArray18[5] = d3;
                    objectArray18[4] = l5;
                    objectArray18[3] = d4;
                    objectArray18[2] = this.b + this.d * 0.75 - d3 * 0.5;
                    objectArray18[1] = d;
                    objectArray18[0] = d2;
                    try {
                        if (!AddPopup.e(objectArray18)) break block25;
                        Object[] objectArray19 = new Object[1];
                        objectArray19[0] = l4;
                        this.f(objectArray19);
                        break block26;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1060848633487300173L, (long)l6);
                        }
                        catch (NumberFormatException numberFormatException5) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)-1060848633487300173L, (long)l6);
                        }
                    }
                }
                this.m = -1;
            }
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l2;
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l3;
            ClientAccessor23.a(objectArray20).n(objectArray21);
            return true;
        }
        Object[] objectArray22 = new Object[4];
        objectArray22[3] = n;
        objectArray22[2] = d;
        objectArray22[1] = l;
        objectArray22[0] = d2;
        return super.a(objectArray22);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] var1_1) {
        block41: {
            block42: {
                block40: {
                    block39: {
                        var2_2 = (Long)var1_1[0];
                        var5_3 = (Integer)var1_1[1];
                        var4_4 = (Integer)var1_1[2];
                        var6_5 = (Integer)var1_1[3];
                        v0 = var2_2;
                        var7_6 = v0 ^ 103140485781379L;
                        var9_7 = v0 ^ 0L;
                        var11_8 = v0 ^ 99610349451117L;
                        var13_9 = ZkmStringPool.a("r", (long)-5432875402791823782L, (long)var2_2);
                        v1 = this.m;
                        {
                            catch (Exception v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-5343677983496819421L, (long)var2_2);
                            }
                        }
                        try {
                            if (v1 < 0) {
                                v3 = new Object[4];
                                v3[3] = var6_5;
                                v3[2] = var4_4;
                                v3[1] = var5_3;
                                v3[0] = var9_7;
                                return super.d(v3);
                            }
                        }
                        catch (Exception v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-5343677983496819421L, (long)var2_2);
                        }
                        v5 = var5_3;
                        v6 = 259;
                        {
                            catch (Exception v7) {
                                throw ZkmStringPool.a("r", (Object)v7, (long)-5343677983496819421L, (long)var2_2);
                            }
                        }
                        if (v5 == v6) {
                            break block39;
                        }
                        ** GOTO lbl61
                    }
                    v8 = this.k;
                    v9 = this.m;
                    break block40;
                    catch (Exception v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)-5343677983496819421L, (long)var2_2);
                    }
                }
                try {
                    if (v8[v9].isEmpty()) break block41;
                    v11 = this.k;
                    v12 = this.m;
                    break block42;
                    catch (Exception v13) {
                        throw ZkmStringPool.a("r", (Object)v13, (long)-5343677983496819421L, (long)var2_2);
                    }
                }
                catch (Exception v14) {
                    throw ZkmStringPool.a("r", (Object)v14, (long)-5343677983496819421L, (long)var2_2);
                }
            }
            try {
                v11[v12] = this.k[this.m].substring(0, this.k[this.m].length() - 1);
                break block41;
lbl61:
                // 1 sources

                v15 = var5_3;
                v16 = 257;
            }
            catch (Exception v17) {
                throw ZkmStringPool.a("r", (Object)v17, (long)-5343677983496819421L, (long)var2_2);
            }
            if (v15 != v16) ** GOTO lbl77
            v18 = new Object[1];
            v18[0] = var11_8;
            this.f(v18);
            catch (Exception v19) {
                try {
                    throw ZkmStringPool.a("r", (Object)v19, (long)-5343677983496819421L, (long)var2_2);
lbl77:
                    // 1 sources

                    v20 = var5_3;
                    v21 = 258;
                    ** GOTO lbl84
                }
                catch (Exception v22) {
                    block43: {
                        throw ZkmStringPool.a("r", (Object)v22, (long)-5343677983496819421L, (long)var2_2);
lbl84:
                        // 2 sources

                        if (v20 != v21) break block43;
                        {
                            catch (Exception v23) {
                                throw ZkmStringPool.a("r", (Object)v23, (long)-5343677983496819421L, (long)var2_2);
                            }
                        }
                        this.m = (this.m + 1) % 4;
                        break block41;
                    }
                    try {
                        block44: {
                            try {
                                v24 = var5_3;
                                v25 = 86;
                                break block44;
                                catch (Exception v26) {
                                    throw ZkmStringPool.a("r", (Object)v26, (long)-5343677983496819421L, (long)var2_2);
                                }
                            }
                            catch (Exception v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)-5343677983496819421L, (long)var2_2);
                            }
                        }
                        try {
                            if (v24 != v25) break block41;
                            v28 = new Object[2];
                            v28[1] = var7_6;
                            v28[0] = 341;
                            v29 = ClientComponent112.a(v28);
                        }
                        catch (Exception v30) {
                            throw ZkmStringPool.a("r", (Object)v30, (long)-5343677983496819421L, (long)var2_2);
                        }
                        if (!v29) break block41;
                        var14_10 = GLFW.glfwGetClipboardString((long)AddPopup.l.getWindow().handle());
                        try {
                            if (var14_10 == null) break block41;
                        }
                        catch (Exception v31) {
                            throw ZkmStringPool.a("r", (Object)v31, (long)-5343677983496819421L, (long)var2_2);
                        }
                        try {
                            if (var14_10.isEmpty()) break block41;
                            v32 = var14_10.replace("\n", "").replace("\r", "");
                        }
                        catch (Exception v33) {
                            throw ZkmStringPool.a("r", (Object)v33, (long)-5343677983496819421L, (long)var2_2);
                        }
                        v32.chars().forEach((IntConsumer)LambdaMetafactory.metafactory(null, null, null, (I)V, lambda$keyPressed$0(int ), (I)V)((AddPopup)this));
                    }
                    catch (Exception var14_11) {
                        // empty catch block
                    }
                }
            }
        }
        v34 = new Object[4];
        v34[3] = var6_5;
        v34[2] = var4_4;
        v34[1] = var5_3;
        v34[0] = var9_7;
        return super.d(v34);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] objectArray) {
        int n;
        String[] stringArray;
        int n2;
        int n3;
        char c;
        long l;
        block94: {
            CallSite callSite;
            block88: {
                block89: {
                    int n4;
                    String[] stringArray2;
                    block92: {
                        block93: {
                            block91: {
                                block90: {
                                    block86: {
                                        block87: {
                                            int n5;
                                            String[] stringArray3;
                                            int n6;
                                            block85: {
                                                l = (Long)objectArray[0];
                                                c = ((Integer)objectArray[1]).intValue();
                                                callSite = ZkmStringPool.a("r", (long)-511857635420825051L, (long)l);
                                                try {
                                                    n3 = this.m;
                                                    if (callSite == false) break block85;
                                                    if (n3 < 0) {
                                                        return;
                                                    }
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                                }
                                                n3 = this.m;
                                            }
                                            try {
                                                if (callSite == false) break block86;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                                }
                                                catch (NumberFormatException numberFormatException2) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-456981746734210724L, (long)l);
                                                    }
                                                    catch (NumberFormatException numberFormatException3) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-456981746734210724L, (long)l);
                                                        }
                                                        catch (NumberFormatException numberFormatException4) {
                                                            throw ZkmStringPool.a("r", (Object)numberFormatException4, (long)-456981746734210724L, (long)l);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (n3 != 1) break block87;
                                                if (c < '0') return;
                                            }
                                            try {
                                                try {
                                                    if (c > '9') return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                                }
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                                }
                                                catch (NumberFormatException numberFormatException5) {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException5, (long)-456981746734210724L, (long)l);
                                                }
                                            }
                                            {
                                                n6 = this.k[1].length();
                                            }
                                            try {
                                                if (n6 >= 5) return;
                                                stringArray3 = this.k;
                                                n5 = 1;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                            }
                                            stringArray3[n5] = stringArray3[n5] + c;
                                            return;
                                        }
                                        n3 = this.m;
                                    }
                                    try {
                                        if (callSite == false) break block88;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                        }
                                        catch (NumberFormatException numberFormatException6) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)numberFormatException6, (long)-456981746734210724L, (long)l);
                                            }
                                            catch (NumberFormatException numberFormatException7) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)numberFormatException7, (long)-456981746734210724L, (long)l);
                                                }
                                                catch (NumberFormatException numberFormatException8) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)numberFormatException8, (long)-456981746734210724L, (long)l);
                                                    }
                                                    catch (NumberFormatException numberFormatException9) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)numberFormatException9, (long)-456981746734210724L, (long)l);
                                                        }
                                                        catch (NumberFormatException numberFormatException10) {
                                                            throw ZkmStringPool.a("r", (Object)numberFormatException10, (long)-456981746734210724L, (long)l);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (n3 != 0) break block89;
                                        if (c < '0') break block90;
                                    }
                                    if (c <= '9') break block92;
                                }
                                try {
                                    try {
                                        if (c < 'a') break block91;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                    }
                                    catch (NumberFormatException numberFormatException11) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)numberFormatException11, (long)-456981746734210724L, (long)l);
                                        }
                                        catch (NumberFormatException numberFormatException12) {
                                            throw ZkmStringPool.a("r", (Object)numberFormatException12, (long)-456981746734210724L, (long)l);
                                        }
                                    }
                                }
                                {
                                    if (c <= 'z') break block92;
                                }
                            }
                            try {
                                try {
                                    if (c < 'A') break block93;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                                }
                                catch (NumberFormatException numberFormatException13) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException13, (long)-456981746734210724L, (long)l);
                                    }
                                    catch (NumberFormatException numberFormatException14) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException14, (long)-456981746734210724L, (long)l);
                                    }
                                }
                            }
                            {
                                if (c <= 'Z') break block92;
                            }
                        }
                        try {
                            try {
                                if (c == '.') break block92;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                            }
                            catch (NumberFormatException numberFormatException15) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)numberFormatException15, (long)-456981746734210724L, (long)l);
                                }
                                catch (NumberFormatException numberFormatException16) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException16, (long)-456981746734210724L, (long)l);
                                    }
                                    catch (NumberFormatException numberFormatException17) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException17, (long)-456981746734210724L, (long)l);
                                    }
                                }
                            }
                        }
                        {
                            if (c != '-') return;
                        }
                    }
                    try {
                        if (this.k[0].length() >= 45) return;
                        stringArray2 = this.k;
                        n4 = 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                    }
                    stringArray2[n4] = stringArray2[n4] + c;
                    return;
                }
                n3 = c;
            }
            try {
                n2 = 32;
                if (callSite == false) break block94;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
                }
                catch (NumberFormatException numberFormatException18) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException18, (long)-456981746734210724L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException19) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException19, (long)-456981746734210724L, (long)l);
                    }
                }
            }
            {
                if (n3 < n2) return;
                n3 = this.k[this.m].length();
            }
            n2 = 64;
        }
        try {
            if (n3 >= n2) return;
            stringArray = this.k;
            n = this.m;
        }
        catch (NumberFormatException numberFormatException) {
            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-456981746734210724L, (long)l);
        }
        stringArray[n] = stringArray[n] + c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block26: {
            block25: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = AddPopup.o ^ var2_2;
                var4_3 = v0 ^ 109652809972638L;
                var6_4 = v0 ^ 17367814215746L;
                var8_5 = v0 ^ 12676508500198L;
                var10_6 = v0 ^ 77119029009801L;
                var13_7 = this.k[0].trim();
                var12_8 = ZkmStringPool.a("r", (long)-8538848344384345153L, (long)var2_2);
                try {
                    v1 = var13_7.isEmpty();
                    if (var12_8 != false) {
                        if (v1 != 0) {
                            return;
                        }
                    }
                    ** GOTO lbl22
                }
                catch (NumberFormatException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-8632812112089739066L, (long)var2_2);
                }
                try {
                    v1 = Integer.parseInt(this.k[1].trim());
lbl22:
                    // 2 sources

                    var14_9 = v1;
                }
                catch (NumberFormatException var15_10) {
                    return;
                }
                try {
                    v3 = var14_9;
                    v4 = 1;
                    if (var12_8 == false) break block25;
                }
                catch (NumberFormatException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-8632812112089739066L, (long)var2_2);
                    }
                    catch (NumberFormatException v6) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v6, (long)-8632812112089739066L, (long)var2_2);
                        }
                        catch (NumberFormatException v7) {
                            throw ZkmStringPool.a("r", (Object)v7, (long)-8632812112089739066L, (long)var2_2);
                        }
                    }
                }
                {
                    if (v3 < v4) return;
                    v3 = var14_9;
                }
                v4 = 65535;
            }
            if (v3 > v4) {
                return;
            }
            try {
                this.i.a = var13_7;
                this.i.b = var14_9;
                this.i.d = this.k[2].trim();
                this.i.e = this.k[3];
                if (var12_8 == false) return;
                v8 = this.j;
            }
            catch (NumberFormatException v9) {
                throw ZkmStringPool.a("r", (Object)v9, (long)-8632812112089739066L, (long)var2_2);
            }
            try {
                if (!v8) break block26;
            }
            catch (NumberFormatException v10) {
                try {
                    throw ZkmStringPool.a("r", (Object)v10, (long)-8632812112089739066L, (long)var2_2);
                }
                catch (NumberFormatException v11) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v11, (long)-8632812112089739066L, (long)var2_2);
                    }
                    catch (NumberFormatException v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)-8632812112089739066L, (long)var2_2);
                    }
                }
            }
            {
                v13 = new Object[2];
                v13[1] = this.i;
                v13[0] = var6_4;
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-8511476156798119666L, (long)var2_2).a(v13)) break block26;
                return;
            }
        }
        v14 = new Object[2];
        v14[1] = var8_5;
        v14[0] = this.i;
        ZkmStringPool.a("r", (Object)new Object[0], (long)-8511476156798119666L, (long)var2_2).d(v14);
        AddPopup.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        v15 = new Object[2];
        v15[1] = var10_6;
        v15[0] = new ManageProxiesPopup(this.h, var4_3);
        ClickGuiScreen.j.a(v15);
    }

    private /* synthetic */ void lambda$keyPressed$0(int n) {
        long l = o ^ 0x71BE328AB091L;
        long l2 = l ^ 0x175C5E99C71CL;
        Object[] objectArray = new Object[2];
        objectArray[1] = (int)((char)n);
        objectArray[0] = l2;
        this.d(objectArray);
    }

    static {
        o = 66695185402504L;
        r = new HashMap(13);
        g = new String[]{"Address", "Port", "Username", "Password"};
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

