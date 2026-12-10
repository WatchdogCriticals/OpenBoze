/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 */
package dev.boze.client.systems.modules.client;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AbsoluteRelativeMode;
import dev.boze.client.enums.AltManagerMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.IconsBindMode;
import dev.boze.client.enums.LeftCenterMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.LowercaseUppercaseMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.enums.SwitchCircleMode;
import dev.boze.client.enums.TextIconMode;
import dev.boze.client.gui.components.ClientComponent113;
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
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.screens.Screen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Gui
extends Module {
    public static final Gui x;
    private final ClientColorBindingImpl y;
    private final ClientColorBindingImpl z;
    private final ClientColorBindingImpl A;
    private final ClientColorBindingImpl B;
    private final ClientColorBindingImpl C;
    private final ValueSetting4 D;
    private final ClientColorBindingImpl E;
    private final ClientColorBindingImpl F;
    private final ClientColorBindingImpl G;
    private final ClientColorBindingImpl H;
    private final ToggleOption I;
    public final SliderOption J;
    public final SliderOption K;
    private final ClientColorBindingImpl L;
    private final ClientColorBindingImpl M;
    private final ClientColorBindingImpl N;
    private final ToggleOption O;
    public final ClientColorBindingImpl P;
    public final ValueSetting2 Q;
    public final ModeOption R;
    public final ValueSetting9 S;
    public final ValueSetting2 T;
    public final ValueSetting9 U;
    private final ModeOption V;
    private final ToggleOption W;
    private final ToggleOption X;
    private final ToggleOption Y;
    private final ToggleOption Z;
    private final ToggleOption aa;
    private final ToggleOption ab;
    private final ValueSetting4 ac;
    private final ValueSetting2 ad;
    private final ModeOption ae;
    private final ModeOption af;
    private final ModeOption ag;
    private final ToggleOption ah;
    private final ClientColorBindingImpl ai;
    private final ValueSetting4 aj;
    private final ValueSetting2 ak;
    private final SliderOption al;
    private final ValueSetting2 am;
    private final ValueSetting2 an;
    private final ValueSetting4 ao;
    private final ValueSetting2 ap;
    private final ModeOption aq;
    private final ModeOption ar;
    private final ToggleOption as;
    private final ClientColorBindingImpl at;
    private final ClientColorBindingImpl au;
    private final ValueSetting4 av;
    private final ToggleOption aw;
    private final ValueSetting2 ax;
    private final ValueSetting4 ay;
    private final ValueSetting2 az;
    private final ToggleOption aA;
    private final ClientColorBindingImpl aB;
    private final ToggleOption aC;
    private final SliderOption aD;
    public final ToggleOption aE;
    public final ValueSetting2 aF;
    public final ClientColorBindingImpl aG;
    public final ValueSetting4 aH;
    public final ValueSetting2 aI;
    public final ValueSetting9 aJ;
    public final ToggleOption aK;
    public final ToggleOption aL;
    public final ToggleOption aM;
    public final ToggleOption aN;
    public final ToggleOption aO;
    public final ToggleOption aP;
    public final ToggleOption aQ;
    public final ToggleOption aR;
    private final ValueSetting4 aS;
    public final ToggleOption aT;
    public final ToggleOption aU;
    public final ModeOption aV;
    public final ValueSetting2 aW;
    public final SliderOption aX;
    public final ValueSetting2 aY;
    public final ValueSetting2 aZ;
    public final ModeOption a0;
    public final ToggleOption a1;
    private static final long bb;
    private static final Map fb;

    public Gui() {
        long l;
        long l2 = l = bb ^ 0x3C5D6FE2FFE4L;
        long l3 = l2 ^ 0x118361097E45L;
        long l4 = l2 ^ 0x61DE03E9EE42L;
        long l5 = l2 ^ 0x6A756CA5F549L;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        long l6 = l2 ^ 0x48BF45AD2902L;
        long l7 = l2 ^ 0x2CA676C36FBEL;
        long l8 = l2 ^ 0x4E696BF4D27DL;
        long l9 = l2 ^ 0x48351147DDBDL;
        long l10 = l2 ^ 0x875F580AA21L;
        long l11 = l2 ^ 0x5770732539F6L;
        long l12 = l2 ^ 0x572F351545F1L;
        long l13 = l2 ^ 0x384B48A4673DL;
        long l14 = l2 ^ 0x7B3FAC27E251L;
        long l15 = l2 ^ 0x32610FA4B713L;
        long l16 = l2 ^ 0x7CC87E931EE7L;
        long l17 = l2 ^ 0x21C8BF60F31FL;
        int n4 = (int)(l17 >>> 32);
        int n5 = (int)(l17 << 32 >>> 48);
        int n6 = (int)(l17 << 48 >>> 48);
        super("Gui", "Boze Gui", HudGraphMode.Client, l15, MainVisualsMode.Visuals);
        this.y = new ClientColorBindingImpl("Accent", ISO88591CryptoHelper3.j, "Accent color");
        this.z = new ClientColorBindingImpl("Primary", ISO88591CryptoHelper3.H, "Primary color");
        this.A = new ClientColorBindingImpl("Secondary", ISO88591CryptoHelper3.I, "Secondary color");
        this.B = new ClientColorBindingImpl("Background", ISO88591CryptoHelper3.J, "Background color");
        this.C = new ClientColorBindingImpl("Fill", ISO88591CryptoHelper3.K, "Fill color\nFull-screen background\nWon't show in HUD Editor\n");
        this.D = new ValueSetting4("Text", "Text colors and shadow");
        this.E = new ClientColorBindingImpl(l10, "Color", ISO88591CryptoHelper3.a, "Text color", (OptionBase)this.D);
        this.F = new ClientColorBindingImpl(l10, "SubColor", ISO88591CryptoHelper3.L, "Sub-text color", (OptionBase)this.D);
        this.G = new ClientColorBindingImpl(l10, "AccentColor", ISO88591CryptoHelper3.a, "Accent text color", (OptionBase)this.D);
        this.H = new ClientColorBindingImpl(l10, "AccentSubColor", ISO88591CryptoHelper3.M, "Accent sub-text color", (OptionBase)this.D);
        this.I = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.D);
        this.J = new SliderOption("BrightFactor", 0.7, 0.05, 0.95, 0.05, "Factor for brightening colors");
        this.K = new SliderOption("DarkenFactor", 0.4, 0.05, 0.95, 0.05, "Factor for darkening colors");
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = (double)this.K.a(new Object[0]);
        this.L = new ClientColorBindingImpl("AccentDark", this.y.a(new Object[0]).c(objectArray), "Accent color (darkened)", () -> false);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l8;
        objectArray2[0] = (double)this.J.a(new Object[0]);
        this.M = new ClientColorBindingImpl("AccentBright", this.y.a(new Object[0]).b(objectArray2), "Accent color (brightened)", () -> false);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l8;
        objectArray3[0] = (double)this.J.a(new Object[0]);
        this.N = new ClientColorBindingImpl("SecondaryBright", this.A.a(new Object[0]).b(objectArray3), "Secondary color (brightened)", () -> false);
        this.O = new ToggleOption("Outline", true, "Outline");
        this.P = new ClientColorBindingImpl(l10, "Color", ISO88591CryptoHelper3.j, "Outline color", (OptionBase)this.O);
        this.Q = new ValueSetting2(n4, (short)n5, "Radius", 1, (char)n6, 0, 15, 1, "Outline radius", this.O);
        this.R = new ModeOption(l7, "Quality", LowMediumMode.Low, "Outline quality\nLow works fine for Gui\nSince it's just rectangles\n", () -> {
            int n;
            long l = bb ^ 0x59A7C6015A2DL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7922229701022396846L, (long)l);
            
            n = this.Q.a(new Object[0]);
            if (callSite != false) return n != 0;
        
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        }, this.O);
        this.S = new ValueSetting9("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n2, this.O, n3);
        this.T = new ValueSetting2(n4, (short)n5, "Bloom", 0, (char)n6, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.O);
        this.U = new ValueSetting9("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1ED3CFCD93F0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6446361702359782125L, (long)l);
                    
                    bl = this.T.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l4, this.O);
        this.V = new ModeOption("ModuleOption", IconsBindMode.Icons, "Option to show on module elements");
        this.W = new ToggleOption("HoverOnly", true, l6, "Only show option when hovering over module", (OptionBase)this.V);
        this.X = new ToggleOption("ShowBinds", true, "Show binds on modules when not hovering", l16, () -> {
            Gui gui;
            long l;
            block7: {
                l = bb ^ 0x3990B58E1710L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2479736738443569651L, (long)l);
                
                gui = this;
                if (callSite == false) break block7;
            
                {
                    if (gui.W.a() == false) return false;
                }
                gui = this;
            }
            
            if (gui.V.a() != IconsBindMode.Icons) return false;
            return true;
        
        }, this.V);
        this.Y = new ToggleOption("PowerButton", true, "Show power button icon", l16, () -> {
            boolean bl;
            long l = bb ^ 0xD60C4D27B93L;
            
            bl = this.V.a() == IconsBindMode.Icons;
        
            return bl;
        }, this.V);
        this.Z = new ToggleOption("TuneButton", true, "Show tune button icon", l16, () -> {
            boolean bl;
            long l = bb ^ 0x587CFE0C75E2L;
            
            bl = this.V.a() == IconsBindMode.Icons;
        
            return bl;
        }, this.V);
        this.aa = new ToggleOption("PresetsButton", true, "Show presets button icon", l16, () -> {
            boolean bl;
            long l = bb ^ 0x69BBA761F611L;
            
            bl = this.V.a() == IconsBindMode.Icons;
        
            return bl;
        }, this.V);
        this.ab = new ToggleOption("ExpandButton", true, "Show expand button icon", l16, () -> {
            boolean bl;
            long l = bb ^ 0x546CB8349367L;
            
            bl = this.V.a() == IconsBindMode.Icons;
        
            return bl;
        }, this.V);
        this.ac = new ValueSetting4("Header", "Header elements' settings");
        this.ad = new ValueSetting2(n4, (short)n5, "Height", 12, (char)n6, 10, 20, 1, "Header height", this.ac);
        this.ae = new ModeOption("Align", LeftCenterMode.Left, "Header alignment", l13, (OptionBase)this.ac);
        this.af = new ModeOption("Style", LowercaseUppercaseMode.Normal, "Header style", l13, (OptionBase)this.ac);
        this.ag = new ModeOption("Mode", TextIconMode.Text, "Header mode", l13, (OptionBase)this.ac);
        this.ah = new ToggleOption("CustomColor", false, l6, "Custom color for header", (OptionBase)this.ac);
        this.ai = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for header", this.ah::a, this.ac);
        this.aj = new ValueSetting4("ModuleList", "Module list elements' settings");
        this.ak = new ValueSetting2(n4, (short)n5, "Width", 120, (char)n6, 80, 200, 5, "Module list width", this.aj);
        this.al = new SliderOption("Spacing", 0.25, 0.0, 1.0, 0.05, "Spacing between module lists\nAs a fraction of width\nYou need to re-open the gui for changes to take effect\n", l9, this.aj);
        this.am = new ValueSetting2(n4, (short)n5, "Indentation", 2, (char)n6, 0, 10, 1, "Module indentation", this.aj);
        this.an = new ValueSetting2(n4, (short)n5, "Separation", 1, (char)n6, 0, 10, 1, "Module separation", this.aj);
        this.ao = new ValueSetting4("Module", "Module elements' settings");
        this.ap = new ValueSetting2(n4, (short)n5, "Height", 12, (char)n6, 0, 20, 1, "Module height", this.ao);
        this.aq = new ModeOption("Align", LeftCenterMode.Left, "Module alignment", l13, (OptionBase)this.ao);
        this.ar = new ModeOption("Style", LowercaseUppercaseMode.Normal, "Module style", l13, (OptionBase)this.ao);
        this.as = new ToggleOption("CustomColors", false, l6, "Custom colors for modules", (OptionBase)this.ao);
        this.at = new ClientColorBindingImpl(l3, "OffColor", ISO88591CryptoHelper3.H, "Color for disabled modules", this.as::a, this.ao);
        this.au = new ClientColorBindingImpl(l3, "OnColor", ISO88591CryptoHelper3.j, "Color for enabled modules", this.as::a, this.ao);
        this.av = new ValueSetting4("Settings", "Settings elements' settings");
        this.aw = new ToggleOption("SideBar", true, l6, "Show sidebar for settings", (OptionBase)this.av);
        this.ax = new ValueSetting2(n4, (short)n5, "SettingHeight", 14, (char)n6, 6, 20, 1, "Setting height", this.av);
        this.ay = new ValueSetting4("Footer", "Footer elements' settings");
        this.az = new ValueSetting2(n4, (short)n5, "Height", 0, (char)n6, 0, 20, 1, "Footer height", this.ay);
        this.aA = new ToggleOption("CustomColor", false, l6, "Custom color for footer", (OptionBase)this.ay);
        this.aB = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for footer", this.aA::a, this.ay);
        this.aC = new ToggleOption("RoundedCorners", false, "Rounded corners", () -> false);
        this.aD = new SliderOption("Scale", 0.8, 0.1, 2.0, 0.1, "Scale factor for the ClickGUI\nYou need to re-open the gui for changes to take effect");
        this.aE = new ToggleOption("Descriptions", true, "Draws descriptions for settings and modules");
        this.aF = new ValueSetting2(n4, (short)n5, "Delay", 0, (char)n6, 0, 10, 1, "Delay for showing description upon hovering", this.aE);
        this.aG = new ClientColorBindingImpl(l10, "DescriptionColor", ISO88591CryptoHelper3.N, "Color for descriptions", (OptionBase)this.aE);
        this.aH = new ValueSetting4("OpacityMods", "Modifications to Gui opacity");
        this.aI = new ValueSetting2(n4, (short)n5, "ToggleAnim", 80, (char)n6, 0, 1000, 10, "Opening/closing animation time (ms)\nSet to 0 to disable\n", this.aH);
        this.aJ = new ValueSetting9("Dim", 0.0f, 0.0f, 0.5f, n, 0.05f, "Dim opacity of other modules by this amount\nWhen hovering over an expanded module\n", (short)n2, this.aH, n3);
        this.aK = new ToggleOption("ParentDim", false, l6, "Apply dim to around expanded parents as well", (OptionBase)this.aH);
        this.aL = new ToggleOption("SaveScroll", true, "Save scroll to config, so it doesn't reset when you re-open gui");
        this.aM = new ToggleOption("SaveExtend", false, "Save module setting extended state to config");
        this.aN = new ToggleOption("RenderHud", false, "Render Boze HUD when the GUI is open");
        this.aO = new ToggleOption("OpenInScreens", false, "Allow the keybind to open the ClickGUI\nfrom the main menu and other screens\n");
        this.aP = new ToggleOption("SearchBar", true, "Search bar for modules");
        this.aQ = new ToggleOption("AnyKeySearch", false, l6, "Start searching with any key, disables invmove in gui", (OptionBase)this.aP);
        this.aR = new ToggleOption("DoubleEsc", true, l6, "Press escape once to stop searching\nPress escape twice to close the gui\n", (OptionBase)this.aP);
        this.aS = new ValueSetting4("Advanced", "Advanced settings for the ClickGUI");
        this.aT = new ToggleOption("SingleModule", false, l6, "Hides all other modules when displaying settings for a module", (OptionBase)this.aS);
        this.aU = new ToggleOption("DoubleEsc", false, "Press escape once to close the current module\nPress escape twice to close the entire gui\n", l16, this.aT::a, this.aS);
        this.aV = new ModeOption("Height", AbsoluteRelativeMode.Relative, "Max height mode for category elements", l13, (OptionBase)this.aS);
        this.aW = new ValueSetting2("HeightPx", 400, 100, 800, 5, "Max height for category elements", () -> {
            boolean bl;
            long l = bb ^ 0x53FF0A7B66A6L;
            
            bl = this.aV.a() == AbsoluteRelativeMode.Absolute;
        
            return bl;
        }, this.aS, l12);
        this.aX = new SliderOption("HeightPct", 0.9, 0.1, 1.0, 0.01, "Max height relative to screen height for category elements", () -> {
            boolean bl;
            long l = bb ^ 0x5426AE29BB50L;
            
            bl = this.aV.a() == AbsoluteRelativeMode.Relative;
        
            return bl;
        }, this.aS, l14);
        this.aY = new ValueSetting2(n4, (short)n5, "ScrollSpeed", 10, (char)n6, -20, 20, 1, "Scroll speed in category elements", this.aS);
        this.aZ = new ValueSetting2(n4, (short)n5, "AnimTime", 150, (char)n6, 0, 1000, 10, "Opening/closing animation time (ms) for category elements", this.aS);
        this.a0 = new ModeOption("Toggles", SwitchCircleMode.Switch, "Render mode for toggle elements", l13, (OptionBase)this.aS);
        this.a1 = new ToggleOption("ModeBox", false, l6, "Draws a box around the mode selector", (OptionBase)this.aS);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = 344;
        objectArray4[0] = true;
        this.i.b(objectArray4);
        this.y.o = true;
        this.z.o = true;
        this.A.o = true;
        this.B.o = true;
        this.C.o = true;
        this.E.o = true;
        this.F.o = true;
        this.G.o = true;
        this.H.o = true;
        this.aG.o = true;
        this.P.o = true;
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
        CallSite callSite = ZkmStringPool.a("r", (long)330522485002211085L, (long)l);
        
        bl = bl2;
        if (callSite == false) return bl;
    
        {
            if (!bl) return false;
            if (Gui.l.gui.screen() instanceof ClickGuiScreen) return false;
        }
        ClickGuiScreen.j.a = AltManagerMode.Normal;
        ClickGuiScreen.j.k = false;
        Gui.l.gui.setScreen((Screen)ClickGuiScreen.j);
        return false;
    }

    public static StringState9 a(Object[] objectArray) {
        return Gui.x.A.a(new Object[0]);
    }

    public static StringState9 b(Object[] objectArray) {
        return Gui.x.E.a(new Object[0]);
    }

    public static StringState9 c(Object[] objectArray) {
        return Gui.x.y.a(new Object[0]);
    }

    public static double a(Object[] objectArray) {
        return Gui.x.J.a(new Object[0]);
    }

    public static double b(Object[] objectArray) {
        return Gui.x.K.a(new Object[0]);
    }

    public static StringState9 d(Object[] objectArray) {
        return Gui.x.L.a(new Object[0]);
    }

    public static StringState9 e(Object[] objectArray) {
        return Gui.x.L.a(new Object[0]);
    }

    public static StringState9 f(Object[] objectArray) {
        return Gui.x.N.a(new Object[0]);
    }

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x496B7988FCE7L;
        long l4 = l2 ^ 0x2FAA33CF41DFL;
        long l5 = l2 ^ 0x36B32B1EAA54L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5535078692845013305L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = Gui.x.y.a(new Object[0]).c(objectArray2);
        objectArray3[0] = l3;
        Gui.x.L.c(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5504170988618212737L, (long)l);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = Gui.x.y.a(new Object[0]).b(objectArray4);
        objectArray5[0] = l3;
        Gui.x.M.c(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l5;
        objectArray6[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5504170988618212737L, (long)l);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = Gui.x.A.a(new Object[0]).b(objectArray6);
        objectArray7[0] = l3;
        Gui.x.N.c(objectArray7);
    }

    public static boolean a(Object[] objectArray) {
        return Gui.x.O.a();
    }

    public static int a(Object[] objectArray) {
        return Gui.x.Q.a(new Object[0]);
    }

    public static LowMediumMode a(Object[] objectArray) {
        return (LowMediumMode)Gui.x.R.a();
    }

    public static float a(Object[] objectArray) {
        return Gui.x.S.a(new Object[0]).floatValue();
    }

    public static StringState9 g(Object[] objectArray) {
        return Gui.x.P.a(new Object[0]);
    }

    public static int b(Object[] objectArray) {
        return Gui.x.T.a(new Object[0]);
    }

    public static float b(Object[] objectArray) {
        return Gui.x.U.a(new Object[0]).floatValue();
    }

    public static int c(Object[] objectArray) {
        return Gui.x.ad.a(new Object[0]);
    }

    public static LeftCenterMode a(Object[] objectArray) {
        return (LeftCenterMode)Gui.x.ae.a();
    }

    public static LowercaseUppercaseMode a(Object[] objectArray) {
        return (LowercaseUppercaseMode)Gui.x.af.a();
    }

    public static TextIconMode a(Object[] objectArray) {
        return (TextIconMode)Gui.x.ag.a();
    }

    public static boolean b(Object[] objectArray) {
        return Gui.x.ah.a();
    }

    public static StringState9 h(Object[] objectArray) {
        return Gui.x.ai.a(new Object[0]);
    }

    public static int d(Object[] objectArray) {
        return Gui.x.ap.a(new Object[0]);
    }

    public static LeftCenterMode b(Object[] objectArray) {
        return (LeftCenterMode)Gui.x.aq.a();
    }

    public static LowercaseUppercaseMode b(Object[] objectArray) {
        return (LowercaseUppercaseMode)Gui.x.ar.a();
    }

    public static int e(Object[] objectArray) {
        return Gui.x.ak.a(new Object[0]);
    }

    public static double c(Object[] objectArray) {
        return Gui.x.al.a(new Object[0]);
    }

    public static int f(Object[] objectArray) {
        return Gui.x.am.a(new Object[0]);
    }

    public static int g(Object[] objectArray) {
        return Gui.x.aF.a(new Object[0]);
    }

    public static int h(Object[] objectArray) {
        return Gui.x.an.a(new Object[0]);
    }

    public static StringState9 i(Object[] objectArray) {
        return Gui.x.B.a(new Object[0]);
    }

    public static StringState9 j(Object[] objectArray) {
        return Gui.x.C.a(new Object[0]);
    }

    public static int i(Object[] objectArray) {
        return Gui.x.az.a(new Object[0]);
    }

    public static boolean c(Object[] objectArray) {
        return Gui.x.aA.a();
    }

    public static StringState9 k(Object[] objectArray) {
        return Gui.x.aB.a(new Object[0]);
    }

    public static StringState9 l(Object[] objectArray) {
        return Gui.x.G.a(new Object[0]);
    }

    public static StringState9 m(Object[] objectArray) {
        return Gui.x.H.a(new Object[0]);
    }

    public static boolean d(Object[] objectArray) {
        return Gui.x.I.a();
    }

    public static boolean e(Object[] objectArray) {
        return Gui.x.aC.a();
    }

    public static StringState9 n(Object[] objectArray) {
        return Gui.x.z.a(new Object[0]);
    }

    public static StringState9 o(Object[] objectArray) {
        return Gui.x.F.a(new Object[0]);
    }

    public static IconsBindMode a(Object[] objectArray) {
        return (IconsBindMode)Gui.x.V.a();
    }

    public static boolean f(Object[] objectArray) {
        return Gui.x.W.a();
    }

    public static boolean g(Object[] objectArray) {
        return Gui.x.X.a();
    }

    public static boolean h(Object[] objectArray) {
        return Gui.x.as.a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static StringState9 p(Object[] objectArray) {
        Gui gui;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-5275362327777460911L, (long)l);
            
            gui = x;
            if (callSite == false) return gui.z.a(new Object[0]);
        
            if (!gui.as.a().booleanValue()) break block5;
            return Gui.x.at.a(new Object[0]);
        }
        gui = x;
        return gui.z.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static StringState9 q(Object[] objectArray) {
        Gui gui;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4392127029174231215L, (long)l);
            
            gui = x;
            if (callSite != false) return gui.y.a(new Object[0]);
        
            if (!gui.as.a().booleanValue()) break block5;
            return Gui.x.au.a(new Object[0]);
        }
        gui = x;
        return gui.y.a(new Object[0]);
    }

    public static boolean i(Object[] objectArray) {
        return Gui.x.aw.a();
    }

    public static int j(Object[] objectArray) {
        return Gui.x.ax.a(new Object[0]);
    }

    public static SwitchCircleMode a(Object[] objectArray) {
        return (SwitchCircleMode)Gui.x.a0.a();
    }

    public static boolean j(Object[] objectArray) {
        return Gui.x.a1.a();
    }

    public static boolean k(Object[] objectArray) {
        return Gui.x.aQ.a();
    }

    public static boolean v(Object[] objectArray) {
        return Gui.x.aR.a();
    }

    public static ClientComponent113 a(Object[] objectArray) {
        return Gui.x.i;
    }

    public static ToggleOption a(Object[] objectArray) {
        return Gui.x.Y;
    }

    public static ToggleOption b(Object[] objectArray) {
        return Gui.x.Z;
    }

    public static ToggleOption c(Object[] objectArray) {
        return Gui.x.aa;
    }

    public static ToggleOption d(Object[] objectArray) {
        return Gui.x.ab;
    }

    /*
     * Exception decompiling
     */
    public static String a(Object[] var0) {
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

    public static double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x1D8C617A5FD2L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (double)Gui.l.getWindow().getGuiScaledWidth();
        return (double)ZkmStringPool.a("r", (Object)objectArray2, (long)5586895133367085985L, (long)l);
    }

    public static double e(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x4EA38FED9F34L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return d / ((double)ZkmStringPool.a("r", (Object)new Object[0], (long)-2568733360299001724L, (long)l) * (7.75 + (double)ZkmStringPool.a("r", (Object)objectArray2, (long)-2567774059738587449L, (long)l) * 1.25)) * Gui.x.aD.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int k(Object[] var0) {
        block16: {
            block12: {
                var1_1 = (Long)var0[0];
                var1_1 = Gui.bb ^ var1_1;
                var4_2 = 0;
                var5_3 = 0;
                var3_4 = ZkmStringPool.a("r", (long)-8308159676475603160L, (long)var1_1);
                var6_5 = BozeInstance.INSTANCE.getAddons().iterator();
                block9: while (true) {
                    v0 /* !! */  = var6_5.hasNext();
                    while (v0 /* !! */ ) {
                        block14: {
                            block15: {
                                block13: {
                                    block11: {
                                        var7_6 = (Addon)var6_5.next();
                                        
                                        v1 = var7_6;
                                        if (var1_1 <= 0L || var3_4 == false) break block11;
                                    
                                        {
                                            v4 = (int)v1.modules.isEmpty();
                                            v5 /* !! */  = (int)var3_4;
                                            if (var1_1 <= 0L) ** GOTO lbl50
                                            if (v5 /* !! */  == 0) break block12;
                                        }
                                        if (v4 != 0 && var1_1 > 0L) continue block9;
                                        v1 = var7_6;
                                    }
                                    
                                    if (v1.getCategory() == null) break block13;
                                    ++var4_2;
                                    v0 /* !! */  = var3_4;
                                    if (var1_1 <= 0L) break block14;
                                    if (v0 /* !! */ ) break block15;
                                
                                }
                                var5_3 = 1;
                            }
                            v0 /* !! */  = var3_4;
                        }
                        if (var1_1 < 0L) continue;
                        if (!v0 /* !! */ ) break block9;
                        continue block9;
                    }
                    break;
                }
                v4 = var4_2;
            }
            
            v5 /* !! */  = var5_3;
lbl50:
            // 2 sources

            if (var3_4 == false) return v4 + v5 /* !! */ ;
            if (v5 /* !! */  == 0) break block16;
        
            v5 /* !! */  = 1;
            return v4 + v5 /* !! */ ;
        }
        v5 /* !! */  = 0;
        return v4 + v5 /* !! */ ;
    }

    static {
        bb = 71882095709242L;
        long l = bb ^ 0x4C73F024C24FL;
        fb = new HashMap(13);
        ZkmStringPool.a("r", (int)0, (long)727051082616371790L, (long)l);
        x = new Gui();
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

