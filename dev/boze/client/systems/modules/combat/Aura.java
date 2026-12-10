/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.creaking.Creaking
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.entity.projectile.ShulkerBullet
 *  net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.entity.vehicle.minecart.Minecart
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AboveMode;
import dev.boze.client.enums.AvgLastMode;
import dev.boze.client.enums.DistanceHealthMode4;
import dev.boze.client.enums.DynamicTickMode;
import dev.boze.client.enums.ForceMode3;
import dev.boze.client.enums.HighestLowestMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.SwordAxeMode2;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent110;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.misc.FakePlayer;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.EntityHelper15;
import dev.boze.client.utils.FOVPacketHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Aura
extends Module
implements ClientAccessor9 {
    public static final Aura x;
    public final ModeOption y;
    private final FOVPacketHelper z;
    public final ToggleOption A;
    public final ClientColorBindingImpl B;
    private final ValueSetting9 C;
    private final ClientComponent71 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ModeOption J;
    private final SliderOption K;
    private final SliderOption L;
    private final SliderOption M;
    private final ToggleOption N;
    public final ToggleOption O;
    public final ValueSetting9 P;
    private final ModeOption Q;
    private final ModeOption R;
    private final ModeOption S;
    private final ModeOption T;
    private final ValueSetting2 U;
    private final ModeOption V;
    private final ValueSetting2 W;
    private final ModeOption X;
    public final ValueSetting9 Y;
    private final ModeOption Z;
    private final ToggleOption aa;
    private final ToggleOption ab;
    private final ToggleOption ac;
    private final ToggleOption ad;
    private final ValueSetting4 ae;
    private final ToggleOption af;
    private final ToggleOption ag;
    private final ToggleOption ah;
    private final ToggleOption ai;
    private final ToggleOption aj;
    private final ToggleOption ak;
    private final ToggleOption al;
    private final ToggleOption am;
    private final ToggleOption an;
    private final ToggleOption ao;
    private final ToggleOption ap;
    private final ToggleOption aq;
    private final OptionBaseSubclass7 ar;
    private final LongState16 as;
    private final LongState16 at;
    private boolean au;
    private Entity av;
    private final LongState16 aw;
    private Entity ax;
    private float[] ay;
    private boolean az;
    private static final long bb;
    private static final Map fb;

    @Override
    public ModuleComponent1 a(Object[] objectArray) {
        return this.z;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Aura aura;
        CallSite callSite;
        long l;
        block29: {
            Object object;
            block28: {
                Aura aura2;
                long l2;
                block27: {
                    block25: {
                        block26: {
                            l = (Long)objectArray[0];
                            long l3 = l;
                            l2 = l3 ^ 0x460BEEF122CEL;
                            long l4 = l3 ^ 0x13089EC90B80L;
                            long l5 = l3 ^ 0x3BB113418660L;
                            callSite = ZkmStringPool.a("r", (long)-5954059634343004166L, (long)l);
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            object = this.z.a(objectArray2);
                            if (callSite != null) break block25;
                        
                            {
                                if (!object) break block26;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l5;
                            return (boolean)ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray3, (long)-5907021266917032727L, (long)l);
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                    }
                    
                    if (callSite != null) break block27;
                
                    {
                        if (!object) return false;
                    }
                    object = this.A.a();
                }
                
                if (callSite != null) break block28;
            
                {
                    if (!object) return false;
                    aura2 = this;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l2;
                object = aura2.D.a(objectArray4);
            }
            if (!object) return false;
            aura = this;
            
            if (callSite != null) break block29;
        
            {
                if (aura.av == null) return false;
            }
            aura = this;
        }
        
        boolean bl = aura.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (callSite != null) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        Aura aura;
        CallSite callSite;
        long l;
        block29: {
            Object object;
            block28: {
                Aura aura2;
                long l2;
                block27: {
                    block25: {
                        block26: {
                            l = (Long)objectArray[0];
                            long l3 = l;
                            l2 = l3 ^ 0x4905FFD882D5L;
                            long l4 = l3 ^ 0x1C068FE0AB9BL;
                            long l5 = l3 ^ 0x58D8C341E103L;
                            callSite = ZkmStringPool.a("r", (long)956418164811864033L, (long)l);
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            object = this.z.a(objectArray2);
                            if (callSite != null) break block25;
                        
                            {
                                if (!object) break block26;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l5;
                            return (boolean)ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray3, (long)1031018415719669052L, (long)l);
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                    }
                    
                    if (callSite != null) break block27;
                
                    {
                        if (!object) return false;
                    }
                    object = this.A.a();
                }
                
                if (callSite != null) break block28;
            
                {
                    if (!object) return false;
                    aura2 = this;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l2;
                object = aura2.D.a(objectArray4);
            }
            if (!object) return false;
            aura = this;
            
            if (callSite != null) break block29;
        
            {
                if (aura.av == null) return false;
            }
            aura = this;
        }
        
        boolean bl = aura.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        Aura aura;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7783503144878995104L, (long)l);
            
            aura = this;
            if (callSite != null) return aura.L.a(new Object[0]);
        
            if (aura.J.a() == AboveMode.Off) break block5;
            return this.K.a(new Object[0]);
        }
        aura = this;
        return aura.L.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double b(Object[] objectArray) {
        Aura aura;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-9006925772113503836L, (long)l);
            
            aura = this;
            if (callSite != null) return aura.M.a(new Object[0]);
        
            if (aura.J.a() == AboveMode.Off) break block5;
            return this.K.a(new Object[0]);
        }
        aura = this;
        return aura.M.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        Aura aura;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2210958378824139786L, (long)l);
            
            aura = this;
            if (callSite != null) return aura.N.a();
        
            if (aura.J.a() == AboveMode.Off) break block5;
            return false;
        }
        aura = this;
        return aura.N.a();
    }

    public Aura() {
        long l;
        long l2 = l = bb ^ 0x6307DD8CF84BL;
        long l3 = l2 ^ 0x2C5A7DB0881L;
        long l4 = l2 ^ 0x1FCB4FCE73E5L;
        long l5 = l2 ^ 0x5D9F674EE751L;
        long l6 = l2 ^ 0x32FB1AFFC59DL;
        long l7 = l2 ^ 0x6B6E51B24CE2L;
        long l8 = l2 ^ 0x60C53EFE57E9L;
        int n = (int)(l8 >>> 32);
        int n2 = (int)(l8 << 32 >>> 48);
        int n3 = (int)(l8 << 48 >>> 48);
        long l9 = l2 ^ 0x420F17F68BA2L;
        long l10 = l2 ^ 0x76782CC8BC47L;
        long l11 = l2 ^ 0x4A35C550B2L;
        super("Aura", "Attacks nearby enemies with sword/axe/hand", HudGraphMode.Combat, l11);
        this.y = new ModeOption("Mode", NCPGrimMode3.NCP, "Interaction mode", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x43F793371849L;
                    long l2 = l ^ 0xDAD36A8977DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)8600686678954143231L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)8600548748171895386L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new FOVPacketHelper(this, l4);
        this.A = new ToggleOption("Render", true, "Render target");
        this.B = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.l, "Color for target", (OptionBase)this.A);
        this.C = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.A, n3);
        this.D = new ClientComponent71();
        this.E = new ToggleOption("MultiTask", false, "Multi Task");
        this.F = new ToggleOption("Rotate", true, "Rotate");
        this.G = new ToggleOption("Silent", false, "Silent rotate");
        this.H = new ToggleOption("Swing", true, "Swing");
        this.I = new ToggleOption("Test", false, "Test option", () -> false);
        this.J = new ModeOption("Infinite", AboveMode.Off, "Infinite mode\nUses paper clip exploit to tp to entities and attack them\nThis won't work on most servers with anti-cheats\n - Off: Don't paper clip\n - On: Paper clip to targets\n - Above: Paper clip above targets\n");
        this.K = new SliderOption("ClipRange", 20.0, 8.0, 600.0, 0.1, "Range for paper clip exploit", () -> {
            boolean bl;
            long l = bb ^ 0x6B1C4F394E17L;
            
            bl = this.J.a() != AboveMode.Off;
        
            return bl;
        });
        this.L = new SliderOption("Range", 4.5, 0.5, 6.0, 0.1, "Max range");
        this.M = new SliderOption("WallsRange", 1.5, 0.5, 6.0, 0.1, "Max range through walls", () -> {
            boolean bl;
            long l = bb ^ 0x7F517FAB4241L;
            
            bl = this.J.a() == AboveMode.Off;
        
            return bl;
        });
        this.N = new ToggleOption("RayCast", true, "Ray cast look to check if looking at target entity", () -> {
            boolean bl;
            long l = bb ^ 0x3CB06746DAEAL;
            
            bl = this.J.a() == AboveMode.Off;
        
            return bl;
        });
        this.O = new ToggleOption("YawStep", false, "Slow down rotations");
        this.P = new ValueSetting9("YawAngle", 0.3f, 0.1f, 1.0f, n, 0.05f, "Maximum angle fraction to rotate by per tick", (short)n2, this.O, n3);
        this.Q = new ModeOption("Target", DistanceHealthMode4.Health, "Target algorithm");
        this.R = new ModeOption("Priority", HighestLowestMode3.Lowest, "Target priority");
        this.S = new ModeOption("Delay", DynamicTickMode.Dynamic, "Delay mode");
        this.T = new ModeOption("TPSSync", AvgLastMode.Avg, "Sync delay to tick rate", l6, (OptionBase)this.S);
        this.U = new ValueSetting2("Ticks", 5, 0, 50, 1, "Tick delay for hitting enemies", () -> {
            boolean bl;
            long l = bb ^ 0xA2B94BF84CDL;
            
            bl = this.S.a() == DynamicTickMode.Tick;
        
            return bl;
        }, this.S, l5);
        this.V = new ModeOption("AwaitCrits", ForceMode3.Off, "Only attack when you can crit\n - Off: Don't wait for crits\n - Normal: Wait for crits when in air\n - Force: Always wait for crits\n - Auto: Automatically jump to crit\n");
        this.W = new ValueSetting2("JumpTicks", 4, 0, 10, 1, "Jump N ticks before cooldown is ready", () -> {
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0xBB23EC50636L;
                CallSite callSite = ZkmStringPool.a("r", (long)7576337372569990016L, (long)l);
                
                enum_ = this.V.a();
                if (callSite != null) break block7;
            
                {
                    if (enum_ != ForceMode3.Auto) return false;
                }
                enum_ = this.S.a();
            }
            
            if (enum_ != DynamicTickMode.Dynamic) return false;
            return true;
        
        }, this.V, l5);
        this.X = new ModeOption("Swap", SilentAltMode2.Off, "Auto Swap mode\n - Off: Don't auto swap\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to weapon and back\nWhole inventory modes (you don't need to keep the weapon in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.Y = new ValueSetting9("Delay", 10.0f, 0.0f, 20.0f, 1.0f, "Delay to wait after swapping", () -> {
            boolean bl;
            long l = bb ^ 0x1E217296A55BL;
            
            bl = this.X.a() == SilentAltMode2.Normal;
        
            return bl;
        }, l7, this.X);
        this.Z = new ModeOption("Weapon", SwordAxeMode2.Sword, "Weapon to swap to", l6, (OptionBase)this.X);
        this.aa = new ToggleOption("OnlyWeapon", false, l9, "Only attack when holding a weapon\nUses Weapon setting above\n", (OptionBase)this.X);
        this.ab = new ToggleOption("PauseBaritone", true, "Pause Baritone if it's pathfinding when fighting", BaritoneBlockHelper::a);
        this.ac = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.ad = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.ae = new ValueSetting4("Targets", "Entities to target");
        this.af = new ToggleOption("Custom", false, l9, "Manually pick target entities by type instead of the group toggles\n'.set aura entities add <entity>' - Add an entity\n'.set aura entities del <entity>' - Remove an entity\n'.set aura entities list' - List entities\n'.set aura entities clear' - Clear entities\n", (OptionBase)this.ae);
        this.ag = new ToggleOption("Players", true, "Target players", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6BBCA4FA32AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3731087451926145380L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ah = new ToggleOption("Friends", false, "Target friends", l10, () -> {
            boolean bl;
            long l = bb ^ 0x1037E44816B7L;
            long l2 = l ^ 0x1196F277EAA3L;
            CallSite callSite = ZkmStringPool.a("r", (long)8765576313806381825L, (long)l);
            
            bl = this.af.a();
            if (callSite != null) return bl;
        
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8740801652066812783L, (long)l) == false) return false;
            }
            return true;
        }, this.ae);
        this.ai = new ToggleOption("Villagers", false, "Target villagers", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2040000CF5BCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7300716248398757878L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.aj = new ToggleOption("Animals", false, "Target animals", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x703F5750F39L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6929775401929341583L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ak = new ToggleOption("Monsters", false, "Target monsters", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x32E5C9504372L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3197757929761126084L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.al = new ToggleOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0xF7FDCAB475L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2636991759866707517L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.am = new ToggleOption("ArmorStands", false, "Target armor stands", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x196D1BA24582L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3067123341894332468L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.an = new ToggleOption("Boats", false, "Target boats", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6B937EA4D5BFL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4995074093353197559L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ao = new ToggleOption("Minecarts", false, "Target minecarts", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2247F6ADD27FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4796994103774271543L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ap = new ToggleOption("Fireballs", false, "Target Ghast fireballs", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x643E52274318L;
                    CallSite callSite = ZkmStringPool.a("r", (long)3173596546296886958L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.aq = new ToggleOption("Bullets", false, "Target Shulker bullets", l10, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x6C084DB5656BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)754890635512418525L, (long)l);
                    
                    bl = this.af.a();
                    if (callSite != null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.ae);
        this.ar = new OptionBaseSubclass7("Entities", "Entities to target").a(new Object[]{Aura::a});
        this.as = new LongState16();
        this.at = new LongState16();
        this.aw = new LongState16();
        this.ax = null;
        this.ay = null;
        this.az = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.A, this.B, this.C, this.D.a, this.z.e, this.z.f, this.z.g, this.z.h.a}}, (long)-7681470566290921339L, (long)l);
        this.D.b(new Object[]{this.A});
        this.z.h.b(new Object[]{this.z.e});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        Entity entity;
        Aura aura;
        CallSite callSite;
        long l;
        block10: {
            block11: {
                l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x61B748E1C30L;
                long l4 = l2 ^ 0x50F357347154L;
                callSite = ZkmStringPool.a("r", (long)-4976764161058332598L, (long)l);
                
                aura = this;
                if (callSite != null) break block10;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (!aura.z.a(objectArray2)) break block11;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                return ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray3, (long)-4927599025844484982L, (long)l);
            }
            aura = this;
        }
        
        entity = aura.av;
        if (callSite != null) return ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)-5157826982340674212L, (long)l);
    
        {
            if (entity == null) return "";
        }
        entity = this.av;
        return ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)-5157826982340674212L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(ClientComponent5 var1_1) {
        block65: {
            block66: {
                block63: {
                    block64: {
                        block61: {
                            block62: {
                                block59: {
                                    block60: {
                                        block58: {
                                            block57: {
                                                block56: {
                                                    block55: {
                                                        block54: {
                                                            v0 = var2_2 = Aura.bb ^ 71332466700980L;
                                                            var4_3 = v0 ^ 135749840362039L;
                                                            var6_4 = v0 ^ 62288965434232L;
                                                            var8_5 = v0 ^ 83782499530596L;
                                                            var10_6 = v0 ^ 64577570383137L;
                                                            var12_7 = v0 ^ 86894516629317L;
                                                            var14_8 = v0 ^ 485481195458L;
                                                            var16_9 = v0 ^ 130764307876433L;
                                                            var18_10 = v0 ^ 83263498194404L;
                                                            var20_11 = ZkmStringPool.a("r", (long)-2475073376610203902L, (long)var2_2);
                                                            
                                                            v1 = new Object[1];
                                                            v1[0] = var6_4;
                                                            v2 /* !! */  = this.z.a(v1);
                                                            if (var20_11 != null) break block54;
                                                            if (v2 /* !! */ ) {
                                                                return;
                                                            }
                                                        
                                                            v4 = new Object[3];
                                                            v4[2] = (boolean)this.F.a();
                                                            v4[1] = var4_3;
                                                            v4[0] = ((NCPGrimMode3)this.y.a()).interactMode;
                                                            v2 /* !! */  = var1_1.b(v4);
                                                        }
                                                        
                                                        if (var20_11 != null) break block55;
                                                        if (v2 /* !! */ ) {
                                                            return;
                                                        }
                                                    
                                                        v6 = new Object[1];
                                                        v6[0] = var10_6;
                                                        v2 /* !! */  = ZkmStringPool.a("r", (Object)v6, (long)-2351922649983686781L, (long)var2_2);
                                                    }
                                                    
                                                    if (var20_11 != null) break block56;
                                                    if (v2 /* !! */ ) {
                                                        return;
                                                    }
                                                
                                                    
                                                    v8 = new Object[1];
                                                    v8[0] = var12_7;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-2465670848648315787L, (long)var2_2);
                                                    v2 /* !! */  = this.F.a();
                                                
                                                }
                                                if (v2 /* !! */  == false) return;
                                                v10 = this;
                                                
                                                if (var20_11 != null) break block57;
                                            
                                                {
                                                    if (v10.ay == null) return;
                                                }
                                                v10 = this;
                                            }
                                            
                                            if (var20_11 != null) break block58;
                                        
                                            {
                                                v15 = new Object[2];
                                                v15[1] = Aura.l.player.getMainHandItem().getItem();
                                                v15[0] = var8_5;
                                                if (ZkmStringPool.a("\u00fd", (Object)v10, (Object)v15, (long)-2470141165002736629L, (long)var2_2) != false) break block59;
                                            }
                                            v10 = this;
                                        }
                                        
                                        if (var20_11 != null) break block60;
                                    
                                        {
                                            if (v10.X.a() == SilentAltMode2.Off) return;
                                        }
                                        v10 = this;
                                    }
                                    v18 = new Object[1];
                                    v18[0] = var14_8;
                                    if (ZkmStringPool.a("\u00fd", (Object)v10, (Object)v18, (long)-2325583060252643382L, (long)var2_2) == -1) return;
                                }
                                var21_12 = Aura.l.player.getMainHandItem();
                                
                                v19 = this;
                                if (var20_11 != null) break block61;
                                if (v19.X.a() == SilentAltMode2.Off) break block62;
                            
                                v21 = new Object[1];
                                v21[0] = var14_8;
                                var22_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-2325583060252643382L, (long)var2_2);
                                
                                if (var22_13 == -1) break block62;
                            
                                var21_12 = Aura.l.player.getInventory().getItem((int)var22_13);
                            }
                            v19 = this;
                        }
                        v23 = v19.G.a();
                        
                        if (var20_11 != null) break block63;
                    
                        {
                            if (!v23) break block64;
                            v29 = new Object[3];
                            v29[2] = var21_12;
                            v29[1] = Float.valueOf(0.95f);
                            v29[0] = var16_9;
                            ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-2334819745835014898L, (long)var2_2) != false) goto lbl156
                        }
lbl-1000:
                        // 1 sources

                        {
                            v30 = new Object[2];
                            v30[1] = 70.0;
                            v30[0] = var18_10;
                            if (this.aw.a(v30)) {
                                return;
                            }
                        }
                    }
                    
                    v23 = this.O.a();
                
                }
                if (v23) {
                    var22_14 = Mth.wrapDegrees((float)(this.ay[0] - ((ClientPlayerEntityAccessor)Aura.l.player).getLastYawClient()));
                    
                    if (var20_11 != null) break block65;
                
                    {
                        if (!(Math.abs(var22_14) > 180.0f * this.P.a(new Object[0]).floatValue())) break block66;
                    }
                    this.ay[0] = ((ClientPlayerEntityAccessor)Aura.l.player).getLastYawClient() + var22_14 * (180.0f * this.P.a(new Object[0]).floatValue() / Math.abs(var22_14));
                }
            }
            var1_1.b(new Object[]{true});
            var1_1.e = this.ay[0];
        }
        var1_1.f = this.ay[1];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(BooleanState2 booleanState2) {
        block6: {
            FOVPacketHelper fOVPacketHelper;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x4959950212AAL;
                long l4 = l3 ^ 0x311F30FCDB66L;
                l = l3 ^ 0x1A79647B576FL;
                CallSite callSite = ZkmStringPool.a("r", (long)9059215334510946076L, (long)l2);
                
                fOVPacketHelper = this.z;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (!fOVPacketHelper.a(objectArray)) break block6;
                }
                fOVPacketHelper = this.z;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = booleanState2;
            ZkmStringPool.a("\u00fd", (Object)fOVPacketHelper, (Object)objectArray, (long)9138114043732547500L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(ClientComponent8 clientComponent8) {
        Object object;
        long l;
        long l2;
        block33: {
            block34: {
                SequentialVanillaMode sequentialVanillaMode;
                ClientComponent8 clientComponent82;
                CallSite callSite;
                long l3;
                block32: {
                    Object object2;
                    long l4;
                    block31: {
                        long l5 = l2 = bb ^ 0x788B4DE635B1L;
                        l = l5 ^ 0x47244F31A798L;
                        long l6 = l5 ^ 0xCDE818FC7DL;
                        l3 = l5 ^ 0x9C4F4B603ACL;
                        long l7 = l5 ^ 0x2D08C942224L;
                        l4 = l5 ^ 0x47A9F22DAE9FL;
                        callSite = ZkmStringPool.a("r", (long)6531342660436738055L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l7;
                        object2 = ZkmStringPool.a("r", (Object)objectArray, (long)6366245600106012806L, (long)l2);
                        if (callSite != null) break block31;
                        if (object2 != false) {
                            return;
                        }
                    
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        object2 = this.z.a(objectArray);
                    }
                    
                    if (object2 == false) break block32;
                
                    {
                        if (clientComponent8.b != SequentialVanillaMode.Vanilla) return;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = clientComponent8;
                    objectArray[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray, (long)6545038434151623445L, (long)l2);
                    return;
                }
                
                clientComponent82 = clientComponent8;
                sequentialVanillaMode = this.I.a() != false ? SequentialVanillaMode.Vanilla : SequentialVanillaMode.Sequential;
            
                
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)this.F.a();
                objectArray[1] = sequentialVanillaMode;
                objectArray[0] = l3;
                object = clientComponent82.b(objectArray);
                if (callSite != null) return;
            
                {
                    if (!object) break block33;
                    if (this.I.a() == false) return;
                }
                if (clientComponent8.b != SequentialVanillaMode.Sequential) return;
                if (this.ax == null) return;
                Aura.l.player.connection.send((Packet)new ServerboundAttackPacket(this.av.getId()));
                
                
                if (!this.H.a().booleanValue()) break block34;
            
                Aura.l.player.swing(InteractionHand.MAIN_HAND);
            
            }
            this.ax = null;
            System.out.println("2nd-attacking entity");
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6361666485726123503L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        block22: {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block19: {
                block20: {
                    long l4 = l3 = bb ^ 0x436BCB1CD457L;
                    l2 = l4 ^ 0xB8A8AA1168AL;
                    long l5 = l4 ^ 0x3B2D6EE21D9BL;
                    long l6 = l4 ^ 0x6FFC33A5075DL;
                    l = l4 ^ 0x4831E271EB07L;
                    callSite = ZkmStringPool.a("r", (long)-4952334052170063391L, (long)l3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    bl = this.z.a(objectArray);
                    if (callSite != null) break block19;
                
                    {
                        if (!bl) break block20;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = renderHelper;
                    objectArray[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray, (long)-5172774921673050451L, (long)l3);
                    return;
                }
                
                bl = this.A.a();
            
            }
            if (bl) {
                Aura aura;
                block21: {
                    aura = this;
                    
                    if (callSite != null) break block21;
                
                    {
                        if (aura.av == null) break block22;
                    }
                    aura = this;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = 2500.0;
                objectArray[0] = l;
                if (!aura.aw.a(objectArray)) {
                    AABB aABB;
                    block23: {
                        double d = Mth.lerp((double)renderHelper.e, (double)this.av.xOld, (double)this.av.getX()) - this.av.getX();
                        double d2 = Mth.lerp((double)renderHelper.e, (double)this.av.yOld, (double)this.av.getY()) - this.av.getY();
                        double d3 = Mth.lerp((double)renderHelper.e, (double)this.av.zOld, (double)this.av.getZ()) - this.av.getZ();
                        AABB aABB2 = this.av.getBoundingBox();
                        
                        aABB = aABB2;
                        if (callSite != null) break block23;
                    
                        {
                            if (aABB == null) break block22;
                        }
                        aABB = new AABB(d + aABB2.minX, d2 + aABB2.minY, d3 + aABB2.minZ, d + aABB2.maxX, d2 + aABB2.maxY, d3 + aABB2.maxZ);
                    }
                    AABB aABB3 = aABB;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = 0;
                    objectArray2[5] = Float.valueOf(this.C.a(new Object[0]).floatValue());
                    objectArray2[4] = LinesTrianglesMode2.Full;
                    objectArray2[3] = this.B.a(new Object[0]);
                    objectArray2[2] = l2;
                    objectArray2[1] = aABB3;
                    objectArray2[0] = renderHelper;
                    this.D.k(objectArray2);
                }
            }
        }
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ZkmStringPool.a("\u00fd", (Object)this.z, (Object)new Object[0], (long)-497017525392325422L, (long)l);
    }

    public boolean d(Object[] objectArray) {
        return this.au;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        long l2;
        block14: {
            boolean bl2;
            long l3 = l2 = bb ^ 0x600B9F8268B5L;
            l = l3 ^ 0x5BD59428D116L;
            long l4 = l3 ^ 0x7ADE647C0106L;
            CallSite callSite = ZkmStringPool.a("r", (long)551661316390755587L, (long)l2);
            
            bl2 = this.au;
        
            {
                if (!bl2) break block14;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = "resume";
            BaritoneBlockHelper.a(objectArray);
        }
        
        this.au = false;
        this.ay = null;
        bl = this.az;
    
        
        if (bl) {
            Aura.l.options.keyJump.setDown(false);
            this.az = false;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray, (long)470978713045542879L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block42: {
            block41: {
                block37: {
                    block38: {
                        block36: {
                            block33: {
                                block34: {
                                    block35: {
                                        block40: {
                                            block32: {
                                                block39: {
                                                    block30: {
                                                        block31: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = Aura.bb ^ var2_2;
                                                            var4_3 = v0 ^ 39502840611356L;
                                                            var6_4 = v0 ^ 81909149133426L;
                                                            var8_5 = ZkmStringPool.a("r", (long)1159272212353288882L, (long)var2_2);
                                                            
                                                            v1 = this;
                                                            if (var8_5 != null) break block30;
                                                        
                                                            {
                                                                if (v1.V.a() != ForceMode3.Auto) break block31;
                                                                v1 = this;
                                                                v7 = var8_5;
                                                                if (var2_2 <= 0L) ** GOTO lbl40
                                                                if (v7 != null) break block30;
                                                            }
                                                            if (v1.av == null) break block31;
                                                            v8 = Aura.l.player.onGround();
                                                            if (var2_2 < 0L) break block39;
                                                            if (v8) break block40;
                                                        }
                                                        v1 = this;
                                                    }
                                                    
                                                    v7 = var8_5;
lbl40:
                                                    // 2 sources

                                                    if (v7 != null) break block32;
                                                    v8 = v1.az;
                                                
                                                }
                                                
                                                if (v8 == false) return;
                                                Aura.l.options.keyJump.setDown(false);
                                                v1 = this;
                                            
                                            }
                                            v1.az = false;
                                            return;
                                        }
                                        if (this.S.a() != DynamicTickMode.Dynamic) break block41;
                                        var10_6 = Aura.l.player.getMainHandItem();
                                        
                                        v11 = this;
                                        v12 = var8_5;
                                        if (var2_2 < 0L) break block33;
                                        if (v12 != null) break block34;
                                        if (v11.X.a() == SilentAltMode2.Off) break block35;
                                    
                                        v14 = new Object[1];
                                        v14[0] = var6_4;
                                        var11_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)1299733282676171386L, (long)var2_2);
                                        
                                        v15 /* !! */  = var11_7;
                                        v16 = var8_5;
                                        if (var2_2 >= 0L) {
                                            if (v16 != null) break block36;
                                            if (v15 /* !! */  == -1) break block35;
                                        }
                                        ** GOTO lbl98
                                    
                                        var10_6 = Aura.l.player.getInventory().getItem((int)var11_7);
                                    }
                                    v11 = this;
                                }
                                v18 = new Object[3];
                                v18[2] = var10_6;
                                v18[1] = var4_3;
                                v12 = v18;
                                v18[0] = Float.valueOf(this.W.a(new Object[0]).intValue());
                            }
                            v15 /* !! */  = (cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)v11, (Object)v12, (long)1377876946720722649L, (long)var2_2) - 1.0f) == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                        }
                        
                        v16 = var8_5;
lbl98:
                        // 2 sources

                        if (v16 != null) break block37;
                        if (v15 /* !! */  < 0) break block38;
                    
                        v15 /* !! */  = (CallSite)true;
                        break block37;
                    }
                    var9_8 /* !! */  = (CallSite)false;
                    v15 /* !! */  = (CallSite)var9_8 /* !! */ ;
                }
                if (var2_2 >= 0L) {
                    // empty if block
                }
                break block42;
            }
            var9_8 /* !! */  = true;
        }
        
        if (var2_2 < 0L) return;
        if (var9_8 /* !! */  == false) return;
        Aura.l.options.keyJump.setDown(true);
        this.az = true;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        double d;
        boolean bl;
        boolean bl2;
        Packet packet;
        long l;
        long l2;
        long l3;
        block26: {
            FOVPacketHelper fOVPacketHelper;
            long l4;
            block25: {
                long l5 = l3 = bb ^ 0x44FD959E1C1AL;
                l2 = l5 ^ 0x49726293744AL;
                l = l5 ^ 0xC3A2FE2B937L;
                long l6 = l5 ^ 0x3CBB3060D5D6L;
                l4 = l5 ^ 0x552E73E2D28EL;
                CallSite callSite = ZkmStringPool.a("r", (long)8289088407986497964L, (long)l3);
                
                fOVPacketHelper = this.z;
                if (callSite != null) break block25;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    if (!fOVPacketHelper.a(objectArray)) break block26;
                }
                fOVPacketHelper = this.z;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState10;
            objectArray[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)fOVPacketHelper, (Object)objectArray, (long)8319596738912211334L, (long)l3);
            return;
        }
        Packet packet2 = moduleState10.c;
        
        packet = packet2;
    
        {
            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        
        bl2 = this.ad.a();
    
        {
            if (!bl2) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        
        
        if (!ClientComponent80.a(objectArray)) return;
    
        bl = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)8161525084884434140L, (long)l3).contains(Relative.X);
    
        
        
        if (!bl) return;
    
        double d2 = Aura.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)8328623207353024056L, (long)l3).position()) - Options.x.I.a(new Object[0]);
        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
    
        
        if (d <= 0) return;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8140937461155717952L, (long)l3);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block17: {
            boolean bl;
            long l;
            long l2;
            block16: {
                CallSite callSite;
                block14: {
                    block15: {
                        long l3 = l2 = bb ^ 0x65C4A857A27AL;
                        l = l3 ^ 0x684B5F5ACA2AL;
                        long l4 = l3 ^ 0x1D820DA96BB6L;
                        long l5 = l3 ^ 0x577A810C20BAL;
                        callSite = ZkmStringPool.a("r", (long)-3645416764191385652L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        bl = this.z.a(objectArray);
                        if (callSite != null) break block14;
                    
                        {
                            if (!bl) break block15;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = moduleState12;
                        objectArray[0] = l5;
                        ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray, (long)-3465214881642116523L, (long)l2);
                        return;
                    }
                    bl = moduleState12.d instanceof DeathScreen;
                }
                
                if (callSite != null) break block16;
            
                {
                    if (!bl) break block17;
                    bl = this.ac.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3559450898573632224L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        block12: {
            block13: {
                Aura aura;
                l3 = (Long)objectArray[0];
                long l4 = l3 = bb ^ l3;
                long l5 = l4 ^ 0x4A4F0B4E7D26L;
                l2 = l4 ^ 0x4A19C85EF8FEL;
                l = l4 ^ 0x508499822F5L;
                long l6 = l4 ^ 0x1B897915D77L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6602955563997304568L, (long)l3);
                CallSite callSite3 = ZkmStringPool.a("r", (long)6617650896344367474L, (long)l3);
                
                this.av = callSite2;
                callSite = callSite2;
                if (callSite3 != null) break block12;
            
                {
                    if (callSite != null) break block13;
                    aura = this;
                }
                if (aura.au) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l6;
                    objectArray3[0] = "resume";
                    BaritoneBlockHelper.a(objectArray3);
                    this.au = false;
                }
                this.ay = null;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)6443237091697588542L, (long)l3);
                return;
            }
            callSite = callSite2;
        }
        ClientComponent138.a(new Object[]{callSite});
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l2;
        objectArray5[0] = callSite2.getEyePosition();
        this.ay = ClientComponent102.a(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)6443237091697588542L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        block134: {
            block133: {
                BlockPos blockPos;
                Vec3 vec3;
                BlockPos blockPos2;
                double d;
                long l3;
                block132: {
                    block131: {
                        Aura aura;
                        block129: {
                            boolean bl2;
                            Object object;
                            Object object2;
                            long l4;
                            block128: {
                                Object[] objectArray2;
                                ItemStack itemStack;
                                long l5;
                                long l6;
                                long l7;
                                block125: {
                                    int n;
                                    int n2;
                                    block126: {
                                        long l8;
                                        block123: {
                                            boolean bl3;
                                            AABB aABB;
                                            boolean bl4;
                                            Aura aura2;
                                            long l9;
                                            long l10;
                                            long l11;
                                            long l12;
                                            block122: {
                                                Aura aura3;
                                                l2 = (Long)objectArray[0];
                                                long l13 = l2 = bb ^ l2;
                                                long l14 = l13 ^ 0x6A16D9373EDFL;
                                                l12 = l13 ^ 0xD682B550D9BL;
                                                l3 = l13 ^ 0x56259DAA9044L;
                                                l11 = l13 ^ 0x3470D83B913FL;
                                                l8 = l13 ^ 0x6BB4D29C6E6AL;
                                                l4 = l13 ^ 0x52255C60758EL;
                                                l7 = l13 ^ 0x68FB81F0A919L;
                                                l6 = l13 ^ 0x1D282A6D83F9L;
                                                l = l13 ^ 0x25D64E96B917L;
                                                l10 = l13 ^ 0x5C41AC62E395L;
                                                l9 = l13 ^ 0x4214E0437E3BL;
                                                l5 = l13 ^ 0x31F043DB92AFL;
                                                CallSite callSite = ZkmStringPool.a("r", (long)-7778088030464897366L, (long)l2);
                                                
                                                aura3 = this;
                                            
                                                {
                                                    Object[] objectArray3 = new Object[2];
                                                    objectArray3[1] = l14;
                                                    objectArray3[0] = (boolean)aura3.E.a();
                                                    if (ZkmStringPool.a("r", (Object)objectArray3, (long)-7674544412783212294L, (long)l2) == false) break block122;
                                                    return false;
                                                }
                                            }
                                            
                                            if (this.av == null) {
                                                return false;
                                            }
                                        
                                            Vec3 vec32 = Aura.l.player.getEyePosition();
                                            d = vec32.distanceTo(this.av.getEyePosition());
                                            
                                            aura2 = this;
                                        
                                            {
                                                if (((NCPGrimMode3)aura2.y.a()).interactMode != NCPGrimMode4.Grim) break block123;
                                            }
                                            
                                            bl4 = this.F.a();
                                        
                                            {
                                                if (!bl4) break block123;
                                                Object[] objectArray4 = new Object[1];
                                                objectArray4[0] = l10;
                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7576700600800425513L, (long)l2) == false) break block123;
                                            }
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l12;
                                            Object[] objectArray6 = new Object[1];
                                            objectArray6[0] = l11;
                                            Vec3 vec33 = ClientComponent34.a(objectArray5).scale((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7624020816190301025L, (long)l2));
                                            itemStack = vec32.add(vec33);
                                            Object[] objectArray7 = new Object[1];
                                            objectArray7[0] = l9;
                                            if (d > ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-7537242966548781020L, (long)l2)) {
                                                block124: {
                                                    BlockPos blockPos3;
                                                    aABB = Aura.l.player.getBoundingBox().expandTowards(vec33).inflate(1.0, 1.0, 1.0);
                                                    Object[] objectArray8 = new Object[1];
                                                    objectArray8[0] = l11;
                                                    blockPos2 = ProjectileUtil.getEntityHitResult((Entity)Aura.l.player, (Vec3)vec32, (Vec3)itemStack, (AABB)aABB, entity -> {
                                                        boolean bl;
                                                        CallSite callSite;
                                                        long l;
                                                        block7: {
                                                            l = bb ^ 0x1D0D658BAAE3L;
                                                            callSite = ZkmStringPool.a("r", (long)-4183395394467504299L, (long)l);
                                                            
                                                            bl = entity.isSpectator();
                                                            if (callSite != null) break block7;
                                                        
                                                            {
                                                                if (bl) return false;
                                                            }
                                                            bl = entity.isPickable();
                                                        }
                                                        
                                                        if (callSite != null) return bl;
                                                        if (!bl) return false;
                                                        return true;
                                                    
                                                    }, (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-7624020816190301025L, (long)l2));
                                                    
                                                    blockPos3 = blockPos2;
                                                
                                                    {
                                                        if (blockPos3 != null) break block124;
                                                        return false;
                                                    }
                                                }
                                                
                                                if (blockPos2.getEntity() != this.av) {
                                                    return false;
                                                }
                                                break block123;
                                            
                                            }
                                            aABB = this.av.getBoundingBox();
                                            
                                            bl3 = aABB.intersects(vec32, (Vec3)itemStack);
                                        
                                            {
                                                if (bl3) break block123;
                                                return false;
                                            }
                                        }
                                        object2 = -1;
                                        itemStack = Aura.l.player.getMainHandItem();
                                        
                                        if (this.X.a() == SilentAltMode2.Off) break block125;
                                    
                                        Object[] objectArray9 = new Object[1];
                                        objectArray9[0] = l8;
                                        object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-7633120594324953502L, (long)l2);
                                        
                                        if (object2 == -1) break block126;
                                    
                                        itemStack = Aura.l.player.getInventory().getItem(object2);
                                    }
                                    
                                    n2 = Aura.l.player.getInventory().getSelectedSlot();
                                    n = object2;
                                
                                    
                                    if (n2 == n) break block125;
                                
                                    if (object2 != -1 && this.X.a() == SilentAltMode2.Normal) {
                                        Object[] objectArray10 = new Object[5];
                                        objectArray10[4] = l4;
                                        objectArray10[3] = object2;
                                        objectArray10[2] = (SilentAltMode2)this.X.a();
                                        objectArray10[1] = 23;
                                        objectArray10[0] = this;
                                        PacketComponent2.e(objectArray10);
                                        object2 = -1;
                                    }
                                }
                                Object[] objectArray11 = new Object[3];
                                objectArray11[2] = itemStack;
                                objectArray11[1] = Float.valueOf(1.0f);
                                objectArray11[0] = l6;
                                
                                
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-7624200500612895578L, (long)l2) == false) {
                                    return false;
                                }
                            
                            
                                
                                
                                if (!this.ab.a().booleanValue()) break block128;
                            
                            
                                {
                                    objectArray2 = new Object[1];
                                    objectArray2[0] = l7;
                                }
                                if (BaritoneBlockHelper.b(objectArray2) && !this.au) {
                                    Object[] objectArray12 = new Object[2];
                                    objectArray12[1] = l5;
                                    objectArray12[0] = "pause";
                                    BaritoneBlockHelper.a(objectArray12);
                                    this.au = true;
                                }
                            }
                            bl = false;
                            
                            object = object2;
                        
                            {
                                if (object == -1) break block129;
                            }
                            
                            
                            if (!((SilentAltMode2)this.X.a()).swapBack) break block129;
                        
                            Object[] objectArray13 = new Object[5];
                            objectArray13[4] = l4;
                            objectArray13[3] = object2;
                            objectArray13[2] = (SilentAltMode2)this.X.a();
                            objectArray13[1] = 23;
                            objectArray13[0] = this;
                            bl2 = PacketComponent2.e(objectArray13);
                        
                            
                            
                            if (!bl2) {
                                return false;
                            }
                        
                        
                            bl = true;
                        }
                        blockPos2 = Aura.l.player.blockPosition();
                        vec3 = Aura.l.player.position();
                        
                        aura = this;
                    
                        if (aura.J.a() != AboveMode.Off && d > this.L.a(new Object[0])) {
                            double d2;
                            double d3;
                            double d4;
                            Vec3 vec34;
                            Vec3 vec35;
                            blockPos = BlockPos.containing((Position)this.av.position()).below();
                            
                            Vec3 vec36;
                            vec35 = vec36;
                            vec34 = vec36;
                            d4 = (double)blockPos.getX() + 0.5;
                            d3 = blockPos.getY();
                            d2 = this.J.a() == AboveMode.Above ? 3.0 : 1.0;
                        
                            vec35(d4, d3 + d2, (double)blockPos.getZ() + 0.5);
                            Vec3 vec37 = vec34;
                            BlockHitResult blockHitResult = new BlockHitResult(vec37, Direction.UP, blockPos, false);
                            Object[] objectArray14 = new Object[3];
                            objectArray14[2] = false;
                            objectArray14[1] = l3;
                            objectArray14[0] = blockHitResult;
                            ClientComponent110.b(objectArray14);
                        }
                        
                        
                        if (this.av != FakePlayer.x.E) break block131;
                    
                        Aura.l.player.attack(this.av);
                        break block132;
                    
                    }
                    Aura.l.player.connection.send((Packet)new ServerboundAttackPacket(this.av.getId()));
                    
                    
                    if (!this.I.a().booleanValue()) break block132;
                
                    this.ax = this.av;
                
                }
                
                
                if (this.J.a() == AboveMode.Off) break block133;
            
            
                {
                    if (!(d > this.L.a(new Object[0]))) break block133;
                }
                blockPos = new BlockHitResult(vec3, Direction.UP, blockPos2, false);
                Object[] objectArray15 = new Object[3];
                objectArray15[2] = true;
                objectArray15[1] = l3;
                objectArray15[0] = blockPos;
                ClientComponent110.b(objectArray15);
            }
            this.at.a(new Object[0]);
            this.aw.a(new Object[0]);
            
            
            if (!this.H.a().booleanValue()) break block134;
        
            Aura.l.player.swing(InteractionHand.MAIN_HAND);
        
        }
        Aura.l.player.resetAttackStrengthTicker();
        
        
        if (!bl) return true;
    
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l;
        objectArray16[0] = this;
        PacketComponent2.i(objectArray16);
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        block83: {
            block84: {
                block82: {
                    block80: {
                        block81: {
                            block79: {
                                block78: {
                                    block77: {
                                        block76: {
                                            block74: {
                                                block75: {
                                                    block72: {
                                                        block85: {
                                                            block73: {
                                                                block70: {
                                                                    block71: {
                                                                        var2_2 = (Long)var1_1[0];
                                                                        var4_3 = ((Float)var1_1[1]).floatValue();
                                                                        var5_4 = (ItemStack)var1_1[2];
                                                                        v0 = var2_2 = Aura.bb ^ var2_2;
                                                                        var6_5 = v0 ^ 115153935224487L;
                                                                        var8_6 = v0 ^ 50940072940544L;
                                                                        var10_7 = v0 ^ 12669339249864L;
                                                                        var12_8 = v0 ^ 46029195390592L;
                                                                        var14_9 = v0 ^ 116006711996826L;
                                                                        var16_10 = ZkmStringPool.a("r", (long)9134047196431508582L, (long)var2_2);
                                                                        
                                                                        v1 /* !! */  = this.av instanceof LargeFireball;
                                                                        if (var16_10 != null) break block70;
                                                                    
                                                                        {
                                                                            if (v1 /* !! */ ) break block71;
                                                                            v6 /* !! */  = this.av instanceof ShulkerBullet;
                                                                            v7 = var16_10;
                                                                            if (var2_2 <= 0L) ** GOTO lbl80
                                                                            if (v7 != null) break block72;
                                                                        }
                                                                        if (!v6 /* !! */ ) break block85;
                                                                    }
                                                                    v8 = new Object[2];
                                                                    v8[1] = var5_4.getItem();
                                                                    v8[0] = var8_6;
                                                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)9141227342354292591L, (long)var2_2);
                                                                }
                                                                
                                                                v9 = var16_10;
                                                                if (var2_2 >= 0L) {
                                                                    if (v9 != null) break block73;
                                                                }
                                                                ** GOTO lbl64
                                                            
                                                                {
                                                                    if (v1 /* !! */  == false) return false;
                                                                }
                                                                v12 = new Object[2];
                                                                v12[1] = (double)(this.Y.a(new Object[0]).floatValue() * 50.0f * var4_3);
                                                                v12[0] = var12_8;
                                                                v1 /* !! */  = this.as.a(v12);
                                                            }
                                                            
                                                            v9 = var16_10;
lbl64:
                                                            // 2 sources

                                                            if (v9 != null) return v1 /* !! */ ;
                                                            if (v1 /* !! */  == false) return false;
                                                            return true;
                                                        
                                                        }
                                                        v14 = new Object[2];
                                                        v14[1] = (double)(this.Y.a(new Object[0]).floatValue() * 50.0f * var4_3);
                                                        v14[0] = var12_8;
                                                        v6 /* !! */  = this.as.a(v14);
                                                    }
                                                    
                                                    if (var2_2 < 0L) break block74;
                                                    v7 = var16_10;
lbl80:
                                                    // 2 sources

                                                    if (v7 != null) break block74;
                                                
                                                    {
                                                        if (v6 /* !! */ ) break block75;
                                                        return false;
                                                    }
                                                }
                                                
                                                v17 = this;
                                                if (var2_2 < 0L) break block76;
                                                v18 = new Object[2];
                                                v18[1] = var5_4.getItem();
                                                v18[0] = var8_6;
                                                v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v17, (Object)v18, (long)9141227342354292591L, (long)var2_2);
                                            
                                            }
                                            
                                            if (var2_2 <= 0L) return v6 /* !! */ ;
                                            if (!v6 /* !! */ ) {
                                                return false;
                                            }
                                        
                                            v17 = this;
                                        }
                                        
                                        v21 = v17.S.a();
                                        v22 = DynamicTickMode.Tick;
                                    
                                        {
                                            if (v21 != v22) break block77;
                                            v27 = this;
                                            ** if (var2_2 < 0L) goto lbl-1000
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            v28 = new Object[2];
                                            v28[1] = (double)((float)this.U.a(new Object[0]).intValue() * 50.0f * var4_3);
                                            v28[0] = var12_8;
                                            if (!v27.at.a(v28)) {
                                                return false;
                                            } else {
                                                ** GOTO lbl139
                                            }
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            break block78;
                                        }
                                    }
                                    v27 = this;
                                }
                                
                                v29 = v27.S.a();
                                v30 = DynamicTickMode.Dynamic;
                            
                                if (v29 != v30) break block84;
                                var17_11 = 0.0f;
                                
                                v32 = this.T.a();
                                v33 = AvgLastMode.Avg;
                                v34 = var16_10;
                                if (var2_2 <= 0L) ** GOTO lbl175
                                if (v34 != null) break block79;
                                if (v32 == v33) {
                                }
                                ** GOTO lbl167
                            
                                v36 = new Object[1];
                                v36[0] = var6_5;
                                var17_11 = 20.0f - ISO88591PacketHelper.a(v36);
                                
                                break block80;
lbl167:
                                // 1 sources

                                v32 = this.T.a();
                                v33 = AvgLastMode.Min;
                            
                            }
                            
                            v34 = var16_10;
lbl175:
                            // 2 sources

                            if (v34 != null) break block81;
                            if (v32 == v33) {
                            }
                            ** GOTO lbl-1000
                        
                            v39 = new Object[1];
                            v39[0] = var14_9;
                            var17_11 = 20.0f - ISO88591PacketHelper.b(v39);
                            
                            if (var2_2 > 0L) {
                                break block80;
                            }
                        
lbl-1000:
                            // 2 sources

                            {
                                v42 = this;
                                v43 = var16_10;
                                if (var2_2 <= 0L) ** GOTO lbl213
                                if (v43 != null) break block82;
                            }
                            v32 = v42.T.a();
                            v33 = AvgLastMode.Last;
                        }
                        if (v32 == v33) {
                            var17_11 = 20.0f - ISO88591PacketHelper.d(new Object[0]);
                        }
                    }
                    v42 = this;
                }
                
                v44 = new Object[3];
                v44[2] = var5_4;
                v44[1] = var10_7;
                v43 = v44;
                v44[0] = Float.valueOf(-var17_11);
lbl213:
                // 2 sources

                v45 = (cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)v42, (Object)v43, (long)9064369052625035277L, (long)var2_2) - var4_3) == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                v46 = var16_10;
                if (var2_2 >= 0L) {
                    if (v46 != null) break block83;
                }
                ** GOTO lbl231
            
                {
                    if (v45 >= 0) break block84;
                    return false;
                }
            }
            v45 = ((ForceMode3)this.V.a()).a(new Object[0]);
        }
        
        v46 = var16_10;
lbl231:
        // 2 sources

        if (v46 != null) return (boolean)v45;
    
        {
            if (v45 == false) return true;
            return false;
        }
    }

    private float a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        long l2 = (l = bb ^ l) ^ 0x38FD822BA54FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = itemStack;
        objectArray2[0] = l2;
        return Mth.clamp((float)(((float)((LivingEntityAccessor)Aura.l.player).getTicksSinceLastAttack() + f) / ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4068115871039971676L, (long)l)), (float)0.0f, (float)1.0f);
    }

    private float b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x59142FAC948FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = itemStack;
        objectArray2[0] = l2;
        return (float)(1.0 / ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-602346213622347287L, (long)l) * 20.0);
    }

    /*
     * Exception decompiling
     */
    private double c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Entity a(Object[] var1_1) {
        block141: {
            block112: {
                block138: {
                    block139: {
                        block140: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = Aura.bb ^ var2_2;
                            var4_3 = v0 ^ 100045857573620L;
                            var6_4 = v0 ^ 24607313555238L;
                            var8_5 = v0 ^ 35031541518220L;
                            var10_6 = v0 ^ 49037884892656L;
                            var12_7 = v0 ^ 12969812505980L;
                            var15_8 = new ArrayList<LivingEntity>();
                            var14_9 = ZkmStringPool.a("r", (long)5748212327692031329L, (long)var2_2);
                            var16_10 = new ArrayList<Entity>();
                            var17_11 = true;
                            for (Entity var19_13 : Aura.l.level.entitiesForRendering()) {
                                block136: {
                                    block137: {
                                        block134: {
                                            block135: {
                                                block132: {
                                                    block133: {
                                                        block130: {
                                                            block131: {
                                                                block128: {
                                                                    block129: {
                                                                        block123: {
                                                                            block113: {
                                                                                block126: {
                                                                                    block127: {
                                                                                        block124: {
                                                                                            block125: {
                                                                                                block116: {
                                                                                                    block122: {
                                                                                                        block118: {
                                                                                                            block121: {
                                                                                                                block120: {
                                                                                                                    block119: {
                                                                                                                        block117: {
                                                                                                                            block114: {
                                                                                                                                block115: {
                                                                                                                                    
                                                                                                                                    
                                                                                                                                    v1 = var19_13 instanceof LivingEntity;
                                                                                                                                    if (var2_2 < 0L || var2_2 <= 0L || var14_9 != null) break block112;
                                                                                                                                
                                                                                                                                    if (v1) break block113;
                                                                                                                                    ** GOTO lbl27
                                                                                                                                
                                                                                                                                }
                                                                                                                                v4 = this.ao.a();
                                                                                                                            }
                                                                                                                            
                                                                                                                            v5 = var14_9;
lbl55:
                                                                                                                            // 2 sources

                                                                                                                            if (var2_2 <= 0L) ** GOTO lbl81
                                                                                                                            if (v5 != null) break block117;
                                                                                                                            if (!v4) ** GOTO lbl74
                                                                                                                            ** GOTO lbl62
                                                                                                                        
                                                                                                                        }
                                                                                                                        
                                                                                                                        v5 = var14_9;
lbl81:
                                                                                                                        // 2 sources

                                                                                                                        if (var2_2 <= 0L) ** GOTO lbl107
                                                                                                                        if (v5 != null) break block119;
                                                                                                                        if (!v4) ** GOTO lbl100
                                                                                                                        ** GOTO lbl88
                                                                                                                    
                                                                                                                    }
                                                                                                                    
                                                                                                                    v5 = var14_9;
lbl107:
                                                                                                                    // 2 sources

                                                                                                                    if (var2_2 <= 0L) ** GOTO lbl133
                                                                                                                    if (v5 != null) break block120;
                                                                                                                    if (!v4) ** GOTO lbl126
                                                                                                                    ** GOTO lbl114
                                                                                                                
                                                                                                                }
                                                                                                                
                                                                                                                v5 = var14_9;
lbl133:
                                                                                                                // 2 sources

                                                                                                                if (var2_2 <= 0L) ** GOTO lbl147
                                                                                                                if (v5 != null) break block121;
                                                                                                                if (!v4) break block122;
                                                                                                                ** GOTO lbl140
                                                                                                            
                                                                                                            }
                                                                                                            
                                                                                                            v5 = var14_9;
lbl147:
                                                                                                            // 2 sources

                                                                                                            if (v5 != null) break block116;
                                                                                                            if (!v4) break block122;
                                                                                                        
                                                                                                        }
                                                                                                        v4 = true;
                                                                                                        break block116;
                                                                                                    }
                                                                                                    v4 = false;
                                                                                                }
                                                                                                var20_14 = v4;
                                                                                                
                                                                                                v28 /* !! */  = (CallSite)var20_14;
                                                                                                v29 = var14_9;
                                                                                                if (var2_2 < 0L) ** GOTO lbl232
                                                                                                if (v29 != null) break block123;
                                                                                                if (v28 /* !! */  == false) break block113;
                                                                                                ** GOTO lbl169
                                                                                            
                                                                                                if (var2_2 > 0L) continue;
                                                                                            }
                                                                                            v36 = new Object[1];
                                                                                            v36[0] = var10_6;
                                                                                            cfr_temp_1 = var19_13.getEyePosition().distanceTo(Aura.l.player.getEyePosition()) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)5525138262193779695L, (long)var2_2);
                                                                                            v32 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                        }
                                                                                        
                                                                                        v33 = var14_9;
lbl196:
                                                                                        // 2 sources

                                                                                        if (v33 != null) break block126;
                                                                                        if (v32 <= 0) break block127;
                                                                                        ** GOTO lbl202
                                                                                    
                                                                                        if (var2_2 > 0L) continue;
                                                                                    }
                                                                                    var16_10.add(var19_13);
                                                                                    v32 = (double)false;
                                                                                }
                                                                                var17_11 = v32;
                                                                            }
                                                                            v42 = new Object[2];
                                                                            v42[1] = var8_5;
                                                                            v42[0] = var19_13;
                                                                            v28 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v42, (long)5600606145032255472L, (long)var2_2);
                                                                        }
                                                                        
                                                                        v29 = var14_9;
lbl232:
                                                                        // 2 sources

                                                                        if (var2_2 >= 0L) {
                                                                            if (v29 != null) break block128;
                                                                            if (v28 /* !! */  != false) break block129;
                                                                        }
                                                                        ** GOTO lbl249
                                                                    
                                                                        if (var2_2 > 0L) continue;
                                                                    }
                                                                    v44 = new Object[1];
                                                                    v44[0] = var4_3;
                                                                    cfr_temp_2 = var19_13.getEyePosition().distanceTo(Aura.l.player.getEyePosition()) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)5618636339051087700L, (long)var2_2);
                                                                    v28 /* !! */  = (CallSite)(cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1));
                                                                }
                                                                
                                                                v29 = var14_9;
lbl249:
                                                                // 2 sources

                                                                if (var2_2 > 0L) {
                                                                    if (v29 != null) break block130;
                                                                    if (v28 /* !! */  <= 0) break block131;
                                                                }
                                                                ** GOTO lbl266
                                                            
                                                                if (var2_2 >= 0L) continue;
                                                            }
                                                            v46 = new Object[1];
                                                            v46[0] = var10_6;
                                                            cfr_temp_3 = var19_13.getEyePosition().distanceTo(Aura.l.player.getEyePosition()) - ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)5525138262193779695L, (long)var2_2);
                                                            v28 /* !! */  = (CallSite)(cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1));
                                                        }
                                                        
                                                        v29 = var14_9;
lbl266:
                                                        // 2 sources

                                                        if (v29 != null) break block132;
                                                        if (v28 /* !! */  <= 0) break block133;
                                                        ** GOTO lbl272
                                                    
                                                        if (var2_2 >= 0L) continue;
                                                    }
                                                    v28 /* !! */  = (CallSite)((LivingEntity)var19_13).isDeadOrDying();
                                                }
                                                
                                                v49 = var14_9;
lbl295:
                                                // 2 sources

                                                if (var2_2 >= 0L) {
                                                    if (v49 != null) break block134;
                                                    if (v28 /* !! */  == false) break block135;
                                                }
                                                ** GOTO lbl308
                                            
                                                if (var2_2 >= 0L) continue;
                                            }
                                            v28 /* !! */  = (CallSite)((cfr_temp_4 = ((LivingEntity)var19_13).getHealth() + ((LivingEntity)var19_13).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1));
                                        }
                                        
                                        v49 = var14_9;
lbl308:
                                        // 2 sources

                                        if (v49 != null) break block136;
                                        if (v28 /* !! */  > 0) break block137;
                                    
                                        if (var2_2 >= 0L) continue;
                                    }
                                    var15_8.add((LivingEntity)var19_13);
                                    v28 /* !! */  = (CallSite)var16_10.add(var19_13);
                                }
                                if (var2_2 >= 0L) continue;
                            }
                            
                            v54 = this.R.a();
                            v55 = var14_9;
                            if (var2_2 < 0L) ** GOTO lbl360
                            if (v55 != null) break block138;
                            if (v54 != HighestLowestMode3.Highest) break block139;
                            ** GOTO lbl330
                        
                        }
                        v57 = var16_10.stream().max(Comparator.comparing((Function<Entity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$1(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Float;)())).orElse(null);
                        return (Entity)v57;
                    }
                    v54 = this.Q.a();
                }
                
                v55 = var14_9;
lbl360:
                // 2 sources

                if (v55 != null) return (Entity)v54;
                if (v54 != DistanceHealthMode4.Health) break block141;
                ** GOTO lbl366
            
            }
            
            if (v1) {
                return var15_8.stream().min(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$2(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).orElse(null);
            }
        
        }
        v54 = var16_10.stream().min(Comparator.comparing((Function<Entity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTarget$3(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Float;)())).orElse(null);
        return (Entity)v54;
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
        block46: {
            block45: {
                block44: {
                    block43: {
                        long l4 = l3 = bb ^ 0xD9EAAD9DCEL;
                        l2 = l4 ^ 0x3C400E9236D2L;
                        l = l4 ^ 0x4A596381F9E5L;
                        callSite = ZkmStringPool.a("r", (long)-946734653880637320L, (long)l3);
                        
                        entityType3 = entityType;
                        entityType2 = EntityTypes.PLAYER;
                        if (callSite != null) break block43;
                    
                        {
                            if (entityType3 == entityType2) return true;
                        }
                        entityType3 = entityType;
                        entityType2 = EntityTypes.VILLAGER;
                    }
                    
                    if (callSite != null) break block44;
                
                    {
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.ARMOR_STAND;
                }
                
                if (callSite != null) break block45;
            
                {
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.FIREBALL;
            }
            
            if (callSite != null) break block46;
        
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.SHULKER_BULLET;
        }
        if (entityType3 == entityType2) return true;
        
        bl = EntityHelper15.e(new Object[]{entityType});
        if (callSite != null) return bl;
    
        {
            if (bl) return true;
            if (EntityHelper15.f(new Object[]{entityType})) return true;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = entityType;
        if (EntityHelper15.c(objectArray)) return true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = entityType;
        if (!EntityHelper15.d(objectArray2)) return false;
        return true;
    }

    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x5B48B40F808AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.ar.i(objectArray2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block211: {
            block209: {
                block210: {
                    block199: {
                        block200: {
                            block207: {
                                block208: {
                                    block205: {
                                        block206: {
                                            block203: {
                                                block204: {
                                                    block201: {
                                                        block202: {
                                                            block198: {
                                                                block193: {
                                                                    block194: {
                                                                        block197: {
                                                                            block196: {
                                                                                block195: {
                                                                                    block184: {
                                                                                        block185: {
                                                                                            block192: {
                                                                                                block186: {
                                                                                                    block187: {
                                                                                                        block191: {
                                                                                                            block190: {
                                                                                                                block189: {
                                                                                                                    block188: {
                                                                                                                        block182: {
                                                                                                                            block183: {
                                                                                                                                block181: {
                                                                                                                                    var4_2 = (Entity)var1_1[0];
                                                                                                                                    var2_3 = (Long)var1_1[1];
                                                                                                                                    v0 = var2_3 = Aura.bb ^ var2_3;
                                                                                                                                    var5_4 = v0 ^ 86705838616992L;
                                                                                                                                    var7_5 = v0 ^ 79564500663148L;
                                                                                                                                    var9_6 = v0 ^ 72102774540216L;
                                                                                                                                    var11_7 = v0 ^ 36701958356839L;
                                                                                                                                    var13_8 = v0 ^ 53221527022610L;
                                                                                                                                    var15_9 = v0 ^ 60451405549037L;
                                                                                                                                    var17_10 = v0 ^ 674669908933L;
                                                                                                                                    var19_11 = ZkmStringPool.a("r", (long)-6233883488949488680L, (long)var2_3);
                                                                                                                                    
                                                                                                                                    v1 = new Object[2];
                                                                                                                                    v1[1] = var4_2;
                                                                                                                                    v1[0] = var5_4;
                                                                                                                                    v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)-6337839543512483905L, (long)var2_3);
                                                                                                                                    if (var19_11 != null) break block181;
                                                                                                                                    if (v2 /* !! */  == false) {
                                                                                                                                        return false;
                                                                                                                                    }
                                                                                                                                
                                                                                                                                    v2 /* !! */  = (CallSite)(var4_2 instanceof Creaking);
                                                                                                                                }
                                                                                                                                
                                                                                                                                if (var19_11 != null) break block182;
                                                                                                                                if (v2 /* !! */  == false) break block183;
                                                                                                                            
                                                                                                                                var20_12 = (Creaking)var4_2;
                                                                                                                                
                                                                                                                                v2 /* !! */  = (CallSite)var20_12.isHeartBound();
                                                                                                                                v6 = var19_11;
                                                                                                                                if (var2_3 >= 0L) {
                                                                                                                                    if (v6 != null) break block182;
                                                                                                                                    if (v2 /* !! */  != false) {
                                                                                                                                        return false;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                ** GOTO lbl57
                                                                                                                            
                                                                                                                            }
                                                                                                                            v2 /* !! */  = (CallSite)this.af.a();
                                                                                                                        }
                                                                                                                        
                                                                                                                        v6 = var19_11;
lbl57:
                                                                                                                        // 2 sources

                                                                                                                        if (var2_3 < 0L) ** GOTO lbl194
                                                                                                                        if (v6 != null) break block184;
                                                                                                                        if (v2 /* !! */  == false) break block185;
                                                                                                                        ** GOTO lbl64
                                                                                                                    
                                                                                                                        v14 = var4_2;
                                                                                                                    }
                                                                                                                    
                                                                                                                    v18 /* !! */  = ((Player)v14).isCreative();
                                                                                                                    v19 = var19_11;
                                                                                                                    if (var2_3 >= 0L) {
                                                                                                                        if (v19 != null) break block189;
                                                                                                                        if (v18 /* !! */ ) {
                                                                                                                            return false;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    ** GOTO lbl115
                                                                                                                
                                                                                                                    v18 /* !! */  = var4_2 instanceof RemotePlayerSubclass;
                                                                                                                }
                                                                                                                
                                                                                                                v19 = var19_11;
lbl115:
                                                                                                                // 2 sources

                                                                                                                if (var2_3 >= 0L) {
                                                                                                                    if (v19 != null) break block190;
                                                                                                                    if (v18 /* !! */ ) {
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                }
                                                                                                                ** GOTO lbl134
                                                                                                            
                                                                                                                v24 = new Object[2];
                                                                                                                v24[1] = var17_10;
                                                                                                                v24[0] = EntityTypes.PLAYER;
                                                                                                                v18 /* !! */  = this.ar.i(v24);
                                                                                                            }
                                                                                                            
                                                                                                            v19 = var19_11;
lbl134:
                                                                                                            // 2 sources

                                                                                                            if (var2_3 >= 0L) {
                                                                                                                if (v19 != null) break block191;
                                                                                                                if (!v18 /* !! */ ) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            ** GOTO lbl153
                                                                                                        
                                                                                                            v27 = new Object[2];
                                                                                                            v27[1] = var9_6;
                                                                                                            v27[0] = var4_2;
                                                                                                            v18 /* !! */  = ZkmStringPool.a("r", (Object)v27, (long)-6053161646527652005L, (long)var2_3);
                                                                                                        }
                                                                                                        
                                                                                                        v19 = var19_11;
lbl153:
                                                                                                        // 2 sources

                                                                                                        if (v19 != null) return v18 /* !! */ ;
                                                                                                        if (v18 /* !! */  == false) return true;
                                                                                                        return this.ah.a();
                                                                                                    
                                                                                                    }
                                                                                                    v10 = var4_2 instanceof LivingEntity;
                                                                                                }
                                                                                                
                                                                                                v11 = var19_11;
lbl166:
                                                                                                // 2 sources

                                                                                                if (var2_3 < 0L) ** GOTO lbl184
                                                                                                if (v11 != null) break block192;
                                                                                                if (v10 == false) return false;
                                                                                                ** GOTO lbl173
                                                                                            
                                                                                            }
                                                                                            
                                                                                            v11 = var19_11;
lbl184:
                                                                                            // 2 sources

                                                                                            if (v11 != null) return v10;
                                                                                            if (v10 == false) return false;
                                                                                            return true;
                                                                                        
                                                                                        }
                                                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof Player);
                                                                                    }
                                                                                    
                                                                                    v6 = var19_11;
lbl194:
                                                                                    // 2 sources

                                                                                    if (var2_3 <= 0L) ** GOTO lbl272
                                                                                    if (v6 != null) break block193;
                                                                                    if (v2 /* !! */  == false) break block194;
                                                                                    ** GOTO lbl201
                                                                                
                                                                                    v35 = var4_2;
                                                                                }
                                                                                
                                                                                v39 /* !! */  = ((Player)v35).isCreative();
                                                                                v40 = var19_11;
                                                                                if (var2_3 >= 0L) {
                                                                                    if (v40 != null) break block196;
                                                                                    if (v39 /* !! */ ) {
                                                                                        return false;
                                                                                    }
                                                                                }
                                                                                ** GOTO lbl237
                                                                            
                                                                                v39 /* !! */  = var4_2 instanceof RemotePlayerSubclass;
                                                                            }
                                                                            
                                                                            v40 = var19_11;
lbl237:
                                                                            // 2 sources

                                                                            if (var2_3 > 0L) {
                                                                                if (v40 != null) break block197;
                                                                                if (v39 /* !! */ ) {
                                                                                    return false;
                                                                                }
                                                                            }
                                                                            ** GOTO lbl256
                                                                        
                                                                            v45 = new Object[2];
                                                                            v45[1] = var9_6;
                                                                            v45[0] = var4_2;
                                                                            v39 /* !! */  = ZkmStringPool.a("r", (Object)v45, (long)-6053161646527652005L, (long)var2_3);
                                                                        }
                                                                        
                                                                        v40 = var19_11;
lbl256:
                                                                        // 2 sources

                                                                        if (v40 != null) return v39 /* !! */ ;
                                                                        if (v39 /* !! */ ) {
                                                                            return this.ah.a();
                                                                        }
                                                                    
                                                                        v39 /* !! */  = this.ag.a();
                                                                        return v39 /* !! */ ;
                                                                    }
                                                                    v2 /* !! */  = (CallSite)(var4_2 instanceof Villager);
                                                                }
                                                                
                                                                v6 = var19_11;
lbl272:
                                                                // 2 sources

                                                                if (var2_3 >= 0L) {
                                                                    if (v6 != null) break block198;
                                                                    if (v2 /* !! */  != false) {
                                                                        return this.ai.a();
                                                                    }
                                                                }
                                                                ** GOTO lbl287
                                                            
                                                                v2 /* !! */  = (CallSite)this.al.a();
                                                            }
                                                            
                                                            v6 = var19_11;
lbl287:
                                                            // 2 sources

                                                            if (v6 != null) break block199;
                                                            if (v2 /* !! */  != false) break block200;
                                                            ** GOTO lbl293
                                                        
                                                            var20_12 = (ZombifiedPiglin)var4_2;
                                                            
                                                            v53 = new Object[2];
                                                            v53[1] = var13_8;
                                                            v53[0] = var20_12;
                                                            v2 /* !! */  = (CallSite)ClientComponent85.b(v53);
                                                            v54 = var19_11;
                                                            if (var2_3 > 0L) {
                                                                if (v54 != null) break block201;
                                                                if (v2 /* !! */  == false) {
                                                                    return false;
                                                                }
                                                            }
                                                            ** GOTO lbl328
                                                        
                                                        }
                                                        v2 /* !! */  = (CallSite)(var4_2 instanceof EnderMan);
                                                    }
                                                    
                                                    v54 = var19_11;
lbl328:
                                                    // 2 sources

                                                    if (v54 != null) break block203;
                                                    if (v2 /* !! */  == false) break block204;
                                                
                                                    var20_12 = (EnderMan)var4_2;
                                                    
                                                    v2 /* !! */  = (CallSite)ClientComponent85.a(new Object[]{var20_12});
                                                    v58 = var19_11;
                                                    if (var2_3 >= 0L) {
                                                        if (v58 != null) break block203;
                                                        if (v2 /* !! */  == false) {
                                                            return false;
                                                        }
                                                    }
                                                    ** GOTO lbl353
                                                
                                                }
                                                v2 /* !! */  = (CallSite)(var4_2 instanceof IronGolem);
                                            }
                                            
                                            v58 = var19_11;
lbl353:
                                            // 2 sources

                                            if (v58 != null) break block205;
                                            if (v2 /* !! */  == false) break block206;
                                        
                                            var20_12 = (IronGolem)var4_2;
                                            
                                            v62 = new Object[2];
                                            v62[1] = var20_12;
                                            v62[0] = var15_9;
                                            v2 /* !! */  = (CallSite)ClientComponent85.c(v62);
                                            v63 = var19_11;
                                            if (var2_3 >= 0L) {
                                                if (v63 != null) break block205;
                                                if (v2 /* !! */  == false) {
                                                    return false;
                                                }
                                            }
                                            ** GOTO lbl382
                                        
                                        }
                                        v2 /* !! */  = (CallSite)(var4_2 instanceof Wolf);
                                    }
                                    
                                    v63 = var19_11;
lbl382:
                                    // 2 sources

                                    if (v63 != null) break block207;
                                    if (v2 /* !! */  == false) break block208;
                                
                                    var20_12 = (Wolf)var4_2;
                                    
                                    v2 /* !! */  = (CallSite)ClientComponent85.d(new Object[]{var20_12});
                                    v67 = var19_11;
                                    if (var2_3 >= 0L) {
                                        if (v67 != null) break block207;
                                        if (v2 /* !! */  == false) {
                                            return false;
                                        }
                                    }
                                    ** GOTO lbl407
                                
                                }
                                v2 /* !! */  = (CallSite)(var4_2 instanceof Llama);
                            }
                            
                            v67 = var19_11;
lbl407:
                            // 2 sources

                            if (v67 != null) break block199;
                            if (v2 /* !! */  == false) break block200;
                        
                            var20_12 = (Llama)var4_2;
                            
                            v2 /* !! */  = (CallSite)var20_12.isAggressive();
                            v71 = var19_11;
                            if (var2_3 >= 0L) {
                                if (v71 != null) break block199;
                                if (v2 /* !! */  == false) {
                                    return false;
                                }
                            }
                            ** GOTO lbl432
                        
                        }
                        v2 /* !! */  = (CallSite)(var4_2 instanceof ArmorStand);
                    }
                    
                    v71 = var19_11;
lbl432:
                    // 2 sources

                    if (v71 != null) break block209;
                    if (v2 /* !! */  == false) break block210;
                    ** GOTO lbl438
                
                }
                v79 = new Object[2];
                v79[1] = var11_7;
                v79[0] = var4_2;
                v2 /* !! */  = (CallSite)EntityHelper15.a(v79);
            }
            
            v75 = var19_11;
lbl465:
            // 2 sources

            if (var2_3 >= 0L) {
                if (v75 != null) break block211;
                if (v2 /* !! */  != false) {
                    return this.aj.a();
                }
            }
            ** GOTO lbl484
        
            v82 = new Object[2];
            v82[1] = var7_5;
            v82[0] = var4_2;
            v2 /* !! */  = (CallSite)EntityHelper15.b(v82);
        }
        
        v75 = var19_11;
lbl484:
        // 2 sources

        if (v75 != null) return (boolean)v2 /* !! */ ;
        if (v2 /* !! */  != false) {
            return this.ak.a();
        }
    
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x13DBF9851085L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (SilentAltMode2)this.X.a();
        objectArray2[1] = itemStack -> {
            long l = bb ^ 0x312B17E66F2CL;
            long l2 = l ^ 0x1566A4CC991DL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = itemStack.getItem();
            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)247794599013178262L, (long)l);
        };
        objectArray2[0] = l2;
        return ClientComponent118.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x3C1449915AD4L;
        CallSite callSite = ZkmStringPool.a("r", (long)-4325815910499460781L, (long)l);
        
        bl = this.aa.a();
        if (callSite != null) return bl;
    
        {
            if (!bl) return true;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = item;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4559473865869420449L, (long)l) == false) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] var1_1) {
        block40: {
            block38: {
                block39: {
                    block36: {
                        block37: {
                            var2_2 = (Item)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var3_3 = Aura.bb ^ var3_3;
                            var5_4 = ZkmStringPool.a("r", (long)-1146529185434342734L, (long)var3_3);
                            
                            v0 = var2_2.builtInRegistryHolder().is(ItemTags.SWORDS);
                            if (var5_4 != null) break block36;
                        
                            {
                                if (!v0) ** GOTO lbl31
                                v5 = this.Z.a();
                                v6 = SwordAxeMode2.Axe;
                                if (var3_3 <= 0L) break block37;
                            }
                            if (v5 == v6) ** GOTO lbl31
                            v5 = this.Z.a();
                            v6 = SwordAxeMode2.Mace;
                        }
                        
                        if (v5 != v6) return true;
lbl31:
                        // 3 sources

                        v0 = var2_2 instanceof MaceItem;
                    
                    }
                    
                    if (var3_3 <= 0L || var5_4 != null) break block38;
                
                    {
                        if (!v0) ** GOTO lbl60
                        v12 = this.Z.a();
                        v13 = SwordAxeMode2.Axe;
                        if (var3_3 < 0L) break block39;
                    }
                    if (v12 == v13) ** GOTO lbl60
                    v12 = this.Z.a();
                    v13 = SwordAxeMode2.Sword;
                }
                
                if (v12 != v13) return true;
lbl60:
                // 3 sources

                v0 = var2_2 instanceof AxeItem;
            
            }
            
            if (v0 == false) return false;
        
            {
                v18 = this.Z.a();
                v19 = SwordAxeMode2.Sword;
                if (var3_3 <= 0L || var5_4 != null) break block40;
                if (v18 == v19) return false;
            }
            v18 = this.Z.a();
            v19 = SwordAxeMode2.Mace;
        }
        
        if (v18 == v19) return false;
        return true;
    
    }

    private static /* synthetic */ Float lambda$getTarget$3(Entity entity) {
        return Float.valueOf(entity.distanceTo((Entity)Aura.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$2(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    private static /* synthetic */ Float lambda$getTarget$1(Entity entity) {
        return Float.valueOf(entity.distanceTo((Entity)Aura.l.player));
    }

    private static /* synthetic */ Float lambda$getTarget$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }

    static {
        bb = 22586074491189L;
        fb = new HashMap(13);
        x = new Aura();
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

