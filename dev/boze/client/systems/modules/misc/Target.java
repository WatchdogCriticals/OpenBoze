/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.PlayerSkin
 *  net.minecraft.world.scores.DisplaySlot
 *  net.minecraft.world.scores.Objective
 *  net.minecraft.world.scores.ReadOnlyScoreInfo
 *  net.minecraft.world.scores.ScoreHolder
 *  net.minecraft.world.scores.Scoreboard
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BarNumberMode;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Target
extends Scale
implements ClientAccessor18 {
    public static final Target K;
    private final ValueSetting2 L;
    private final ModeOption M;
    private final ToggleOption N;
    private final ClientColorBindingImpl O;
    private final ToggleOption P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ClientColorBindingImpl S;
    private final ClientColorBindingImpl T;
    private double U;
    private double V;
    private static final long W;
    private static final Map Z;

    public Target() {
        long l;
        long l2 = l = W ^ 0x6C00AF24D5DEL;
        long l3 = l2 ^ 0x3D704D87FFBCL;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x5F0E31D68FEL;
        long l5 = l2 ^ 0x5DB89ECE1A1FL;
        long l6 = l2 ^ 0x453A5330EBDDL;
        super((short)n, n2, n3, "Target", "Shows the target", 150.0, 50.0);
        this.L = new ValueSetting2("Range", 30, 3, 250, 1, "Max range to show target");
        this.M = new ModeOption("Health", BarNumberMode.Bar, "Health display mode");
        this.N = new ToggleOption("Custom", false, "Use custom theme settings");
        this.O = new ClientColorBindingImpl(l4, "Name", ISO88591CryptoHelper3.a, "Name color", (OptionBase)this.N);
        this.P = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.N);
        this.Q = new ClientColorBindingImpl("Health", ISO88591CryptoHelper3.g, "Health color");
        this.R = new ClientColorBindingImpl("HealthBar", ISO88591CryptoHelper3.R, "Health bar background color");
        this.S = new ClientColorBindingImpl("Absorption", ISO88591CryptoHelper3.S, "Absorption color");
        this.T = new ClientColorBindingImpl("AbsorptionBar", ISO88591CryptoHelper3.T, "Absorption bar background color");
        Object[] objectArray = new Object[2];
        objectArray[1] = l5;
        objectArray[0] = 0.5;
        this.x.c(objectArray);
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
        block140: {
            block139: {
                block136: {
                    block138: {
                        block137: {
                            block135: {
                                block142: {
                                    block134: {
                                        block133: {
                                            block131: {
                                                block141: {
                                                    block129: {
                                                        block130: {
                                                            block128: {
                                                                var2_2 = (Long)var1_1[0];
                                                                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                v0 = var2_2;
                                                                var5_4 = v0 ^ 48832421252934L;
                                                                var7_5 = v0 ^ 28862062446299L;
                                                                var9_6 = v0 ^ 135926657432569L;
                                                                var11_7 = v0 ^ 29246134977891L;
                                                                var13_8 = v0 ^ 135009990861182L;
                                                                var15_9 = v0 ^ 26411641879116L;
                                                                var17_10 = v0 ^ 91697474739804L;
                                                                var19_11 = v0 ^ 53876145232865L;
                                                                var21_12 = v0 ^ 127906343215137L;
                                                                var23_13 = v0 ^ 136454285082817L;
                                                                var25_14 = v0 ^ 22747422839635L;
                                                                var27_15 = v0 ^ 63377432250946L;
                                                                var29_16 = v0 ^ 17150374821820L;
                                                                v1 = new Object[1];
                                                                v1[0] = var21_12;
                                                                var39_17 = ClientComponent138.a(v1);
                                                                var38_18 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                                                                
                                                                if (var39_17 == null) break block128;
                                                            
                                                                if (Target.l.player.connection.getPlayerInfo(var39_17.getUUID()) != null && !(Target.l.player.distanceTo((Entity)var39_17) > (float)this.L.a(new Object[0]).intValue())) break block141;
                                                            }
                                                            
                                                            v6 = Target.l.gui.screen() instanceof ClickGuiScreen;
                                                        
                                                            {
                                                                if (!v6) break block129;
                                                            }
                                                            
                                                            
                                                            if (!ClickGuiScreen.j.k) break block129;
                                                        
                                                            v10 = new Object[1];
                                                            v10[0] = var23_13;
                                                            v11 = new Object[2];
                                                            v11[1] = "Example42";
                                                            v11[0] = var13_8;
                                                            this.U = ClientAccessor23.a(v10).f(v11);
                                                            v12 = new Object[1];
                                                            v12[0] = var23_13;
                                                            v13 = new Object[1];
                                                            v13[0] = var5_4;
                                                            this.V = ClientAccessor23.a(v12).h(v13);
                                                            v14 = new Object[1];
                                                            v14[0] = var11_7;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-8991434789531350543L, (long)var2_2);
                                                            v15 = HUD.x.ac.a();
                                                        
                                                            
                                                            
                                                            if (!v15) break block130;
                                                        
                                                        
                                                            {
                                                                if (!this.y.a().booleanValue()) break block130;
                                                            }
                                                            v21 = new Object[1];
                                                            v21[0] = var25_14;
                                                            v22 = new Object[1];
                                                            v22[0] = var19_11;
                                                            v23 = new Object[1];
                                                            v23[0] = var15_9;
                                                            v24 = new Object[7];
                                                            v24[6] = var29_16;
                                                            v24[5] = Float.valueOf(1.0f);
                                                            v24[4] = ISO88591CryptoHelper3.a.b.a(v23);
                                                            v24[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                            v24[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                            v24[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-9061550572622596681L, (long)var2_2);
                                                            v24[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-9129062782000685416L, (long)var2_2);
                                                            ClientComponent73.a.r(v24);
                                                        }
                                                        
                                                        v25 = this.y.a();
                                                    
                                                        if (v25) {
                                                            v27 = new Object[1];
                                                            v27[0] = var25_14;
                                                            v28 = new Object[1];
                                                            v28[0] = var19_11;
                                                            v29 = new Object[6];
                                                            v29[5] = HUD.x.ab.a(new Object[0]);
                                                            v29[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                            v29[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                            v29[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-9061550572622596681L, (long)var2_2);
                                                            v29[1] = var17_10;
                                                            v29[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)-9129062782000685416L, (long)var2_2);
                                                            FloatState5.g(v29);
                                                        }
                                                    }
                                                    return;
                                                }
                                                v30 = new Object[1];
                                                v30[0] = var23_13;
                                                v31 = new Object[2];
                                                v31[1] = ZkmStringPool.a("\u00fd", (Object)var39_17.getName(), (long)-9023529591125735438L, (long)var2_2);
                                                v31[0] = var13_8;
                                                v32 = new Object[1];
                                                v32[0] = var23_13;
                                                v33 = new Object[2];
                                                v33[1] = "Example42";
                                                v33[0] = var13_8;
                                                this.U = Math.max(ClientAccessor23.a(v30).f(v31), ClientAccessor23.a(v32).f(v33));
                                                v34 = new Object[1];
                                                v34[0] = var23_13;
                                                v35 = new Object[1];
                                                v35[0] = var5_4;
                                                this.V = ClientAccessor23.a(v34).h(v35);
                                                v36 = new Object[1];
                                                v36[0] = var11_7;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)-8991434789531350543L, (long)var2_2);
                                                
                                                
                                                if (!HUD.x.ac.a().booleanValue()) break block131;
                                            
                                            
                                                if (this.y.a().booleanValue() && HUD.x.aa.a().booleanValue()) {
                                                    v43 = new Object[1];
                                                    v43[0] = var25_14;
                                                    v44 = new Object[1];
                                                    v44[0] = var19_11;
                                                    v45 = new Object[1];
                                                    v45[0] = var15_9;
                                                    v46 = new Object[7];
                                                    v46[6] = var29_16;
                                                    v46[5] = Float.valueOf(1.0f);
                                                    v46[4] = ISO88591CryptoHelper3.a.b.a(v45);
                                                    v46[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                                    v46[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                                    v46[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-9061550572622596681L, (long)var2_2);
                                                    v46[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)-9129062782000685416L, (long)var2_2);
                                                    ClientComponent73.a.r(v46);
                                                }
                                            }
                                            
                                            v47 = this.y.a();
                                        
                                            
                                            if (!v47) break block133;
                                        
                                            {
                                                if (!HUD.x.aa.a().booleanValue()) break block133;
                                            }
                                            v51 = new Object[1];
                                            v51[0] = var25_14;
                                            v52 = new Object[1];
                                            v52[0] = var19_11;
                                            v53 = new Object[6];
                                            v53[5] = HUD.x.ab.a(new Object[0]);
                                            v53[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                            v53[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                            v53[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-9061550572622596681L, (long)var2_2);
                                            v53[1] = var17_10;
                                            v53[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v51, (long)-9129062782000685416L, (long)var2_2);
                                            FloatState5.g(v53);
                                        }
                                        v54 = new Object[1];
                                        v54[0] = var9_6;
                                        var40_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)-8986055061691023570L, (long)var2_2);
                                        
                                        v55 = new Object[1];
                                        v55[0] = var23_13;
                                        v56 = ClientAccessor23.a(v55);
                                        v57 = ZkmStringPool.a("\u00fd", (Object)var39_17.getName(), (long)-9023529591125735438L, (long)var2_2);
                                        v58 = new Object[1];
                                        v58[0] = var25_14;
                                        v59 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-9129062782000685416L, (long)var2_2) + var40_19 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                                        v60 = new Object[1];
                                        v60[0] = var19_11;
                                        v61 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v60, (long)-9061550572622596681L, (long)var2_2) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2);
                                        v62 = this;
                                    
                                        {
                                            v65 = v62.N.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                                        }
                                        
                                        v66 = this.N;
                                    
                                        {
                                            var31_20 = v66.a() != false ? this.P.a() : HUD.x.M.a();
                                        }
                                        var32_23 = v65;
                                        var33_26 = v61;
                                        var35_27 = v59;
                                        var37_28 = v57;
                                        v69 = new Object[6];
                                        v69[5] = var31_20;
                                        v69[4] = var32_23;
                                        v69[3] = (double)var33_26;
                                        v69[2] = (double)var35_27;
                                        v69[1] = var37_28;
                                        v69[0] = var27_15;
                                        v56.i(v69);
                                        var42_29 = var39_17.getHealth();
                                        var43_30 = var39_17.getAbsorptionAmount();
                                        
                                        v70 = Target.l.getCurrentServer();
                                    
                                        {
                                            if (v70 == null) break block134;
                                        }
                                        
                                        v73 = Target.l.getCurrentServer().ip;
                                    
                                        {
                                            if (v73 == null) break block134;
                                        }
                                        
                                        if (!Target.l.getCurrentServer().ip.contains("hoplite.gg")) break block134;
                                    
                                        v77 = true;
                                        break block142;
                                    }
                                    v77 = var44_31 = false;
                                }
                                if (var44_31) {
                                    v78 = new Object[2];
                                    v78[1] = var7_5;
                                    v78[0] = var39_17;
                                    var45_32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v78, (long)-8962437947192138374L, (long)var2_2);
                                    
                                    if (var45_32 == null) break block135;
                                
                                    var42_29 = var45_32.floatValue();
                                    var43_30 = 0.0f;
                                }
                            }
                            var45_32 = String.format("%.1f", new Object[]{Float.valueOf(var42_29)});
                            v80 = new Object[1];
                            v80[0] = var23_13;
                            v81 = new Object[2];
                            v81[1] = var45_32;
                            v81[0] = var13_8;
                            var46_33 = ClientAccessor23.a(v80).f(v81);
                            v82 = new Object[1];
                            v82[0] = var25_14;
                            var48_34 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v82, (long)-9129062782000685416L, (long)var2_2) + var40_19 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                            v83 = new Object[1];
                            v83[0] = var19_11;
                            var50_35 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v83, (long)-9061550572622596681L, (long)var2_2) + this.V + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2) * 2.0;
                            var52_36 = 0.0;
                            var54_37 = 0.0;
                            var56_38 = 0.0;
                            var58_39 = 0.0;
                            
                            v84 = this.M.a();
                            v85 = BarNumberMode.Number;
                        
                            {
                                if (v84 == v85) break block136;
                                if (var43_30 != 0.0f) ** GOTO lbl404
                            }
                            if (this.M.a() != BarNumberMode.Both) ** GOTO lbl395
                            var52_36 = Math.max(0.0, this.U - var46_33 - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2));
                            
                            break block137;
lbl395:
                            // 1 sources

                            v91 = this;
                        
                            var52_36 = v91.U;
                        }
                        var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                        
                        break block136;
lbl404:
                        // 1 sources

                        v93 = var39_17.getMaxHealth();
                    
                        var60_40 = v93;
                        var61_42 = 16.0f;
                        var62_43 = var60_40 + var61_42;
                        
                        if (this.M.a() != BarNumberMode.Both) break block138;
                    
                        var63_45 = Math.max(0.0, this.U - var46_33 - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2));
                        var52_36 = var63_45 * (double)var60_40 / (double)var62_43;
                        var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                        var56_38 = var63_45 * (double)var61_42 / (double)var62_43;
                        var58_39 = var56_38 * (double)var43_30 / (double)var61_42;
                        break block136;
                    }
                    var52_36 = this.U * (double)var60_40 / (double)var62_43;
                    var54_37 = var52_36 * (double)var42_29 / (double)var39_17.getMaxHealth();
                    var56_38 = this.U * (double)var61_42 / (double)var62_43;
                    var58_39 = var56_38 * (double)var43_30 / (double)var61_42;
                }
                
                
                if (this.M.a() == BarNumberMode.Number) break block139;
            
            
                {
                    v100 = new Object[6];
                    v100[5] = this.R.a(new Object[0]);
                    v100[4] = this.V;
                    v100[3] = var52_36;
                    v100[2] = (double)var50_35;
                    v100[1] = var17_10;
                    v100[0] = (double)var48_34;
                    FloatState5.g(v100);
                    v101 = new Object[6];
                    v101[5] = this.Q.a(new Object[0]);
                    v101[4] = this.V;
                    v101[3] = var54_37;
                    v101[2] = (double)var50_35;
                    v101[1] = var17_10;
                    v101[0] = (double)var48_34;
                    FloatState5.g(v101);
                    v102 = var56_38;
                    v103 = 0.0;
                    if (!(v102 > v103)) break block139;
                }
                v104 = new Object[6];
                v104[5] = this.T.a(new Object[0]);
                v104[4] = this.V;
                v104[3] = var56_38;
                v104[2] = (double)var50_35;
                v104[1] = var17_10;
                v104[0] = (double)(var48_34 + var52_36);
                FloatState5.g(v104);
                var31_21 = this.S.a(new Object[0]);
                var32_24 = this.V;
                var34_46 = var58_39;
                var36_47 = var50_35;
                v105 = new Object[6];
                v105[5] = var31_21;
                v105[4] = var32_24;
                v105[3] = var34_46;
                v105[2] = (double)var36_47;
                v105[1] = var17_10;
                v105[0] = (double)(var48_34 + var52_36);
                FloatState5.g(v105);
            }
            
            
            if (this.M.a() == BarNumberMode.Bar) break block140;
        
            v107 = this.M.a();
            v108 = BarNumberMode.Number;
        
            
            v110 = v107 == v108 ? var48_34 : var48_34 + var52_36 + var56_38 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9221048033016621611L, (long)var2_2);
        
            var60_41 = v110;
            v112 = new Object[1];
            v112[0] = var23_13;
            v113 = new Object[1];
            v113[0] = var5_4;
            var62_44 = var50_35 + (this.V - ClientAccessor23.a(v112).h(v113)) / 2.0;
            
            v114 = new Object[1];
            v114[0] = var23_13;
            v115 = ClientAccessor23.a(v114);
            v116 = var45_32;
            v117 = var60_41;
            v118 = var62_44;
            v119 = this;
        
            {
                v122 = v119.N.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v123 = this.N;
        
            {
                var31_22 = v123.a() != false ? this.P.a() : HUD.x.M.a();
            }
            var32_25 = v122;
            var33_26 = v118;
            var35_27 = v117;
            var37_28 = v116;
            v126 = new Object[6];
            v126[5] = var31_22;
            v126[4] = var32_25;
            v126[3] = (double)var33_26;
            v126[2] = (double)var35_27;
            v126[1] = var37_28;
            v126[0] = var27_15;
            v115.i(v126);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        Player player;
        long l;
        long l2;
        long l3;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l4;
        block11: {
            block12: {
                l4 = (Long)objectArray[0];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                long l5 = l4;
                l3 = l5 ^ 0x47AF68606D8AL;
                long l6 = l5 ^ 0x2FBE839164AL;
                l2 = l5 ^ 0xD30883E4D92L;
                l = l5 ^ 0x621F20112538L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                player = ClientComponent138.a(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)8469037135489789837L, (long)l4);
                
                if (player == null) return;
            
                {
                    localPlayer = Target.l.player;
                    if (callSite == null) break block11;
                    if (!(localPlayer.distanceTo((Entity)player) > (float)this.L.a(new Object[0]).intValue())) break block12;
                    return;
                }
            }
            localPlayer = Target.l.player;
        }
        PlayerInfo playerInfo = localPlayer.connection.getPlayerInfo(player.getUUID());
        
        if (playerInfo == null) {
            return;
        }
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        int n = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8439860220549777733L, (long)l4) + 0.5);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)guiGraphicsExtractor, (PlayerSkin)playerInfo.getSkin(), (int)((int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)8585122493168347379L, (long)l4) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8530722610078884798L, (long)l4))), (int)((int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)8382766177692697564L, (long)l4) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8530722610078884798L, (long)l4) + 0.5)), (int)n);
    }

    private void K(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = W ^ l) ^ 0x7DBE0DC11A45L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2519509634862980754L, (long)l) + this.U + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2428644759889933417L, (long)l) * 3.0);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2331298205446906008L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)2519509634862980754L, (long)l) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2428644759889933417L, (long)l) * 2.0);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)2495416544593753814L, (long)l);
    }

    private double p(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = W ^ l;
        return this.V * 2.0 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2246775647504911091L, (long)l);
    }

    private double q(Object[] objectArray) {
        return this.V * 0.2;
    }

    private Float a(Object[] objectArray) {
        block4: {
            Player player = (Player)objectArray[0];
            long l = (Long)objectArray[1];
            l = W ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7054713235765525474L, (long)l);
            try {
                ReadOnlyScoreInfo readOnlyScoreInfo;
                block5: {
                    Scoreboard scoreboard = Target.l.level.getScoreboard();
                    Objective objective = scoreboard.getDisplayObjective(DisplaySlot.LIST);
                    if (objective == null) break block4;
                    ScoreHolder scoreHolder = ScoreHolder.fromGameProfile((GameProfile)player.getGameProfile());
                    ReadOnlyScoreInfo readOnlyScoreInfo2 = scoreboard.getPlayerScoreInfo(scoreHolder, objective);
                    try {
                        readOnlyScoreInfo = readOnlyScoreInfo2;
                        if (callSite == null) break block5;
                        if (readOnlyScoreInfo == null) break block4;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)6919188121607835450L, (long)l);
                    }
                    readOnlyScoreInfo = readOnlyScoreInfo2;
                }
                return Float.valueOf(readOnlyScoreInfo.value());
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return null;
    }

    static {
        W = 31578958603487L;
        Z = new HashMap(13);
        K = new Target();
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

