/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.Hud
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.core.Holder
 *  net.minecraft.util.Mth
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState2;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState4;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Effects
extends Scale
implements ClientAccessor18 {
    public static final Effects K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ToggleOption S;
    private final SliderOption T;
    private final LinkedList U;
    private final Comparator V;
    private final Comparator W;
    private static final long X;
    private static final Map ab;

    public Effects() {
        long l;
        long l2 = l = X ^ 0x26177367894L;
        long l3 = l2 ^ 0x43DBDF84BBA5L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x7B5B711E2CE7L;
        long l5 = l2 ^ 0x3B91C133AFC4L;
        long l6 = l2 ^ 0x3B1B95D95B7BL;
        super((short)n, n2, n3, "Effects", "Shows your current potion effects", 40.0, 40.0);
        this.L = new ToggleOption("Icons", false, "Show effect icons");
        this.M = new ToggleOption("Dynamic", true, "Dynamic text color");
        this.N = new ToggleOption("Reverse", false, "Reverse text/time order");
        this.O = new ToggleOption("Inverse", false, "Inverse sorting order");
        this.P = new ToggleOption("Custom", false, "Use custom theme settings");
        this.Q = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.j, "Text color", (OptionBase)this.P);
        this.R = new ClientColorBindingImpl(l4, "Time", ISO88591CryptoHelper3.a, "Time color", (OptionBase)this.P);
        this.S = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.P);
        this.T = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l6, this.P);
        this.U = new LinkedList();
        this.V = (stringState4, stringState42) -> {
            int n;
            block19: {
                Boolean bl;
                String string;
                ClientAccessor23 clientAccessor23;
                double d;
                CallSite callSite;
                long l;
                long l2;
                block21: {
                    ToggleOption toggleOption;
                    block17: {
                        block18: {
                            Boolean bl2;
                            String string2;
                            ClientAccessor23 clientAccessor232;
                            long l3;
                            block20: {
                                ToggleOption toggleOption2;
                                block15: {
                                    block16: {
                                        long l4 = l2 = X ^ 0x6ABA62C306F5L;
                                        l3 = l4 ^ 0x3C0FEEED8DDFL;
                                        l = l4 ^ 0x7EA09063369AL;
                                        callSite = ZkmStringPool.a("r", (long)-3531623800586677000L, (long)l2);
                                        
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l3;
                                        clientAccessor232 = ClientAccessor23.a(objectArray);
                                        string2 = stringState42.a;
                                        toggleOption2 = this.P;
                                        if (callSite == null) break block15;
                                    
                                        {
                                            if (!toggleOption2.a().booleanValue()) break block16;
                                        }
                                        bl2 = this.S.a();
                                        break block20;
                                    }
                                    toggleOption2 = HUD.x.M;
                                }
                                bl2 = toggleOption2.a();
                            }
                            
                            Object[] objectArray = new Object[3];
                            objectArray[2] = (boolean)bl2;
                            objectArray[1] = string2;
                            objectArray[0] = l;
                            d = clientAccessor232.e(objectArray);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l3;
                            clientAccessor23 = ClientAccessor23.a(objectArray2);
                            string = stringState4.a;
                            toggleOption = this.P;
                            if (callSite == null) break block17;
                        
                            {
                                if (!toggleOption.a().booleanValue()) break block18;
                            }
                            bl = this.S.a();
                            break block21;
                        }
                        toggleOption = HUD.x.M;
                    }
                    bl = toggleOption.a();
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl;
                objectArray[1] = string;
                objectArray[0] = l;
                double d2 = d - clientAccessor23.e(objectArray);
                
                double d3 = d2 - 0.0;
                n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                if (callSite == null) return n;
            
                {
                    if (n == false) break block19;
                }
                n = (int)d2;
                return n;
            }
            n = stringState42.a.compareTo(stringState4.a);
            return n;
        };
        this.W = (stringState4, stringState42) -> {
            int n;
            block19: {
                Boolean bl;
                String string;
                ClientAccessor23 clientAccessor23;
                double d;
                CallSite callSite;
                long l;
                long l2;
                block21: {
                    ToggleOption toggleOption;
                    block17: {
                        block18: {
                            Boolean bl2;
                            String string2;
                            ClientAccessor23 clientAccessor232;
                            long l3;
                            block20: {
                                ToggleOption toggleOption2;
                                block15: {
                                    block16: {
                                        long l4 = l2 = X ^ 0x64101A6E5281L;
                                        l3 = l4 ^ 0x32A59640D9ABL;
                                        l = l4 ^ 0x700AE8CE62EEL;
                                        callSite = ZkmStringPool.a("r", (long)-7311268027870609268L, (long)l2);
                                        
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l3;
                                        clientAccessor232 = ClientAccessor23.a(objectArray);
                                        string2 = stringState4.a;
                                        toggleOption2 = this.P;
                                        if (callSite == null) break block15;
                                    
                                        {
                                            if (!toggleOption2.a().booleanValue()) break block16;
                                        }
                                        bl2 = this.S.a();
                                        break block20;
                                    }
                                    toggleOption2 = HUD.x.M;
                                }
                                bl2 = toggleOption2.a();
                            }
                            
                            Object[] objectArray = new Object[3];
                            objectArray[2] = (boolean)bl2;
                            objectArray[1] = string2;
                            objectArray[0] = l;
                            d = clientAccessor232.e(objectArray);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l3;
                            clientAccessor23 = ClientAccessor23.a(objectArray2);
                            string = stringState42.a;
                            toggleOption = this.P;
                            if (callSite == null) break block17;
                        
                            {
                                if (!toggleOption.a().booleanValue()) break block18;
                            }
                            bl = this.S.a();
                            break block21;
                        }
                        toggleOption = HUD.x.M;
                    }
                    bl = toggleOption.a();
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl;
                objectArray[1] = string;
                objectArray[0] = l;
                double d2 = d - clientAccessor23.e(objectArray);
                
                double d3 = d2 - 0.0;
                n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                if (callSite == null) return n;
            
                {
                    if (n == false) break block19;
                }
                n = (int)d2;
                return n;
            }
            n = stringState4.a.compareTo(stringState42.a);
            return n;
        };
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
        block199: {
            block191: {
                block190: {
                    block187: {
                        block188: {
                            block189: {
                                block185: {
                                    var3_2 = (Long)var1_1[0];
                                    var2_3 = (GuiGraphicsExtractor)var1_1[1];
                                    v0 = var3_2;
                                    v1 = v0 ^ 33337086638379L;
                                    var5_4 = (int)(v1 >>> 32);
                                    var6_5 = (int)(v1 << 32 >>> 48);
                                    var7_6 = (int)(v1 << 48 >>> 48);
                                    var8_7 = v0 ^ 26411641879116L;
                                    var10_8 = v0 ^ 91697474739804L;
                                    var12_9 = v0 ^ 135009990861182L;
                                    var14_10 = v0 ^ 53876145232865L;
                                    var16_11 = v0 ^ 136454285082817L;
                                    var18_12 = v0 ^ 22747422839635L;
                                    var20_13 = v0 ^ 63377432250946L;
                                    var22_14 = v0 ^ 17150374821820L;
                                    var24_15 = v0 ^ 113752336383240L;
                                    var26_16 = v0 ^ 76094269574325L;
                                    var28_17 = v0 ^ 68950394043268L;
                                    var37_18 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var3_2);
                                    
                                    v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var3_2);
                                
                                    {
                                        if (v2 == true) ** GOTO lbl-1000
                                        ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var3_2) != 2) goto lbl-1000
                                    }
lbl-1000:
                                    // 2 sources

                                    {
                                        v7 = true;
                                        ** GOTO lbl42
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        v7 = false;
                                    }
lbl42:
                                    // 2 sources

                                    var38_19 = v7;
                                    
                                    v8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var3_2);
                                
                                    {
                                        if (v8 == 2) ** GOTO lbl-1000
                                        ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var3_2) != 4) goto lbl-1000
                                    }
lbl-1000:
                                    // 2 sources

                                    {
                                        v13 = true;
                                        ** GOTO lbl62
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        v13 = false;
                                    }
lbl62:
                                    // 2 sources

                                    var39_20 = v13;
                                    var40_21 = this.L.a();
                                    this.U.clear();
                                    var41_22 = new ArrayList<StringState4>();
                                    var42_23 = Effects.l.player.getActiveEffects();
                                    
                                    if (var42_23 == null) break block185;
                                
                                    
                                    if (var42_23.isEmpty()) break block185;
                                
                                    for (MobEffectInstance var44_26 : var42_23) {
                                        block186: {
                                            
                                            
                                            v16 = var44_26;
                                        
                                        
                                            {
                                                if (v16 == null) continue;
                                            }
                                            var45_28 = (MobEffect)var44_26.getEffect().value();
                                            
                                            if (var45_28 == null) continue;
                                        
                                            var46_29 = I18n.get((String)var45_28.getDescriptionId(), (Object[])new Object[0]);
                                            
                                            if (var44_26.getAmplifier() == 1) {
                                            }
                                            ** GOTO lbl106
                                        
                                            var46_29 = (String)var46_29 + " 2";
                                            
                                            break block186;
lbl106:
                                            // 1 sources

                                            v22 = var44_26.getAmplifier();
                                            v23 = 2;
                                        
                                            
                                            if (v22 == v23) {
                                            }
                                            ** GOTO lbl-1000
                                        
                                            var46_29 = (String)var46_29 + " 3";
                                            
                                            break block186;
                                        
lbl-1000:
                                            // 1 sources

                                            {
                                                ** if (var44_26.getAmplifier() != 3) goto lbl127
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                var46_29 = (String)var46_29 + " 4";
                                            }
                                        }
                                        v28 = new Object[5];
                                        v28[4] = (int)((short)var7_6);
                                        v28[3] = Float.valueOf(1.0f);
                                        v28[2] = var6_5;
                                        v28[1] = var5_4;
                                        v28[0] = var44_26;
                                        var46_29 = (String)var46_29 + " " + (String)ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-9171581595375313194L, (long)var3_2);
                                        var41_22.add(new StringState4((String)var46_29, var45_28.getColor(), var44_26.getEffect()));
                                    }
                                    
                                    v29 = var41_22;
                                    v30 = this;
                                
                                    {
                                        v29.sort(v30.O.a() != var38_19 ? this.V : this.W);
                                    }
                                }
                                
                                
                                if (var41_22.size() != 0) break block187;
                            
                            
                                {
                                    v37 = new Object[1];
                                    v37[0] = 20.0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-9086459215521021660L, (long)var3_2);
                                    v38 = new Object[1];
                                    v38[0] = 20.0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-8998889138698315926L, (long)var3_2);
                                    if (!(Effects.l.gui.screen() instanceof ClickGuiScreen)) break block188;
                                }
                                
                                
                                if (!ClickGuiScreen.j.k) break block188;
                            
                                v40 = HUD.x.ac.a();
                            
                                
                                
                                if (!v40) break block189;
                            
                            
                                {
                                    if (!this.y.a().booleanValue()) break block189;
                                }
                                v46 = new Object[1];
                                v46[0] = var18_12;
                                v47 = new Object[1];
                                v47[0] = var14_10;
                                v48 = new Object[1];
                                v48[0] = var8_7;
                                v49 = new Object[7];
                                v49[6] = var22_14;
                                v49[5] = Float.valueOf(1.0f);
                                v49[4] = ISO88591CryptoHelper3.a.b.a(v48);
                                v49[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var3_2);
                                v49[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2);
                                v49[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)-9061550572622596681L, (long)var3_2);
                                v49[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)-9129062782000685416L, (long)var3_2);
                                ClientComponent73.a.r(v49);
                            }
                            
                            v50 = this.y.a();
                        
                            if (v50) {
                                v52 = new Object[1];
                                v52[0] = var18_12;
                                v53 = new Object[1];
                                v53[0] = var14_10;
                                v54 = new Object[6];
                                v54[5] = HUD.x.ab.a(new Object[0]);
                                v54[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var3_2);
                                v54[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2);
                                v54[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v53, (long)-9061550572622596681L, (long)var3_2);
                                v54[1] = var10_8;
                                v54[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-9129062782000685416L, (long)var3_2);
                                FloatState5.g(v54);
                            }
                        }
                        return;
                    }
                    
                    v55 = this.P.a();
                
                    
                    v57 = v55 != false ? this.S.a() : HUD.x.M.a();
                
                    var43_25 = v57;
                    v59 = new Object[1];
                    v59[0] = var16_11;
                    v60 = new Object[2];
                    v60[1] = var26_16;
                    v60[0] = var43_25;
                    var44_27 = ClientAccessor23.a(v59).g(v60);
                    
                    v61 = var40_21;
                
                    {
                        var46_30 = v61 != false ? (int)var44_27 : 0;
                    }
                    
                    v64 = var40_21;
                
                    {
                        if (!v64 || var46_30 % 2 == 0) break block190;
                    }
                    --var46_30;
                }
                
                
                if (!var40_21) break block191;
            
                v69 = var46_30 + 2;
            
                v71 = v69;
                break block199;
            }
            v71 = 0.0;
        }
        var47_31 = v71;
        v72 = new Object[1];
        v72[0] = var16_11;
        v73 = new Object[3];
        v73[2] = var43_25;
        v73[1] = ((StringState4)var41_22.get((int)(var41_22.size() - 1))).a;
        v73[0] = var28_17;
        var49_32 = ClientAccessor23.a(v72).e(v73);
        v74 = new Object[1];
        v74[0] = var49_32 + var47_31;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v74, (long)-9086459215521021660L, (long)var3_2);
        var51_33 = new int[]{0};
        var52_34 = var41_22.iterator();
        while (true) {
            block204: {
                block198: {
                    block203: {
                        block197: {
                            block202: {
                                block196: {
                                    block201: {
                                        block195: {
                                            block193: {
                                                block200: {
                                                    block194: {
                                                        block192: {
                                                            if (!var52_34.hasNext()) {
                                                                v75 = new Object[1];
                                                                v75[0] = (double)var51_33[0];
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v75, (long)-8998889138698315926L, (long)var3_2);
                                                                return;
                                                            }
                                                            var53_44 = (StringState4)var52_34.next();
                                                            var54_45 = var53_44.a;
                                                            var55_46 = var53_44.b;
                                                            v76 = new Object[1];
                                                            v76[0] = var16_11;
                                                            v77 = new Object[3];
                                                            v77[2] = var43_25;
                                                            v77[1] = var54_45;
                                                            v77[0] = var28_17;
                                                            var56_47 = ClientAccessor23.a(v76).e(v77);
                                                            var58_48 = var56_47 + var47_31;
                                                            v78 = new Object[1];
                                                            v78[0] = var14_10;
                                                            var60_49 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v78, (long)-9061550572622596681L, (long)var3_2) + var51_33[0];
                                                            
                                                            
                                                            v79 = var44_27;
                                                            v80 = this;
                                                        
                                                        
                                                            {
                                                                var61_50 = (int)(v79 + (v80.P.a() != false ? this.T.a(new Object[0]) : HUD.x.O.a(new Object[0])));
                                                            }
                                                            
                                                            v84 = HUD.x.ac.a();
                                                        
                                                            {
                                                                if (!v84) break block192;
                                                                v92 = this.y.a();
                                                            }
                                                            if (v92 && HUD.x.aa.a().booleanValue()) {
                                                                v93 = new Object[1];
                                                                v93[0] = var18_12;
                                                                v94 = new Object[1];
                                                                v94[0] = var8_7;
                                                                v95 = new Object[7];
                                                                v95[6] = var22_14;
                                                                v95[5] = Float.valueOf(1.0f);
                                                                v95[4] = ISO88591CryptoHelper3.a.b.a(v94);
                                                                v95[3] = (double)var61_50;
                                                                v95[2] = var58_48 + 4.0;
                                                                v95[1] = (double)var60_49;
                                                                v95[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v93, (long)-9129062782000685416L, (long)var3_2) + (var39_20 != false ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2) - var58_48 - 4.0) : 0.0));
                                                                ClientComponent73.a.r(v95);
                                                            }
                                                        }
                                                        
                                                        v96 = this.y.a();
                                                    
                                                        
                                                        if (!v96) break block193;
                                                    
                                                        {
                                                            if (!HUD.x.aa.a().booleanValue()) break block193;
                                                            v101 = new Object[1];
                                                            v101[0] = var18_12;
                                                            v102 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v101, (long)-9129062782000685416L, (long)var3_2);
                                                            if (!var39_20) break block194;
                                                        }
                                                        v103 /* !! */  = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2) - var58_48 - 4.0);
                                                        break block200;
                                                    }
                                                    v103 /* !! */  = 0.0;
                                                }
                                                v104 = new Object[6];
                                                v104[5] = HUD.x.ab.a(new Object[0]);
                                                v104[4] = (double)var61_50;
                                                v104[3] = var58_48 + 4.0;
                                                v104[2] = (double)var60_49;
                                                v104[1] = var10_8;
                                                v104[0] = (double)(v102 + v103 /* !! */ );
                                                FloatState5.g(v104);
                                            }
                                            
                                            v105 = new Object[1];
                                            v105[0] = var18_12;
                                            v106 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v105, (long)-9129062782000685416L, (long)var3_2);
                                            v107 = var39_20 != false ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2) - var58_48 - 2.0) : 2.0;
                                        
                                            var62_51 = v106 + v107;
                                            var64_35 = var62_51 + var47_31;
                                            if (var40_21) {
                                                var66_36 /* !! */  = Hud.getMobEffectSprite((Holder)var53_44.c);
                                                v109 = new Object[1];
                                                v109[0] = var14_10;
                                                var67_38 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v109, (long)-9061550572622596681L, (long)var3_2) + (double)var51_33[0] + var44_27 / 2.0 - (double)var46_30 / 2.0;
                                                this.U.add(new IntState2(var66_36 /* !! */ , (int)var62_51, (int)var67_38, var46_30));
                                            }
                                            var66_36 /* !! */  = var54_45.substring(0, var54_45.lastIndexOf(32));
                                            var67_37 = var54_45.substring(var54_45.lastIndexOf(32) + 1);
                                            
                                            if (this.N.a().booleanValue()) {
                                            }
                                            ** GOTO lbl-1000
                                        
                                            {
                                                v113 = new Object[1];
                                                v113[0] = var16_11;
                                                v114 = ClientAccessor23.a(v113);
                                                v115 = var67_37;
                                                v116 = var64_35;
                                                v117 = new Object[1];
                                                v117[0] = var14_10;
                                                v118 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v117, (long)-9061550572622596681L, (long)var3_2) + (double)var51_33[0];
                                                if (!this.M.a().booleanValue()) break block195;
                                            }
                                            v119 = new StringState9(new IntState5(var55_46 >> 16 & 255, var55_46 >> 8 & 255, var55_46 & 255), 1.0f, var24_15, 1.0f);
                                            break block201;
                                        }
                                        
                                        v120 = this.P.a();
                                    
                                        v119 = v120 != false ? this.R.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                                    }
                                    var30_39 = var43_25;
                                    var31_40 = v119;
                                    var32_41 = v118;
                                    var34_42 = v116;
                                    var36_43 = v115;
                                    
                                    v122 = new Object[6];
                                    v122[5] = var30_39;
                                    v122[4] = var31_40;
                                    v122[3] = (double)var32_41;
                                    v122[2] = (double)var34_42;
                                    v122[1] = var36_43;
                                    v122[0] = var20_13;
                                    v114.i(v122);
                                    v123 = new Object[1];
                                    v123[0] = var16_11;
                                    v124 = ClientAccessor23.a(v123);
                                    v125 /* !! */  = var66_36 /* !! */ ;
                                    v126 = new Object[1];
                                    v126[0] = var16_11;
                                    v127 = new Object[2];
                                    v127[1] = var67_37 + " ";
                                    v127[0] = var12_9;
                                    v128 = var64_35 + ClientAccessor23.a(v126).f(v127);
                                    v129 = new Object[1];
                                    v129[0] = var14_10;
                                    v130 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v129, (long)-9061550572622596681L, (long)var3_2) + (double)var51_33[0];
                                    v131 = this.M.a();
                                
                                    {
                                        if (!v131) break block196;
                                    }
                                    v134 = new StringState9(new IntState5(var55_46 >> 16 & 255, var55_46 >> 8 & 255, var55_46 & 255), 1.0f, var24_15, 1.0f);
                                    break block202;
                                }
                                
                                v135 = this.P.a();
                            
                                v134 = v135 != false ? this.Q.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                            }
                            var30_39 = var43_25;
                            var31_40 = v134;
                            var32_41 = v130;
                            var34_42 = v128;
                            var36_43 = v125 /* !! */ ;
                            
                            v137 = new Object[6];
                            v137[5] = var30_39;
                            v137[4] = var31_40;
                            v137[3] = (double)var32_41;
                            v137[2] = (double)var34_42;
                            v137[1] = var36_43;
                            v137[0] = var20_13;
                            v124.i(v137);
                        
lbl-1000:
                            // 1 sources

                            {
                                v141 = new Object[1];
                                v141[0] = var16_11;
                                v142 = ClientAccessor23.a(v141);
                                v143 /* !! */  = var66_36 /* !! */ ;
                                v144 = var64_35;
                                v145 = new Object[1];
                                v145[0] = var14_10;
                                v146 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v145, (long)-9061550572622596681L, (long)var3_2) + (double)var51_33[0];
                                if (!this.M.a().booleanValue()) break block197;
                            }
                            v147 = new StringState9(new IntState5(var55_46 >> 16 & 255, var55_46 >> 8 & 255, var55_46 & 255), 1.0f, var24_15, 1.0f);
                            break block203;
                        }
                        
                        v148 = this.P.a();
                    
                        v147 = v148 != false ? this.Q.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                    }
                    var30_39 = var43_25;
                    var31_40 = v147;
                    var32_41 = v146;
                    var34_42 = v144;
                    var36_43 = v143 /* !! */ ;
                    
                    v150 = new Object[6];
                    v150[5] = var30_39;
                    v150[4] = var31_40;
                    v150[3] = (double)var32_41;
                    v150[2] = (double)var34_42;
                    v150[1] = var36_43;
                    v150[0] = var20_13;
                    v142.i(v150);
                    v151 = new Object[1];
                    v151[0] = var16_11;
                    v152 = ClientAccessor23.a(v151);
                    v153 = var67_37;
                    v154 = new Object[1];
                    v154[0] = var16_11;
                    v155 = new Object[2];
                    v155[1] = (String)var66_36 /* !! */  + " ";
                    v155[0] = var12_9;
                    v156 = var64_35 + ClientAccessor23.a(v154).f(v155);
                    v157 = new Object[1];
                    v157[0] = var14_10;
                    v158 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v157, (long)-9061550572622596681L, (long)var3_2) + (double)var51_33[0];
                    v159 = this.M.a();
                
                    {
                        if (!v159) break block198;
                    }
                    v162 = new StringState9(new IntState5(var55_46 >> 16 & 255, var55_46 >> 8 & 255, var55_46 & 255), 1.0f, var24_15, 1.0f);
                    break block204;
                }
                
                v163 = this.P.a();
            
                v162 = v163 != false ? this.R.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            var30_39 = var43_25;
            var31_40 = v162;
            var32_41 = v158;
            var34_42 = v156;
            var36_43 = v153;
            v165 = new Object[6];
            v165[5] = var30_39;
            v165[4] = var31_40;
            v165[3] = (double)var32_41;
            v165[2] = (double)var34_42;
            v165[1] = var36_43;
            v165[0] = var20_13;
            v152.i(v165);
            var51_33[0] = var51_33[0] + var61_50;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(Object[] var1_1) {
        block5: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (GuiGraphicsExtractor)var1_1[1];
            var5_4 = ZkmStringPool.a("r", (long)8469037135489789837L, (long)var3_2);
            
            v0 = this.L.a();
            if (var5_4 != null) {
                if (v0) break block5;
            }
            ** GOTO lbl17
        
            return;
        }
        block2: while (true) {
            v0 = this.U.isEmpty();
lbl17:
            // 2 sources

            if (v0) ** GOTO lbl22
            do {
                var6_5 = (IntState2)this.U.poll();
                var2_3.blitSprite(RenderPipelines.GUI_TEXTURED, var6_5.a, var6_5.b, var6_5.c, var6_5.d, var6_5.d);
                if (var5_4 != null) continue block2;
lbl22:
                // 2 sources

            } while (var3_2 <= 0L);
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a(Object[] objectArray) {
        int n;
        long l;
        long l2;
        block5: {
            float f;
            MobEffectInstance mobEffectInstance;
            block6: {
                mobEffectInstance = (MobEffectInstance)objectArray[0];
                int n2 = (Integer)objectArray[1];
                int n3 = (Integer)objectArray[2];
                f = ((Float)objectArray[3]).floatValue();
                int n4 = (Integer)objectArray[4];
                l2 = ((long)n2 << 32 | (long)n3 << 48 >>> 32 | (long)n4 << 48 >>> 48) ^ X;
                l = l2 ^ 0x4057861AE411L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5240935512917463743L, (long)l2);
                
                n = mobEffectInstance.isAmbient();
                if (callSite == null) break block5;
            
                if (n == 0) break block6;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kN.a>";
            }
            n = Mth.floor((float)((float)mobEffectInstance.getDuration() * f));
        }
        int n5 = n;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n5;
        objectArray2[0] = l;
        return ZkmStringPool.a("r", (Object)objectArray2, (long)-5249788428157630677L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String c(Object[] objectArray) {
        String string;
        int n;
        int n2;
        block5: {
            int n3;
            int n4;
            block6: {
                long l = (Long)objectArray[0];
                int n5 = (Integer)objectArray[1];
                l = X ^ l;
                n4 = n5 / 0;
                n3 = n4 / 0;
                CallSite callSite = ZkmStringPool.a("r", (long)-7000501686523132708L, (long)l);
                n4 %= 0;
                
                n2 = n4;
                n = 0;
                if (callSite == null) break block5;
            
                {
                    if (n2 >= n) break block6;
                }
                string = n3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kN.c>" + n4;
                return string;
            }
            n2 = n3;
            n = n4;
        }
        string = n2 + ":" + n;
        return string;
    }

    static {
        X = 13687096987020L;
        ab = new HashMap(13);
        K = new Effects();
    }

    private static String c(byte[] byArray) {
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

