/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.creaking.Creaking
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.ShulkerBullet
 *  net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ShieldItem
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AlwaysMode2;
import dev.boze.client.enums.AngleClosestMode;
import dev.boze.client.enums.ClientServerMode2;
import dev.boze.client.enums.DistanceFOVMode;
import dev.boze.client.enums.ForceMode3;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.SingleMultiMode;
import dev.boze.client.enums.SwordAxeMode3;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent111;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.Aura;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.VectorHelper16;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FOVPacketHelper
extends ModuleComponent1 {
    private final Aura a;
    private final DoubleState c;
    private final ClientComponent111 d;
    public final ToggleOption e;
    public final ClientColorBindingImpl f;
    public final ValueSetting9 g;
    public final ClientComponent71 h;
    private final SliderOption i;
    private final RangeSliderOption j;
    private final SliderOption k;
    private final RangeSliderOption m;
    private final ModeOption n;
    private final ToggleOption o;
    private final ToggleOption p;
    private final ToggleOption q;
    private final ToggleOption r;
    private final ModeOption s;
    private final RangeSliderOption t;
    private final ModeOption u;
    private final ValueSetting2 v;
    private final ModeOption w;
    private final ValueSetting2 x;
    private final ToggleOption y;
    private final SliderOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final SliderOption C;
    private final ModeOption D;
    private final ValueSetting2 E;
    private final Value0Setting F;
    private final ToggleOption G;
    private final ValueSetting9 H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final RangeSliderOption K;
    private final ModeOption L;
    private final ModeOption M;
    private final ToggleOption N;
    private final SliderOption O;
    private final ModeOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ValueSetting4 T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final ToggleOption W;
    private final ToggleOption X;
    private final ToggleOption Y;
    private final ToggleOption Z;
    private final ToggleOption aa;
    private final ToggleOption ab;
    private final ToggleOption ac;
    private final OptionBaseSubclass7 ad;
    private CopyOnWriteArrayList ae;
    private Entity af;
    private final LongState16 ag;
    private final LongState16 ah;
    private Entity ai;
    private final LongState16 aj;
    private int ak;
    private final LongState16 al;
    private final LongState16 am;
    private long an;
    private long ao;
    private boolean ap;
    private final Comparator aq;
    private boolean ar;
    private static final long cb = 53788791415648L;
    private static final Map gb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block23: {
            block22: {
                block21: {
                    block20: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = FOVPacketHelper.cb ^ var2_2) ^ 85011638159310L;
                        var6_4 = ZkmStringPool.a("r", (long)603171275349791482L, (long)var2_2);
                        
                        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)641360231190110587L, (long)var2_2);
                        if (var6_4 != null) break block20;
                    
                        {
                            if (v0 /* !! */  == false) return false;
                        }
                        v0 /* !! */  = (CallSite)this.e.a();
                    }
                    
                    if (var6_4 != null) break block21;
                
                    {
                        if (v0 /* !! */  == false) return false;
                        v6 = this;
                        v7 = var6_4;
                        if (var2_2 < 0L) ** GOTO lbl45
                        if (v7 != null) break block22;
                    }
                    v8 = new Object[1];
                    v8[0] = var4_3;
                    v0 /* !! */  = (CallSite)v6.h.a(v8);
                }
                if (v0 /* !! */  == false) return false;
                v6 = this;
            }
            
            if (var2_2 <= 0L) break block23;
            v7 = var6_4;
lbl45:
            // 2 sources

            if (v7 != null) break block23;
        
            {
                if (v6.af == null) return false;
            }
            v6 = this;
        }
        
        v11 = v6.f.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (var6_4 != null) return v11;
        if (v11 != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        block23: {
            block22: {
                block21: {
                    block20: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = FOVPacketHelper.cb ^ var2_2) ^ 36518250365110L;
                        var6_4 = ZkmStringPool.a("r", (long)-3519974929500449406L, (long)var2_2);
                        
                        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-3486069937249720829L, (long)var2_2);
                        if (var6_4 != null) break block20;
                    
                        {
                            if (v0 /* !! */  == false) return false;
                        }
                        v0 /* !! */  = (CallSite)this.e.a();
                    }
                    
                    if (var6_4 != null) break block21;
                
                    {
                        if (v0 /* !! */  == false) return false;
                        v6 = this;
                        v7 = var6_4;
                        if (var2_2 <= 0L) ** GOTO lbl45
                        if (v7 != null) break block22;
                    }
                    v8 = new Object[1];
                    v8[0] = var4_3;
                    v0 /* !! */  = (CallSite)v6.h.a(v8);
                }
                if (v0 /* !! */  == false) return false;
                v6 = this;
            }
            
            if (var2_2 <= 0L) break block23;
            v7 = var6_4;
lbl45:
            // 2 sources

            if (v7 != null) break block23;
        
            {
                if (v6.af == null) return false;
            }
            v6 = this;
        }
        
        v11 = v6.f.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (var6_4 != null) return v11;
        if (v11 == false) return false;
        return true;
    
    }

    private double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = cb ^ l) ^ 0x446F0264F8A5L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (double)(ZkmStringPool.a("r", (Object)objectArray2, (long)6113279022055342712L, (long)l) - this.j.d(new Object[0]));
    }

    private double b(Object[] objectArray) {
        return this.i.a(new Object[0]);
    }

    public FOVPacketHelper(Aura aura, long l) {
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x92533363E36L;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x2DE545DB5804L;
        long l6 = l2 ^ 0x72BF854EB7D4L;
        long l7 = l2 ^ 0x6C5A26F6508L;
        long l8 = l2 ^ 0x444EB3B21C67L;
        long l9 = l2 ^ 0x1DDBF8FF9518L;
        long l10 = l2 ^ 0x4FE5DCFE076CL;
        int n2 = (int)(l10 >>> 32);
        int n3 = (int)(l10 << 32 >>> 48);
        int n4 = (int)(l10 << 48 >>> 48);
        long l11 = l2 ^ 0x6D2FF5F6DB27L;
        long l12 = l2 ^ 0x6DA5A11C2F98L;
        long l13 = l2 ^ 0x5958CEC8ECC2L;
        this.d = new ClientComponent111();
        this.e = new ToggleOption("Render", true, "Render target");
        this.f = new ClientColorBindingImpl(l5, "Color", ISO88591CryptoHelper3.l, "Color for target", (OptionBase)this.e);
        this.g = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n2, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n3, this.e, n4);
        this.h = new ClientComponent71();
        this.i = new SliderOption("AimRange", 3.0, 1.0, 7.0, 0.1, "Range to aim at targets within\nDoes not affect attack reach\n");
        this.j = new RangeSliderOption("ReachVariation", new double[]{0.0, 0.0}, 0.0, 1.0, 0.01, "Reach variation amount");
        this.k = new SliderOption("PauseChance", 0.0, 0.0, 1.0, 0.01, "Chance to pause after attacking (0.0 = never, 1.0 = always)\n");
        this.m = new RangeSliderOption("PauseLength", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Length of pause after attacking (seconds)");
        this.n = new ModeOption("Weapon", SwordAxeMode3.Any, "Weapon type to use\nSword, Axe, Mace, or any of the 3\n");
        this.o = new ToggleOption("WeaponOnly", false, "Only attack when holding a weapon");
        this.p = new ToggleOption("Swap", false, "Auto swap to a weapon slot in the hotbar while targeting\nUses the Weapon setting above to pick which slot\n");
        this.q = new ToggleOption("SwapBack", false, l11, "Swap back to the original slot when there's no target within AimRange\nDisable to stay on the weapon after the fight ends\n", (OptionBase)this.p);
        this.r = new ToggleOption("OnlyWhenHolding", false, "Only attack when holding left click");
        this.s = new ModeOption("AwaitCrits", ForceMode3.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.t = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed");
        this.u = new ModeOption("Reference", ClientServerMode2.Client, "The frame of reference for rotation-related calculations");
        this.v = new ValueSetting2("FOV", 180, 1, 180, 1, "The maximum FOV to target players within");
        this.w = new ModeOption("AimPoint", AngleClosestMode.Clamped, "Aim point to use");
        this.x = new ValueSetting2("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", () -> {
            boolean bl;
            long l = cb ^ 0x53C8E475706EL;
            
            bl = this.w.a() == AngleClosestMode.Angle;
        
            return bl;
        });
        this.y = new ToggleOption("RayCast", true, "Check if current target can be seen");
        this.z = new SliderOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.A = new ToggleOption("Walls", false, "Whether to track through walls or not");
        this.B = new ToggleOption("AlwaysHit", false, "(Blatant) Always hit the target");
        this.C = new SliderOption("MissChance", 0.0, 0.0, 100.0, 0.1, "Artificial miss chance (%)\nApplies when target out of reach/aim\n");
        this.D = new ModeOption("Clicking", VanillaDynamicMode.Normal, "The clicking method to use");
        this.E = new ValueSetting2("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            Enum enum_;
            long l;
            block7: {
                l = cb ^ 0x15474DD203A3L;
                CallSite callSite = ZkmStringPool.a("r", (long)2802562946027732032L, (long)l);
                
                enum_ = this.s.a();
                if (callSite != null) break block7;
            
                {
                    if (enum_ != ForceMode3.Auto) return false;
                }
                enum_ = this.D.a();
            }
            
            if (enum_ != VanillaDynamicMode.Vanilla) return false;
            return true;
        
        }, this.D, l6);
        ModeOption modeOption = this.D;
        String string = "The CPS to click at\nA small range may risk detection due to cps consistency\n";
        int n5 = 1;
        int n6 = 20;
        int n7 = 1;
        int[] nArray = new int[]{8, 12};
        String string2 = "CPS";
        this.F = new Value0Setting(n, string2, l4, nArray, n7, n6, n5, string, (OptionBase)modeOption);
        this.G = new ToggleOption("Limit", false, l11, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (OptionBase)this.D);
        this.H = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = cb ^ 0x4515F4FE3EE6L;
            
            bl = this.D.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l8, this.D);
        this.I = new ToggleOption("ModelDelay", false, l11, "Model attack delays based on human response times", (OptionBase)this.D);
        this.J = new ToggleOption("MissSwing", false, l11, "Swing at the air if target missed", (OptionBase)this.D);
        this.K = new RangeSliderOption("ReactionTime", new double[]{0.0, 1.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes\nSet to 0.0 - 0.0 to disable\n");
        this.L = new ModeOption("Targeting", SingleMultiMode.Single, "The targeting method to use");
        this.M = new ModeOption("Priority", DistanceFOVMode.Distance, "The priority to target enemies with", l9, (OptionBase)this.L);
        this.N = new ToggleOption("Sticky", false, l11, "Stick to the same target when possible", (OptionBase)this.L);
        this.O = new SliderOption("Timeout", 0.0, 0.0, 10.0, 0.1, "Seconds to keep the sticky target after it leaves AimRange before switching\n0.0 = drop it as soon as it leaves range\nRange only: a target that dies or leaves visual range is dropped immediately\n", l12, this.N);
        this.P = new ModeOption("AntiBlock", AlwaysMode2.Off, "Anti block");
        this.Q = new ToggleOption("AttackBlocking", true, l11, "Attack players that are blocking", (OptionBase)this.P);
        this.R = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.S = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.T = new ValueSetting4("Targets", "Entities to target");
        this.U = new ToggleOption("Custom", false, l11, "Manually pick target entities by type instead of the group toggles\n'.set ghostaura entities add <entity>' - Add an entity\n'.set ghostaura entities del <entity>' - Remove an entity\n'.set ghostaura entities list' - List entities\n'.set ghostaura entities clear' - Clear entities\n", (OptionBase)this.T);
        this.V = new ToggleOption("Players", true, "Target players", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x39ABFB576BDBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)5664570425416537144L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.W = new ToggleOption("Friends", false, "Target friends", l13, () -> {
            boolean bl;
            long l = cb ^ 0x67D01CD619CDL;
            long l2 = l ^ 0x32A284DB3762L;
            CallSite callSite = ZkmStringPool.a("r", (long)4362517655989757486L, (long)l);
            
            bl = this.U.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4496495455560500798L, (long)l) == false) return false;
            }
            return true;
        }, this.T);
        this.X = new ToggleOption("Villagers", false, "Target villagers", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x2B0034F41404L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3549833084331469799L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.Y = new ToggleOption("Animals", false, "Target animals", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x3A0C80D26CD4L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5301752080269562679L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.Z = new ToggleOption("Monsters", false, "Target monsters", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x4B489905E32FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4149809593491366708L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.aa = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x56F7770AD8D6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-175086684180879563L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.ab = new ToggleOption("Fireballs", false, "Target Ghast fireballs", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x23085573A265L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8709255339716502138L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.ac = new ToggleOption("Bullets", false, "Target Shulker bullets", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = cb ^ 0x4285A53E5890L;
                    CallSite callSite = ZkmStringPool.a("r", (long)9067966945043408755L, (long)l);
                    
                    bl = this.U.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.T);
        this.ad = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{FOVPacketHelper::a});
        this.ae = new CopyOnWriteArrayList();
        this.af = null;
        this.ag = new LongState16();
        this.ah = new LongState16();
        this.ai = null;
        this.aj = new LongState16();
        this.ak = -1;
        this.al = new LongState16();
        this.am = new LongState16();
        this.an = 0L;
        this.ao = 0L;
        this.ap = true;
        this.aq = Comparator.comparing(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [14[CATCHBLOCK], 15[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.ar = false;
        this.a = aura;
        this.c = new DoubleState(this.D, this.F, this.G, this.H, l7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] objectArray) {
        String string;
        long l;
        block20: {
            Object object;
            String string2;
            CallSite callSite;
            block22: {
                block23: {
                    FOVPacketHelper fOVPacketHelper;
                    CallSite callSite2;
                    block21: {
                        long l2;
                        block19: {
                            String string3;
                            l = (Long)objectArray[0];
                            long l3 = l = cb ^ l;
                            long l4 = l3 ^ 0x7ADE0CED74BCL;
                            l2 = l3 ^ 0x151F02E7B898L;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            float f = this.d.a(objectArray2);
                            callSite2 = ZkmStringPool.a("r", (long)-1667849987376844162L, (long)l);
                            
                            string3 = f > 0.0f ? String.format("%.1f", Float.valueOf(f)) : "";
                        
                            string = string3;
                            
                            fOVPacketHelper = this;
                            if (callSite2 != null) break block19;
                        
                            {
                                if (fOVPacketHelper.af == null) break block20;
                            }
                            fOVPacketHelper = this;
                        }
                        
                        if (callSite2 != null) break block21;
                    
                        {
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = 1500.0;
                            objectArray3[0] = l2;
                            if (fOVPacketHelper.ag.a(objectArray3)) break block20;
                        }
                        fOVPacketHelper = this;
                    }
                    
                    callSite = ZkmStringPool.a("\u00fd", (Object)fOVPacketHelper.af.getName(), (long)-1558289764492054680L, (long)l);
                    string2 = string;
                    if (callSite2 != null) break block22;
                
                    {
                        if (!string2.isEmpty()) break block23;
                    }
                    object = "";
                    return (String)((Object)callSite) + (String)object;
                }
                string2 = string;
            }
            object = ", " + string2;
            return (String)((Object)callSite) + (String)object;
        }
        
        String string4 = string;
        if (ZkmStringPool.a("r", (long)-1458638300892227211L, (long)l) != false) return string4;
        ZkmStringPool.a("r", (Object)new Module[2], (long)-1662915614058099864L, (long)l);
        return string4;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = FOVPacketHelper.cb ^ var2_2) ^ 98801051196652L;
                var6_4 = ZkmStringPool.a("r", (long)913904723464787466L, (long)var2_2);
                
                v0 = this.N.a().booleanValue();
                if (var6_4 != null) break block13;
            
                {
                    if (v0 == 0) return (boolean)0;
                }
                cfr_temp_0 = this.O.a(new Object[0]) - 0.0;
                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            
            v3 = var6_4;
            if (var2_2 > 0L) {
                if (v3 != null) break block14;
            }
            ** GOTO lbl41
        
            {
                if (v0 <= 0) return (boolean)0;
            }
            v6 = new Object[2];
            v6[1] = this.O.a(new Object[0]) * 1000.0;
            v6[0] = var4_3;
            v0 = (int)this.ah.a(v6);
        }
        
        v3 = var6_4;
lbl41:
        // 2 sources

        if (v3 != null) return (boolean)v0;
        if (v0 != 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block36: {
            block38: {
                block35: {
                    block34: {
                        block37: {
                            block32: {
                                block33: {
                                    var2_2 = (Long)var1_1[0];
                                    var2_2 = FOVPacketHelper.cb ^ var2_2;
                                    var4_3 = ZkmStringPool.a("r", (long)9149820687413535838L, (long)var2_2);
                                    
                                    v0 = this;
                                    if (var4_3 != null) break block32;
                                
                                    {
                                        if (v0.s.a() != ForceMode3.Auto) break block33;
                                        if (this.ae.isEmpty()) break block33;
                                    }
                                    v6 = FOVPacketHelper.l.player.onGround();
                                    if (var2_2 < 0L) break block37;
                                    if (v6) break block38;
                                }
                                v0 = this;
                            }
                            
                            if (var4_3 != null) break block34;
                            v6 = v0.ar;
                        
                        }
                        
                        if (!v6) break block35;
                        FOVPacketHelper.l.options.keyJump.setDown(false);
                        v0 = this;
                    
                    }
                    v0.ar = false;
                }
                return;
            }
            
            if (this.D.a() == VanillaDynamicMode.Vanilla) {
            }
            ** GOTO lbl-1000
        
            {
                cfr_temp_0 = FOVPacketHelper.l.player.getAttackStrengthScale((float)this.E.a(new Object[0]).intValue()) - 1.0f;
                ** if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1)) < 0) goto lbl-1000
            }
lbl-1000:
            // 2 sources

            {
                v11 = true;
                ** GOTO lbl65
            }
lbl-1000:
            // 1 sources

            {
                v11 = false;
            }
lbl65:
            // 2 sources

            var5_4 = v11;
            
            
            if (!var5_4) break block36;
        
            FOVPacketHelper.l.options.keyJump.setDown(true);
        
            this.ar = true;
        }
    }

    public void b(Object[] objectArray) {
        this.ap = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block6: {
            block5: {
                FOVPacketHelper fOVPacketHelper;
                long l = (Long)objectArray[0];
                long l2 = (l = cb ^ l) ^ 0x7158DC333D35L;
                this.ae = new CopyOnWriteArrayList();
                this.af = null;
                this.ai = null;
                CallSite callSite = ZkmStringPool.a("r", (long)-5451367750014128388L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                this.d.b(objectArray2);
                fOVPacketHelper = this;
                if (callSite != null) break block5;
            
                {
                    if (!fOVPacketHelper.ar) break block6;
                }
                FOVPacketHelper.l.options.keyJump.setDown(false);
                fOVPacketHelper = this;
            }
            fOVPacketHelper.ar = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        FOVPacketHelper fOVPacketHelper;
        long l;
        block26: {
            block27: {
                block28: {
                    int n;
                    boolean bl;
                    long l2 = (Long)objectArray[0];
                    long l3 = l2 = cb ^ l2;
                    long l4 = l3 ^ 0x43F21C183FEEL;
                    l = l3 ^ 0xEE5B819F8C5L;
                    long l5 = l3 ^ 0x6737338062E9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-733648904286015627L, (long)l2);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-767995888977103107L, (long)l2);
                    CallSite callSite2 = callSite;
                    
                    fOVPacketHelper = this;
                    if (callSite2 != null) break block26;
                
                    {
                        if (fOVPacketHelper.ak == -1) break block27;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        bl = ClientComponent80.a(objectArray3);
                    }
                    if (!bl) break block28;
                    
                    
                    if (FOVPacketHelper.l.player.getInventory().getSelectedSlot() == this.ak) break block28;
                
                
                    {
                        n = this.ak;
                    }
                    
                    if (n < 0) break block28;
                
                    {
                        if (this.ak > 8) break block28;
                    }
                    ((KeyBindingAccessor)FOVPacketHelper.l.options.keyHotbarSlots[this.ak]).setClickCount(1);
                }
                this.ak = -1;
            }
            fOVPacketHelper = this;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = fOVPacketHelper.a;
        ClientComponent124.a(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        CallSite callSite;
        long l = (Long)objectArray[0];
        long l2 = (l = cb ^ l) ^ 0x2427734BAF04L;
        int n = 0;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-8478981197367471888L, (long)l);
        do {
            block9: {
                block10: {
                    if (n >= false) return -1;
                    Item item = FOVPacketHelper.l.player.getInventory().getItem(n).getItem();
                    
                    callSite = callSite2;
                    if (l <= 0L) continue;
                    if (callSite != null) break block9;
                
                    {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = item;
                        objectArray2[0] = l2;
                        Object object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8441246210140797593L, (long)l);
                        if (callSite2 != null) return object;
                        if (object == 0) break block10;
                        return n;
                    }
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite == null);
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        block62: {
            block60: {
                block61: {
                    var3_2 = (Long)var1_1[0];
                    var2_3 = (Boolean)var1_1[1];
                    v0 = var3_2 = FOVPacketHelper.cb ^ var3_2;
                    var5_4 = v0 ^ 89722051619866L;
                    var7_5 = v0 ^ 60681802649361L;
                    var9_6 = v0 ^ 31394852121393L;
                    var11_7 = v0 ^ 29038040680376L;
                    var13_8 = ZkmStringPool.a("r", (long)2748775072724860033L, (long)var3_2);
                    
                    v1 = this.p.a();
                
                    {
                        if (v1) break block60;
                        if (this.ak == -1) return;
                    }
                    v6 = new Object[1];
                    v6[0] = var5_4;
                    v7 = ClientComponent80.a(v6);
                    
                    
                    if (!v7) break block61;
                
                
                    {
                        v11 = FOVPacketHelper.l.player.getInventory().getSelectedSlot();
                    }
                    
                    if (v11 == this.ak) break block61;
                    v12 = FOVPacketHelper.l;
                
                    ((KeyBindingAccessor)v12.options.keyHotbarSlots[this.ak]).setClickCount(1);
                }
                this.ak = -1;
                v14 = new Object[2];
                v14[1] = var9_6;
                v14[0] = this.a;
                ClientComponent124.a(v14);
                return;
            }
            v15 = new Object[1];
            v15[0] = var5_4;
            
            if (!ClientComponent80.a(v15)) {
                return;
            }
        
            
            if (var2_3) {
            }
            ** GOTO lbl106
        
            v18 = new Object[1];
            v18[0] = var7_5;
            var14_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)2846826561780910382L, (long)var3_2);
            
            if (var14_9 == -1) {
                return;
            }
        
            
            v20 = this.ak;
            v21 = -1;
        
            
            if (v20 == v21) {
                this.ak = FOVPacketHelper.l.player.getInventory().getSelectedSlot();
            }
        
            v24 = new Object[4];
            v24[3] = (int)var14_9;
            v24[2] = var11_7;
            v24[1] = 23;
            v24[0] = this.a;
            ClientComponent124.a(v24);
            
            return;
lbl106:
            // 1 sources

            v25 = this.q.a();
        
            
            if (!v25) {
                return;
            }
        
            
            v28 = -1;
        
            {
                if (this.ak == v28) return;
                v32 = FOVPacketHelper.l.player.getInventory().getSelectedSlot();
            }
            
            if (v32 == this.ak) break block62;
        
            {
                v35 = this.ak;
            }
            
            if (v35 < 0) break block62;
        
            {
                if (this.ak > 8) break block62;
            }
            ((KeyBindingAccessor)FOVPacketHelper.l.options.keyHotbarSlots[this.ak]).setClickCount(1);
        }
        v39 = new Object[2];
        v39[1] = var9_6;
        v39[0] = this.a;
        ClientComponent124.a(v39);
        this.ak = -1;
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
    
        return (NCPGrimMode3)this.a.y.a();
    }

    /*
     * Exception decompiling
     */
    public void f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [81[CATCHBLOCK], 80[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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
    public void g(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        block10: {
            l2 = (Long)objectArray[0];
            ModuleState12 moduleState12 = (ModuleState12)objectArray[1];
            l = (l2 = cb ^ l2) ^ 0x1ACE256DCABFL;
            callSite = ZkmStringPool.a("r", (long)-3552628355744639978L, (long)l2);
            
            object = moduleState12.d instanceof DeathScreen;
            if (callSite != null) break block10;
        
            {
                if (!object) return;
            }
            object = this.R.a();
        }
        
        if (callSite != null) return;
    
        {
            if (!object) return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-3667281489037754497L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] var1_1) {
        block31: {
            block30: {
                block29: {
                    block28: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (ModuleState10)var1_1[1];
                        v0 = var3_2 = FOVPacketHelper.cb ^ var3_2;
                        var5_4 = v0 ^ 116547994405081L;
                        var7_5 = v0 ^ 63376173205227L;
                        var11_6 = var2_3.c;
                        var9_7 = ZkmStringPool.a("r", (long)-9014337041361856446L, (long)var3_2);
                        
                        v1 = var11_6;
                        if (var9_7 != null) break block28;
                    
                        {
                            if (v1 instanceof ClientboundPlayerPositionPacket == false) return;
                        }
                        v1 = var11_6;
                    }
                    var10_8 = (ClientboundPlayerPositionPacket)v1;
                    
                    v4 /* !! */  = this.S.a().booleanValue();
                    v5 = var9_7;
                    if (var3_2 > 0L) {
                        if (v5 != null) break block29;
                    }
                    ** GOTO lbl43
                
                    {
                        if (v4 /* !! */  == 0) return;
                    }
                    v8 = new Object[1];
                    v8[0] = var5_4;
                    v4 /* !! */  = (int)ClientComponent80.a(v8);
                }
                
                v5 = var9_7;
lbl43:
                // 2 sources

                if (var3_2 > 0L) {
                    if (v5 != null) break block30;
                }
                ** GOTO lbl57
            
                {
                    if (v4 /* !! */  == 0) return;
                }
                v4 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)var10_8, (long)-9174419479569560270L, (long)var3_2).contains(Relative.X);
            }
            
            v5 = var9_7;
lbl57:
            // 2 sources

            if (var3_2 > 0L) {
                if (v5 != null) break block31;
            }
            ** GOTO lbl72
        
            {
                if (v4 /* !! */  == 0) return;
            }
            cfr_temp_0 = FOVPacketHelper.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)var10_8, (long)-9044543704388005930L, (long)var3_2).position()) - Options.x.I.a(new Object[0]);
            v4 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        }
        
        v5 = var9_7;
lbl72:
        // 2 sources

        if (v5 != null) return;
    
        {
            if (v4 /* !! */  <= 0) return;
        }
        v15 = new Object[2];
        v15[1] = var7_5;
        v15[0] = false;
        v4 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v15, (long)-9129058644956105941L, (long)var3_2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        block127: {
            block141: {
                block143: {
                    block144: {
                        block142: {
                            block140: {
                                block138: {
                                    block139: {
                                        block131: {
                                            block132: {
                                                block130: {
                                                    block133: {
                                                        block137: {
                                                            block136: {
                                                                block134: {
                                                                    block135: {
                                                                        block129: {
                                                                            block128: {
                                                                                block126: {
                                                                                    block125: {
                                                                                        block123: {
                                                                                            block124: {
                                                                                                block121: {
                                                                                                    block122: {
                                                                                                        var3_2 = (Long)var1_1[0];
                                                                                                        var2_3 = (ClientComponent8)var1_1[1];
                                                                                                        v0 = var3_2 = FOVPacketHelper.cb ^ var3_2;
                                                                                                        var5_4 = v0 ^ 46339077490887L;
                                                                                                        var7_5 = v0 ^ 130388813285305L;
                                                                                                        var9_6 = v0 ^ 55273061072737L;
                                                                                                        var11_7 = v0 ^ 37436333400255L;
                                                                                                        var13_8 = v0 ^ 58724697109004L;
                                                                                                        var15_9 = v0 ^ 5030403409694L;
                                                                                                        var17_10 = ZkmStringPool.a("r", (long)-2928313058276389384L, (long)var3_2);
                                                                                                        
                                                                                                        if (FOVPacketHelper.l.gui.screen() != null) {
                                                                                                            return;
                                                                                                        }
                                                                                                    
                                                                                                        
                                                                                                        v2 /* !! */  = this.o.a();
                                                                                                        if (var17_10 != null) break block121;
                                                                                                        if (!v2 /* !! */ ) break block122;
                                                                                                        ** GOTO lbl27
                                                                                                    
                                                                                                    }
                                                                                                    v2 /* !! */  = this.r.a();
                                                                                                }
                                                                                                
                                                                                                v5 = var17_10;
lbl51:
                                                                                                // 2 sources

                                                                                                if (v5 != null) break block123;
                                                                                                if (!v2 /* !! */ ) break block124;
                                                                                                ** GOTO lbl57
                                                                                            
                                                                                            }
                                                                                            
                                                                                            v11 = this;
                                                                                            if (var17_10 != null) break block125;
                                                                                            v2 /* !! */  = v11.ap;
                                                                                        
                                                                                        }
                                                                                        
                                                                                        if (!v2 /* !! */ ) break block126;
                                                                                        v13 = new Object[1];
                                                                                        v13[0] = var9_6;
                                                                                        this.c.a(v13);
                                                                                        v11 = this;
                                                                                    
                                                                                    }
                                                                                    v11.ap = false;
                                                                                }
                                                                                var18_11 = new ArrayList<E>();
                                                                                
                                                                                if (var3_2 > 0L) {
                                                                                    v15 = this;
                                                                                    if (var17_10 != null) break block127;
                                                                                    var23_12 = var18_11;
                                                                                    var22_13 = this;
                                                                                    v15.ae.stream().filter((Predicate<Pair>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(com.mojang.datafixers.util.Pair ), (Lcom/mojang/datafixers/util/Pair;)Z)((FOVPacketHelper)this)).forEach((Consumer<Pair>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onInteract$1(java.util.ArrayList com.mojang.datafixers.util.Pair ), (Lcom/mojang/datafixers/util/Pair;)V)((FOVPacketHelper)var22_13, var23_12));
                                                                                }
                                                                                if (var2_3.f(new Object[0])) ** GOTO lbl406
                                                                                ** GOTO lbl104
                                                                            
                                                                            }
                                                                            
                                                                            v18 = var17_10;
lbl126:
                                                                            // 2 sources

                                                                            if (v18 != null) break block129;
                                                                            if (v17) {
                                                                                return;
                                                                            }
                                                                        
                                                                            v17 = false;
                                                                        }
                                                                        var19_14 = v17;
                                                                        
                                                                        if (var17_10 != null) break block130;
                                                                        if (var18_11.isEmpty()) ** GOTO lbl248
                                                                        ** GOTO lbl142
                                                                    
                                                                        var20_15 = var18_11.iterator();
                                                                        
                                                                        if (!var20_15.hasNext()) break block133;
                                                                        ** GOTO lbl170
                                                                    
                                                                        var21_16 = (Pair)v30;
                                                                        
                                                                        v32 = this;
                                                                        if (var3_2 >= 0L) {
                                                                            v33 = new Object[4];
                                                                            v33[3] = var2_3;
                                                                            v33[2] = this.c;
                                                                            v33[1] = var7_5;
                                                                            v33[0] = FOVPacketHelper.l.options.keyAttack;
                                                                            if (ZkmStringPool.a("\u00fd", (Object)v32, (Object)v33, (long)-2919168976751312128L, (long)var3_2) == false) return;
                                                                        }
                                                                        ** GOTO lbl193
                                                                    
                                                                        var19_14 = true;
                                                                        
                                                                        v32 = this;
lbl193:
                                                                        // 2 sources

                                                                        v35 /* !! */  = var17_10;
                                                                        if (var3_2 <= 0L) break block134;
                                                                        if (v35 /* !! */  != null) break block135;
                                                                        if (v32.ai == null) ** GOTO lbl208
                                                                        ** GOTO lbl201
                                                                    
                                                                    }
                                                                    v35 /* !! */  = var21_16.getFirst();
                                                                }
                                                                v32.af = (Entity)v35 /* !! */ ;
                                                            }
                                                            
                                                            this.ag.a(new Object[0]);
                                                            this.j.e(new Object[0]);
lbl221:
                                                            // 2 sources

                                                            v39 = Math.random();
                                                            if (var3_2 <= 0L) break block137;
                                                            if (!(v39 < this.k.a(new Object[0]))) break block133;
                                                            ** GOTO lbl228
                                                        
                                                        }
                                                        
                                                        v42 = var17_10;
                                                        if (var3_2 >= 0L) {
                                                            if (v42 != null) {
                                                                return;
                                                            }
                                                        }
                                                        ** GOTO lbl247
                                                    
                                                    }
                                                    
                                                    if (var3_2 < 0L) break block130;
                                                    v42 = var17_10;
lbl247:
                                                    // 2 sources

                                                    if (v42 == null) break block132;
lbl248:
                                                    // 2 sources

                                                    this.al.a(new Object[0]);
                                                
                                                }
                                                this.an = (long)(this.K.e(new Object[0]) * 50.0);
                                            }
                                            v25 /* !! */  = var19_14;
                                        }
                                        
                                        v26 = var17_10;
lbl259:
                                        // 2 sources

                                        if (v26 != null) break block138;
                                        if (v25 /* !! */ ) break block139;
                                        ** GOTO lbl265
                                    
                                        var19_14 = true;
                                    }
                                    v25 /* !! */  = var19_14;
                                }
                                
                                v56 = var17_10;
lbl335:
                                // 2 sources

                                if (v56 != null) break block140;
                                if (v25 /* !! */ ) break block141;
                                ** GOTO lbl341
                            
                            }
                            if (!v25 /* !! */ ) break block141;
                            v60 = this;
                        }
                        
                        v64 = new Object[1];
                        v61 = v64;
                        v64[0] = var11_7;
lbl363:
                        // 2 sources

                        v65 = ZkmStringPool.a("\u00fd", (Object)v60, (Object)v61, (long)-2891635765313851986L, (long)var3_2);
                        v66 = GhostRotations.x.O;
                        if (var17_10 != null) break block143;
                        if (v66 == null) break block144;
                        ** GOTO lbl371
                    
                    }
                    v66 = new ClientComponent11((Entity)FOVPacketHelper.l.player);
                }
                v69 = new Object[4];
                v69[3] = false;
                v69[2] = var5_4;
                v69[1] = v66;
                v69[0] = (double)v65;
                var20_15 = ClientComponent94.a(v69);
                
                v70 /* !! */  = var20_15 instanceof VectorHelper16;
                if (var17_10 != null || !v70 /* !! */ ) break block141;
                ** GOTO lbl393
            
            }
            
            if (var17_10 == null) return;
lbl406:
            // 3 sources

            v15 = this;
        
        }
        v75 = new Object[1];
        v75[0] = var9_6;
        v15.c.a(v75);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        block19: {
            FOVPacketHelper fOVPacketHelper;
            CallSite callSite;
            long l;
            RenderHelper renderHelper;
            long l2;
            block20: {
                l2 = (Long)objectArray[0];
                renderHelper = (RenderHelper)objectArray[1];
                long l3 = l2 = cb ^ l2;
                l = l3 ^ 0x549D14CA32B7L;
                long l4 = l3 ^ 0x17267C1ACF3AL;
                callSite = ZkmStringPool.a("r", (long)-6955640864114866724L, (long)l2);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 2500.0;
                objectArray2[0] = l4;
                if (this.ag.a(objectArray2)) break block19;
            
                {
                    if (GhostRotations.x.O == null) break block19;
                    fOVPacketHelper = this;
                    if (callSite != null) break block20;
                }
                if (fOVPacketHelper.af == null) break block19;
                fOVPacketHelper = this;
            }
            if (fOVPacketHelper.e.a().booleanValue()) {
                AABB aABB;
                block21: {
                    double d = Mth.lerp((double)renderHelper.e, (double)this.af.xOld, (double)this.af.getX()) - this.af.getX();
                    double d2 = Mth.lerp((double)renderHelper.e, (double)this.af.yOld, (double)this.af.getY()) - this.af.getY();
                    double d3 = Mth.lerp((double)renderHelper.e, (double)this.af.zOld, (double)this.af.getZ()) - this.af.getZ();
                    AABB aABB2 = this.af.getBoundingBox();
                    
                    aABB = aABB2;
                    if (callSite != null) break block21;
                
                    {
                        if (aABB == null) break block19;
                    }
                    aABB = new AABB(d + aABB2.minX, d2 + aABB2.minY, d3 + aABB2.minZ, d + aABB2.maxX, d2 + aABB2.maxY, d3 + aABB2.maxZ);
                }
                AABB aABB3 = aABB;
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = 0;
                objectArray3[5] = Float.valueOf(this.g.a(new Object[0]).floatValue());
                objectArray3[4] = LinesTrianglesMode2.Full;
                objectArray3[3] = this.f.a(new Object[0]);
                objectArray3[2] = l;
                objectArray3[1] = aABB3;
                objectArray3[0] = renderHelper;
                this.h.k(objectArray3);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        int n;
        KeyMapping keyMapping = (KeyMapping)objectArray[0];
        long l = (Long)objectArray[1];
        DoubleState doubleState = (DoubleState)objectArray[2];
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[3];
        long l2 = l = cb ^ l;
        long l3 = l2 ^ 0x185F6830C5DFL;
        long l4 = l2 ^ 0xCF98A0B2ADEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        int n2 = doubleState.a(objectArray2);
        CallSite callSite = ZkmStringPool.a("r", (long)-899087472873150175L, (long)l);
        
        n = n2;
        if (callSite != null) return n != 0;
    
        {
            if (n <= 0) return 0 != 0;
            if (((KeyBindingAccessor)keyMapping).getClickCount() != 0) return 0 != 0;
        }
        ((KeyBindingAccessor)keyMapping).setClickCount(n2);
        clientComponent8.a(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = n2;
        this.d.a(objectArray3);
        return true;
    }

    /*
     * Exception decompiling
     */
    private Vec3 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [29[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
    private boolean f(Object[] var1_1) {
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
    private boolean g(Object[] objectArray) {
        boolean bl;
        Entity entity;
        long l;
        block40: {
            boolean bl2;
            CallSite callSite;
            block39: {
                l = (Long)objectArray[0];
                entity = (Entity)objectArray[1];
                l = cb ^ l;
                callSite = ZkmStringPool.a("r", (long)-5239163263520920082L, (long)l);
                
                bl2 = FOVPacketHelper.l.player.getMainHandItem().getItem() instanceof AxeItem;
                if (callSite != null) break block39;
            
                {
                    if (bl2) break block40;
                }
                bl2 = this.Q.a();
            }
            
            if (callSite != null) return bl2;
        
            {
                if (bl2) return true;
                if (!(entity instanceof LivingEntity)) return true;
            }
            if (!((LivingEntity)entity).isBlocking()) return true;
            return false;
        }
        
        if (l >= 0L) {
            if (this.P.a() != AlwaysMode2.On) return true;
        }
    
        {
            if (!(entity instanceof Player)) return true;
        }
        Player player = (Player)entity;
        
        bl = player.getOffhandItem().getItem() instanceof ShieldItem;
    
        {
            if (!bl) return true;
            if (player.isBlocking()) return true;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType entityType2;
        EntityType entityType3;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block28: {
            block27: {
                block26: {
                    long l4 = l3 = cb ^ 0x65FEAEF32AB2L;
                    l2 = l4 ^ 0x7D065DF0CBFBL;
                    l = l4 ^ 0xB1F30E304CCL;
                    callSite = ZkmStringPool.a("r", (long)1150041469080737105L, (long)l3);
                    
                    entityType3 = entityType;
                    entityType2 = EntityTypes.PLAYER;
                    if (callSite != null) break block26;
                
                    {
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.VILLAGER;
                }
                
                if (callSite != null) break block27;
            
                {
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.FIREBALL;
            }
            
            if (callSite != null) break block28;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.SHULKER_BULLET;
        }
        if (entityType3 == entityType2) return true;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        bl = EntityHelper15.c(objectArray);
        if (callSite != null) return bl;
    
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = entityType;
            if (!EntityHelper15.d(objectArray)) return false;
        }
        return true;
    }

    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = cb ^ l) ^ 0xF9B3A3D5231L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.ad.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block207: {
            block205: {
                block206: {
                    block203: {
                        block204: {
                            block201: {
                                block202: {
                                    block191: {
                                        block192: {
                                            block199: {
                                                block200: {
                                                    block197: {
                                                        block198: {
                                                            block195: {
                                                                block196: {
                                                                    block193: {
                                                                        block194: {
                                                                            block189: {
                                                                                block190: {
                                                                                    block181: {
                                                                                        block182: {
                                                                                            block188: {
                                                                                                block186: {
                                                                                                    block187: {
                                                                                                        block184: {
                                                                                                            block185: {
                                                                                                                block183: {
                                                                                                                    block173: {
                                                                                                                        block174: {
                                                                                                                            block208: {
                                                                                                                                block179: {
                                                                                                                                    block180: {
                                                                                                                                        block177: {
                                                                                                                                            block178: {
                                                                                                                                                block175: {
                                                                                                                                                    block176: {
                                                                                                                                                        block171: {
                                                                                                                                                            block172: {
                                                                                                                                                                block169: {
                                                                                                                                                                    block170: {
                                                                                                                                                                        block167: {
                                                                                                                                                                            block168: {
                                                                                                                                                                                var4_2 = (Entity)var1_1[0];
                                                                                                                                                                                var2_3 = (Long)var1_1[1];
                                                                                                                                                                                v0 = var2_3 = FOVPacketHelper.cb ^ var2_3;
                                                                                                                                                                                var5_4 = v0 ^ 102921841609136L;
                                                                                                                                                                                var7_5 = v0 ^ 100182540059516L;
                                                                                                                                                                                var9_6 = v0 ^ 91066748993448L;
                                                                                                                                                                                var11_7 = v0 ^ 55120709175159L;
                                                                                                                                                                                var13_8 = v0 ^ 130526002438018L;
                                                                                                                                                                                var15_9 = v0 ^ 38650533155842L;
                                                                                                                                                                                var17_10 = v0 ^ 41482639062525L;
                                                                                                                                                                                var19_11 = v0 ^ 21842191395797L;
                                                                                                                                                                                var21_12 = ZkmStringPool.a("r", (long)5867302726463179720L, (long)var2_3);
                                                                                                                                                                                
                                                                                                                                                                                v1 = new Object[2];
                                                                                                                                                                                v1[1] = var4_2;
                                                                                                                                                                                v1[0] = var5_4;
                                                                                                                                                                                v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)5772325833355644847L, (long)var2_3);
                                                                                                                                                                                if (var21_12 != null) break block167;
                                                                                                                                                                            
                                                                                                                                                                                {
                                                                                                                                                                                    if (v2 /* !! */  != false) break block168;
                                                                                                                                                                                    return false;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v2 /* !! */  = (CallSite)var4_2.isSpectator();
                                                                                                                                                                        }
                                                                                                                                                                        
                                                                                                                                                                        v5 = var21_12;
                                                                                                                                                                        if (var2_3 > 0L) {
                                                                                                                                                                            if (v5 != null) break block169;
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl51
                                                                                                                                                                    
                                                                                                                                                                        {
                                                                                                                                                                            if (v2 /* !! */  == false) break block170;
                                                                                                                                                                            return false;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v2 /* !! */  = (CallSite)(var4_2 instanceof Creaking);
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v5 = var21_12;
lbl51:
                                                                                                                                                                // 2 sources

                                                                                                                                                                if (v5 != null) break block171;
                                                                                                                                                                if (v2 /* !! */  == false) break block172;
                                                                                                                                                            
                                                                                                                                                                var22_13 = (Creaking)var4_2;
                                                                                                                                                                
                                                                                                                                                                v2 /* !! */  = (CallSite)var22_13.isHeartBound();
                                                                                                                                                                v9 = var21_12;
                                                                                                                                                                if (var2_3 >= 0L) {
                                                                                                                                                                    if (v9 != null) break block171;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl76
                                                                                                                                                            
                                                                                                                                                                {
                                                                                                                                                                    if (v2 /* !! */  == false) break block172;
                                                                                                                                                                    return false;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            v2 /* !! */  = (CallSite)this.U.a();
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v9 = var21_12;
lbl76:
                                                                                                                                                        // 2 sources

                                                                                                                                                        if (var2_3 > 0L) {
                                                                                                                                                            if (v9 != null) break block173;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl190
                                                                                                                                                    
                                                                                                                                                        {
                                                                                                                                                            if (v2 /* !! */  == false) break block174;
                                                                                                                                                            v18 = var4_2 instanceof Player;
                                                                                                                                                            if (var21_12 != null) return v18;
                                                                                                                                                        }
                                                                                                                                                        if (!v18) break block208;
                                                                                                                                                        v19 = var4_2;
                                                                                                                                                        if (var2_3 > 0L) {
                                                                                                                                                            if (v19 == FOVPacketHelper.l.player) {
                                                                                                                                                                return false;
                                                                                                                                                            }
                                                                                                                                                            v19 = var4_2;
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v20 /* !! */  = v19 instanceof RemotePlayerSubclass;
                                                                                                                                                        v21 = var21_12;
                                                                                                                                                        if (var2_3 > 0L) {
                                                                                                                                                            if (v21 != null) break block175;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl129
                                                                                                                                                    
                                                                                                                                                        {
                                                                                                                                                            if (!v20 /* !! */ ) break block176;
                                                                                                                                                            return false;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v24 = new Object[2];
                                                                                                                                                    v24[1] = var19_11;
                                                                                                                                                    v24[0] = EntityTypes.PLAYER;
                                                                                                                                                    v20 /* !! */  = this.ad.i(v24);
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                v21 = var21_12;
lbl129:
                                                                                                                                                // 2 sources

                                                                                                                                                if (var2_3 >= 0L) {
                                                                                                                                                    if (v21 != null) break block177;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl149
                                                                                                                                            
                                                                                                                                                {
                                                                                                                                                    if (v20 /* !! */ ) break block178;
                                                                                                                                                    return false;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v27 = new Object[2];
                                                                                                                                            v27[1] = var9_6;
                                                                                                                                            v27[0] = var4_2;
                                                                                                                                            v20 /* !! */  = ZkmStringPool.a("r", (Object)v27, (long)6047994332224005963L, (long)var2_3);
                                                                                                                                        }
                                                                                                                                        
                                                                                                                                        v21 = var21_12;
lbl149:
                                                                                                                                        // 2 sources

                                                                                                                                        if (var2_3 >= 0L) {
                                                                                                                                            if (v21 != null) break block179;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl169
                                                                                                                                    
                                                                                                                                        {
                                                                                                                                            if (!v20 /* !! */ ) break block180;
                                                                                                                                            return this.W.a();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v30 = new Object[2];
                                                                                                                                    v30[1] = var4_2;
                                                                                                                                    v30[0] = var13_8;
                                                                                                                                    v20 /* !! */  = ZkmStringPool.a("r", (Object)v30, (long)5785505496266564328L, (long)var2_3);
                                                                                                                                }
                                                                                                                                
                                                                                                                                v21 = var21_12;
lbl169:
                                                                                                                                // 2 sources

                                                                                                                                if (v21 != null) return v20 /* !! */ ;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (v20 /* !! */  == false) return true;
                                                                                                                                    return false;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v33 = new Object[2];
                                                                                                                            v33[1] = var19_11;
                                                                                                                            v33[0] = var4_2.getType();
                                                                                                                            v18 = this.ad.i(v33);
                                                                                                                            return v18;
                                                                                                                        }
                                                                                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof Player);
                                                                                                                    }
                                                                                                                    
                                                                                                                    v9 = var21_12;
lbl190:
                                                                                                                    // 2 sources

                                                                                                                    if (var2_3 > 0L) {
                                                                                                                        if (v9 != null) break block181;
                                                                                                                    }
                                                                                                                    ** GOTO lbl272
                                                                                                                
                                                                                                                    {
                                                                                                                        if (v2 /* !! */  == false) break block182;
                                                                                                                        v38 = var4_2;
                                                                                                                        if (var2_3 < 0L || var21_12 != null) break block183;
                                                                                                                    }
                                                                                                                    if (v38 == FOVPacketHelper.l.player) {
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                    v38 = var4_2;
                                                                                                                }
                                                                                                                
                                                                                                                v39 /* !! */  = v38 instanceof RemotePlayerSubclass;
                                                                                                                v40 = var21_12;
                                                                                                                if (var2_3 > 0L) {
                                                                                                                    if (v40 != null) break block184;
                                                                                                                }
                                                                                                                ** GOTO lbl235
                                                                                                            
                                                                                                                {
                                                                                                                    if (!v39 /* !! */ ) break block185;
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            v43 = new Object[2];
                                                                                                            v43[1] = var9_6;
                                                                                                            v43[0] = var4_2;
                                                                                                            v39 /* !! */  = ZkmStringPool.a("r", (Object)v43, (long)6047994332224005963L, (long)var2_3);
                                                                                                        }
                                                                                                        
                                                                                                        v40 = var21_12;
lbl235:
                                                                                                        // 2 sources

                                                                                                        if (var2_3 >= 0L) {
                                                                                                            if (v40 != null) break block186;
                                                                                                        }
                                                                                                        ** GOTO lbl255
                                                                                                    
                                                                                                        {
                                                                                                            if (!v39 /* !! */ ) break block187;
                                                                                                            return this.W.a();
                                                                                                        }
                                                                                                    }
                                                                                                    v46 = new Object[2];
                                                                                                    v46[1] = var4_2;
                                                                                                    v46[0] = var13_8;
                                                                                                    v39 /* !! */  = ZkmStringPool.a("r", (Object)v46, (long)5785505496266564328L, (long)var2_3);
                                                                                                }
                                                                                                
                                                                                                v40 = var21_12;
lbl255:
                                                                                                // 2 sources

                                                                                                if (v40 != null) return v39 /* !! */ ;
                                                                                            
                                                                                                {
                                                                                                    if (!v39 /* !! */ ) break block188;
                                                                                                    return false;
                                                                                                }
                                                                                            }
                                                                                            v39 /* !! */  = this.V.a();
                                                                                            return v39 /* !! */ ;
                                                                                        }
                                                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof Villager);
                                                                                    }
                                                                                    
                                                                                    v9 = var21_12;
lbl272:
                                                                                    // 2 sources

                                                                                    if (var2_3 >= 0L) {
                                                                                        if (v9 != null) break block189;
                                                                                    }
                                                                                    ** GOTO lbl288
                                                                                
                                                                                    {
                                                                                        if (v2 /* !! */  == false) break block190;
                                                                                        return this.X.a();
                                                                                    }
                                                                                }
                                                                                v2 /* !! */  = (CallSite)this.aa.a();
                                                                            }
                                                                            
                                                                            v9 = var21_12;
lbl288:
                                                                            // 2 sources

                                                                            if (v9 != null) break block191;
                                                                        
                                                                            {
                                                                                if (v2 /* !! */  != false) break block192;
                                                                                v2 /* !! */  = (CallSite)(var4_2 instanceof ZombifiedPiglin);
                                                                                if (var21_12 != null) break block193;
                                                                            }
                                                                            if (v2 /* !! */  == false) break block194;
                                                                            var22_13 = (ZombifiedPiglin)var4_2;
                                                                            
                                                                            v54 = new Object[2];
                                                                            v54[1] = var15_9;
                                                                            v54[0] = var22_13;
                                                                            v2 /* !! */  = (CallSite)ClientComponent85.b(v54);
                                                                            v55 = var21_12;
                                                                            if (var2_3 > 0L) {
                                                                                if (v55 != null) break block193;
                                                                            }
                                                                            ** GOTO lbl326
                                                                        
                                                                            {
                                                                                if (v2 /* !! */  != false) break block194;
                                                                                return false;
                                                                            }
                                                                        }
                                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof EnderMan);
                                                                    }
                                                                    
                                                                    v55 = var21_12;
lbl326:
                                                                    // 2 sources

                                                                    if (v55 != null) break block195;
                                                                    if (v2 /* !! */  == false) break block196;
                                                                
                                                                    var22_13 = (EnderMan)var4_2;
                                                                    
                                                                    v2 /* !! */  = (CallSite)ClientComponent85.a(new Object[]{var22_13});
                                                                    v59 = var21_12;
                                                                    if (var2_3 > 0L) {
                                                                        if (v59 != null) break block195;
                                                                    }
                                                                    ** GOTO lbl351
                                                                
                                                                    {
                                                                        if (v2 /* !! */  != false) break block196;
                                                                        return false;
                                                                    }
                                                                }
                                                                v2 /* !! */  = (CallSite)(var4_2 instanceof IronGolem);
                                                            }
                                                            
                                                            v59 = var21_12;
lbl351:
                                                            // 2 sources

                                                            if (v59 != null) break block197;
                                                            if (v2 /* !! */  == false) break block198;
                                                        
                                                            var22_13 = (IronGolem)var4_2;
                                                            
                                                            v63 = new Object[2];
                                                            v63[1] = var22_13;
                                                            v63[0] = var17_10;
                                                            v2 /* !! */  = (CallSite)ClientComponent85.c(v63);
                                                            v64 = var21_12;
                                                            if (var2_3 >= 0L) {
                                                                if (v64 != null) break block197;
                                                            }
                                                            ** GOTO lbl380
                                                        
                                                            {
                                                                if (v2 /* !! */  != false) break block198;
                                                                return false;
                                                            }
                                                        }
                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof Wolf);
                                                    }
                                                    
                                                    v64 = var21_12;
lbl380:
                                                    // 2 sources

                                                    if (v64 != null) break block199;
                                                    if (v2 /* !! */  == false) break block200;
                                                
                                                    var22_13 = (Wolf)var4_2;
                                                    
                                                    v2 /* !! */  = (CallSite)ClientComponent85.d(new Object[]{var22_13});
                                                    v68 = var21_12;
                                                    if (var2_3 >= 0L) {
                                                        if (v68 != null) break block199;
                                                    }
                                                    ** GOTO lbl405
                                                
                                                    {
                                                        if (v2 /* !! */  != false) break block200;
                                                        return false;
                                                    }
                                                }
                                                v2 /* !! */  = (CallSite)(var4_2 instanceof Llama);
                                            }
                                            
                                            v68 = var21_12;
lbl405:
                                            // 2 sources

                                            if (v68 != null) break block191;
                                            if (v2 /* !! */  == false) break block192;
                                        
                                            var22_13 = (Llama)var4_2;
                                            
                                            v2 /* !! */  = (CallSite)var22_13.isAggressive();
                                            v72 = var21_12;
                                            if (var2_3 >= 0L) {
                                                if (v72 != null) break block191;
                                            }
                                            ** GOTO lbl430
                                        
                                            {
                                                if (v2 /* !! */  != false) break block192;
                                                return false;
                                            }
                                        }
                                        v2 /* !! */  = (CallSite)(var4_2 instanceof LargeFireball);
                                    }
                                    
                                    v72 = var21_12;
lbl430:
                                    // 2 sources

                                    if (var2_3 >= 0L) {
                                        if (v72 != null) break block201;
                                    }
                                    ** GOTO lbl446
                                
                                    {
                                        if (v2 /* !! */  == false) break block202;
                                        return this.ab.a();
                                    }
                                }
                                v2 /* !! */  = (CallSite)(var4_2 instanceof ShulkerBullet);
                            }
                            
                            v72 = var21_12;
lbl446:
                            // 2 sources

                            if (var2_3 >= 0L) {
                                if (v72 != null) break block203;
                            }
                            ** GOTO lbl466
                        
                            {
                                if (v2 /* !! */  == false) break block204;
                                return this.ac.a();
                            }
                        }
                        v79 = new Object[2];
                        v79[1] = var11_7;
                        v79[0] = var4_2;
                        v2 /* !! */  = (CallSite)EntityHelper15.a(v79);
                    }
                    
                    v72 = var21_12;
lbl466:
                    // 2 sources

                    if (var2_3 >= 0L) {
                        if (v72 != null) break block205;
                    }
                    ** GOTO lbl486
                
                    {
                        if (v2 /* !! */  == false) break block206;
                        return this.Y.a();
                    }
                }
                v82 = new Object[2];
                v82[1] = var7_5;
                v82[0] = var4_2;
                v2 /* !! */  = (CallSite)EntityHelper15.b(v82);
            }
            
            v72 = var21_12;
lbl486:
            // 2 sources

            if (v72 != null) return (boolean)v2 /* !! */ ;
        
            {
                if (v2 /* !! */  == false) break block207;
                return this.Z.a();
            }
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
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
            l2 = l4 ^ 0x3A476E69AFA8L;
            l = l4 ^ 0x23A9DA5EF226L;
            CallSite callSite = ZkmStringPool.a("r", (long)7595471380084159436L, (long)l3);
            
            if (this.u.a() != ClientServerMode2.Server) break block8;
        
            {
                clientComponent11 = GhostRotations.x.O;
                if (callSite != null) return clientComponent11;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BooleanState2 booleanState2 = (BooleanState2)objectArray[1];
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[2];
        l = cb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5380953529888526344L, (long)l);
        
        if (FOVPacketHelper.l.gui.screen() == null) return false;
    
        {
            boolean bl = booleanState2.a(new Object[0]);
            if (callSite != null) return bl;
            if (bl) return true;
        }
        if (GhostRotations.x.O == null) return true;
        booleanState2.a(new Object[]{clientComponent11});
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onInteract$1(ArrayList var1_1, Pair var2_2) {
        block37: {
            block36: {
                block34: {
                    block35: {
                        block33: {
                            v0 = var3_3 = FOVPacketHelper.cb ^ 9944085416884L;
                            var5_4 = v0 ^ 9373310316904L;
                            var7_5 = v0 ^ 752152910096L;
                            var10_6 = (Entity)var2_2.getFirst();
                            var9_7 = ZkmStringPool.a("r", (long)-1228453097457028009L, (long)var3_3);
                            var11_8 = (Vec3)var2_2.getSecond();
                            var12_9 = var11_8.distanceToSqr(FOVPacketHelper.l.player.getEyePosition());
                            
                            v1 = this.y.a();
                        
                            {
                                if (v1) ** GOTO lbl-1000
                            }
                            v4 = this.A.a();
                            
                            
                            if (!v4) ** GOTO lbl94
                        
                        
lbl-1000:
                            // 2 sources

                            {
                                if (GhostRotations.x.O != null) break block33;
                                return;
                            }
                        }
                        
                        v8 = new Object[1];
                        v8[0] = var7_5;
                        v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-1264954915844582399L, (long)var3_3);
                        v10 = this;
                    
                        {
                            if (v10.L.a() != SingleMultiMode.Single) break block34;
                        }
                        v13 = this;
                        
                        if (!v13.I.a().booleanValue()) break block35;
                        v14 = new ClientComponent11(((ClientPlayerEntityAccessor)FOVPacketHelper.l.player).getLastYawClient(), ((ClientPlayerEntityAccessor)FOVPacketHelper.l.player).getLastPitchClient());
                        break block36;
                    
                    }
                    v14 = GhostRotations.x.O;
                    break block36;
                }
                v16 = new Object[2];
                v16[1] = var11_8;
                v16[0] = FOVPacketHelper.l.player.getEyePosition();
                v14 = VectorHelper.a(v16);
            }
            v17 = new Object[4];
            v17[3] = false;
            v17[2] = var5_4;
            v17[1] = v14;
            v17[0] = (double)v9;
            var14_10 = ClientComponent94.a(v17);
            
            if (var14_10 == null) return;
        
            
            
            if (var14_10 instanceof EntityHitResult == false) return;
        
            v20 = var14_10;
        
            
            if (((EntityHitResult)v20).getEntity() == null) {
                return;
            }
        
            var10_6 = ((EntityHitResult)var14_10).getEntity();
            
            break block37;
lbl94:
            // 1 sources

            v23 = new Object[1];
            v23[0] = var7_5;
            v24 = new Object[1];
            v24[0] = var7_5;
            cfr_temp_0 = var12_9 - ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-1264954915844582399L, (long)var3_3) * ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-1264954915844582399L, (long)var3_3);
            v25 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        
            
            if (v25 > 0) {
                return;
            }
        
        }
        var1_1.add(Pair.of((Object)var10_6, (Object)var11_8));
    }

    private /* synthetic */ boolean lambda$onInteract$0(Pair pair) {
        long l = cb ^ 0x73CBD1ABF1E8L;
        long l2 = l ^ 0x22848E9F4085L;
        Object[] objectArray = new Object[2];
        objectArray[1] = (Entity)pair.getFirst();
        objectArray[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3002786021462019729L, (long)l);
    }

    private /* synthetic */ Boolean lambda$onRotate$5(ClientComponent11 clientComponent11) {
        long l = cb ^ 0x67602740E18DL;
        long l2 = l ^ 0x66ED0A39DB51L;
        Object[] objectArray = new Object[4];
        objectArray[3] = (boolean)this.A.a();
        objectArray[2] = l2;
        objectArray[1] = clientComponent11;
        objectArray[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4122144167662829682L, (long)l);
        return ClientComponent94.a(objectArray) instanceof EntityHitResult;
    }

    private /* synthetic */ Boolean lambda$onRotate$4(Pair pair) {
        double d;
        block2: {
            block3: {
                long l = cb ^ 0x21F8E17AC136L;
                long l2 = l ^ 0x285CB7199392L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1985664565168341291L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                double d2 = FOVPacketHelper.l.player.getEyePosition().distanceToSqr((Vec3)pair.getSecond()) - ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1948982459821187453L, (long)l) * ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1948982459821187453L, (long)l);
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != null) break block2;
                if (d <= 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    private /* synthetic */ Boolean lambda$onRotate$3(Pair pair) {
        boolean bl;
        long l = cb ^ 0x658F9E6FCAC9L;
        
        bl = pair.getFirst() != this.ai;
    
        return bl;
    }

    private /* synthetic */ Boolean lambda$onRotate$2(Pair pair) {
        Object object;
        block2: {
            block3: {
                long l = cb ^ 0xA6558949A30L;
                long l2 = l ^ 0x5B2A07A02B5DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4650060054154631725L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = (Entity)pair.getFirst();
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4788575812716586313L, (long)l);
                if (callSite != null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Boolean lambda$onRotate$1(Pair pair) {
        boolean bl;
        block5: {
            long l = cb ^ 0x55E428146F7BL;
            CallSite callSite = ZkmStringPool.a("r", (long)5349419313761734808L, (long)l);
            
            bl = pair.getFirst() instanceof LivingEntity;
            if (callSite != null) return bl;
        
            {
                if (!bl) break block5;
            }
            bl = ((LivingEntity)pair.getFirst()).isDeadOrDying();
            return bl;
        }
        bl = true;
        return bl;
    }

    private static /* synthetic */ boolean lambda$onRotate$0(Entity entity, Pair pair) {
        boolean bl;
        long l = cb ^ 0x7CF5A2D8F976L;
        
        bl = pair.getFirst() == entity;
    
        return bl;
    }

    static {
        long l = cb ^ 0x6B989D779E74L;
        gb = new HashMap(13);
        ZkmStringPool.a("r", null, (long)-4970440497968670591L, (long)l);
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

