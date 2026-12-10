/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;

public class Baritone
extends Module {
    public static final Baritone x;
    private final ValueSetting4 y;
    private final ToggleOption z;
    private final SliderOption A;
    private final ValueSetting2 B;
    private final SliderOption C;
    private final ValueSetting2 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ValueSetting2 M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final ToggleOption W;
    private final ToggleOption X;
    private final ValueSetting2 Y;
    private final ToggleOption Z;
    private final ToggleOption aa;
    private final ToggleOption ab;
    private final ToggleOption ac;
    private final ValueSetting2 ad;
    private final ValueSetting2 ae;
    private final ValueSetting2 af;
    private final ToggleOption ag;
    private final ToggleOption ah;
    private final ValueSetting2 ai;
    private final ToggleOption aj;
    private final ToggleOption ak;
    private final ToggleOption al;
    private final ValueSetting2 am;
    private final ToggleOption an;
    private final SliderOption ao;
    private final ValueSetting9 ap;
    private final ValueSetting2 aq;
    private final ValueSetting2 ar;
    private final ToggleOption as;
    private final ValueSetting2 at;
    private final ToggleOption au;
    private final SliderOption av;
    private final ToggleOption aw;
    private final ToggleOption ax;
    private final ToggleOption ay;
    private final ToggleOption az;
    private final ToggleOption aA;
    private final ToggleOption aB;
    private final ValueSetting2 aC;
    private final ValueSetting2 aD;
    private final ValueSetting2 aE;
    private final ValueSetting2 aF;
    private final ValueSetting2 aG;
    private final ValueSetting2 aH;
    private final SliderOption aI;
    private final ValueSetting9 aJ;
    private final SliderOption aK;
    private final ToggleOption aL;
    private final ToggleOption aM;
    private final ValueSetting4 aN;
    private final ToggleOption aO;
    private final ToggleOption aP;
    private final ToggleOption aQ;
    private final ToggleOption aR;
    private final ToggleOption aS;
    private final ToggleOption aT;
    private final ToggleOption aU;
    private final ToggleOption aV;
    private final ToggleOption aW;
    private final ToggleOption aX;
    private final ToggleOption aY;
    private final ToggleOption aZ;
    private final ToggleOption a0;
    private final ToggleOption a1;
    private final ToggleOption a2;
    private final ToggleOption a3;
    private final ToggleOption a4;
    private final ToggleOption a5;
    private final ToggleOption a6;
    private final ToggleOption a7;
    private final ToggleOption a8;
    private final ToggleOption a9;
    private final ToggleOption a_;
    private final ToggleOption ba;
    private final ToggleOption bb;
    private final ToggleOption bc;
    private final ToggleOption bd;
    private final ToggleOption be;
    private final ToggleOption bf;
    private final ToggleOption bg;
    private final ToggleOption bh;
    private final ToggleOption bi;
    private final ToggleOption bj;
    private final ToggleOption bk;
    private final ValueSetting4 bl;
    private final SliderOption bm;
    private final SliderOption bn;
    private final SliderOption bo;
    private final SliderOption bp;
    private final SliderOption bq;
    private final SliderOption br;
    private final SliderOption bs;
    private final SliderOption bt;
    private final SliderOption bu;
    private final ValueSetting9 bv;
    private final ValueSetting2 bw;
    private final ValueSetting2 bx;
    private final ValueSetting2 by;
    private final ValueSetting2 bz;
    private final ValueSetting2 bA;
    private final ValueSetting2 bB;
    private final ValueSetting2 bC;
    private final ToggleOption bD;
    private final ValueSetting2 bE;
    private final ValueSetting2 bF;
    private final ValueSetting2 bG;
    private final ValueSetting2 bH;
    private final ValueSetting2 bI;
    private final ValueSetting2 bJ;
    private final ValueSetting2 bK;
    private final ToggleOption bL;
    private final ValueSetting4 bM;
    private final ToggleOption bN;
    private final ToggleOption bO;
    private final ToggleOption bP;
    private final ToggleOption bQ;
    private final ToggleOption bR;
    private final ToggleOption bS;
    private final ToggleOption bT;
    private final ToggleOption bU;
    private final ToggleOption bV;
    private final ToggleOption bW;
    private final ToggleOption bX;
    private final ToggleOption bY;
    private final ToggleOption bZ;
    private final ValueSetting2 b0;
    private final ValueSetting2 b1;
    private final ValueSetting2 b2;
    private final ValueSetting2 b3;
    private final ValueSetting2 b4;
    private final ValueSetting2 b5;
    private final SliderOption b6;
    private final SliderOption b7;
    private final ValueSetting2 b8;
    private final ValueSetting4 b9;
    private final ToggleOption b_;
    private final ToggleOption ca;
    private final ValueSetting2 cb;
    private final ToggleOption cc;
    private final ToggleOption cd;
    private final ToggleOption ce;
    private final ToggleOption cf;
    private final ToggleOption cg;
    private final ValueSetting2 ch;
    private final ValueSetting2 ci;
    private final ValueSetting2 cj;
    private final ValueSetting2 ck;
    private final ValueSetting2 cl;
    private final ValueSetting2 cm;
    private final ValueSetting2 cn;
    private final ValueSetting4 co;
    private final ToggleOption cp;
    private final ToggleOption cq;
    private final ToggleOption cr;
    private final ToggleOption cs;
    private final ToggleOption ct;
    private final ValueSetting2 cu;
    private final ValueSetting2 cv;
    private final ToggleOption cw;
    private final ToggleOption cx;
    private final ToggleOption cy;
    private final ValueSetting2 cz;
    private final ValueSetting2 cA;
    private final ValueSetting2 cB;
    private final ValueSetting2 cC;
    private final ToggleOption cD;
    private final ToggleOption cE;
    private final ToggleOption cF;
    private final ToggleOption cG;
    private final ValueSetting2 cH;
    private final SliderOption cI;
    private final SliderOption cJ;
    private final ToggleOption cK;
    private final ToggleOption cL;
    private final ToggleOption cM;
    private final ModeOption cN;
    private final ModeOption cO;
    private final ValueSetting2 cP;
    private final ValueSetting4 cQ;
    private final ToggleOption cR;
    private final ValueSetting9 cS;
    private final ToggleOption cT;
    private final ToggleOption cU;
    private final ToggleOption cV;
    private final ToggleOption cW;
    private final ToggleOption cX;
    private final ToggleOption cY;
    private final ToggleOption cZ;
    private final ToggleOption c0;
    private final ToggleOption c1;
    private final ToggleOption c2;
    private final ToggleOption c3;
    private final ToggleOption c4;
    private final ToggleOption c5;
    private final ValueSetting9 c6;
    private final ValueSetting9 c7;
    private final ValueSetting9 c8;
    private final ValueSetting9 c9;
    private final ValueSetting4 c_;
    private final ClientColorBindingImpl da;
    private final ClientColorBindingImpl db;
    private final ClientColorBindingImpl dc;
    private final ClientColorBindingImpl dd;
    private final ClientColorBindingImpl de;
    private final ClientColorBindingImpl df;
    private final ClientColorBindingImpl dg;
    private final ClientColorBindingImpl dh;
    private final ClientColorBindingImpl di;
    private final ClientColorBindingImpl dj;
    private final ClientColorBindingImpl dk;
    private final ClientColorBindingImpl dl;
    private static final long fb;
    private static final Map lb;

    private ClientColorBindingImpl a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Color color = (Color)objectArray[2];
        String string2 = (String)objectArray[3];
        long l2 = (l = fb ^ l) ^ 0x55B91B538957L;
        ClientColorBindingImpl clientColorBindingImpl = new ClientColorBindingImpl(l2, string, new StringState9(string, new IntState5(color.getRed(), color.getGreen(), color.getBlue()), 0.5f, 1.0f), string2, (OptionBase)this.c_);
        clientColorBindingImpl.h(new Object[]{ALLSimpleMode.SIMPLE});
        return clientColorBindingImpl;
    }

    private Baritone() {
        Runnable runnable;
        long l;
        long l2 = l = fb ^ 0x5F0827DE453FL;
        long l3 = l2 ^ 0x62CCD83D6AC3L;
        long l4 = l2 ^ 0x2BABBEB63C0AL;
        long l5 = l2 ^ 0x30F2FC3CF8B7L;
        int n2 = (int)(l5 >>> 32);
        int n3 = (int)(l5 << 32 >>> 48);
        int n4 = (int)(l5 << 48 >>> 48);
        long l6 = l2 ^ 0x1238D53424FCL;
        long l7 = l2 ^ 0x12B281DED043L;
        long l8 = l2 ^ 0x7FF9FC285597L;
        long l9 = l2 ^ 0x507DF707FFECL;
        long l10 = l2 ^ 0x7B4F2FF9FEE1L;
        int n5 = (int)(l10 >>> 32);
        int n6 = (int)(l10 << 32 >>> 48);
        int n7 = (int)(l10 << 48 >>> 48);
        super("Baritone", "Configure Baritone from your GUI", HudGraphMode.Client, l9);
        this.y = new ValueSetting4("General", "Miscellaneous settings");
        this.z = new ToggleOption("Avoidance", false, l6, "Mob avoidance", (OptionBase)this.y);
        this.A = new SliderOption("SpawnerAvoidCoeff", 2.0, 0.0, 5.0, 0.1, "Spawner avoidance coefficient", l7, this.y);
        this.B = new ValueSetting2(n5, (short)n6, "SpawnerAvoidRad", 16, (char)n7, 0, 32, 1, "Spawner avoidance radius", this.y);
        this.C = new SliderOption("MobAvoidCoeff", 1.5, 0.0, 5.0, 0.1, "Mob avoidance coefficient", l7, this.y);
        this.D = new ValueSetting2(n5, (short)n6, "MobAvoidRad", 8, (char)n7, 0, 32, 1, "Mob avoidance radius", this.y);
        this.E = new ToggleOption("Backfill", false, l6, "Backfill", (OptionBase)this.y);
        this.F = new ToggleOption("ToastLog", false, l6, "Log as toast", (OptionBase)this.y);
        this.G = new ToggleOption("ChatDebug", false, l6, "Chat debug", (OptionBase)this.y);
        this.H = new ToggleOption("ChatControl", true, l6, "Chat control", (OptionBase)this.y);
        this.I = new ToggleOption("ChatControlAnyway", false, l6, "Chat control anyway", (OptionBase)this.y);
        this.J = new ToggleOption("FreeLook", true, l6, "Free look", (OptionBase)this.y);
        this.K = new ToggleOption("BlockFreeLook", false, l6, "Block free look", (OptionBase)this.y);
        this.L = new ToggleOption("SmoothLook", false, l6, "Smooth look", (OptionBase)this.y);
        this.M = new ValueSetting2(n5, (short)n6, "SmoothLookTicks", 5, (char)n7, 1, 20, 1, "Smooth look ticks", this.y);
        this.N = new ToggleOption("KeepLookDir", true, l6, "Remain with existing look direction", (OptionBase)this.y);
        this.O = new ToggleOption("AntiCheatCompat", true, l6, "Anti cheat compatibility", (OptionBase)this.y);
        this.P = new ToggleOption("PathCachedOnly", false, l6, "Path through cached only", (OptionBase)this.y);
        this.Q = new ToggleOption("SprintWater", true, l6, "Sprint in water", (OptionBase)this.y);
        this.R = new ToggleOption("PrefixControl", true, l6, "Prefix control", (OptionBase)this.y);
        this.S = new ToggleOption("ShortPrefix", false, l6, "Short baritone prefix", (OptionBase)this.y);
        this.T = new ToggleOption("MsgTag", false, l6, "Use message tag", (OptionBase)this.y);
        this.U = new ToggleOption("EchoCommands", true, l6, "Echo commands", (OptionBase)this.y);
        this.V = new ToggleOption("CensorCoords", false, l6, "Censor coordinates", (OptionBase)this.y);
        this.W = new ToggleOption("CensorCommands", false, l6, "Censor ran commands", (OptionBase)this.y);
        this.X = new ToggleOption("ItemSaver", false, l6, "Item saver", (OptionBase)this.y);
        this.Y = new ValueSetting2(n5, (short)n6, "SaveThreshold", 10, (char)n7, 0, 64, 1, "Item saver threshold", this.y);
        this.Z = new ToggleOption("PreferSilk", false, l6, "Prefer silk touch", (OptionBase)this.y);
        this.aa = new ToggleOption("WalkBreak", true, l6, "Walk while breaking", (OptionBase)this.y);
        this.ab = new ToggleOption("SplicePath", true, l6, "Splice path", (OptionBase)this.y);
        this.ac = new ToggleOption("ExploreBlocks", true, l6, "Explore for blocks", (OptionBase)this.y);
        this.ad = new ValueSetting2(n5, (short)n6, "ExploreOffset", 0, (char)n7, 0, 100, 1, "World exploring chunk offset", this.y);
        this.ae = new ValueSetting2(n5, (short)n6, "ExploreMinSize", 10, (char)n7, 1, 100, 1, "Explore chunk set minimum size", this.y);
        this.af = new ValueSetting2(n5, (short)n6, "ExploreY", 64, (char)n7, -64, 320, 1, "Explore maintain Y", this.y);
        this.ag = new ToggleOption("ReplantCrops", true, l6, "Replant crops", (OptionBase)this.y);
        this.ah = new ToggleOption("ReplantWart", false, l6, "Replant nether wart", (OptionBase)this.y);
        this.ai = new ValueSetting2(n5, (short)n6, "FarmScanSize", 256, (char)n7, 1, 512, 1, "Farm max scan size", this.y);
        this.aj = new ToggleOption("ExtendCache", false, l6, "Extend cache on threshold", (OptionBase)this.y);
        this.ak = new ToggleOption("DistTrim", true, l6, "Distance trim", (OptionBase)this.y);
        this.al = new ToggleOption("CancelInvalid", true, l6, "Cancel on goal invalidation", (OptionBase)this.y);
        this.am = new ValueSetting2(n5, (short)n6, "AxisHeight", 120, (char)n7, 0, 320, 1, "Axis height", this.y);
        this.an = new ToggleOption("DisconnectArrive", false, l6, "Disconnect on arrival", (OptionBase)this.y);
        this.ao = new SliderOption("FollowDist", 0.0, 0.0, 10.0, 0.1, "Follow offset distance", l7, this.y);
        this.ap = new ValueSetting9("FollowDir", 0.0f, 0.0f, 360.0f, n2, 1.0f, "Follow offset direction", (short)n3, this.y, n4);
        this.aq = new ValueSetting2(n5, (short)n6, "FollowRad", 3, (char)n7, 0, 20, 1, "Follow radius", this.y);
        this.ar = new ValueSetting2(n5, (short)n6, "FollowMaxDist", 0, (char)n7, 0, 1000, 10, "Follow target max distance", this.y);
        this.as = new ToggleOption("DisableCompCheck", false, l6, "Disable completion check", (OptionBase)this.y);
        this.at = new ValueSetting2(n5, (short)n6, "ChunkExpiry", -1, (char)n7, -1, 3600, 1, "Cached chunks expiry (s)", this.y);
        this.au = new ToggleOption("VerboseEx", false, l6, "Verbose command exceptions", (OptionBase)this.y);
        this.av = new SliderOption("YBoxSize", 15.0, 0.0, 50.0, 1.0, "Y level box size", l7, this.y);
        this.aw = new ToggleOption("DesktopNotify", false, l6, "Desktop notifications", (OptionBase)this.y);
        this.ax = new ToggleOption("NotifyPath", true, l6, "Notify on path complete", (OptionBase)this.y);
        this.ay = new ToggleOption("NotifyFarmFail", true, l6, "Notify on farm fail", (OptionBase)this.y);
        this.az = new ToggleOption("NotifyBuild", true, l6, "Notify on build finished", (OptionBase)this.y);
        this.aA = new ToggleOption("NotifyExplore", true, l6, "Notify on explore finished", (OptionBase)this.y);
        this.aB = new ToggleOption("NotifyMineFail", true, l6, "Notify on mine fail", (OptionBase)this.y);
        this.aC = new ValueSetting2(n5, (short)n6, "MaxHistLen", 300, (char)n7, 1, 1000, 10, "Max path history length", this.y);
        this.aD = new ValueSetting2(n5, (short)n6, "HistCutoff", 50, (char)n7, 1, 100, 1, "Path history cutoff amount", this.y);
        this.aE = new ValueSetting2(n5, (short)n6, "ChunkPackerSize", 2000, (char)n7, 100, 10000, 100, "Chunk packer queue max size", this.y);
        this.aF = new ValueSetting2(n5, (short)n6, "RightClickSpeed", 4, (char)n7, 1, 20, 1, "Right click speed", this.y);
        this.aG = new ValueSetting2(n5, (short)n6, "BreakSpeed", 6, (char)n7, 1, 20, 1, "Block break speed", this.y);
        this.aH = new ValueSetting2(n5, (short)n6, "MaxChunkFetch", 50, (char)n7, 1, 200, 1, "Pathing max chunk border fetch", this.y);
        this.aI = new SliderOption("RndLook113", 2.0, 0.0, 10.0, 0.1, "Random looking 1.13", l7, this.y);
        this.aJ = new ValueSetting9("ReachDist", 4.5f, 1.0f, 10.0f, n2, 0.1f, "Block reach distance", (short)n3, this.y, n4);
        this.aK = new SliderOption("RndLook", 0.01, 0.0, 1.0, 0.01, "Random looking", l7, this.y);
        this.aL = new ToggleOption("MinImpReprop", true, l6, "Minimum improvement repropagation", (OptionBase)this.y);
        this.aM = new ToggleOption("CutoffLoadBound", false, l6, "Cutoff at load boundary", (OptionBase)this.y);
        this.aN = new ValueSetting4("Allow", "Permissions and Assumptions");
        this.aO = new ToggleOption("Breaking", true, l6, "Allow breaking blocks", (OptionBase)this.aN);
        this.aP = new ToggleOption("Sprinting", true, l6, "Allow sprinting", (OptionBase)this.aN);
        this.aQ = new ToggleOption("Placing", true, l6, "Allow placing blocks", (OptionBase)this.aN);
        this.aR = new ToggleOption("PlaceInFluidsSource", true, l6, "Allow placing in source fluids", (OptionBase)this.aN);
        this.aS = new ToggleOption("PlaceInFluidsFlow", true, l6, "Allow placing in flowing fluids", (OptionBase)this.aN);
        this.aT = new ToggleOption("Inventory", false, l6, "Allow inventory usage", (OptionBase)this.aN);
        this.aU = new ToggleOption("InvMoveStationary", false, l6, "Only move items when stationary", (OptionBase)this.aN);
        this.aV = new ToggleOption("ExtAutoTool", false, l6, "Assume external auto tool", (OptionBase)this.aN);
        this.aW = new ToggleOption("AutoTool", true, l6, "Use auto tool", (OptionBase)this.aN);
        this.aX = new ToggleOption("StrictLiquid", false, l6, "Strict liquid check", (OptionBase)this.aN);
        this.aY = new ToggleOption("WaterBucketFall", true, l6, "Allow water bucket fall", (OptionBase)this.aN);
        this.aZ = new ToggleOption("WalkOnWater", false, l6, "Assume walk on water (Jesus)", (OptionBase)this.aN);
        this.a0 = new ToggleOption("WalkOnLava", false, l6, "Assume walk on lava (Jesus)", (OptionBase)this.aN);
        this.a1 = new ToggleOption("Step", false, l6, "Assume step", (OptionBase)this.aN);
        this.a2 = new ToggleOption("SafeWalk", false, l6, "Assume safe walk", (OptionBase)this.aN);
        this.a3 = new ToggleOption("JumpAtBuildLimit", false, l6, "Allow jump at build limit", (OptionBase)this.aN);
        this.a4 = new ToggleOption("ParkourAscend", true, l6, "Allow parkour ascend", (OptionBase)this.aN);
        this.a5 = new ToggleOption("DiagonalDescend", false, l6, "Allow diagonal descend", (OptionBase)this.aN);
        this.a6 = new ToggleOption("DiagonalAscend", false, l6, "Allow diagonal ascend", (OptionBase)this.aN);
        this.a7 = new ToggleOption("Downward", true, l6, "Allow downward movement", (OptionBase)this.aN);
        this.a8 = new ToggleOption("Vines", false, l6, "Allow vines", (OptionBase)this.aN);
        this.a9 = new ToggleOption("WalkOnBottomSlab", true, l6, "Allow walk on bottom slab", (OptionBase)this.aN);
        this.a_ = new ToggleOption("Parkour", false, l6, "Allow parkour", (OptionBase)this.aN);
        this.ba = new ToggleOption("ParkourPlace", false, l6, "Allow parkour place", (OptionBase)this.aN);
        this.bb = new ToggleOption("PotionEffects", true, l6, "Consider potion effects", (OptionBase)this.aN);
        this.bc = new ToggleOption("SprintAscends", true, l6, "Sprint ascends", (OptionBase)this.aN);
        this.bd = new ToggleOption("OvershootTraverse", true, l6, "Overshoot traverse", (OptionBase)this.aN);
        this.be = new ToggleOption("PauseFallBlocks", true, l6, "Pause mining for falling blocks", (OptionBase)this.aN);
        this.bf = new ToggleOption("RightClickContainer", true, l6, "Right click container on arrival", (OptionBase)this.aN);
        this.bg = new ToggleOption("EnterPortal", true, l6, "Enter portals", (OptionBase)this.aN);
        this.bh = new ToggleOption("OvershootDiagDesc", true, l6, "Allow overshoot diagonal descend", (OptionBase)this.aN);
        this.bi = new ToggleOption("SimplifyUnloadedY", true, l6, "Simplify unloaded Y coord", (OptionBase)this.aN);
        this.bj = new ToggleOption("RepackBlockChange", true, l6, "Repack on any block change", (OptionBase)this.aN);
        this.bk = new ToggleOption("OnlyExposedOres", false, l6, "Only mine exposed ores", (OptionBase)this.aN);
        this.bl = new ValueSetting4("Pathing", "Pathfinding behavior and costs");
        this.bm = new SliderOption("PlacePenalty", 20.0, 0.0, 100.0, 0.1, "Block placement penalty", l7, this.bl);
        this.bn = new SliderOption("BreakPenalty", 2.0, 0.0, 100.0, 0.1, "Block break additional penalty", l7, this.bl);
        this.bo = new SliderOption("JumpPenalty", 2.0, 0.0, 100.0, 0.1, "Jump penalty", l7, this.bl);
        this.bp = new SliderOption("WalkWaterPenalty", 3.0, 0.0, 100.0, 0.1, "Walk on water penalty", l7, this.bl);
        this.bq = new SliderOption("AvoidBreakMult", 0.1, 0.0, 10.0, 0.1, "Avoid breaking multiplier for avoid blocks", l7, this.bl);
        this.br = new SliderOption("CostHeuristic", 3.563, 0.0, 10.0, 0.01, "Cost heuristic", l7, this.bl);
        this.bs = new SliderOption("BacktrackCoeff", 0.5, 0.0, 5.0, 0.1, "Backtrack cost favoring coefficient", l7, this.bl);
        this.bt = new SliderOption("MaxCostInc", 10.0, 0.0, 100.0, 0.1, "Max cost increase", l7, this.bl);
        this.bu = new SliderOption("CutoffFactor", 0.9, 0.0, 1.0, 0.01, "Path cutoff factor", l7, this.bl);
        this.bv = new ValueSetting9("MapLoadFactor", 0.75f, 0.1f, 1.0f, n2, 0.05f, "Pathing map load factor", (short)n3, this.bl, n4);
        this.bw = new ValueSetting2(n5, (short)n6, "CostVerifLookahead", 5, (char)n7, 1, 20, 1, "Cost verification lookahead", this.bl);
        this.bx = new ValueSetting2(n5, (short)n6, "CutoffMinLen", 30, (char)n7, 1, 100, 1, "Path cutoff minimum length", this.bl);
        this.by = new ValueSetting2(n5, (short)n6, "PlanTickLookahead", 150, (char)n7, 1, 1000, 10, "Planning tick lookahead", this.bl);
        this.bz = new ValueSetting2(n5, (short)n6, "MapDefaultSize", 1024, (char)n7, 128, 65536, 128, "Pathing map default size", this.bl);
        this.bA = new ValueSetting2(n5, (short)n6, "MaxFallNoWater", 3, (char)n7, 1, 10, 1, "Max fall height (no water)", this.bl);
        this.bB = new ValueSetting2(n5, (short)n6, "MaxFallBucket", 20, (char)n7, 1, 100, 1, "Max fall height (bucket)", this.bl);
        this.bC = new ValueSetting2(n5, (short)n6, "MoveTimeout", 100, (char)n7, 10, 1000, 10, "Movement timeout ticks", this.bl);
        this.bD = new ToggleOption("SlowPath", false, l6, "Slow path", (OptionBase)this.bl);
        this.bE = new ValueSetting2(n5, (short)n6, "SlowPathDelay", 100, (char)n7, 0, 1000, 10, "Slow path delay MS", this.bl);
        this.bF = new ValueSetting2(n5, (short)n6, "SlowPathTimeout", 40000, (char)n7, 1000, 100000, 1000, "Slow path timeout MS", this.bl);
        this.bG = new ValueSetting2(n5, (short)n6, "PrimaryTimeout", 500, (char)n7, 100, 5000, 100, "Primary timeout MS", this.bl);
        this.bH = new ValueSetting2(n5, (short)n6, "FailureTimeout", 2000, (char)n7, 500, 10000, 100, "Failure timeout MS", this.bl);
        this.bI = new ValueSetting2(n5, (short)n6, "PlanAheadPrimTimeout", 4000, (char)n7, 500, 10000, 100, "Plan ahead primary timeout MS", this.bl);
        this.bJ = new ValueSetting2(n5, (short)n6, "PlanAheadFailTimeout", 5000, (char)n7, 500, 20000, 100, "Plan ahead failure timeout MS", this.bl);
        this.bK = new ValueSetting2(n5, (short)n6, "InvMoveTicks", 1, (char)n7, 1, 20, 1, "Ticks between inventory moves", this.bl);
        this.bL = new ToggleOption("BlacklistOnFail", true, l6, "Blacklist closest on failure", (OptionBase)this.bl);
        this.bM = new ValueSetting4("Elytra", "Elytra flight configuration");
        this.bN = new ToggleOption("FreeLook", true, l6, "Elytra free look", (OptionBase)this.bM);
        this.bO = new ToggleOption("SmoothLook", false, l6, "Elytra smooth look", (OptionBase)this.bM);
        this.bP = new ToggleOption("ConserveFireworks", false, l6, "Conserve fireworks", (OptionBase)this.bM);
        this.bQ = new ToggleOption("Raytraces", false, l6, "Render raytraces", (OptionBase)this.bM);
        this.bR = new ToggleOption("HitboxRaytraces", false, l6, "Render hitbox raytraces", (OptionBase)this.bM);
        this.bS = new ToggleOption("Simulation", true, l6, "Render simulation", (OptionBase)this.bM);
        this.bT = new ToggleOption("AutoJump", false, l6, "Elytra auto jump", (OptionBase)this.bM);
        this.bU = new ToggleOption("PredictTerrain", false, l6, "Predict terrain", (OptionBase)this.bM);
        this.bV = new ToggleOption("AutoSwap", true, l6, "Auto swap", (OptionBase)this.bM);
        this.bW = new ToggleOption("EmergencyLand", true, l6, "Allow emergency land", (OptionBase)this.bM);
        this.bX = new ToggleOption("LandNetherFort", false, l6, "Allow land on nether fortress", (OptionBase)this.bM);
        this.bY = new ToggleOption("TermsAccepted", false, l6, "Terms accepted", (OptionBase)this.bM);
        this.bZ = new ToggleOption("ChatSpam", false, l6, "Chat spam", (OptionBase)this.bM);
        this.b0 = new ValueSetting2(n5, (short)n6, "SimTicks", 20, (char)n7, 1, 100, 1, "Simulation ticks", this.bM);
        this.b1 = new ValueSetting2(n5, (short)n6, "PitchRange", 25, (char)n7, 1, 90, 1, "Pitch range", this.bM);
        this.b2 = new ValueSetting2(n5, (short)n6, "FireworkDelay", 15, (char)n7, 0, 100, 1, "Firework setback use delay", this.bM);
        this.b3 = new ValueSetting2(n5, (short)n6, "MinDurability", 5, (char)n7, 1, 100, 1, "Minimum durability", this.bM);
        this.b4 = new ValueSetting2(n5, (short)n6, "MinFireworks", 5, (char)n7, 0, 64, 1, "Min fireworks before landing", this.bM);
        this.b5 = new ValueSetting2(n5, (short)n6, "CullDist", 5000, (char)n7, 1000, 20000, 100, "Cache cull distance", this.bM);
        this.b6 = new SliderOption("FireworkSpeed", 1.2, 0.1, 5.0, 0.1, "Firework speed", l7, this.bM);
        this.b7 = new SliderOption("MinAvoidance", 0.2, 0.0, 2.0, 0.1, "Minimum avoidance", l7, this.bM);
        this.b8 = new ValueSetting2(n5, (short)n6, "CullTime", 180, (char)n7, 10, 1000, 10, "Time between cache cull (s)", this.bM);
        this.b9 = new ValueSetting4("Mining", "Mining configuration");
        this.b_ = new ToggleOption("LegitMine", false, l6, "Legit mining mode", (OptionBase)this.b9);
        this.ca = new ToggleOption("LegitDiagonals", false, l6, "Legit mine include diagonals", (OptionBase)this.b9);
        this.cb = new ValueSetting2(n5, (short)n6, "LegitY", -59, (char)n7, -64, 320, 1, "Legit mine Y level", this.b9);
        this.cc = new ToggleOption("ScanDropped", true, l6, "Scan dropped items", (OptionBase)this.b9);
        this.cd = new ToggleOption("InternalAirExc", true, l6, "Internal mining air exception", (OptionBase)this.b9);
        this.ce = new ToggleOption("ForceInternal", true, l6, "Force internal mining", (OptionBase)this.b9);
        this.cf = new ToggleOption("UseSword", true, l6, "Use sword to mine", (OptionBase)this.b9);
        this.cg = new ToggleOption("ExposedDist", false, l6, "Allow only exposed ores distance", (OptionBase)this.b9);
        this.ch = new ValueSetting2(n5, (short)n6, "ExpOresDist", 1, (char)n7, 1, 10, 1, "Allow only exposed ores distance val", this.b9);
        this.ci = new ValueSetting2(n5, (short)n6, "MaxOreLocs", 64, (char)n7, 1, 500, 1, "Max ore locations count", this.b9);
        this.cj = new ValueSetting2(n5, (short)n6, "GoalUpdateInt", 5, (char)n7, 1, 100, 1, "Mine goal update interval", this.b9);
        this.ck = new ValueSetting2(n5, (short)n6, "MaxCachedScan", 10, (char)n7, 1, 100, 1, "Max cached world scan count", this.b9);
        this.cl = new ValueSetting2(n5, (short)n6, "MinY", 0, (char)n7, -64, 320, 1, "Min Y while mining", this.b9);
        this.cm = new ValueSetting2(n5, (short)n6, "MaxY", 2031, (char)n7, -64, 2031, 1, "Max Y while mining", this.b9);
        this.cn = new ValueSetting2(n5, (short)n6, "DropLoiterMS", 250, (char)n7, 0, 5000, 50, "Mine drop loiter duration", this.b9);
        this.co = new ValueSetting4("Building", "Builder configuration");
        this.cp = new ToggleOption("IgnoreExisting", false, l6, "Build ignore existing", (OptionBase)this.co);
        this.cq = new ToggleOption("IgnoreDirection", false, l6, "Build ignore direction", (OptionBase)this.co);
        this.cr = new ToggleOption("AvoidFalling", true, l6, "Avoid updating falling blocks", (OptionBase)this.co);
        this.cs = new ToggleOption("InLayers", false, l6, "Build in layers", (OptionBase)this.co);
        this.ct = new ToggleOption("LayerOrder", false, l6, "Layer order", (OptionBase)this.co);
        this.cu = new ValueSetting2(n5, (short)n6, "LayerHeight", 1, (char)n7, 1, 256, 1, "Layer height", this.co);
        this.cv = new ValueSetting2(n5, (short)n6, "StartLayer", 0, (char)n7, 0, 256, 1, "Start at layer", this.co);
        this.cw = new ToggleOption("SkipFailed", false, l6, "Skip failed layers", (OptionBase)this.co);
        this.cx = new ToggleOption("OnlySelection", false, l6, "Build only selection", (OptionBase)this.co);
        this.cy = new ToggleOption("RepeatSneaky", true, l6, "Build repeat sneaky", (OptionBase)this.co);
        this.cz = new ValueSetting2(n5, (short)n6, "RepeatCount", -1, (char)n7, -1, 100, 1, "Build repeat count", this.co);
        this.cA = new ValueSetting2(n5, (short)n6, "RepeatX", 0, (char)n7, 0, 10, 1, "Repeat X", this.co);
        this.cB = new ValueSetting2(n5, (short)n6, "RepeatY", 0, (char)n7, 0, 10, 1, "Repeat Y", this.co);
        this.cC = new ValueSetting2(n5, (short)n6, "RepeatZ", 0, (char)n7, 0, 10, 1, "Repeat Z", this.co);
        this.cD = new ToggleOption("BreakAbove", false, l6, "Break from above", (OptionBase)this.co);
        this.cE = new ToggleOption("GoalBreakAbove", false, l6, "Goal break from above", (OptionBase)this.co);
        this.cF = new ToggleOption("MapArt", false, l6, "Map art mode", (OptionBase)this.co);
        this.cG = new ToggleOption("OkIfWater", false, l6, "Ok if water", (OptionBase)this.co);
        this.cH = new ValueSetting2(n5, (short)n6, "IncorrectSize", 100, (char)n7, 0, 1000, 1, "Incorrect size", this.co);
        this.cI = new SliderOption("BreakCorrectMult", 10.0, 0.0, 100.0, 0.1, "Break correct block penalty multiplier", l7, this.co);
        this.cJ = new SliderOption("PlaceIncorrectMult", 2.0, 0.0, 100.0, 0.1, "Place incorrect block penalty multiplier", l7, this.co);
        this.cK = new ToggleOption("SchemX", false, l6, "Schematic orientation X", (OptionBase)this.co);
        this.cL = new ToggleOption("SchemY", false, l6, "Schematic orientation Y", (OptionBase)this.co);
        this.cM = new ToggleOption("SchemZ", false, l6, "Schematic orientation Z", (OptionBase)this.co);
        this.cN = new ModeOption("SchemRotation", (Enum)Rotation.NONE, "Schematic rotation", l3, (OptionBase)this.co);
        this.cO = new ModeOption("SchemMirror", (Enum)Mirror.NONE, "Schematic mirror", l3, (OptionBase)this.co);
        this.cP = new ValueSetting2(n5, (short)n6, "ScanRadius", 5, (char)n7, 1, 10, 1, "Builder tick scan radius", this.co);
        this.cQ = new ValueSetting4("Rendering", "Visual settings");
        this.cR = new ToggleOption("CachedChunks", false, l6, "Render cached chunks", (OptionBase)this.cQ);
        this.cS = new ValueSetting9("CachedOpacity", 0.5f, 0.05f, 1.0f, n2, 0.05f, "Cached chunks opacity", (short)n3, this.cQ, n4);
        this.cT = new ToggleOption("Path", true, l6, "Render path", (OptionBase)this.cQ);
        this.cU = new ToggleOption("PathLine", false, l6, "Render path as line", (OptionBase)this.cQ);
        this.cV = new ToggleOption("Goal", true, l6, "Render goal", (OptionBase)this.cQ);
        this.cW = new ToggleOption("GoalAnimated", true, l6, "Render goal animated", (OptionBase)this.cQ);
        this.cX = new ToggleOption("SelectionBoxes", true, l6, "Render selection boxes", (OptionBase)this.cQ);
        this.cY = new ToggleOption("GoalIgnoreDepth", true, l6, "Render goal ignore depth", (OptionBase)this.cQ);
        this.cZ = new ToggleOption("GoalXZBeacon", false, l6, "Render goal XZ beacon", (OptionBase)this.cQ);
        this.c0 = new ToggleOption("SelBoxIgnoreDepth", true, l6, "Render selection boxes ignore depth", (OptionBase)this.cQ);
        this.c1 = new ToggleOption("PathIgnoreDepth", true, l6, "Render path ignore depth", (OptionBase)this.cQ);
        this.c2 = new ToggleOption("FadePath", false, l6, "Fade path", (OptionBase)this.cQ);
        this.c3 = new ToggleOption("Selection", true, l6, "Render selection", (OptionBase)this.cQ);
        this.c4 = new ToggleOption("SelIgnoreDepth", true, l6, "Render selection ignore depth", (OptionBase)this.cQ);
        this.c5 = new ToggleOption("SelCorners", true, l6, "Render selection corners", (OptionBase)this.cQ);
        this.c6 = new ValueSetting9("SelOpacity", 0.5f, 0.0f, 1.0f, n2, 0.05f, "Selection opacity", (short)n3, this.cQ, n4);
        this.c7 = new ValueSetting9("SelWidth", 2.0f, 0.1f, 10.0f, n2, 0.1f, "Selection line width", (short)n3, this.cQ, n4);
        this.c8 = new ValueSetting9("PathWidth", 5.0f, 1.0f, 10.0f, n2, 0.1f, "Path line width", (short)n3, this.cQ, n4);
        this.c9 = new ValueSetting9("GoalWidth", 3.0f, 1.0f, 10.0f, n2, 0.1f, "Goal line width", (short)n3, this.cQ, n4);
        this.c_ = new ValueSetting4("Colors", "Color configuration");
        Object[] objectArray = new Object[4];
        objectArray[3] = "Color for current path";
        objectArray[2] = Color.RED;
        objectArray[1] = l8;
        objectArray[0] = "CurrentPath";
        this.da = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4065486220951847675L, (long)l);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = "Color for next path";
        objectArray2[2] = Color.MAGENTA;
        objectArray2[1] = l8;
        objectArray2[0] = "NextPath";
        this.db = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4065486220951847675L, (long)l);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = "Color for blocks to break";
        objectArray3[2] = Color.RED;
        objectArray3[1] = l8;
        objectArray3[0] = "ToBreak";
        this.dc = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4065486220951847675L, (long)l);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = "Color for blocks to place";
        objectArray4[2] = Color.GREEN;
        objectArray4[1] = l8;
        objectArray4[0] = "ToPlace";
        this.dd = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4065486220951847675L, (long)l);
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = "Color for blocks to walk into";
        objectArray5[2] = Color.MAGENTA;
        objectArray5[1] = l8;
        objectArray5[0] = "ToWalkInto";
        this.de = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)4065486220951847675L, (long)l);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = "Color for best path so far";
        objectArray6[2] = Color.BLUE;
        objectArray6[1] = l8;
        objectArray6[0] = "BestPath";
        this.df = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)4065486220951847675L, (long)l);
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = "Color for most recent considered";
        objectArray7[2] = Color.CYAN;
        objectArray7[1] = l8;
        objectArray7[0] = "RecentConsidered";
        this.dg = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)4065486220951847675L, (long)l);
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = "Color for goal box";
        objectArray8[2] = Color.GREEN;
        objectArray8[1] = l8;
        objectArray8[0] = "GoalBox";
        this.dh = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)4065486220951847675L, (long)l);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = "Color for inverted goal box";
        objectArray9[2] = Color.RED;
        objectArray9[1] = l8;
        objectArray9[0] = "InvGoalBox";
        this.di = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)4065486220951847675L, (long)l);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = "Color for selection";
        objectArray10[2] = Color.CYAN;
        objectArray10[1] = l8;
        objectArray10[0] = "Selection";
        this.dj = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)4065486220951847675L, (long)l);
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = "Color for selection pos 1";
        objectArray11[2] = Color.BLACK;
        objectArray11[1] = l8;
        objectArray11[0] = "SelPos1";
        this.dk = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)4065486220951847675L, (long)l);
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = "Color for selection pos 2";
        objectArray12[2] = Color.ORANGE;
        objectArray12[1] = l8;
        objectArray12[0] = "SelPos2";
        this.dl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)4065486220951847675L, (long)l);
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l4;
        objectArray13[0] = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)4311432420797242114L, (long)l);
        Bootstrap.d.subscribe(this);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4184553766904419252L, (long)l);
        this.z.f(new Object[]{BaritoneBlockHelper::N});
        this.A.f(new Object[]{BaritoneBlockHelper::bY});
        this.B.f(new Object[]{BaritoneBlockHelper::Z});
        this.C.f(new Object[]{BaritoneBlockHelper::bZ});
        this.D.f(new Object[]{BaritoneBlockHelper::aa});
        this.E.f(new Object[]{BaritoneBlockHelper::W});
        this.F.f(new Object[]{BaritoneBlockHelper::X});
        this.G.f(new Object[]{BaritoneBlockHelper::Y});
        this.H.f(new Object[]{BaritoneBlockHelper::Z});
        this.I.f(new Object[]{BaritoneBlockHelper::aa});
        this.J.f(new Object[]{BaritoneBlockHelper::al});
        this.K.f(new Object[]{BaritoneBlockHelper::am});
        this.L.f(new Object[]{BaritoneBlockHelper::ao});
        this.M.f(new Object[]{BaritoneBlockHelper::ax});
        this.N.f(new Object[]{BaritoneBlockHelper::aq});
        this.O.f(new Object[]{BaritoneBlockHelper::ar});
        this.P.f(new Object[]{BaritoneBlockHelper::as});
        this.Q.f(new Object[]{BaritoneBlockHelper::at});
        this.R.f(new Object[]{BaritoneBlockHelper::aw});
        this.S.f(new Object[]{BaritoneBlockHelper::ax});
        this.T.f(new Object[]{BaritoneBlockHelper::ay});
        this.U.f(new Object[]{bl -> {
            long l = fb ^ 0x71C9D83F20E3L;
            long l2 = l ^ 0x10A45D0212E7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.az(objectArray);
        }});
        this.V.f(new Object[]{bl -> {
            long l = fb ^ 0x72B5158CB3ADL;
            long l2 = l ^ 0x4FD79F592FD1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aA(objectArray);
        }});
        this.W.f(new Object[]{bl -> {
            long l = fb ^ 0x6DEC37A53FA8L;
            long l2 = l ^ 0x4635B572E115L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aB(objectArray);
        }});
        this.X.f(new Object[]{bl -> {
            long l = fb ^ 0x33E7E9341E3FL;
            long l2 = l ^ 0x2D1A2936A9A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aC(objectArray);
        }});
        this.Y.f(new Object[]{n -> {
            long l = fb ^ 0x19D58CFD01B4L;
            long l2 = l ^ 0x16215834AE91L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.ay(objectArray);
        }});
        this.Z.f(new Object[]{bl -> {
            long l = fb ^ 0x1D9E319B9E1EL;
            long l2 = l ^ 0x292A3295AF3DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aD(objectArray);
        }});
        this.aa.f(new Object[]{bl -> {
            long l = fb ^ 0x6FD89B49F1FDL;
            long l2 = l ^ 0x6BD05A73ED16L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aE(objectArray);
        }});
        this.ab.f(new Object[]{bl -> {
            long l = fb ^ 0x40E960AFBC65L;
            long l2 = l ^ 0x2D69D3540995L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aF(objectArray);
        }});
        this.ac.f(new Object[]{bl -> {
            long l = fb ^ 0x3E6E2237BA0BL;
            long l2 = l ^ 0x63CDA2C372C6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aH(objectArray);
        }});
        this.ad.f(new Object[]{n -> {
            long l = fb ^ 0x5D9549587A26L;
            long l2 = l ^ 0x13D1081F4698L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.by(objectArray);
        }});
        this.ae.f(new Object[]{n -> {
            long l = fb ^ 0x4AE4DB439E7L;
            long l2 = l ^ 0x7B7ABDF470C9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bz(objectArray);
        }});
        this.af.f(new Object[]{n -> {
            long l = fb ^ 0x63F7F72419BFL;
            long l2 = l ^ 0x5EA62820F7AEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bA(objectArray);
        }});
        this.ag.f(new Object[]{bl -> {
            long l = fb ^ 0x4896EC8A1410L;
            long l2 = l ^ 0x5BF60A300193L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aI(objectArray);
        }});
        this.ah.f(new Object[]{bl -> {
            long l = fb ^ 0x3ABF31603DB8L;
            long l2 = l ^ 0x27DB3796EC79L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aJ(objectArray);
        }});
        this.ai.f(new Object[]{n -> {
            long l = fb ^ 0x572A8730F072L;
            long l2 = l ^ 0x3D5D6DF0F408L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bB(objectArray);
        }});
        this.aj.f(new Object[]{bl -> {
            long l = fb ^ 0x11D7E24AB7EFL;
            long l2 = l ^ 0x5C523852982L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aK(objectArray);
        }});
        this.ak.f(new Object[]{bl -> {
            long l = fb ^ 0x78F314ADC975L;
            long l2 = l ^ 0x5A1E107B762AL;
            int n = (int)(l2 >>> 32);
            int n2 = (int)(l2 << 32 >>> 48);
            int n3 = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)((short)n3);
            objectArray[2] = (int)((short)n2);
            objectArray[1] = (boolean)bl;
            objectArray[0] = n;
            BaritoneBlockHelper.aX(objectArray);
        }});
        this.al.f(new Object[]{bl -> {
            long l = fb ^ 0xF6DDF977499L;
            long l2 = l ^ 0x3C90B4D77B59L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aY(objectArray);
        }});
        this.am.f(new Object[]{n -> {
            long l = fb ^ 0x3CB72CE453E5L;
            long l2 = l ^ 0xF8497BF5037L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bH(objectArray);
        }});
        this.an.f(new Object[]{bl -> {
            long l = fb ^ 0x65A9AA691873L;
            long l2 = l ^ 0x6D8C1DA8D39L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aZ(objectArray);
        }});
        this.ao.f(new Object[]{d -> {
            long l = fb ^ 0x25B697DD1F97L;
            long l2 = l ^ 0x2186F5EB54BCL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (double)d;
            BaritoneBlockHelper.b4(objectArray);
        }});
        this.ap.f(new Object[]{f -> {
            long l = fb ^ 0x17ED45BB9692L;
            long l2 = l ^ 0x24608D335EB1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l2;
            BaritoneBlockHelper.bZ(objectArray);
        }});
        this.aq.f(new Object[]{n -> {
            long l = fb ^ 0x3682BA50081AL;
            long l2 = l ^ 0xF917F3B8451L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bJ(objectArray);
        }});
        this.ar.f(new Object[]{n -> {
            long l = fb ^ 0x562F647326CCL;
            long l2 = l ^ 0x51C6945DC670L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bK(objectArray);
        }});
        this.as.f(new Object[]{bl -> {
            long l = fb ^ 0x3202E01B50C9L;
            long l2 = l ^ 0x2AA55CCC12A4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a4(objectArray);
        }});
        this.at.f(new Object[]{n -> {
            long l = fb ^ 0x45B9BE31E9EBL;
            long l2 = l ^ 0x4893E8922CCDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.cl(objectArray);
        }});
        this.au.f(new Object[]{bl -> {
            long l = fb ^ 0x313EA1F5E7A4L;
            long l2 = l ^ 0xD164EC389ABL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a5(objectArray);
        }});
        this.av.f(new Object[]{d -> {
            long l = fb ^ 0x7DFCD0466E7DL;
            long l2 = l ^ 0x6AC62F96CA6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.b5(objectArray);
        }});
        this.aw.f(new Object[]{bl -> {
            long l = fb ^ 0x5B3C4EA8E8DFL;
            long l2 = l ^ 0x4B8BA8BF15F7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a_(objectArray);
        }});
        this.ax.f(new Object[]{bl -> {
            long l = fb ^ 0x49EC623B8623L;
            long l2 = l ^ 0x435386514D8CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.ba(objectArray);
        }});
        this.ay.f(new Object[]{bl -> {
            long l = fb ^ 0x528669CFE5B4L;
            long l2 = l ^ 0x3C9B2AFECD4CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bb(objectArray);
        }});
        this.az.f(new Object[]{bl -> {
            long l = fb ^ 0x6FD26950B456L;
            long l2 = l ^ 0x616423DB2C1AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bc(objectArray);
        }});
        this.aA.f(new Object[]{bl -> {
            long l = fb ^ 0x31D89BA7548EL;
            long l2 = l ^ 0x2D4EADCA455L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bd(objectArray);
        }});
        this.aB.f(new Object[]{bl -> {
            long l = fb ^ 0x7C68E23D6585L;
            long l2 = l ^ 0x2F884332E867L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.be(objectArray);
        }});
        this.aC.f(new Object[]{n -> {
            long l = fb ^ 0x69BDDB78B1L;
            long l2 = l ^ 0x49D31B222389L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bq(objectArray);
        }});
        this.aD.f(new Object[]{n -> {
            long l = fb ^ 0x391D536920A2L;
            long l2 = l ^ 0x1565106BFE92L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.br(objectArray);
        }});
        this.aE.f(new Object[]{n -> {
            long l = fb ^ 0x631D86106E87L;
            long l2 = l ^ 0x585721136200L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.aw(objectArray);
        }});
        this.aF.f(new Object[]{n -> {
            long l = fb ^ 0x73589667974DL;
            long l2 = l ^ 0x18EDA5D633F5L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.W(objectArray);
        }});
        this.aG.f(new Object[]{n -> {
            long l = fb ^ 0x63600A83E7ACL;
            long l2 = l ^ 0x4263D611C2CAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.X(objectArray);
        }});
        this.aH.f(new Object[]{n -> {
            long l = fb ^ 0x257C3B28567AL;
            long l2 = l ^ 0x7AD8A5158EE2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.Y(objectArray);
        }});
        this.aI.f(new Object[]{d -> {
            long l = fb ^ 0x524906681783L;
            long l2 = l ^ 0x5E19345ED321L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.bT(objectArray);
        }});
        this.aJ.f(new Object[]{f -> {
            long l = fb ^ 0x7F39D5B64B4CL;
            long l2 = l ^ 0x6BF711F0A1C3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(f.floatValue());
            BaritoneBlockHelper.bU(objectArray);
        }});
        this.aK.f(new Object[]{d -> {
            long l = fb ^ 0x51D1BEEA9214L;
            long l2 = l ^ 0x2EE9DC2D8EBAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (double)d;
            BaritoneBlockHelper.bV(objectArray);
        }});
        this.aL.f(new Object[]{bl -> {
            long l = fb ^ 0x5E415D90B4D3L;
            long l2 = l ^ 0x101D9D2552A1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.Q(objectArray);
        }});
        this.aM.f(new Object[]{bl -> {
            long l = fb ^ 0x4BBE8B596BDEL;
            long l2 = l ^ 0xB2C8BBD5DA4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.R(objectArray);
        }});
        this.aO.f(new Object[]{bl -> {
            long l = fb ^ 0x38C4994B9603L;
            long l2 = l ^ 0x3FDEFB191F9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.k(objectArray);
        }});
        this.aP.f(new Object[]{bl -> {
            long l = fb ^ 0x37C46FADC7BAL;
            long l2 = l ^ 0x642D3ADC3DDBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.l(objectArray);
        }});
        this.aQ.f(new Object[]{bl -> {
            long l = fb ^ 0xF42C76C4A79L;
            long l2 = l ^ 0x4E6441DCF4B9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.m(objectArray);
        }});
        this.aR.f(new Object[]{bl -> {
            long l = fb ^ 0xE0E8975B1AFL;
            long l2 = l ^ 0x12C7D858B8B0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.n(objectArray);
        }});
        this.aS.f(new Object[]{bl -> {
            long l = fb ^ 0x52B1B668982EL;
            long l2 = l ^ 0x1B2A42672721L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.o(objectArray);
        }});
        this.aT.f(new Object[]{bl -> {
            long l = fb ^ 0x29E87B28FF4CL;
            long l2 = l ^ 0x78F2BE141504L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.p(objectArray);
        }});
        this.aU.f(new Object[]{bl -> {
            long l = fb ^ 0x2CE166E192D8L;
            long l2 = l ^ 0x31E349C98892L;
            int n = (int)(l2 >>> 32);
            int n2 = (int)(l2 << 32 >>> 32);
            Object[] objectArray = new Object[3];
            objectArray[2] = (boolean)bl;
            objectArray[1] = n2;
            objectArray[0] = n;
            BaritoneBlockHelper.q(objectArray);
        }});
        this.aV.f(new Object[]{bl -> {
            long l = fb ^ 0x3E890B535EF9L;
            long l2 = l ^ 0x7A65B46AD7C4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.r(objectArray);
        }});
        this.aW.f(new Object[]{bl -> {
            long l = fb ^ 0x107C5E0DF4C6L;
            long l2 = l ^ 0x77511B8A74E9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.s(objectArray);
        }});
        this.aX.f(new Object[]{bl -> {
            long l = fb ^ 0x15B1AF325AE7L;
            long l2 = l ^ 0x394D95B073C8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.t(objectArray);
        }});
        this.aY.f(new Object[]{bl -> {
            long l = fb ^ 0x8D551AC6A21L;
            long l2 = l ^ 0x12F06EF21B1FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.u(objectArray);
        }});
        this.aZ.f(new Object[]{bl -> {
            long l = fb ^ 0xB3712044964L;
            long l2 = l ^ 0x51F436EEF9EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.i(objectArray);
        }});
        this.a0.f(new Object[]{bl -> {
            long l = fb ^ 0x5B500622DD62L;
            long l2 = l ^ 0x28671ECA4598L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.j(objectArray);
        }});
        this.a1.f(new Object[]{bl -> {
            long l = fb ^ 0x391DA99A6BE2L;
            long l2 = l ^ 0x7F0F087651BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.v(objectArray);
        }});
        this.a2.f(new Object[]{bl -> {
            long l = fb ^ 0x413564D4A11FL;
            long l2 = l ^ 0x2D150A4FDE8DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.w(objectArray);
        }});
        this.a3.f(new Object[]{bl -> {
            long l = fb ^ 0x209CA33B3526L;
            long l2 = l ^ 0x19A6F2398EB9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.x(objectArray);
        }});
        this.a4.f(new Object[]{bl -> {
            long l = fb ^ 0x4BDCB1276AE6L;
            long l2 = l ^ 0x634F7E0D99B3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.y(objectArray);
        }});
        this.a5.f(new Object[]{bl -> {
            long l = fb ^ 0x42CF13B6DC9CL;
            long l2 = l ^ 0x2C00F471DF1CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.z(objectArray);
        }});
        this.a6.f(new Object[]{bl -> {
            long l = fb ^ 0x613B4E915B33L;
            long l2 = l ^ 0x53DC51C99C8DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.A(objectArray);
        }});
        this.a7.f(new Object[]{bl -> {
            long l = fb ^ 0x10E9C6B71BEBL;
            long l2 = l ^ 0x379D7965782FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.B(objectArray);
        }});
        this.a8.f(new Object[]{bl -> {
            long l = fb ^ 0x65493B309443L;
            long l2 = l ^ 0x509CB637F9CEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.F(objectArray);
        }});
        this.a9.f(new Object[]{bl -> {
            long l = fb ^ 0x65DF3C06400EL;
            long l2 = l ^ 0x8E506E5EC9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.G(objectArray);
        }});
        this.a_.f(new Object[]{bl -> {
            long l = fb ^ 0x71D2D248AD1FL;
            long l2 = l ^ 0x5A515AC34F60L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.H(objectArray);
        }});
        this.ba.f(new Object[]{bl -> {
            long l = fb ^ 0x15582E5D5B19L;
            long l2 = l ^ 0x5B6B553AF6C4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.I(objectArray);
        }});
        this.bb.f(new Object[]{bl -> {
            long l = fb ^ 0xE42CEE043E3L;
            long l2 = l ^ 0xDAA40277D55L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.J(objectArray);
        }});
        this.bc.f(new Object[]{bl -> {
            long l = fb ^ 0x6881DA962789L;
            long l2 = l ^ 0x6BA8DB1F99EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.K(objectArray);
        }});
        this.bd.f(new Object[]{bl -> {
            long l = fb ^ 0x1C532D824A61L;
            long l2 = l ^ 0x7432A59A287BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.L(objectArray);
        }});
        this.be.f(new Object[]{bl -> {
            long l = fb ^ 0x1ABD0B4209CFL;
            long l2 = l ^ 0x771D270C0E1DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.M(objectArray);
        }});
        this.bf.f(new Object[]{bl -> {
            long l = fb ^ 0x21F92E5B90ECL;
            long l2 = l ^ 0x5000AD232963L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.O(objectArray);
        }});
        this.bg.f(new Object[]{bl -> {
            long l = fb ^ 0x7D40B3D43BF8L;
            long l2 = l ^ 0x25C87B482ABL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.P(objectArray);
        }});
        this.bh.f(new Object[]{bl -> {
            long l = fb ^ 0x25845D8E783AL;
            long l2 = l ^ 0x49E4593A41AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.S(objectArray);
        }});
        this.bi.f(new Object[]{bl -> {
            long l = fb ^ 0x452525F2267AL;
            long l2 = l ^ 0x21331AC80939L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.T(objectArray);
        }});
        this.bj.f(new Object[]{bl -> {
            long l = fb ^ 0x1058A1C24F38L;
            long l2 = l ^ 0x2755E4946352L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.U(objectArray);
        }});
        this.bk.f(new Object[]{bl -> {
            long l = fb ^ 0x72071B58D927L;
            long l2 = l ^ 0x76B438DCF252L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aG(objectArray);
        }});
        this.bm.f(new Object[]{d -> {
            long l = fb ^ 0x4AC02D532C53L;
            long l2 = l ^ 0x357D2A6AB496L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.Z(objectArray);
        }});
        this.bn.f(new Object[]{d -> {
            long l = fb ^ 0x5430F9CC6D62L;
            long l2 = l ^ 0x16346A5B96C5L;
            long l3 = l2 >>> 32;
            int n = (int)(l2 << 32 >>> 32);
            Object[] objectArray = new Object[3];
            objectArray[2] = n;
            objectArray[1] = (double)d;
            objectArray[0] = l3;
            BaritoneBlockHelper.aa(objectArray);
        }});
        this.bo.f(new Object[]{d -> {
            long l = fb ^ 0x691CDD9FF523L;
            long l2 = l ^ 0x5D14F57041A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (double)d;
            BaritoneBlockHelper.ax(objectArray);
        }});
        this.bp.f(new Object[]{d -> {
            long l = fb ^ 0x24D50EEB300CL;
            long l2 = l ^ 0x7D8605016EF3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.bR(objectArray);
        }});
        this.bq.f(new Object[]{d -> {
            long l = fb ^ 0x7378CB1AE014L;
            long l2 = l ^ 0x47D0020E47B6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.bS(objectArray);
        }});
        this.br.f(new Object[]{d -> {
            long l = fb ^ 0x4571DB1C8382L;
            long l2 = l ^ 0x411B4402581DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.bW(objectArray);
        }});
        this.bs.f(new Object[]{d -> {
            long l = fb ^ 0x61647335AE45L;
            long l2 = l ^ 0x4E8CDB207ECCL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (double)d;
            BaritoneBlockHelper.bX(objectArray);
        }});
        this.bt.f(new Object[]{d -> {
            long l = fb ^ 0x29222E17F66EL;
            long l2 = l ^ 0x30CA26A7186AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (double)d;
            BaritoneBlockHelper.b0(objectArray);
        }});
        this.bu.f(new Object[]{d -> {
            long l = fb ^ 0x2E94CD07C93BL;
            long l2 = l ^ 0x599FF21589FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.b1(objectArray);
        }});
        this.bv.f(new Object[]{f -> {
            long l = fb ^ 0xA9DF4243412L;
            long l2 = l ^ 0x4C14C557464CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l2;
            BaritoneBlockHelper.bY(objectArray);
        }});
        this.bw.f(new Object[]{n -> {
            long l = fb ^ 0x5706D423878CL;
            long l2 = l ^ 0x355857F67E0AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.al(objectArray);
        }});
        this.bx.f(new Object[]{n -> {
            long l = fb ^ 0x7BF9F6B4C60AL;
            long l2 = l ^ 0x34C98C546B1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.am(objectArray);
        }});
        this.by.f(new Object[]{n -> {
            long l = fb ^ 0xA1017C3CC09L;
            long l2 = l ^ 0x2DF679E2C821L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.ao(objectArray);
        }});
        this.bz.f(new Object[]{n -> {
            long l = fb ^ 0x45E77B19E4B4L;
            long l2 = l ^ 0x4750568188EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.aq(objectArray);
        }});
        this.bA.f(new Object[]{n -> {
            long l = fb ^ 0x7A76A48ADCFL;
            long l2 = l ^ 0x74AEAA709C8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.ar(objectArray);
        }});
        this.bB.f(new Object[]{n -> {
            long l = fb ^ 0x660A0D9ECAADL;
            long l2 = l ^ 0x7D97EA3F67EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.as(objectArray);
        }});
        this.bC.f(new Object[]{n -> {
            long l = fb ^ 0x7B0EBB510C7CL;
            long l2 = l ^ 0x2DBAAF9B2846L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.at(objectArray);
        }});
        this.bD.f(new Object[]{bl -> {
            long l = fb ^ 0x279FC10E34A9L;
            long l2 = l ^ 0x1394E5524423L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.V(objectArray);
        }});
        this.bE.f(new Object[]{n -> {
            long l = fb ^ 0x386816260C52L;
            long l2 = l ^ 0x1E97DE46D17AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.ci(objectArray);
        }});
        this.bF.f(new Object[]{n -> {
            long l = fb ^ 0x2C411D266845L;
            long l2 = l ^ 0x4A191167C93FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.cj(objectArray);
        }});
        this.bG.f(new Object[]{n -> {
            long l = fb ^ 0x2859242E7F8L;
            long l2 = l ^ 0x2EB9B29DE420L;
            long l3 = l2 >>> 16;
            int n2 = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (long)n.intValue();
            objectArray[1] = (int)((short)n2);
            objectArray[0] = l3;
            BaritoneBlockHelper.ce(objectArray);
        }});
        this.bH.f(new Object[]{n -> {
            long l = fb ^ 0x2454661D4155L;
            long l2 = l ^ 0x1623D071273AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.cf(objectArray);
        }});
        this.bI.f(new Object[]{n -> {
            long l = fb ^ 0x3559936FB2E0L;
            long l2 = l ^ 0x2B75C81FD037L;
            long l3 = l2 >>> 16;
            int n2 = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (long)n.intValue();
            objectArray[1] = (int)((char)n2);
            objectArray[0] = l3;
            BaritoneBlockHelper.cg(objectArray);
        }});
        this.bJ.f(new Object[]{n -> {
            long l = fb ^ 0x2C7A97E9EE6EL;
            long l2 = l ^ 0x2F292A9D5C04L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.ch(objectArray);
        }});
        this.bK.f(new Object[]{n -> {
            long l = fb ^ 0xE4F15BAB2E9L;
            long l2 = l ^ 0x30821FAC24D0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.N(objectArray);
        }});
        this.bL.f(new Object[]{bl -> {
            long l = fb ^ 0x38C25E2D42EL;
            long l2 = l ^ 0x64CC09FE80CEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.au(objectArray);
        }});
        this.bN.f(new Object[]{bl -> {
            long l = fb ^ 0x2F168C2F52B5L;
            long l2 = l ^ 0x46773192B529L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.an(objectArray);
        }});
        this.bO.f(new Object[]{bl -> {
            long l = fb ^ 0x5F7E3485F124L;
            long l2 = l ^ 0x45726CC7630BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.ap(objectArray);
        }});
        this.bP.f(new Object[]{bl -> {
            long l = fb ^ 0x14B62EC8840FL;
            long l2 = l ^ 0x44B35BC3D127L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bf(objectArray);
        }});
        this.bQ.f(new Object[]{bl -> {
            long l = fb ^ 0x342C0DB12E6BL;
            long l2 = l ^ 0x18E071793AAEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bg(objectArray);
        }});
        this.bR.f(new Object[]{bl -> {
            long l = fb ^ 0x4F4F1206A99EL;
            long l2 = l ^ 0x7FEF6AE85D79L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bh(objectArray);
        }});
        this.bS.f(new Object[]{bl -> {
            long l = fb ^ 0x7C8F52EAAA01L;
            long l2 = l ^ 0x6585147E8AF2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bi(objectArray);
        }});
        this.bT.f(new Object[]{bl -> {
            long l = fb ^ 0x146116EAE4D0L;
            long l2 = l ^ 0x24CDD3B868A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bj(objectArray);
        }});
        this.bU.f(new Object[]{bl -> {
            long l = fb ^ 0xD01D09BF131L;
            long l2 = l ^ 0x24B9B7106F13L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bk(objectArray);
        }});
        this.bV.f(new Object[]{bl -> {
            long l = fb ^ 0x1B2D38EC7F98L;
            long l2 = l ^ 0x5BA54155C6BAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.bl(objectArray);
        }});
        this.bW.f(new Object[]{bl -> {
            long l = fb ^ 0x1CED1147994EL;
            long l2 = l ^ 0x74B29BC76E88L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bm(objectArray);
        }});
        this.bX.f(new Object[]{bl -> {
            long l = fb ^ 0x7FA7626138B2L;
            long l2 = l ^ 0x1508B2675ECFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bn(objectArray);
        }});
        this.bY.f(new Object[]{bl -> {
            long l = fb ^ 0x2DFEA8B8E44DL;
            long l2 = l ^ 0x607E621D5CDEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bo(objectArray);
        }});
        this.bZ.f(new Object[]{bl -> {
            long l = fb ^ 0x29A24316CFB3L;
            long l2 = l ^ 0x1AB868A204EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.bp(objectArray);
        }});
        this.b0.f(new Object[]{n -> {
            long l = fb ^ 0x4051EC4520E6L;
            long l2 = l ^ 0xB213F4B1607L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bL(objectArray);
        }});
        this.b1.f(new Object[]{n -> {
            long l = fb ^ 0x399706E3AA20L;
            long l2 = l ^ 0x534505212CD2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bM(objectArray);
        }});
        this.b2.f(new Object[]{n -> {
            long l = fb ^ 0x30FC6393EEEAL;
            long l2 = l ^ 0x4FF9742F0568L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bN(objectArray);
        }});
        this.b3.f(new Object[]{n -> {
            long l = fb ^ 0x2F13ED7D2784L;
            long l2 = l ^ 0x3EDB55C75251L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bO(objectArray);
        }});
        this.b4.f(new Object[]{n -> {
            long l = fb ^ 0x437BAD60D1E6L;
            long l2 = l ^ 0x635D0572C6DAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bP(objectArray);
        }});
        this.b5.f(new Object[]{n -> {
            long l = fb ^ 0x141460064404L;
            long l2 = l ^ 0x4120E707390FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bQ(objectArray);
        }});
        this.b6.f(new Object[]{d -> {
            long l = fb ^ 0x4D16C996DB39L;
            long l2 = l ^ 0x548E12E23333L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.ca(objectArray);
        }});
        this.b7.f(new Object[]{d -> {
            long l = fb ^ 0x937D508AEC3L;
            long l2 = l ^ 0x557F26063C1EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.cb(objectArray);
        }});
        this.b8.f(new Object[]{n -> {
            long l = fb ^ 0x7C21CBBE4859L;
            long l2 = l ^ 0x9095790E311L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.cn(objectArray);
        }});
        this.b_.f(new Object[]{bl -> {
            long l = fb ^ 0x2B82953AD351L;
            long l2 = l ^ 0x7D8232035AACL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.a0(objectArray);
        }});
        this.ca.f(new Object[]{bl -> {
            long l = fb ^ 0x4B26273873B0L;
            long l2 = l ^ 0x6CA6C6ABCD46L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.a1(objectArray);
        }});
        this.cb.f(new Object[]{n -> {
            long l = fb ^ 0xD1E01EC4D5BL;
            long l2 = l ^ 0x464377F3D5E6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bI(objectArray);
        }});
        this.cc.f(new Object[]{bl -> {
            long l = fb ^ 0x1C47E52EC70EL;
            long l2 = l ^ 0x4765F79BF2F8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.h(objectArray);
        }});
        this.cd.f(new Object[]{bl -> {
            long l = fb ^ 0xC49B1AF0B39L;
            long l2 = l ^ 0x1C149E1AD350L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.a3(objectArray);
        }});
        this.ce.f(new Object[]{bl -> {
            long l = fb ^ 0x25A0EC81456EL;
            long l2 = l ^ 0x7034ADE926F9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a2(objectArray);
        }});
        this.cf.f(new Object[]{bl -> {
            long l = fb ^ 0x555D120395A8L;
            long l2 = l ^ 0x330D57C64CA4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.a9(objectArray);
        }});
        this.cg.f(new Object[]{bl -> {
            long l = fb ^ 0xF142C941370L;
            long l2 = l ^ 0x150BA517D960L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)this.ch.a(new Object[0]);
            objectArray[0] = l2;
            BaritoneBlockHelper.bx(objectArray);
        }});
        this.ch.f(new Object[]{n -> {
            long l = fb ^ 0x1409FC2ED872L;
            long l2 = l ^ 0xE1675AD1262L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bx(objectArray);
        }});
        this.ci.f(new Object[]{n -> {
            long l = fb ^ 0xF483AB8686EL;
            long l2 = l ^ 0x7720C7F36548L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bu(objectArray);
        }});
        this.cj.f(new Object[]{n -> {
            long l = fb ^ 0x57896E177847L;
            long l2 = l ^ 0x3C0547B744E0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bs(objectArray);
        }});
        this.ck.f(new Object[]{n -> {
            long l = fb ^ 0x646B94450F6AL;
            long l2 = l ^ 0x4C20C1CD324CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bt(objectArray);
        }});
        this.cl.f(new Object[]{n -> {
            long l = fb ^ 0x2DB0492EC454L;
            long l2 = l ^ 0x471338543739L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bv(objectArray);
        }});
        this.cm.f(new Object[]{n -> {
            long l = fb ^ 0x70CC319F0D01L;
            long l2 = l ^ 0x32A88C708603L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bw(objectArray);
        }});
        this.cn.f(new Object[]{n -> {
            long l = fb ^ 0x476CE67D94A3L;
            long l2 = l ^ 0x1F5A47C27B99L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (long)n.intValue();
            BaritoneBlockHelper.ck(objectArray);
        }});
        this.cp.f(new Object[]{bl -> {
            long l = fb ^ 0x1D3AAAD995EFL;
            long l2 = l ^ 0x733421EDA44CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.C(objectArray);
        }});
        this.cq.f(new Object[]{bl -> {
            long l = fb ^ 0x430DE96CB870L;
            long l2 = l ^ 0x38F65071823L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.D(objectArray);
        }});
        this.cr.f(new Object[]{bl -> {
            long l = fb ^ 0x23CC40AFC83AL;
            long l2 = l ^ 0x253D457148D3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.E(objectArray);
        }});
        this.cs.f(new Object[]{bl -> {
            long l = fb ^ 0x390B30C1500CL;
            long l2 = l ^ 0xB6B8FB057ADL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aL(objectArray);
        }});
        this.ct.f(new Object[]{bl -> {
            long l = fb ^ 0x3521C06DEA8EL;
            long l2 = l ^ 0x4D95E01250EEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aM(objectArray);
        }});
        this.cu.f(new Object[]{n -> {
            long l = fb ^ 0x1550FBDC977L;
            long l2 = l ^ 0x1BC64F80067DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bC(objectArray);
        }});
        this.cv.f(new Object[]{n -> {
            long l = fb ^ 0x4C24CCAC3159L;
            long l2 = l ^ 0x600043B04C8BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bD(objectArray);
        }});
        this.cw.f(new Object[]{bl -> {
            long l = fb ^ 0x55BA9A6C1415L;
            long l2 = l ^ 0x4E2FBDA3A340L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aN(objectArray);
        }});
        this.cx.f(new Object[]{bl -> {
            long l = fb ^ 0x2AFDD4D45A84L;
            long l2 = l ^ 0x3541B2624CC2L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aO(objectArray);
        }});
        this.cy.f(new Object[]{bl -> {
            long l = fb ^ 0x1D772B59606CL;
            long l2 = l ^ 0x496B94348545L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aP(objectArray);
        }});
        this.cz.f(new Object[]{n -> {
            long l = fb ^ 0x2E9C3B72CA80L;
            long l2 = l ^ 0x1CD5B65783BEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bE(objectArray);
        }});
        Runnable runnable2 = runnable = () -> {
            long l = fb ^ 0x6D04D4AB5A43L;
            long l2 = l ^ 0x523FD2A7FF83L;
            Object[] objectArray = new Object[4];
            objectArray[3] = (int)this.cC.a(new Object[0]);
            objectArray[2] = l2;
            objectArray[1] = (int)this.cB.a(new Object[0]);
            objectArray[0] = (int)this.cA.a(new Object[0]);
            BaritoneBlockHelper.cA(objectArray);
        };
        this.cA.f(new Object[]{n -> runnable2.run()});
        Runnable runnable3 = runnable;
        this.cB.f(new Object[]{n -> runnable3.run()});
        Runnable runnable4 = runnable;
        this.cC.f(new Object[]{n -> runnable4.run()});
        this.cD.f(new Object[]{bl -> {
            long l = fb ^ 0x2E90795578B2L;
            long l2 = l ^ 0x7BE7F946B027L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aQ(objectArray);
        }});
        this.cE.f(new Object[]{bl -> {
            long l = fb ^ 0x6337AD0E1D7DL;
            long l2 = l ^ 0x6EE3FB483357L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aR(objectArray);
        }});
        this.cF.f(new Object[]{bl -> {
            long l = fb ^ 0x672F69675250L;
            long l2 = l ^ 0x3D5E557DF8ECL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aS(objectArray);
        }});
        this.cG.f(new Object[]{bl -> {
            long l = fb ^ 0x68EBA0485F90L;
            long l2 = l ^ 0x4109A1178FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aT(objectArray);
        }});
        this.cH.f(new Object[]{n -> {
            long l = fb ^ 0x716EF623DF77L;
            long l2 = l ^ 0x97CBD359DEEL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)n;
            BaritoneBlockHelper.bF(objectArray);
        }});
        this.cI.f(new Object[]{d -> {
            long l = fb ^ 0x27A35E91ADF7L;
            long l2 = l ^ 0x629649CC7538L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.b2(objectArray);
        }});
        this.cJ.f(new Object[]{d -> {
            long l = fb ^ 0x1185BCDE0AA9L;
            long l2 = l ^ 0x3F3716D1EB61L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)d;
            objectArray[0] = l2;
            BaritoneBlockHelper.b3(objectArray);
        }});
        this.cK.f(new Object[]{bl -> {
            long l = fb ^ 0x253371A65D82L;
            long l2 = l ^ 0x2243B26886B3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.aU(objectArray);
        }});
        this.cL.f(new Object[]{bl -> {
            long l = fb ^ 0x2A3122F3F2D5L;
            long l2 = l ^ 0x739F90DEEA41L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aV(objectArray);
        }});
        this.cM.f(new Object[]{bl -> {
            long l = fb ^ 0x7AFBA1C0BDFAL;
            long l2 = l ^ 0x1B2B5E49F78BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aW(objectArray);
        }});
        this.cN.f(new Object[]{rotation -> {
            long l = fb ^ 0x2AC839C87B31L;
            long l2 = l ^ 0x59EEF5E73D0AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = rotation;
            objectArray[0] = l2;
            BaritoneBlockHelper.cc(objectArray);
        }});
        this.cO.f(new Object[]{mirror -> {
            long l = fb ^ 0x75655CC0C2F2L;
            long l2 = l ^ 0x3986389CF5A8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = mirror;
            BaritoneBlockHelper.cd(objectArray);
        }});
        this.cP.f(new Object[]{n -> {
            long l = fb ^ 0x3C83020DA993L;
            long l2 = l ^ 0x448107DF8839L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)n;
            objectArray[0] = l2;
            BaritoneBlockHelper.bG(objectArray);
        }});
        this.cR.f(new Object[]{bl -> {
            long l = fb ^ 0x743B6D78C3CAL;
            long l2 = l ^ 0x52D6A36BCD13L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.av(objectArray);
        }});
        this.cS.f(new Object[]{f -> {
            long l = fb ^ 0x1FB174849F2EL;
            long l2 = l ^ 0x7135EAF20D58L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l2;
            BaritoneBlockHelper.b_(objectArray);
        }});
        this.cT.f(new Object[]{bl -> {
            long l = fb ^ 0x1C2231316F0BL;
            long l2 = l ^ 0x4C0CD582ECAL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.ab(objectArray);
        }});
        this.cU.f(new Object[]{bl -> {
            long l = fb ^ 0x42617FAAA91CL;
            long l2 = l ^ 0x69CB9F4EF337L;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.ac(objectArray);
        }});
        this.cV.f(new Object[]{bl -> {
            long l = fb ^ 0x53B91BBA536BL;
            long l2 = l ^ 0x21EE4C5FAC5FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.ad(objectArray);
        }});
        this.cW.f(new Object[]{bl -> {
            long l = fb ^ 0x365282F72C71L;
            long l2 = l ^ 0x83C3C4A0C1FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.ae(objectArray);
        }});
        this.cX.f(new Object[]{bl -> {
            long l = fb ^ 0x7127E2F84F3L;
            long l2 = l ^ 0x4A088A02AAE3L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.af(objectArray);
        }});
        this.cY.f(new Object[]{bl -> {
            long l = fb ^ 0xD1D3DDA9E26L;
            long l2 = l ^ 0x5719EC5661D4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.ag(objectArray);
        }});
        this.cZ.f(new Object[]{bl -> {
            long l = fb ^ 0x60A5E837DAAAL;
            long l2 = l ^ 0x18D160187006L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.ah(objectArray);
        }});
        this.c0.f(new Object[]{bl -> {
            long l = fb ^ 0x6588C0E06FBL;
            long l2 = l ^ 0x10D6B0221620L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.ai(objectArray);
        }});
        this.c1.f(new Object[]{bl -> {
            long l = fb ^ 0x61452DCBCC40L;
            long l2 = l ^ 0x2616DEAA7E98L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.aj(objectArray);
        }});
        this.c2.f(new Object[]{bl -> {
            long l = fb ^ 0x5B6BADB19E6AL;
            long l2 = l ^ 0x4F7BD41B39EFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = (boolean)bl;
            objectArray[0] = l2;
            BaritoneBlockHelper.ak(objectArray);
        }});
        this.c3.f(new Object[]{bl -> {
            long l = fb ^ 0x254303DAF452L;
            long l2 = l ^ 0x6271D94646D7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a6(objectArray);
        }});
        this.c4.f(new Object[]{bl -> {
            long l = fb ^ 0x7396283D861L;
            long l2 = l ^ 0x7FCD72688563L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a7(objectArray);
        }});
        this.c5.f(new Object[]{bl -> {
            long l = fb ^ 0x3D2E84636069L;
            long l2 = l ^ 0x48B6FE5C1F72L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (boolean)bl;
            BaritoneBlockHelper.a8(objectArray);
        }});
        this.c6.f(new Object[]{f -> {
            long l = fb ^ 0x65A2F72FD7C1L;
            long l2 = l ^ 0x7E284C14FE75L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(f.floatValue());
            BaritoneBlockHelper.b6(objectArray);
        }});
        this.c7.f(new Object[]{f -> {
            long l = fb ^ 0x5B244726714BL;
            long l2 = l ^ 0x5E39E2FA9718L;
            long l3 = l2 >>> 16;
            int n = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)((char)n);
            objectArray[1] = l3;
            objectArray[0] = Float.valueOf(f.floatValue());
            BaritoneBlockHelper.b7(objectArray);
        }});
        this.c8.f(new Object[]{f -> {
            long l = fb ^ 0x454179C4ED1FL;
            long l2 = l ^ 0x63D0FDBBC7EBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = Float.valueOf(f.floatValue());
            BaritoneBlockHelper.b8(objectArray);
        }});
        this.c9.f(new Object[]{f -> {
            long l = fb ^ 0x2E8CAE55A1A9L;
            long l2 = l ^ 0x2BF9E227F656L;
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f.floatValue());
            objectArray[0] = l2;
            BaritoneBlockHelper.b9(objectArray);
        }});
        this.da.f(new Object[]{stringState9 -> {
            long l = fb ^ 0xFB7AB0A2768L;
            long l2 = l ^ 0x1E3E4EB2FBA8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.co(objectArray);
        }});
        this.db.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x6AC12C717FC1L;
            long l2 = l ^ 0x19F302A70E81L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cp(objectArray);
        }});
        this.dc.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x250779B2E7B1L;
            long l2 = l ^ 0x6FEE227E2DB7L;
            int n = (int)(l2 >>> 48);
            int n2 = (int)(l2 << 16 >>> 32);
            int n3 = (int)(l2 << 48 >>> 48);
            Object[] objectArray = new Object[4];
            objectArray[3] = n3;
            objectArray[2] = n2;
            objectArray[1] = (int)((char)n);
            objectArray[0] = stringState9;
            BaritoneBlockHelper.cq(objectArray);
        }});
        this.dd.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x78481C71C52BL;
            long l2 = l ^ 0x187D08384405L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cr(objectArray);
        }});
        this.de.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x56DD4A32B44DL;
            long l2 = l ^ 0x72E19C43D932L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cs(objectArray);
        }});
        this.df.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x51BCEBBC1B63L;
            long l2 = l ^ 0x57E9456A36F0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.ct(objectArray);
        }});
        this.dg.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x2F8FC88AAAF3L;
            long l2 = l ^ 0x263C24FFDE6L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cu(objectArray);
        }});
        this.dh.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x442BF829623EL;
            long l2 = l ^ 0x456E63648444L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cv(objectArray);
        }});
        this.di.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x23EBF6B20FA4L;
            long l2 = l ^ 0x32C4A1133A46L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = stringState9;
            BaritoneBlockHelper.cw(objectArray);
        }});
        this.dj.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x746019C7AF6L;
            long l2 = l ^ 0x2843D161CBD1L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = stringState9;
            BaritoneBlockHelper.cx(objectArray);
        }});
        this.dk.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x3E6E676DF70AL;
            long l2 = l ^ 0x517A70498A94L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = stringState9;
            BaritoneBlockHelper.cy(objectArray);
        }});
        this.dl.f(new Object[]{stringState9 -> {
            long l = fb ^ 0x328EA17BEE4AL;
            long l2 = l ^ 0x3000AC1EC711L;
            Object[] objectArray = new Object[2];
            objectArray[1] = stringState9;
            objectArray[0] = l2;
            BaritoneBlockHelper.cz(objectArray);
        }});
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        long l;
        long l2;
        int n;
        int n2;
        int n3;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        block5: {
            long l12;
            long l13 = l12 = fb ^ 0x6F5A459D07F7L;
            l11 = l13 ^ 0x1C686B4B76B7L;
            l10 = l13 ^ 0xF6F51D486D9L;
            l9 = l13 ^ 0x4B6693EC6A88L;
            l8 = l13 ^ 0x6E1FDED0E18DL;
            l7 = l13 ^ 0x7ED3A025DB37L;
            l6 = l13 ^ 0x42B64F5850E2L;
            l5 = l13 ^ 0x6DD448F82EACL;
            l4 = l13 ^ 0x690FEB4B2A64L;
            l3 = l13 ^ 0x405F9560B6D0L;
            long l14 = l13 ^ 0x25B31E51CDF1L;
            n3 = (int)(l14 >>> 48);
            n2 = (int)(l14 << 16 >>> 32);
            n = (int)(l14 << 48 >>> 48);
            l2 = l13 ^ 0x7E75123C3215L;
            l = l13 ^ 0x4E52B97A69L;
            CallSite callSite = ZkmStringPool.a("r", (long)8930466618541495115L, (long)l12);
            
            if (callSite != false) return;
        
            if (BaritoneBlockHelper.a()) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = this.da.a(new Object[0]);
        objectArray[0] = l7;
        BaritoneBlockHelper.co(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.db.a(new Object[0]);
        objectArray2[0] = l11;
        BaritoneBlockHelper.cp(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n;
        objectArray3[2] = n2;
        objectArray3[1] = (int)((char)n3);
        objectArray3[0] = this.dc.a(new Object[0]);
        BaritoneBlockHelper.cq(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.dd.a(new Object[0]);
        objectArray4[0] = l10;
        BaritoneBlockHelper.cr(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = this.de.a(new Object[0]);
        objectArray5[0] = l9;
        BaritoneBlockHelper.cs(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = this.df.a(new Object[0]);
        objectArray6[0] = l4;
        BaritoneBlockHelper.ct(objectArray6);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = this.dg.a(new Object[0]);
        objectArray7[0] = l6;
        BaritoneBlockHelper.cu(objectArray7);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = this.dh.a(new Object[0]);
        objectArray8[0] = l8;
        BaritoneBlockHelper.cv(objectArray8);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l2;
        objectArray9[0] = this.di.a(new Object[0]);
        BaritoneBlockHelper.cw(objectArray9);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l3;
        objectArray10[0] = this.dj.a(new Object[0]);
        BaritoneBlockHelper.cx(objectArray10);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l;
        objectArray11[0] = this.dk.a(new Object[0]);
        BaritoneBlockHelper.cy(objectArray11);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = this.dl.a(new Object[0]);
        objectArray12[0] = l5;
        BaritoneBlockHelper.cz(objectArray12);
    }

    static {
        fb = 132708087003935L;
        lb = new HashMap(13);
        x = new Baritone();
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

