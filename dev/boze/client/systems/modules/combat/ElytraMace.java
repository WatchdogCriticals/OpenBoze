/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.component.DataComponentType
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket
 *  net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket
 *  net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.component.AttackRange
 *  net.minecraft.world.item.equipment.Equippable
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.EquipChestSelectMaceMode;
import dev.boze.client.enums.EquipRiseMode;
import dev.boze.client.enums.GrimRocketGhostMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.RocketMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent115;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent97;
import dev.boze.client.gui.components.ClientComponent98;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.ClientHelper9;
import dev.boze.client.utils.EntityHelper10;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ElytraMace
extends Module {
    public static final ElytraMace x;
    public final ModeOption y;
    public final ModeOption z;
    public final RangeSliderOption A;
    public final SliderOption B;
    public final RangeSliderOption C;
    public final ValueSetting2 D;
    public final ToggleOption E;
    public final ValueSetting2 F;
    public final ValueSetting2 G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ToggleOption J;
    public final ModeOption K;
    private final TargetComponent1 L;
    public static boolean M;
    private EquipRiseMode N;
    private LivingEntity O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private double T;
    private float U;
    private int V;
    private float W;
    private float X;
    private boolean Y;
    private int Z;
    private final ClientComponent115 aa;
    private boolean ab;
    private boolean ac;
    private final ClientComponent97 ad;
    private boolean ae;
    private EquipChestSelectMaceMode af;
    private int ag;
    private int ah;
    private boolean ai;
    private int aj;
    private int ak;
    private float[] al;
    private int am;
    private boolean an;
    private int ao;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(String string) {
        block5: {
            long l = bb ^ 0x40CBAC8C342AL;
            
            if (!M) return;
        
            if (ElytraMace.l.player != null) break block5;
            return;
        }
        System.out.println("[ElytraMace @" + ElytraMace.l.player.tickCount + "] " + string);
    }

    private ElytraMace() {
        long l;
        long l2 = l = bb ^ 0x43327367B7F3L;
        long l3 = l2 ^ 0x812A47D22AFL;
        long l4 = l2 ^ 0xC3BF702042EL;
        long l5 = l2 ^ 0x2A67E65F9982L;
        super("ElytraMace", "Climb above a target, dive into it with rockets\nand mace it with a mid-air chestplate swap\nDoesn't flag anticheats directly, but looks very suspicious\nUse at your own risk\n", HudGraphMode.Combat, l5);
        this.y = new ModeOption("Mode", GrimRocketGhostMode.Normal, "How the module acts\n - Normal: packet swaps and the ControlRocket rotation channel\n - GrimRocket: Normal, riding Grim's firework window on the climb and dive,\n   and holding at the apex without packets instead of rockets\n - Ghost: ghost rotations and vanilla key presses only\n   Mace, rockets and the chestplate (or elytra) must be in the hotbar\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x7D861D1341BCL;
                    long l2 = l ^ 0x39C4C5FD4800L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6166690400366057553L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-6330233768768258777L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ModeOption("Swap", SilentAltMode.Silent, "Swap mode for the mace and rockets\n - Normal: Regular hotbar swap\n - Silent: Silent swap via packet\n - Alt: Alt swap via inventory click\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x6EA08955F33CL;
                    long l2 = l ^ 0x33E72F9C38F3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1795688195197244719L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1808003465350175111L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new RangeSliderOption("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed for ghost rotations", () -> {
            long l = bb ^ 0x89A7D7AF0CAL;
            long l2 = l ^ 0x55DDDBB33B05L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1936890511133530737L, (long)l);
        });
        this.B = new SliderOption("Speed", 6.0, 0.5, 10.0, 0.1, "Hard speed cap in blocks per tick on the climb and dive\nkm/h = this x 72\n", this::b);
        this.C = new RangeSliderOption("ApexHeight", new double[]{19.0, 21.0}, 5.0, 128.0, 1.0, "Preferred height above the target to climb to before diving");
        this.D = new ValueSetting2("TargetRange", 32, 2, 64, 1, "Horizontal range to pick a target in");
        this.E = new ToggleOption("Sticky", false, "Stick to the same target when possible");
        this.F = new ValueSetting2("SwapTicks", 1, 1, 3, 1, "Ticks between the chestplate swap and the attack\nThe server needs one tick in between to drop the glide flag, or the smash bonus is lost\nHigher is safer against packet jitter but strikes lower\n");
        this.G = new ValueSetting2("AcquireTimeout", 60, 10, 400, 5, "Ticks to hover at the apex with no target before disabling");
        this.H = new ToggleOption("MultiTask", false, "Allow rocket swaps while eating, drinking, or using another item");
        this.I = new ToggleOption("Repeat", true, "Put the elytra back on right after the strike and climb for the next one");
        this.J = new ToggleOption("EnableEFly", false, "Turn ElytraFly on when disabling mid-glide, so it holds you where the run ended");
        this.K = new ModeOption(l4, "Mode", RocketMode.ControlRocket, "ElytraFly mode to hand off to", () -> {
            Object object;
            CallSite callSite;
            long l;
            block13: {
                block12: {
                    l = bb ^ 0x53A90710448BL;
                    long l2 = l ^ 0xEEEA1D98F44L;
                    callSite = ZkmStringPool.a("r", (long)-5810578173911522664L, (long)l);
                    
                    object = this.J.a();
                    if (callSite != null) break block12;
                
                    {
                        if (!object) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5863567301347185104L, (long)l);
                }
                
                if (callSite != null) break block13;
            
                {
                    if (object) return false;
                }
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)-5814585607132699005L, (long)l);
            }
            
            if (callSite != null) return object;
            if (object) return false;
            return true;
        
        }, this.J);
        this.L = new TargetComponent1();
        this.N = EquipRiseMode.Rise;
        this.O = null;
        this.P = 0;
        this.Q = 0;
        this.R = -1;
        this.S = 0;
        this.T = Double.NaN;
        this.U = 0.0f;
        this.V = -1;
        this.W = 0.0f;
        this.X = 0.0f;
        this.Y = false;
        this.Z = -6;
        this.aa = new ClientComponent115();
        this.ab = false;
        this.ac = false;
        this.ad = new ClientComponent97(ElytraMace::a, l3);
        this.ae = false;
        this.af = EquipChestSelectMaceMode.None;
        this.ag = -1;
        this.ah = -1;
        this.ai = false;
        this.aj = 0;
        this.ak = -1;
        this.al = null;
        this.am = -1;
        this.an = false;
        this.ao = 0;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = bb ^ l) ^ 0x797B9A42DCEL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3484170294924950943L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-3609560616416847639L, (long)l);
            if (callSite != null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != GrimRocketGhostMode.Ghost) break block8;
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
    public boolean b() {
        ElytraMace elytraMace;
        long l;
        block7: {
            l = bb ^ 0x4D0A2067C18AL;
            long l2 = l ^ 0x104D86AE0A45L;
            CallSite callSite = ZkmStringPool.a("r", (long)3052793265237141401L, (long)l);
            
            elytraMace = this;
            if (callSite != null) break block7;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray, (long)3143919600696912689L, (long)l) != false) return false;
            }
            elytraMace = this;
        }
        
        if (elytraMace.y.a() != GrimRocketGhostMode.GrimRocket) return false;
        return true;
    
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.N.toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        EquipRiseMode equipRiseMode;
        long l;
        block76: {
            boolean bl;
            block74: {
                boolean bl2;
                boolean bl3;
                boolean bl4;
                block75: {
                    block73: {
                        boolean bl5;
                        LivingEntity livingEntity;
                        long l2;
                        long l3;
                        block71: {
                            CallSite callSite;
                            long l4;
                            block72: {
                                long l5;
                                block69: {
                                    block70: {
                                        long l6;
                                        long l7;
                                        block68: {
                                            long l8;
                                            block67: {
                                                boolean bl6;
                                                long l9;
                                                long l10;
                                                block66: {
                                                    boolean bl7;
                                                    l = (Long)objectArray[0];
                                                    long l11 = l;
                                                    l10 = l11 ^ 0x6DC56EF633CEL;
                                                    l7 = l11 ^ 0x2EAFD6344404L;
                                                    l4 = l11 ^ 0x785706ED6A76L;
                                                    long l12 = l11 ^ 0x3D997572FDFCL;
                                                    l3 = l11 ^ 0x635635A71643L;
                                                    l6 = l11 ^ 0x725D0F32DBA4L;
                                                    long l13 = l11 ^ 0x4A29D8B59B53L;
                                                    l9 = l11 ^ 0x6C1A0E3B1D11L;
                                                    l5 = l11 ^ 0x5755B4266EBL;
                                                    l8 = l11 ^ 0x7E82BCC8B071L;
                                                    l2 = l11 ^ 0x67EE636DF1E4L;
                                                    this.O = null;
                                                    this.P = 0;
                                                    this.Q = 0;
                                                    this.R = -1;
                                                    this.S = 0;
                                                    this.T = Double.NaN;
                                                    this.V = -1;
                                                    this.Y = false;
                                                    this.Z = -6;
                                                    this.aa.d(new Object[0]);
                                                    this.an = false;
                                                    this.af = EquipChestSelectMaceMode.None;
                                                    this.ag = -1;
                                                    this.ah = -1;
                                                    this.ai = false;
                                                    this.aj = 0;
                                                    this.ak = -1;
                                                    this.al = null;
                                                    CallSite callSite2 = ZkmStringPool.a("r", (long)-307140479710464392L, (long)l);
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l13;
                                                    this.ad.a(objectArray2);
                                                    CallSite callSite3 = callSite2;
                                                    
                                                    this.ae = false;
                                                    bl7 = this.ab = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)-483621644932951852L, (long)l);
                                                
                                                    {
                                                        if (!bl7) break block66;
                                                    }
                                                    Object[] objectArray3 = new Object[2];
                                                    objectArray3[1] = l12;
                                                    objectArray3[0] = false;
                                                    ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray3, (long)-407551864203720644L, (long)l);
                                                }
                                                Object[] objectArray4 = new Object[1];
                                                objectArray4[0] = l10;
                                                if (!ClientComponent80.a(objectArray4)) {
                                                    return;
                                                }
                                                
                                                bl6 = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
                                            
                                                bl4 = bl6;
                                                
                                                ElytraMace elytraMace = this;
                                            
                                                {
                                                    elytraMace.ac = bl4;
                                                    Object[] objectArray5 = new Object[1];
                                                    objectArray5[0] = l9;
                                                    if (!ClientComponent115.b(objectArray5)) break block67;
                                                }
                                                Object[] objectArray6 = new Object[2];
                                                objectArray6[1] = "Can't start elytra flying while crawling";
                                                objectArray6[0] = l3;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-464140360899723916L, (long)l);
                                                return;
                                            }
                                            Object[] objectArray7 = new Object[1];
                                            objectArray7[0] = l8;
                                            CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-303038150939799798L, (long)l);
                                            
                                            
                                            if (callSite4 == null) break block68;
                                        
                                            Object[] objectArray8 = new Object[2];
                                            objectArray8[1] = callSite4;
                                            objectArray8[0] = l3;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-464140360899723916L, (long)l);
                                            return;
                                        
                                        }
                                        
                                        Object[] objectArray9 = new Object[1];
                                        objectArray9[0] = l6;
                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-414313398773105968L, (long)l) == false) break block69;
                                    
                                        Object[] objectArray10 = new Object[1];
                                        objectArray10[0] = l7;
                                        CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-300386848875469000L, (long)l);
                                        
                                        
                                        if (callSite5 == null) break block70;
                                    
                                        Object[] objectArray11 = new Object[2];
                                        objectArray11[1] = callSite5;
                                        objectArray11[0] = l3;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-464140360899723916L, (long)l);
                                        return;
                                    
                                    }
                                    
                                    break block71;
                                
                                }
                                
                                
                                if (bl4) break block72;
                            
                            
                                {
                                    Object[] objectArray12 = new Object[1];
                                    objectArray12[0] = l5;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-462302446633169007L, (long)l) != -1) break block72;
                                }
                                Object[] objectArray13 = new Object[2];
                                objectArray13[1] = "No elytra";
                                objectArray13[0] = l3;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)-464140360899723916L, (long)l);
                                return;
                            }
                            
                            Object[] objectArray14 = new Object[1];
                            objectArray14[0] = l4;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-300620725048505567L, (long)l);
                        
                            
                            if (callSite != -1) break block71;
                        
                            {
                                if (ElytraMace.l.player.getMainHandItem().getItem() instanceof MaceItem) break block71;
                            }
                            Object[] objectArray15 = new Object[2];
                            objectArray15[1] = "No mace";
                            objectArray15[0] = l3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)-464140360899723916L, (long)l);
                            return;
                        }
                        Object[] objectArray16 = new Object[2];
                        objectArray16[1] = false;
                        objectArray16[0] = l2;
                        this.O = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)-507771124169522729L, (long)l);
                        
                        livingEntity = this.O;
                    
                        
                        if (livingEntity == null) {
                            Object[] objectArray17 = new Object[2];
                            objectArray17[1] = "No target in range";
                            objectArray17[0] = l3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-464140360899723916L, (long)l);
                            return;
                        }
                    
                        
                        this.U = ElytraMace.l.player.getYRot();
                        bl5 = ElytraMace.l.player.isFallFlying();
                    
                        {
                            if (!bl5) break block73;
                        }
                        
                        if (!(ElytraMace.l.player.getY() >= ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-291626295562832640L, (long)l))) break block73;
                    
                        bl3 = true;
                        break block75;
                    }
                    bl3 = false;
                }
                bl = bl3;
                
                ElytraMace elytraMace = this;
                bl2 = bl4;
            
                {
                    if (bl2) break block74;
                }
                equipRiseMode = EquipRiseMode.Equip;
                break block76;
            }
            
            equipRiseMode = bl ? EquipRiseMode.Acquire : EquipRiseMode.Rise;
        
        }
        elytraMace.N = equipRiseMode;
        String string = String.valueOf((Object)this.N);
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-291626295562832640L, (long)l);
        String string2 = this.O.getScoreboardName();
        ZkmStringPool.a("r", (Object)("onEnable target=" + string2 + " apexY=" + (double)callSite + " phase=" + string), (long)-452112701017343644L, (long)l);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void l() {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block29: {
            block30: {
                block27: {
                    block28: {
                        block26: {
                            block25: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                var4_3 = v0 ^ 41356274426345L;
                                var6_4 = v0 ^ 134357858114328L;
                                var8_5 = v0 ^ 112530116765674L;
                                var10_6 = v0 ^ 114944700458690L;
                                var12_7 = v0 ^ 25056549821052L;
                                var14_8 = v0 ^ 120195048016102L;
                                var16_9 = v0 ^ 63794823760259L;
                                var18_10 = v0 ^ 121427232655947L;
                                var20_11 = v0 ^ 84856604177612L;
                                var22_12 = ZkmStringPool.a("r", (long)2998158219509703775L, (long)var2_2);
                                
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                v2 /* !! */  = ClientComponent80.a(v1);
                                if (var22_12 != null) break block25;
                            
                                {
                                    if (v2 /* !! */  == 0) return;
                                }
                                v5 = new Object[2];
                                v5[1] = var6_4;
                                v5[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                v2 /* !! */  = (int)ZkmStringPool.a("r", (Object)v5, (long)3166515406067875544L, (long)var2_2);
                            }
                            
                            if (var22_12 != null) break block26;
                            if (v2 /* !! */  == 0) {
                                return;
                            }
                        
                            v7 = new Object[1];
                            v7[0] = var20_11;
                            v2 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)3148818815859498422L, (long)var2_2);
                        }
                        var23_13 = v2 /* !! */ ;
                        
                        v8 /* !! */  = var23_13;
                        if (var22_12 != null) break block27;
                    
                        {
                            if (v8 /* !! */  != -1) break block28;
                        }
                        ZkmStringPool.a("r", (Object)"restoreElytra: no elytra to put back", (long)3143105431725337411L, (long)var2_2);
                        return;
                    }
                    v11 = new Object[1];
                    v11[0] = var16_9;
                    v8 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)2911392925878085879L, (long)var2_2);
                }
                
                if (var22_12 != null) break block29;
            
                {
                    if (v8 /* !! */  == 0) break block30;
                    v16 = new Object[4];
                    v16[3] = var23_13;
                    v16[2] = var18_10;
                    v16[1] = 48;
                    v16[0] = this;
                    ** if (ClientComponent124.a((Object[])v16)) goto lbl90
                }
lbl-1000:
                // 1 sources

                {
                    ZkmStringPool.a("r", (Object)("restoreElytra: GhostSwap refused, owner=" + String.valueOf(ClientComponent124.a(new Object[0])) + " priority=" + ClientComponent124.a(new Object[0])), (long)3143105431725337411L, (long)var2_2);
                    return;
                }
lbl90:
                // 1 sources

                v17 = new Object[2];
                v17[1] = var10_6;
                v17[0] = this;
                ClientComponent124.a(v17);
                ((KeyBindingAccessor)ElytraMace.l.options.keyUse).setClickCount(1);
                ZkmStringPool.a("r", (Object)("restoreElytra: queued hotbar " + var23_13 + " and a use click"), (long)3143105431725337411L, (long)var2_2);
                return;
            }
            v18 = new Object[2];
            v18[1] = var23_13;
            v18[0] = var8_5;
            v19 = new Object[2];
            v19[1] = EquipmentSlot.CHEST.getIndex();
            v19[0] = var12_7;
            ClientComponent120.a(new Object[0]).b(v18).e(v19);
            v20 = new Object[1];
            v20[0] = var14_8;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)3132738043293659547L, (long)var2_2);
            v8 /* !! */  = var23_13;
        }
        ZkmStringPool.a("r", (Object)("restoreElytra: moved elytra from " + v8 /* !! */  + " to the chest"), (long)3143105431725337411L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        block35: {
            CallSite callSite2;
            long l5;
            block30: {
                Object object;
                block33: {
                    CallSite callSite3;
                    long l6;
                    block34: {
                        CallSite callSite4;
                        block31: {
                            long l7;
                            block32: {
                                CallSite callSite5;
                                block29: {
                                    l4 = (Long)objectArray[0];
                                    long l8 = l4 = bb ^ l4;
                                    long l9 = l8 ^ 0x722058AD562AL;
                                    l5 = l8 ^ 0x3D32F7ACE99CL;
                                    long l10 = l8 ^ 0x5861FB10B4D1L;
                                    l3 = l8 ^ 0x407042655486L;
                                    l2 = l8 ^ 0x3EF2BAE919EFL;
                                    l6 = l8 ^ 0x15765F1173FAL;
                                    l = l8 ^ 0x10ADEE3F5DDEL;
                                    long l11 = l8 ^ 0x47F99AD45CBBL;
                                    l7 = l8 ^ 0x1393020ADF73L;
                                    callSite4 = ZkmStringPool.a("r", (long)8981273839993385319L, (long)l4);
                                    
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l10;
                                    if (!ClientComponent80.a(objectArray2)) {
                                        return;
                                    }
                                
                                    
                                    if (ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) {
                                        return;
                                    }
                                
                                    
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l11;
                                    callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)9033980661384822223L, (long)l4);
                                    if (callSite4 != null) break block29;
                                
                                    {
                                        if (callSite5 == false) break block30;
                                    }
                                    Object[] objectArray4 = new Object[3];
                                    objectArray4[2] = 9;
                                    objectArray4[1] = l9;
                                    objectArray4[0] = 0;
                                    callSite5 = ZkmStringPool.a("r", (Object)objectArray4, (long)9106665087494954482L, (long)l4);
                                }
                                callSite3 = callSite5;
                                
                                object = callSite3;
                                if (callSite4 != null) break block31;
                            
                                {
                                    if (object != -1) break block32;
                                }
                                ZkmStringPool.a("r", (Object)"restoreChestplate: no chestplate in the hotbar", (long)9126245853731602043L, (long)l4);
                                return;
                            }
                            Object[] objectArray5 = new Object[4];
                            objectArray5[3] = (int)callSite3;
                            objectArray5[2] = l7;
                            objectArray5[1] = 48;
                            objectArray5[0] = this;
                            object = ClientComponent124.a(objectArray5);
                        }
                        
                        if (callSite4 != null) break block33;
                    
                        {
                            if (object != false) break block34;
                        }
                        ZkmStringPool.a("r", (Object)("restoreChestplate: GhostSwap refused, owner=" + String.valueOf(ClientComponent124.a(new Object[0]))), (long)9126245853731602043L, (long)l4);
                        return;
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l6;
                    objectArray6[0] = this;
                    ClientComponent124.a(objectArray6);
                    ((KeyBindingAccessor)ElytraMace.l.options.keyUse).setClickCount(1);
                    object = callSite3;
                }
                ZkmStringPool.a("r", (Object)("restoreChestplate: queued hotbar " + (int)object + " and a use click"), (long)9126245853731602043L, (long)l4);
                return;
            }
            
            if (ElytraMace.l.player.containerMenu != ElytraMace.l.player.inventoryMenu) {
                ZkmStringPool.a("r", (Object)"restoreChestplate: another GUI open, leaving the elytra on", (long)9126245853731602043L, (long)l4);
                return;
            }
        
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l5;
            callSite = ZkmStringPool.a("r", (Object)objectArray7, (long)9010919190007066487L, (long)l4);
            
            callSite2 = callSite;
        
            {
                if (callSite2 != -1) break block35;
            }
            ZkmStringPool.a("r", (Object)"restoreChestplate: no chestplate to put back", (long)9126245853731602043L, (long)l4);
            return;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l2;
        objectArray8[0] = EquipmentSlot.CHEST.getIndex();
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = (int)callSite;
        objectArray9[0] = l3;
        ClientComponent120.a(new Object[0]).d(objectArray8).b(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)9097769721155396771L, (long)l4);
        ZkmStringPool.a("r", (Object)("restoreChestplate: moved the elytra to " + (int)callSite), (long)9126245853731602043L, (long)l4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        Object object;
        long l;
        block65: {
            long l2;
            block64: {
                boolean bl;
                block62: {
                    block63: {
                        CallSite callSite;
                        block60: {
                            boolean bl2;
                            block61: {
                                block58: {
                                    block59: {
                                        boolean bl3;
                                        boolean bl4;
                                        block56: {
                                            block57: {
                                                boolean bl5;
                                                Object object2;
                                                boolean bl6;
                                                boolean bl7;
                                                String string;
                                                Boolean bl8;
                                                boolean bl9;
                                                long l3;
                                                long l4;
                                                long l5;
                                                boolean bl10;
                                                block55: {
                                                    block54: {
                                                        block53: {
                                                            block52: {
                                                                block51: {
                                                                    block50: {
                                                                        block49: {
                                                                            block48: {
                                                                                boolean bl11;
                                                                                block47: {
                                                                                    bl4 = (Boolean)objectArray[0];
                                                                                    bl10 = (Boolean)objectArray[1];
                                                                                    l = (Long)objectArray[2];
                                                                                    long l6 = l = bb ^ l;
                                                                                    long l7 = l6 ^ 0x50F989E19A72L;
                                                                                    l2 = l6 ^ 0x178A5A0C26B0L;
                                                                                    l5 = l6 ^ 0x4F61E8257218L;
                                                                                    l4 = l6 ^ 0x56649602B06BL;
                                                                                    l3 = l6 ^ 0x11EF1AA825B7L;
                                                                                    callSite = ZkmStringPool.a("r", (long)5908982610547269572L, (long)l);
                                                                                    
                                                                                    bl11 = M;
                                                                                    if (callSite != null) break block47;
                                                                                    if (!bl11) {
                                                                                        return;
                                                                                    }
                                                                                
                                                                                    Object[] objectArray2 = new Object[1];
                                                                                    objectArray2[0] = l7;
                                                                                    bl11 = ClientComponent80.a(objectArray2);
                                                                                }
                                                                                bl2 = bl11;
                                                                                
                                                                                bl9 = this.an;
                                                                                bl8 = this.J.a();
                                                                                string = String.valueOf(this.K.a());
                                                                                bl7 = bl4;
                                                                                bl6 = bl2;
                                                                                if (callSite != null) break block48;
                                                                            
                                                                                {
                                                                                    if (!bl6) break block49;
                                                                                }
                                                                                bl6 = ElytraMace.l.player.isFallFlying();
                                                                            }
                                                                            
                                                                            if (callSite != null) break block50;
                                                                            if (!bl6) break block49;
                                                                        
                                                                            bl6 = true;
                                                                            break block50;
                                                                        }
                                                                        bl6 = false;
                                                                    }
                                                                    
                                                                    if (!bl2) break block51;
                                                                    Object[] objectArray3 = new Object[2];
                                                                    objectArray3[1] = l2;
                                                                    objectArray3[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                                                    object2 = ZkmStringPool.a("r", (Object)objectArray3, (long)5918681740208683068L, (long)l);
                                                                    break block52;
                                                                
                                                                }
                                                                object2 = "no player";
                                                            }
                                                            
                                                            bl5 = bl2;
                                                            if (callSite != null) break block53;
                                                        
                                                            {
                                                                if (!bl5) break block54;
                                                            }
                                                            bl5 = ElytraMace.l.player.onGround();
                                                        }
                                                        
                                                        if (callSite != null) break block55;
                                                        if (!bl5) break block54;
                                                    
                                                        bl5 = true;
                                                        break block55;
                                                    }
                                                    bl5 = false;
                                                }
                                                Object[] objectArray4 = new Object[1];
                                                objectArray4[0] = l5;
                                                Object[] objectArray5 = new Object[1];
                                                objectArray5[0] = l4;
                                                Object[] objectArray6 = new Object[2];
                                                objectArray6[1] = l3;
                                                objectArray6[0] = ElytraFly.x;
                                                String string2 = String.valueOf((Object)this.N);
                                                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray6, (long)5836054610392284814L, (long)l);
                                                CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)5833825704646769000L, (long)l);
                                                CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray5, (long)5786301220052092236L, (long)l);
                                                CallSite callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (long)5913842852407630815L, (long)l);
                                                CallSite callSite6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)6051761564668007276L, (long)l);
                                                boolean bl12 = this.ab;
                                                boolean bl13 = this.ac;
                                                boolean bl14 = bl10;
                                                boolean bl15 = bl5;
                                                Object object3 = object2;
                                                boolean bl16 = bl6;
                                                boolean bl17 = bl7;
                                                String string3 = string;
                                                Boolean bl18 = bl8;
                                                boolean bl19 = bl9;
                                                
                                                ZkmStringPool.a("r", (Object)("onDisable: autoDisabling=" + bl19 + " enableEFly=" + bl18 + " eflyMode=" + string3 + " gliding=" + bl17 + " isFallFlying=" + bl16 + " chest=" + (String)object3 + " onGround=" + bl15 + " wantsWings=" + bl14 + " wasElytraWorn=" + bl13 + " wasElytraFlyOn=" + bl12 + " ghostActive=" + (boolean)callSite6 + " grimActive=" + (boolean)callSite5 + " clientGhostMode=" + (boolean)callSite4 + " eflyState=" + (boolean)callSite3 + " eflyAllowed=" + (boolean)callSite2 + " phase=" + string2), (long)5766288505428545752L, (long)l);
                                                bl = this.J.a();
                                                if (callSite != null) break block56;
                                            
                                                {
                                                    if (bl) break block57;
                                                }
                                                ZkmStringPool.a("r", (Object)"EnableEFly: off, no handoff", (long)5766288505428545752L, (long)l);
                                                return;
                                            }
                                            bl = this.an;
                                        }
                                        
                                        if (callSite != null) break block58;
                                    
                                        {
                                            if (!bl) break block59;
                                            bl3 = bl4;
                                        }
                                        if (bl3) {
                                            return;
                                        }
                                    }
                                    bl = this.an;
                                }
                                
                                if (callSite != null) break block60;
                            
                                {
                                    if (bl) break block61;
                                }
                                object = "this was a manual toggle; the handoff only runs when the module disables itself";
                                break block65;
                            }
                            bl = bl2;
                        }
                        
                        if (callSite != null) break block62;
                    
                        {
                            if (bl) break block63;
                        }
                        object = "no player";
                        break block65;
                    }
                    
                    bl = ElytraMace.l.player.isFallFlying();
                
                }
                
                if (bl) break block64;
                object = "not gliding at disable";
                break block65;
            
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l2;
            objectArray7[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
            object = "the chest holds " + (String)((Object)ZkmStringPool.a("r", (Object)objectArray7, (long)5918681740208683068L, (long)l)) + ", not an elytra";
        }
        ZkmStringPool.a("r", (Object)("EnableEFly: skipped, " + (String)object), (long)5766288505428545752L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        String string;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        CallSite callSite;
        CallSite callSite2;
        String string2;
        CallSite callSite3;
        int n;
        long l;
        long l2;
        block21: {
            Screen screen;
            block19: {
                block20: {
                    CallSite callSite4;
                    long l3;
                    long l4;
                    long l5;
                    long l6;
                    block18: {
                        block17: {
                            long l7;
                            block16: {
                                l2 = (Long)objectArray[0];
                                long l8 = l2 = bb ^ l2;
                                l7 = l8 ^ 0x6DB491F175D0L;
                                l6 = l8 ^ 0x3E7C32FF30CCL;
                                l5 = l8 ^ 0x1CB9CB7C9455L;
                                l4 = l8 ^ 0x2AC7421CC912L;
                                l = l8 ^ 0x3A2254B9DF58L;
                                l3 = l8 ^ 0x6C6BF13C5B0FL;
                                callSite4 = ZkmStringPool.a("r", (long)-4782029860598861722L, (long)l2);
                                
                                n = this.ao--;
                                if (callSite4 != null) break block16;
                                if (n <= 0) {
                                    return;
                                }
                            
                                n = M ? 1 : 0;
                            }
                            
                            if (callSite4 != null) break block17;
                        
                            {
                                if (n == 0) return;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            n = ClientComponent80.a(objectArray2) ? 1 : 0;
                        }
                        
                        if (callSite4 != null) break block18;
                        if (n == 0) {
                            return;
                        }
                    
                        n = 40 - this.ao;
                    }
                    
                    callSite3 = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)-4659021244390992182L, (long)l2);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    string2 = String.valueOf(ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)objectArray3, (long)-4818015295718495383L, (long)l2));
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4659021244390992182L, (long)l2);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l4;
                    objectArray4[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                    callSite = ZkmStringPool.a("r", (Object)objectArray4, (long)-4791446401745004642L, (long)l2);
                    bl4 = ElytraMace.l.player.isFallFlying();
                    bl3 = ElytraMace.l.player.onGround();
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l6;
                    bl2 = ClientComponent107.b(objectArray5);
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l3;
                    bl = ClientComponent115.b(objectArray6);
                    screen = ElytraMace.l.gui.screen();
                    if (callSite4 != null) break block19;
                
                    {
                        if (screen != null) break block20;
                    }
                    string = "none";
                    break block21;
                }
                screen = ElytraMace.l.gui.screen();
            }
            string = screen.getClass().getSimpleName();
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = ElytraMace.l.player.getY();
        CallSite callSite5 = ZkmStringPool.a("r", (Object)objectArray7, (long)-4883740764968228701L, (long)l2);
        String string3 = string;
        boolean bl5 = bl;
        boolean bl6 = bl2;
        boolean bl7 = bl3;
        boolean bl8 = bl4;
        CallSite callSite6 = callSite;
        CallSite callSite7 = callSite2;
        String string4 = string2;
        CallSite callSite8 = callSite3;
        int n2 = n;
        ZkmStringPool.a("r", (Object)("handoff +" + n2 + ": eflyState=" + (boolean)callSite8 + " eflyMode=" + string4 + " maceState=" + (boolean)callSite7 + " chest=" + (String)((Object)callSite6) + " gliding=" + bl8 + " onGround=" + bl7 + " rocket=" + bl6 + " crawlBlocked=" + bl5 + " screen=" + string3 + " y=" + (String)((Object)callSite5)), (long)-4636520046834974854L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String c(Object[] objectArray) {
        int n;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6597578513820309068L, (long)l);
                
                n = ElytraMace.l.player.hasEffect(MobEffects.SLOW_FALLING);
                if (callSite != null) break block7;
            
                if (n == 0) break block8;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.c>";
            }
            n = ElytraMace.l.player.hasEffect(MobEffects.LEVITATION);
        }
        
        if (l <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.c>";
        if (n == 0) return null;
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.c>";
    
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x5549D1A3074DL;
        long l4 = l2 ^ 0x513C22FB3F6BL;
        long l5 = l2 ^ 0x34D8F6250743L;
        ZkmStringPool.a("r", (Object)("bail: " + string + " phase=" + String.valueOf((Object)this.N)), (long)20187171517350042L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = "bail";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)20872462385085410L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)82007362358858563L, (long)l)), string, GuiIcon.WARNING, YellowRedMode.Yellow);
        ClientComponent145.a(objectArray3);
        this.an = true;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)287517096805077063L, (long)l);
    }

    private void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0xABDDA5FA99L;
        ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.f>" + string), (long)-174534542264550066L, (long)l);
        this.an = true;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-132536623141360237L, (long)l);
    }

    private double a(Object[] objectArray) {
        return this.O.getY() + this.C.d(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        Object object;
        Object object2;
        block5: {
            long l;
            block6: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2233808652910138053L, (long)l);
                
                object2 = this.T;
                if (callSite != null) break block5;
            
                {
                    if (!Double.isNaN(object2)) break block6;
                }
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2256069303159853501L, (long)l);
                return object;
            }
            object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2256069303159853501L, (long)l);
        }
        object = Math.min(object2, this.T);
        return object;
    }

    private boolean c(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        Vec3 vec3 = ElytraMace.l.player.getEyePosition();
        Vec3 vec32 = vec3.add(0.0, 2.5, 0.0);
        BlockHitResult blockHitResult = ElytraMace.l.level.clip(new ClipContext(vec3, vec32, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ElytraMace.l.player));
        
        bl = blockHitResult.getType() != HitResult.Type.MISS;
    
        return bl;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(SingletonHolder5 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    private void g(Object[] objectArray) {
        block6: {
            block5: {
                ElytraMace elytraMace;
                long l = (Long)objectArray[0];
                long l2 = (l = bb ^ l) ^ 0x5AAE4FE5C6B6L;
                CallSite callSite = ZkmStringPool.a("r", (long)5635380973247284208L, (long)l);
                
                elytraMace = this;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>";
                    if (ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray2, (long)5643442981760881244L, (long)l) == false) break block6;
                }
                elytraMace = this;
            }
            elytraMace.N = EquipRiseMode.Rise;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        String string;
        block40: {
            CallSite callSite2;
            long l6;
            long l7;
            long l8;
            block39: {
                boolean bl;
                block38: {
                    AbstractContainerMenu abstractContainerMenu;
                    block34: {
                        Object object;
                        CallSite callSite3;
                        block37: {
                            ElytraMace elytraMace;
                            CallSite callSite4;
                            long l9;
                            block35: {
                                block36: {
                                    block33: {
                                        string = (String)objectArray[0];
                                        l5 = (Long)objectArray[1];
                                        long l10 = l5 = bb ^ l5;
                                        l8 = l10 ^ 0x5CBB0E695A16L;
                                        l4 = l10 ^ 0x5E43C7E9A94EL;
                                        l3 = l10 ^ 0x5AF563AD138FL;
                                        l2 = l10 ^ 0x2ED25C8B14D8L;
                                        l = l10 ^ 0x554AA56F4642L;
                                        long l11 = l10 ^ 0x21ED1844727L;
                                        l9 = l10 ^ 0x6827346280AAL;
                                        l7 = l10 ^ 0x1315EB118AC0L;
                                        l6 = l10 ^ 0x753685F4FA68L;
                                        callSite4 = ZkmStringPool.a("r", (long)7439842266975333115L, (long)l5);
                                        
                                        if (ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
                                            return true;
                                        }
                                    
                                        
                                        elytraMace = this;
                                        if (callSite4 != null) break block33;
                                    
                                        {
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l11;
                                            if (ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray2, (long)7404868226863539795L, (long)l5) == false) break block34;
                                        }
                                        elytraMace = this;
                                    }
                                    
                                    if (callSite4 != null) break block35;
                                
                                    {
                                        if (elytraMace.af != EquipChestSelectMaceMode.EquipElytra) break block36;
                                        return false;
                                    }
                                }
                                elytraMace = this;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l9;
                            callSite3 = ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray3, (long)7287935326388801929L, (long)l5);
                            
                            object = callSite3;
                            if (callSite4 != null) return (boolean)object;
                        
                            {
                                if (object != -1) break block37;
                            }
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = "Elytra must be in the hotbar";
                            objectArray4[0] = l7;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7281329451480179191L, (long)l5);
                            return false;
                        }
                        ZkmStringPool.a("r", (Object)(string + ": ghost, elytra at hotbar " + (int)callSite3), (long)7294342275610289639L, (long)l5);
                        this.af = EquipChestSelectMaceMode.EquipElytra;
                        this.ag = (int)callSite3;
                        object = false;
                        return (boolean)object;
                    }
                    
                    abstractContainerMenu = ElytraMace.l.player.containerMenu;
                
                    {
                        if (abstractContainerMenu == ElytraMace.l.player.inventoryMenu) break block38;
                    }
                    ZkmStringPool.a("r", (Object)(string + ": another GUI open, waiting"), (long)7294342275610289639L, (long)l5);
                    return false;
                }
                
                bl = ElytraMace.l.player.containerMenu.getCarried().isEmpty();
            
                {
                    if (bl) break block39;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l3;
                objectArray5[0] = ElytraMace.l.player.containerMenu.getCarried();
                ZkmStringPool.a("r", (Object)(string + ": cursor holds " + (String)((Object)ZkmStringPool.a("r", (Object)objectArray5, (long)7429862757624417539L, (long)l5)) + ", waiting"), (long)7294342275610289639L, (long)l5);
                return false;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l6;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)7284258057592525586L, (long)l5);
            
            ZkmStringPool.a("r", (Object)(string + ": findElytraSlot=" + (int)callSite), (long)7294342275610289639L, (long)l5);
            callSite2 = callSite;
        
            {
                if (callSite2 != -1) break block40;
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l8;
            objectArray7[0] = string + "-no-elytra";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)7293345280133340831L, (long)l5);
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = "No elytra in inventory";
            objectArray8[0] = l7;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)7281329451480179191L, (long)l5);
            return false;
        }
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l3;
        objectArray9[0] = ElytraMace.l.player.getInventory().getItem((int)callSite);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l3;
        objectArray10[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        int n = ElytraMace.l.player.containerMenu.getStateId();
        CallSite callSite5 = ZkmStringPool.a("r", (Object)objectArray10, (long)7429862757624417539L, (long)l5);
        CallSite callSite6 = ZkmStringPool.a("r", (Object)objectArray9, (long)7429862757624417539L, (long)l5);
        ZkmStringPool.a("r", (Object)(string + " BEFORE: slotItem=" + (String)((Object)callSite6) + " chest=" + (String)((Object)callSite5) + " stateId=" + n), (long)7294342275610289639L, (long)l5);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = (int)callSite;
        objectArray11[0] = l4;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = EquipmentSlot.CHEST.getIndex();
        objectArray12[0] = l2;
        ClientComponent120.a(new Object[0]).b(objectArray11).e(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)7340164515689250623L, (long)l5);
        this.R = ElytraMace.l.player.tickCount;
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l3;
        objectArray14[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l3;
        objectArray15[0] = ElytraMace.l.player.getInventory().getItem((int)callSite);
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l3;
        objectArray16[0] = ElytraMace.l.player.containerMenu.getCarried();
        CallSite callSite7 = ZkmStringPool.a("r", (Object)objectArray16, (long)7429862757624417539L, (long)l5);
        CallSite callSite8 = ZkmStringPool.a("r", (Object)objectArray15, (long)7429862757624417539L, (long)l5);
        CallSite callSite9 = ZkmStringPool.a("r", (Object)objectArray14, (long)7429862757624417539L, (long)l5);
        ZkmStringPool.a("r", (Object)(string + " AFTER: chest=" + (String)((Object)callSite9) + " slotItem=" + (String)((Object)callSite8) + " cursor=" + (String)((Object)callSite7)), (long)7294342275610289639L, (long)l5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] var1_1) {
        block71: {
            block72: {
                block69: {
                    block67: {
                        block70: {
                            block68: {
                                block66: {
                                    block65: {
                                        block62: {
                                            block63: {
                                                block64: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                                    var4_3 = v0 ^ 104685926467631L;
                                                    var6_4 = v0 ^ 85500087138408L;
                                                    var8_5 = v0 ^ 98373989401014L;
                                                    var10_6 = v0 ^ 80940471982076L;
                                                    var12_7 = v0 ^ 4383861597266L;
                                                    var14_8 = v0 ^ 18249082018041L;
                                                    var16_9 = v0 ^ 95427961869278L;
                                                    var18_10 = ZkmStringPool.a("r", (long)-790765933703661374L, (long)var2_2);
                                                    
                                                    if (var18_10 != null) break block62;
                                                
                                                    {
                                                        if (ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) break block63;
                                                        var19_11 = this.R < 0 ? 0x7FFFFFFF : ElytraMace.l.player.tickCount - this.R;
                                                    }
                                                    
                                                    v5 = var19_11;
                                                    v6 = 20;
                                                
                                                    {
                                                        if (v5 >= v6) break block64;
                                                    }
                                                    v9 = new Object[2];
                                                    v9[1] = var8_5;
                                                    v9[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                                    ZkmStringPool.a("r", (Object)("Rise: chest=" + (String)ZkmStringPool.a("r", (Object)v9, (long)-782166883682541766L, (long)var2_2) + " waiting for elytra confirm, age=" + var19_11), (long)-647473629524576290L, (long)var2_2);
                                                    return;
                                                }
                                                
                                                v10 = this.S++;
                                                v11 = 1;
                                            
                                                
                                                if (v10 < v11) {
                                                    ZkmStringPool.a("r", (Object)("Rise: elytra unconfirmed after " + var19_11 + " ticks, retrying swap"), (long)-647473629524576290L, (long)var2_2);
                                                    v13 = new Object[2];
                                                    v13[1] = var4_3;
                                                    v13[0] = "Rise-retry";
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-644532140225983322L, (long)var2_2);
                                                    this.N = EquipRiseMode.SwapOn;
                                                    return;
                                                }
                                            
                                                v15 = new Object[2];
                                                v15[1] = "No elytra equipped";
                                                v15[0] = var14_8;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-633467115545005106L, (long)var2_2);
                                                return;
                                            }
                                            this.R = -1;
                                            this.S = 0;
                                        }
                                        
                                        v16 = new Object[2];
                                        v16[1] = false;
                                        v16[0] = var12_7;
                                        v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-723343593298451767L, (long)var2_2);
                                        if (var18_10 != null) break block65;
                                        if (v17 /* !! */  == false) {
                                            return;
                                        }
                                    
                                        v17 /* !! */  = (CallSite)ElytraMace.l.player.isFallFlying();
                                    }
                                    var19_12 = v17 /* !! */ ;
                                    var20_13 = ElytraMace.l.player.getY() - this.O.getY();
                                    
                                    v19 /* !! */  = var19_12;
                                    if (var18_10 != null) break block66;
                                
                                    {
                                        if (v19 /* !! */  == false) break block67;
                                    }
                                    v19 /* !! */  = (CallSite)ElytraMace.l.player.onGround();
                                }
                                
                                if (var18_10 != null) break block68;
                            
                                {
                                    if (v19 /* !! */  != false) break block67;
                                }
                                v24 = new Object[1];
                                v24[0] = var16_9;
                                v19 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-645358307727023990L, (long)var2_2);
                            }
                            
                            if (var18_10 != null) break block69;
                        
                            {
                                if (v19 /* !! */  != false) break block70;
                                v29 = ElytraMace.l.player.verticalCollision;
                            }
                            if (v29) {
                                
                                if (!(ElytraMace.l.player.getDeltaMovement().y >= 0.0)) break block67;
                            
                            }
                            break block67;
                        }
                        v19 /* !! */  = (CallSite)true;
                        break block69;
                    }
                    v19 /* !! */  = (CallSite)false;
                }
                var22_14 /* !! */  = v19 /* !! */ ;
                v31 = new Object[2];
                v31[1] = var10_6;
                v31[0] = ElytraMace.l.player.getY();
                v32 = new Object[2];
                v32[1] = var10_6;
                v32[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-771913636645274694L, (long)var2_2);
                v33 = new Object[2];
                v33[1] = var10_6;
                v33[0] = var20_13;
                v34 = new Object[1];
                v34[0] = var6_4;
                var23_15 = ClientComponent107.b(v34);
                var24_16 = ElytraMace.l.player.onGround();
                var25_17 = var19_12;
                var26_18 /* !! */  = var22_14 /* !! */ ;
                var27_19 = ZkmStringPool.a("r", (Object)v33, (long)-820495049672089593L, (long)var2_2);
                var28_20 = ZkmStringPool.a("r", (Object)v32, (long)-820495049672089593L, (long)var2_2);
                var29_21 = ZkmStringPool.a("r", (Object)v31, (long)-820495049672089593L, (long)var2_2);
                
                ZkmStringPool.a("r", (Object)("Rise: y=" + (String)var29_21 + " apexY=" + (String)var28_20 + " drop=" + (String)var27_19 + " blocked=" + (boolean)var26_18 /* !! */  + " gliding=" + (boolean)var25_17 + " onGround=" + var24_16 + " rocket=" + var23_15), (long)-647473629524576290L, (long)var2_2);
                v35 = var19_12;
                if (var18_10 != null) break block71;
            
                {
                    if (v35 == false) break block72;
                    cfr_temp_0 = ElytraMace.l.player.getY() - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-771913636645274694L, (long)var2_2);
                    ** if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) < 0) goto lbl196
                }
lbl-1000:
                // 1 sources

                {
                    this.P = 0;
                    this.N = EquipRiseMode.Acquire;
                    return;
                }
            }
            v35 = var22_14 /* !! */ ;
        }
        
        if (v35 == false) return;
        this.T = ElytraMace.l.player.getY();
        v40 = new Object[2];
        v40[1] = var10_6;
        v40[0] = this.T;
        v41 = new Object[2];
        v41[1] = var10_6;
        v41[0] = var20_13;
        ZkmStringPool.a("r", (Object)("Rise: ceiling at y=" + (String)ZkmStringPool.a("r", (Object)v40, (long)-820495049672089593L, (long)var2_2) + ", diving from here, drop=" + (String)ZkmStringPool.a("r", (Object)v41, (long)-820495049672089593L, (long)var2_2)), (long)-647473629524576290L, (long)var2_2);
        this.P = 0;
        this.N = EquipRiseMode.Acquire;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        block29: {
            ElytraMace elytraMace;
            long l;
            long l2;
            block30: {
                LocalPlayer localPlayer;
                CallSite callSite;
                block27: {
                    LocalPlayer localPlayer2;
                    block28: {
                        LocalPlayer localPlayer3;
                        Object object;
                        block25: {
                            long l3;
                            block26: {
                                l2 = (Long)objectArray[0];
                                long l4 = l2 = bb ^ l2;
                                long l5 = l4 ^ 0x7069FB95E541L;
                                long l6 = l4 ^ 0x74379DD30AD5L;
                                l = l4 ^ 0x2D3203CA85D0L;
                                l3 = l4 ^ 0x298A55006277L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)7507394168274773483L, (long)l2);
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l6;
                                objectArray2[0] = ElytraMace.l.player.getY();
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l5;
                                int n = this.P;
                                boolean bl = ClientComponent107.b(objectArray3);
                                boolean bl2 = ElytraMace.l.player.onGround();
                                boolean bl3 = ElytraMace.l.player.isFallFlying();
                                CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray2, (long)7616776313060441390L, (long)l2);
                                ZkmStringPool.a("r", (Object)("Acquire: y=" + (String)((Object)callSite3) + " gliding=" + bl3 + " onGround=" + bl2 + " rocket=" + bl + " ticks=" + n), (long)7650080302790257399L, (long)l2);
                                callSite = callSite2;
                                
                                object = ElytraMace.l.player;
                                if (callSite != null) break block25;
                            
                                {
                                    if (!object.onGround()) break block26;
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = "Landed while acquiring";
                                objectArray4[0] = l;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7646061760827092711L, (long)l2);
                                return;
                            }
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = true;
                            objectArray5[0] = l3;
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)7739232268174053956L, (long)l2);
                        }
                        localPlayer2 = object;
                        
                        localPlayer = localPlayer2;
                        if (callSite != null) break block27;
                    
                        {
                            if (localPlayer == null) break block28;
                            localPlayer3 = ElytraMace.l.player;
                        }
                        if (localPlayer3.isFallFlying()) {
                            this.O = localPlayer2;
                            this.N = EquipRiseMode.Dive;
                            return;
                        }
                    }
                    localPlayer = localPlayer2;
                }
                
                if (localPlayer != null) break block29;
            
                {
                    elytraMace = this;
                    if (callSite != null) break block30;
                    if (++elytraMace.P <= this.G.a(new Object[0])) break block29;
                }
                elytraMace = this;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "No target in range";
            objectArray6[0] = l;
            ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray6, (long)7646061760827092711L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] var1_1) {
        block28: {
            block26: {
                block27: {
                    block24: {
                        block25: {
                            block22: {
                                block23: {
                                    block21: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                        var4_3 = v0 ^ 104649717356957L;
                                        var6_4 = v0 ^ 29460817159332L;
                                        var8_5 = v0 ^ 10647777892367L;
                                        var10_6 = v0 ^ 27093116196328L;
                                        var12_7 = v0 ^ 103050670132201L;
                                        var14_8 = ZkmStringPool.a("r", (long)3886812797880055860L, (long)var2_2);
                                        
                                        v1 = new Object[2];
                                        v1[1] = true;
                                        v1[0] = var6_4;
                                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)3819109530939023935L, (long)var2_2);
                                        if (var14_8 != null) break block21;
                                        if (v2 /* !! */  == false) {
                                            return;
                                        }
                                    
                                        v2 /* !! */  = (CallSite)ElytraMace.l.player.onGround();
                                    }
                                    
                                    v4 = var14_8;
                                    if (var2_2 >= 0L) {
                                        if (v4 != null) break block22;
                                    }
                                    ** GOTO lbl48
                                
                                    {
                                        if (v2 /* !! */  == false) break block23;
                                    }
                                    v7 = new Object[2];
                                    v7[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>";
                                    v7[0] = var8_5;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)4018161069301543736L, (long)var2_2);
                                    return;
                                }
                                v2 /* !! */  = (CallSite)ElytraMace.l.player.isFallFlying();
                            }
                            
                            v4 = var14_8;
lbl48:
                            // 2 sources

                            if (v4 != null) break block24;
                        
                            {
                                if (v2 /* !! */  != false) break block25;
                            }
                            ZkmStringPool.a("r", (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>", (long)4032321583787341608L, (long)var2_2);
                            return;
                        }
                        v10 = new Object[1];
                        v10[0] = var4_3;
                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)3878802484578920638L, (long)var2_2);
                    }
                    var15_9 /* !! */  = v2 /* !! */ ;
                    
                    ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>" + (int)var15_9 /* !! */  + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.z>" + String.valueOf(ElytraMace.l.player.getDeltaMovement())), (long)4032321583787341608L, (long)var2_2);
                    v11 = new Object[1];
                    v11[0] = var10_6;
                    v12 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)3750507630524789916L, (long)var2_2);
                    if (var14_8 != null) break block26;
                
                    {
                        if (v12 /* !! */  == false) break block27;
                    }
                    v15 /* !! */  = (reference)(this.F.a(new Object[0]) + 2);
                    break block28;
                }
                v12 /* !! */  = (CallSite)this.F.a(new Object[0]);
            }
            v15 /* !! */  = v12 /* !! */  + true;
        }
        var16_10 = v15 /* !! */ ;
        
        if (var2_2 < 0L) return;
        if (var15_9 /* !! */  > var16_10) return;
        v16 = new Object[1];
        v16[0] = var12_7;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)3810563428332932802L, (long)var2_2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        int n;
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        block17: {
            long l9;
            long l10;
            block16: {
                ElytraMace elytraMace;
                long l11;
                block15: {
                    l8 = (Long)objectArray[0];
                    long l12 = l8 = bb ^ l8;
                    l10 = l12 ^ 0x2144EBFC049BL;
                    l7 = l12 ^ 0x5C065E35B981L;
                    l6 = l12 ^ 0x2284A6B9F4E8L;
                    l5 = l12 ^ 0x52A5969AC8DL;
                    l9 = l12 ^ 0x7632BB5DCE81L;
                    l4 = l12 ^ 0x36434ADE514L;
                    l3 = l12 ^ 0x13812208F35EL;
                    l2 = l12 ^ 0xCDBF26FB0D9L;
                    long l13 = l12 ^ 0x5B8F8684B1BCL;
                    l = l12 ^ 0x4A84BC117C5BL;
                    l11 = l12 ^ 0x3F1B0E62895BL;
                    CallSite callSite3 = ZkmStringPool.a("r", (long)-7951957749451940768L, (long)l8);
                    
                    elytraMace = this;
                    if (callSite3 != null) break block15;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l13;
                        if (ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray2, (long)-8045616987423387448L, (long)l8) == false) break block16;
                    }
                    elytraMace = this;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray3, (long)-7868160040665883252L, (long)l8);
                return;
            }
            
            if (ElytraMace.l.player.containerMenu != ElytraMace.l.player.inventoryMenu) {
                ZkmStringPool.a("r", (Object)"swapOff: another GUI open, waiting", (long)-7808700560720440452L, (long)l8);
                return;
            }
        
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l10;
            callSite2 = ZkmStringPool.a("r", (Object)objectArray4, (long)-8067588276110769552L, (long)l8);
            
            if (callSite2 != -1) break block17;
        
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l9;
            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7805261791183096865L, (long)l8);
        }
        
        callSite = callSite2;
        n = -1;
    
        
        if (callSite == n) {
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "No slot for the elytra";
            objectArray6[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7811736410199681172L, (long)l8);
            return;
        }
    
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l4;
        objectArray7[0] = ElytraMace.l.player.getInventory().getItem((int)callSite2);
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l4;
        objectArray8[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l4;
        objectArray9[0] = ElytraMace.l.player.containerMenu.getCarried();
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l3;
        objectArray10[0] = ElytraMace.l.player.fallDistance;
        CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray10, (long)-8052614232236604251L, (long)l8);
        boolean bl = ElytraMace.l.player.isFallFlying();
        int n2 = ElytraMace.l.player.containerMenu.getStateId();
        String string = ElytraMace.l.player.containerMenu.getClass().getSimpleName();
        CallSite callSite5 = ZkmStringPool.a("r", (Object)objectArray9, (long)-7960264893094200424L, (long)l8);
        CallSite callSite6 = ZkmStringPool.a("r", (Object)objectArray8, (long)-7960264893094200424L, (long)l8);
        CallSite callSite7 = ZkmStringPool.a("r", (Object)objectArray7, (long)-7960264893094200424L, (long)l8);
        CallSite callSite8 = callSite2;
        ZkmStringPool.a("r", (Object)("swapOff BEFORE: slot=" + (int)callSite8 + " slotItem=" + (String)((Object)callSite7) + " chest=" + (String)((Object)callSite6) + " cursor=" + (String)((Object)callSite5) + " menu=" + string + " stateId=" + n2 + " gliding=" + bl + " fallDistance=" + (String)((Object)callSite4)), (long)-7808700560720440452L, (long)l8);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l6;
        objectArray11[0] = EquipmentSlot.CHEST.getIndex();
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = (int)callSite2;
        objectArray12[0] = l7;
        ClientComponent120.a(new Object[0]).d(objectArray11).b(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)-7834335710682986076L, (long)l8);
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l4;
        objectArray14[0] = ElytraMace.l.player.getInventory().getItem((int)callSite2);
        Object[] objectArray15 = new Object[2];
        objectArray15[1] = l4;
        objectArray15[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray16 = new Object[2];
        objectArray16[1] = l4;
        objectArray16[0] = ElytraMace.l.player.containerMenu.getCarried();
        int n3 = ElytraMace.l.player.containerMenu.getStateId();
        CallSite callSite9 = ZkmStringPool.a("r", (Object)objectArray16, (long)-7960264893094200424L, (long)l8);
        CallSite callSite10 = ZkmStringPool.a("r", (Object)objectArray15, (long)-7960264893094200424L, (long)l8);
        CallSite callSite11 = ZkmStringPool.a("r", (Object)objectArray14, (long)-7960264893094200424L, (long)l8);
        CallSite callSite12 = callSite2;
        ZkmStringPool.a("r", (Object)("swapOff AFTER: slot=" + (int)callSite12 + " slotItem=" + (String)((Object)callSite11) + " chest=" + (String)((Object)callSite10) + " cursor=" + (String)((Object)callSite9) + " stateId=" + n3), (long)-7808700560720440452L, (long)l8);
        Object[] objectArray17 = new Object[2];
        objectArray17[1] = l5;
        objectArray17[0] = "swapOff";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-7805737117964933116L, (long)l8);
        this.Q = this.F.a(new Object[0]);
        this.N = EquipRiseMode.Attack;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] objectArray) {
        Object[] objectArray2;
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l2;
        block8: {
            long l3;
            block9: {
                block10: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2 = bb ^ l2;
                    long l5 = l4 ^ 0x4FDF8D1CDDCBL;
                    l3 = l4 ^ 0x22EDFD4C83F2L;
                    l = l4 ^ 0x3208EBE995B8L;
                    long l6 = l4 ^ 0x6B0D75F01ABDL;
                    Object[] objectArray3 = ZkmStringPool.a("r", (long)-629702373070996858L, (long)l2);
                    
                    if (this.af == EquipChestSelectMaceMode.EquipChest) {
                        return;
                    }
                
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = 0;
                    objectArray4[1] = l5;
                    objectArray4[0] = 0;
                    callSite2 = ZkmStringPool.a("r", (Object)objectArray4, (long)-756496598558108141L, (long)l2);
                    
                    callSite = callSite2;
                    objectArray2 = objectArray3;
                    if (l2 < 0L) break block8;
                    if (objectArray2 != null) break block9;
                
                    {
                        if (callSite != -1) break block10;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>";
                    objectArray5[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-760824017590324854L, (long)l2);
                    return;
                }
                callSite = callSite2;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l3;
            objectArray2 = objectArray6;
            objectArray6[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = ElytraMace.l.player.fallDistance;
        CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray7, (long)-659355626871643581L, (long)l2);
        CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray2, (long)-621122053466350210L, (long)l2);
        CallSite callSite5 = callSite;
        ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (int)callSite5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (String)((Object)callSite4) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.B>" + (String)((Object)callSite3)), (long)-772422588411660902L, (long)l2);
        this.af = EquipChestSelectMaceMode.EquipChest;
        this.ag = (int)callSite2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void C(Object[] var1_1) {
        block21: {
            block19: {
                block20: {
                    block17: {
                        block18: {
                            block16: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                var4_3 = v0 ^ 112971329989961L;
                                var6_4 = v0 ^ 23799178559834L;
                                var8_5 = ZkmStringPool.a("r", (long)-279847900553285159L, (long)var2_2);
                                
                                v1 = new Object[2];
                                v1[1] = false;
                                v1[0] = var4_3;
                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-221433300813009966L, (long)var2_2);
                                if (var8_5 != null) break block16;
                                if (v2 /* !! */  == false) {
                                    return;
                                }
                            
                                v2 /* !! */  = (CallSite)ElytraMace.l.player.onGround();
                            }
                            
                            v4 = var8_5;
                            if (var2_2 >= 0L) {
                                if (v4 != null) break block17;
                            }
                            ** GOTO lbl46
                        
                            {
                                if (v2 /* !! */  == false) break block18;
                            }
                            v7 = new Object[2];
                            v7[1] = var6_4;
                            v7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.C>";
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-104433439965461297L, (long)var2_2);
                            return;
                        }
                        cfr_temp_0 = ElytraMace.l.player.getY() - (this.O.getY() - 4.0);
                        v2 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                    }
                    
                    v4 = var8_5;
lbl46:
                    // 2 sources

                    if (v4 != null) break block19;
                
                    {
                        if (v2 /* !! */  >= 0) break block20;
                    }
                    v10 = new Object[2];
                    v10[1] = var6_4;
                    v10[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.C>";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-104433439965461297L, (long)var2_2);
                    return;
                }
                
                v11 = this;
                if (var8_5 != null) break block21;
                v2 /* !! */  = (CallSite)v11.Q;
            
            }
            if (v2 /* !! */  <= 0) return;
            v11 = this;
        }
        --v11.Q;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] objectArray) {
        block5: {
            ElytraMace elytraMace;
            long l;
            String string;
            block6: {
                string = (String)objectArray[0];
                l = (Long)objectArray[1];
                long l2 = (l = bb ^ l) ^ 0x2B0E896082D1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7855741308114591938L, (long)l);
                this.C.e(new Object[0]);
                CallSite callSite2 = callSite;
                
                elytraMace = this;
                if (callSite2 != null) break block5;
            
                {
                    if (elytraMace.I.a().booleanValue()) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = string;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7819915879349417208L, (long)l);
                return;
            }
            ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.D>" + string + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.D>"), (long)-7998436513309634526L, (long)l);
            this.T = Double.NaN;
            elytraMace = this;
        }
        elytraMace.N = EquipRiseMode.SwapOn;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] objectArray) {
        block6: {
            block5: {
                ElytraMace elytraMace;
                long l = (Long)objectArray[0];
                long l2 = l = bb ^ l;
                long l3 = l2 ^ 0x6C13A7565D07L;
                long l4 = l2 ^ 0x7CF6B1F34B4DL;
                long l5 = l2 ^ 0x28740378A135L;
                CallSite callSite = ZkmStringPool.a("r", (long)3006038373891253363L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = ElytraMace.l.player.containerMenu.getCarried();
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l4;
                objectArray4[0] = ElytraMace.l.player.getY();
                CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray4, (long)2894743028968455350L, (long)l);
                boolean bl = ElytraMace.l.player.onGround();
                boolean bl2 = ElytraMace.l.player.isFallFlying();
                int n = ElytraMace.l.player.containerMenu.getStateId();
                String string = ElytraMace.l.player.containerMenu.getClass().getSimpleName();
                CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray3, (long)2996048475010941835L, (long)l);
                CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray2, (long)2996048475010941835L, (long)l);
                ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite4) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite3) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + string + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + bl2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + bl + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>" + (String)((Object)callSite2)), (long)3148723408089836399L, (long)l);
                CallSite callSite5 = callSite;
                
                elytraMace = this;
                if (callSite5 != null) break block5;
            
                {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l5;
                    objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.E>";
                    if (ZkmStringPool.a("\u00fd", (Object)elytraMace, (Object)objectArray5, (long)3013747797801973215L, (long)l) == false) break block6;
                }
                elytraMace = this;
            }
            elytraMace.N = EquipRiseMode.Rise;
        }
    }

    @EventHandler(priority=400)
    public void a(ModuleState15 moduleState15) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        block23: {
            int n;
            long l5;
            block22: {
                block21: {
                    long l6;
                    block20: {
                        long l7 = l4 = bb ^ 0xA53DB19EA12L;
                        l6 = l7 ^ 0x488C1C14C9B7L;
                        l5 = l7 ^ 0x219437837010L;
                        l3 = l7 ^ 0x351521BDB2F4L;
                        l2 = l7 ^ 0x4584845B0068L;
                        long l8 = l7 ^ 0x57147DD021DDL;
                        l = l7 ^ 0x75E429F9523CL;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)127776535889579009L, (long)l4);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l8;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)16102767665037481L, (long)l4) == false) break block20;
                    
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    
                    if (ClientComponent80.a(objectArray)) break block21;
                
                    return;
                }
                
                
                if (!moduleState15.a(new Object[0])) break block22;
            
                this.Y = false;
                return;
            
            }
            
            n = this.V;
        
            
            if (n == ElytraMace.l.player.tickCount) {
                moduleState15.d = this.W;
                moduleState15.e = this.X;
                moduleState15.a(new Object[0]);
                this.Y = true;
                return;
            }
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)86312168438633776L, (long)l4);
            
            
            if (callSite != null) break block23;
        
            this.Y = false;
        
            return;
        }
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)ElytraMace.l.player);
        Object[] objectArray = new Object[2];
        objectArray[1] = 1.0;
        objectArray[0] = new ClientComponent11((float)callSite[0], (float)callSite[1]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ClientComponent11 clientComponent112 = clientComponent11.f(objectArray).b(objectArray2);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = clientComponent113;
        objectArray3[0] = l2;
        Pair[] pairArray = ClientComponent11.a(objectArray3);
        ClientComponent11 clientComponent114 = clientComponent113;
        double d = 3.4028234663852886E38;
        for (Pair pair : pairArray) {
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = pair;
            objectArray4[1] = clientComponent11;
            objectArray4[0] = l;
            ClientComponent11 clientComponent115 = ClientComponent11.l(objectArray4);
            double d2 = clientComponent115.a(new Object[0]).distanceTo(clientComponent112.a(new Object[0]));
            
            if (!(d2 < d)) continue;
        
            clientComponent114 = clientComponent115;
            d = d2;
        }
        this.V = ElytraMace.l.player.tickCount;
        this.W = clientComponent114.a(new Object[0]);
        long cfr_ignored_0 = 0x7FB9413462D8764FL ^ l4;
        this.X = clientComponent114.b(new Object[0]);
        this.Y = true;
        moduleState15.d = this.W;
        moduleState15.e = this.X;
        moduleState15.a(new Object[0]);
        float f = this.X;
        float f2 = this.W;
        String string = String.valueOf((Object)this.N);
        ZkmStringPool.a("r", (Object)("onGrim phase=" + string + " yaw=" + f2 + " pitch=" + f), (long)270463014019908381L, (long)l4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(ClientComponent5 clientComponent5) {
        boolean bl;
        block23: {
            block24: {
                float f;
                float f2;
                Object object;
                CallSite callSite;
                long l;
                block22: {
                    block21: {
                        l = bb ^ 0x4D3E9DEC8C0CL;
                        long l2 = l ^ 0x10793B2547C3L;
                        callSite = ZkmStringPool.a("r", (long)7483772535371295263L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7360977514046826167L, (long)l) != false) {
                            return;
                        }
                    
                        
                        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                            return;
                        }
                    
                        
                        object = this.Y;
                        if (callSite != null) break block21;
                        if (!object) {
                            return;
                        }
                    
                        clientComponent5.e = this.W;
                        clientComponent5.f = this.X;
                        clientComponent5.a(new Object[0]);
                        this.Y = false;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (long)7478631411092385284L, (long)l);
                    }
                    
                    if (callSite != null) break block22;
                
                    {
                        if (!object) return;
                    }
                    object = ElytraMace.l.player.isFallFlying();
                }
                
                if (!object) return;
            
                {
                    clientComponent5.g = true;
                    ClientComponent5 clientComponent52 = clientComponent5;
                    ClientComponent5 clientComponent53 = clientComponent52;
                    f2 = clientComponent52.e;
                    f = this.ae ? 1.0E-4f : -1.0E-4f;
                }
                
                clientComponent53.e = f2 + f;
                ElytraMace elytraMace = this;
                bl = this.ae;
                if (callSite != null) break block23;
                if (bl) break block24;
            
                bl = true;
                break block23;
            }
            bl = false;
        }
        elytraMace.ae = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        int n;
        long l;
        block12: {
            long l2;
            block11: {
                Object object;
                long l3;
                block10: {
                    long l4 = l3 = bb ^ 0x2154492C5170L;
                    long l5 = l4 ^ 0x638B8E2172D5L;
                    long l6 = l4 ^ 0x64CB6039C5B5L;
                    l = l6 >>> 32;
                    n = (int)(l6 << 32 >>> 32);
                    l2 = l4 ^ 0x44673862DA48L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4996779990820210845L, (long)l3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    object = ClientComponent80.a(objectArray);
                    if (callSite != null) break block10;
                    if (!object) {
                        return;
                    }
                
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)-4993080420838034568L, (long)l3);
                
                }
                
                if (!object) break block11;
            
                {
                    if (ElytraMace.l.player.isFallFlying()) break block12;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            this.ad.a(objectArray);
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = l;
        this.ad.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 var1_1) {
        block69: {
            block70: {
                block71: {
                    block68: {
                        block67: {
                            v0 = var2_2 = ElytraMace.bb ^ 99587519285588L;
                            var4_3 = v0 ^ 51723546559616L;
                            var6_4 = v0 ^ 26717946850033L;
                            var8_5 = v0 ^ 83563933989477L;
                            var10_6 = v0 ^ 76068909504283L;
                            var12_7 = v0 ^ 14542690998329L;
                            v1 = v0 ^ 39993814320566L;
                            var14_8 = (int)(v1 >>> 32);
                            var15_9 = (int)(v1 << 32 >>> 48);
                            var16_10 = (int)(v1 << 48 >>> 48);
                            var17_11 = v0 ^ 105183354896236L;
                            var19_12 = ZkmStringPool.a("r", (long)-2124673361132130489L, (long)var2_2);
                            
                            v2 = ZkmStringPool.a("\u00fd", (Object)this, (long)-2120781971555095716L, (long)var2_2);
                        
                            {
                                if (v2 == false) return;
                            }
                            v5 = new Object[1];
                            v5[0] = var6_4;
                            
                            
                            if (ClientComponent80.a(v5) == false) return;
                        
                            v7 = ElytraMace.l.player.isFallFlying();
                        
                            
                            if (!v7) {
                                return;
                            }
                        
                            
                            
                            if (this.V != ElytraMace.l.player.tickCount) return;
                        
                        
                            {
                                ** if (this.Y) goto lbl56
                            }
lbl55:
                            // 1 sources

                            return;
lbl56:
                            // 1 sources

                            
                            v13 = this.N;
                            v14 = EquipRiseMode.Rise;
                        
                            {
                                if (v13 == v14) break block67;
                            }
                            
                            
                            if (this.N == EquipRiseMode.Acquire) break block67;
                        
                            v18 = this.N;
                            v19 = EquipRiseMode.Dive;
                        
                            if (v18 != v19) {
                                return;
                            }
                        }
                        
                        v21 = var1_1.f;
                    
                        {
                            if (v21 != false) return;
                        }
                        
                        if (var1_1.a(new Object[0])) {
                            return;
                        }
                    
                        v25 = new Object[1];
                        v25[0] = var4_3;
                        
                        if (!this.ad.c(v25)) {
                            return;
                        }
                    
                        
                        v27 = new Object[1];
                        v27[0] = var12_7;
                        v28 = this.ad.b(v27);
                    
                        
                        if (!v28) break block68;
                        v30 = this.ad;
                    
                        v32 = new Object[6];
                        v32[5] = 0.005;
                        v32[4] = Float.valueOf(ClientComponent98.a(new Object[0]));
                        v32[3] = Float.valueOf(ClientComponent98.b(new Object[0]));
                        v32[2] = Float.valueOf(this.W);
                        v32[1] = var8_5;
                        v32[0] = Float.valueOf(this.X);
                        v33 = v30.a(v32);
                        break block71;
                    }
                    v33 = null;
                }
                var20_13 = v33;
                
                if (this.N != EquipRiseMode.Acquire) break block69;
            
                {
                    if (var20_13 == null) break block70;
                    v39 = this.ad;
                }
                v40 = new Object[1];
                v40[0] = var10_6;
                if (v39.d(v40)) {
                    v41 = new Object[2];
                    v41[1] = var17_11;
                    v41[0] = var20_13;
                    v42 = new Object[2];
                    v42[1] = this.ad.b(v41);
                    v42[0] = var1_1;
                    this.ad.d(v42);
                    return;
                }
            }
            this.ad.e(new Object[]{var1_1});
            return;
        }
        
        if (var20_13 == null) {
            return;
        }
    
        v44 = new Object[2];
        v44[1] = Float.valueOf(this.W);
        v44[0] = Float.valueOf(this.X);
        var21_14 = VectorHelper7.a(v44);
        v45 = new Object[7];
        v45[6] = (double)this.B.a(new Object[0]);
        v45[5] = (int)((char)var16_10);
        v45[4] = 0.0;
        v45[3] = var15_9;
        v45[2] = var21_14;
        v45[1] = var20_13;
        v45[0] = var14_8;
        var22_15 = EntityHelper10.c(v45);
        
        if (var22_15 == null) return;
    
        
        if (var22_15.dot(var21_14) <= ElytraMace.l.player.getDeltaMovement().dot(var21_14)) {
            return;
        }
    
        v48 = new Object[2];
        v48[1] = var22_15;
        v48[0] = var1_1;
        this.ad.d(v48);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(BooleanState2 booleanState2) {
        ElytraMace elytraMace;
        long l;
        long l2;
        block29: {
            Object object;
            CallSite callSite;
            long l3;
            long l4;
            long l5;
            block28: {
                block27: {
                    block26: {
                        long l6 = l2 = bb ^ 0x786A3669982EL;
                        long l7 = l6 ^ 0x3AB5F164BB8BL;
                        l5 = l6 ^ 0x53ADDAF3022CL;
                        l4 = l6 ^ 0x177E19DAD668L;
                        l3 = l6 ^ 0x472CCCCDC0C8L;
                        l = l6 ^ 0x6D23342C1103L;
                        long l8 = l6 ^ 0x252D90A053E1L;
                        callSite = ZkmStringPool.a("r", (long)8356858111212158525L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l8;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8216051539293450901L, (long)l2);
                        if (callSite != null) break block26;
                    
                        {
                            if (object == false) return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l7;
                        object = ClientComponent80.a(objectArray);
                    }
                    
                    if (callSite != null) break block27;
                
                    {
                        if (object == false) return;
                    }
                    object = booleanState2.a(new Object[0]);
                }
                
                if (callSite != null) break block28;
                if (object != false) {
                    return;
                }
            
                
                object = this.ak;
            
            }
            
            if (object != ElytraMace.l.player.tickCount) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                this.al = (float[])ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8290799587399329548L, (long)l2);
                this.ak = ElytraMace.l.player.tickCount;
            }
        
            
            if (this.al == null) {
                return;
            }
        
            ClientComponent11 clientComponent11 = new ClientComponent11(this.al[0], this.al[1]);
            
            Object[] objectArray = new Object[3];
            objectArray[2] = this.A.a();
            objectArray[1] = l4;
            objectArray[0] = clientComponent11;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            booleanState2.a(new Object[]{booleanState2.a(new Object[0]).e(objectArray).b(objectArray2)});
            elytraMace = this;
            if (callSite != null) break block29;
        
            {
                if (elytraMace.am == ElytraMace.l.player.tickCount) return;
            }
            this.am = ElytraMace.l.player.tickCount;
            elytraMace = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)this.al[0];
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = (double)this.al[1];
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = (double)ElytraMace.l.player.getYRot();
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = (double)ElytraMace.l.player.getXRot();
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray5, (long)8242186170217047800L, (long)l2);
        CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray4, (long)8242186170217047800L, (long)l2);
        CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray3, (long)8242186170217047800L, (long)l2);
        CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray, (long)8242186170217047800L, (long)l2);
        String string = String.valueOf((Object)elytraMace.N);
        ZkmStringPool.a("r", (Object)("ghostRotate phase=" + string + " target=" + (String)((Object)callSite4) + "/" + (String)((Object)callSite3) + " body=" + (String)((Object)callSite2) + "/" + (String)((Object)callSite)), (long)8213600986094743841L, (long)l2);
    }

    /*
     * Exception decompiling
     */
    private float[] a(Object[] var1_1) {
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
    private float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x5AAF9F49EA4CL;
        long l4 = l2 ^ 0x64D8B0307000L;
        long l5 = l2 ^ 0x41B1749C6860L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        boolean bl = ClientComponent107.b(objectArray2);
        float f = 0.0f;
        CallSite callSite = ZkmStringPool.a("r", (long)-1941422108700383030L, (long)l);
        double d = Double.MAX_VALUE;
        float f2 = -10.0f;
        while (f2 <= 10.0f) {
            block10: {
                block12: {
                    double d2;
                    block11: {
                        Vec3 vec3 = ElytraMace.l.player.getDeltaMovement();
                        for (int i = 0; i < 40; ++i) {
                            Object[] objectArray3 = new Object[5];
                            objectArray3[4] = l4;
                            objectArray3[3] = bl;
                            objectArray3[2] = Float.valueOf(f2);
                            objectArray3[1] = Float.valueOf(this.U);
                            objectArray3[0] = vec3;
                            vec3 = ClientHelper9.a(objectArray3);
                            
                            if (callSite == null) {
                                continue;
                            }
                            break block10;
                        
                        }
                        
                        d2 = Math.abs(vec3.y);
                        if (callSite != null) break block11;
                    
                        {
                            if (!(d2 < d)) break block12;
                        }
                        d2 = Math.abs(vec3.y);
                    }
                    d = d2;
                    f = f2;
                }
                f2 += 0.1f;
            }
            if (callSite == null) continue;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        reference var15_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1989828067407386590L, (long)l) - ElytraMace.l.player.getY();
        return Math.max(-90.0f, Math.min(90.0f, f -= (float)Math.max(-5.0, Math.min(5.0, (double)var15_11))));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(ModuleState20 var1_1) {
        block79: {
            block80: {
                block81: {
                    block77: {
                        block78: {
                            block75: {
                                block76: {
                                    block73: {
                                        block74: {
                                            block71: {
                                                block72: {
                                                    block69: {
                                                        block70: {
                                                            block67: {
                                                                block68: {
                                                                    block66: {
                                                                        v0 = var2_2 = ElytraMace.bb ^ 76271600766971L;
                                                                        var4_3 = v0 ^ 8253226789982L;
                                                                        var6_4 = v0 ^ 95527838596471L;
                                                                        var8_5 = v0 ^ 62252880014541L;
                                                                        var10_6 = v0 ^ 92673476716866L;
                                                                        var12_7 = v0 ^ 113247835250986L;
                                                                        var14_8 = v0 ^ 99928710435252L;
                                                                        var16_9 = v0 ^ 26499870770228L;
                                                                        var18_10 = v0 ^ 110988625213166L;
                                                                        var20_11 = ZkmStringPool.a("r", (long)7218350017187572200L, (long)var2_2);
                                                                        
                                                                        v1 = new Object[1];
                                                                        v1[0] = var4_3;
                                                                        v2 /* !! */  = ClientComponent80.a(v1);
                                                                        if (var20_11 != null) break block66;
                                                                        if (!v2 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                    
                                                                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (long)7223324951786974707L, (long)var2_2);
                                                                    }
                                                                    
                                                                    if (var20_11 != null) break block67;
                                                                
                                                                    {
                                                                        if (!v2 /* !! */ ) break block68;
                                                                        v8 = new Object[1];
                                                                        v8[0] = var18_10;
                                                                        v9 = this.ad.e(v8);
                                                                    }
                                                                    if (v9) {
                                                                        var1_1.m = true;
                                                                    }
                                                                }
                                                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (long)7223324951786974707L, (long)var2_2);
                                                            }
                                                            
                                                            if (var20_11 != null) break block69;
                                                        
                                                            {
                                                                if (!v2 /* !! */ ) break block70;
                                                                ** if (this.N != EquipRiseMode.Acquire) goto lbl77
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                v16 = new Object[1];
                                                                v16[0] = var14_8;
                                                                if (!this.ad.d(v16)) {
                                                                    this.ai = false;
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                        
                                                        v17 = new Object[1];
                                                        v17[0] = var6_4;
                                                        v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)7259999667966242035L, (long)var2_2);
                                                    
                                                    }
                                                    
                                                    if (!v2 /* !! */ ) break block71;
                                                
                                                    {
                                                        v22 /* !! */  = ElytraMace.l.player.isFallFlying();
                                                        if (var20_11 != null) break block72;
                                                        if (v22 /* !! */  == 0) break block71;
                                                    }
                                                    v23 = new Object[1];
                                                    v23[0] = var10_6;
                                                    v22 /* !! */  = (int)ClientComponent107.b(v23);
                                                }
                                                
                                                if (var20_11 != null) break block73;
                                                if (v22 /* !! */  == 0) break block74;
                                            
                                            }
                                            this.ai = false;
                                            return;
                                        }
                                        v25 = new Object[1];
                                        v25[0] = var8_5;
                                        v22 /* !! */  = (int)ClientComponent114.b(v25);
                                    }
                                    
                                    if (var20_11 != null) break block75;
                                
                                    {
                                        if (v22 /* !! */  == 0) break block76;
                                    }
                                    this.ai = false;
                                    return;
                                }
                                v22 /* !! */  = ElytraMace.l.player.tickCount - this.Z;
                            }
                            
                            if (var20_11 != null) break block77;
                        
                            {
                                if (v22 /* !! */  >= 6) break block78;
                                return;
                            }
                        }
                        
                        v30 = new Object[1];
                        v30[0] = var16_9;
                        v22 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)7336498398404617536L, (long)var2_2);
                    
                    }
                    
                    if (v22 /* !! */  == 0) break block79;
                
                    {
                        v35 = this;
                        if (var20_11 != null) break block80;
                        if (v35.ai) break block81;
                    }
                    ZkmStringPool.a("r", (Object)"ghost: rocket due", (long)7361608168268080884L, (long)var2_2);
                }
                v35 = this;
            }
            v35.ai = true;
            return;
        }
        v36 = new Object[1];
        v36[0] = var12_7;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)7253177316436679018L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        SilentAltMode silentAltMode;
        long l;
        long l2;
        block39: {
            long l3;
            block38: {
                int n;
                long l4;
                block37: {
                    int n2;
                    long l5;
                    long l6;
                    block36: {
                        ElytraMace elytraMace;
                        long l7;
                        block35: {
                            LocalPlayer localPlayer;
                            Item item;
                            Item item2;
                            block34: {
                                Item item3;
                                Item item4;
                                l2 = (Long)objectArray[0];
                                long l8 = l2 = bb ^ l2;
                                l7 = l8 ^ 0x5A3E53A6E1F3L;
                                l3 = l8 ^ 0x75B5D34D2CEDL;
                                l6 = l8 ^ 0x7B91E9CC431DL;
                                l4 = l8 ^ 0x3D8BAAF39301L;
                                l5 = l8 ^ 0x717F96898744L;
                                l = l8 ^ 0x39D8811745EFL;
                                CallSite callSite = ZkmStringPool.a("r", (long)7690955699326052223L, (long)l2);
                                
                                item4 = ElytraMace.l.player.getMainHandItem().getItem();
                                item3 = Items.FIREWORK_ROCKET;
                            
                                {
                                    if (item4 != item3) break block34;
                                }
                                ElytraMace.l.gameMode.useItem((Player)ElytraMace.l.player, InteractionHand.MAIN_HAND);
                                ElytraMace.l.player.swing(InteractionHand.MAIN_HAND);
                                this.Z = ElytraMace.l.player.tickCount;
                                return;
                            }
                            
                            item2 = ElytraMace.l.player.getOffhandItem().getItem();
                            item = Items.FIREWORK_ROCKET;
                        
                            
                            if (item2 != item) break block35;
                            ElytraMace.l.gameMode.useItem((Player)ElytraMace.l.player, InteractionHand.OFF_HAND);
                            localPlayer = ElytraMace.l.player;
                        
                            localPlayer.swing(InteractionHand.OFF_HAND);
                            this.Z = ElytraMace.l.player.tickCount;
                            return;
                        }
                        
                        elytraMace = this;
                    
                        {
                            if (elytraMace.H.a().booleanValue()) break block36;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            if (!ClientComponent107.a(objectArray2)) break block36;
                            return;
                        }
                    }
                    silentAltMode = (SilentAltMode)this.z.a();
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l6;
                    objectArray3[1] = silentAltMode;
                    objectArray3[0] = itemStack -> {
                        boolean bl;
                        long l = bb ^ 0x7ADFCB72135AL;
                        
                        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
                    
                        return bl;
                    };
                    n = ClientComponent118.b(objectArray3);
                    
                    n2 = n;
                
                    {
                        if (n2 != -1) break block37;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "No fireworks";
                    objectArray4[0] = l5;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7532297747085978739L, (long)l2);
                    return;
                }
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = n;
                objectArray5[3] = l4;
                objectArray5[2] = silentAltMode;
                objectArray5[1] = 48;
                objectArray5[0] = this;
                
                if (!PacketComponent2.f(objectArray5)) {
                    ZkmStringPool.a("r", (Object)"fireRocket: swap failed", (long)7547707302904965219L, (long)l2);
                    return;
                }
            
                
                if (silentAltMode != SilentAltMode.Normal) break block38;
                ElytraMace.l.gameMode.useItem((Player)ElytraMace.l.player, InteractionHand.MAIN_HAND);
                break block39;
            
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l3;
            objectArray6[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(objectArray6);
        }
        
        ElytraMace.l.player.swing(InteractionHand.MAIN_HAND);
        ElytraMace elytraMace = this;
    
        {
            elytraMace.Z = ElytraMace.l.player.tickCount;
            if (silentAltMode == SilentAltMode.Normal) return;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = this;
        PacketComponent2.i(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=45)
    public void a(ClientComponent8 var1_1) {
        block74: {
            block73: {
                block72: {
                    block71: {
                        block69: {
                            block70: {
                                block67: {
                                    block68: {
                                        block66: {
                                            block65: {
                                                block64: {
                                                    block62: {
                                                        block63: {
                                                            block61: {
                                                                v0 = var2_2 = ElytraMace.bb ^ 97848203249407L;
                                                                var4_3 = v0 ^ 28732398544218L;
                                                                var6_4 = v0 ^ 17264165518562L;
                                                                var8_5 = v0 ^ 39212166690410L;
                                                                var10_6 = v0 ^ 116331887836380L;
                                                                var12_7 = v0 ^ 97060611396754L;
                                                                var14_8 = v0 ^ 102607230409112L;
                                                                var16_9 = v0 ^ 85448594558930L;
                                                                var18_10 = v0 ^ 128423043010671L;
                                                                var20_11 = v0 ^ 6294973730096L;
                                                                var22_12 = v0 ^ 61377275431023L;
                                                                var24_13 = v0 ^ 22757206753495L;
                                                                var26_14 = v0 ^ 101247489622652L;
                                                                var28_15 = ZkmStringPool.a("r", (long)7865720061831962860L, (long)var2_2);
                                                                
                                                                v1 = new Object[1];
                                                                v1[0] = var4_3;
                                                                v2 /* !! */  = ClientComponent80.a(v1);
                                                                if (var28_15 != null) break block61;
                                                                if (!v2 /* !! */ ) {
                                                                    return;
                                                                }
                                                            
                                                                v4 = new Object[1];
                                                                v4[0] = var20_11;
                                                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)7842006977414638660L, (long)var2_2);
                                                            }
                                                            
                                                            if (var28_15 != null) break block62;
                                                        
                                                            {
                                                                if (!v2 /* !! */ ) break block63;
                                                                if (var1_1.b != SequentialVanillaMode.Vanilla) return;
                                                            }
                                                            
                                                            if (var1_1.f(new Object[0]) != false) return;
                                                            v9 = new Object[2];
                                                            v9[1] = var1_1;
                                                            v9[0] = var22_12;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)8030124732810001306L, (long)var2_2);
                                                            return;
                                                        
                                                        }
                                                        v11 = new Object[3];
                                                        v11[2] = true;
                                                        v11[1] = SequentialVanillaMode.Sequential;
                                                        v11[0] = var8_5;
                                                        v2 /* !! */  = var1_1.b(v11);
                                                    }
                                                    if (v2 /* !! */ ) {
                                                        return;
                                                    }
                                                    
                                                    v12 = this;
                                                    if (var28_15 != null) break block64;
                                                
                                                    {
                                                        if (v12.N != EquipRiseMode.Attack) return;
                                                    }
                                                    v12 = this;
                                                }
                                                
                                                v15 /* !! */  = v12.Q;
                                                if (var28_15 != null) break block65;
                                            
                                                {
                                                    if (v15 /* !! */  > 0) return;
                                                }
                                                v18 = new Object[2];
                                                v18[1] = var10_6;
                                                v18[0] = this.O;
                                                v15 /* !! */  = (int)ZkmStringPool.a("r", (Object)v18, (long)7782942930001082456L, (long)var2_2);
                                            }
                                            
                                            if (var28_15 != null) break block66;
                                            if (v15 /* !! */  == 0) {
                                                return;
                                            }
                                        
                                            v20 = new Object[1];
                                            v20[0] = var6_4;
                                            v15 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)7874417434588061109L, (long)var2_2);
                                        }
                                        var29_16 = v15 /* !! */ ;
                                        var30_17 = ElytraMace.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                        
                                        v21 = var29_16;
                                        if (var28_15 != null) break block67;
                                    
                                        {
                                            if (v21 != -1) break block68;
                                            ** if (var30_17 != 0) goto lbl133
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            v26 = new Object[2];
                                            v26[1] = "No mace";
                                            v26[0] = var24_13;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)8006130380316404704L, (long)var2_2);
                                            return;
                                        }
                                    }
                                    v21 = var30_17;
                                }
                                
                                v27 = v21 != 0 ? ElytraMace.l.player.getMainHandItem() : ElytraMace.l.player.getInventory().getItem(var29_16);
                            
                                var31_18 = v27;
                                
                                v29 = ElytraMace.l.player.getAttackRangeWith(var31_18).isInRange((LivingEntity)ElytraMace.l.player, this.O.getBoundingBox(), 0.0);
                                if (var28_15 != null) break block69;
                            
                                {
                                    if (v29 != 0) break block70;
                                }
                                ZkmStringPool.a("r", (Object)"Attack: out of reach, waiting", (long)8011255027244314608L, (long)var2_2);
                                return;
                            }
                            v29 = var29_16;
                        }
                        
                        if (var28_15 != null) break block71;
                    
                        {
                            if (v29 == -1) break block72;
                        }
                        v34 = new Object[5];
                        v34[4] = var29_16;
                        v34[3] = var12_7;
                        v34[2] = (SilentAltMode)this.z.a();
                        v34[1] = 48;
                        v34[0] = this;
                        v29 = (int)PacketComponent2.f(v34);
                    }
                    
                    if (var28_15 != null) break block73;
                    if (v29 == 0) break block72;
                
                    v29 = 1;
                    break block73;
                }
                v29 = 0;
            }
            var32_19 = v29;
            v36 = new Object[2];
            v36[1] = var14_8;
            v36[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
            v37 = new Object[2];
            v37[1] = var16_9;
            v37[0] = ElytraMace.l.player.getY();
            v38 = new Object[2];
            v38[1] = var16_9;
            v38[0] = this.O.getY();
            var33_20 = ZkmStringPool.a("r", (Object)v38, (long)7832604396396525609L, (long)var2_2);
            var34_21 = ZkmStringPool.a("r", (Object)v37, (long)7832604396396525609L, (long)var2_2);
            var35_22 = ElytraMace.l.player.isFallFlying();
            var36_23 = ZkmStringPool.a("r", (Object)v36, (long)7857421766693717780L, (long)var2_2);
            var37_24 = var29_16;
            var38_25 = String.valueOf(this.z.a());
            var39_26 = var32_19;
            var40_27 = ElytraMace.l.player.fallDistance;
            
            ZkmStringPool.a("r", (Object)("Attack: sending, fallDistance=" + var40_27 + " swapped=" + (boolean)var39_26 + " swapMode=" + var38_25 + " maceSlot=" + var37_24 + " chest=" + (String)var36_23 + " gliding=" + var35_22 + " y=" + (String)var34_21 + " targetY=" + (String)var33_20), (long)8011255027244314608L, (long)var2_2);
            ElytraMace.l.player.connection.send((Packet)new ServerboundAttackPacket(this.O.getId()));
            ElytraMace.l.player.swing(InteractionHand.MAIN_HAND);
            if (var28_15 != null) return;
        
            {
                if (var32_19 == 0) break block74;
            }
            v41 = new Object[2];
            v41[1] = var26_14;
            v41[0] = this;
            PacketComponent2.i(v41);
        }
        v42 = new Object[2];
        v42[1] = var18_10;
        v42[0] = "Strike sent";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v42, (long)8050636503927641594L, (long)var2_2);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [39[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private void G(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (Integer)var1_1[1];
        var5_4 = (String)var1_1[2];
        var6_5 = (var2_2 = ElytraMace.bb ^ var2_2) ^ 9864983780714L;
        var8_6 = ZkmStringPool.a("r", (long)4520206183440593790L, (long)var2_2);
        
        v0 = ElytraMace.l.player.getInventory().getSelectedSlot();
    
        {
            var9_7 = v0 == var4_3;
        }
        
        v3 = new Object[4];
        v3[3] = var4_3;
        v3[2] = var6_5;
        v3[1] = 48;
        v3[0] = this;
        v4 = ClientComponent124.a(v3);
    
        {
            if (v4) ** GOTO lbl48
            v9 = var5_4;
            v10 = var4_3;
            v11 = ClientComponent124.a(new Object[0]);
        }
        var10_8 = ClientComponent124.a(new Object[0]);
        var11_9 = v11 == null ? "none" : ZkmStringPool.a("\u00fd", (Object)ClientComponent124.a(new Object[0]), (long)4457167566159212475L, (long)var2_2);
        var12_10 = v10;
        var13_11 = v9;
        
        ZkmStringPool.a("r", (Object)("ghostSelect " + var13_11 + ": slot " + var12_10 + " refused, lock owner=" + (String)var11_9 + " priority=" + var10_8), (long)4377475935299828834L, (long)var2_2);
        return;
lbl48:
        // 1 sources

        v12 = var9_7;
    
        
        if (v12 != false) return;
        ZkmStringPool.a("r", (Object)("ghostSelect " + var5_4 + ": pressed hotbar " + var4_3), (long)4377475935299828834L, (long)var2_2);
        return;
    
    }

    /*
     * Exception decompiling
     */
    private void H(Object[] var1_1) {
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
    private void I(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        long l3;
        long l4;
        ClientComponent8 clientComponent8;
        block36: {
            Object object2;
            block35: {
                long l5;
                block34: {
                    EntityHitResult entityHitResult;
                    boolean bl;
                    block33: {
                        int n;
                        long l6;
                        block31: {
                            block32: {
                                clientComponent8 = (ClientComponent8)objectArray[0];
                                l4 = (Long)objectArray[1];
                                long l7 = l4 = bb ^ l4;
                                l5 = l7 ^ 0x39639F893750L;
                                l6 = l7 ^ 0x55464FED3252L;
                                l3 = l7 ^ 0x61D9F4B19716L;
                                l2 = l7 ^ 0x713CE214815CL;
                                l = l7 ^ 0x48473EE89EE1L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-2042775836542833054L, (long)l4);
                                
                                n = this.Q;
                                if (callSite != null) break block31;
                            
                                {
                                    if (n > 0) break block32;
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = l6;
                                    objectArray2[0] = this.O;
                                    if (ZkmStringPool.a("r", (Object)objectArray2, (long)-2122130215417235754L, (long)l4) != false) break block33;
                                }
                            }
                            n = this.Q;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l6;
                        objectArray3[0] = this.O;
                        ZkmStringPool.a("r", (Object)("Attack: waiting, attackWait=" + n + " alive=" + (boolean)ZkmStringPool.a("r", (Object)objectArray3, (long)-2122130215417235754L, (long)l4)), (long)-2187748263757536898L, (long)l4);
                        return;
                    }
                    
                    bl = ElytraMace.l.player.getMainHandItem().getItem() instanceof MaceItem;
                
                    
                    if (!bl) {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l3;
                        objectArray4[0] = ElytraMace.l.player.getMainHandItem();
                        ZkmStringPool.a("r", (Object)("Attack: mace not in hand, hand=" + (String)((Object)ZkmStringPool.a("r", (Object)objectArray4, (long)-2052207681799255654L, (long)l4))), (long)-2187748263757536898L, (long)l4);
                        return;
                    }
                
                    object = ElytraMace.l.hitResult;
                    
                    if (!(object instanceof EntityHitResult)) break block34;
                
                    EntityHitResult entityHitResult2 = (EntityHitResult)object;
                    
                    entityHitResult = entityHitResult2;
                
                    {
                        if (entityHitResult.getEntity() == this.O) break block35;
                    }
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l5;
                objectArray5[0] = ElytraMace.l.hitResult;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l2;
                objectArray6[0] = ElytraMace.l.player.getEyePosition().distanceTo(this.O.getEyePosition());
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l2;
                objectArray7[0] = ElytraMace.l.player.getY();
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l2;
                objectArray8[0] = this.O.getY();
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l2;
                objectArray9[0] = (double)ElytraMace.l.player.getYRot();
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = l2;
                objectArray10[0] = (double)ElytraMace.l.player.getXRot();
                CallSite callSite = ZkmStringPool.a("r", (Object)objectArray10, (long)-2144491082454124889L, (long)l4);
                CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray9, (long)-2144491082454124889L, (long)l4);
                CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray8, (long)-2144491082454124889L, (long)l4);
                CallSite callSite4 = ZkmStringPool.a("r", (Object)objectArray7, (long)-2144491082454124889L, (long)l4);
                CallSite callSite5 = ZkmStringPool.a("r", (Object)objectArray6, (long)-2144491082454124889L, (long)l4);
                boolean bl = ElytraMace.l.player.getAttackRangeWith(ElytraMace.l.player.getMainHandItem()).isInRange((LivingEntity)ElytraMace.l.player, this.O.getBoundingBox(), 0.0);
                String string = ClientComponent94.b(objectArray5);
                ZkmStringPool.a("r", (Object)("Attack: crosshair not on target, hit=" + string + " inRange=" + bl + " dist=" + (String)((Object)callSite5) + " y=" + (String)((Object)callSite4) + " targetY=" + (String)((Object)callSite3) + " body=" + (String)((Object)callSite2) + "/" + (String)((Object)callSite)), (long)-2187748263757536898L, (long)l4);
                return;
            }
            object = (KeyBindingAccessor)ElytraMace.l.options.keyAttack;
            
            object2 = object;
        
            {
                if (object2.getClickCount() == 0) break block36;
                return;
            }
        }
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l3;
        objectArray11[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l2;
        objectArray12[0] = ElytraMace.l.player.getY();
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l2;
        objectArray13[0] = this.O.getY();
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray13, (long)-2144491082454124889L, (long)l4);
        CallSite callSite6 = ZkmStringPool.a("r", (Object)objectArray12, (long)-2144491082454124889L, (long)l4);
        boolean bl = ElytraMace.l.player.isFallFlying();
        CallSite callSite7 = ZkmStringPool.a("r", (Object)objectArray11, (long)-2052207681799255654L, (long)l4);
        double d = ElytraMace.l.player.fallDistance;
        ZkmStringPool.a("r", (Object)("Attack: ghost click, fallDistance=" + d + " chest=" + (String)((Object)callSite7) + " gliding=" + bl + " y=" + (String)((Object)callSite6) + " targetY=" + (String)((Object)callSite)), (long)-2187748263757536898L, (long)l4);
        object.setClickCount(1);
        clientComponent8.a(new Object[0]);
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = "Strike sent";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-2218119896039761036L, (long)l4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean d(Object[] objectArray) {
        KeyBindingAccessor keyBindingAccessor;
        ClientComponent8 clientComponent8;
        block5: {
            boolean bl;
            long l = (Long)objectArray[0];
            clientComponent8 = (ClientComponent8)objectArray[1];
            l = bb ^ l;
            keyBindingAccessor = (KeyBindingAccessor)ElytraMace.l.options.keyUse;
            CallSite callSite = ZkmStringPool.a("r", (long)-4688662243446312150L, (long)l);
            
            bl = keyBindingAccessor.getClickCount();
            if (callSite != null) return bl;
        
            if (!bl) break block5;
            return false;
        }
        keyBindingAccessor.setClickCount(1);
        clientComponent8.a(new Object[0]);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String d(Object[] var1_1) {
        block37: {
            block38: {
                block35: {
                    block36: {
                        block34: {
                            block32: {
                                block33: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                    var4_3 = v0 ^ 131640160189068L;
                                    var6_4 = v0 ^ 79620495557071L;
                                    var8_5 = v0 ^ 2576396165766L;
                                    var10_6 = v0 ^ 44366934816656L;
                                    var12_7 = v0 ^ 53213647087793L;
                                    var15_8 = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                    var14_9 = ZkmStringPool.a("r", (long)5766262706709552577L, (long)var2_2);
                                    
                                    v1 = var15_8;
                                    if (var14_9 != null) break block32;
                                
                                    {
                                        if (v1.getItem() != Items.ELYTRA) break block33;
                                        v6 = new Object[3];
                                        v6[2] = 9;
                                        v6[1] = var4_3;
                                        v6[0] = 0;
                                        ** if (ZkmStringPool.a("r", (Object)v6, (long)5964835446709530964L, (long)var2_2) != -1) goto lbl35
                                    }
lbl34:
                                    // 1 sources

                                    return "Chestplate must be in the hotbar";
lbl35:
                                    // 1 sources

                                    break block36;
                                }
                                v1 = var15_8;
                            }
                            
                            v7 = new Object[2];
                            v7[1] = var8_5;
                            v7[0] = v1;
                            v8 /* !! */  = ZkmStringPool.a("r", (Object)v7, (long)5940178198484502342L, (long)var2_2);
                            if (var14_9 != null) break block34;
                        
                            {
                                if (v8 /* !! */  == false) return "Wear an elytra or a chestplate";
                            }
                            v11 = new Object[1];
                            v11[0] = var10_6;
                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)5915956321813653171L, (long)var2_2);
                        }
                        
                        v12 = -1;
                        if (var14_9 != null) break block35;
                    
                        {
                            if (v8 /* !! */  != v12) break block36;
                            return "Elytra must be in the hotbar";
                        }
                    }
                    v15 = new Object[1];
                    v15[0] = var6_4;
                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)5794667303470276760L, (long)var2_2);
                    v12 = -1;
                }
                
                if (var14_9 != null) break block37;
            
                {
                    if (v8 /* !! */  != v12) break block38;
                    return "Mace must be in the hotbar";
                }
            }
            v18 = new Object[4];
            v18[3] = 8;
            v18[2] = 0;
            v18[1] = var12_7;
            v18[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$ghostGearMissing$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
            v8 /* !! */  = (CallSite)ClientComponent118.e(v18);
            v12 = -1;
        }
        
        if (v8 /* !! */  != v12) return null;
    
        {
            if (ElytraMace.l.player.getOffhandItem().getItem() == Items.FIREWORK_ROCKET) return null;
            return "Fireworks must be in the hotbar or offhand";
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean e(Object[] objectArray) {
        Equippable equippable;
        long l;
        block17: {
            Object object;
            block16: {
                DataComponentType dataComponentType;
                boolean bl;
                ItemStack itemStack = (ItemStack)objectArray[0];
                l = (Long)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2107400558111297786L, (long)l);
                
                bl = itemStack.isEmpty();
                if (callSite != null) return bl;
            
                {
                    if (bl) return false;
                    object = itemStack;
                    if (l <= 0L) break block16;
                    dataComponentType = DataComponents.GLIDER;
                }
                if (object.has(dataComponentType)) {
                    return false;
                }
                object = itemStack.get(DataComponents.EQUIPPABLE);
            }
            Equippable equippable2 = (Equippable)object;
            
            equippable = equippable2;
            if (l <= 0L) break block17;
            if (equippable == null) return false;
        
            equippable = equippable2;
        }
        
        if (equippable.slot() != EquipmentSlot.CHEST) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block19: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = ElytraMace.bb ^ var2_2) ^ 7348561670300L;
            var6_4 = ZkmStringPool.a("r", (long)587956877722191340L, (long)var2_2);
            
            v0 = this.ah;
            if (var6_4 != null) return v0;
        
            {
                if (v0 < 0) break block19;
                ** if (this.ah > 8) goto lbl32
            }
lbl-1000:
            // 1 sources

            {
                v7 = ClientHelper10.a(ElytraMace.l.player.getInventory().getItem(this.ah));
                if (v7) {
                    return this.ah;
                }
            }
        }
        v8 = new Object[4];
        v8[3] = 8;
        v8[2] = 0;
        v8[1] = var4_3;
        v8[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, a(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
        v0 = ClientComponent118.e(v8);
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int b(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x6E2C028DE5C6L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        AttackRange attackRange = ElytraMace.l.player.getAttackRangeWith((ItemStack)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4759663060732582541L, (long)l));
        double d = attackRange.effectiveMaxRange((Entity)ElytraMace.l.player) + attackRange.hitboxMargin();
        double d2 = d * d;
        double d3 = ElytraMace.l.player.getEyeHeight(ElytraMace.l.player.getPose());
        Vec3 vec3 = ElytraMace.l.player.position();
        Vec3 vec32 = ElytraMace.l.player.getDeltaMovement();
        CallSite callSite = ZkmStringPool.a("r", (long)4886680585552809492L, (long)l);
        Vec3 vec33 = this.O.getDeltaMovement();
        AABB aABB = this.O.getBoundingBox();
        int n2 = 1;
        while (n2 <= 0) {
            CallSite callSite2;
            block9: {
                block10: {
                    block11: {
                        vec3 = vec3.add(vec32);
                        vec32 = new Vec3(vec32.x * 0.91, (vec32.y - 0.08) * 0.98, vec32.z * 0.91);
                        Vec3 vec34 = new Vec3(vec3.x, vec3.y + d3, vec3.z);
                        
                        callSite2 = callSite;
                        if (l <= 0L) break block9;
                        if (callSite2 != null) break block10;
                    
                        {
                            double d4 = aABB.move(vec33.scale((double)n2)).distanceToSqr(vec34) - d2;
                            n = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                            if (callSite != null) return n;
                            if (n > 0) break block11;
                            return n2;
                        }
                    }
                    ++n2;
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) continue;
        }
        n = 3214;
        if (l <= 0L) return n;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private ItemStack a(Object[] objectArray) {
        ItemStack itemStack;
        Object object;
        long l;
        block7: {
            long l2;
            block8: {
                l = (Long)objectArray[0];
                l2 = (l = bb ^ l) ^ 0x23AFB9F9D861L;
                CallSite callSite = ZkmStringPool.a("r", (long)5308489026349712495L, (long)l);
                
                object = ElytraMace.l.player.getMainHandItem().getItem() instanceof MaceItem;
                if (callSite != null) break block7;
            
                if (object == 0) break block8;
                return ElytraMace.l.player.getMainHandItem();
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5315550428564928822L, (long)l);
        }
        int n = object;
        
        itemStack = n == -1 ? ItemStack.EMPTY : ElytraMace.l.player.getInventory().getItem(n);
    
        return itemStack;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        Object object;
        block5: {
            long l;
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                l = l3 ^ 0xF7D8B8C57D1L;
                long l4 = l3 ^ 0x1498CE5C5E6FL;
                long l5 = l3 ^ 0x669D145106C3L;
                CallSite callSite = ZkmStringPool.a("r", (long)9112954241648456627L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)9190570226756828955L, (long)l2);
                if (callSite != null) break block5;
            
                {
                    if (object == false) break block6;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = 8;
                objectArray3[2] = 0;
                objectArray3[1] = l5;
                objectArray3[0] = itemStack -> itemStack.getItem() instanceof MaceItem;
                return ClientComponent118.e(objectArray3);
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l;
            objectArray4[1] = (SilentAltMode)this.z.a();
            objectArray4[0] = itemStack -> itemStack.getItem() instanceof MaceItem;
            object = ClientComponent118.b(objectArray4);
        }
        return (int)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int d(Object[] objectArray) {
        Object object;
        block5: {
            long l;
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                long l4 = l3 ^ 0x69BA93F352F2L;
                long l5 = l3 ^ 0x3837615957FL;
                l = l3 ^ 0x72612EEB948BL;
                CallSite callSite = ZkmStringPool.a("r", (long)8280653773516799790L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8292828748285227910L, (long)l2);
                if (callSite != null) break block5;
            
                {
                    if (object == false) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                return (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8139861828107486300L, (long)l2);
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = ClientHelper10::a;
            object = ClientComponent118.d(objectArray4);
        }
        return (int)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        EquipRiseMode equipRiseMode;
        EquipRiseMode equipRiseMode2;
        long l;
        block13: {
            CallSite callSite;
            block12: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                callSite = ZkmStringPool.a("r", (long)3956116966120831778L, (long)l);
                
                equipRiseMode2 = this.N;
                equipRiseMode = EquipRiseMode.Rise;
                if (callSite != null) break block12;
            
                {
                    if (equipRiseMode2 == equipRiseMode) return true;
                }
                equipRiseMode2 = this.N;
                equipRiseMode = EquipRiseMode.Acquire;
            }
            
            if (l <= 0L || callSite != null) break block13;
        
            {
                if (equipRiseMode2 == equipRiseMode) return true;
            }
            equipRiseMode2 = this.N;
            equipRiseMode = EquipRiseMode.Dive;
        }
        
        if (equipRiseMode2 != equipRiseMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void J(Object[] var1_1) {
        block31: {
            block34: {
                block33: {
                    block32: {
                        block30: {
                            block29: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                var4_3 = v0 ^ 116425827307564L;
                                var6_4 = v0 ^ 77501715979843L;
                                var8_5 = v0 ^ 62138853900549L;
                                var10_6 = v0 ^ 37682987456105L;
                                var12_7 = v0 ^ 130274441607238L;
                                var14_8 = v0 ^ 29437007940161L;
                                v1 = ZkmStringPool.a("r", (long)-7467296409950841446L, (long)var2_2);
                                v2 = new Object[1];
                                v2[0] = var14_8;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-7390905311691979243L, (long)var2_2);
                                var16_9 = v1;
                                
                                v3 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7301513071959821514L, (long)var2_2);
                                if (var16_9 != null) break block29;
                            
                                {
                                    if (v3 /* !! */  == false) return;
                                }
                                v6 = new Object[1];
                                v6[0] = var4_3;
                                v3 /* !! */  = (CallSite)ClientComponent80.a(v6);
                            }
                            
                            if (var2_2 < 0L || var16_9 != null) break block30;
                            if (v3 /* !! */  == false) {
                                return;
                            }
                        
                            
                            if (var2_2 <= 0L) return;
                            v8 = new Object[1];
                            v8[0] = var8_5;
                            v3 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-7443643857551093631L, (long)var2_2);
                        
                        }
                        
                        if (v3 /* !! */  == false) break block31;
                    
                        {
                            v13 = ElytraMace.l.player;
                            v14 = var16_9;
                            if (var2_2 <= 0L) ** GOTO lbl70
                            if (v14 != null) break block32;
                            if (v13.isFallFlying()) break block31;
                        }
                        v13 = ElytraMace.l.player;
                    }
                    
                    if (var2_2 <= 0L) break block33;
                    v14 = var16_9;
lbl70:
                    // 2 sources

                    if (v14 != null) break block33;
                
                    {
                        if (v13.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) break block31;
                    }
                    v13 = ElytraMace.l.player;
                }
                
                v17 = v13.isInWater();
                if (var16_9 != null) break block34;
            
                {
                    if (v17) break block31;
                }
                v17 = ElytraMace.l.player.onClimbable();
            }
            if (!v17) {
                v20 = new Object[1];
                v20[0] = var12_7;
                v21 = new Object[2];
                v21[1] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-7376311187730605774L, (long)var2_2);
                v21[0] = var10_6;
                this.aa.a(v21);
                return;
            }
        }
        v22 = new Object[1];
        v22[0] = var6_4;
        this.aa.c(v22);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block22: {
            block20: {
                block21: {
                    block18: {
                        block19: {
                            block16: {
                                block17: {
                                    var2_2 = (Long)var1_1[0];
                                    var4_3 = (Boolean)var1_1[1];
                                    v0 = var2_2 = ElytraMace.bb ^ var2_2;
                                    var5_4 = v0 ^ 101384687511776L;
                                    var7_5 = v0 ^ 15352478929686L;
                                    var9_6 = v0 ^ 10234131608753L;
                                    var11_7 = ZkmStringPool.a("r", (long)9145051611030909741L, (long)var2_2);
                                    
                                    v1 = this;
                                    if (var11_7 != null) break block16;
                                
                                    {
                                        v4 = new Object[3];
                                        v4[2] = var4_3;
                                        v4[1] = this.O;
                                        v4[0] = var5_4;
                                        if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)9135031217153351192L, (long)var2_2) == false) break block17;
                                        return true;
                                    }
                                }
                                v1 = this;
                            }
                            v5 = new Object[2];
                            v5[1] = var4_3;
                            v5[0] = var9_6;
                            var12_8 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v5, (long)9052629404022621314L, (long)var2_2);
                            
                            v6 = var12_8;
                            v7 = var11_7;
                            if (var2_2 > 0L) {
                                if (v7 != null) break block18;
                            }
                            ** GOTO lbl58
                        
                            {
                                if (v6 != null) break block19;
                            }
                            v10 = new Object[2];
                            v10[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>";
                            v10[0] = var7_5;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)8996613627960948769L, (long)var2_2);
                            return false;
                        }
                        v6 = this.O;
                    }
                    
                    v7 = var11_7;
lbl58:
                    // 2 sources

                    if (v7 != null) break block20;
                
                    {
                        if (v6 != null) break block21;
                    }
                    v13 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>";
                    break block22;
                }
                v6 = this.O;
            }
            v13 = v6.getScoreboardName();
        }
        ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>" + v13 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.g>" + var12_8.getScoreboardName()), (long)9001758065426545713L, (long)var2_2);
        this.O = var12_8;
        return true;
    }

    /*
     * Exception decompiling
     */
    private LivingEntity a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK], 10[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    private boolean h(Object[] var1_1) {
        block52: {
            block51: {
                block50: {
                    block48: {
                        block49: {
                            block46: {
                                block47: {
                                    block44: {
                                        block45: {
                                            block43: {
                                                block42: {
                                                    var4_2 = (Long)var1_1[0];
                                                    var2_3 = (LivingEntity)var1_1[1];
                                                    var3_4 = (Boolean)var1_1[2];
                                                    v0 = var4_2 = ElytraMace.bb ^ var4_2;
                                                    var6_5 = v0 ^ 107442110895972L;
                                                    var8_6 = v0 ^ 55173236303936L;
                                                    var10_7 = v0 ^ 99833764829978L;
                                                    var12_8 = ZkmStringPool.a("r", (long)8769912943456777328L, (long)var4_2);
                                                    
                                                    v1 = var2_3;
                                                    if (var12_8 != null) break block42;
                                                    if (v1 == null) return false;
                                                
                                                    v1 = var2_3;
                                                }
                                                
                                                v3 = var12_8;
                                                if (var4_2 > 0L) {
                                                    if (v3 != null) break block43;
                                                }
                                                ** GOTO lbl39
                                            
                                                {
                                                    if (v1 == ElytraMace.l.player) return false;
                                                }
                                                v1 = var2_3;
                                            }
                                            
                                            v6 = new Object[2];
                                            v3 = v6;
                                            v6[1] = var8_6;
lbl39:
                                            // 2 sources

                                            v3[0] = v1;
                                            v7 = ZkmStringPool.a("r", (Object)v3, (long)8691607223771933892L, (long)var4_2);
                                            v8 = var12_8;
                                            if (var4_2 >= 0L) {
                                                if (v8 != null) break block44;
                                            }
                                            ** GOTO lbl62
                                        
                                            {
                                                if (v7 != false) break block45;
                                                return false;
                                            }
                                        }
                                        v11 = new Object[2];
                                        v11[1] = var2_3;
                                        v11[0] = var6_5;
                                        v7 = (reference)this.L.b(v11);
                                    }
                                    
                                    v8 = var12_8;
lbl62:
                                    // 2 sources

                                    if (var4_2 > 0L) {
                                        if (v8 != null) break block46;
                                    }
                                    ** GOTO lbl79
                                
                                    {
                                        if (v7 != false) break block47;
                                        return false;
                                    }
                                }
                                cfr_temp_0 = ZkmStringPool.a("r", (Object)new Object[]{var2_3}, (long)8827058509054969578L, (long)var4_2) - (double)this.D.a(new Object[0]).intValue();
                                v7 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                            }
                            
                            v8 = var12_8;
lbl79:
                            // 2 sources

                            if (var4_2 >= 0L) {
                                if (v8 != null) break block48;
                            }
                            ** GOTO lbl95
                        
                            {
                                if (v7 <= 0) break block49;
                                return false;
                            }
                        }
                        v7 = (reference)var3_4;
                    }
                    
                    v8 = var12_8;
lbl95:
                    // 2 sources

                    if (var4_2 > 0L) {
                        if (v8 != null) break block50;
                    }
                    ** GOTO lbl110
                
                    {
                        if (v7 == false) break block51;
                    }
                    cfr_temp_1 = var2_3.getY() - (ElytraMace.l.player.getY() - 3.0);
                    v7 = (reference)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
                }
                
                v8 = var12_8;
lbl110:
                // 2 sources

                if (v8 != null) return (boolean)v7;
                if (v7 <= 0) break block51;
            
                v7 = (reference)false;
                return (boolean)v7;
            }
            
            if (this.N == EquipRiseMode.Attack) break block52;
        
            {
                v22 = var2_3.isInWater();
                if (var12_8 != null) return v22;
                if (!v22) break block52;
                return false;
            }
        }
        v23 = new Object[2];
        v23[1] = var2_3;
        v23[0] = var10_7;
        v22 = ClientComponent151.a(v23);
        return v22;
    }

    private static double c(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return Math.hypot(entity.getX() - ElytraMace.l.player.getX(), entity.getZ() - ElytraMace.l.player.getZ());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean i(Object[] var0) {
        block18: {
            block17: {
                block16: {
                    var1_1 = (LivingEntity)var0[0];
                    var2_2 = (Long)var0[1];
                    var2_2 = ElytraMace.bb ^ var2_2;
                    var4_3 = ZkmStringPool.a("r", (long)4488349296595448717L, (long)var2_2);
                    
                    v0 = var1_1;
                    if (var4_3 != null) break block16;
                    if (v0 == null) return (boolean)0;
                
                    v0 = var1_1;
                }
                
                v2 = v0.isRemoved();
                v3 = var4_3;
                if (var2_2 >= 0L) {
                    if (v3 != null) break block17;
                }
                ** GOTO lbl32
            
                {
                    if (v2 != 0) return (boolean)0;
                }
                v2 = var1_1.isDeadOrDying();
            }
            
            v3 = var4_3;
lbl32:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v3 != null) break block18;
            }
            ** GOTO lbl47
        
            {
                if (v2 != 0) return (boolean)0;
            }
            cfr_temp_0 = var1_1.getHealth() + var1_1.getAbsorptionAmount() - 0.0f;
            v2 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
        }
        
        v3 = var4_3;
lbl47:
        // 2 sources

        if (v3 != null) return (boolean)v2;
        if (v2 <= 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * Exception decompiling
     */
    private int e(Object[] var1_1) {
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
    private void K(Object[] objectArray) {
        boolean bl;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l2 = (l = bb ^ l) ^ 0x5230D5FA7FA4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3548578362342718716L, (long)l);
            
            bl = AntiCheat.x.M.a();
            if (callSite != null) break block7;
        
            {
                if (!bl) return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent119.a(objectArray2);
        }
        
        if (bl) return;
        ElytraMace.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    private static String a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.a>", d);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String e(Object[] objectArray) {
        ItemStack itemStack;
        ItemStack itemStack2;
        block8: {
            block9: {
                CallSite callSite;
                long l;
                block7: {
                    itemStack2 = (ItemStack)objectArray[0];
                    l = (Long)objectArray[1];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)-7273905519303158071L, (long)l);
                    
                    itemStack = itemStack2;
                    if (callSite != null) break block7;
                    if (itemStack == null) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.e>";
                
                    itemStack = itemStack2;
                }
                
                if (callSite != null) break block8;
            
                if (!itemStack.isEmpty()) break block9;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.e>";
            }
            itemStack = itemStack2;
        }
        String string = itemStack.getItem().toString() + "x" + itemStack2.getCount();
        if (!itemStack2.isDamageableItem()) return string;
        return string + "(" + itemStack2.getDamageValue() + "/" + itemStack2.getMaxDamage() + ")";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void L(Object[] objectArray) {
        ItemStack itemStack;
        int n;
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x18DCAA47A624L;
        CallSite callSite = ZkmStringPool.a("r", (long)-3272741206011224240L, (long)l);
        
        if (!M) {
            return;
        }
    
        StringBuilder stringBuilder = new StringBuilder("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + string + "]");
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray2, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.HEAD);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray3, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l2;
        objectArray4[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.LEGS);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray4, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l2;
        objectArray5[0] = ElytraMace.l.player.getItemBySlot(EquipmentSlot.FEET);
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray5, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = ElytraMace.l.player.getOffhandItem();
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray6, (long)-3263017385657812824L, (long)l)));
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l2;
        objectArray7[0] = ElytraMace.l.player.containerMenu.getCarried();
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray7, (long)-3263017385657812824L, (long)l)));
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(ElytraMace.l.player.getInventory().getSelectedSlot());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(ElytraMace.l.player.getInventory().getContainerSize());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(ElytraMace.l.player.containerMenu.getClass().getSimpleName());
        stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(ElytraMace.l.player.containerMenu.getStateId());
        for (n = 0; n < ElytraMace.l.player.getInventory().getContainerSize(); ++n) {
            block16: {
                itemStack = ElytraMace.l.player.getInventory().getItem(n);
                
                if (!itemStack.isEmpty()) break block16;
            
                if (l > 0L) continue;
            }
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l2;
            objectArray8[0] = itemStack;
            stringBuilder.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append(n).append("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>").append((String)((Object)ZkmStringPool.a("r", (Object)objectArray8, (long)-3263017385657812824L, (long)l)));
        }
        ZkmStringPool.a("r", (Object)stringBuilder.toString(), (long)-3417678449614581684L, (long)l);
        if (l >= 0L) {
            n = 0;
        }
        while (true) {
            block18: {
                boolean bl;
                int n2;
                CallSite callSite2;
                int n3;
                block17: {
                    if (n >= ElytraMace.l.player.getInventory().getContainerSize()) {
                        return;
                    }
                    itemStack = ElytraMace.l.player.getInventory().getItem(n);
                    
                    if (l <= 0L || itemStack.getItem() == Items.ELYTRA) break block17;
                    break block18;
                
                }
                
                n3 = n;
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l2;
                objectArray9[0] = itemStack;
                callSite2 = ZkmStringPool.a("r", (Object)objectArray9, (long)-3263017385657812824L, (long)l);
                n2 = itemStack.getDamageValue();
            
                {
                    bl = n2 < itemStack.getMaxDamage() - 0;
                }
                boolean bl2 = itemStack.nextDamageWillBreak();
                boolean bl3 = bl;
                CallSite callSite3 = callSite2;
                int n4 = n3;
                ZkmStringPool.a("r", (Object)("<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + n4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + (String)((Object)callSite3) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + bl3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lM.L>" + bl2), (long)-3417678449614581684L, (long)l);
            }
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        block35: {
            block33: {
                block32: {
                    v0 = var2_2 = ElytraMace.bb ^ 23059229649799L;
                    var4_3 = v0 ^ 94726078072866L;
                    var6_4 = v0 ^ 19056531977440L;
                    var8_5 = ZkmStringPool.a("r", (long)-4588909917880136300L, (long)var2_2);
                    
                    v1 = ElytraMace.M;
                
                    {
                        if (v1 == false) return;
                    }
                    v4 = new Object[1];
                    v4[0] = var4_3;
                    if (!ClientComponent80.a(v4)) {
                        return;
                    }
                    var13_6 = var1_1.c;
                    
                    if (!(var13_6 instanceof ClientboundContainerSetSlotPacket)) break block32;
                
                    var9_7 = (ClientboundContainerSetSlotPacket)var13_6;
                    v6 = new Object[2];
                    v6[1] = var6_4;
                    v6[0] = ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-4420315847769555205L, (long)var2_2);
                    var16_8 = String.valueOf((Object)this.N);
                    var17_9 = ZkmStringPool.a("r", (Object)v6, (long)-4579202658721125780L, (long)var2_2);
                    var18_10 = ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-4495095583376419160L, (long)var2_2);
                    var19_11 = ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-4383086214361814124L, (long)var2_2);
                    var20_12 = ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-4473890835156141008L, (long)var2_2);
                    ZkmStringPool.a("r", (Object)("RECV SetSlot container=" + (int)var20_12 + " stateId=" + (int)var19_11 + " slot=" + (int)var18_10 + " item=" + (String)var17_9 + " phase=" + var16_8), (long)-4443366152963292536L, (long)var2_2);
                    return;
                }
                var13_6 = var1_1.c;
                
                if (!(var13_6 instanceof ClientboundContainerSetContentPacket)) break block33;
            
                var10_13 = (ClientboundContainerSetContentPacket)var13_6;
                v8 = new Object[2];
                v8[1] = var6_4;
                v8[0] = ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4450067410616099878L, (long)var2_2);
                var21_14 = String.valueOf((Object)this.N);
                var22_15 = ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4393026641804478464L, (long)var2_2).size();
                var23_16 = ZkmStringPool.a("r", (Object)v8, (long)-4579202658721125780L, (long)var2_2);
                var24_17 = ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4440218456793160829L, (long)var2_2);
                var25_18 = ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4052742014990336816L, (long)var2_2);
                var13_6 = new StringBuilder("RECV SetContent container=" + (int)var25_18 + " stateId=" + (int)var24_17 + " carried=" + (String)var23_16 + " items=" + var22_15 + " phase=" + var21_14);
                var14_19 = 0;
                while (true) {
                    block34: {
                        if (var14_19 >= ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4393026641804478464L, (long)var2_2).size()) {
                            ZkmStringPool.a("r", (Object)var13_6.toString(), (long)-4443366152963292536L, (long)var2_2);
                            return;
                        }
                        var15_21 = (ItemStack)ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-4393026641804478464L, (long)var2_2).get(var14_19);
                        
                        
                        v9 = var15_21.getItem();
                    
                    
                        {
                            if (v9 == Items.ELYTRA) ** GOTO lbl78
                        }
                        v13 = var15_21.getItem();
                        
                        if (!(v13 instanceof MaceItem)) break block34;
lbl78:
                        // 2 sources

                        v14 = new Object[2];
                        v14[1] = var6_4;
                        v14[0] = var15_21;
                        var13_6.append(" [").append(var14_19).append("]=").append((String)ZkmStringPool.a("r", (Object)v14, (long)-4579202658721125780L, (long)var2_2));
                    
                    }
                    ++var14_19;
                }
            }
            var13_6 = var1_1.c;
            
            if (!(var13_6 instanceof ClientboundSetEquipmentPacket)) break block35;
        
            var11_23 = (ClientboundSetEquipmentPacket)var13_6;
            
            if (ZkmStringPool.a("\u00fd", (Object)var11_23, (long)-4492096530539252634L, (long)var2_2) != ElytraMace.l.player.getId()) break block35;
        
            var13_6 = new StringBuilder("RECV SetEquipment self phase=" + String.valueOf((Object)this.N));
            var14_20 = ZkmStringPool.a("\u00fd", (Object)var11_23, (long)-4515843127379166258L, (long)var2_2).iterator();
            while (true) {
                if (!var14_20.hasNext()) {
                    ZkmStringPool.a("r", (Object)var13_6.toString(), (long)-4443366152963292536L, (long)var2_2);
                    return;
                }
                var15_22 = (Pair)var14_20.next();
                
                v18 = new Object[2];
                v18[1] = var6_4;
                v18[0] = (ItemStack)var15_22.getSecond();
                var13_6.append(" ").append(var15_22.getFirst()).append("=").append((String)ZkmStringPool.a("r", (Object)v18, (long)-4579202658721125780L, (long)var2_2));
            
            }
        }
        var13_6 = var1_1.c;
        
        v20 = var13_6 instanceof ClientboundSetHeldSlotPacket;
    
        if (v20 == false) return;
        var12_24 = (ClientboundSetHeldSlotPacket)var13_6;
        ZkmStringPool.a("r", (Object)("RECV SetHeldSlot slot=" + (int)ZkmStringPool.a("\u00fd", (Object)var12_24, (long)-4610645441325979376L, (long)var2_2) + " phase=" + String.valueOf((Object)this.N)), (long)-4443366152963292536L, (long)var2_2);
    }

    private static /* synthetic */ boolean lambda$ghostGearMissing$0(ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0xCD804A0ED2FL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    private static /* synthetic */ boolean lambda$onHandleInput$0(ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x3341D047B42BL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    static {
        bb = 33615761371069L;
        fb = new HashMap(13);
        x = new ElytraMace();
        M = false;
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

