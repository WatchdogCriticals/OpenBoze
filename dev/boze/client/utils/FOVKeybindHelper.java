/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ClientServerMode;
import dev.boze.client.enums.DistanceAngleMode;
import dev.boze.client.enums.ForceMode;
import dev.boze.client.enums.IdleBreakCrystalMode;
import dev.boze.client.enums.IdleSneakingMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent111;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.misc.Swing;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.access.ClientAccessor27;
import dev.boze.client.utils.data.DataRecord20;
import dev.boze.client.utils.data.DataRecord21;
import dev.boze.client.utils.data.DataRecord22;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FOVKeybindHelper
extends ModuleComponent1 {
    private final AutoCrystal a;
    private final ModeOption c;
    private final ModeOption d;
    private final RangeSliderOption e;
    private final ValueSetting2 f;
    private final ModeOption g;
    private final ValueSetting2 h;
    private final ValueSetting4 i;
    private final ModeOption j;
    private final Value0Setting k;
    private final ToggleOption m;
    private final ValueSetting9 n;
    private final RangeSliderOption o;
    private final RangeSliderOption p;
    private final ValueSetting4 q;
    private final ModeOption r;
    private final Value0Setting s;
    private final ToggleOption t;
    private final ValueSetting9 u;
    private final RangeSliderOption v;
    private final RangeSliderOption w;
    private final ModeOption x;
    private final ValueSetting9 y;
    private final ModeOption z;
    private final RangeSliderOption A;
    private final RangeSliderOption B;
    private final ValueSetting2 C;
    private final RangeSliderOption D;
    private final RangeSliderOption E;
    private final RangeSliderOption F;
    private final RangeSliderOption G;
    private final ValueSetting4 H;
    private final ValueSetting9 I;
    private final ValueSetting9 J;
    private final ValueSetting9 K;
    private final ValueSetting9 L;
    private final ValueSetting9 M;
    private final ToggleOption N;
    private final SliderOption O;
    private final ToggleOption P;
    private final TargetComponent1 Q;
    private IdleBreakCrystalMode R;
    private IdleBreakCrystalMode S;
    private boolean T;
    private List U;
    private ClientComponent11 V;
    private EndCrystal W;
    private BlockPos X;
    private BlockHitResult Y;
    private BlockHitResult Z;
    private ClientComponent11 aa;
    private final DoubleState ab;
    private final DoubleState ac;
    private final ClientComponent111 ad;
    private final LongState16 ae;
    private final LongState16 af;
    private final LongState16 ag;
    private final LongState16 ah;
    private final LongState16 ai;
    private final LongState16 aj;
    private long ak;
    private long al;
    private final LongState16 am;
    private final LongState16 an;
    private long ao;
    private long ap;
    private IdleSneakingMode aq;
    private final LongState16 ar;
    private final LongState16 as;
    private boolean at;
    private String au;
    private String av;
    private double aw;
    private boolean ax;
    private boolean ay;
    private static final long cb = 62549561143036L;
    private static final Map gb = new HashMap(13);

    public FOVKeybindHelper(AutoCrystal autoCrystal, byte by, long l) {
        long l2;
        long l3 = l2 = ((long)by << 56 | l << 8 >>> 8) ^ cb;
        long l4 = l3 ^ 0xA6A87459540L;
        int n = (int)(l4 >>> 32);
        long l5 = l4 << 32 >>> 32;
        long l6 = l3 ^ 0x3954B536AC6EL;
        long l7 = l3 ^ 0x71F0313D1CA2L;
        long l8 = l3 ^ 0x58A161CCE7EL;
        long l9 = l3 ^ 0x1E944C8C3E6EL;
        long l10 = l3 ^ 0x470107C1B711L;
        long l11 = l3 ^ 0x4CAA688DAC1AL;
        int n2 = (int)(l11 >>> 32);
        int n3 = (int)(l11 << 32 >>> 48);
        int n4 = (int)(l11 << 48 >>> 48);
        long l12 = l3 ^ 0x6E6041857051L;
        long l13 = l3 ^ 0xA7972EB36EDL;
        long l14 = l3 ^ 0x514AFC681D0FL;
        int n5 = (int)(l14 >>> 48);
        int n6 = (int)(l14 << 16 >>> 48);
        int n7 = (int)(l14 << 32 >>> 32);
        long l15 = l3 ^ 0x6EEA156F84EEL;
        this.c = new ModeOption("Rotate", MouseMode.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse");
        this.d = new ModeOption("AimPoint", DistanceAngleMode.Angle, "Aim point for crystal break and placement");
        this.e = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Crystal aim speed");
        this.f = new ValueSetting2("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n");
        this.g = new ModeOption("Reference", ClientServerMode.Client, "The frame of reference for FOV checks");
        this.h = new ValueSetting2("FOV", 180, 1, 180, 1, "The maximum FOV to attack/place within\nApplies to crystal break, crystal place, and base place\nDoes not affect target selection\n");
        this.i = new ValueSetting4("Break", "Crystal break settings");
        this.j = new ModeOption("Clicking", VanillaDynamicMode.Normal, "Break click mode", l9, (OptionBase)this.i);
        ValueSetting4 valueSetting4 = this.i;
        String string = "Break clicks per second";
        int n8 = 1;
        int n9 = 20;
        int n10 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.k = new Value0Setting(n, string2, l5, nArray, n10, n9, n8, string, (OptionBase)valueSetting4);
        this.m = new ToggleOption("Limit", false, l12, "Limit break clicks strictly", (OptionBase)this.i);
        this.n = new ValueSetting9("Offset", 0.0f, -2.5f, 2.5f, 0.05f, "Break vanilla cooldown offset", () -> {
            boolean bl;
            long l = cb ^ 0x16CBD8DD77E3L;
            
            bl = this.j.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l10, this.i);
        this.o = new RangeSliderOption("ReactionTime", new double[]{1.0, 3.0}, 0.0, l6, 10.0, 0.01, "Reaction time in ticks for break target changes", this.i);
        this.p = new RangeSliderOption("BoxScale", new double[]{0.87, 0.93}, 0.1, l6, 0.95, 0.01, "Crystal/entity hit box scale for aiming", this.i);
        this.q = new ValueSetting4("Place", "Crystal place settings");
        this.r = new ModeOption("Clicking", VanillaDynamicMode.Normal, "Place click mode", l9, (OptionBase)this.q);
        valueSetting4 = this.q;
        string = "Place clicks per second";
        n8 = 1;
        n9 = 20;
        n10 = 1;
        nArray = new int[]{4, 8};
        string2 = "CPS";
        this.s = new Value0Setting(n, string2, l5, nArray, n10, n9, n8, string, (OptionBase)valueSetting4);
        this.t = new ToggleOption("Limit", false, l12, "Limit place clicks strictly", (OptionBase)this.q);
        this.u = new ValueSetting9("Offset", 0.0f, -2.5f, 2.5f, 0.05f, "Place vanilla cooldown offset", () -> {
            boolean bl;
            long l = cb ^ 0x3E43880504E8L;
            
            bl = this.r.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l10, this.q);
        this.v = new RangeSliderOption("ReactionTime", new double[]{1.0, 3.0}, 0.0, l6, 10.0, 0.01, "Reaction time in ticks for place target changes", this.q);
        this.w = new RangeSliderOption("BoxScale", new double[]{0.87, 0.93}, 0.1, l6, 0.95, 0.01, "Block face box scale for crystal placement", this.q);
        this.x = new ModeOption("BasePlace", ForceMode.Off, "Base place obsidian for crystal placement\n - Off: Disabled\n - Auto: When no valid crystal positions\n - Force: Always place at highest damage");
        this.y = new ValueSetting9("DmgThreshold", 1.0f, 0.0f, 10.0f, 0.1f, "Minimum damage improvement over existing positions to justify force base placing", () -> {
            boolean bl;
            long l = cb ^ 0xAEB43E98A09L;
            
            bl = this.x.a() == ForceMode.Force;
        
            return bl;
        }, l10, this.x);
        this.z = new ModeOption(l13, "AimPoint", DistanceAngleMode.Distance, "Base place aim point", () -> {
            boolean bl;
            long l = cb ^ 0x2D9D9FC56733L;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x);
        this.A = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n5, 5.0, 0.1, "Base place aim speed", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x5A2F9B5DC3D3L;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.B = new RangeSliderOption("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n5, 0.95, 0.01, "Base place block box scale", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x3B6D268ED896L;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.C = new ValueSetting2("Resolution", 3, 2, 8, 1, "Base place ray resolution", () -> {
            boolean bl;
            long l = cb ^ 0x5F2F3431483EL;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, l7);
        this.D = new RangeSliderOption("SwapDelay", new double[]{1.5, 3.0}, 0.0, (char)n5, 10.0, 0.1, "Swap delay (ticks)", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x6A76B5191EFBL;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.E = new RangeSliderOption("PlaceDelay", new double[]{1.5, 3.0}, 0.0, (char)n5, 10.0, 0.1, "Place delay (ticks)", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x4BEFF1EABBC1L;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.F = new RangeSliderOption("SneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n5, 10.0, 0.1, "Sneak delay (ticks)", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x683DCF91FB2AL;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.G = new RangeSliderOption("UnsneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n5, 10.0, 0.1, "Unsneak delay (ticks)", (char)n6, () -> {
            boolean bl;
            long l = cb ^ 0x4D38CF1A3ABL;
            
            bl = this.x.a() != ForceMode.Off;
        
            return bl;
        }, this.x, n7);
        this.H = new ValueSetting4("Targeting", "Targeting settings");
        this.I = new ValueSetting9("MinDamage", 6.0f, 0.0f, 20.0f, n2, 0.1f, "Minimum damage for placing crystals", (short)n3, this.H, n4);
        this.J = new ValueSetting9("LethalHP", 4.0f, 0.0f, 20.0f, n2, 0.1f, "Health at which to ignore min damage", (short)n3, this.H, n4);
        this.K = new ValueSetting9("FPMinDmg", 0.1f, 0.0f, 4.0f, n2, 0.1f, "Min damage during face-place", (short)n3, this.H, n4);
        this.L = new ValueSetting9("TargetRange", 8.0f, 4.0f, 16.0f, n2, 0.5f, "Range from which to select targets", (short)n3, this.H, n4);
        this.M = new ValueSetting9("CrystalRange", 6.0f, 1.0f, 16.0f, n2, 0.5f, "Max range from target to place crystals", (short)n3, this.H, n4);
        this.N = new ToggleOption("AntiSuicide", true, l12, "Don't break/place crystals that would kill you", (OptionBase)this.H);
        this.O = new SliderOption("MaxSelfDmg", 12.0, 0.0, 36.0, 0.1, "Maximum self damage allowed", l15, this.H);
        this.P = new ToggleOption("DamageSync", false, l12, "Wait 500ms between attacking crystals", (OptionBase)this.H);
        this.Q = new TargetComponent1();
        this.R = IdleBreakCrystalMode.IDLE;
        this.S = IdleBreakCrystalMode.IDLE;
        this.T = false;
        this.U = new ArrayList();
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.ad = new ClientComponent111();
        this.ae = new LongState16();
        this.af = new LongState16();
        this.ag = new LongState16();
        this.ah = new LongState16();
        this.ai = new LongState16();
        this.aj = new LongState16();
        this.ak = 0L;
        this.al = 0L;
        this.am = new LongState16();
        this.an = new LongState16();
        this.ao = 0L;
        this.ap = 0L;
        this.aq = IdleSneakingMode.IDLE;
        this.ar = new LongState16();
        this.as = new LongState16();
        this.at = true;
        this.au = "";
        this.av = "";
        this.aw = 0.0;
        this.ax = false;
        this.ay = false;
        this.a = autoCrystal;
        this.ab = new DoubleState(this.j, this.k, this.m, this.n, l8);
        this.ac = new DoubleState(this.r, this.s, this.t, this.u, l8);
    }

    @Override
    public NCPGrimMode3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x25441418F37FL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)1394252684496143960L, (long)l) != false) {
            return NCPGrimMode3.Ghost;
        }
    
        return (NCPGrimMode3)this.a.C.a.a();
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x31F645D0406FL;
        long l4 = l2 ^ 0x2331E0D51072L;
        this.at = true;
        this.R = IdleBreakCrystalMode.IDLE;
        this.S = IdleBreakCrystalMode.IDLE;
        this.T = false;
        this.U.clear();
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.aw = 0.0;
        this.ax = false;
        this.ay = false;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3854929810361990525L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        this.ad.b(objectArray3);
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x16114850A26EL;
        long l4 = l2 ^ 0x3E70B2342617L;
        long l5 = l2 ^ 0x4D6ED55F273L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = this.a;
        ClientComponent124.a(objectArray2);
        this.R = IdleBreakCrystalMode.IDLE;
        this.S = IdleBreakCrystalMode.IDLE;
        this.T = false;
        this.U.clear();
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.aw = 0.0;
        this.ax = false;
        this.ay = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2939866983547041444L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2918805503403335810L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        this.ad.b(objectArray4);
    }

    public String a(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        long l2 = (l = cb ^ l) ^ 0x53B631DE8BA4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        float f = this.ad.a(objectArray2);
        
        string = f > 0.0f ? String.format("%.1f", Float.valueOf(f)) : "";
    
        return string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void c(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = cb ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (FOVKeybindHelper.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.c>" + FOVKeybindHelper.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.c>" + string);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String b(Object[] var1_1) {
        block21: {
            block18: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (Item)var1_1[1];
                var3_2 = FOVKeybindHelper.cb ^ var3_2;
                var6_4 = new StringBuilder();
                var5_5 = ZkmStringPool.a("r", (long)-612789556545676233L, (long)var3_2);
                block16: for (var7_6 = 0; var7_6 < 0; ++var7_6) {
                    block19: {
                        
                        if (var5_5 != false) break block18;
                        if (FOVKeybindHelper.l.player.getInventory().getItem(var7_6).getItem() != var2_3) continue;
                        ** GOTO lbl15
                    
                        v6 = var6_4;
                    }
                    v1 = v6.append(var7_6);
                    if (var5_5 == false) continue;
                }
                
                v7 = var6_4;
                v2 = var5_5;
                if (var3_2 < 0L) ** continue;
                if (v2 != false) break block21;
                if (!v7.isEmpty()) break block18;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.b>";
            
            }
            v10 = var6_4;
        }
        v11 = v10.toString();
        return v11;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String c(Object[] objectArray) {
        String string;
        Module module;
        block5: {
            Module module2;
            block6: {
                long l = (Long)objectArray[0];
                l = cb ^ l;
                module2 = ClientComponent124.a(new Object[0]);
                CallSite callSite = ZkmStringPool.a("r", (long)-5930426766027723804L, (long)l);
                
                module = module2;
                if (callSite == false) break block5;
            
                {
                    if (module != null) break block6;
                }
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/g4.c>";
                return string + "/" + ClientComponent124.a(new Object[0]);
            }
            module = module2;
        }
        string = module.c;
        return string + "/" + ClientComponent124.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block112: {
            block109: {
                block118: {
                    block111: {
                        block117: {
                            block110: {
                                block108: {
                                    block105: {
                                        block116: {
                                            block107: {
                                                block115: {
                                                    block106: {
                                                        block100: {
                                                            block114: {
                                                                block104: {
                                                                    block113: {
                                                                        block103: {
                                                                            block102: {
                                                                                block101: {
                                                                                    block99: {
                                                                                        var2_2 = (Long)var1_1[0];
                                                                                        v0 = var2_2 = FOVKeybindHelper.cb ^ var2_2;
                                                                                        var4_3 = v0 ^ 107814531736554L;
                                                                                        var6_4 = v0 ^ 65904785180004L;
                                                                                        var8_5 = v0 ^ 86521425610902L;
                                                                                        var10_6 = v0 ^ 39557677740810L;
                                                                                        var12_7 = v0 ^ 85749068775366L;
                                                                                        var14_8 = v0 ^ 96926124563943L;
                                                                                        var16_9 = v0 ^ 59209361192410L;
                                                                                        var18_10 = v0 ^ 32969231286337L;
                                                                                        var20_11 = v0 ^ 108748462442343L;
                                                                                        var22_12 = v0 ^ 102376314140678L;
                                                                                        var24_13 = v0 ^ 61602972135807L;
                                                                                        var26_14 = v0 ^ 125838162170963L;
                                                                                        var28_15 = v0 ^ 127752534835122L;
                                                                                        var30_16 = v0 ^ 107004477666300L;
                                                                                        v1 = ZkmStringPool.a("r", (long)-2316286758075065972L, (long)var2_2);
                                                                                        v2 = new Object[1];
                                                                                        v2[0] = var26_14;
                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-2489652446652827730L, (long)var2_2);
                                                                                        this.au = "";
                                                                                        var32_17 = v1;
                                                                                        
                                                                                        this.av = "";
                                                                                        v3 = this.U.isEmpty();
                                                                                    
                                                                                        {
                                                                                            if (!v3) break block99;
                                                                                        }
                                                                                        this.av = "no targets in TargetRange";
                                                                                        this.R = IdleBreakCrystalMode.IDLE;
                                                                                        return false;
                                                                                    }
                                                                                    
                                                                                    v6 = GhostRotations.x.O;
                                                                                
                                                                                    {
                                                                                        var33_18 = v6 != null ? GhostRotations.x.O : new ClientComponent11((Entity)FOVKeybindHelper.l.player);
                                                                                    }
                                                                                    v9 = new Object[1];
                                                                                    v9[0] = var14_8;
                                                                                    var34_19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-2328531008887314193L, (long)var2_2);
                                                                                    
                                                                                    v10 = this;
                                                                                    v11 = this;
                                                                                    v12 = var34_19 != null;
                                                                                
                                                                                    
                                                                                    v14 = new Object[2];
                                                                                    v14[1] = v12;
                                                                                    v14[0] = var16_9;
                                                                                    v10.ax = ZkmStringPool.a("\u00fd", (Object)v11, (Object)v14, (long)-2307287889536963923L, (long)var2_2);
                                                                                    v15 = var34_19;
                                                                                
                                                                                    {
                                                                                        if (v15 == null) break block100;
                                                                                    }
                                                                                    this.R = IdleBreakCrystalMode.BREAK_CRYSTAL;
                                                                                    this.W = var34_19;
                                                                                    var35_20 = var34_19.getBoundingBox().inflate((double)var34_19.getPickRadius()).deflate(1.0 - this.p.d(new Object[0]));
                                                                                    
                                                                                    if (this.d.a() != DistanceAngleMode.Angle) break block101;
                                                                                    v18 = new Object[1];
                                                                                    v18[0] = var30_16;
                                                                                    v19 = new Object[4];
                                                                                    v19[3] = (int)this.f.a(new Object[0]);
                                                                                    v19[2] = (double)ZkmStringPool.a("r", (Object)v18, (long)-2337473899778717407L, (long)var2_2);
                                                                                    v19[1] = var35_20;
                                                                                    v19[0] = var6_4;
                                                                                    v20 = ClientComponent95.a.b(v19);
                                                                                    break block102;
                                                                                
                                                                                }
                                                                                v22 = new Object[2];
                                                                                v22[1] = var10_6;
                                                                                v22[0] = var35_20;
                                                                                v20 = ClientComponent99.b(v22);
                                                                            }
                                                                            var36_22 = v20;
                                                                            v23 = new Object[1];
                                                                            v23[0] = var30_16;
                                                                            v24 = new Object[4];
                                                                            v24[3] = false;
                                                                            v24[2] = var18_10;
                                                                            v24[1] = var33_18;
                                                                            v24[0] = (double)ZkmStringPool.a("r", (Object)v23, (long)-2337473899778717407L, (long)var2_2);
                                                                            var37_25 = ClientComponent94.a(v24);
                                                                            
                                                                            v25 = this;
                                                                            v26 = var37_25;
                                                                        
                                                                            {
                                                                                if (!(v26 instanceof EntityHitResult)) break block103;
                                                                            }
                                                                            var38_28 /* !! */  = (EntityHitResult)var37_25;
                                                                            
                                                                            if (!(var38_28 /* !! */ .getEntity() instanceof EndCrystal)) break block103;
                                                                        
                                                                            v30 = true;
                                                                            break block113;
                                                                        }
                                                                        v30 = false;
                                                                    }
                                                                    
                                                                    v25.T = v30;
                                                                    v31 = this;
                                                                
                                                                    {
                                                                        if (!v31.T) break block104;
                                                                    }
                                                                    this.V = var33_18;
                                                                    break block114;
                                                                }
                                                                v34 = new Object[2];
                                                                v34[1] = var36_22;
                                                                v34[0] = FOVKeybindHelper.l.player.getEyePosition();
                                                                var38_28 /* !! */  = VectorHelper.a(v34);
                                                                v35 = new Object[3];
                                                                v35[2] = this.e.a();
                                                                v35[1] = var22_12;
                                                                v35[0] = var38_28 /* !! */ ;
                                                                this.V = var33_18.e(v35);
                                                            }
                                                            v36 = new Object[2];
                                                            v36[1] = this.aw;
                                                            v36[0] = new AABB(var34_19.blockPosition().below());
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)-2475839844633918043L, (long)var2_2);
                                                            this.S = this.R;
                                                            return true;
                                                        }
                                                        v37 = new Object[1];
                                                        v37[0] = var20_11;
                                                        var35_21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-2534039860726314827L, (long)var2_2);
                                                        
                                                        v38 = this;
                                                        v39 = this;
                                                        v40 = var35_21 != null;
                                                    
                                                        
                                                        v42 = new Object[2];
                                                        v42[1] = var24_13;
                                                        v42[0] = v40;
                                                        v38.ay = ZkmStringPool.a("\u00fd", (Object)v39, (Object)v42, (long)-2497443118704873579L, (long)var2_2);
                                                        if (var35_21 == null || var34_19 != null) break block105;
                                                    
                                                        this.R = IdleBreakCrystalMode.PLACE_CRYSTAL;
                                                        this.X = var35_21.a;
                                                        this.Y = var35_21.b;
                                                        v44 = new Object[1];
                                                        v44[0] = var8_5;
                                                        v45 = new Object[4];
                                                        v45[3] = true;
                                                        v45[2] = var33_18;
                                                        v45[1] = var28_15;
                                                        v45[0] = (double)ZkmStringPool.a("r", (Object)v44, (long)-2500083930831016691L, (long)var2_2);
                                                        var36_23 = ClientComponent151.b(v45);
                                                        
                                                        v46 = this;
                                                        v47 = var36_23;
                                                    
                                                        {
                                                            if (v47.getType() == HitResult.Type.MISS) break block106;
                                                        }
                                                        
                                                        v50 = new Object[3];
                                                        v50[2] = var12_7;
                                                        v50[1] = var36_23;
                                                        v50[0] = this.Y;
                                                        if (!ClientComponent36.a(v50)) break block106;
                                                    
                                                        v52 = true;
                                                        break block115;
                                                    }
                                                    v52 = false;
                                                }
                                                
                                                v46.T = v52;
                                                v53 = this;
                                            
                                                {
                                                    if (!v53.T) break block107;
                                                }
                                                this.V = var33_18;
                                                break block116;
                                            }
                                            v56 = new Object[2];
                                            v56[1] = var35_21.b.getLocation();
                                            v56[0] = FOVKeybindHelper.l.player.getEyePosition();
                                            var37_26 = VectorHelper.a(v56);
                                            v57 = new Object[3];
                                            v57[2] = this.e.a();
                                            v57[1] = var22_12;
                                            v57[0] = var37_26;
                                            this.V = var33_18.e(v57);
                                        }
                                        v58 = new Object[2];
                                        v58[1] = var35_21.c;
                                        v58[0] = new AABB(var35_21.a);
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-2475839844633918043L, (long)var2_2);
                                        this.S = this.R;
                                        return true;
                                    }
                                    var36_24 = false;
                                    
                                    v59 = this.x.a();
                                    v60 = ForceMode.Auto;
                                
                                    if (v59 != v60 || var35_21 != null || var34_19 != null) ** GOTO lbl275
                                    var36_24 = true;
                                    
                                    break block108;
lbl275:
                                    // 1 sources

                                    v64 = this.x.a();
                                    v65 = ForceMode.Force;
                                
                                    
                                    if (v64 != v65 || var34_19 != null) break block108;
                                
                                    var36_24 = true;
                                }
                                
                                if (!var36_24) break block109;
                            
                                v69 = new Object[1];
                                v69[0] = var4_3;
                                var37_27 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v69, (long)-2464347433898562124L, (long)var2_2);
                                
                                v70 = var37_27;
                            
                                if (v70 != null && this.x.a() == ForceMode.Force && var35_21 != null) {
                                    v76 = var37_27;
                                    if (v76.c - var35_21.c < (double)this.y.a(new Object[0]).floatValue()) {
                                        var37_27 = null;
                                    }
                                }
                                if (var37_27 == null) break block109;
                                this.R = IdleBreakCrystalMode.BASE_PLACE;
                                this.Z = var37_27.b;
                                v77 = new Object[1];
                                v77[0] = var8_5;
                                v78 = new Object[4];
                                v78[3] = true;
                                v78[2] = var33_18;
                                v78[1] = var28_15;
                                v78[0] = (double)ZkmStringPool.a("r", (Object)v77, (long)-2500083930831016691L, (long)var2_2);
                                var38_29 = ClientComponent151.b(v78);
                                
                                v79 = this;
                                v80 = var38_29;
                            
                                {
                                    if (v80.getType() == HitResult.Type.MISS) break block110;
                                }
                                
                                v83 = new Object[3];
                                v83[2] = var12_7;
                                v83[1] = var38_29;
                                v83[0] = var37_27.b;
                                if (!ClientComponent36.a(v83)) break block110;
                            
                                v85 = true;
                                break block117;
                            }
                            v85 = false;
                        }
                        
                        v79.T = v85;
                        v86 = this;
                    
                        {
                            if (!v86.T) break block111;
                        }
                        this.V = var33_18;
                        break block118;
                    }
                    v89 = new Object[2];
                    v89[1] = var37_27.b.getLocation();
                    v89[0] = FOVKeybindHelper.l.player.getEyePosition();
                    var39_30 = VectorHelper.a(v89);
                    v90 = new Object[3];
                    v90[2] = this.A.a();
                    v90[1] = var22_12;
                    v90[0] = var39_30;
                    this.V = var33_18.e(v90);
                }
                this.aa = this.V;
                v91 = new Object[2];
                v91[1] = var37_27.c;
                v91[0] = new AABB(var37_27.a);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v91, (long)-2475839844633918043L, (long)var2_2);
                this.S = this.R;
                return true;
            }
            
            
            if (!AutoCrystal.z) break block112;
        
        
            {
                v96 = new Object[3];
                v96[0] = this.U.size();
                v96[1] = this.au.isEmpty() != false ? "-" : this.au;
                v96[2] = this.x.a();
                this.av = "targets=%d, no place target (%s), basePlace=%s".formatted(v96);
            }
        }
        this.S = this.R = IdleBreakCrystalMode.IDLE;
        this.T = false;
        return false;
    }

    /*
     * Exception decompiling
     */
    public void d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        block39: {
            block40: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (ModuleState4)var1_1[1];
                v0 = var3_2 = FOVKeybindHelper.cb ^ var3_2;
                var5_4 = v0 ^ 128428383908213L;
                var7_5 = v0 ^ 89959620747208L;
                var9_6 = v0 ^ 110486651871122L;
                var11_7 = v0 ^ 23008278588686L;
                var13_8 = v0 ^ 43443488602530L;
                var15_9 = v0 ^ 40472242999026L;
                var17_10 = v0 ^ 31897029136006L;
                var19_11 = v0 ^ 40190792433498L;
                var21_12 = v0 ^ 9224591704776L;
                var23_13 = ZkmStringPool.a("r", (long)-5841577438309717832L, (long)var3_2);
                
                if (var2_3.a(new Object[0])) {
                    return;
                }
            
                
                if (var3_2 > 0L && FOVKeybindHelper.l.gui.screen() != null) {
                    return;
                }
            
                
                v3 = this;
                if (var3_2 < 0L || var23_13 == false) break block39;
            
                {
                    if (v3.c.a() != MouseMode.Normal) break block40;
                    return;
                }
            }
            v3 = this;
        }
        
        v6 = new Object[1];
        v6[0] = var7_5;
        if (ZkmStringPool.a("\u00fd", (Object)v3, (Object)v6, (long)-6039943595355040331L, (long)var3_2) == false) {
            return;
        }
    
        var24_14 = new ClientComponent11((Entity)FOVKeybindHelper.l.player);
        v8 = new Object[1];
        v8[0] = var9_6;
        var25_15 = this.V.b(v8);
        var26_16 = var25_15.h(new Object[]{var24_14});
        v9 = new Object[2];
        v9[1] = var26_16;
        v9[0] = var11_7;
        var27_17 = ClientComponent11.a(v9);
        var28_18 = var27_17[0];
        var29_19 = var27_17;
        var30_20 = var29_19.length;
        var31_21 = 0;
        while (var31_21 < var30_20) {
            block42: {
                block43: {
                    block44: {
                        block45: {
                            block41: {
                                var32_22 = var29_19[var31_21];
                                v10 = new Object[3];
                                v10[2] = var32_22;
                                v10[1] = var24_14;
                                v10[0] = var19_11;
                                var33_23 = ClientComponent11.l(v10);
                                
                                v11 /* !! */  = var23_13;
                                if (var3_2 <= 0L) break block41;
                                if (v11 /* !! */  == false) return;
                            
                                {
                                    v11 /* !! */  = (CallSite)this.R.ordinal();
                                }
                            }
                            if (var23_13 == false || var3_2 < 0L) break block45;
                            switch (v11 /* !! */ ) {
                                case 1: {
                                    v15 = new Object[1];
                                    v15[0] = var21_12;
                                    v16 = new Object[4];
                                    v16[3] = false;
                                    v16[2] = var5_4;
                                    v16[1] = var33_23;
                                    v16[0] = (double)ZkmStringPool.a("r", (Object)v15, (long)-5855815391412799467L, (long)var3_2);
                                    v11 /* !! */  = (CallSite)(ClientComponent94.a(v16) instanceof EntityHitResult);
                                    break;
                                }
                                case 2: {
                                    v17 = new Object[1];
                                    v17[0] = var13_8;
                                    v18 = new Object[4];
                                    v18[3] = true;
                                    v18[2] = var33_23;
                                    v18[1] = var17_10;
                                    v18[0] = (double)ZkmStringPool.a("r", (Object)v17, (long)-6018634449891763143L, (long)var3_2);
                                    var35_25 = ClientComponent151.b(v18);
                                    
                                    v19 = var35_25;
                                
                                    {
                                        if (v19.getType() != HitResult.Type.MISS) ** GOTO lbl127
                                    }
                                    v11 /* !! */  = (CallSite)false;
                                    break;
lbl127:
                                    // 1 sources

                                    v22 = new Object[3];
                                    v22[2] = var15_9;
                                    v22[1] = var35_25;
                                    v22[0] = this.Y;
                                    v11 /* !! */  = (CallSite)ClientComponent36.a(v22);
                                    break;
                                }
                                case 3: {
                                    v23 = new Object[1];
                                    v23[0] = var13_8;
                                    v24 = new Object[4];
                                    v24[3] = true;
                                    v24[2] = var33_23;
                                    v24[1] = var17_10;
                                    v24[0] = (double)ZkmStringPool.a("r", (Object)v23, (long)-6018634449891763143L, (long)var3_2);
                                    var35_25 = ClientComponent151.b(v24);
                                    
                                    v25 = var35_25;
                                
                                    {
                                        if (v25.getType() != HitResult.Type.MISS) ** GOTO lbl157
                                    }
                                    v11 /* !! */  = (CallSite)false;
                                    break;
lbl157:
                                    // 1 sources

                                    v28 = new Object[3];
                                    v28[2] = var15_9;
                                    v28[1] = var35_25;
                                    v28[0] = this.Z;
                                    v11 /* !! */  = (CallSite)ClientComponent36.a(v28);
                                    break;
                                }
                                default: {
                                    v11 /* !! */  = (CallSite)false;
                                }
                            }
                        }
                        var34_24 = v11 /* !! */ ;
                        
                        v29 = var23_13;
                        if (var3_2 < 0L) break block42;
                        if (v29 == false) break block43;
                        if (var34_24 == false) break block44;
                    
                        var28_18 = var32_22;
                    }
                    ++var31_21;
                }
                v29 = var23_13;
            }
            if (v29 != false) continue;
        }
        var2_3.d += ((Double)var28_18.getFirst()).doubleValue();
        var2_3.e += ((Double)var28_18.getSecond()).doubleValue();
        var2_3.b(new Object[]{true});
        if (var3_2 <= 0L) return;
    }

    /*
     * Exception decompiling
     */
    public void f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        block34: {
            block33: {
                block32: {
                    block31: {
                        block29: {
                            block30: {
                                block27: {
                                    block28: {
                                        var4_2 = (Long)var1_1[0];
                                        var2_3 = (ClientComponent11)var1_1[1];
                                        var3_4 = (ClientComponent8)var1_1[2];
                                        v0 = var4_2 = FOVKeybindHelper.cb ^ var4_2;
                                        var6_5 = v0 ^ 7335977949115L;
                                        var8_6 = v0 ^ 44092561315938L;
                                        var10_7 = v0 ^ 105714858269802L;
                                        var12_8 = v0 ^ 134148453606406L;
                                        var14_9 = ZkmStringPool.a("r", (long)585747395282947702L, (long)var4_2);
                                        
                                        v1 = this;
                                        if (var14_9 == false) break block27;
                                    
                                        {
                                            if (v1.ax) break block28;
                                            return;
                                        }
                                    }
                                    v1 = this;
                                }
                                
                                if (var4_2 <= 0L || var14_9 == false) break block29;
                            
                                {
                                    if (v1.W != null) break block30;
                                    return;
                                }
                            }
                            v1 = this;
                        }
                        
                        v6 = v1.P.a();
                        if (var14_9 == false) break block31;
                    
                        {
                            if (!v6) break block32;
                        }
                        v9 = new Object[2];
                        v9[1] = 500.0;
                        v9[0] = var8_6;
                        v6 = this.ah.a(v9);
                    }
                    if (!v6) {
                        return;
                    }
                }
                v10 = new Object[1];
                v10[0] = var12_8;
                var15_10 = ZkmStringPool.a("r", (Object)v10, (long)609539075753156315L, (long)var4_2);
                v11 = new Object[4];
                v11[3] = false;
                v11[2] = var6_5;
                v11[1] = var2_3;
                v11[0] = (double)var15_10;
                var17_11 = ClientComponent94.a(v11);
                
                v12 = var17_11;
                if (var14_9 == false) break block33;
            
                {
                    if (v12 instanceof EntityHitResult == false) return;
                }
                v12 = var17_11;
            }
            var18_12 = (EntityHitResult)v12;
            
            v15 /* !! */  = var14_9;
            if (var4_2 >= 0L) {
                if (v15 /* !! */  == false) break block34;
            }
            ** GOTO lbl96
        
            {
                v15 /* !! */  = (CallSite)(var18_12.getEntity() instanceof EndCrystal);
lbl96:
                // 2 sources

                if (v15 /* !! */  == false) return;
            }
            v18 = new Object[4];
            v18[3] = var10_7;
            v18[2] = var3_4;
            v18[1] = this.ab;
            v18[0] = FOVKeybindHelper.l.options.keyAttack;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)639615404757590434L, (long)var4_2);
        }
        this.ah.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] var1_1) {
        block55: {
            block54: {
                block53: {
                    block52: {
                        var2_2 = (ClientComponent11)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var5_4 = (ClientComponent8)var1_1[2];
                        v0 = var3_3 = FOVKeybindHelper.cb ^ var3_3;
                        var6_5 = v0 ^ 27503084093549L;
                        var8_6 = v0 ^ 97329438973749L;
                        var10_7 = v0 ^ 28923845982013L;
                        var12_8 = v0 ^ 39049526851401L;
                        var14_9 = v0 ^ 49232216507243L;
                        var16_10 = ZkmStringPool.a("r", (long)-2938974145242809217L, (long)var3_3);
                        
                        v1 = this;
                    
                        {
                            if (v1.ay) break block52;
                        }
                        v4 = new Object[2];
                        v4[1] = "  -> no click: canPlace=false";
                        v4[0] = var8_6;
                        ZkmStringPool.a("r", (Object)v4, (long)-2983824840723580802L, (long)var3_3);
                        return;
                    }
                    
                    
                    if (this.X != null) {
                    }
                    ** GOTO lbl42
                
                    v6 = this;
                
                    
                    if (v6.Y != null) break block53;
lbl42:
                    // 2 sources

                    v8 = new Object[2];
                    v8[1] = "  -> no click: no place target";
                    v8[0] = var8_6;
                    ZkmStringPool.a("r", (Object)v8, (long)-2983824840723580802L, (long)var3_3);
                    return;
                
                }
                
                v10 = FOVKeybindHelper.l.player;
            
                {
                    if (v10.getMainHandItem().getItem() == Items.END_CRYSTAL) break block54;
                    ** if (FOVKeybindHelper.l.player.getOffhandItem().getItem() == Items.END_CRYSTAL) goto lbl73
                }
lbl-1000:
                // 1 sources

                {
                    v15 = new Object[2];
                    v15[1] = "  -> no click: not holding a crystal in either hand";
                    v15[0] = var8_6;
                    ZkmStringPool.a("r", (Object)v15, (long)-2983824840723580802L, (long)var3_3);
                    return;
                }
            }
            
            if (FOVKeybindHelper.l.player.isUsingItem()) {
                v16 = new Object[2];
                v16[1] = "  -> no click: isUsingItem";
                v16[0] = var8_6;
                ZkmStringPool.a("r", (Object)v16, (long)-2983824840723580802L, (long)var3_3);
                return;
            }
        
            v18 = new Object[1];
            v18[0] = var6_5;
            v19 = new Object[4];
            v19[3] = true;
            v19[2] = var2_2;
            v19[1] = var12_8;
            v19[0] = (double)ZkmStringPool.a("r", (Object)v18, (long)-3047039901821327882L, (long)var3_3);
            var17_11 = ClientComponent151.b(v19);
            
            v20 = var17_11;
        
            {
                if (v20.getType() == HitResult.Type.MISS) ** GOTO lbl139
            }
            
            v23 = new Object[3];
            v23[2] = var10_7;
            v23[1] = var17_11;
            v23[0] = this.Y;
            v24 = ClientComponent36.a(v23);
        
            {
                if (!v24) ** GOTO lbl139
                if (!AutoCrystal.z) break block55;
            }
            v28 = new Object[2];
            v28[1] = "  -> click USE pos=%s keyUseClickCount=%d".formatted(new Object[]{this.X.toShortString(), ((KeyBindingAccessor)FOVKeybindHelper.l.options.keyUse).getClickCount()});
            v28[0] = var8_6;
            ZkmStringPool.a("r", (Object)v28, (long)-2983824840723580802L, (long)var3_3);
        }
        
        v29 = new Object[4];
        v29[3] = var14_9;
        v29[2] = var5_4;
        v29[1] = this.ac;
        v29[0] = FOVKeybindHelper.l.options.keyUse;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-2891009483911954781L, (long)var3_3);
        return;
lbl139:
        // 2 sources

        v30 = AutoCrystal.z;
    
        
        if (v30 == false) return;
    
        {
            v35 = "  -> no click: rotation not on target yet (raycast=%s want=%s)";
            v36 = new Object[2];
            v36[0] = var17_11.getType() == HitResult.Type.MISS ? "MISS" : var17_11.getBlockPos().toShortString();
            v36[1] = this.X.toShortString();
        }
        v37 = new Object[2];
        v37[1] = v35.formatted(v38);
        v37[0] = var8_6;
        ZkmStringPool.a("r", (Object)v37, (long)-2983824840723580802L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i(Object[] var1_1) {
        block64: {
            block65: {
                block62: {
                    block67: {
                        block63: {
                            block61: {
                                block66: {
                                    block60: {
                                        block58: {
                                            block59: {
                                                var3_2 = (Long)var1_1[0];
                                                var2_3 = (ClientComponent11)var1_1[1];
                                                v0 = var3_2 = FOVKeybindHelper.cb ^ var3_2;
                                                var5_4 = v0 ^ 130643593060217L;
                                                var7_5 = v0 ^ 52587244644350L;
                                                var9_6 = v0 ^ 26934806111021L;
                                                var11_7 = v0 ^ 44421755259830L;
                                                var13_8 = v0 ^ 89789199166737L;
                                                var15_9 = v0 ^ 111625212503075L;
                                                var17_10 = v0 ^ 29905514566781L;
                                                var19_11 = v0 ^ 38480175371273L;
                                                v1 = ZkmStringPool.a("r", (long)-837190449308061129L, (long)var3_2);
                                                v2 = new Object[1];
                                                v2[0] = var5_4;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-686631362910962570L, (long)var3_2);
                                                var21_12 = v1;
                                                
                                                v3 = this;
                                                if (var21_12 == false) break block58;
                                            
                                                {
                                                    if (v3.Z == null) break block59;
                                                    v3 = this;
                                                    v8 = var21_12;
                                                    if (var3_2 < 0L) ** GOTO lbl46
                                                    if (v8 == false) break block58;
                                                }
                                                if (v3.aa != null) break block66;
                                            }
                                            v3 = this;
                                        }
                                        
                                        v8 = var21_12;
lbl46:
                                        // 2 sources

                                        if (v8 == false) break block60;
                                    
                                        {
                                            if (v3.aq == IdleSneakingMode.UNSNEAK) return;
                                        }
                                        v3 = this;
                                    }
                                    v11 = new Object[1];
                                    v11[0] = var13_8;
                                    ZkmStringPool.a("\u00fd", (Object)v3, (Object)v11, (long)-584347157045674016L, (long)var3_2);
                                    return;
                                }
                                
                                if (var3_2 >= 0L && FOVKeybindHelper.l.player.getMainHandItem().getItem() == Items.OBSIDIAN) break block61;
                            
                                {
                                    if (this.aq == IdleSneakingMode.UNSNEAK) return;
                                }
                                v15 = new Object[1];
                                v15[0] = var13_8;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-584347157045674016L, (long)var3_2);
                                return;
                            }
                            v16 = new Object[1];
                            v16[0] = var9_6;
                            v17 = new Object[4];
                            v17[3] = true;
                            v17[2] = var2_3;
                            v17[1] = var19_11;
                            v17[0] = (double)ZkmStringPool.a("r", (Object)v16, (long)-651126221031242058L, (long)var3_2);
                            var22_13 = ClientComponent151.b(v17);
                            
                            v18 = this;
                            v19 = var21_12;
                            if (var3_2 > 0L) {
                                if (v19 == false) break block62;
                            }
                            ** GOTO lbl163
                        
                            {
                                v25 = new Object[3];
                                v25[2] = var17_10;
                                v25[1] = var22_13;
                                v25[0] = v18.Z;
                                if (!ClientComponent36.a(v25)) ** GOTO lbl156
                                v26 = new Object[2];
                                v26[1] = this.E.d(new Object[0]) * 50.0;
                                v26[0] = var15_9;
                                v27 /* !! */  = this.af.a(v26);
                                if (var3_2 <= 0L) break block63;
                            }
                            if (v27 /* !! */  == false) return;
                            v18 = this;
                            if (var3_2 < 0L) break block67;
                            v28 = new Object[2];
                            v28[1] = this.Z;
                            v28[0] = var7_5;
                            v27 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v18, (Object)v28, (long)-846906237800982570L, (long)var3_2);
                        }
                        
                        if (v27 /* !! */  == false) return;
                        Swing.D = System.currentTimeMillis();
                        ((KeyBindingAccessor)FOVKeybindHelper.l.options.keyUse).setClickCount(1);
                        v29 = new Object[1];
                        v29[0] = var11_7;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-770212162675064984L, (long)var3_2);
                        this.af.a(new Object[0]);
                        v18 = this;
                    
                    }
                    
                    if (var3_2 > 0L) {
                        v18.E.e(new Object[0]);
                        return;
                    }
                    break block62;
lbl156:
                    // 1 sources

                    v18 = this;
                
                }
                
                v19 = var21_12;
lbl163:
                // 2 sources

                if (v19 == false) break block64;
            
                {
                    if (v18.aq == IdleSneakingMode.UNSNEAK) break block65;
                }
                v34 = new Object[1];
                v34[0] = var13_8;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-584347157045674016L, (long)var3_2);
            }
            v18 = this;
        }
        v18.af.a(new Object[0]);
    }

    /*
     * Exception decompiling
     */
    public void j(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            long l2;
            block8: {
                l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l2 = (l = cb ^ l) ^ 0x3E7098D614BEL;
                callSite = ZkmStringPool.a("r", (long)4971103508507984554L, (long)l);
                
                bl = bl2;
                if (callSite == false) break block7;
            
                {
                    if (!bl) break block8;
                }
                this.aj.a(new Object[0]);
                this.al = (long)(this.o.e(new Object[0]) * 50.0);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)this.ak;
                objectArray2[0] = l2;
                return this.ai.a(objectArray2);
            }
            this.ai.a(new Object[0]);
            this.ak = (long)(this.o.e(new Object[0]) * 50.0);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (double)this.al;
            objectArray3[0] = l2;
            bl = this.aj.a(objectArray3);
        }
        
        if (callSite == false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            long l2;
            block8: {
                boolean bl2 = (Boolean)objectArray[0];
                l = (Long)objectArray[1];
                l2 = (l = cb ^ l) ^ 0x33AE5763901BL;
                callSite = ZkmStringPool.a("r", (long)-4586382324871690737L, (long)l);
                
                bl = bl2;
                if (callSite == false) break block7;
            
                {
                    if (!bl) break block8;
                }
                this.an.a(new Object[0]);
                this.ap = (long)(this.v.e(new Object[0]) * 50.0);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = (double)this.ao;
                objectArray2[0] = l2;
                return this.am.a(objectArray2);
            }
            this.am.a(new Object[0]);
            this.ao = (long)(this.v.e(new Object[0]) * 50.0);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (double)this.ap;
            objectArray3[0] = l2;
            bl = this.an.a(objectArray3);
        }
        
        if (callSite == false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void k(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (var2_2 = FOVKeybindHelper.cb ^ var2_2) ^ 28808703822312L;
        v0 = ZkmStringPool.a("r", (long)2699256957081314083L, (long)var2_2);
        this.U.clear();
        var6_4 = v0;
        var7_5 = FOVKeybindHelper.l.level.entitiesForRendering().iterator();
        block10: while (true) {
            v1 /* !! */  = var7_5.hasNext();
            while (v1 /* !! */  != 0) {
                block21: {
                    block22: {
                        block23: {
                            block20: {
                                block18: {
                                    block19: {
                                        block16: {
                                            block17: {
                                                block15: {
                                                    var8_6 = (Entity)var7_5.next();
                                                    
                                                    v2 = var8_6;
                                                    if (var6_4 == false) break block15;
                                                    v1 /* !! */  = v2 instanceof LivingEntity;
                                                    if (var2_2 < 0L) continue;
                                                    if (v1 /* !! */  == 0) continue block10;
                                                
                                                    v2 = var8_6;
                                                }
                                                var9_7 = (LivingEntity)v2;
                                                
                                                v4 = new Object[2];
                                                v4[1] = var8_6;
                                                v4[0] = var4_3;
                                                v1 /* !! */  = this.Q.b(v4);
                                                v5 = var6_4;
                                                if (var2_2 > 0L) {
                                                    if (v5 == false) break block16;
                                                    if (v1 /* !! */  != 0) break block17;
                                                }
                                                ** GOTO lbl45
                                            
                                                if (var2_2 > 0L) continue block10;
                                            }
                                            v1 /* !! */  = (cfr_temp_0 = var8_6.distanceTo((Entity)FOVKeybindHelper.l.player) - this.L.a(new Object[0]).floatValue()) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        }
                                        
                                        v5 = var6_4;
lbl45:
                                        // 2 sources

                                        if (var2_2 > 0L) {
                                            if (v5 == false) break block18;
                                            if (v1 /* !! */  <= 0) break block19;
                                        }
                                        ** GOTO lbl58
                                    
                                        if (var2_2 > 0L) continue block10;
                                    }
                                    v1 /* !! */  = (int)var9_7.isDeadOrDying();
                                }
                                
                                v5 = var6_4;
lbl58:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v5 == false) break block20;
                                    if (v1 /* !! */  != 0) continue block10;
                                }
                                ** GOTO lbl71
                            
                                cfr_temp_1 = var9_7.getHealth() + var9_7.getAbsorptionAmount() - 0.0f;
                                v1 /* !! */  = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                            }
                            
                            if (var2_2 <= 0L) break block21;
                            v5 = var6_4;
lbl71:
                            // 2 sources

                            if (v5 == false) break block22;
                            if (v1 /* !! */  > 0) break block23;
                        
                            if (var2_2 > 0L) continue block10;
                        }
                        this.U.add(var9_7);
                    }
                    v1 /* !! */  = (int)var6_4;
                }
                if (var2_2 <= 0L) continue;
                if (v1 /* !! */  == 0) break block10;
                continue block10;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private EndCrystal a(Object[] var1_1) {
        block38: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = FOVKeybindHelper.cb ^ var2_2;
            var4_3 = v0 ^ 135754560675311L;
            var6_4 = v0 ^ 52144940505174L;
            var8_5 = v0 ^ 140033726503979L;
            var10_6 = v0 ^ 100281247954559L;
            var12_7 = v0 ^ 73933939425297L;
            var14_8 = v0 ^ 1742691844327L;
            var16_9 = v0 ^ 6896766400876L;
            var19_10 = null;
            var18_11 = ZkmStringPool.a("r", (long)-1386680206112544105L, (long)var2_2);
            var20_12 = 0.0;
            v1 = new Object[1];
            v1[0] = var14_8;
            var22_13 = ZkmStringPool.a("r", (Object)v1, (long)-1399213091558294982L, (long)var2_2);
            var24_14 = FOVKeybindHelper.l.player.getEyePosition();
            var25_15 = FOVKeybindHelper.l.level.entitiesForRendering().iterator();
            block26: while (true) {
                v2 /* !! */  = var25_15.hasNext();
                while (v2 /* !! */ ) {
                    block44: {
                        block43: {
                            block42: {
                                block40: {
                                    block39: {
                                        var26_16 = (Entity)var25_15.next();
                                        
                                        if (var2_2 < 0L || var18_11 == false) break block38;
                                        v3 = var26_16;
                                        ** GOTO lbl32
                                    
                                        var27_17 = (EndCrystal)var26_16;
                                        var28_18 = var27_17.getBoundingBox().inflate((double)var27_17.getPickRadius()).deflate(1.0 - this.p.d(new Object[0]));
                                        
                                        if (this.d.a() != DistanceAngleMode.Angle) break block39;
                                        v6 = new Object[4];
                                        v6[3] = (int)this.f.a(new Object[0]);
                                        v6[2] = (double)var22_13;
                                        v6[1] = var28_18;
                                        v6[0] = var10_6;
                                        v7 = ClientComponent95.a.b(v6);
                                        break block40;
                                    
                                    }
                                    v9 = new Object[2];
                                    v9[1] = var12_7;
                                    v9[0] = var28_18;
                                    v7 = ClientComponent99.b(v9);
                                }
                                var29_19 = v7;
                                
                                if (var2_2 > 0L) {
                                    v10 = var29_19.distanceToSqr(var24_14);
                                    while (true) {
                                        if (v10 > var22_13 * var22_13) {
                                            continue block26;
                                        }
                                        break;
                                    }
                                }
                            
                                
                                if (this.d.a() == DistanceAngleMode.Angle) break block42;
                                ** GOTO lbl78
                            
                                if (var2_2 >= 0L) continue block26;
                            }
                            v17 = new Object[2];
                            v17[1] = var4_3;
                            v17[0] = var29_19;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-1383683022301024878L, (long)var2_2) == false) continue block26;
                            var30_20 = var27_17.position();
                            v18 = new Object[3];
                            v18[2] = var30_20;
                            v18[1] = var6_4;
                            v18[0] = FOVKeybindHelper.l.player;
                            var31_21 = ClientComponent91.c(v18);
                            
                            v19 = new Object[2];
                            v19[1] = var16_9;
                            v19[0] = var31_21;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-1382253467086691701L, (long)var2_2) == false) {
                                continue block26;
                            }
                        
                            var33_22 = 0.0;
                            for (LivingEntity var36_24 : this.U) {
                                v21 = new Object[3];
                                v21[2] = var30_20;
                                v21[1] = var6_4;
                                v21[0] = var36_24;
                                var37_25 = ClientComponent91.c(v21);
                                
                                v22 = var37_25 == var33_22 ? 0 : (var37_25 > var33_22 ? 1 : -1);
                                ** GOTO lbl132
                            
                                var33_22 = var37_25;
                            }
                            
                            if (var2_2 <= 0L) break block43;
                            v10 = var33_22;
                            if (var2_2 < 0L) ** continue;
                            cfr_temp_0 = v10 - var20_12;
                            v25 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        
                            if (v25 <= 0) break block44;
                            var20_12 = var33_22;
                        }
                        var19_10 = var27_17;
                    }
                    v2 /* !! */  = var18_11;
                    if (var2_2 < 0L) continue;
                    if (!v2 /* !! */ ) break block26;
                    continue block26;
                }
                break;
            }
            this.aw = var20_12;
        }
        return var19_10;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private DataRecord22 a(Object[] objectArray) {
        boolean bl;
        BlockHitResult blockHitResult;
        Object object;
        long l = (Long)objectArray[0];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x13297E2D68C3L;
        long l4 = l2 ^ 0x41B7741D876FL;
        long l5 = l2 ^ 0x15AC56E7C2D6L;
        long l6 = l2 ^ 0x5735067C2B36L;
        long l7 = l2 ^ 0x14B45BF0E10DL;
        long l8 = l2 ^ 0x3C85610FA3ECL;
        long l9 = l2 ^ 0xB6D91B3E0F9L;
        long l10 = l2 ^ 0x5C0785997B6CL;
        ArrayList<DataRecord20> arrayList = new ArrayList<DataRecord20>();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-804260948280769386L, (long)l);
        Vec3 vec3 = FOVKeybindHelper.l.player.getEyePosition();
        BlockPos blockPos = FOVKeybindHelper.l.player.blockPosition();
        int n = (int)Math.ceil((double)callSite);
        CallSite callSite2 = ZkmStringPool.a("r", (long)-696185328972554977L, (long)l);
        for (int i = blockPos.getX() - n; i <= blockPos.getX() + n; ++i) {
            for (int j = blockPos.getY() - n; j <= blockPos.getY() + n; ++j) {
                for (int k = blockPos.getZ() - n; k <= blockPos.getZ() + n; ++k) {
                    block54: {
                        Block block;
                        BlockHitResult blockHitResult2;
                        object = new BlockPos(i, j, k);
                        blockHitResult = FOVKeybindHelper.l.level.getBlockState((BlockPos)object).getBlock();
                        
                        
                        blockHitResult2 = blockHitResult;
                        block = Blocks.OBSIDIAN;
                    
                    
                        {
                            if (blockHitResult2 == block) break block54;
                        }
                        if (blockHitResult != Blocks.BEDROCK) continue;
                    }
                    
                    if (!FOVKeybindHelper.l.level.getBlockState(object.above()).isAir()) {
                        continue;
                    }
                
                    AABB aABB = new AABB((double)object.getX(), (double)(object.getY() + 1), (double)object.getZ(), (double)(object.getX() + 1), (double)(object.getY() + 2), (double)(object.getZ() + 1));
                    
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l6;
                    objectArray3[0] = aABB;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-656589799358145550L, (long)l) != false) {
                        continue;
                    }
                
                    Vec3 vec32 = new Vec3((double)object.getX() + 0.5, (double)object.getY() + 1.0, (double)object.getZ() + 0.5);
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = vec32;
                    objectArray4[1] = l5;
                    objectArray4[0] = FOVKeybindHelper.l.player;
                    double d = ClientComponent91.c(objectArray4);
                    
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l8;
                    objectArray5[0] = d;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-697770921540257781L, (long)l) == false) {
                        continue;
                    }
                
                    double d2 = 0.0;
                    for (LivingEntity livingEntity : this.U) {
                        double d3;
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = vec32;
                        objectArray6[1] = l5;
                        objectArray6[0] = livingEntity;
                        double d4 = ClientComponent91.c(objectArray6);
                        Object[] objectArray7 = new Object[3];
                        objectArray7[2] = l9;
                        objectArray7[1] = d4;
                        objectArray7[0] = livingEntity;
                        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-820778325536087918L, (long)l);
                        
                        
                        d3 = d4 == callSite3 ? 0 : (d4 > callSite3 ? 1 : -1);
                    
                    
                        {
                            if (d3 < 0) continue;
                            double d5 = d4 - d2;
                            if ((d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1)) <= 0) continue;
                        }
                        d2 = d4;
                    }
                    
                    
                    if (!(d2 > 0.0)) continue;
                
                    arrayList.add(new DataRecord20((BlockPos)object, d2));
                    continue;
                
                }
            }
        }
        
        bl = arrayList.isEmpty();
    
        
        if (bl) {
            this.au = "no block passed damage/self-damage checks";
            return null;
        }
    
        arrayList.sort((dataRecord20, dataRecord202) -> Double.compare(dataRecord202.b, dataRecord20.b));
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = this.f;
        objectArray8[1] = this.w;
        objectArray8[0] = this.d;
        ClientComponent95.a.a(objectArray8);
        String string = "?";
        for (DataRecord20 dataRecord203 : arrayList) {
            block56: {
                block55: {
                    object = new ArrayList();
                    for (Direction direction : Direction.values()) {
                        BlockHitResult blockHitResult3;
                        Object[] objectArray9 = new Object[3];
                        objectArray9[2] = l10;
                        objectArray9[1] = direction;
                        objectArray9[0] = dataRecord203.a;
                        BlockHitResult blockHitResult4 = ClientComponent95.a.c(objectArray9);
                        
                        
                        blockHitResult3 = blockHitResult4;
                    
                    
                        {
                            if (blockHitResult3 == null) continue;
                        }
                        ((ArrayList)object).add(blockHitResult4);
                    }
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = l3;
                    objectArray10[0] = object;
                    blockHitResult = ClientComponent95.a.b(objectArray10);
                    
                    if (blockHitResult != null) break block55;
                
                    string = "noVisibleFace";
                    continue;
                }
                
                if (!(blockHitResult.getLocation().distanceToSqr(vec3) > callSite * callSite)) break block56;
            
                string = "reach";
                continue;
            }
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = l4;
            objectArray11[0] = blockHitResult.getLocation();
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-699164738533050606L, (long)l) != false) return new DataRecord22(dataRecord203.a, blockHitResult, dataRecord203.b);
            string = "fov";
        }
        
        if (!AutoCrystal.z) return null;
        this.au = "candidates=" + arrayList.size() + " allRejected=" + string;
        return null;
    
    }

    /*
     * Exception decompiling
     */
    private DataRecord21 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK], 12[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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

    /*
     * Exception decompiling
     */
    private List b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x3C39E1F11750L;
        long l4 = l2 ^ 0x107D330784DDL;
        long l5 = l2 ^ 0x2795C3BBC7C8L;
        BlockPos blockPos3 = blockPos;
        ClientAccessor27 clientAccessor27 = (dataRecord, blockPos2) -> {
            int n;
            BlockState blockState;
            long l;
            block7: {
                block8: {
                    l = cb ^ 0x77DA23B121D1L;
                    blockState = FOVKeybindHelper.l.level.getBlockState(blockPos2);
                    CallSite callSite = ZkmStringPool.a("r", (long)5263167363166375772L, (long)l);
                    
                    n = blockPos2.equals((Object)blockPos3);
                    if (callSite == false) break block7;
                    if (n == 0) break block8;
                
                    blockState = Blocks.OBSIDIAN.defaultBlockState();
                }
                
                float f = blockState.getBlock().getExplosionResistance() - 600.0f;
                n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
            
            }
            
            if (n < 0) {
                return null;
            }
        
            return blockState.getCollisionShape((BlockGetter)FOVKeybindHelper.l.level, blockPos2).clip(dataRecord.bD(), dataRecord.bE(), blockPos2);
        };
        Vec3 vec3 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = clientAccessor27;
        objectArray2[3] = l3;
        objectArray2[2] = vec3;
        objectArray2[1] = FOVKeybindHelper.l.player.position();
        objectArray2[0] = FOVKeybindHelper.l.player;
        double d = ClientComponent91.a(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-3357561230594622930L, (long)l);
        
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = d;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3359639196670697670L, (long)l) == false) {
            return -1.0;
        }
    
        double d2 = 0.0;
        Iterator iterator = this.U.iterator();
        while (true) {
            double d3;
            Object object;
            double d4;
            block18: {
                LivingEntity livingEntity;
                block17: {
                    boolean bl;
                    if (!iterator.hasNext()) {
                        return d2;
                    }
                    livingEntity = (LivingEntity)iterator.next();
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = clientAccessor27;
                    objectArray4[3] = l3;
                    objectArray4[2] = vec3;
                    objectArray4[1] = livingEntity.position();
                    objectArray4[0] = livingEntity;
                    d4 = ClientComponent91.a(objectArray4);
                    
                    bl = this.x.a() == ForceMode.Force;
                
                    boolean bl2 = bl;
                    
                    if (!bl2) break block17;
                    object = 0.1;
                    break block18;
                
                }
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l5;
                objectArray5[1] = d4;
                objectArray5[0] = livingEntity;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-3193845371283650653L, (long)l);
            }
            double d5 = object;
            
            d3 = d4 == d5 ? 0 : (d4 > d5 ? 1 : -1);
        
            {
                if (d3 < 0) continue;
                if ((d4 == d2 ? 0 : (d4 > d2 ? 1 : -1)) <= 0) continue;
            }
            d2 = d4;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        float f;
        block17: {
            double d;
            LivingEntity livingEntity = (LivingEntity)objectArray[0];
            double d2 = (Double)objectArray[1];
            long l = (Long)objectArray[2];
            l = cb ^ l;
            float f2 = livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
            CallSite callSite = ZkmStringPool.a("r", (long)8666206602601446930L, (long)l);
            
            f = f2;
            if (callSite == false) return f;
        
            {
                if (f < this.J.a(new Object[0]).floatValue()) break block17;
                d = d2;
            }
            if (!(d >= 0.5)) return this.I.a(new Object[0]).floatValue();
            double d3 = (double)f2 - d2;
            if (!(d3 <= 0.0)) return this.I.a(new Object[0]).floatValue();
        }
        f = this.K.a(new Object[0]).floatValue();
        return f;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block14: {
            block15: {
                var2_2 = (Double)var1_1[0];
                var4_3 = (Long)var1_1[1];
                var4_3 = FOVKeybindHelper.cb ^ var4_3;
                var6_4 = ZkmStringPool.a("r", (long)4271280825528504335L, (long)var4_3);
                
                v0 = this.N.a().booleanValue();
                if (var6_4 != false) break block14;
                if (v0 == 0) break block15;
                ** GOTO lbl14
            
            }
            v0 = (cfr_temp_1 = var2_2 - this.O.a(new Object[0])) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        }
        
        v2 = var6_4;
lbl38:
        // 2 sources

        if (v2 != false) return (boolean)v0;
        if (v0 > 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * Exception decompiling
     */
    private boolean f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[WHILELOOP]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = cb ^ l;
        Direction[] directionArray = Direction.values();
        int n = directionArray.length;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-6428161796697240189L, (long)l);
        int n2 = 0;
        do {
            block13: {
                block14: {
                    if (n2 >= n) return false;
                    Direction direction = directionArray[n2];
                    BlockState blockState = FOVKeybindHelper.l.level.getBlockState(blockPos.relative(direction));
                    
                    callSite = callSite2;
                    if (l <= 0L) continue;
                    if (callSite != false) break block13;
                
                    {
                        boolean bl = blockState.isAir();
                        if (callSite2 != false) return bl;
                        if (bl) break block14;
                    }
                    boolean bl = blockState.getFluidState().isEmpty();
                    if (bl) {
                        return true;
                    }
                }
                ++n2;
            }
            callSite = callSite2;
        } while (callSite == false);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientComponent11 a(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        long l;
        long l2;
        block8: {
            long l3 = (Long)objectArray[0];
            long l4 = l3 = cb ^ l3;
            l2 = l4 ^ 0x64BC46049F2BL;
            l = l4 ^ 0x7D52F233C2A5L;
            CallSite callSite = ZkmStringPool.a("r", (long)6484222717470519989L, (long)l3);
            
            if (this.g.a() != ClientServerMode.Server) break block8;
        
            {
                clientComponent11 = GhostRotations.x.O;
                if (callSite != false) return clientComponent11;
                if (clientComponent11 == null) break block8;
                return GhostRotations.x.O;
            }
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        clientComponent11 = new ClientComponent11(GhostRotations.x.d(objectArray2), GhostRotations.x.c(objectArray3));
        return clientComponent11;
    }

    private boolean h(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                Vec3 vec3 = (Vec3)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = (l = cb ^ l) ^ 0x70A2538428C5L;
                CallSite callSite = ZkmStringPool.a("r", (long)2289480582910080140L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = vec3;
                objectArray2[0] = FOVKeybindHelper.l.player.getEyePosition();
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                double d2 = (double)VectorHelper.a(objectArray2).c(new Object[]{ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2207423727145576174L, (long)l)}) - (double)this.h.a(new Object[0]).intValue() * 1.417;
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (callSite != false) break block2;
                if (d > 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        Item item;
        Item item2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            Item item3 = (Item)objectArray[1];
            l = cb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8276625236509799563L, (long)l);
            
            item2 = FOVKeybindHelper.l.player.getMainHandItem().getItem();
            item = item3;
            if (callSite == false) break block7;
        
            {
                if (item2 == item) return true;
            }
            item2 = FOVKeybindHelper.l.player.getOffhandItem().getItem();
            item = item3;
        }
        
        if (item2 != item) return false;
        return true;
    
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private int a(Object[] var1_1) {
        var2_2 = (Item)var1_1[0];
        var3_3 = (Long)var1_1[1];
        var3_3 = FOVKeybindHelper.cb ^ var3_3;
        var6_4 = 0;
        var5_5 = ZkmStringPool.a("r", (long)-607461965303008825L, (long)var3_3);
        while (var6_4 < 0) {
            block5: {
                
                if (var3_3 <= 0L) break block5;
                if (FOVKeybindHelper.l.player.getInventory().getItem(var6_4).getItem() == var2_2) {
                    return var6_4;
                }
            
                ++var6_4;
            }
            v1 /* !! */  = (int)var5_5;
lbl18:
            // 2 sources

            ** while (v1 /* !! */  == 0)
lbl19:
            // 1 sources

        }
lbl20:
        // 2 sources

        v1 /* !! */  = -1;
        if (var3_3 <= 0L) ** GOTO lbl18
        return v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] objectArray) {
        block11: {
            Object object;
            KeyBindingAccessor keyBindingAccessor;
            int n;
            long l;
            ClientComponent8 clientComponent8;
            block12: {
                block13: {
                    int n2;
                    long l2;
                    KeyMapping keyMapping;
                    block10: {
                        keyMapping = (KeyMapping)objectArray[0];
                        DoubleState doubleState = (DoubleState)objectArray[1];
                        clientComponent8 = (ClientComponent8)objectArray[2];
                        l2 = (Long)objectArray[3];
                        long l3 = l2 = cb ^ l2;
                        long l4 = l3 ^ 0x2A6DB9C84CECL;
                        l = l3 ^ 0x3ECB5BF3A3EDL;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        n = doubleState.a(objectArray2);
                        CallSite callSite = ZkmStringPool.a("r", (long)8836553622640071144L, (long)l2);
                        
                        n2 = n;
                        if (callSite != false) break block10;
                    
                        {
                            if (n2 <= 0) break block11;
                            keyBindingAccessor = (KeyBindingAccessor)keyMapping;
                            object = callSite;
                            if (l2 <= 0L) break block12;
                            if (object != false) break block13;
                        }
                        n2 = keyBindingAccessor.getClickCount();
                    }
                    
                    if (n2 != 0) break block11;
                    Swing.D = System.currentTimeMillis();
                    keyBindingAccessor = (KeyBindingAccessor)keyMapping;
                
                }
                object = n;
            }
            keyBindingAccessor.setClickCount((int)object);
            clientComponent8.a(new Object[0]);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = n;
            this.ad.a(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        boolean bl;
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x5A809EB835AFL;
        long l4 = l2 ^ 0x58777A19577CL;
        long l5 = l2 ^ 0x6C642391FEF5L;
        CallSite callSite = ZkmStringPool.a("r", (long)-657096577036996425L, (long)l);
        for (int i = 0; i < 9; ++i) {
            block29: {
                boolean bl2;
                CallSite callSite2;
                block30: {
                    block28: {
                        
                        
                        if (FOVKeybindHelper.l.player.getInventory().getItem(i).getItem() != item) continue;
                    
                    
                        {
                            if (!AutoCrystal.z) break block28;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        callSite2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-743453762433300728L, (long)l);
                        break block30;
                    }
                    callSite2 = null;
                }
                CallSite callSite3 = callSite2;
                
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = i;
                objectArray3[2] = l4;
                objectArray3[1] = 25;
                objectArray3[0] = this.a;
                bl2 = ClientComponent124.a(objectArray3);
            
                {
                    if (!bl2) break block29;
                    this.ae.a(new Object[0]);
                    if (!AutoCrystal.z) return true;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "  -> swap GRANTED item=%s slot=%d sel=%d lockBefore=%s keyClickCount=%d".formatted(item, i, FOVKeybindHelper.l.player.getInventory().getSelectedSlot(), callSite3, ((KeyBindingAccessor)FOVKeybindHelper.l.options.keyHotbarSlots[i]).getClickCount());
                objectArray4[0] = l5;
                ZkmStringPool.a("r", (Object)objectArray4, (long)-623915688425416258L, (long)l);
                return true;
            }
            
            
            if (!AutoCrystal.z) return false;
        
            Object[] objectArray5 = new Object[3];
            objectArray5[0] = item;
            objectArray5[1] = i;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l3;
            objectArray5[2] = ZkmStringPool.a("r", (Object)objectArray6, (long)-743453762433300728L, (long)l);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = "  -> swap REFUSED item=%s slot=%d by lock=%s".formatted(objectArray5);
            objectArray7[0] = l5;
            ZkmStringPool.a("r", (Object)objectArray7, (long)-623915688425416258L, (long)l);
            return false;
        
        }
        
        bl = AutoCrystal.z;
    
        {
            if (!bl) return false;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "  -> swap NO_SLOT item=%s not in hotbar 0-8".formatted(item);
        objectArray8[0] = l5;
        ZkmStringPool.a("r", (Object)objectArray8, (long)-623915688425416258L, (long)l);
        return false;
    }

    private void m(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        double d = (Double)objectArray[1];
        this.a.B.p = aABB;
        this.a.B.q = d;
        this.a.B.t.a(new Object[0]);
    }

    private void n(Object[] objectArray) {
        this.a.B.p = null;
        this.a.B.r = null;
        this.a.B.s = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void o(Object[] objectArray) {
        block11: {
            FOVKeybindHelper fOVKeybindHelper;
            block12: {
                CallSite callSite;
                long l;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = cb ^ l2) ^ 0x2BB7658815A6L;
                    callSite = ZkmStringPool.a("r", (long)5036429054384735154L, (long)l2);
                    
                    fOVKeybindHelper = this;
                    if (callSite == false) break block10;
                
                    {
                        if (fOVKeybindHelper.aq != IdleSneakingMode.UNSNEAK) break block11;
                    }
                    fOVKeybindHelper = this;
                }
                
                if (callSite == false) break block12;
            
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = this.G.d(new Object[0]) * 50.0;
                    objectArray2[0] = l;
                    if (!fOVKeybindHelper.as.a(objectArray2)) break block11;
                }
                FOVKeybindHelper.l.options.keyShift.setDown(false);
                this.aq = IdleSneakingMode.IDLE;
                fOVKeybindHelper = this;
            }
            fOVKeybindHelper.G.e(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        long l;
        block18: {
            FOVKeybindHelper fOVKeybindHelper;
            long l2;
            block17: {
                boolean bl;
                CallSite callSite;
                block16: {
                    block15: {
                        BlockHitResult blockHitResult;
                        long l3;
                        block14: {
                            l2 = (Long)objectArray[0];
                            BlockHitResult blockHitResult2 = (BlockHitResult)objectArray[1];
                            long l4 = l2 = cb ^ l2;
                            l3 = l4 ^ 0x4429D5082BAAL;
                            l = l4 ^ 0x72B55D75AD21L;
                            callSite = ZkmStringPool.a("r", (long)-183314039304448451L, (long)l2);
                            
                            if (this.aq == IdleSneakingMode.UNSNEAK) {
                                return false;
                            }
                        
                            
                            blockHitResult = blockHitResult2;
                            if (l2 <= 0L || callSite != false) break block14;
                            if (blockHitResult == null) break block15;
                        
                            blockHitResult = blockHitResult2;
                        }
                        
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = blockHitResult.getBlockPos();
                        objectArray2[0] = l3;
                        bl = ClientComponent94.e(objectArray2);
                        if (callSite != false) break block16;
                        if (!bl) break block15;
                    
                        bl = true;
                        break block16;
                    }
                    bl = false;
                }
                boolean bl2 = bl;
                
                boolean bl3 = bl2;
                if (callSite != false) return bl3;
                if (bl3) break block17;
                return true;
            
            }
            
            fOVKeybindHelper = this;
        
            {
                if (fOVKeybindHelper.aq != IdleSneakingMode.IDLE) break block18;
            }
            FOVKeybindHelper.l.options.keyShift.setDown(true);
            this.aq = IdleSneakingMode.SNEAKING;
            this.ar.a(new Object[0]);
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.F.d(new Object[0]) * 50.0;
        objectArray3[0] = l;
        return this.ar.a(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        block6: {
            FOVKeybindHelper fOVKeybindHelper;
            block5: {
                long l = (Long)objectArray[0];
                l = cb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3374424012975597699L, (long)l);
                
                fOVKeybindHelper = this;
                if (callSite == false) break block5;
            
                {
                    if (fOVKeybindHelper.aq != IdleSneakingMode.SNEAKING) break block6;
                }
                this.F.e(new Object[0]);
                this.aq = IdleSneakingMode.UNSNEAK;
                fOVKeybindHelper = this;
            }
            fOVKeybindHelper.as.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        block6: {
            block5: {
                FOVKeybindHelper fOVKeybindHelper;
                long l = (Long)objectArray[0];
                l = cb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5220557134933397030L, (long)l);
                
                fOVKeybindHelper = this;
                if (callSite == false) break block5;
            
                {
                    if (fOVKeybindHelper.aq == IdleSneakingMode.IDLE) break block6;
                }
                FOVKeybindHelper.l.options.keyShift.setDown(false);
                fOVKeybindHelper = this;
            }
            fOVKeybindHelper.aq = IdleSneakingMode.IDLE;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ Boolean lambda$onRotate$2(ClientComponent11 clientComponent11) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        long l;
        block5: {
            block6: {
                long l2;
                long l3 = l2 = cb ^ 0x6F716A2FB505L;
                long l4 = l3 ^ 0x35B87740CA92L;
                l = l3 ^ 0x36F5A35EBDC2L;
                long l5 = l3 ^ 0xF3815E33DB6L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = true;
                objectArray2[2] = clientComponent11;
                objectArray2[1] = l5;
                objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-2357192531920179447L, (long)l2);
                blockHitResult2 = ClientComponent151.b(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)-2465291789210175872L, (long)l2);
                
                blockHitResult = blockHitResult2;
                if (callSite != false) break block5;
            
                if (blockHitResult.getType() != HitResult.Type.MISS) break block6;
                return false;
            }
            blockHitResult = this.Z;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = blockHitResult2;
        objectArray[0] = blockHitResult;
        return ClientComponent36.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ Boolean lambda$onRotate$1(ClientComponent11 clientComponent11) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        long l;
        block5: {
            block6: {
                long l2;
                long l3 = l2 = cb ^ 0x393FFABFC44CL;
                long l4 = l3 ^ 0x63F6E7D0BBDBL;
                l = l3 ^ 0x60BB33CECC8BL;
                long l5 = l3 ^ 0x597685734CFFL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = true;
                objectArray2[2] = clientComponent11;
                objectArray2[1] = l5;
                objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-5908503156624335296L, (long)l2);
                blockHitResult2 = ClientComponent151.b(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)-6010115064722822463L, (long)l2);
                
                blockHitResult = blockHitResult2;
                if (callSite == false) break block5;
            
                if (blockHitResult.getType() != HitResult.Type.MISS) break block6;
                return false;
            }
            blockHitResult = this.Y;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = blockHitResult2;
        objectArray[0] = blockHitResult;
        return ClientComponent36.a(objectArray);
    }

    private static /* synthetic */ Boolean lambda$onRotate$0(ClientComponent11 clientComponent11) {
        long l;
        long l2 = l = cb ^ 0x468647EEA50DL;
        long l3 = l2 ^ 0x4F03B306D24DL;
        long l4 = l2 ^ 0x33AE67B661F0L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = l3;
        objectArray2[1] = clientComponent11;
        objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-3637838532641924307L, (long)l);
        return ClientComponent94.a(objectArray2) instanceof EntityHitResult;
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

