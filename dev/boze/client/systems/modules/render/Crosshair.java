/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BelowAboveMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.FloatState5;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Crosshair
extends Module {
    public static final Crosshair x;
    private final ToggleOption y;
    private final ClientColorBindingImpl z;
    private final SliderOption A;
    private final SliderOption B;
    private final ToggleOption C;
    private final ModeOption D;
    private final SliderOption E;
    private final SliderOption F;
    private final SliderOption G;
    private final ToggleOption H;
    private final ClientColorBindingImpl I;
    private final ClientColorBindingImpl J;
    private static final long K;
    private static final Map N;

    private Crosshair() {
        long l;
        long l2 = l = K ^ 0x68266B2E1306L;
        long l3 = l2 ^ 0x19CF06A145B5L;
        long l4 = l2 ^ 0x29F1BB8588A9L;
        long l5 = l2 ^ 0x5905B68CC696L;
        long l6 = l2 ^ 0x598FE2663229L;
        long l7 = l2 ^ 0x1B4094BF1D86L;
        super("Crosshair", "Draws a custom crosshair on your screen", HudGraphMode.Render, l7);
        this.y = new ToggleOption("Rounded", false, "Rounded crosshair");
        this.z = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.a, "The color of the crosshair");
        this.A = new SliderOption("Length", 5.0, 1.0, 50.0, 0.1, "The length of the crosshair");
        this.B = new SliderOption("Width", 1.0, 1.0, 15.0, 0.1, "The width of the crosshair");
        this.C = new ToggleOption("Cooldown", true, "Draw attack cooldown bar near crosshair");
        this.D = new ModeOption("Position", BelowAboveMode.Below, "Position of the cooldown bar relative to crosshair", l4, (OptionBase)this.C);
        this.E = new SliderOption("Gap", 4.0, 0.0, 20.0, 0.5, "Gap between crosshair and cooldown bar", l6, this.C);
        this.F = new SliderOption("BarWidth", 9.0, 4.0, 30.0, 0.5, "Half-width of the cooldown bar (total width = 2x)", l6, this.C);
        this.G = new SliderOption("BarHeight", 2.0, 1.0, 10.0, 0.5, "Height of the cooldown bar", l6, this.C);
        this.H = new ToggleOption("BarRounded", false, l5, "Rounded corners on the cooldown bar", (OptionBase)this.C);
        this.I = new ClientColorBindingImpl(l3, "Background", ISO88591CryptoHelper3.c, "Color of the empty part of the cooldown bar", (OptionBase)this.C);
        this.J = new ClientColorBindingImpl(l3, "Foreground", ISO88591CryptoHelper3.a, "Color of the filled part of the cooldown bar", (OptionBase)this.C);
        this.z.o = true;
        this.I.o = true;
        this.J.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(GuiHelper var1_1) {
        block42: {
            block43: {
                block44: {
                    block41: {
                        v0 = var2_2 = Crosshair.K ^ 53253450769995L;
                        var4_3 = v0 ^ 41799971453380L;
                        var6_4 = v0 ^ 37295772300518L;
                        var8_5 = v0 ^ 71977894539580L;
                        var10_6 = ZkmStringPool.a("r", (long)-1172210592166779872L, (long)var2_2);
                        
                        v1 = Crosshair.l.gui.hud.isHidden();
                    
                        {
                            if (v1 != false) return;
                        }
                        
                        if (!Crosshair.l.options.getCameraType().isFirstPerson()) {
                            return;
                        }
                    
                        var11_7 = (double)Crosshair.l.getWindow().getGuiScaledWidth() / 2.0;
                        var13_8 = (double)Crosshair.l.getWindow().getGuiScaledHeight() / 2.0;
                        
                        FloatState5.c(new Object[0]);
                        v5 = new Object[6];
                        v5[5] = this.z.a(new Object[0]);
                        v5[4] = (double)this.B.a(new Object[0]);
                        v5[3] = (double)this.B.a(new Object[0]);
                        v5[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                        v5[1] = var8_5;
                        v5[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                        FloatState5.g(v5);
                    
                        {
                            if (!this.y.a().booleanValue()) break block41;
                        }
                        v9 = new Object[8];
                        v9[7] = this.z.a(new Object[0]);
                        v9[6] = var6_4;
                        v9[5] = this.B.a(new Object[0]) / 2.0;
                        v9[4] = 9;
                        v9[3] = (double)this.B.a(new Object[0]);
                        v9[2] = (double)this.A.a(new Object[0]);
                        v9[1] = var13_8 - this.B.a(new Object[0]) / 2.0;
                        v9[0] = var11_7 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                        FloatState5.n(v9);
                        v10 = new Object[8];
                        v10[7] = this.z.a(new Object[0]);
                        v10[6] = var6_4;
                        v10[5] = this.B.a(new Object[0]) / 2.0;
                        v10[4] = 6;
                        v10[3] = (double)this.B.a(new Object[0]);
                        v10[2] = (double)this.A.a(new Object[0]);
                        v10[1] = var13_8 - this.B.a(new Object[0]) / 2.0;
                        v10[0] = var11_7 + this.B.a(new Object[0]) / 2.0;
                        FloatState5.n(v10);
                        v11 = new Object[8];
                        v11[7] = this.z.a(new Object[0]);
                        v11[6] = var6_4;
                        v11[5] = this.B.a(new Object[0]) / 2.0;
                        v11[4] = 3;
                        v11[3] = (double)this.A.a(new Object[0]);
                        v11[2] = (double)this.B.a(new Object[0]);
                        v11[1] = var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                        v11[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                        FloatState5.n(v11);
                        v12 = new Object[8];
                        v12[7] = this.z.a(new Object[0]);
                        v12[6] = var6_4;
                        v12[5] = this.B.a(new Object[0]) / 2.0;
                        v12[4] = 12;
                        v12[3] = (double)this.A.a(new Object[0]);
                        v12[2] = (double)this.B.a(new Object[0]);
                        v12[1] = var13_8 + this.B.a(new Object[0]) / 2.0;
                        v12[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                        FloatState5.n(v12);
                        break block44;
                    }
                    v13 = new Object[6];
                    v13[5] = this.z.a(new Object[0]);
                    v13[4] = (double)this.B.a(new Object[0]);
                    v13[3] = (double)this.A.a(new Object[0]);
                    v13[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                    v13[1] = var8_5;
                    v13[0] = var11_7 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                    FloatState5.g(v13);
                    v14 = new Object[6];
                    v14[5] = this.z.a(new Object[0]);
                    v14[4] = (double)this.B.a(new Object[0]);
                    v14[3] = (double)this.A.a(new Object[0]);
                    v14[2] = var13_8 - this.B.a(new Object[0]) / 2.0;
                    v14[1] = var8_5;
                    v14[0] = var11_7 + this.B.a(new Object[0]) / 2.0;
                    FloatState5.g(v14);
                    v15 = new Object[6];
                    v15[5] = this.z.a(new Object[0]);
                    v15[4] = (double)this.A.a(new Object[0]);
                    v15[3] = (double)this.B.a(new Object[0]);
                    v15[2] = var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]);
                    v15[1] = var8_5;
                    v15[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                    FloatState5.g(v15);
                    v16 = new Object[6];
                    v16[5] = this.z.a(new Object[0]);
                    v16[4] = (double)this.A.a(new Object[0]);
                    v16[3] = (double)this.B.a(new Object[0]);
                    v16[2] = var13_8 + this.B.a(new Object[0]) / 2.0;
                    v16[1] = var8_5;
                    v16[0] = var11_7 - this.B.a(new Object[0]) / 2.0;
                    FloatState5.g(v16);
                }
                
                if (!this.C.a().booleanValue()) break block42;
            
                {
                    if (Crosshair.l.player == null) break block42;
                }
                var15_9 = Crosshair.l.player.getAttackStrengthScale(0.0f);
                
                if (!(var15_9 < 1.0f)) break block42;
            
                var16_10 = this.F.a(new Object[0]);
                var18_11 = this.G.a(new Object[0]);
                var20_12 = this.E.a(new Object[0]);
                var22_13 = this.D.a() == BelowAboveMode.Above ? var13_8 - this.B.a(new Object[0]) / 2.0 - this.A.a(new Object[0]) - var20_12 - var18_11 : var13_8 + this.B.a(new Object[0]) / 2.0 + this.A.a(new Object[0]) + var20_12;
                var24_14 = var11_7 - var16_10;
                var26_15 = var16_10 * 2.0;
                var28_16 = var26_15 * (double)var15_9;
                
                if (this.H.a().booleanValue()) {
                }
                ** GOTO lbl-1000
            
                var30_17 = var18_11 / 2.0;
                
                v22 = new Object[8];
                v22[7] = this.I.a(new Object[0]);
                v22[6] = var6_4;
                v22[5] = var30_17;
                v22[4] = 15;
                v22[3] = var18_11;
                v22[2] = var26_15;
                v22[1] = var22_13;
                v22[0] = var24_14;
                FloatState5.n(v22);
                v23 = var28_16;
                v24 = 0.0;
            
                {
                    if (!(v23 > v24)) break block43;
                }
                v27 = new Object[8];
                v27[7] = this.J.a(new Object[0]);
                v27[6] = var6_4;
                v27[5] = var30_17;
                v27[4] = 15;
                v27[3] = var18_11;
                v27[2] = var28_16;
                v27[1] = var22_13;
                v27[0] = var24_14;
                FloatState5.n(v27);
            }
            
            break block42;
        
lbl-1000:
            // 1 sources

            {
                v30 = new Object[6];
                v30[5] = this.I.a(new Object[0]);
                v30[4] = var18_11;
                v30[3] = var26_15;
                v30[2] = var22_13;
                v30[1] = var8_5;
                v30[0] = var24_14;
                FloatState5.g(v30);
            }
            
            if (var28_16 > 0.0) {
                v31 = new Object[6];
                v31[5] = this.J.a(new Object[0]);
                v31[4] = var18_11;
                v31[3] = var28_16;
                v31[2] = var22_13;
                v31[1] = var8_5;
                v31[0] = var24_14;
                FloatState5.g(v31);
            }
        
        }
        v33 = new Object[1];
        v33[0] = var4_3;
        FloatState5.d(v33);
    }

    static {
        K = 5092441509708L;
        N = new HashMap(13);
        x = new Crosshair();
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

