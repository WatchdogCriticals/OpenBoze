/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.api.addon.AddonHudModule;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.HudLine;
import dev.boze.api.render.HudText;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Kg
extends Scale {
    private final AddonHudModule K;
    private static final long L = 56298340825096L;

    public Kg(long l, AddonHudModule addonHudModule) {
        long l2 = (l = L ^ l) ^ 0x3D09974CBEA5L;
        super(addonHudModule.getName(), addonHudModule.getDescription(), l2, HudGraphMode.Hud, 40.0, 40.0);
        this.K = addonHudModule;
    }

    @Override
    public String a() {
        return this.K.getTitle();
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K.setState(true);
    }

    @Override
    public void l() {
        this.K.setState(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block84: {
            block82: {
                block83: {
                    block89: {
                        block81: {
                            block80: {
                                block88: {
                                    block79: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                        v0 = var2_2;
                                        var5_4 = v0 ^ 135336632880259L;
                                        var7_5 = v0 ^ 82386935109954L;
                                        var9_6 = v0 ^ 26411641879116L;
                                        var11_7 = v0 ^ 91697474739804L;
                                        var13_8 = v0 ^ 53876145232865L;
                                        var15_9 = v0 ^ 136454285082817L;
                                        var17_10 = v0 ^ 22747422839635L;
                                        var19_11 = v0 ^ 114501966444099L;
                                        var21_12 = v0 ^ 63377432250946L;
                                        var23_13 = v0 ^ 17150374821820L;
                                        var25_14 = v0 ^ 68950394043268L;
                                        var27_15 = v0 ^ 76094269574325L;
                                        var30_16 = this.K.getLines();
                                        var29_17 = ZkmStringPool.a("r", (long)-8977030351085358495L, (long)var2_2);
                                        
                                        if (var29_17 != false) return;
                                    
                                        {
                                            if (var30_16 == null) break block79;
                                            v5 = var30_16.isEmpty();
                                        }
                                        if (!v5) break block88;
                                    }
                                    v6 = new Object[1];
                                    v6[0] = 0.0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-9086459215521021660L, (long)var2_2);
                                    v7 = new Object[1];
                                    v7[0] = 0.0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8998889138698315926L, (long)var2_2);
                                    return;
                                }
                                v8 = new Object[3];
                                v8[2] = this.K.sortByLength();
                                v8[1] = var30_16;
                                v8[0] = var19_11;
                                var30_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-9010702473595856671L, (long)var2_2);
                                var31_18 = HUD.x.M.a();
                                var32_19 = HUD.x.C.a(new Object[0]).intValue();
                                var34_20 = HUD.x.D.a(new Object[0]).intValue();
                                v9 = new Object[1];
                                v9[0] = var15_9;
                                v10 = new Object[3];
                                v10[2] = var31_18;
                                v10[1] = " ";
                                v10[0] = var25_14;
                                var36_21 = ClientAccessor23.a(v9).e(v10);
                                var38_22 = HUD.x.O.a(new Object[0]);
                                v11 = new Object[1];
                                v11[0] = var15_9;
                                v12 = new Object[2];
                                v12[1] = var27_15;
                                v12[0] = var31_18;
                                var40_23 = ClientAccessor23.a(v11).g(v12) + var38_22;
                                var42_24 = 0.0;
                                var44_25 = var30_16.iterator();
                                while (var44_25.hasNext()) {
                                    var45_27 = (HudLine)var44_25.next();
                                    v13 = new Object[4];
                                    v13[3] = var36_21;
                                    v13[2] = var5_4;
                                    v13[1] = var31_18;
                                    v13[0] = var45_27;
                                    var42_24 = Math.max(var42_24, (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-9157310364430159780L, (long)var2_2));
                                    
                                    v14 /* !! */  = var29_17;
                                    if (var2_2 >= 0L) {
                                        if (v14 /* !! */  == false) {
                                            continue;
                                        }
                                        break block80;
                                    }
                                    ** GOTO lbl-1000
                                
                                }
                                v16 = new Object[1];
                                v16[0] = var42_24 + var32_19 * 2.0;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-9086459215521021660L, (long)var2_2);
                                v17 = new Object[1];
                                v17[0] = (double)var30_16.size() * var40_23 - var38_22 + var34_20 * 2.0;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-8998889138698315926L, (long)var2_2);
                            }
                            
                            v14 /* !! */  = (CallSite)HUD.x.ac.a();
                        
lbl-1000:
                            // 2 sources

                            {
                                if (v14 /* !! */  == false) break block81;
                                v24 = this.y.a();
                            }
                            if (!v24) break block81;
                            v25 /* !! */  = HUD.x.aa.a();
                            v26 = var29_17;
                            if (var2_2 < 0L) ** GOTO lbl161
                            if (v26 != false) break block89;
                            if (v25 /* !! */ ) {
                                v27 = new Object[1];
                                v27[0] = var17_10;
                                v28 = new Object[1];
                                v28[0] = var13_8;
                                v29 = new Object[1];
                                v29[0] = var9_6;
                                v30 = new Object[7];
                                v30[6] = var23_13;
                                v30[5] = Float.valueOf(1.0f);
                                v30[4] = ISO88591CryptoHelper3.a.b.a(v29);
                                v30[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                v30[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                v30[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-9061550572622596681L, (long)var2_2);
                                v30[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)-9129062782000685416L, (long)var2_2);
                                ClientComponent73.a.r(v30);
                            }
                        }
                        v25 /* !! */  = this.y.a();
                    }
                    
                    v26 = var29_17;
lbl161:
                    // 2 sources

                    if (v26 != false) break block82;
                
                    {
                        if (!v25 /* !! */ ) break block83;
                        v25 /* !! */  = HUD.x.aa.a();
                        v35 /* !! */  = var29_17;
                        if (var2_2 < 0L) ** GOTO lbl205
                        if (v35 /* !! */  != false) break block82;
                    }
                    if (v25 /* !! */ ) {
                        v36 = new Object[1];
                        v36[0] = var17_10;
                        v37 = new Object[1];
                        v37[0] = var13_8;
                        v38 = new Object[6];
                        v38[5] = HUD.x.ab.a(new Object[0]);
                        v38[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                        v38[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                        v38[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-9061550572622596681L, (long)var2_2);
                        v38[1] = var11_7;
                        v38[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)-9129062782000685416L, (long)var2_2);
                        FloatState5.g(v38);
                    }
                }
                v25 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
            }
            
            v35 /* !! */  = var29_17;
lbl205:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v35 /* !! */  != false) break block84;
            }
            ** GOTO lbl221
        
            {
                v35 /* !! */  = (CallSite)2;
lbl221:
                // 2 sources

                if (v25 /* !! */  == v35 /* !! */ ) ** GOTO lbl-1000
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 4) goto lbl-1000
            }
lbl-1000:
            // 2 sources

            {
                v25 /* !! */  = true;
                ** GOTO lbl226
            }
lbl-1000:
            // 1 sources

            {
                v25 /* !! */  = false;
            }
        }
        var44_26 /* !! */  = v25 /* !! */ ;
        v43 = new Object[1];
        v43[0] = var13_8;
        var45_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)-9061550572622596681L, (long)var2_2) + var34_20;
        var47_29 = var30_16.iterator();
        block57: do {
            block87: {
                block86: {
                    block85: {
                        if (var47_29.hasNext() == false) return;
                        var48_30 = (HudLine)var47_29.next();
                        
                        if (!var44_26 /* !! */ ) break block85;
                        v44 = new Object[1];
                        v44[0] = var17_10;
                        v45 = new Object[4];
                        v45[3] = var36_21;
                        v45[2] = var5_4;
                        v45[1] = var31_18;
                        v45[0] = var48_30;
                        v46 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-9129062782000685416L, (long)var2_2) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2) - var32_19 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)-9157310364430159780L, (long)var2_2);
                        break block86;
                    
                    }
                    v48 = new Object[1];
                    v48[0] = var17_10;
                    v46 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)-9129062782000685416L, (long)var2_2) + var32_19;
                }
                var49_31 = v46;
                for (HudText var52_33 : var48_30.texts()) {
                    v49 = new Object[1];
                    v49[0] = var15_9;
                    v50 = new Object[2];
                    v50[1] = var7_5;
                    v50[0] = var52_33.color();
                    v51 = new Object[6];
                    v51[5] = var31_18;
                    v51[4] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)-9214406270950920017L, (long)var2_2);
                    v51[3] = (double)var45_28;
                    v51[2] = (double)var49_31;
                    v51[1] = var52_33.text();
                    v51[0] = var21_12;
                    ClientAccessor23.a(v49).i(v51);
                    v52 = new Object[1];
                    v52[0] = var15_9;
                    v53 = new Object[3];
                    v53[2] = var31_18;
                    v53[1] = var52_33.text();
                    v53[0] = var25_14;
                    var49_31 += ClientAccessor23.a(v52).e(v53) + var36_21;
                    
                    v54 = var29_17;
                    if (var2_2 <= 0L) continue block57;
                    if (v54 == false) {
                        continue;
                    }
                    break block87;
                
                }
                var45_28 += var40_23;
            }
            v54 = var29_17;
        } while (v54 == false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        block22: {
            block20: {
                block21: {
                    var3_2 = (Long)var1_1[0];
                    var5_3 = (List)var1_1[1];
                    var2_4 = (Boolean)var1_1[2];
                    v0 = var3_2 = Kg.L ^ var3_2;
                    var6_5 = v0 ^ 42927504150154L;
                    var8_6 = v0 ^ 111762165495247L;
                    var10_7 = ZkmStringPool.a("r", (long)-8247240864350533612L, (long)var3_2);
                    
                    v1 = var2_4;
                    if (var10_7 == false) break block20;
                
                    {
                        if (v1 != false) break block21;
                        return var5_3;
                    }
                }
                v1 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8306541540179981707L, (long)var3_2);
            }
            
            v4 /* !! */  = var10_7;
            if (var3_2 >= 0L) {
                if (v4 /* !! */  == false) break block22;
            }
            ** GOTO lbl42
        
            {
                v4 /* !! */  = (CallSite)true;
lbl42:
                // 2 sources

                if (v1 == v4 /* !! */ ) ** GOTO lbl-1000
                v1 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8306541540179981707L, (long)var3_2);
                ** if (var10_7 == false) goto lbl-1000
            }
lbl-1000:
            // 1 sources

            {
                ** if (v1 != 2) goto lbl-1000
            }
lbl-1000:
            // 1 sources

            {
                break block22;
            }
lbl-1000:
            // 2 sources

            {
                v1 = true;
                ** GOTO lbl50
            }
lbl-1000:
            // 1 sources

            {
                v1 = 0;
            }
        }
        var11_8 /* !! */  = v1;
        var12_9 = HUD.x.M.a();
        v9 = new Object[1];
        v9[0] = var6_5;
        v10 = new Object[3];
        v10[2] = var12_9;
        v10[1] = " ";
        v10[0] = var8_6;
        var13_10 = ClientAccessor23.a(v9).e(v10);
        var15_11 = new ArrayList<HudLine>(var5_3);
        var20_12 /* !! */  = var11_8 /* !! */ ;
        var18_13 = var13_10;
        var17_14 = var12_9;
        var16_15 = this;
        var15_11.sort(Comparator.comparingDouble((ToDoubleFunction<HudLine>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$sortLines$0(boolean double boolean dev.boze.api.render.HudLine ), (Ldev/boze/api/render/HudLine;)D)((Kg)var16_15, (boolean)var17_14, (double)var18_13, (boolean)var20_12 /* !! */ )));
        return var15_11;
    }

    private double p(Object[] objectArray) {
        double d;
        block4: {
            HudLine hudLine = (HudLine)objectArray[0];
            boolean bl = (Boolean)objectArray[1];
            long l = (Long)objectArray[2];
            double d2 = (Double)objectArray[3];
            long l2 = l = L ^ l;
            long l3 = l2 ^ 0x343FC446744AL;
            long l4 = l2 ^ 0x7690BAC8CF0FL;
            double d3 = 0.0;
            List list = hudLine.texts();
            int n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)4026330561606747882L, (long)l);
            block2: while (n < list.size()) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = bl;
                objectArray3[1] = ((HudText)list.get(n)).text();
                objectArray3[0] = l4;
                d = d3 + ClientAccessor23.a(objectArray2).e(objectArray3);
                if (callSite != false) break block4;
                d3 = d;
                do {
                    CallSite callSite2;
                    block5: {
                        block6: {
                            block7: {
                                
                                callSite2 = callSite;
                                if (l < 0L) break block5;
                                if (callSite2 != false) break block6;
                                if (n >= list.size() - 1) break block7;
                            
                                d3 += d2;
                            }
                            ++n;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (l <= 0L);
            }
            d = d3;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState9 a(Object[] objectArray) {
        block6: {
            ClientColor clientColor;
            long l;
            block5: {
                ClientColor clientColor2 = (ClientColor)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = L ^ l2) ^ 0x1EA8C9015C42L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2122663356094191851L, (long)l2);
                
                clientColor = clientColor2;
                if (callSite == false) break block5;
            
                {
                    if (!(clientColor instanceof StringState)) break block6;
                }
                clientColor = clientColor2;
            }
            StringState stringState = (StringState)clientColor;
            return new StringState9(stringState.a(new Object[0]), 1.0f, l, 1.0f);
        }
        return ISO88591CryptoHelper3.a;
    }

    private /* synthetic */ double lambda$sortLines$0(boolean bl, double d, boolean bl2, HudLine hudLine) {
        CallSite callSite;
        long l = L ^ 0x56E5F1C7E9FL;
        long l2 = l ^ 0x6B96D1F94C73L;
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = l2;
        objectArray[1] = bl;
        objectArray[0] = hudLine;
        CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4619182754527441068L, (long)l);
        
        callSite = bl2 ? -callSite2 : callSite2;
    
        return (double)callSite;
    }
}

