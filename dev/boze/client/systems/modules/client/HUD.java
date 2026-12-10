/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class HUD
extends Module {
    public static final HUD x;
    public final ToggleOption y;
    private final ValueSetting4 z;
    public final SliderOption A;
    public final SliderOption B;
    public final ValueSetting2 C;
    public final ValueSetting2 D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ToggleOption G;
    public final ToggleOption H;
    private final ValueSetting4 I;
    public final ClientColorBindingImpl J;
    public final ClientColorBindingImpl K;
    public final ClientColorBindingImpl L;
    public final ToggleOption M;
    public final ToggleOption N;
    public final SliderOption O;
    public final ValueSetting2 P;
    public final ModeOption Q;
    public final ValueSetting9 R;
    private final ValueSetting4 S;
    public final ValueSetting2 T;
    public final ClientColorBindingImpl U;
    public final ClientColorBindingImpl V;
    public final ToggleOption W;
    public final ClientColorBindingImpl X;
    public final ClientColorBindingImpl Y;
    public final ToggleOption Z;
    public final ToggleOption aa;
    public final ClientColorBindingImpl ab;
    public final ToggleOption ac;
    public final ClientColorBindingImpl ad;
    public final ValueSetting2 ae;
    public final ModeOption af;
    public final ValueSetting9 ag;
    public final ValueSetting2 ah;
    public final ValueSetting9 ai;
    public final ModeOption aj;
    public final ToggleOption ak;
    public final ValueSetting9 al;
    public final ValueSetting9 am;
    public final ValueSetting9 an;
    public final ToggleOption ao;
    private static final long bb;
    private static final Map fb;

    public HUD() {
        long l;
        long l2 = l = bb ^ 0x3430873A5932L;
        long l3 = l2 ^ 0x1EF35CE95A1FL;
        long l4 = l2 ^ 0x705C8608E7BL;
        long l5 = l2 ^ 0x7758AA801E7CL;
        long l6 = l2 ^ 0x7CF3C5CC0577L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x5E39ECC4D93CL;
        long l8 = l2 ^ 0x3A20DFAA9F80L;
        long l9 = l2 ^ 0x24E7A6CD472DL;
        long l10 = l2 ^ 0x5EB3B82E2D83L;
        long l11 = l2 ^ 0x6A4ED7FAEED9L;
        long l12 = l2 ^ 0x374E16090321L;
        int n4 = (int)(l12 >>> 32);
        int n5 = (int)(l12 << 32 >>> 48);
        int n6 = (int)(l12 << 48 >>> 48);
        super("HUD", "Boze HUD", HudGraphMode.Client, l9, MainVisualsMode.Visuals);
        this.y = new ToggleOption("Render", true, "Render the HUD");
        this.z = new ValueSetting4("Layout", "HUD layout settings");
        this.A = new SliderOption("Scale", 1.0, 0.25, 2.25, 0.05, "Global HUD Scale", l10, this.z);
        this.B = new SliderOption("Margin", 0.005, 0.0, 0.1, 0.001, "Margin between HUD and screen edge\nAs a percentage of screen width/height\n", l10, this.z);
        this.C = new ValueSetting2(n4, (short)n5, "HPadding", 2, (char)n6, 0, 5, 1, "Horizontal Padding", this.z);
        this.D = new ValueSetting2(n4, (short)n5, "VPadding", 1, (char)n6, 0, 5, 1, "Vertical Padding", this.z);
        this.E = new ToggleOption("ChatOffset", true, l7, "Offset HUD modules when typing in chat", (OptionBase)this.z);
        this.F = new ToggleOption("ToastOffset", true, l7, "Offset HUD modules when toasts pop up", (OptionBase)this.z);
        this.G = new ToggleOption("EffectsOffset", true, l7, "Offset HUD modules when you have status effects", (OptionBase)this.z);
        this.H = new ToggleOption("Overlap", false, l7, "Allow HUD modules to overlap", (OptionBase)this.z);
        this.I = new ValueSetting4("Theme", "Global HUD theme settings\nEach HUD element has an option to use a custom theme\n");
        this.J = new ClientColorBindingImpl(l3, "AccentText", ISO88591CryptoHelper3.j, "Text color", (OptionBase)this.I);
        this.K = new ClientColorBindingImpl(l3, "PrimaryText", ISO88591CryptoHelper3.a, "Text color", (OptionBase)this.I);
        this.L = new ClientColorBindingImpl(l3, "SecondaryText", ISO88591CryptoHelper3.O, "Text color", (OptionBase)this.I);
        this.M = new ToggleOption("Shadow", false, l7, "Text shadow", (OptionBase)this.I);
        this.N = new ToggleOption("FlipOrder", false, l7, "Flip prefix and suffix order", (OptionBase)this.I);
        this.O = new SliderOption("LineSpacing", 1.5, 0.0, 3.0, 0.05, "Spacing between lines\nFor multi-line HUD elements\n", l10, this.I);
        this.P = new ValueSetting2("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)");
        this.Q = new ModeOption(l8, "Original", KeepAddMode.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x5C314F96A709L;
                    CallSite callSite = ZkmStringPool.a("r", (long)4280477767004074236L, (long)l);
                    
                    bl = this.P.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.P);
        this.R = new ValueSetting9("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x135549C9ED17L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8348761210190770048L, (long)l);
                    
                    bl = this.P.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l5, this.P);
        this.S = new ValueSetting4("Graph", "Global HUD graph theme settings\nEach HUD graph has an option to use a custom theme\n");
        this.T = new ValueSetting2(n4, (short)n5, "Length", 100, (char)n6, 10, 1200, 1, "Length of the line", this.S);
        this.U = new ClientColorBindingImpl(l3, "LineTop", ISO88591CryptoHelper3.a, "Line top color", (OptionBase)this.S);
        this.V = new ClientColorBindingImpl(l3, "LineBottom", ISO88591CryptoHelper3.a, "Line bottom color", (OptionBase)this.S);
        this.W = new ToggleOption("Minimalistic", false, l7, "No text, just draw the line", (OptionBase)this.S);
        this.X = new ClientColorBindingImpl(l4, "Header", ISO88591CryptoHelper3.a, "Header color", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x488C94B16D63L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-889291809476071436L, (long)l);
                    
                    bl = this.W.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.S);
        this.Y = new ClientColorBindingImpl(l4, "Values", ISO88591CryptoHelper3.a, "Values color", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x234B25AF25A9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5060022176317066660L, (long)l);
                    
                    bl = this.W.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.S);
        this.Z = new ToggleOption("Shadow", false, "Text shadow", l11, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x718BC15D2DEDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5655568528934716904L, (long)l);
                    
                    bl = this.W.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.S);
        this.aa = new ToggleOption("DoBackground", true, "Draw background for HUD");
        this.ab = new ClientColorBindingImpl("Background", ISO88591CryptoHelper3.P, "Background color", this.aa::a);
        this.ac = new ToggleOption("Outline", false, "Outline", this.aa::a);
        this.ad = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Outline color", (OptionBase)this.ac);
        this.ae = new ValueSetting2(n4, (short)n5, "Radius", 3, (char)n6, 0, 15, 1, "Outline radius", this.ac);
        this.af = new ModeOption(l8, "Quality", LowMediumMode.Medium, "Outline quality", () -> {
            int n;
            long l = bb ^ 0x3CC8DFC27802L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1816659789888832875L, (long)l);
            
            n = this.ae.a(new Object[0]);
            if (callSite != false) return n != 0;
        
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        }, this.ac);
        this.ag = new ValueSetting9("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n2, this.ac, n3);
        this.ah = new ValueSetting2(n4, (short)n5, "Bloom", 0, (char)n6, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.ac);
        this.ai = new ValueSetting9("Spread", 1.0f, 0.1f, 10.0f, 0.1f, "Bloom spread factor", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x29DB8155617CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-211042239969757559L, (long)l);
                    
                    bl = this.ah.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l5, this.ac);
        this.aj = new ModeOption(l8, "Original", KeepAddMode.Keep, "How to handle original outline with bloom\n - Off: Only bloom, no original\n - Keep: Original outline + glow only outside outline\n - Add: Original outline + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x7405D6498C86L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1318891989587676689L, (long)l);
                    
                    bl = this.ah.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ac);
        this.ak = new ToggleOption("Parallax", false, "HUD parallax effect\nHUD elements lag behind camera rotation and overshoot when stopping\n");
        this.al = new ValueSetting9("Intensity", 0.5f, 0.1f, 2.0f, n, 0.05f, "How many pixels of offset per degree of rotation\nHigher = more dramatic parallax\n", (short)n2, this.ak, n3);
        this.am = new ValueSetting9("Smoothing", 0.25f, 0.01f, 0.5f, n, 0.01f, "Spring damping ratio\nLower = more floaty/laggy, higher = snappier\n", (short)n2, this.ak, n3);
        this.an = new ValueSetting9("Overshoot", 1.5f, 0.0f, 3.0f, n, 0.05f, "Spring frequency multiplier\nHigher = bouncier overshoot when rotation stops\nAt 1.0 = critically damped (minimal overshoot)\n", (short)n2, this.ak, n3);
        this.ao = new ToggleOption("Pitch", true, l7, "Include pitch (vertical) in parallax, or yaw-only", (OptionBase)this.ak);
        Object[] objectArray = new Object[2];
        objectArray[1] = 259;
        objectArray[0] = true;
        this.i.b(objectArray);
        this.ab.o = true;
        this.ad.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean n(Object[] objectArray) {
        boolean bl;
        boolean bl2 = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0L;
        CallSite callSite = ZkmStringPool.a("r", (long)330522485002211085L, (long)l);
        
        bl = bl2;
        if (callSite == false) return bl;
    
        {
            if (!bl) return false;
            if (HUD.l.player == null) return false;
        }
        
        if (HUD.l.gui.screen() == null) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = true;
            ZkmStringPool.a("\u00fd", (Object)Gui.x, (Object)objectArray2, (long)348449876953756973L, (long)l);
        }
    
        ClickGuiScreen.j.k = true;
        return false;
    }

    static {
        bb = 105051065850578L;
        fb = new HashMap(13);
        x = new HUD();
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

