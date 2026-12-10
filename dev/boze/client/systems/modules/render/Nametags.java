/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntMaps
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.core.Holder
 *  net.minecraft.util.StringUtil
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.npc.villager.AbstractVillager
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.npc.villager.VillagerProfession
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.trading.MerchantOffer
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.scores.DisplaySlot
 *  net.minecraft.world.scores.Objective
 *  net.minecraft.world.scores.ReadOnlyScoreInfo
 *  net.minecraft.world.scores.ScoreHolder
 *  net.minecraft.world.scores.Scoreboard
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.OverlayTextMode;
import dev.boze.client.enums.RgbaHsbaMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.GuiHelper11;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent109;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent75;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ModeComponent2;
import dev.boze.client.gui.components.TextComponent3;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState15;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.StringState9;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.StreamSupport;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Nametags
extends Module {
    public static final Nametags x;
    private static final FloatState5 y;
    public static boolean z;
    public final ModeComponent2 A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting2 D;
    private final SliderOption E;
    private final ToggleOption F;
    private final SliderOption G;
    private final ValueSetting4 H;
    private final ClientColorBindingImpl I;
    private final ClientColorBindingImpl J;
    private final ClientColorBindingImpl K;
    private final ToggleOption L;
    private final ClientColorBindingImpl M;
    private final ToggleOption N;
    private final ClientColorBindingImpl O;
    private final ToggleOption P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ToggleOption S;
    private final ClientColorBindingImpl T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final ClientColorBindingImpl W;
    private final ToggleOption X;
    private final ClientColorBindingImpl Y;
    private final ClientColorBindingImpl Z;
    private final ClientColorBindingImpl aa;
    private final ToggleOption ab;
    private final ValueSetting2 ac;
    private final ValueSetting2 ad;
    private final ToggleOption ae;
    private final ValueSetting2 af;
    private final ModeOption ag;
    private final ToggleOption ah;
    private final ToggleOption ai;
    private final SliderOption aj;
    private final ClientColorBindingImpl ak;
    private final ToggleOption al;
    private final ClientColorBindingImpl am;
    private final ValueSetting2 an;
    private final ValueSetting2 ao;
    private final ToggleOption ap;
    public final ClientColorBindingImpl aq;
    public final ValueSetting2 ar;
    public final ModeOption as;
    public final ValueSetting9 at;
    public final ValueSetting2 au;
    public final ValueSetting9 av;
    private final ValueSetting2 aw;
    private final ModeOption ax;
    private final ValueSetting9 ay;
    private final ToggleOption az;
    private final SliderOption aA;
    private final ClientColorBindingImpl aB;
    private final ClientColorBindingImpl aC;
    private final ToggleOption aD;
    private final ToggleOption aE;
    private final ModeOption aF;
    private final ToggleOption aG;
    private final ValueSetting9 aH;
    private final Value0Setting aI;
    private final Value0Setting aJ;
    private final ValueSetting2 aK;
    private final SliderOption aL;
    private final SliderOption aM;
    private final ClientColorBindingImpl aN;
    private final ClientColorBindingImpl aO;
    private Player[] aP;
    private ItemEntity[] aQ;
    private AbstractVillager[] aR;
    private final Vector3d aS;
    private final double[] aT;
    private static final long bb;
    private static final Map fb;

    private Nametags() {
        long l;
        long l2 = l = bb ^ 0x4677257E4889L;
        long l3 = l2 ^ 0x453BA329A3BEL;
        long l4 = l2 ^ 0x3566C1C933B9L;
        long l5 = l2 ^ 0x1C07878DF4F9L;
        long l6 = l2 ^ 0x781EB4E3B245L;
        long l7 = l2 ^ 0x1C8DD3670046L;
        long l8 = l2 ^ 0x5CCD37A077DAL;
        long l9 = l2 ^ 0x397F735980AL;
        long l10 = l2 ^ 0x6CF38A84BAC6L;
        long l11 = l2 ^ 0x2F876E073FAAL;
        long l12 = l2 ^ 0x55CBDBA2E30CL;
        long l13 = l2 ^ 0x2870BCB3C31CL;
        long l14 = l2 ^ 0x5E42A5BE2FE9L;
        long l15 = l2 ^ 0x75707D402EE4L;
        int n = (int)(l15 >>> 32);
        int n2 = (int)(l15 << 32 >>> 48);
        int n3 = (int)(l15 << 48 >>> 48);
        super("Nametags", "Shows custom Nametags instead of the Vanilla ones", HudGraphMode.Render, l14);
        this.A = new ModeComponent2();
        this.B = new ToggleOption("Self", true, "Show your own Nametag\nWorks in F5/Freecam/FreeLook\n");
        this.C = new ToggleOption("Invisibles", true, "Show Nametags for invisible players");
        this.D = new ValueSetting2("Range", 500, 10, 1000, 10, "Range to show Nametags within");
        this.E = new SliderOption("YOffset", 0.5, 0.0, 2.0, 0.1, "Y Offset between player eyes and Nametag");
        this.F = new ToggleOption("Shadow", false, "Text shadow");
        this.G = new SliderOption("NameScale", 1.0, 0.5, 3.0, 0.05, "Scale of name line text");
        this.H = new ValueSetting4("Name", "Name colors (neutral/friend/target)");
        this.I = new ClientColorBindingImpl(l8, "NeutralName", ISO88591CryptoHelper3.a, "Neutral name color", (OptionBase)this.H);
        this.J = new ClientColorBindingImpl(l8, "FriendName", ISO88591CryptoHelper3.a, "Friend name color", (OptionBase)this.H);
        this.K = new ClientColorBindingImpl(l8, "TargetName", ISO88591CryptoHelper3.a, "Target name color", (OptionBase)this.H);
        this.L = new ToggleOption("ShowBurrowed", false, l5, "Show burrowed player in another color", (OptionBase)this.H);
        this.M = new ClientColorBindingImpl(l3, "BurrowedColor", ISO88591CryptoHelper3.f, "Burrowed player color", this.L::a, this.H);
        this.N = new ToggleOption("Gamemode", true, "Show player's gamemode in name line");
        this.O = new ClientColorBindingImpl(l8, "GamemodeColor", ISO88591CryptoHelper3.a, "Gamemode segment color", (OptionBase)this.N);
        this.P = new ToggleOption("Ping", true, "Show player's ping in name line");
        this.Q = new ClientColorBindingImpl(l8, "PingColor", ISO88591CryptoHelper3.g, "Ping color for <= 150 ms", (OptionBase)this.P);
        this.R = new ClientColorBindingImpl(l8, "PingHighColor", ISO88591CryptoHelper3.f, "Ping color for > 150 ms", (OptionBase)this.P);
        this.S = new ToggleOption("Pops", true, "Show player's totem pops in name line");
        this.T = new ClientColorBindingImpl("PopsColor", ISO88591CryptoHelper3.a, "Pops segment color");
        this.U = new ToggleOption("Distance", false, "Show player's distance in name line");
        this.V = new ToggleOption("Suffix", true, l5, "Append 'm' suffix to the distance value", (OptionBase)this.U);
        this.W = new ClientColorBindingImpl(l8, "Color", ISO88591CryptoHelper3.a, "Distance segment color", (OptionBase)this.U);
        this.X = new ToggleOption("Health", true, "Show player's health in name line");
        this.Y = new ClientColorBindingImpl(l8, "HealthLow", ISO88591CryptoHelper3.f, "Low HP color", (OptionBase)this.X);
        this.Z = new ClientColorBindingImpl(l8, "HealthMid", ISO88591CryptoHelper3.e, "Mid HP color", (OptionBase)this.X);
        this.aa = new ClientColorBindingImpl(l8, "HealthHigh", ISO88591CryptoHelper3.g, "High HP color", (OptionBase)this.X);
        this.ab = new ToggleOption("DisplayItems", true, "Show player items below nametag");
        this.ac = new ValueSetting2(n, (short)n2, "ItemPadding", 4, (char)n3, 0, 20, 1, "Padding between nametag and items above", this.ab);
        this.ad = new ValueSetting2(n, (short)n2, "ItemTextPadding", 0, (char)n3, 0, 20, 1, "Padding between items and text above", this.ab);
        this.ae = new ToggleOption("IgnoreEmpty", true, l5, "Don't show empty item slots", (OptionBase)this.ab);
        this.af = new ValueSetting2(n, (short)n2, "ItemSpacing", 2, (char)n3, 0, 10, 1, "Spacing between items", this.ab);
        this.ag = new ModeOption("Durability", OverlayTextMode.Overlay, "Show item durability\n - Off: Don't show\n - Overlay: Show Vanilla overlay\n - Text: Show percentage text\n - Both: Show overlay and text\n - Hybrid: Show Vanilla count and text\n", l10, (OptionBase)this.ab);
        this.ah = new ToggleOption("OnlyDura", false, l5, "Only show durability bar/text, hide item icons and enchants", (OptionBase)this.ab);
        this.ai = new ToggleOption("DisplayEnchants", true, l5, "Show enchantments on items", (OptionBase)this.ab);
        this.aj = new SliderOption("EnchantTextScale", 1.0, 0.1, 2.0, 0.1, "Scale of enchantment text", this.ai::a, this.ab, l11);
        this.ak = new ClientColorBindingImpl(l3, "EnchantColor", ISO88591CryptoHelper3.a, "Enchantment text color", this.ai::a, this.ab);
        this.al = new ToggleOption("Background", true, "Draw background behind Nametags");
        this.am = new ClientColorBindingImpl(l8, "Color", ISO88591CryptoHelper3.P, "Background color", (OptionBase)this.al);
        this.an = new ValueSetting2(n, (short)n2, "Padding", 1, (char)n3, 0, 10, 1, "Background padding", this.al);
        this.ao = new ValueSetting2(n, (short)n2, "Roundness", 0, (char)n3, 0, 10, 1, "Background roundness", this.al);
        this.ap = new ToggleOption("Outline", true, "Outline", this.al::a);
        this.aq = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Outline color", this.al::a, this.ap);
        this.ar = new ValueSetting2("Radius", 1, 0, 15, 1, "Outline radius", this.al::a, this.ap, l9);
        this.as = new ModeOption(l6, "Quality", LowMediumMode.Low, "Outline quality\nLow works fine for nametags rectangles\nSince it's just rectangles\n", () -> {
            int n;
            CallSite callSite;
            long l;
            block10: {
                l = bb ^ 0x210CD4021581L;
                callSite = ZkmStringPool.a("r", (long)-5245356327496193176L, (long)l);
                
                n = this.al.a().booleanValue();
                if (callSite != false) break block10;
            
                {
                    if (n == 0) return 0 != 0;
                }
                n = this.ar.a(new Object[0]);
            }
            
            if (callSite != false) return n != 0;
        
            {
                if (n <= 3) return 0 != 0;
            }
            return 1 != 0;
        }, this.ap);
        this.at = new ValueSetting9("Glow", 0.0f, 0.0f, 0.5f, 0.01f, "Glow intensity\nSet to 0 to disable glow\n", this.al::a, l4, this.ap);
        this.au = new ValueSetting2("Bloom", 0, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n", this.al::a, this.ap, l9);
        this.av = new ValueSetting9("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            int n;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x50BB77F8E7ACL;
                callSite = ZkmStringPool.a("r", (long)5169133097922284583L, (long)l);
                
                n = this.al.a().booleanValue();
                if (callSite == false) break block7;
            
                {
                    if (n == 0) return 0 != 0;
                }
                n = this.au.a(new Object[0]);
            }
            
            if (callSite == false) return n != 0;
            if (n <= 0) return 0 != 0;
            return 1 != 0;
        
        }, l4, this.ap);
        this.aw = new ValueSetting2("TextBloom", 0, 0, 6, 1, "Text bloom blur passes (0 = disabled)");
        this.ax = new ModeOption(l6, "Original", KeepAddMode.Keep, "How to handle original text with bloom\n - Off: Only bloom, no original\n - Keep: Original text + glow only outside text\n - Add: Original text + glow everywhere (brighter)\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x4DA17F43C54FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7304678274580639428L, (long)l);
                    
                    bl = this.aw.a(new Object[0]).intValue();
                    if (callSite == false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.aw);
        this.ay = new ValueSetting9("Opacity", 1.0f, 0.0f, 2.0f, 0.05f, "Bloom opacity/intensity scale", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3A09B3D19075L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3657163911476440732L, (long)l);
                    
                    bl = this.aw.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l4, this.aw);
        this.az = new ToggleOption("Items", false, "Show nametags on dropped items");
        this.aA = new SliderOption("ItemScale", 0.75, 0.1, 2.0, 0.05, "Text scale for item nametags", l7, this.az);
        this.aB = new ClientColorBindingImpl(l8, "Name", ISO88591CryptoHelper3.a, "Item name color", (OptionBase)this.az);
        this.aC = new ClientColorBindingImpl(l8, "Count", ISO88591CryptoHelper3.a, "Item count color", (OptionBase)this.az);
        this.aD = new ToggleOption("Villagers", false, "Show villager nametags with their trades\nTrades are cached whenever a trade GUI is opened\n");
        this.aE = new ToggleOption("AutoOpen", false, l5, "Silently query villagers in interact range for their trades\nThe trade GUI only opens when you actually right click\n", (OptionBase)this.aD);
        this.aF = new ModeOption(l6, "Mode", NCPGrimMode3.Grim, "Interaction mode for AutoOpen\n - NCP: Rotates/interacts on the NCP pass (cc, 6b6t, etc.)\n - Grim: Rotates/interacts on the Grim pass (2b2t, grim cc, etc.)\n - Ghost: Ghost rotations + use key presses only, no injected packets\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x7A50CBF72031L;
                    long l2 = l ^ 0x4F7206E1609CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-9041931272069783848L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-9171005201950272069L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        }, this.aE);
        this.aG = new ToggleOption("Rotate", true, "Rotate towards villagers when silently fetching their trades", l13, () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x2FA96BA9EACEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)5222995326517253159L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)5289721016980838305L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        }, this.aE);
        this.aH = new ValueSetting9("AimSpeed", 0.3f, 0.1f, 1.0f, 0.05f, "Ghost aim speed", this::a, l4, this.aE);
        this.aI = new Value0Setting("ClickDelay", new int[]{150, 400}, 0, 2000, 10, l12, "Reaction time (ms) between the crosshair landing on a villager and pressing use", this::a, (OptionBase)this.aE);
        this.aJ = new Value0Setting("CloseDelay", new int[]{600, 1500}, 0, 5000, 10, l12, "Reaction time (ms) the trade menu stays open (reading trades) before it is closed", this::a, (OptionBase)this.aE);
        this.aK = new ValueSetting2(n, (short)n2, "Range", 30, (char)n3, 5, 100, 5, "Range to show villager nametags within", this.aD);
        this.aL = new SliderOption("Scale", 1.0, 0.3, 2.0, 0.05, "Scale of villager nametags", l7, this.aD);
        this.aM = new SliderOption("ItemScale", 1.5, 0.5, 3.0, 0.05, "Scale of trade item icons relative to the text", l7, this.aD);
        this.aN = new ClientColorBindingImpl(l8, "Header", ISO88591CryptoHelper3.a, "Profession and level text color", (OptionBase)this.aD);
        this.aO = new ClientColorBindingImpl(l8, "Label", ISO88591CryptoHelper3.a, "Enchanted book label color", (OptionBase)this.aD);
        this.aP = null;
        this.aQ = null;
        this.aR = null;
        this.aS = new Vector3d();
        this.aT = new double[6];
        this.am.o = true;
        this.aq.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block26: {
            Nametags nametags;
            Vec3 vec3;
            long l;
            long l2;
            block27: {
                block25: {
                    Nametags nametags2;
                    block24: {
                        block23: {
                            Nametags nametags3;
                            l2 = (Long)objectArray[0];
                            long l3 = l2 = bb ^ l2;
                            long l4 = l3 ^ 0x601DE1CCEC63L;
                            l = l3 ^ 0x601896442C02L;
                            CallSite callSite = ZkmStringPool.a("r", (long)2794325458531790172L, (long)l2);
                            
                            nametags3 = x;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)nametags3, (Object)new Object[0], (long)2802603967604723577L, (long)l2) == false) break block23;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                if (ClientComponent80.a(objectArray2)) break block24;
                            }
                        }
                        this.aP = null;
                        return;
                    }
                    vec3 = Nametags.l.gameRenderer.mainCamera().position();
                    
                    Vec3 vec32 = vec3;
                    Nametags nametags4 = this;
                    Vec3 vec33 = vec3;
                    this.aP = (Player[])Nametags.l.level.players().stream().filter(abstractClientPlayer -> {
                        Object object;
                        block2: {
                            block3: {
                                long l = bb ^ 0x6EE304699DCEL;
                                long l2 = l ^ 0x2469FF62B99DL;
                                CallSite callSite = ZkmStringPool.a("r", (long)4458085833732142661L, (long)l);
                                
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l2;
                                objectArray[0] = abstractClientPlayer;
                                object = ZkmStringPool.a("r", (Object)objectArray, (long)4607084469405373952L, (long)l);
                                if (callSite == false) break block2;
                                if (object != false) break block3;
                            
                                object = true;
                                break block2;
                            }
                            object = false;
                        }
                        return (boolean)object;
                    }).filter(abstractClientPlayer -> {
                        boolean bl;
                        long l = bb ^ 0x71FBD43B8083L;
                        CallSite callSite = ZkmStringPool.a("r", (long)2347310450063715080L, (long)l);
                        
                        bl = this.C.a();
                        if (callSite == false) return bl;
                    
                        {
                            if (bl) return true;
                            if (abstractClientPlayer.isInvisible()) return false;
                        }
                        return true;
                    }).filter(abstractClientPlayer -> {
                        double d;
                        block2: {
                            block3: {
                                long l = bb ^ 0x6F2CA3814B97L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-1647598286833535618L, (long)l);
                                
                                double d2 = vec32.distanceTo(abstractClientPlayer.getEyePosition()) - (double)this.D.a(new Object[0]).intValue();
                                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                                if (callSite != false) break block2;
                                if (d > 0) break block3;
                            
                                d = 1.0;
                                break block2;
                            }
                            d = 0.0;
                        }
                        return (boolean)d;
                    }).filter(abstractClientPlayer -> {
                        Object object;
                        CallSite callSite;
                        long l;
                        block23: {
                            block24: {
                                block21: {
                                    block22: {
                                        l = bb ^ 0x2480E3C63C0AL;
                                        callSite = ZkmStringPool.a("r", (long)-7198433281474193535L, (long)l);
                                        
                                        if (abstractClientPlayer != Nametags.l.player) {
                                            return true;
                                        }
                                    
                                        
                                        object = this.B.a();
                                        if (callSite == false) break block21;
                                    
                                        {
                                            if (object) break block22;
                                            return false;
                                        }
                                    }
                                    object = Nametags.l.options.getCameraType().isFirstPerson();
                                }
                                
                                if (callSite == false) break block23;
                            
                                {
                                    if (object) break block24;
                                    return true;
                                }
                            }
                            object = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-7189523639290448476L, (long)l);
                        }
                        
                        if (callSite == false) return object;
                    
                        {
                            if (object) return true;
                            if (ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)new Object[0], (long)-7189523639290448476L, (long)l) == false) return 0;
                        }
                        return true;
                    }).sorted(Comparator.comparing(player -> player.distanceToSqr(vec33)).reversed()).toArray(Player[]::new);
                    nametags2 = this;
                
                    {
                        if (!nametags2.az.a().booleanValue()) break block25;
                    }
                    Vec3 vec34 = vec3;
                    Nametags nametags5 = this;
                    Vec3 vec35 = vec3;
                    this.aQ = (ItemEntity[])StreamSupport.stream(Nametags.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof ItemEntity).map(entity -> (ItemEntity)entity).filter(itemEntity -> {
                        double d;
                        block2: {
                            block3: {
                                long l = bb ^ 0x581DAC6BFA4AL;
                                CallSite callSite = ZkmStringPool.a("r", (long)6510652054854980033L, (long)l);
                                
                                double d2 = vec34.distanceTo(itemEntity.position()) - (double)this.D.a(new Object[0]).intValue();
                                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                                if (callSite == false) break block2;
                                if (d > 0) break block3;
                            
                                d = 1.0;
                                break block2;
                            }
                            d = 0.0;
                        }
                        return (boolean)d;
                    }).sorted(Comparator.comparing(itemEntity -> itemEntity.distanceToSqr(vec35)).reversed()).toArray(ItemEntity[]::new);
                    if (l2 >= 0L) {
                        // empty if block
                    }
                    break block27;
                }
                this.aQ = null;
            }
            
            nametags = this;
        
            {
                if (!nametags.aD.a().booleanValue()) break block26;
            }
            Vec3 vec36 = vec3;
            Nametags nametags6 = this;
            Vec3 vec37 = vec3;
            this.aR = (AbstractVillager[])StreamSupport.stream(Nametags.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof AbstractVillager).map(entity -> (AbstractVillager)entity).filter(abstractVillager -> {
                double d;
                block2: {
                    block3: {
                        long l = bb ^ 0x8931B3735C7L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-7649598153425904052L, (long)l);
                        
                        double d2 = vec36.distanceTo(abstractVillager.getEyePosition()) - (double)this.aK.a(new Object[0]).intValue();
                        d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                        if (callSite == false) break block2;
                        if (d > 0) break block3;
                    
                        d = 1.0;
                        break block2;
                    }
                    d = 0.0;
                }
                return (boolean)d;
            }).sorted(Comparator.comparing(abstractVillager -> abstractVillager.distanceToSqr(vec37)).reversed()).toArray(AbstractVillager[]::new);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ClientComponent109.c(objectArray3);
            return;
        }
        this.aR = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a() {
        Object object;
        block8: {
            long l = bb ^ 0x47C39A443692L;
            long l2 = l ^ 0x72E15752763FL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7601402914478514919L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-7631007857998200040L, (long)l);
            if (callSite == false) return (boolean)object;
        
            {
                if (object == false && this.aF.a() != NCPGrimMode3.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        long l2;
        block13: {
            CallSite callSite;
            block12: {
                l2 = bb ^ 0x538D73A1ECF8L;
                l = l2 ^ 0x74691777613EL;
                callSite = ZkmStringPool.a("r", (long)5541802608484042611L, (long)l2);
                
                object = this.aD.a();
                if (callSite == false) break block12;
            
                {
                    if (!object) return;
                }
                object = this.aE.a();
            }
            
            if (callSite == false) break block13;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)this, (long)5719185706526937495L, (long)l2);
        }
        
        if (object) return;
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = (boolean)this.aG.a();
        objectArray[1] = ((NCPGrimMode3)this.aF.a()).interactMode;
        objectArray[0] = clientComponent5;
        ClientComponent109.d(objectArray);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        long l2;
        block13: {
            CallSite callSite;
            block12: {
                l2 = bb ^ 0x2EF4BD5A84B1L;
                l = l2 ^ 0x40A02E71C47DL;
                callSite = ZkmStringPool.a("r", (long)2639405586625408826L, (long)l2);
                
                object = this.aD.a();
                if (callSite == false) break block12;
            
                {
                    if (!object) return;
                }
                object = this.aE.a();
            }
            
            if (callSite == false) break block13;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)this, (long)2816962400928725470L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[3];
        objectArray[2] = (double)this.aH.a(new Object[0]).floatValue();
        objectArray[1] = booleanState2;
        objectArray[0] = l;
        ClientComponent109.f(objectArray);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        boolean bl;
        long l;
        long l2 = l = bb ^ 0x3B00AE068AC0L;
        long l3 = l2 ^ 0x7E4540A98167L;
        long l4 = l2 ^ 0x6D6B06175306L;
        long l5 = l2 ^ 0x5D9F1CC31CB3L;
        long l6 = l2 ^ 0x543405DC757DL;
        CallSite callSite = ZkmStringPool.a("r", (long)3084992758140707147L, (long)l);
        
        bl = this.aD.a();
    
        {
            if (!bl) return;
        }
        
        if (!this.aE.a().booleanValue()) {
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (long)2983293444557961135L, (long)l) != false) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = this.aI.b(objectArray2);
            objectArray3[2] = this.aI.a(objectArray);
            objectArray3[1] = l5;
            objectArray3[0] = clientComponent8;
            ClientComponent109.g(objectArray3);
            return;
        }
    
        Object[] objectArray = new Object[4];
        objectArray[3] = (boolean)this.aG.a();
        objectArray[2] = ((NCPGrimMode3)this.aF.a()).interactMode;
        objectArray[1] = clientComponent8;
        objectArray[0] = l4;
        ClientComponent109.e(objectArray);
    }

    @EventHandler
    public void a(ModuleState11 moduleState11) {
        long l = bb ^ 0x7DABB041EF6L;
        long l2 = l ^ 0x75E15B90F077L;
        
        if (this.aD.a().booleanValue()) {
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState11;
            objectArray[0] = l2;
            ClientComponent109.i(objectArray);
        }
    
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        long l;
        block12: {
            CallSite callSite;
            long l2;
            long l3 = l2 = bb ^ 0x798083D28264L;
            l = l3 ^ 0x5D054875A3EFL;
            long l4 = l3 ^ 0x3CC56D7D89C3L;
            long l5 = l3 ^ 0x16B428087DD9L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)2482708326441626095L, (long)l2);
            
            if (!this.aD.a().booleanValue()) {
                return;
            }
        
            
            
            if (!this.aE.a().booleanValue()) break block12;
        
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (long)2432659670145761035L, (long)l2);
        
            
            if (callSite != false) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = this.aJ.b(objectArray2);
                objectArray3[2] = l;
                objectArray3[1] = this.aJ.a(objectArray);
                objectArray3[0] = moduleState10;
                ClientComponent109.j(objectArray3);
                return;
            }
        
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = 0;
        objectArray[2] = l;
        objectArray[1] = 0;
        objectArray[0] = moduleState10;
        ClientComponent109.j(objectArray);
    }

    @Override
    public void l() {
        this.aR = null;
        ClientComponent109.a(new Object[0]);
    }

    /*
     * Exception decompiling
     */
    private ItemStack a(Object[] var1_1) {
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

    private Float a(Object[] objectArray) {
        block4: {
            Player player = (Player)objectArray[0];
            long l = (Long)objectArray[1];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3525555017308400818L, (long)l);
            try {
                ReadOnlyScoreInfo readOnlyScoreInfo;
                block5: {
                    Scoreboard scoreboard = Nametags.l.level.getScoreboard();
                    Objective objective = scoreboard.getDisplayObjective(DisplaySlot.LIST);
                    if (objective == null) break block4;
                    ScoreHolder scoreHolder = ScoreHolder.fromGameProfile((GameProfile)player.getGameProfile());
                    ReadOnlyScoreInfo readOnlyScoreInfo2 = scoreboard.getPlayerScoreInfo(scoreHolder, objective);
                    try {
                        readOnlyScoreInfo = readOnlyScoreInfo2;
                        if (callSite != false) break block5;
                        if (readOnlyScoreInfo == null) break block4;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-3599091774551281448L, (long)l);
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @EventHandler
    public void a(GuiHelper var1_1) {
        block335: {
            block276: {
                block275: {
                    v0 = var2_2 = Nametags.bb ^ 68528859962775L;
                    var4_3 = v0 ^ 32960185758025L;
                    var6_4 = v0 ^ 93892695841924L;
                    var8_5 = v0 ^ 98904943461790L;
                    var10_6 = v0 ^ 81487530761599L;
                    var12_7 = v0 ^ 64517686078430L;
                    var14_8 = v0 ^ 38136126944372L;
                    var16_9 = v0 ^ 17633997537364L;
                    var18_10 = v0 ^ 55291938517481L;
                    var20_11 = v0 ^ 90047739322770L;
                    var22_12 = v0 ^ 73776337988184L;
                    var24_13 = v0 ^ 74129935739896L;
                    var26_14 = v0 ^ 81665701925848L;
                    var28_15 = v0 ^ 122568891352848L;
                    var30_16 = v0 ^ 99362651136730L;
                    var32_17 = v0 ^ 86692017272606L;
                    var34_18 = v0 ^ 81129651341016L;
                    var36_19 = v0 ^ 7694939461276L;
                    var38_20 = v0 ^ 60653048465671L;
                    var40_21 = v0 ^ 3479942713753L;
                    var42_22 = v0 ^ 56818466574012L;
                    var44_23 = v0 ^ 135809372107662L;
                    var46_24 = v0 ^ 55691389037558L;
                    var48_25 = v0 ^ 20802406118122L;
                    var50_26 = v0 ^ 67922852554068L;
                    var52_27 = v0 ^ 128435274408788L;
                    var54_28 = v0 ^ 47209703599010L;
                    var56_29 = v0 ^ 75335627302618L;
                    var58_30 = v0 ^ 113914345567672L;
                    var60_31 = v0 ^ 39690880836352L;
                    var62_32 = v0 ^ 15078778280994L;
                    var64_33 = v0 ^ 12532823768477L;
                    var66_34 = v0 ^ 75067373622789L;
                    var68_35 = v0 ^ 93859318895071L;
                    var70_36 = v0 ^ 35567869792181L;
                    var79_37 = ZkmStringPool.a("r", (long)9045231098811741724L, (long)var2_2);
                    v1 = this;
                    {
                        catch (MatchException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)9096457697864089832L, (long)var2_2);
                        }
                    }
                    
                    if (v1.aP != null) break block275;
                    return;
                
                }
                
                if (this.aw.a(new Object[0]) <= 0) break block276;
            
                v5 = true;
                break block335;
            }
            v5 = false;
        }
        Nametags.z = v5;
        try {
            block333: {
                block334: {
                    block332: {
                        block338: {
                            block282: {
                                block337: {
                                    block281: {
                                        block278: {
                                            block280: {
                                                block336: {
                                                    block277: {
                                                        
                                                        if (!this.ap.a().booleanValue()) break block277;
                                                        v6 = this.al.a();
                                                    
                                                        
                                                        if (!v6) break block277;
                                                    
                                                        v9 = true;
                                                        break block336;
                                                    }
                                                    v9 = false;
                                                }
                                                var80_38 = v9;
                                                v10 = var80_38;
                                                {
                                                    catch (MatchException v11) {
                                                        throw ZkmStringPool.a("r", (Object)v11, (long)9096457697864089832L, (long)var2_2);
                                                    }
                                                }
                                                if (!v10) break block278;
                                                if (this.aq.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) {
                                                    break block280;
                                                }
                                                ** GOTO lbl101
                                                catch (MatchException v12) {
                                                    throw ZkmStringPool.a("r", (Object)v12, (long)9096457697864089832L, (long)var2_2);
                                                }
                                            }
                                            
                                            v13 = new Object[1];
                                            v13[0] = var40_21;
                                            ModuleHelper4.j.i(v13);
                                            break block278;
                                            catch (MatchException v14) {
                                                throw ZkmStringPool.a("r", (Object)v14, (long)9096457697864089832L, (long)var2_2);
                                            }
lbl101:
                                            // 1 sources

                                            v15 = new Object[1];
                                            v15[0] = var40_21;
                                            ModuleHelper4.i.i(v15);
                                        
                                        }
                                        v17 = new Object[2];
                                        v17[1] = var10_6;
                                        v17[0] = (int)this.aw.a(new Object[0]);
                                        TextComponent3.a(v17);
                                        v18 = Nametags.l.getCurrentServer();
                                        {
                                            catch (MatchException v19) {
                                                throw ZkmStringPool.a("r", (Object)v19, (long)9096457697864089832L, (long)var2_2);
                                            }
                                        }
                                        
                                        if (v18 == null) break block281;
                                        v20 = Nametags.l.getCurrentServer();
                                    
                                        v22 = v20.ip;
                                        {
                                            catch (MatchException v23) {
                                                throw ZkmStringPool.a("r", (Object)v23, (long)9096457697864089832L, (long)var2_2);
                                            }
                                        }
                                        
                                        if (v22 == null) break block281;
                                        v24 = Nametags.l.getCurrentServer().ip;
                                    
                                        
                                        if (!v24.contains("hoplite.gg")) break block281;
                                    
                                        v27 = true;
                                        break block337;
                                    }
                                    v27 = false;
                                }
                                var81_39 = v27;
                                v28 = Nametags.l.getCurrentServer();
                                {
                                    catch (MatchException v29) {
                                        throw ZkmStringPool.a("r", (Object)v29, (long)9096457697864089832L, (long)var2_2);
                                    }
                                }
                                
                                if (v28 == null) break block282;
                                v30 = Nametags.l.getCurrentServer();
                            
                                v32 = v30.ip;
                                {
                                    catch (MatchException v33) {
                                        throw ZkmStringPool.a("r", (Object)v33, (long)9096457697864089832L, (long)var2_2);
                                    }
                                }
                                
                                if (v32 == null) break block282;
                                v34 = Nametags.l.getCurrentServer().ip.toLowerCase();
                            
                                
                                if (!v34.contains("hypixel")) break block282;
                            
                                v37 = true;
                                break block338;
                            }
                            v37 = false;
                        }
                        var82_40 = v37;
                        
                        v38 = new Object[1];
                        v38[0] = var14_8;
                        v39 = GuiHelper11.a(v38) != false ? GuiHelper11.a(new Object[0]) : var1_1.b;
                    
                        var83_41 = v39;
                        for (Player var87_60 : this.aP) {
                            block310: {
                                block345: {
                                    block322: {
                                        block321: {
                                            block319: {
                                                block320: {
                                                    block306: {
                                                        block308: {
                                                            block304: {
                                                                block303: {
                                                                    block297: {
                                                                        block302: {
                                                                            block301: {
                                                                                block342: {
                                                                                    block300: {
                                                                                        block299: {
                                                                                            block298: {
                                                                                                block296: {
                                                                                                    block295: {
                                                                                                        block288: {
                                                                                                            block294: {
                                                                                                                block284: {
                                                                                                                    block287: {
                                                                                                                        block286: {
                                                                                                                            block283: {
                                                                                                                                
                                                                                                                                
                                                                                                                                v41 = new Object[3];
                                                                                                                                v41[2] = (double)var1_1.e;
                                                                                                                                v41[1] = var87_60;
                                                                                                                                v41[0] = this.aS;
                                                                                                                                EntityHelper12.b(v41);
                                                                                                                                this.aS.add(0.0, (double)var87_60.getEyeHeight(var87_60.getPose()) + this.E.a(new Object[0]), 0.0);
                                                                                                                                v42 = new Object[3];
                                                                                                                                v42[2] = var4_3;
                                                                                                                                v42[1] = this.A;
                                                                                                                                v42[0] = this.aS;
                                                                                                                                v43 = ClientComponent104.a(v42);
                                                                                                                            
                                                                                                                                if (!v43) {
                                                                                                                                    continue;
                                                                                                                                }
                                                                                                                            
                                                                                                                                v46 = new Object[2];
                                                                                                                                v46[1] = var83_41;
                                                                                                                                v46[0] = this.aS;
                                                                                                                                ClientComponent104.c(v46);
                                                                                                                                v47 = new Object[1];
                                                                                                                                v47[0] = var64_33;
                                                                                                                                v48 = new Object[2];
                                                                                                                                v48[1] = var46_24;
                                                                                                                                v48[0] = (double)this.G.a(new Object[0]);
                                                                                                                                ClientAccessor23.a(v47).k(v48);
                                                                                                                                var88_61 = new String[16];
                                                                                                                                var89_62 /* !! */  = new StringState9[16];
                                                                                                                                var90_63 /* !! */  = new boolean[16];
                                                                                                                                var91_64 = 0;
                                                                                                                                
                                                                                                                                if (!this.N.a().booleanValue()) break block283;
                                                                                                                            
                                                                                                                                v50 = new Object[2];
                                                                                                                                v50[1] = var30_16;
                                                                                                                                v50[0] = var87_60;
                                                                                                                                var92_66 = ClientComponent88.a(v50);
                                                                                                                                
                                                                                                                                v51 = var92_66 == GameType.CREATIVE ? "[C]" : "[S]";
                                                                                                                            
                                                                                                                                var93_69 /* !! */  = v51;
                                                                                                                                var88_61[var91_64] = var93_69 /* !! */ ;
                                                                                                                                var89_62 /* !! */ [var91_64] = this.O.a(new Object[0]);
                                                                                                                                var90_63 /* !! */ [var91_64] = false;
                                                                                                                                ++var91_64;
                                                                                                                            }
                                                                                                                            
                                                                                                                            if (!this.P.a().booleanValue()) break block284;
                                                                                                                        
                                                                                                                            v54 = new Object[2];
                                                                                                                            v54[1] = var42_22;
                                                                                                                            v54[0] = var87_60;
                                                                                                                            var92_67 = ClientComponent88.b(v54);
                                                                                                                            v55 = var92_67;
                                                                                                                            {
                                                                                                                                catch (MatchException v56) {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v56, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (v55 <= 0) break block284;
                                                                                                                            
                                                                                                                            block339: {
                                                                                                                                var88_61[var91_64] = Integer.toString(var92_67);
                                                                                                                                v57 = var89_62 /* !! */ ;
                                                                                                                                v58 = var91_64;
                                                                                                                                if (var92_67 <= 150) break block286;
                                                                                                                                break block339;
                                                                                                                                catch (MatchException v59) {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v59, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v60 = this.R.a(new Object[0]);
                                                                                                                            break block287;
                                                                                                                        
                                                                                                                        }
                                                                                                                        v60 = this.Q.a(new Object[0]);
                                                                                                                    }
                                                                                                                    v57[v58] = v60;
                                                                                                                    var90_63 /* !! */ [var91_64] = false;
                                                                                                                    ++var91_64;
                                                                                                                }
                                                                                                                var92_65 = false;
                                                                                                                if (!var82_40) break block288;
                                                                                                                var93_69 /* !! */  = Nametags.l.level.getScoreboard().getPlayersTeam(var87_60.getScoreboardName());
                                                                                                                
                                                                                                                if (var93_69 /* !! */  == null) break block288;
                                                                                                            
                                                                                                                var94_70 = ZkmStringPool.a("\u00fd", (Object)var93_69 /* !! */ .getPlayerPrefix(), (long)9194534982168312494L, (long)var2_2);
                                                                                                                
                                                                                                                if (var94_70.isEmpty()) break block288;
                                                                                                            
                                                                                                                var95_74 = null;
                                                                                                                var96_77 = 0;
                                                                                                                var97_79 = 0;
                                                                                                                while (var97_79 < var94_70.length()) {
                                                                                                                    block292: {
                                                                                                                        block291: {
                                                                                                                            block290: {
                                                                                                                                block289: {
                                                                                                                                    
                                                                                                                                    
                                                                                                                                    v64 = var91_64;
                                                                                                                                    v65 = var88_61.length - 4;
                                                                                                                                
                                                                                                                                    if (v64 >= v65) break;
                                                                                                                                
                                                                                                                                    var98_82 = var94_70.charAt(var97_79);
                                                                                                                                    v68 = var98_82;
                                                                                                                                    v69 = '\u00a7';
                                                                                                                                    {
                                                                                                                                        catch (MatchException v70) {
                                                                                                                                            throw ZkmStringPool.a("r", (Object)v70, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    
                                                                                                                                    if (v68 != v69) ** GOTO lbl382
                                                                                                                                    v71 = var97_79 + 1;
                                                                                                                                    v72 = var94_70.length();
                                                                                                                                
                                                                                                                                    if (v71 >= v72) ** GOTO lbl382
                                                                                                                                    {
                                                                                                                                        catch (MatchException v74) {
                                                                                                                                            throw ZkmStringPool.a("r", (Object)v74, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    ** try [egrp 36[TRYBLOCK] [125 : 1569->1589)] { 
                                                                                                                                    {
lbl339:
                                                                                                                                        // 1 sources

                                                                                                                                        v75 = var97_79;
                                                                                                                                        v76 = var96_77;
                                                                                                                                    }
lbl342:
                                                                                                                                    // 1 sources

                                                                                                                                    catch (MatchException v77) {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v77, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    
                                                                                                                                    if (v75 <= v76 || var95_74 == null) break block289;
                                                                                                                                
                                                                                                                                    var88_61[var91_64] = var94_70.substring(var96_77, var97_79);
                                                                                                                                    var89_62 /* !! */ [var91_64] = var95_74;
                                                                                                                                    var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                                                    ++var91_64;
                                                                                                                                    var92_65 = true;
                                                                                                                                }
                                                                                                                                var99_84 = ChatFormatting.getByCode((char)var94_70.charAt(var97_79 + 1));
                                                                                                                                v79 = var99_84;
                                                                                                                                {
                                                                                                                                    catch (MatchException v80) {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v80, (long)9096457697864089832L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                
                                                                                                                                if (v79 != null) break block290;
                                                                                                                                v81 = null;
                                                                                                                                break block291;
                                                                                                                            
                                                                                                                            }
                                                                                                                            v81 = ZkmStringPool.a("r", (Object)var99_84, (long)8935790783520989063L, (long)var2_2);
                                                                                                                        }
                                                                                                                        var100_86 = v81;
                                                                                                                        
                                                                                                                        if (var100_86 != null) {
                                                                                                                        }
                                                                                                                        break block292;
                                                                                                                    
                                                                                                                        var95_74 = new StringState9(new IntState5(var66_34, (int)ZkmStringPool.a("\u00fd", (Object)var100_86, (long)9081235628102348005L, (long)var2_2)), 1.0f, var16_9, 1.0f);
                                                                                                                    }
                                                                                                                    var96_77 = var97_79 += 2;
                                                                                                                    
                                                                                                                    continue;
lbl382:
                                                                                                                    // 2 sources

                                                                                                                    ++var97_79;
                                                                                                                
                                                                                                                }
                                                                                                                if (var96_77 >= var94_70.length()) break block288;
                                                                                                                {
                                                                                                                    catch (MatchException v85) {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v85, (long)9096457697864089832L, (long)var2_2);
                                                                                                                    }
                                                                                                                }
                                                                                                                if (var95_74 == null) break block288;
                                                                                                                v86 = var91_64;
                                                                                                                break block294;
                                                                                                                catch (MatchException v87) {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v87, (long)9096457697864089832L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            
                                                                                                            block340: {
                                                                                                                if (v86 >= var88_61.length - 3) break block288;
                                                                                                                break block340;
                                                                                                                catch (MatchException v88) {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v88, (long)9096457697864089832L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            var88_61[var91_64] = var94_70.substring(var96_77);
                                                                                                            var89_62 /* !! */ [var91_64] = var95_74;
                                                                                                            var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                            ++var91_64;
                                                                                                            v89 = true;
                                                                                                        
                                                                                                            var92_65 = v89;
                                                                                                        }
                                                                                                        v91 = new Object[2];
                                                                                                        v91[1] = var50_26;
                                                                                                        v91[0] = var87_60.getScoreboardName();
                                                                                                        var93_69 /* !! */  = ZkmStringPool.a("r", (Object)v91, (long)8980875148027611586L, (long)var2_2);
                                                                                                        var94_70 = this.I.a(new Object[0]);
                                                                                                        v92 = this.L.a();
                                                                                                        {
                                                                                                            catch (MatchException v93) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v93, (long)9096457697864089832L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        if (v92) {
                                                                                                            break block295;
                                                                                                        }
                                                                                                        ** GOTO lbl448
                                                                                                    }
                                                                                                    
                                                                                                    block341: {
                                                                                                        break block341;
                                                                                                        catch (MatchException v94) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v94, (long)9096457697864089832L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    v95 = new Object[2];
                                                                                                    v95[1] = var6_4;
                                                                                                    v95[0] = var87_60;
                                                                                                    if (ClientComponent94.d(v95)) {
                                                                                                    }
                                                                                                    ** GOTO lbl448
                                                                                                
                                                                                                    var94_70 = this.M.a(new Object[0]);
                                                                                                    
                                                                                                    break block296;
lbl448:
                                                                                                    // 2 sources

                                                                                                    v97 = new Object[2];
                                                                                                    v97[1] = var26_14;
                                                                                                    v97[0] = var87_60;
                                                                                                    v98 = ZkmStringPool.a("r", (Object)v97, (long)9196018765774949179L, (long)var2_2);
                                                                                                
                                                                                                    
                                                                                                    if (v98 != false) {
                                                                                                    }
                                                                                                    ** GOTO lbl465
                                                                                                
                                                                                                    var94_70 = this.J.a(new Object[0]);
                                                                                                    
                                                                                                    break block296;
lbl465:
                                                                                                    // 1 sources

                                                                                                    v101 = ClientComponent138.a(new Object[]{var87_60});
                                                                                                
                                                                                                    
                                                                                                    if (!v101) break block296;
                                                                                                
                                                                                                    var94_70 = this.K.a(new Object[0]);
                                                                                                }
                                                                                                var88_61[var91_64] = var93_69 /* !! */ ;
                                                                                                var89_62 /* !! */ [var91_64] = var94_70;
                                                                                                var90_63 /* !! */ [var91_64] = var92_65;
                                                                                                ++var91_64;
                                                                                                if (!this.X.a().booleanValue()) break block297;
                                                                                                {
                                                                                                    catch (MatchException v104) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v104, (long)9096457697864089832L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                
                                                                                                if (!var81_39) break block298;
                                                                                                v105 = new Object[2];
                                                                                                v105[1] = var36_19;
                                                                                                v105[0] = var87_60;
                                                                                                v106 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v105, (long)9043650588866118934L, (long)var2_2);
                                                                                                break block299;
                                                                                            
                                                                                            }
                                                                                            v106 = null;
                                                                                        }
                                                                                        var95_74 = v106;
                                                                                        
                                                                                        if (var95_74 == null) break block300;
                                                                                    
                                                                                        v109 = var95_74.floatValue();
                                                                                        break block342;
                                                                                    }
                                                                                    v110 = new Object[2];
                                                                                    v110[1] = 1;
                                                                                    v110[0] = Float.valueOf(var87_60.getHealth() + var87_60.getAbsorptionAmount());
                                                                                    v109 = LongState15.a(v110);
                                                                                }
                                                                                var96_78 = v109;
                                                                                var97_80 = Float.toString(var96_78).replace(".0", "");
                                                                                cfr_temp_0 = var96_78 - 20.0f;
                                                                                v111 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                {
                                                                                    catch (MatchException v112) {
                                                                                        throw ZkmStringPool.a("r", (Object)v112, (long)9096457697864089832L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                
                                                                                if (v111 < 0) break block301;
                                                                                v113 = this.aa.a(new Object[0]);
                                                                                break block302;
                                                                            
                                                                            }
                                                                            
                                                                            v113 = var96_78 < 5.0f ? this.Y.a(new Object[0]) : this.Z.a(new Object[0]);
                                                                        
                                                                        }
                                                                        var98_83 = v113;
                                                                        var88_61[var91_64] = var97_80;
                                                                        var89_62 /* !! */ [var91_64] = var98_83;
                                                                        var90_63 /* !! */ [var91_64] = false;
                                                                        ++var91_64;
                                                                    }
                                                                    
                                                                    if (!this.S.a().booleanValue()) break block303;
                                                                
                                                                    var95_74 = (Integer)ClientComponent138.b.get(var87_60.getScoreboardName());
                                                                    
                                                                    if (var95_74 == null) break block303;
                                                                    var88_61[var91_64] = "-" + (Integer)var95_74;
                                                                    var89_62 /* !! */ [var91_64] = this.T.a(new Object[0]);
                                                                    var90_63 /* !! */ [var91_64] = false;
                                                                
                                                                    ++var91_64;
                                                                }
                                                                
                                                                if (!this.U.a().booleanValue()) break block304;
                                                            
                                                                var95_75 = Nametags.l.gameRenderer.mainCamera().position().distanceTo(var87_60.getEyePosition());
                                                                
                                                                v119 = var88_61;
                                                                v120 = var91_64;
                                                                v121 = (int)Math.round(var95_75);
                                                                v122 = this.V.a() != false ? "m" : "";
                                                            
                                                                v119[v120] = v121 + v122;
                                                                var89_62 /* !! */ [var91_64] = this.W.a(new Object[0]);
                                                                var90_63 /* !! */ [var91_64] = false;
                                                                ++var91_64;
                                                            }
                                                            var95_73 = this.F.a();
                                                            v124 = new Object[1];
                                                            v124[0] = var64_33;
                                                            v125 = new Object[3];
                                                            v125[2] = var95_73;
                                                            v125[1] = " ";
                                                            v125[0] = var34_18;
                                                            var96_76 = ClientAccessor23.a(v124).e(v125);
                                                            var98_81 = 0.0;
                                                            for (var100_87 = 0; var100_87 < var91_64; ++var100_87) {
                                                                block305: {
                                                                    
                                                                    if (var100_87 <= 0) break block305;
                                                                    v126 = var90_63 /* !! */ [var100_87];
                                                                
                                                                    if (!v126) {
                                                                        var98_81 += var96_76;
                                                                    }
                                                                }
                                                                v128 = new Object[1];
                                                                v128[0] = var64_33;
                                                                v129 = new Object[3];
                                                                v129[2] = var95_73;
                                                                v129[1] = var88_61[var100_87];
                                                                v129[0] = var34_18;
                                                                var98_81 += ClientAccessor23.a(v128).e(v129);
                                                            }
                                                            v130 = new Object[1];
                                                            v130[0] = var64_33;
                                                            v131 = new Object[2];
                                                            v131[1] = var18_10;
                                                            v131[0] = var95_73;
                                                            var100_85 = ClientAccessor23.a(v130).g(v131);
                                                            var102_88 = var98_81 / 2.0;
                                                            var104_89 = 0.0;
                                                            
                                                            if (!this.al.a().booleanValue()) break block306;
                                                        
                                                            var104_89 = (double)this.an.a(new Object[0]).intValue() + (double)this.ao.a(new Object[0]).intValue() * 0.5;
                                                            
                                                            FloatState5.c(new Object[0]);
                                                            FloatState5.a = 0.0f;
                                                            v133 = new Object[8];
                                                            v133[7] = this.am.a(new Object[0]);
                                                            v133[6] = var56_29;
                                                            v133[5] = (double)this.ao.a(new Object[0]).intValue();
                                                            v133[4] = 15;
                                                            v133[3] = var100_85 + var104_89 * 2.0;
                                                            v133[2] = var98_81 + var104_89 * 2.0;
                                                            v133[1] = -var100_85 - var104_89;
                                                            v133[0] = -var102_88 - var104_89;
                                                            FloatState5.n(v133);
                                                            v134 = new Object[1];
                                                            v134[0] = var24_13;
                                                            FloatState5.d(v134);
                                                            FloatState5.a = 1.0f;
                                                            v135 = var80_38;
                                                        
                                                            if (!v135) break block306;
                                                            {
                                                                catch (MatchException v137) {
                                                                    throw ZkmStringPool.a("r", (Object)v137, (long)9096457697864089832L, (long)var2_2);
                                                                }
                                                            }
                                                            v138 = new Object[1];
                                                            v138[0] = var22_12;
                                                            Nametags.y.u(v138);
                                                            FloatState5.a = 0.0f;
                                                            v139 = new Object[1];
                                                            v139[0] = var28_15;
                                                            v140 = new Object[9];
                                                            v140[8] = Float.valueOf(1.0f);
                                                            v140[7] = ISO88591CryptoHelper3.a.b.a(v139);
                                                            v140[6] = (double)this.ao.a(new Object[0]).intValue();
                                                            v140[5] = 15;
                                                            v140[4] = var100_85 + var104_89 * 2.0;
                                                            v140[3] = var98_81 + var104_89 * 2.0;
                                                            v140[2] = var54_28;
                                                            v140[1] = -var100_85 - var104_89;
                                                            v140[0] = -var102_88 - var104_89;
                                                            Nametags.y.o(v140);
                                                            
                                                            block343: {
                                                                if (!(this.aq.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) ** GOTO lbl698
                                                                break block343;
                                                                catch (MatchException v141) {
                                                                    throw ZkmStringPool.a("r", (Object)v141, (long)9096457697864089832L, (long)var2_2);
                                                                }
                                                            }
                                                            v142 = new Object[2];
                                                            v142[1] = Nametags.y;
                                                            v142[0] = var52_27;
                                                            ModuleHelper4.j.h(v142);
                                                        
                                                            
                                                            break block308;
lbl698:
                                                            // 1 sources

                                                            v144 = new Object[2];
                                                            v144[1] = Nametags.y;
                                                            v144[0] = var52_27;
                                                            ModuleHelper4.i.h(v144);
                                                        
                                                        }
                                                        FloatState5.a = 1.0f;
                                                    }
                                                    var106_90 = -var102_88;
                                                    for (var108_91 = 0; var108_91 < var91_64; ++var108_91) {
                                                        block309: {
                                                            
                                                            v146 = var108_91;
                                                        
                                                            {
                                                                catch (MatchException v148) {
                                                                    throw ZkmStringPool.a("r", (Object)v148, (long)9096457697864089832L, (long)var2_2);
                                                                }
                                                            }
                                                            
                                                            if (v146 <= 0) break block309;
                                                            v149 = var90_63 /* !! */ [var108_91];
                                                        
                                                            if (!v149) {
                                                                var106_90 += var96_76;
                                                            }
                                                        }
                                                        v151 = new Object[1];
                                                        v151[0] = var64_33;
                                                        v152 = new Object[6];
                                                        v152[5] = var95_73;
                                                        v152[4] = var89_62 /* !! */ [var108_91];
                                                        v152[3] = -var100_85;
                                                        v152[2] = var106_90;
                                                        v152[1] = var88_61[var108_91];
                                                        v152[0] = var32_17;
                                                        ClientAccessor23.a(v151).i(v152);
                                                        v153 = new Object[1];
                                                        v153[0] = var64_33;
                                                        v154 = new Object[3];
                                                        v154[2] = var95_73;
                                                        v154[1] = var88_61[var108_91];
                                                        v154[0] = var34_18;
                                                        var106_90 += ClientAccessor23.a(v153).e(v154);
                                                    }
                                                    v155 = new Object[1];
                                                    v155[0] = var64_33;
                                                    v156 = new Object[1];
                                                    v156[0] = var12_7;
                                                    ClientAccessor23.a(v155).n(v156);
                                                    
                                                    if (!this.ab.a().booleanValue()) break block310;
                                                
                                                    Arrays.fill(this.aT, 0.0);
                                                    var108_91 = 0;
                                                    var109_92 = 0;
                                                    var110_93 = this.ah.a();
                                                    for (var111_95 = 0; var111_95 < 6; ++var111_95) {
                                                        block318: {
                                                            block314: {
                                                                block316: {
                                                                    block317: {
                                                                        block313: {
                                                                            block312: {
                                                                                block311: {
                                                                                    v158 = new Object[3];
                                                                                    v158[2] = ZkmStringPool.a("r", (long)9213427516599381866L, (long)var2_2)[var111_95];
                                                                                    v158[1] = var87_60;
                                                                                    v158[0] = var38_20;
                                                                                    var112_96 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v158, (long)9113663931392578514L, (long)var2_2);
                                                                                    
                                                                                    v159 = var110_93;
                                                                                
                                                                                    {
                                                                                        catch (MatchException v161) {
                                                                                            throw ZkmStringPool.a("r", (Object)v161, (long)9096457697864089832L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    if (v159) {
                                                                                        break block311;
                                                                                    }
                                                                                    ** GOTO lbl810
                                                                                }
                                                                                v162 = var112_96.isDamageableItem();
                                                                                break block312;
                                                                                catch (MatchException v163) {
                                                                                    throw ZkmStringPool.a("r", (Object)v163, (long)9096457697864089832L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            if (!v162) {
                                                                                break block313;
                                                                            }
                                                                            ** GOTO lbl810
                                                                            catch (MatchException v164) {
                                                                                throw ZkmStringPool.a("r", (Object)v164, (long)9096457697864089832L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        
                                                                        this.aT[var111_95] = 0.0;
                                                                        continue;
                                                                        catch (MatchException v165) {
                                                                            throw ZkmStringPool.a("r", (Object)v165, (long)9096457697864089832L, (long)var2_2);
                                                                        }
lbl810:
                                                                        // 2 sources

                                                                        v166 = (cfr_temp_1 = this.aT[var111_95] - 0.0) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                    
                                                                        if (v166 != false) break block314;
                                                                        {
                                                                            catch (MatchException v168) {
                                                                                throw ZkmStringPool.a("r", (Object)v168, (long)9096457697864089832L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        v169 = this;
                                                                        if (!v169.ae.a().booleanValue()) break block316;
                                                                        break block317;
                                                                        catch (MatchException v170) {
                                                                            throw ZkmStringPool.a("r", (Object)v170, (long)9096457697864089832L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    
                                                                    block344: {
                                                                        break block344;
                                                                        catch (MatchException v171) {
                                                                            throw ZkmStringPool.a("r", (Object)v171, (long)9096457697864089832L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    if (var112_96.isEmpty()) break block314;
                                                                
                                                                }
                                                                this.aT[var111_95] = 32 + this.af.a(new Object[0]);
                                                            }
                                                            
                                                            if (var112_96.isEmpty()) break block318;
                                                        
                                                            var108_91 = 1;
                                                        }
                                                        
                                                        if (!this.ai.a().booleanValue()) continue;
                                                    
                                                        if (var110_93) continue;
                                                        v175 = new Object[2];
                                                        v175[1] = var112_96;
                                                        v175[0] = var8_5;
                                                        var113_98 = ItemHelper7.a(v175);
                                                        var114_99 = 0;
                                                        var115_101 = Object2IntMaps.fastIterable((Object2IntMap)var113_98).iterator();
                                                        while (var115_101.hasNext()) {
                                                            var116_103 = (Object2IntMap.Entry)var115_101.next();
                                                            v176 = new Object[2];
                                                            v176[1] = var68_35;
                                                            v176[0] = (Holder)var116_103.getKey();
                                                            var117_105 = ItemHelper7.a(v176) + " " + var116_103.getIntValue();
                                                            
                                                            v177 = new Object[1];
                                                            v177[0] = var64_33;
                                                            v178 = new Object[3];
                                                            v178[2] = (boolean)this.F.a();
                                                            v178[1] = var117_105;
                                                            v178[0] = var34_18;
                                                            this.aT[var111_95] = Math.max(this.aT[var111_95], ClientAccessor23.a(v177).e(v178) / 2.0);
                                                            ++var114_99;
                                                        
                                                        }
                                                        var109_92 = Math.max(var109_92, var114_99);
                                                    }
                                                    
                                                    if (var108_91 == 0) break block319;
                                                
                                                    
                                                    if (!var110_93) break block320;
                                                    v181 = 4;
                                                    break block321;
                                                
                                                }
                                                v181 = 32;
                                                break block321;
                                            }
                                            v181 = 0;
                                        }
                                        var111_94 = v181;
                                        var113_97 = 0.0;
                                        for (double var118_107 : this.aT) {
                                            var113_97 += var118_107;
                                            
                                        
                                        }
                                        var115_100 = var113_97 / 2.0;
                                        var117_104 = (double)(-this.ac.a(new Object[0]).intValue()) - var111_94 - var100_85 - var104_89 * 2.0;
                                        var119_108 = -var115_100;
                                        var121_109 = this.ad.a(new Object[0]).intValue();
                                        v184 = this.ag.a();
                                        v185 = OverlayTextMode.Text;
                                        {
                                            catch (MatchException v186) {
                                                throw ZkmStringPool.a("r", (Object)v186, (long)9096457697864089832L, (long)var2_2);
                                            }
                                        }
                                        
                                        if (v184 == v185) break block322;
                                        v187 = this.ag.a();
                                        v188 = OverlayTextMode.Both;
                                    
                                        
                                        if (v187 == v188) break block322;
                                        v190 = this.ag.a();
                                        v191 = OverlayTextMode.Hybrid;
                                    
                                        if (v190 != v191) break block345;
                                    }
                                    for (var123_110 = 0; var123_110 < 6; ++var123_110) {
                                        v193 = new Object[3];
                                        v193[2] = ZkmStringPool.a("r", (long)9213427516599381866L, (long)var2_2)[var123_110];
                                        v193[1] = var87_60;
                                        v193[0] = var38_20;
                                        var124_111 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v193, (long)9113663931392578514L, (long)var2_2);
                                        
                                        if (!var124_111.isDamageableItem()) continue;
                                    
                                        v195 = new Object[1];
                                        v195[0] = var64_33;
                                        v196 = new Object[3];
                                        v196[2] = var70_36;
                                        v196[1] = true;
                                        v196[0] = 0.75;
                                        ClientAccessor23.a(v195).j(v196);
                                        v197 = new Object[1];
                                        v197[0] = var64_33;
                                        v198 = new Object[2];
                                        v198[1] = var18_10;
                                        v198[0] = (boolean)this.F.a();
                                        var121_109 += ClientAccessor23.a(v197).g(v198);
                                        
                                        v199 = new Object[1];
                                        v199[0] = var64_33;
                                        v200 = new Object[1];
                                        v200[0] = var12_7;
                                        ClientAccessor23.a(v199).n(v200);
                                        break;
                                    
                                    }
                                }
                                for (var123_110 = 0; var123_110 < 6; ++var123_110) {
                                    block331: {
                                        block328: {
                                            block330: {
                                                block324: {
                                                    block327: {
                                                        block326: {
                                                            block323: {
                                                                v202 = new Object[3];
                                                                v202[2] = ZkmStringPool.a("r", (long)9213427516599381866L, (long)var2_2)[var123_110];
                                                                v202[1] = var87_60;
                                                                v202[0] = var38_20;
                                                                var124_111 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v202, (long)9113663931392578514L, (long)var2_2);
                                                                var125_112 = this.aT[var123_110];
                                                                
                                                                if (var125_112 == 0.0) {
                                                                    continue;
                                                                }
                                                            
                                                                
                                                                if (!var110_93) break block323;
                                                                v204 = var124_111.isDamageableItem();
                                                            
                                                                
                                                                if (!v204) break block324;
                                                            
                                                                var127_113 = var124_111.getBarWidth();
                                                                var128_45 = 26.0;
                                                                var130_48 = var119_108 + (var125_112 - var128_45) / 2.0;
                                                                FloatState5.c(new Object[0]);
                                                                v207 = new Object[6];
                                                                v207[5] = new StringState9(new IntState5(0, 0, 0), 1.0f, var16_9, 1.0f);
                                                                v207[4] = 4.0;
                                                                v207[3] = var128_45;
                                                                v207[2] = var117_104;
                                                                v207[1] = var60_31;
                                                                v207[0] = var130_48;
                                                                FloatState5.g(v207);
                                                                v208 = new Object[6];
                                                                v208[5] = new StringState9(new IntState5(var66_34, var124_111.getBarColor()), 1.0f, var16_9, 1.0f);
                                                                v208[4] = 2.0;
                                                                v208[3] = (double)(var127_113 * 2);
                                                                v208[2] = var117_104;
                                                                v208[1] = var60_31;
                                                                v208[0] = var130_48;
                                                                FloatState5.g(v208);
                                                                v209 = new Object[1];
                                                                v209[0] = var24_13;
                                                                FloatState5.d(v209);
                                                                {
                                                                    catch (MatchException v210) {
                                                                        throw ZkmStringPool.a("r", (Object)v210, (long)9096457697864089832L, (long)var2_2);
                                                                    }
                                                                }
                                                            }
                                                            v211 = var83_41;
                                                            v212 = var124_111;
                                                            v213 = (int)var119_108;
                                                            v214 = (int)var117_104;
                                                            v215 = 2.0f;
                                                            v216 = this.ag.a();
                                                            v217 = OverlayTextMode.Overlay;
                                                            
                                                            block346: {
                                                                if (v216 == v217) ** GOTO lbl1072
                                                                break block346;
                                                                catch (MatchException v218) {
                                                                    throw ZkmStringPool.a("r", (Object)v218, (long)9096457697864089832L, (long)var2_2);
                                                                }
                                                            }
                                                            v219 = this.ag.a();
                                                            v220 = OverlayTextMode.Both;
                                                        
                                                            
                                                            if (v219 != v220) {
                                                                v222 = this.ag.a();
                                                                v223 = OverlayTextMode.Hybrid;
                                                            }
                                                            ** GOTO lbl1072
                                                        
                                                            
                                                            if (v222 != v223) break block326;
lbl1072:
                                                            // 3 sources

                                                            v225 = true;
                                                            break block327;
                                                        
                                                        }
                                                        v225 = false;
                                                    }
                                                    
                                                    v227 = this.ag.a() != OverlayTextMode.Hybrid;
                                                
                                                    var72_53 = v227;
                                                    var73_54 = v225;
                                                    var74_55 = v215;
                                                    var75_56 = v214;
                                                    var76_57 = v213;
                                                    var77_58 = v212;
                                                    var78_59 = v211;
                                                    v229 = new Object[8];
                                                    v229[7] = var72_53;
                                                    v229[6] = var73_54;
                                                    v229[5] = Float.valueOf(var74_55);
                                                    v229[4] = var75_56;
                                                    v229[3] = var76_57;
                                                    v229[2] = var77_58;
                                                    v229[1] = var78_59;
                                                    v229[0] = var20_11;
                                                    ClientComponent75.a(v229);
                                                }
                                                if (!var124_111.isDamageableItem()) break block328;
                                                {
                                                    catch (MatchException v230) {
                                                        throw ZkmStringPool.a("r", (Object)v230, (long)9096457697864089832L, (long)var2_2);
                                                    }
                                                }
                                                v231 = this.ag.a();
                                                v232 = OverlayTextMode.Text;
                                                
                                                block347: {
                                                    if (v231 == v232) break block330;
                                                    break block347;
                                                    catch (MatchException v233) {
                                                        throw ZkmStringPool.a("r", (Object)v233, (long)9096457697864089832L, (long)var2_2);
                                                    }
                                                }
                                                v234 = this.ag.a();
                                                v235 = OverlayTextMode.Both;
                                            
                                                
                                                if (v234 == v235) break block330;
                                                v237 = this.ag.a();
                                                v238 = OverlayTextMode.Hybrid;
                                            
                                                if (v237 != v238) break block328;
                                            }
                                            v240 = new Object[1];
                                            v240[0] = var64_33;
                                            v241 = new Object[2];
                                            v241[1] = var46_24;
                                            v241[0] = 0.75;
                                            ClientAccessor23.a(v240).k(v241);
                                            var127_114 = String.format("%.0f%%", new Object[]{Float.valueOf((float)(var124_111.getMaxDamage() - var124_111.getDamageValue()) * 100.0f / (float)var124_111.getMaxDamage())});
                                            var128_46 = new StringState9(new IntState5(var66_34, var124_111.getBarColor()), 1.0f, var16_9, 1.0f);
                                            v242 = new Object[1];
                                            v242[0] = var64_33;
                                            v243 = new Object[1];
                                            v243[0] = var64_33;
                                            v244 = new Object[2];
                                            v244[1] = var127_114;
                                            v244[0] = var62_32;
                                            v245 = new Object[1];
                                            v245[0] = var64_33;
                                            v246 = new Object[2];
                                            v246[1] = var18_10;
                                            v246[0] = (boolean)this.F.a();
                                            v247 = new Object[6];
                                            v247[5] = (boolean)this.F.a();
                                            v247[4] = var128_46;
                                            v247[3] = var117_104 - ClientAccessor23.a(v245).g(v246);
                                            v247[2] = var119_108 + var125_112 / 2.0 - ClientAccessor23.a(v243).f(v244) * 0.5;
                                            v247[1] = var127_114;
                                            v247[0] = var32_17;
                                            ClientAccessor23.a(v242).i(v247);
                                            v248 = new Object[1];
                                            v248[0] = var64_33;
                                            v249 = new Object[1];
                                            v249[0] = var12_7;
                                            ClientAccessor23.a(v248).n(v249);
                                        }
                                        
                                        if (var110_93) break block331;
                                    
                                        
                                        if (var109_92 <= 0) break block331;
                                        v251 = this.ai.a();
                                    
                                        if (v251) {
                                            v253 = new Object[1];
                                            v253[0] = var64_33;
                                            v254 = new Object[2];
                                            v254[1] = var46_24;
                                            v254[0] = 0.5 * this.aj.a(new Object[0]);
                                            ClientAccessor23.a(v253).k(v254);
                                            v255 = new Object[2];
                                            v255[1] = var124_111;
                                            v255[0] = var8_5;
                                            var127_114 = ItemHelper7.a(v255);
                                            var128_47 = 0.0;
                                            v256 = new Object[1];
                                            v256[0] = var64_33;
                                            v257 = new Object[2];
                                            v257[1] = var18_10;
                                            v257[0] = (boolean)this.F.a();
                                            var130_48 = -((double)var127_114.size() * ClientAccessor23.a(v256).g(v257));
                                            for (Object2IntMap.Entry var133_50 : Object2IntMaps.fastIterable((Object2IntMap)var127_114)) {
                                                v258 = new Object[2];
                                                v258[1] = var68_35;
                                                v258[0] = (Holder)var133_50.getKey();
                                                var134_51 = ItemHelper7.a(v258) + " " + var133_50.getIntValue();
                                                v259 = new Object[1];
                                                v259[0] = var64_33;
                                                v260 = new Object[3];
                                                v260[2] = (boolean)this.F.a();
                                                v260[1] = var134_51;
                                                v260[0] = var34_18;
                                                var135_52 = var119_108 + var125_112 / 2.0 - ClientAccessor23.a(v259).e(v260) / 2.0;
                                                v261 = new Object[1];
                                                v261[0] = var64_33;
                                                v262 = new Object[6];
                                                v262[5] = (boolean)this.F.a();
                                                v262[4] = this.ak.a(new Object[0]);
                                                v262[3] = var117_104 + var130_48 + var128_47 - var121_109;
                                                v262[2] = var135_52;
                                                v262[1] = var134_51;
                                                v262[0] = var32_17;
                                                ClientAccessor23.a(v261).i(v262);
                                                v263 = new Object[1];
                                                v263[0] = var64_33;
                                                v264 = new Object[2];
                                                v264[1] = var18_10;
                                                v264[0] = (boolean)this.F.a();
                                                var128_47 += ClientAccessor23.a(v263).g(v264);
                                                
                                            
                                            }
                                            v266 = new Object[1];
                                            v266[0] = var64_33;
                                            v267 = new Object[1];
                                            v267[0] = var12_7;
                                            ClientAccessor23.a(v266).n(v267);
                                        }
                                    }
                                    var119_108 += this.aT[var123_110];
                                }
                            }
                            ClientComponent104.f(new Object[]{var83_41});
                        }
                        v268 = new Object[4];
                        v268[3] = var80_38;
                        v268[2] = var48_25;
                        v268[1] = var83_41;
                        v268[0] = var1_1;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v268, (long)9043484852994005781L, (long)var2_2);
                        v269 = this;
                        {
                            catch (MatchException v270) {
                                throw ZkmStringPool.a("r", (Object)v270, (long)9096457697864089832L, (long)var2_2);
                            }
                        }
                        
                        if (v269.aQ == null) break block332;
                        v271 = this;
                    
                        
                        if (!v271.az.a().booleanValue()) break block332;
                    
                        for (Player var87_60 : this.aQ) {
                            var88_61 = var87_60.getItem();
                            
                            
                            v274 = var88_61.isEmpty();
                        
                            if (v274) {
                                continue;
                            }
                        
                            
                            v277 = new Object[3];
                            v277[2] = (double)var1_1.e;
                            v277[1] = var87_60;
                            v277[0] = this.aS;
                            EntityHelper12.b(v277);
                            this.aS.add(0.0, (double)var87_60.getBbHeight() / 2.0, 0.0);
                            v278 = new Object[3];
                            v278[2] = var4_3;
                            v278[1] = this.A;
                            v278[0] = this.aS;
                            v279 = ClientComponent104.a(v278);
                        
                            if (!v279) continue;
                            v281 = new Object[2];
                            v281[1] = var1_1.b;
                            v281[0] = this.aS;
                            ClientComponent104.c(v281);
                            v282 = new Object[1];
                            v282[0] = var64_33;
                            v283 = new Object[2];
                            v283[1] = var46_24;
                            v283[0] = (double)this.aA.a(new Object[0]);
                            ClientAccessor23.a(v282).k(v283);
                            var89_62 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var88_61.getHoverName(), (long)9194534982168312494L, (long)var2_2);
                            var90_63 /* !! */  = (boolean[])("x" + var88_61.getCount());
                            var91_64 = (int)this.F.a().booleanValue();
                            v284 = new Object[1];
                            v284[0] = var64_33;
                            v285 = new Object[3];
                            v285[2] = (boolean)var91_64;
                            v285[1] = var89_62 /* !! */ ;
                            v285[0] = var34_18;
                            var92_68 = ClientAccessor23.a(v284).e(v285);
                            v286 = new Object[1];
                            v286[0] = var64_33;
                            v287 = new Object[3];
                            v287[2] = (boolean)var91_64;
                            v287[1] = " ";
                            v287[0] = var34_18;
                            var94_72 = ClientAccessor23.a(v286).e(v287);
                            v288 = new Object[1];
                            v288[0] = var64_33;
                            v289 = new Object[3];
                            v289[2] = (boolean)var91_64;
                            v289[1] = var90_63 /* !! */ ;
                            v289[0] = var34_18;
                            var96_76 = ClientAccessor23.a(v288).e(v289);
                            var98_81 = var92_68 + var94_72 + var96_76;
                            v290 = new Object[1];
                            v290[0] = var64_33;
                            v291 = new Object[2];
                            v291[1] = var18_10;
                            v291[0] = (boolean)var91_64;
                            var100_85 = ClientAccessor23.a(v290).g(v291);
                            var102_88 = -var98_81 / 2.0;
                            v292 = new Object[1];
                            v292[0] = var64_33;
                            v293 = new Object[6];
                            v293[5] = (boolean)var91_64;
                            v293[4] = this.aB.a(new Object[0]);
                            v293[3] = -var100_85;
                            v293[2] = var102_88;
                            v293[1] = var89_62 /* !! */ ;
                            v293[0] = var32_17;
                            ClientAccessor23.a(v292).i(v293);
                            var102_88 += var92_68 + var94_72;
                            v294 = new Object[1];
                            v294[0] = var64_33;
                            v295 = new Object[6];
                            v295[5] = (boolean)var91_64;
                            v295[4] = this.aC.a(new Object[0]);
                            v295[3] = -var100_85;
                            v295[2] = var102_88;
                            v295[1] = var90_63 /* !! */ ;
                            v295[0] = var32_17;
                            ClientAccessor23.a(v294).i(v295);
                            v296 = new Object[1];
                            v296[0] = var64_33;
                            v297 = new Object[1];
                            v297[0] = var12_7;
                            ClientAccessor23.a(v296).n(v297);
                            ClientComponent104.f(new Object[]{var1_1.b});
                        }
                    }
                    if (!var80_38) break block333;
                    {
                        catch (MatchException v298) {
                            throw ZkmStringPool.a("r", (Object)v298, (long)9096457697864089832L, (long)var2_2);
                        }
                    }
                    if (this.aq.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) {
                        break block334;
                    }
                    ** GOTO lbl1437
                }
                
                v299 = new Object[1];
                v299[0] = var44_23;
                ModuleHelper4.j.j(v299);
                break block333;
                catch (MatchException v300) {
                    throw ZkmStringPool.a("r", (Object)v300, (long)9096457697864089832L, (long)var2_2);
                }
lbl1437:
                // 1 sources

                v301 = new Object[1];
                v301[0] = var44_23;
                ModuleHelper4.i.j(v301);
            
            }
            Nametags.z = false;
        }
        catch (Throwable var137_115) {
            Nametags.z = false;
            v303 = new Object[1];
            v303[0] = var58_30;
            TextComponent3.b(v303);
            throw var137_115;
        }
        v304 = new Object[1];
        v304[0] = var58_30;
        TextComponent3.b(v304);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        var3_2 = (GuiHelper)var1_1[0];
        var2_3 = (GuiGraphicsExtractor)var1_1[1];
        var4_4 = (Long)var1_1[2];
        var6_5 = (Boolean)var1_1[3];
        v0 = var4_4 = Nametags.bb ^ var4_4;
        var7_6 = v0 ^ 106530327536911L;
        var9_7 = v0 ^ 130740644121644L;
        var11_8 = v0 ^ 78838751035288L;
        var13_9 = v0 ^ 137941738343389L;
        var15_10 = v0 ^ 87681942470576L;
        var17_11 = v0 ^ 87205186364847L;
        var19_12 = v0 ^ 10814871648018L;
        var21_13 = v0 ^ 96716219072484L;
        var23_14 = v0 ^ 68173044284958L;
        var25_15 = v0 ^ 68659783532478L;
        var27_16 = v0 ^ 63350015832732L;
        var29_17 = v0 ^ 20205292458838L;
        var31_18 = v0 ^ 108371359166821L;
        var33_19 = v0 ^ 130290601126363L;
        var35_20 = v0 ^ 56904769971032L;
        var37_21 = v0 ^ 102533356051443L;
        var39_22 = v0 ^ 58071622734494L;
        var48_23 = ZkmStringPool.a("r", (long)3126802647434688312L, (long)var4_4);
        
        v1 = this;
    
        {
            if (v1.aR == null) return;
        }
        
        
        if (!this.aD.a().booleanValue()) {
            return;
        }
    
    
        var49_24 = this.aM.a(new Object[0]).floatValue();
        var50_25 = 16.0f * var49_24;
        var52_26 = 2.0;
        var54_27 = var50_25 + 2.0;
        var56_28 = 3.0;
        var58_29 = 10.0;
        var60_30 = 2.0;
        var62_31 = 3.0;
        var64_32 = 0.75;
        var66_33 = this.F.a();
        var67_34 = this.aR;
        var68_35 = var67_34.length;
        var69_36 = 0;
        while (var69_36 < var68_35) {
            block101: {
                block109: {
                    block107: {
                        block108: {
                            block112: {
                                block111: {
                                    block105: {
                                        block104: {
                                            block103: {
                                                block102: {
                                                    block100: {
                                                        var70_42 = var67_34[var69_36];
                                                        
                                                        v6 = new Object[2];
                                                        v6[1] = var70_42;
                                                        v6[0] = var31_18;
                                                        if (ClientComponent109.a(v6)) break block100;
                                                        break block101;
                                                    
                                                    }
                                                    v8 = new Object[3];
                                                    v8[2] = (double)var3_2.e;
                                                    v8[1] = var70_42;
                                                    v8[0] = this.aS;
                                                    EntityHelper12.b(v8);
                                                    this.aS.add(0.0, (double)var70_42.getEyeHeight(var70_42.getPose()) + this.E.a(new Object[0]), 0.0);
                                                    v9 = new Object[3];
                                                    v9[2] = var7_6;
                                                    v9[1] = this.A;
                                                    v9[0] = this.aS;
                                                    
                                                    if (ClientComponent104.a(v9)) break block102;
                                                    break block101;
                                                
                                                }
                                                
                                                ClientComponent104.i *= this.aL.a(new Object[0]).doubleValue();
                                                v11 = new Object[2];
                                                v11[1] = var2_3;
                                                v11[0] = this.aS;
                                                ClientComponent104.c(v11);
                                                v12 = var70_42 instanceof Villager;
                                            
                                                if (!v12) ** GOTO lbl106
                                                var72_45 = (Villager)var70_42;
                                                var73_46 = var72_45.getVillagerData();
                                                var71_43 = (String)ZkmStringPool.a("\u00fd", (Object)((VillagerProfession)var73_46.profession().value()).name(), (long)3161511271941418728L, (long)var4_4) + " - " + (String)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)("merchant.level." + var73_46.level()), (long)3150129677201643955L, (long)var4_4), (long)3212869954062395173L, (long)var4_4);
                                                
                                                break block103;
lbl106:
                                                // 1 sources

                                                v14 = var70_42;
                                            
                                                var71_43 = ZkmStringPool.a("\u00fd", (Object)v14.getName(), (long)3161511271941418728L, (long)var4_4);
                                            }
                                            v16 = new Object[1];
                                            v16[0] = var33_19;
                                            v17 = new Object[3];
                                            v17[2] = var37_21;
                                            v17[1] = true;
                                            v17[0] = 1.0;
                                            ClientAccessor23.a(v16).j(v17);
                                            v18 = new Object[1];
                                            v18[0] = var33_19;
                                            v19 = new Object[3];
                                            v19[2] = var66_33;
                                            v19[1] = var71_43;
                                            v19[0] = var39_22;
                                            var72_44 = ClientAccessor23.a(v18).e(v19);
                                            v20 = new Object[1];
                                            v20[0] = var33_19;
                                            v21 = new Object[2];
                                            v21[1] = var17_11;
                                            v21[0] = var66_33;
                                            var74_47 = ClientAccessor23.a(v20).g(v21);
                                            v22 = new Object[1];
                                            v22[0] = var33_19;
                                            v23 = new Object[1];
                                            v23[0] = var11_8;
                                            ClientAccessor23.a(v22).n(v23);
                                            var76_48 = ClientComponent109.a(new Object[]{var70_42.getUUID()});
                                            
                                            v24 = var76_48;
                                        
                                            {
                                                var77_49 = v24 == null ? null : var76_48.bJ();
                                            }
                                            
                                            v27 = var77_49;
                                        
                                            {
                                                var78_50 = v27 == null ? 0 : var77_49.size();
                                            }
                                            
                                            v30 = var78_50;
                                        
                                            {
                                                if (v30 <= 5) break block104;
                                            }
                                            v33 = 2;
                                            break block111;
                                        }
                                        
                                        if (var78_50 <= 0) break block105;
                                    
                                        v33 = 1;
                                        break block111;
                                    }
                                    v33 = 0;
                                }
                                var79_51 = v33;
                                
                                v35 = var79_51;
                            
                                {
                                    var80_52 = v35 == 0 ? 0 : (var78_50 + var79_51 - 1) / var79_51;
                                }
                                var81_53 = new String[var78_50];
                                var82_54 = new boolean[Math.max(var79_51, 1)];
                                var83_55 = new double[Math.max(var79_51, 1)];
                                var84_56 = 0.0;
                                var86_57 = 0.0;
                                if (var78_50 <= 0) break block112;
                                v38 = new Object[1];
                                v38[0] = var33_19;
                                v39 = new Object[3];
                                v39[2] = var37_21;
                                v39[1] = true;
                                v39[0] = 0.75;
                                ClientAccessor23.a(v38).j(v39);
                                v40 = new Object[1];
                                v40[0] = var33_19;
                                v41 = new Object[3];
                                v41[2] = var66_33;
                                v41[1] = ">";
                                v41[0] = var39_22;
                                var84_56 = ClientAccessor23.a(v40).e(v41);
                                v42 = new Object[1];
                                v42[0] = var33_19;
                                v43 = new Object[2];
                                v43[1] = var17_11;
                                v43[0] = var66_33;
                                var86_57 = ClientAccessor23.a(v42).g(v43);
                                for (var88_59 = 0; var88_59 < var78_50; ++var88_59) {
                                    block106: {
                                        var89_61 = var88_59 / var80_52;
                                        var90_63 = (MerchantOffer)var77_49.get(var88_59);
                                        
                                        
                                        v44 = var90_63.getCostB().isEmpty();
                                    
                                    
                                        {
                                            if (v44) break block106;
                                        }
                                        var82_54[var89_61] = true;
                                    }
                                    v48 = new Object[2];
                                    v48[1] = var9_7;
                                    v48[0] = var90_63.getResult();
                                    var81_53[var88_59] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)3039882709384151410L, (long)var4_4);
                                    
                                    
                                    if (var81_53[var88_59] == null) continue;
                                
                                    v50 = new Object[1];
                                    v50[0] = var33_19;
                                    v51 = new Object[3];
                                    v51[2] = var66_33;
                                    v51[1] = var81_53[var88_59];
                                    v51[0] = var39_22;
                                    var83_55[var89_61] = Math.max(var83_55[var89_61], ClientAccessor23.a(v50).e(v51));
                                    continue;
                                
                                }
                                v53 = new Object[1];
                                v53[0] = var33_19;
                                v54 = new Object[1];
                                v54[0] = var11_8;
                                ClientAccessor23.a(v53).n(v54);
                            }
                            var88_58 = new double[Math.max(var79_51, 1)];
                            var89_60 = new double[Math.max(var79_51, 1)];
                            var90_62 = 0.0;
                            for (var92_65 = 0; var92_65 < var79_51; ++var92_65) {
                                
                                v55 = var92_65;
                                v56 = var50_25;
                                v57 = var82_54[var92_65] != false ? 2.0 + var50_25 : 0.0;
                            
                                
                                var88_58[v55] = v56 + v57;
                                v59 = var89_60;
                                v60 = var92_65;
                                v61 = var88_58[var92_65] + 3.0 + var84_56 + 3.0 + var50_25;
                                v62 = var83_55[var92_65];
                                v63 = 0.0;
                            
                                {
                                    v66 = v62 > v63 ? 2.0 + var83_55[var92_65] : 0.0;
                                }
                                
                                v59[v60] = v61 + v66;
                                v67 = var90_62;
                                v68 = var89_60[var92_65];
                                v69 = var92_65 > 0 ? 10.0 : 0.0;
                            
                                var90_62 = v67 + (v68 + v69);
                            }
                            var92_64 = Math.max(var72_44, var90_62);
                            
                            v71 = var74_47;
                            v72 = var80_52 > 0 ? 3.0 + (double)var80_52 * var54_27 - 2.0 : 0.0;
                        
                            var94_66 = v71 + v72;
                            var96_67 = -var94_66;
                            
                            if (!this.al.a().booleanValue()) break block107;
                        
                            var98_68 = (double)this.an.a(new Object[0]).intValue() + (double)this.ao.a(new Object[0]).intValue() * 0.5;
                            
                            FloatState5.c(new Object[0]);
                            FloatState5.a = 0.0f;
                            v75 = new Object[8];
                            v75[7] = this.am.a(new Object[0]);
                            v75[6] = var27_16;
                            v75[5] = (double)this.ao.a(new Object[0]).intValue();
                            v75[4] = 15;
                            v75[3] = var94_66 + var98_68 * 2.0;
                            v75[2] = var92_64 + var98_68 * 2.0;
                            v75[1] = var96_67 - var98_68;
                            v75[0] = -var92_64 / 2.0 - var98_68;
                            FloatState5.n(v75);
                            v76 = new Object[1];
                            v76[0] = var25_15;
                            FloatState5.d(v76);
                            FloatState5.a = 1.0f;
                            v77 = var6_5;
                        
                            {
                                if (!v77) break block107;
                                v82 = new Object[1];
                                v82[0] = var23_14;
                                Nametags.y.u(v82);
                                FloatState5.a = 0.0f;
                                v83 = new Object[1];
                                v83[0] = var29_17;
                                v84 = new Object[9];
                                v84[8] = Float.valueOf(1.0f);
                                v84[7] = ISO88591CryptoHelper3.a.b.a(v83);
                                v84[6] = (double)this.ao.a(new Object[0]).intValue();
                                v84[5] = 15;
                                v84[4] = var94_66 + var98_68 * 2.0;
                                v84[3] = var92_64 + var98_68 * 2.0;
                                v84[2] = var21_13;
                                v84[1] = var96_67 - var98_68;
                                v84[0] = -var92_64 / 2.0 - var98_68;
                                Nametags.y.o(v84);
                            }
                            if (!(this.aq.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) ** GOTO lbl399
                            v85 = new Object[2];
                            v85[1] = Nametags.y;
                            v85[0] = var19_12;
                            ModuleHelper4.j.h(v85);
                            
                            break block108;
lbl399:
                            // 1 sources

                            v86 = new Object[2];
                            v86[1] = Nametags.y;
                            v86[0] = var19_12;
                            ModuleHelper4.i.h(v86);
                        
                        }
                        FloatState5.a = 1.0f;
                    }
                    
                    v88 = new Object[1];
                    v88[0] = var33_19;
                    v89 = new Object[2];
                    v89[1] = var15_10;
                    v89[0] = 1.0;
                    ClientAccessor23.a(v88).k(v89);
                    v90 = new Object[1];
                    v90[0] = var33_19;
                    v91 = new Object[6];
                    v91[5] = var66_33;
                    v91[4] = this.aN.a(new Object[0]);
                    v91[3] = var96_67;
                    v91[2] = -var72_44 / 2.0;
                    v91[1] = var71_43;
                    v91[0] = var35_20;
                    ClientAccessor23.a(v90).i(v91);
                    v92 = new Object[1];
                    v92[0] = var33_19;
                    v93 = new Object[1];
                    v93[0] = var11_8;
                    ClientAccessor23.a(v92).n(v93);
                    v94 = var80_52;
                
                    
                    if (v94 <= 0) break block109;
                    v96 = var96_67 + var74_47 + 3.0;
                
                    var98_68 = v96;
                    var102_70 = var100_69 = -var90_62 / 2.0;
                    for (var104_71 = 0; var104_71 < var79_51; var102_70 += var89_60[var104_71] + 10.0, ++var104_71) {
                        for (var105_72 = 0; var105_72 < var80_52 && (var106_73 = var104_71 * var80_52 + var105_72) < var78_50; ++var105_72) {
                            block110: {
                                var107_74 = (MerchantOffer)var77_49.get(var106_73);
                                var108_75 = var98_68 + (double)var105_72 * var54_27;
                                v98 = new Object[7];
                                v98[6] = true;
                                v98[5] = Float.valueOf(var49_24);
                                v98[4] = var13_9;
                                v98[3] = (int)var108_75;
                                v98[2] = (int)var102_70;
                                v98[1] = var107_74.getCostA();
                                v98[0] = var2_3;
                                ClientComponent75.b(v98);
                                var110_76 = var107_74.getCostB();
                                
                                
                                if (var110_76.isEmpty()) break block110;
                            
                                v100 = new Object[7];
                                v100[6] = true;
                                v100[5] = Float.valueOf(var49_24);
                                v100[4] = var13_9;
                                v100[3] = (int)var108_75;
                                v100[2] = (int)(var102_70 + var50_25 + 2.0);
                                v100[1] = var110_76;
                                v100[0] = var2_3;
                                ClientComponent75.b(v100);
                            
                            }
                            v102 = new Object[7];
                            v102[6] = true;
                            v102[5] = Float.valueOf(var49_24);
                            v102[4] = var13_9;
                            v102[3] = (int)var108_75;
                            v102[2] = (int)(var102_70 + var88_58[var104_71] + 3.0 + var84_56 + 3.0);
                            v102[1] = var107_74.getResult();
                            v102[0] = var2_3;
                            ClientComponent75.b(v102);
                        }
                    }
                    v103 = new Object[1];
                    v103[0] = var33_19;
                    v104 = new Object[2];
                    v104[1] = var15_10;
                    v104[0] = 0.75;
                    ClientAccessor23.a(v103).k(v104);
                    var102_70 = var100_69;
                    for (var104_71 = 0; var104_71 < var79_51; var102_70 += var89_60[var104_71] + 10.0, ++var104_71) {
                        for (var105_72 = 0; var105_72 < var80_52 && (var106_73 = var104_71 * var80_52 + var105_72) < var78_50; ++var105_72) {
                            var107_74 = (MerchantOffer)var77_49.get(var106_73);
                            var108_75 = var98_68 + (double)var105_72 * var54_27 + (var50_25 - var86_57) / 2.0;
                            
                            v105 = new Object[1];
                            v105[0] = var33_19;
                            v106 = ClientAccessor23.a(v105);
                            v107 = ">";
                            v108 = var102_70 + var88_58[var104_71] + 3.0;
                            v109 = var108_75;
                            v110 = var107_74.isOutOfStock() != false ? ISO88591CryptoHelper3.f : ISO88591CryptoHelper3.d;
                        
                            var41_37 = var66_33;
                            var42_38 = v110;
                            var43_39 = v109;
                            var45_40 = v108;
                            var47_41 = v107;
                            
                            v112 = new Object[6];
                            v112[5] = var41_37;
                            v112[4] = var42_38;
                            v112[3] = var43_39;
                            v112[2] = var45_40;
                            v112[1] = var47_41;
                            v112[0] = var35_20;
                            v106.i(v112);
                        
                            {
                                if (var81_53[var106_73] == null) continue;
                            }
                            v115 = new Object[1];
                            v115[0] = var33_19;
                            v116 = new Object[6];
                            v116[5] = var66_33;
                            v116[4] = this.aO.a(new Object[0]);
                            v116[3] = var108_75;
                            v116[2] = var102_70 + var88_58[var104_71] + 3.0 + var84_56 + 3.0 + var50_25 + 2.0;
                            v116[1] = var81_53[var106_73];
                            v116[0] = var35_20;
                            ClientAccessor23.a(v115).i(v116);
                        }
                    }
                    v117 = new Object[1];
                    v117[0] = var33_19;
                    v118 = new Object[1];
                    v118[0] = var11_8;
                    ClientAccessor23.a(v117).n(v118);
                }
                ClientComponent104.f(new Object[]{var2_3});
            }
            ++var69_36;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        boolean bl;
        ItemStack itemStack = (ItemStack)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x3DF707A5FB58L;
        CallSite callSite = ZkmStringPool.a("r", (long)136439953822670264L, (long)l);
        
        if (itemStack.getItem() != Items.ENCHANTED_BOOK) {
            return null;
        }
    
        StringBuilder stringBuilder = new StringBuilder();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = itemStack;
        objectArray2[0] = l2;
        for (Object2IntMap.Entry entry : Object2IntMaps.fastIterable((Object2IntMap)ItemHelper7.a(objectArray2))) {
            block24: {
                int n;
                block23: {
                    boolean bl2;
                    
                    
                    bl2 = stringBuilder.isEmpty();
                
                
                    {
                        if (bl2) break block23;
                    }
                    stringBuilder.append(", ");
                }
                
                stringBuilder.append(StringUtil.stripColor((String)((Object)ZkmStringPool.a("\u00fd", (Object)((Enchantment)((Holder)entry.getKey()).value()).description(), (long)99053743628813416L, (long)l))));
                n = entry.getIntValue();
            
                
                if (n != 1) break block24;
            
                {
                    if (((Enchantment)((Holder)entry.getKey()).value()).getMaxLevel() == 1) continue;
                }
            }
            stringBuilder.append(' ').append(entry.getIntValue());
        }
        
        bl = stringBuilder.isEmpty();
    
        
        if (bl) {
            return null;
        }
    
        String string = stringBuilder.toString();
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        block39: {
            block40: {
                block38: {
                    block37: {
                        block36: {
                            var1_1 = (String)var0[0];
                            var6_2 = (Vec3)var0[1];
                            var3_3 = (StringState9)var0[2];
                            var2_4 = (Boolean)var0[3];
                            var7_5 = (Long)var0[4];
                            var4_6 = ((Float)var0[5]).floatValue();
                            var5_7 = (GameType)var0[6];
                            var9_8 = (GuiGraphicsExtractor)var0[7];
                            v0 = var7_5 = Nametags.bb ^ var7_5;
                            var10_9 = v0 ^ 129051046897903L;
                            var12_10 = v0 ^ 90196932932216L;
                            var14_11 = v0 ^ 98971155624528L;
                            var16_12 = v0 ^ 99971902580815L;
                            var18_13 = v0 ^ 31243858049778L;
                            var20_14 = v0 ^ 72889629667844L;
                            var22_15 = v0 ^ 48087687771134L;
                            var24_16 = v0 ^ 48166273266270L;
                            var26_17 = v0 ^ 48521800253308L;
                            var28_18 = v0 ^ 8645347499702L;
                            var30_19 = v0 ^ 109689897821243L;
                            var32_20 = v0 ^ 42321047711416L;
                            var34_21 = v0 ^ 36749181689726L;
                            v1 = ZkmStringPool.a("r", (long)7215177165784641466L, (long)var7_5);
                            v2 = new Object[2];
                            v2[1] = var6_2;
                            v2[0] = Nametags.x.aS;
                            EntityHelper12.a(v2);
                            var36_22 = v1;
                            
                            v3 = Nametags.x.aS;
                        
                            {
                                v6 = new Object[3];
                                v6[2] = var10_9;
                                v6[1] = Nametags.x.A;
                                v6[0] = v3;
                                if (ClientComponent104.a(v6)) break block36;
                                return;
                            }
                        }
                        v7 = new Object[2];
                        v7[1] = var9_8;
                        v7[0] = Nametags.x.aS;
                        ClientComponent104.c(v7);
                        v8 = new Object[1];
                        v8[0] = var30_19;
                        v9 = new Object[2];
                        v9[1] = var14_11;
                        v9[0] = (double)Nametags.x.G.a(new Object[0]);
                        ClientAccessor23.a(v8).k(v9);
                        var37_23 = var1_1;
                        
                        if (var5_7 == null) break block37;
                    
                        
                        
                        if (var5_7 == GameType.SURVIVAL) break block37;
                    
                        v12 = var5_7;
                    
                        var37_23 = "[" + (String)ZkmStringPool.a("\u00fd", (Object)v12.getShortDisplayName(), (long)7367858740167205640L, (long)var7_5) + "] " + var1_1;
                    }
                    
                    v14 = var2_4;
                
                    {
                        if (!v14) break block38;
                        cfr_temp_0 = var4_6 - 0.0f;
                        v18 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    }
                    
                    if (v18 < 0) break block38;
                    v19 = new Object[2];
                    v19[1] = 1;
                    v19[0] = Float.valueOf(var4_6);
                    v20 = LongState15.a(v19);
                
                    var38_24 = v20;
                    var39_26 = Float.toString(var38_24).replace(".0", "");
                    var37_23 = (String)var37_23 + " " + var39_26 + " HP";
                }
                v22 = new Object[1];
                v22[0] = var30_19;
                var38_25 = ClientAccessor23.a(v22);
                v23 = new Object[3];
                v23[2] = false;
                v23[1] = var37_23;
                v23[0] = var34_21;
                var39_27 = var38_25.e(v23);
                v24 = new Object[2];
                v24[1] = var16_12;
                v24[0] = false;
                var41_28 = var38_25.g(v24);
                
                if (!Nametags.x.al.a().booleanValue()) break block39;
            
                var43_29 = Nametags.x.an.a(new Object[0]).intValue();
                var45_30 = var39_27 + var43_29 * 2.0;
                var47_31 = var41_28 + var43_29 * 2.0;
                
                FloatState5.c(new Object[0]);
                FloatState5.a = 0.0f;
                v26 = new Object[8];
                v26[7] = Nametags.x.am.a(new Object[0]);
                v26[6] = var26_17;
                v26[5] = (double)Nametags.x.ao.a(new Object[0]).intValue();
                v26[4] = 15;
                v26[3] = var47_31;
                v26[2] = var45_30;
                v26[1] = -var47_31 / 2.0;
                v26[0] = -var45_30 / 2.0;
                FloatState5.n(v26);
                v27 = new Object[1];
                v27[0] = var24_16;
                FloatState5.d(v27);
                FloatState5.a = 1.0f;
            
                {
                    if (!Nametags.x.ap.a().booleanValue()) break block39;
                    v32 = new Object[1];
                    v32[0] = var22_15;
                    Nametags.y.u(v32);
                    FloatState5.a = 0.0f;
                    v33 = new Object[1];
                    v33[0] = var28_18;
                    v34 = new Object[9];
                    v34[8] = Float.valueOf(1.0f);
                    v34[7] = ISO88591CryptoHelper3.a.b.a(v33);
                    v34[6] = (double)Nametags.x.ao.a(new Object[0]).intValue();
                    v34[5] = 15;
                    v34[4] = var47_31;
                    v34[3] = var45_30;
                    v34[2] = var20_14;
                    v34[1] = -var47_31 / 2.0;
                    v34[0] = -var45_30 / 2.0;
                    Nametags.y.o(v34);
                }
                if (!(Nametags.x.aq.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) ** GOTO lbl200
                v35 = new Object[2];
                v35[1] = Nametags.y;
                v35[0] = var18_13;
                ModuleHelper4.j.h(v35);
                
                break block40;
lbl200:
                // 1 sources

                v36 = new Object[2];
                v36[1] = Nametags.y;
                v36[0] = var18_13;
                ModuleHelper4.i.h(v36);
            
            }
            FloatState5.a = 1.0f;
        }
        v38 = new Object[6];
        v38[5] = (boolean)Nametags.x.F.a();
        v38[4] = var3_3;
        v38[3] = -var41_28 / 2.0;
        v38[2] = -var39_27 / 2.0;
        v38[1] = var37_23;
        v38[0] = var32_20;
        var38_25.i(v38);
        v39 = new Object[1];
        v39[0] = var30_19;
        v40 = new Object[1];
        v40[0] = var12_10;
        ClientAccessor23.a(v39).n(v40);
        ClientComponent104.f(new Object[]{var9_8});
    }

    public static boolean b(Object[] objectArray) {
        return Nametags.x.ap.a();
    }

    public static int a(Object[] objectArray) {
        return Nametags.x.ar.a(new Object[0]);
    }

    public static LowMediumMode a(Object[] objectArray) {
        return (LowMediumMode)Nametags.x.as.a();
    }

    public static float a(Object[] objectArray) {
        return Nametags.x.at.a(new Object[0]).floatValue();
    }

    public static StringState9 a(Object[] objectArray) {
        return Nametags.x.aq.a(new Object[0]);
    }

    public static int b(Object[] objectArray) {
        return Nametags.x.au.a(new Object[0]);
    }

    public static float b(Object[] objectArray) {
        return Nametags.x.av.a(new Object[0]).floatValue();
    }

    public static int c(Object[] objectArray) {
        return Nametags.x.aw.a(new Object[0]);
    }

    public static KeepAddMode a(Object[] objectArray) {
        return (KeepAddMode)Nametags.x.ax.a();
    }

    public static float c(Object[] objectArray) {
        return Nametags.x.ay.a(new Object[0]).floatValue();
    }

    static {
        bb = 123088704087724L;
        fb = new HashMap(13);
        x = new Nametags();
        y = new FloatState5(RgbaHsbaMode.RGBA);
        z = false;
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

