/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.TopDownBottomUpMode;
import dev.boze.client.enums.TopLeftTopRightMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.SoundFX;
import dev.boze.client.utils.EntityHelper3;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.EntityHelper7;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Player;

public class Notifications
extends Module {
    public static final Notifications x;
    public final ToggleOption y;
    public final ModeOption z;
    public final ModeOption A;
    public final ClientColorBindingImpl B;
    public final ClientColorBindingImpl C;
    public final ToggleOption D;
    public final ValueSetting2 E;
    public final ValueSetting9 F;
    public final ValueSetting9 G;
    public final ValueSetting9 H;
    public final SliderOption I;
    public final ValueSetting2 J;
    public final ValueSetting2 K;
    public final ToggleOption L;
    public final ClientColorBindingImpl M;
    public final ToggleOption N;
    public final ClientColorBindingImpl O;
    public final ValueSetting2 P;
    public final ValueSetting9 Q;
    public final ValueSetting2 R;
    public final ModeOption S;
    public final ValueSetting9 T;
    public final ToggleOption U;
    public final ToggleOption V;
    public final ClientColorBindingImpl W;
    public final ValueSetting2 X;
    public final ModeOption Y;
    public final ValueSetting9 Z;
    public final ValueSetting2 aa;
    public final ValueSetting9 ab;
    public final ToggleOption ac;
    public final ToggleOption ad;
    public final ToggleOption ae;
    public final ValueSetting4 af;
    public final ToggleOption ag;
    public final ToggleOption ah;
    private final ToggleOption ai;
    private final ToggleOption aj;
    private final ToggleOption ak;
    private final ToggleOption al;
    private final ToggleOption am;
    public final ToggleOption an;
    private static final long bb;
    private static final Map fb;

    private Notifications() {
        long l;
        long l2 = l = bb ^ 0x1F7080BC0658L;
        long l3 = l2 ^ 0x7D8878E2B63BL;
        long l4 = l2 ^ 0x4D1A34D2DEEL;
        long l5 = l2 ^ 0x4DB6C5C67B27L;
        long l6 = l2 ^ 0x14238E8BF258L;
        long l7 = l2 ^ 0x1F88E1C7E953L;
        int n = (int)(l7 >>> 32);
        int n2 = (int)(l7 << 32 >>> 48);
        int n3 = (int)(l7 << 48 >>> 48);
        long l8 = l2 ^ 0x3D42C8CF3518L;
        long l9 = l2 ^ 0x595BFBA173A4L;
        long l10 = l2 ^ 0x3DC89C25C1A7L;
        long l11 = l2 ^ 0x4968484E94ABL;
        long l12 = l2 ^ 0x935F3F102FDL;
        long l13 = l2 ^ 0x7F07EAFCEE08L;
        long l14 = l2 ^ 0x54353202EF05L;
        int n4 = (int)(l14 >>> 32);
        int n5 = (int)(l14 << 32 >>> 48);
        int n6 = (int)(l14 << 48 >>> 48);
        super("Notifications", "Displays notifications", HudGraphMode.Client, l13);
        this.y = new ToggleOption("Toasts", false, "Display notifications as toasts instead of chat messages");
        this.z = new ModeOption("Position", TopLeftTopRightMode.BottomRight, "Toast position", l5, (OptionBase)this.y);
        this.A = new ModeOption("Order", TopDownBottomUpMode.BottomUp, "Order in which new notifications are added\n - BottomUp: newest on bottom, older ones shift up\n - TopDown: newest on top, older ones shift down\n", l5, (OptionBase)this.y);
        this.B = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.H, "Notification color", (OptionBase)this.y);
        this.C = new ClientColorBindingImpl(l3, "TextColor", ISO88591CryptoHelper3.a, "Color for text/icons", (OptionBase)this.y);
        this.D = new ToggleOption("TextShadow", false, l8, "Drop shadow on toast text", (OptionBase)this.y);
        this.E = new ValueSetting2(n4, (short)n5, "Padding", 5, (char)n6, 1, 15, 1, "Notification padding", this.y);
        this.F = new ValueSetting9("Duration", 1.0f, 0.5f, 10.0f, n, 0.1f, "Notification duration in seconds", (short)n2, this.y, n3);
        this.G = new ValueSetting9("Slide", 0.3f, 0.05f, 3.0f, n, 0.05f, "Notification slide duration in seconds", (short)n2, this.y, n3);
        this.H = new ValueSetting9("Scale", 0.4f, 0.1f, 1.0f, n, 0.05f, "Notification scale", (short)n2, this.y, n3);
        this.I = new SliderOption("YAnim", 0.15, 0.0, 1.0, 0.05, "Y animation duration in seconds when notifications shift", l10, this.y);
        this.J = new ValueSetting2(n4, (short)n5, "MaxNotis", 5, (char)n6, 1, 20, 1, "Max notifications rendered at once", this.y);
        this.K = new ValueSetting2(n4, (short)n5, "MaxQueue", 5, (char)n6, 1, 20, 1, "Max notifications in queue before trimming oldest", this.y);
        this.L = new ToggleOption("CustomOff", false, "Use a custom color for the toggle-off icon instead of TextColor", this.y::a);
        this.M = new ClientColorBindingImpl(l3, "Color", new StringState9(new IntState5(0, 0, 0), 1.0f, l11, 1.0f), "Color used for the toggle-off icon when CustomOff is enabled", (OptionBase)this.L);
        this.N = new ToggleOption("LoadingBar", false, "Show a loading bar below the text indicating time remaining", this.y::a);
        this.O = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.a, "Loading bar color", (OptionBase)this.N);
        this.P = new ValueSetting2(n4, (short)n5, "Thickness", 2, (char)n6, 1, 10, 1, "Loading bar thickness", this.N);
        this.Q = new ValueSetting9("TopPadding", 0.5f, 0.0f, 1.5f, n, 0.05f, "Multiplier applied to the notification padding to produce the gap between text and the loading bar\n1.0 = same as text-to-top / bar-to-bottom, 0.5 = half, 0 = bar touches the text\n", (short)n2, this.N, n3);
        this.R = new ValueSetting2("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)", this.y::a);
        this.S = new ModeOption(l9, "Original", KeepAddMode.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x24620A564BDFL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7297027837225356768L, (long)l);
                    
                    bl = this.R.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.R);
        this.T = new ValueSetting9("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3B8A05932E92L;
                    CallSite callSite = ZkmStringPool.a("r", (long)287636110807170983L, (long)l);
                    
                    bl = this.R.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l6, this.R);
        this.U = new ToggleOption("LoadingBar", false, "Also apply the text bloom to the loading bar\nUses the same Passes / Opacity / Original settings as the toast text bloom\n", l12, () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x314D349565BFL;
                callSite = ZkmStringPool.a("r", (long)5246950043620619402L, (long)l);
                
                bl = this.R.a(new Object[0]).intValue();
                if (callSite == false) break block7;
            
                {
                    if (bl <= false) return false;
                }
                bl = this.N.a();
            }
            
            if (callSite == false) return bl;
            if (!bl) return false;
            return true;
        
        }, this.R);
        this.V = new ToggleOption("Outline", true, "Outline around notifications", this.y::a);
        this.W = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Outline color", (OptionBase)this.V);
        this.X = new ValueSetting2(n4, (short)n5, "Radius", 1, (char)n6, 0, 15, 1, "Outline radius", this.V);
        this.Y = new ModeOption(l9, "Quality", LowMediumMode.Low, "Outline quality\nLow works fine for notifications\n", () -> {
            int n;
            long l = bb ^ 0x7367FF429321L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4733657690122894828L, (long)l);
            
            n = this.X.a(new Object[0]);
            if (callSite == false) return n != 0;
        
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        }, this.V);
        this.Z = new ValueSetting9("Glow", 0.0f, 0.0f, 0.5f, n, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", (short)n2, this.V, n3);
        this.aa = new ValueSetting2(n4, (short)n5, "Bloom", 0, (char)n6, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.V);
        this.ab = new ValueSetting9("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4DBED788649EL;
                    CallSite callSite = ZkmStringPool.a("r", (long)5328204417355691435L, (long)l);
                    
                    bl = this.aa.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l6, this.V);
        this.ac = new ToggleOption("KeepInChat", false, "Keep messages in chat", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x33BF492953A0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)9137781317042569877L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.ad = new ToggleOption("Indicator", true, "Show the indicator bar to the left of client chat messages");
        this.ae = new ToggleOption("CmdNotis", false, "Also notify when modules are toggled via commands or macros\nOnly modules with notifications enabled will notify\n");
        this.af = new ValueSetting4("VisualRange", "Visual range notifications");
        this.ag = new ToggleOption("Entering", false, l8, "Notify when player enters visual range", (OptionBase)this.af);
        this.ah = new ToggleOption("Leaving", false, l8, "Notify when player leaves visual range", (OptionBase)this.af);
        this.ai = new ToggleOption("FriendIgnore", true, l8, "Ignore friends", (OptionBase)this.af);
        this.aj = new ToggleOption("JoinIgnore", true, l8, "Ignore within 5s of joining server", (OptionBase)this.af);
        this.ak = new ToggleOption("TotemPops", false, "Notify when other players pop totems");
        this.al = new ToggleOption("Deaths", false, l8, "Notify when popped players die\nNote: not always accurate, i.e. going out of visual range\n", (OptionBase)this.ak);
        this.am = new ToggleOption("LeaveRender", true, l8, "Reset pop counter when a player leaves render distance\n", (OptionBase)this.ak);
        this.an = new ToggleOption("MacroToggles", true, "Notify when macros are activated/deactivated");
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3047297532752893998L, (long)l);
        this.B.o = true;
        this.C.o = true;
        this.W.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper5 var1_1) {
        block69: {
            block67: {
                block68: {
                    block66: {
                        block65: {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            block60: {
                                                block58: {
                                                    block59: {
                                                        v0 = var2_2 = Notifications.bb ^ 9245366107197L;
                                                        var4_3 = v0 ^ 79178559722778L;
                                                        var6_4 = v0 ^ 64255944642650L;
                                                        var8_5 = v0 ^ 90597793797580L;
                                                        var10_6 = v0 ^ 113579474883786L;
                                                        var12_7 = ZkmStringPool.a("r", (long)1343880434406210050L, (long)var2_2);
                                                        
                                                        if (Notifications.l.player == null) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        v2 /* !! */  = this.aj.a();
                                                        if (var12_7 != false) break block58;
                                                    
                                                        {
                                                            if (!v2 /* !! */ ) break block59;
                                                            ** if (Notifications.l.player.tickCount >= 100) goto lbl32
                                                        }
lbl31:
                                                        // 1 sources

                                                        return;
                                                    }
                                                    v2 /* !! */  = var1_1.b instanceof Player;
                                                }
                                                
                                                if (var12_7 != false) break block60;
                                            
                                                {
                                                    if (v2 /* !! */  == false) return;
                                                }
                                                v2 /* !! */  = var1_1.b instanceof RemotePlayerSubclass;
                                            }
                                            
                                            if (var12_7 != false) break block61;
                                        
                                            {
                                                if (v2 /* !! */  != false) return;
                                            }
                                            v2 /* !! */  = var1_1.b instanceof OtherClientPlayerEntityImpl;
                                        }
                                        
                                        if (var12_7 != false) break block62;
                                    
                                        {
                                            if (v2 /* !! */  != false) return;
                                        }
                                        v2 /* !! */  = var1_1.b.getUUID().equals(Notifications.l.player.getUUID());
                                    }
                                    
                                    if (var12_7 != false) break block63;
                                
                                    {
                                        if (v2 /* !! */  != false) return;
                                    }
                                    v2 /* !! */  = this.ag.a();
                                }
                                
                                if (var12_7 != false) break block64;
                            
                                {
                                    if (v2 /* !! */  == false) return;
                                }
                                v2 /* !! */  = this.ai.a();
                            }
                            
                            if (var12_7 != false) break block65;
                        
                            {
                                if (!v2 /* !! */ ) break block66;
                            }
                            v19 = new Object[2];
                            v19[1] = var4_3;
                            v19[0] = var1_1.b.getScoreboardName();
                            v2 /* !! */  = ZkmStringPool.a("r", (Object)v19, (long)1605867884899790529L, (long)var2_2);
                        }
                        
                        if (var12_7 != false) break block67;
                    
                        {
                            if (v2 /* !! */ ) break block68;
                        }
                    }
                    v22 = new Object[2];
                    v22[1] = var10_6;
                    v22[0] = new ClientComponent144(null, var1_1.b.getScoreboardName() + " entered visual range", GuiIcon.CATEGORY_RENDER, YellowRedMode.Normal);
                    ClientComponent145.a(v22);
                }
                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)new Object[0], (long)1386821703775304355L, (long)var2_2);
            }
            
            if (var12_7 != false) break block69;
        
            {
                if (v2 /* !! */  == false) return;
                v2 /* !! */  = SoundFX.x.E.b(new Object[0]).isEmpty();
            }
        }
        if (v2 /* !! */  != false) return;
        v26 = new Object[4];
        v26[3] = var8_5;
        v26[2] = ".wav";
        v26[1] = SoundFX.x.E.b(new Object[0]);
        v26[0] = GETFileHelper.d;
        v27 = new Object[2];
        v27[1] = var6_4;
        v27[0] = FileHelper3.a(v26);
        ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)v27, (long)1204922063917561005L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper7 var1_1) {
        block116: {
            block114: {
                block115: {
                    block113: {
                        block112: {
                            block111: {
                                block110: {
                                    block109: {
                                        block107: {
                                            block108: {
                                                block105: {
                                                    block106: {
                                                        block104: {
                                                            v0 = var2_2 = Notifications.bb ^ 139768923733347L;
                                                            var4_3 = v0 ^ 69775336313924L;
                                                            var6_4 = v0 ^ 84688820424964L;
                                                            var8_5 = v0 ^ 40763914097810L;
                                                            var10_6 = v0 ^ 17842092021140L;
                                                            var12_7 = ZkmStringPool.a("r", (long)-7784441906461754532L, (long)var2_2);
                                                            
                                                            if (Notifications.l.player == null) {
                                                                return;
                                                            }
                                                        
                                                            
                                                            v2 /* !! */  = var1_1.d;
                                                            if (var12_7 != false) break block104;
                                                            if (v2 /* !! */ ) {
                                                                return;
                                                            }
                                                        
                                                            v2 /* !! */  = this.ak.a();
                                                        }
                                                        
                                                        if (var12_7 != false) break block105;
                                                    
                                                        {
                                                            if (!v2 /* !! */ ) break block106;
                                                            v15 = this.am.a();
                                                        }
                                                        if (v15) {
                                                            v16 = var1_1.b instanceof Player;
                                                            if (v16) {
                                                                if (!(var1_1.b instanceof RemotePlayerSubclass)) {
                                                                    if (!(var1_1.b instanceof OtherClientPlayerEntityImpl)) {
                                                                        if (!var1_1.b.getUUID().equals(Notifications.l.player.getUUID())) {
                                                                            var13_8 = var1_1.b.getScoreboardName();
                                                                            
                                                                            v17 = var13_8;
                                                                        
                                                                            {
                                                                                if (v17 == null) break block106;
                                                                            }
                                                                            ClientComponent138.b.remove(var13_8);
                                                                            ClientComponent138.c.remove(var13_8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v2 /* !! */  = this.aj.a();
                                                }
                                                
                                                if (var12_7 != false) break block107;
                                            
                                                {
                                                    if (!v2 /* !! */ ) break block108;
                                                    ** if (Notifications.l.player.tickCount >= 100) goto lbl100
                                                }
lbl99:
                                                // 1 sources

                                                return;
                                            }
                                            v2 /* !! */  = var1_1.b instanceof Player;
                                        }
                                        
                                        if (var12_7 != false) break block109;
                                    
                                        {
                                            if (v2 /* !! */  == false) return;
                                        }
                                        v2 /* !! */  = var1_1.b instanceof RemotePlayerSubclass;
                                    }
                                    
                                    if (var12_7 != false) break block110;
                                
                                    {
                                        if (v2 /* !! */  != false) return;
                                    }
                                    v2 /* !! */  = var1_1.b instanceof OtherClientPlayerEntityImpl;
                                }
                                
                                if (var12_7 != false) break block111;
                            
                                {
                                    if (v2 /* !! */  != false) return;
                                }
                                v2 /* !! */  = var1_1.b.getUUID().equals(Notifications.l.player.getUUID());
                            }
                            
                            if (var12_7 != false) break block112;
                        
                            {
                                if (v2 /* !! */  != false) return;
                            }
                            v2 /* !! */  = this.ah.a();
                        }
                        
                        if (var12_7 != false) break block113;
                    
                        {
                            if (v2 /* !! */  == false) return;
                        }
                        v2 /* !! */  = this.ai.a();
                    }
                    
                    if (var12_7 != false) break block114;
                
                    {
                        if (!v2 /* !! */ ) break block115;
                        v38 = new Object[2];
                        v38[1] = var4_3;
                        v38[0] = var1_1.b.getScoreboardName();
                        if (ZkmStringPool.a("r", (Object)v38, (long)-7559495231110418529L, (long)var2_2) != false) return;
                    }
                }
                v39 = new Object[2];
                v39[1] = var10_6;
                v39[0] = new ClientComponent144(null, var1_1.b.getScoreboardName() + " left visual range", GuiIcon.VISIBLE_OFF, YellowRedMode.Normal);
                ClientComponent145.a(v39);
                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)new Object[0], (long)-7899158118073123843L, (long)var2_2);
            }
            
            if (var12_7 != false) break block116;
        
            {
                if (v2 /* !! */  == false) return;
                v2 /* !! */  = SoundFX.x.F.b(new Object[0]).isEmpty();
            }
        }
        if (v2 /* !! */  != false) return;
        v43 = new Object[4];
        v43[3] = var8_5;
        v43[2] = ".wav";
        v43[1] = SoundFX.x.F.b(new Object[0]);
        v43[0] = GETFileHelper.d;
        v44 = new Object[2];
        v44[1] = var6_4;
        v44[0] = FileHelper3.a(v43);
        ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)v44, (long)-7933432359572359693L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper3 var1_1) {
        block61: {
            block66: {
                block68: {
                    block67: {
                        block64: {
                            block62: {
                                block63: {
                                    var2_2 = Notifications.bb ^ 78539267026138L;
                                    var4_3 = var2_2 ^ 44298487628845L;
                                    var6_4 = ZkmStringPool.a("r", (long)-9100192234989158929L, (long)var2_2);
                                    
                                    if (!this.ak.a().booleanValue()) break block61;
                                
                                    {
                                        if (var1_1.a == Notifications.l.player) break block61;
                                    }
                                    
                                    v3 = var1_1.b;
                                
                                    {
                                        if (v3 >= 0) break block62;
                                    }
                                    
                                    
                                    if (!this.al.a().booleanValue()) break block63;
                                
                                    v7 = -var1_1.b;
                                
                                    var7_5 = v7;
                                    
                                    v9 = var7_5 > 1 ? "s" : "";
                                
                                    var8_7 = v9;
                                    v11 = new Object[2];
                                    v11[1] = var4_3;
                                    v11[0] = new ClientComponent144(null, (String)ZkmStringPool.a("\u00fd", (Object)var1_1.a.getName(), (long)-9086982400486046509L, (long)var2_2) + " died after popping " + var7_5 + " totem" + var8_7, GuiIcon.PRIORITY, YellowRedMode.Normal);
                                    ClientComponent145.a(v11);
                                }
                                return;
                            }
                            var7_6 = "th";
                            
                            
                            if (var1_1.b == 3) break block64;
                        
                        
                            if (var1_1.b <= 22 || !Integer.toString(var1_1.b).endsWith("3")) ** GOTO lbl75
                        }
                        var7_6 = "rd";
                        
                        break block66;
lbl75:
                        // 1 sources

                        v17 = var1_1.b;
                    
                        
                        
                        if (v17 == 2) break block67;
                    
                        v20 = var1_1.b;
                        v21 = 21;
                    
                        
                        
                        if (v20 <= v21) ** GOTO lbl106
                    
                    
                        {
                            if (!Integer.toString(var1_1.b).endsWith("2")) ** GOTO lbl106
                        }
                    }
                    var7_6 = "nd";
                    
                    break block66;
lbl106:
                    // 2 sources

                    v26 = var1_1.b;
                
                    
                    
                    if (v26 == 1) break block68;
                
                
                    {
                        v31 = var1_1.b;
                    }
                    
                    if (v31 <= 20) break block66;
                
                    {
                        v34 = Integer.toString(var1_1.b).endsWith("1");
                    }
                    if (!v34) break block66;
                }
                var7_6 = "st";
            }
            var9_8 = var7_6;
            var10_9 = var1_1.b;
            v35 = new Object[2];
            v35[1] = var4_3;
            v35[0] = new ClientComponent144(null, (String)ZkmStringPool.a("\u00fd", (Object)var1_1.a.getName(), (long)-9086982400486046509L, (long)var2_2) + " popped " + var10_9 + var9_8 + " totem", GuiIcon.PRIORITY, YellowRedMode.Normal);
            ClientComponent145.a(v35);
        }
    }

    static {
        bb = 26045637667228L;
        fb = new HashMap(13);
        x = new Notifications();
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

