/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.component.DataComponentType
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.component.BlocksAttacks
 *  net.minecraft.world.item.component.BlocksAttacks$DamageReduction
 *  net.minecraft.world.item.enchantment.EnchantmentEffectComponents
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.equipment.Equippable
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AcquireLaunchMode;
import dev.boze.client.enums.CrosshairElevatorMode;
import dev.boze.client.enums.EquipTakeoffMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode2;
import dev.boze.client.enums.WindPearlMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent10;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent115;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent44;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.ModeComponent1;
import dev.boze.client.gui.components.PacketComponent1;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.misc.AutoArmor;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.EntityHelper7;
import dev.boze.client.utils.access.ClientAccessor16;
import dev.boze.client.utils.data.ClientData39;
import dev.boze.client.utils.data.ClientData40;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoMace
extends Module
implements ClientAccessor16 {
    public static final AutoMace x;
    public static boolean y;
    private final ModeOption z;
    private final RangeSliderOption A;
    private final ModeOption B;
    private final SliderOption C;
    private final ToggleOption D;
    private final SliderOption E;
    private final ToggleOption F;
    private final SliderOption G;
    private final ToggleOption H;
    private final SliderOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final SliderOption L;
    private final ToggleOption M;
    private final TargetComponent1 N;
    private final ClientComponent10 O;
    private final ModeComponent1 P;
    private final ClientComponent44 Q;
    private final PacketComponent1 R;
    private AcquireLaunchMode S;
    private LivingEntity T;
    private Vec3 U;
    private boolean V;
    private int W;
    private int X;
    private int Y;
    private String Z;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private EquipTakeoffMode2 ae;
    private boolean af;
    private int ag;
    private int ah;
    private final ClientComponent115 ai;
    private int aj;
    private int ak;
    private static final long bb;
    private static final Map fb;

    private AutoMace() {
        long l;
        long l2 = l = bb ^ 0x78A6F45787A4L;
        long l3 = l2 ^ 0x2813666A3850L;
        long l4 = l2 ^ 0x164C3DE6CF24L;
        super("AutoMace", "Gets above a target with a wind charge or a pearl and smashes them with a mace", HudGraphMode.Legit, l4);
        this.z = new ModeOption("Rotate", MouseMode2.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n");
        this.A = new RangeSliderOption("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed\nA faster aim allows closer catches\n");
        this.B = new ModeOption("Mode", WindPearlMode.Wind, "How to get above the target\n - Wind: charge yourself up from your own feet\n - Pearl: catch a pearl above the target and land on them\n");
        this.C = new SliderOption("Radius", 2.5, 0.5, 6.0, 0.1, "How close the target has to be horizontally before the charge goes out\nThe launch is vertical, so this is what decides whether you come down on them\n", () -> {
            boolean bl;
            long l = bb ^ 0x2B23FF3710DCL;
            
            bl = this.B.a() == WindPearlMode.Wind;
        
            return bl;
        });
        this.D = new ToggleOption("Jump", false, "Jump before throwing wind charge", () -> {
            boolean bl;
            long l = bb ^ 0x4833E65DC27FL;
            
            bl = this.B.a() == WindPearlMode.Wind;
        
            return bl;
        });
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        this.E = new SliderOption("GoalHeight", 12.0, 1.0, (double)ZkmStringPool.a("r", (Object)objectArray, (long)586901586039201049L, (long)l), 0.5, "Height above the target to aim the catch for\nThe closest catch to it is taken\n", () -> {
            boolean bl;
            long l = bb ^ 0x43161B33A8F3L;
            
            bl = this.B.a() == WindPearlMode.Pearl;
        
            return bl;
        });
        this.F = new ToggleOption("Extrapolate", false, "Extrapolate the pearl arc from the throw, on our own clock\nOff flies the arc the server's own pearl entity reports instead\nWorth toggling if catches keep missing, especially on high ping\nThe server's version arrives delayed due to ping\n", () -> {
            boolean bl;
            long l = bb ^ 0x43B0480D468AL;
            
            bl = this.B.a() == WindPearlMode.Pearl;
        
            return bl;
        });
        this.G = new SliderOption("MinFall", 2.0, 1.6, 20.0, 0.1, "Fall distance to wait for before the smash\nThe smash itself needs 1.5, a higher fall yields greater damage\n");
        this.H = new ToggleOption("Elytra", false, "Glide down to the target after the catch instead of falling at where they were\nHotbar only: the elytra and a chestplate both have to be in the hotbar, since both\nswaps are a hotbar key and a right click\n", () -> {
            boolean bl;
            long l = bb ^ 0x7AAAC954C4F1L;
            
            bl = this.B.a() == WindPearlMode.Pearl;
        
            return bl;
        });
        this.I = new SliderOption("SwapHeight", 10.0, 1.5, 24.0, 0.5, "Height above the target to end the glide at\nThe drop from here is what affects smash damage, a glide can't smash at all\n", () -> {
            AutoMace autoMace;
            CallSite callSite;
            long l;
            block7: {
                l = bb ^ 0x718A45AF6C10L;
                callSite = ZkmStringPool.a("r", (long)-2041578310715807099L, (long)l);
                
                autoMace = this;
                if (callSite == null) break block7;
            
                {
                    if (autoMace.B.a() != WindPearlMode.Pearl) return false;
                }
                autoMace = this;
            }
            
            boolean bl = autoMace.H.a();
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.J = new ToggleOption("Axe", false, "Break a blocking shield with an axe before the smash\nOnly swings when they are actually blocking and the shield is turned far enough toward\nus to stop the hit, so a lowered or turned-away shield is smashed straight through\nHotbar only: the axe is taken with a hotbar key, the same way the mace is\nThe hit costs the attack cooldown, which is the weapon damage and the critical, never\nthe smash bonus\n");
        this.K = new ToggleOption("OnlyOnce", false, "Disable after one smash");
        this.L = new SliderOption("TargetRange", 24.0, 2.0, 64.0, 1.0, "How far away a target may be");
        this.M = new ToggleOption("Prediction", true, "Aim at where the target is going instead of where it stands\nWind: the charge waits until they are predicted to be inside Radius when you land\nPearl: the catch is planned over where they are predicted to be\n");
        this.N = new TargetComponent1();
        this.O = new ClientComponent10(this.A::a, this.z::a);
        this.P = new ModeComponent1(this);
        this.Q = new ClientComponent44();
        this.R = new PacketComponent1(this::a);
        this.S = AcquireLaunchMode.Acquire;
        this.ab = -1;
        this.ac = -1;
        this.ad = -1;
        this.ae = EquipTakeoffMode2.None;
        this.ag = -1;
        this.ah = -1;
        this.ai = new ClientComponent115();
    }

    @Override
    public Module a(Object[] objectArray) {
        return this;
    }

    @Override
    public ClientComponent10 a(Object[] objectArray) {
        return this.O;
    }

    @Override
    public CrosshairElevatorMode a(Object[] objectArray) {
        return CrosshairElevatorMode.Target;
    }

    @Override
    public Vec3 b(Object[] objectArray) {
        return this.U;
    }

    @Override
    public double a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.E.a(new Object[0]);
    }

    @Override
    public boolean g(Object[] objectArray) {
        return this.F.a();
    }

    @Override
    public double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x552898FB73AEL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.A.b(objectArray2);
    }

    @Override
    public boolean i(Object[] objectArray) {
        return y;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void e(Object[] objectArray) {
        AutoMace autoMace;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                l = l3 ^ 0x6D2971CD4052L;
                long l4 = l3 ^ 0x6F62312ABAC6L;
                long l5 = l3 ^ 0x592FC078C71AL;
                CallSite callSite = ZkmStringPool.a("r", (long)2092431791203128358L, (long)l2);
                
                autoMace = this;
                if (callSite == null) break block5;
            
                {
                    if (autoMace.ae != EquipTakeoffMode2.Equip) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l5;
                objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.e>";
                objectArray3[0] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2295431346171235099L, (long)l2);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2047938650980324825L, (long)l2);
                return;
            }
            autoMace = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray4, (long)2242446014925105304L, (long)l2);
    }

    @Override
    public void f(Object[] objectArray) {
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x6FD9CB5A7A3AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent8;
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5362929487179469614L, (long)l);
    }

    @Override
    public boolean j(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        
        bl = this.ae == EquipTakeoffMode2.Equip;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean k(Object[] objectArray) {
        EquipTakeoffMode2 equipTakeoffMode2;
        EquipTakeoffMode2 equipTakeoffMode22;
        long l;
        block7: {
            l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)6501216336195343127L, (long)l);
            
            equipTakeoffMode22 = this.ae;
            equipTakeoffMode2 = EquipTakeoffMode2.Equip;
            if (l <= 0L || callSite == null) break block7;
        
            {
                if (equipTakeoffMode22 == equipTakeoffMode2) return true;
            }
            equipTakeoffMode22 = this.ae;
            equipTakeoffMode2 = EquipTakeoffMode2.Takeoff;
        }
        
        if (equipTakeoffMode22 != equipTakeoffMode2) return false;
        return true;
    
    }

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x60194D1F9ECDL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4023653297779066810L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void g(Object[] objectArray) {
        long l;
        long l2;
        block32: {
            AutoMace autoMace;
            block30: {
                block31: {
                    LivingEntity livingEntity;
                    Object[] objectArray2;
                    double d;
                    Object[] objectArray3;
                    String string;
                    Locale locale;
                    AcquireLaunchMode acquireLaunchMode;
                    AutoMace autoMace2;
                    long l3;
                    block28: {
                        block29: {
                            long l4;
                            block27: {
                                l2 = (Long)objectArray[0];
                                boolean bl = (Boolean)objectArray[1];
                                long l5 = l2;
                                long l6 = l5 ^ 0x5E455362135L;
                                long l7 = l5 ^ 0x2A6F26F93691L;
                                l4 = l5 ^ 0x6EFE3B16A844L;
                                l = l5 ^ 0x4D6757E3F483L;
                                l3 = l5 ^ 0x18BCE2376272L;
                                CallSite callSite = ZkmStringPool.a("r", (long)2785105907641003913L, (long)l2);
                                
                                if (callSite == null) return;
                            
                                {
                                    if (bl) break block27;
                                }
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.g>", (Object)new Object[0], (long)2704576364791783208L, (long)l2);
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l7;
                                objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.g>";
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)2667578034150068207L, (long)l2);
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l6;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)2703611042407003711L, (long)l2);
                                return;
                            }
                            
                            autoMace2 = this;
                            if (l2 < 0L) break block28;
                        
                            {
                                if (autoMace2.ae == EquipTakeoffMode2.Glide) break block29;
                                if (l2 < 0L) return;
                                autoMace = this;
                            }
                            if (l2 <= 0L) break block30;
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l4;
                            if (ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray6, (long)2780675892054303570L, (long)l2) == false) break block31;
                            if (l2 <= 0L) break block32;
                            if (!AutoMace.l.player.isFallFlying()) break block31;
                        }
                        this.ae = EquipTakeoffMode2.Glide;
                        this.aj = 0;
                        autoMace2 = this;
                    }
                    
                    acquireLaunchMode = AcquireLaunchMode.Glide;
                    locale = Locale.ROOT;
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.g>";
                    Object[] objectArray7 = new Object[2];
                    Object[] objectArray8 = objectArray7;
                    objectArray3 = objectArray7;
                    int n = 0;
                    d = this.T == null ? Double.NaN : AutoMace.l.player.getY() - this.T.getY();
                
                    
                    objectArray8[n] = d;
                    Object[] objectArray9 = objectArray3;
                    objectArray2 = objectArray3;
                    int n = 1;
                    livingEntity = this.T;
                
                    {
                        objectArray9[n] = livingEntity == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.g>" : ZkmStringPool.a("\u00fd", (Object)this.T.getName(), (long)2662403195487330757L, (long)l2);
                    }
                    Object[] objectArray10 = new Object[3];
                    objectArray10[2] = l3;
                    objectArray10[1] = String.format(locale, string, objectArray2);
                    objectArray10[0] = acquireLaunchMode;
                    ZkmStringPool.a("\u00fd", (Object)autoMace2, (Object)objectArray10, (long)2808037837375434860L, (long)l2);
                    return;
                }
                autoMace = this;
            }
            ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.g>", (Object)new Object[0], (long)2704576364791783208L, (long)l2);
        }
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)2768381647292648863L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block5: {
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            long l8;
            block6: {
                l8 = (Long)objectArray[0];
                long l9 = l8;
                long l10 = l9 ^ 0x6DC56EF633CEL;
                long l11 = l9 ^ 0x3D997572FDFCL;
                l7 = l9 ^ 0x22BAE6365EEFL;
                l6 = l9 ^ 0x614DDF1D7E60L;
                l5 = l9 ^ 0x5F37FF2E054FL;
                l4 = l9 ^ 0x1679745388B9L;
                l3 = l9 ^ 0x29EE86EC77A4L;
                l2 = l9 ^ 0x7FE24E113C3DL;
                l = l9 ^ 0x6C805310E78BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-495252505350279153L, (long)l8);
                
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l8);
                return;
            }
            this.S = AcquireLaunchMode.Acquire;
            this.T = null;
            this.U = null;
            this.V = false;
            this.W = 0;
            this.X = 0;
            this.Y = 0;
            this.Z = null;
            this.aa = 0;
            this.ab = -1;
            this.ac = -1;
            this.ad = -1;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-454200541326428974L, (long)l8);
            this.ai.d(new Object[0]);
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray5, (long)-398143507027997079L, (long)l8);
            Object[] objectArray6 = new Object[15];
            objectArray6[0] = this.B.a();
            objectArray6[1] = this.D.a();
            objectArray6[2] = this.L.a(new Object[0]);
            objectArray6[3] = this.M.a();
            objectArray6[4] = this.C.a(new Object[0]);
            objectArray6[5] = this.E.a(new Object[0]);
            objectArray6[6] = this.G.a(new Object[0]);
            objectArray6[7] = this.z.a();
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l5;
            objectArray6[8] = this.A.b(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l6;
            objectArray6[9] = this.A.c(objectArray8);
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l3;
            objectArray6[10] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-485992922020696981L, (long)l8);
            objectArray6[11] = AutoMace.l.player.onGround();
            objectArray6[12] = this.H.a();
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l7;
            objectArray6[13] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-292083627036397774L, (long)l8);
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l;
            objectArray6[14] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-453195653338170375L, (long)l8);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)"enabled: mode %s, Jump %s, TargetRange %.0f, Prediction %s, Radius %.1f, GoalHeight %.1f, MinFall %.1f, Rotate %s, AimSpeed %.1f-%.1f, mace slot %d, on ground %s, elytra %s (slot %d, chestplate slot %d)", (Object)objectArray6, (long)-428201819946811218L, (long)l8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l2;
        long l3;
        block11: {
            AutoMace autoMace;
            block9: {
                block10: {
                    long l4 = l3 = bb ^ 0x6DACBE7A88CCL;
                    long l5 = l4 ^ 0x2B721F998E3FL;
                    long l6 = l4 ^ 0x658709418F24L;
                    long l7 = l4 ^ 0x3120C3964667L;
                    l2 = l4 ^ 0x65DB81FF0AB3L;
                    l = l4 ^ 0x558FB3E129B7L;
                    long l8 = l4 ^ 0x3AEB0519C26BL;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l8;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)568612484852370052L, (long)l3);
                    CallSite callSite = ZkmStringPool.a("r", (long)537836494257229401L, (long)l3);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)325559895250019566L, (long)l3);
                    CallSite callSite2 = callSite;
                    
                    autoMace = this;
                    if (callSite2 == null) break block9;
                
                    {
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        if (ZkmStringPool.a("\u00fd", (Object)autoMace.P, (Object)objectArray3, (long)424955796566397292L, (long)l3) == false) break block10;
                    }
                    Object[] objectArray4 = new Object[2];
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l6;
                    objectArray4[0] = ZkmStringPool.a("\u00fd", (Object)this.P, (Object)objectArray5, (long)326649922569064313L, (long)l3);
                    objectArray4[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)557306491223454586L, (long)l3);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"disabled while the catch run was in %s on its tick %d", (Object)objectArray4, (long)313279174891405048L, (long)l3);
                    break block11;
                }
                autoMace = this;
            }
            ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)"disabled in phase %s", (Object)new Object[]{this.S}, (long)313279174891405048L, (long)l3);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this.P, (Object)objectArray, (long)425967437894537992L, (long)l3);
        this.O.b(new Object[0]);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l2;
        objectArray6[0] = this;
        ClientComponent124.a(objectArray6);
        this.S = AcquireLaunchMode.Acquire;
        this.T = null;
        this.U = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean v(Object[] var1_1) {
        block40: {
            block39: {
                block38: {
                    block37: {
                        block36: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = AutoMace.bb ^ var2_2;
                            var4_3 = v0 ^ 113678243721703L;
                            var6_4 = v0 ^ 48587081593119L;
                            var8_5 = ZkmStringPool.a("r", (long)-4639965842410817868L, (long)var2_2);
                            
                            v1 = this;
                            if (var8_5 == null) break block36;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)new Object[0], (long)-4615396375557466513L, (long)var2_2) == false) return false;
                            }
                            v1 = this;
                        }
                        
                        if (var2_2 < 0L || var8_5 == null) break block37;
                    
                        {
                            if (v1.S != AcquireLaunchMode.Strike) return false;
                        }
                        v1 = this;
                    }
                    
                    v6 = new Object[2];
                    v6[1] = var4_3;
                    v6[0] = this.T;
                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v6, (long)-5000218163863022935L, (long)var2_2);
                    v8 = var8_5;
                    if (var2_2 >= 0L) {
                        if (v8 == null) break block38;
                    }
                    ** GOTO lbl52
                
                    {
                        if (v7 /* !! */  == false) return false;
                    }
                    v7 /* !! */  = AutoMace.l.player.onGround();
                }
                
                v8 = var8_5;
lbl52:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v8 == null) break block39;
                }
                ** GOTO lbl67
            
                {
                    if (v7 /* !! */  != false) return false;
                }
                cfr_temp_0 = AutoMace.l.player.getY() - this.T.getY();
                v7 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            }
            
            v8 = var8_5;
lbl67:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v8 == null) break block40;
            }
            ** GOTO lbl84
        
            {
                if (v7 /* !! */  <= 0) return false;
            }
            v15 = new Object[1];
            v15[0] = var6_4;
            v7 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-4613254071547368752L, (long)var2_2);
        }
        
        v8 = var8_5;
lbl84:
        // 2 sources

        if (v8 == null) return (boolean)v7 /* !! */ ;
    
        {
            if (v7 /* !! */  != -1) return (boolean)1;
            v7 /* !! */  = AutoMace.l.player.getMainHandItem().getItem() instanceof MaceItem;
            if (var8_5 == null) return (boolean)v7 /* !! */ ;
        }
        if (v7 /* !! */  == 0) return false;
        return (boolean)1;
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(SingletonHolder5 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block6: {
            ModeComponent1 modeComponent1;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0xD6B178DD80AL;
                long l4 = l3 ^ 0x4BB5B66EDEF9L;
                long l5 = l3 ^ 0x1358CF4985FEL;
                l = l3 ^ 0x55B306CBF65BL;
                CallSite callSite = ZkmStringPool.a("r", (long)6318734679650786975L, (long)l2);
                Object[] objectArray = new Object[2];
                objectArray[1] = l5;
                objectArray[0] = moduleState10.c;
                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)6215408329626886202L, (long)l2);
                CallSite callSite2 = callSite;
                
                modeComponent1 = this.P;
                if (callSite2 == null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray2, (long)6134993184849265066L, (long)l2) == false) break block6;
                }
                modeComponent1 = this.P;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState10;
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray, (long)6120155646509800438L, (long)l2);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [17[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private void x(Object[] var1_1) {
        block34: {
            block37: {
                block35: {
                    block36: {
                        block33: {
                            block31: {
                                block32: {
                                    var2_2 = (Long)var1_1[0];
                                    var2_2 = AutoMace.bb ^ var2_2;
                                    var4_3 = ZkmStringPool.a("r", (long)-248635902809442909L, (long)var2_2);
                                    
                                    v0 = this.ab;
                                    if (var4_3 == null) break block31;
                                
                                    {
                                        if (v0 < 0) break block32;
                                        v0 = AutoMace.l.player.tickCount;
                                        v7 = var4_3;
                                        if (var2_2 <= 0L) ** GOTO lbl41
                                        if (v7 == null) break block31;
                                    }
                                    if (v0 > this.ab) {
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.x>", (Object)new Object[]{(int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-72885791517302893L, (long)var2_2), AutoMace.l.player.isUsingItem(), AutoMace.l.player.isHandsBusy(), AutoMace.l.gui.screen() == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.x>" : AutoMace.l.gui.screen().getClass().getSimpleName(), ((KeyBindingAccessor)AutoMace.l.options.keyAttack).getClickCount()}, (long)-26300075550571262L, (long)var2_2);
                                        this.ab = -1;
                                        this.ac = -1;
                                    }
                                }
                                v0 = this.ad;
                            }
                            
                            if (var2_2 < 0L) break block33;
                            v7 = var4_3;
lbl41:
                            // 2 sources

                            if (v7 == null) break block33;
                        
                            {
                                if (v0 < 0) break block34;
                            }
                            v0 = AutoMace.l.player.tickCount;
                        }
                        
                        if (v0 <= this.ad) break block34;
                    
                        {
                            v13 = this;
                            v14 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.x>";
                            v15 = new Object[4];
                            v15[0] = AutoMace.l.player.isUsingItem();
                            v15[1] = ((MinecraftClientAccessor)AutoMace.l).getItemUseCooldown();
                            v16 = v15;
                            v17 = v15;
                            v18 = 2;
                            v19 = AutoMace.l.gui.screen();
                            if (var4_3 == null) break block35;
                            if (v19 != null) break block36;
                        }
                        v20 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.x>";
                        break block37;
                    }
                    v19 = AutoMace.l.gui.screen();
                }
                v20 = v19.getClass().getSimpleName();
            }
            v16[v18] = v20;
            v17[3] = ((KeyBindingAccessor)AutoMace.l.options.keyUse).getClickCount();
            ZkmStringPool.a("\u00fd", (Object)v13, (Object)v14, (Object)v17, (long)-26300075550571262L, (long)var2_2);
            this.ad = -1;
        }
    }

    private int c(Object[] objectArray) {
        return ((MinecraftClientAccessor)l).getMissTime();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper5 entityHelper5) {
        block6: {
            ModeComponent1 modeComponent1;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x7EE56DB97B81L;
                l = l3 ^ 0x132F06C70E81L;
                long l4 = l3 ^ 0x383BCC5A7D72L;
                CallSite callSite = ZkmStringPool.a("r", (long)-847850763807720172L, (long)l2);
                
                modeComponent1 = this.P;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray, (long)-673098742939344351L, (long)l2) == false) break block6;
                }
                modeComponent1 = this.P;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = entityHelper5;
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray, (long)-841839464377730455L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper7 entityHelper7) {
        block6: {
            ModeComponent1 modeComponent1;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x706EAEFF87ECL;
                long l4 = l3 ^ 0x36B00F1C811FL;
                l = l3 ^ 0xA0BE5C56E9EL;
                CallSite callSite = ZkmStringPool.a("r", (long)600908063506203001L, (long)l2);
                
                modeComponent1 = this.P;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray, (long)776205497967599180L, (long)l2) == false) break block6;
                }
                modeComponent1 = this.P;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityHelper7;
            ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray, (long)756669752062547804L, (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block32: {
            v0 = var2_2 = AutoMace.bb ^ 49868987378921L;
            v1 = v0 ^ 11027432947990L;
            var4_3 = (int)(v1 >>> 32);
            var5_4 = (int)(v1 << 32 >>> 48);
            var6_5 = (int)(v1 << 48 >>> 48);
            var7_6 = v0 ^ 28246724634483L;
            var9_7 = v0 ^ 40747779030536L;
            var11_8 = v0 ^ 118221770598938L;
            var13_9 = v0 ^ 114605242411453L;
            var15_10 = v0 ^ 18430251501971L;
            var17_11 = v0 ^ 35546678273275L;
            var19_12 = v0 ^ 140133501321405L;
            var21_13 = v0 ^ 18734199699776L;
            var23_14 = v0 ^ 115992590401016L;
            var25_15 = ZkmStringPool.a("r", (long)-6677844810276263300L, (long)var2_2);
            
            v2 = new Object[1];
            v2[0] = var13_9;
            if (!ClientComponent80.a(v2)) {
                return;
            }
        
            v4 = new Object[1];
            v4[0] = var17_11;
            ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v4, (long)-6858650757911629924L, (long)var2_2);
            v5 = new Object[1];
            v5[0] = var11_8;
            
            
            if (ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v5, (long)-6791146779830586039L, (long)var2_2) == false) break block32;
        
            v7 = new Object[1];
            v7[0] = var15_10;
            ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v7, (long)-6463741733155325257L, (long)var2_2);
            return;
        
        }
        
        v9 = this.S.ordinal();
    
        switch (v9) {
            case 1: {
                v11 = new Object[4];
                v11[3] = (int)((char)var6_5);
                v11[2] = var5_4;
                v11[1] = var4_3;
                v11[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onHandleInput$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                v12 = new Object[3];
                v12[2] = var21_13;
                v12[1] = "charge";
                v12[0] = ClientComponent118.c(v11);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-6759351651165787261L, (long)var2_2);
                return;
            }
            case 3: {
                
                v13 = this;
                ** GOTO lbl75
            
                v18 = new Object[1];
                v18[0] = var23_14;
                v19 = new Object[3];
                v19[2] = var21_13;
                v19[1] = "chestplate";
                v19[0] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-6645367968174464630L, (long)var2_2);
                ZkmStringPool.a("\u00fd", (Object)v16, (Object)v19, (long)-6759351651165787261L, (long)var2_2);
                return;
            }
            case 4: {
                
                v20 = this;
                ** GOTO lbl103
            
                v29 = new Object[1];
                v29[0] = var9_7;
                ZkmStringPool.a("\u00fd", (Object)v27, (Object)v29, (long)-6826176227952273726L, (long)var2_2);
                return;
            }
        }
    }

    @EventHandler(priority=1000)
    public void a(BooleanState2 booleanState2) {
        long l = bb ^ 0xCEEE258A5C0L;
        long l2 = l ^ 0x486AE2AE586AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = booleanState2;
        objectArray[0] = l2;
        this.O.c(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(ModuleState4 moduleState4) {
        long l = bb ^ 0x74C6F9516D73L;
        long l2 = l ^ 0x2ADCD6CA9B93L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = moduleState4;
        this.O.d(objectArray);
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=1000)
    public void d(ClientComponent8 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [40[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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
    private void y(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        Locale locale;
        AcquireLaunchMode acquireLaunchMode;
        AutoMace autoMace;
        long l;
        long l2;
        block56: {
            block55: {
                double d;
                block54: {
                    long l3;
                    long l4;
                    long l5;
                    int n;
                    int n2;
                    int n3;
                    long l6;
                    block53: {
                        boolean bl;
                        long l7;
                        block49: {
                            Object object;
                            Object[] objectArray3;
                            String string3;
                            AutoMace autoMace2;
                            block52: {
                                int n4;
                                Object[] objectArray4;
                                Object object2;
                                Object[] objectArray5;
                                CallSite callSite;
                                long l8;
                                block51: {
                                    int n5;
                                    Object[] objectArray6;
                                    block50: {
                                        long l9;
                                        long l10;
                                        block48: {
                                            block46: {
                                                block47: {
                                                    long l11;
                                                    block44: {
                                                        block45: {
                                                            l2 = (Long)objectArray[0];
                                                            long l12 = l2 = bb ^ l2;
                                                            l6 = l12 ^ 0x52EE136DA738L;
                                                            long l13 = l12 ^ 0x5665EA05EBAFL;
                                                            n3 = (int)(l13 >>> 32);
                                                            n2 = (int)(l13 << 32 >>> 48);
                                                            n = (int)(l13 << 48 >>> 48);
                                                            l5 = l12 ^ 0x7111BD8E0E79L;
                                                            l10 = l12 ^ 0x12DB996A2D6EL;
                                                            l4 = l12 ^ 0x32E6FE02DE70L;
                                                            long l14 = l12 ^ 0x794E54FE042FL;
                                                            l7 = l12 ^ 0x3C53792E4288L;
                                                            long l15 = l12 ^ 0x14A745A74531L;
                                                            l3 = l12 ^ 0x96210783A7DL;
                                                            l11 = l12 ^ 0x707218E5876EL;
                                                            l = l12 ^ 0x6C490A8F4D3EL;
                                                            l9 = l12 ^ 0x267ED018CCF7L;
                                                            l8 = l12 ^ 0x1C9AA4F9FD8L;
                                                            this.O.b(new Object[0]);
                                                            Object[] objectArray7 = new Object[2];
                                                            objectArray7[1] = l14;
                                                            objectArray7[0] = this;
                                                            ClientComponent124.a(objectArray7);
                                                            Object[] objectArray8 = new Object[3];
                                                            objectArray8[2] = this::a;
                                                            objectArray8[1] = (double)this.L.a(new Object[0]);
                                                            objectArray8[0] = l15;
                                                            this.T = this.N.b(objectArray8);
                                                            callSite = ZkmStringPool.a("r", (long)714625267325239493L, (long)l2);
                                                            
                                                            autoMace2 = this;
                                                            if (callSite == null) break block44;
                                                        
                                                            {
                                                                if (autoMace2.T != null) break block45;
                                                            }
                                                            Object[] objectArray9 = new Object[3];
                                                            objectArray9[2] = l4;
                                                            objectArray9[1] = () -> {
                                                                long l = bb ^ 0x4DB665FA87B0L;
                                                                long l2 = l ^ 0x4E213168122L;
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l2;
                                                                return "no target in range: " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)824703287088374824L, (long)l));
                                                            };
                                                            objectArray9[0] = "no target in range";
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)927769327743353459L, (long)l2);
                                                            return;
                                                        }
                                                        autoMace2 = this;
                                                    }
                                                    
                                                    if (callSite == null) break block46;
                                                
                                                    {
                                                        Object[] objectArray10 = new Object[1];
                                                        objectArray10[0] = l11;
                                                        if (ZkmStringPool.a("\u00fd", (Object)autoMace2, (Object)objectArray10, (long)687697930187168929L, (long)l2) != -1) break block47;
                                                    }
                                                    Object[] objectArray11 = new Object[2];
                                                    objectArray11[1] = l3;
                                                    objectArray11[0] = "Mace must be in the hotbar";
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)793560425906794203L, (long)l2);
                                                    Object[] objectArray12 = new Object[1];
                                                    objectArray12[0] = l5;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)777243802665884019L, (long)l2);
                                                    return;
                                                }
                                                autoMace2 = this;
                                            }
                                            
                                            if (callSite == null) break block48;
                                        
                                            {
                                                if (autoMace2.B.a() != WindPearlMode.Pearl) break block49;
                                            }
                                            Object[] objectArray13 = new Object[2];
                                            objectArray13[1] = l6;
                                            objectArray13[0] = this.T;
                                            this.U = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)677982639101103827L, (long)l2);
                                            autoMace2 = this;
                                        }
                                        
                                        if (callSite == null) break block50;
                                    
                                        {
                                            Object[] objectArray14 = new Object[1];
                                            objectArray14[0] = l10;
                                            if (ZkmStringPool.a("\u00fd", (Object)autoMace2.P, (Object)objectArray14, (long)725620345699671294L, (long)l2) == false) return;
                                        }
                                        Object[] objectArray15 = new Object[1];
                                        objectArray15[0] = l9;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)682298225528095768L, (long)l2);
                                        Object[] objectArray16 = new Object[3];
                                        objectArray16[2] = l;
                                        objectArray16[1] = "catch run started";
                                        objectArray16[0] = AcquireLaunchMode.Catch;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)699275638420692768L, (long)l2);
                                        autoMace2 = this;
                                    }
                                    
                                    string3 = "catch run started over %s at %.1f blocks (Extrapolate %s): target %s, moving %.3f b/t, anchor %s (%.2fb ahead of them), we are %.2fb away horizontally and %s";
                                    Object[] objectArray17 = new Object[9];
                                    objectArray6 = objectArray17;
                                    objectArray5 = objectArray17;
                                    n5 = 0;
                                    object2 = ZkmStringPool.a("\u00fd", (Object)this.T.getName(), (long)846313256583368329L, (long)l2);
                                    if (callSite == null) break block51;
                                
                                    {
                                        objectArray6[n5] = object2;
                                        objectArray5[1] = this.E.a(new Object[0]);
                                        objectArray6 = objectArray5;
                                        objectArray5 = objectArray5;
                                        n5 = 2;
                                        object2 = this.F.a() != false ? "on" : "off";
                                    }
                                }
                                
                                objectArray6[n5] = object2;
                                Object[] objectArray18 = new Object[2];
                                objectArray18[1] = this.T.position();
                                objectArray18[0] = l8;
                                objectArray5[3] = ZkmStringPool.a("r", (Object)objectArray18, (long)842892585147739174L, (long)l2);
                                objectArray5[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)657564483112363444L, (long)l2);
                                objectArray4 = objectArray5;
                                objectArray3 = objectArray5;
                                n4 = 5;
                                Object[] objectArray19 = new Object[2];
                                objectArray19[1] = this.U;
                                objectArray19[0] = l8;
                                object = ZkmStringPool.a("r", (Object)objectArray19, (long)842892585147739174L, (long)l2);
                                if (callSite == null) break block52;
                            
                                {
                                    objectArray4[n4] = object;
                                    objectArray3[6] = this.U.distanceTo(this.T.position());
                                    objectArray3[7] = this.T.position().subtract(AutoMace.l.player.position()).horizontalDistance();
                                    objectArray4 = objectArray3;
                                    objectArray3 = objectArray3;
                                    n4 = 8;
                                    object = AutoMace.l.player.onGround() ? "on the ground" : "airborne";
                                }
                            }
                            objectArray4[n4] = object;
                            ZkmStringPool.a("\u00fd", (Object)autoMace2, (Object)string3, (Object)objectArray3, (long)775992607324827748L, (long)l2);
                            return;
                        }
                        
                        bl = AutoMace.l.player.onGround();
                    
                        {
                            if (bl) break block53;
                        }
                        Object[] objectArray20 = new Object[2];
                        objectArray20[1] = "wind waiting: not standing on anything";
                        objectArray20[0] = l7;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray20, (long)596149160633397213L, (long)l2);
                        return;
                    }
                    Object[] objectArray21 = new Object[4];
                    objectArray21[3] = (int)((char)n);
                    objectArray21[2] = n2;
                    objectArray21[1] = n3;
                    objectArray21[0] = itemStack -> {
                        boolean bl;
                        long l = bb ^ 0x6AE06DA5CA31L;
                        
                        bl = itemStack.getItem() == Items.WIND_CHARGE;
                    
                        return bl;
                    };
                    
                    if (ClientComponent118.c(objectArray21) == -1) {
                        Object[] objectArray22 = new Object[2];
                        objectArray22[1] = l3;
                        objectArray22[0] = "Wind charges must be in the hotbar";
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray22, (long)793560425906794203L, (long)l2);
                        Object[] objectArray23 = new Object[1];
                        objectArray23[0] = l5;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray23, (long)777243802665884019L, (long)l2);
                        return;
                    }
                
                    Object[] objectArray24 = new Object[2];
                    objectArray24[1] = l6;
                    objectArray24[0] = this.T;
                    CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray24, (long)677982639101103827L, (long)l2);
                    d = callSite.subtract(AutoMace.l.player.position()).horizontalDistance();
                    
                    
                    if (!(d > this.C.a(new Object[0]))) break block54;
                
                    CallSite callSite2 = callSite;
                    double d2 = d;
                    AutoMace autoMace3 = this;
                    Object[] objectArray25 = new Object[3];
                    objectArray25[2] = l4;
                    objectArray25[1] = () -> autoMace3.lambda$tickAcquire$2(d2, (Vec3)callSite2);
                    objectArray25[0] = "wind waiting: target is outside Radius";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray25, (long)927769327743353459L, (long)l2);
                    return;
                
                }
                
                autoMace = this;
                acquireLaunchMode = AcquireLaunchMode.Launch;
                locale = Locale.ROOT;
                string2 = "target %.2f blocks away%s (lead %d ticks asked, %d used)";
                Object[] objectArray26 = new Object[4];
                objectArray26[0] = d;
                Object[] objectArray27 = objectArray26;
                objectArray2 = objectArray26;
                int n = 1;
                if (!this.M.a().booleanValue()) break block55;
                string = " when we land";
                break block56;
            
            }
            string = "";
        }
        objectArray27[n] = string;
        objectArray2[2] = 20;
        objectArray2[3] = Math.min(20, 20);
        Object[] objectArray28 = new Object[3];
        objectArray28[2] = l;
        objectArray28[1] = String.format(locale, string2, objectArray2);
        objectArray28[0] = acquireLaunchMode;
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray28, (long)699275638420692768L, (long)l2);
        this.X = 0;
        this.Y = 0;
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
            block27: {
                block26: {
                    block24: {
                        block25: {
                            block22: {
                                block23: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2 = AutoMace.bb ^ var2_2;
                                    var4_3 = v0 ^ 98994436311037L;
                                    var6_4 = v0 ^ 64902138480171L;
                                    var8_5 = ZkmStringPool.a("r", (long)-6255549351495786496L, (long)var2_2);
                                    
                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)this.T, (long)-6245339699446092615L, (long)var2_2);
                                    if (var8_5 == null) break block22;
                                
                                    {
                                        if (v1 /* !! */  != false) break block23;
                                    }
                                    v4 = new Object[2];
                                    v4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>";
                                    v4[0] = var6_4;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6163366266359035407L, (long)var2_2);
                                    return;
                                }
                                v1 /* !! */  = (CallSite)AutoMace.l.player.onGround();
                            }
                            
                            if (v1 /* !! */  == false) {
                                v5 = new Object[2];
                                v5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>";
                                v5[0] = var6_4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-6163366266359035407L, (long)var2_2);
                                return;
                            }
                        
                            v7 = new Object[2];
                            v7[1] = var4_3;
                            v7[0] = this.T;
                            var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-6220133571808760298L, (long)var2_2).subtract(AutoMace.l.player.position()).horizontalDistance();
                            
                            cfr_temp_0 = var9_6 - this.C.a(new Object[0]);
                            v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var2_2 < 0L || var8_5 == null) break block24;
                        
                            {
                                if (v8 <= 0) break block25;
                            }
                            v11 = new Object[2];
                            v11[1] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>", new Object[]{var9_6});
                            v11[0] = var6_4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-6163366266359035407L, (long)var2_2);
                            return;
                        }
                        
                        v12 = this;
                        v13 = var8_5;
                        if (var2_2 >= 0L) {
                            if (v13 == null) break block26;
                            v14 = v12.X + 1;
                            v8 = v14;
                            v12.X = v14;
                        }
                        ** GOTO lbl91
                    
                    }
                    
                    if (v8 > false) {
                        v16 = new Object[2];
                        v16[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>";
                        v16[0] = var6_4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-6163366266359035407L, (long)var2_2);
                        return;
                    }
                
                    this.O.a(new Object[]{new ClientComponent11(AutoMace.l.player.getYRot(), 90.0f)});
                    v12 = this;
                }
                
                v13 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>";
lbl91:
                // 2 sources

                v18 = new Object[]{};
                v18[0] = this.X;
                v19 = v18;
                v20 = v18;
                v21 = 1;
                v22 = 0;
                if (var2_2 > 0L) {
                    v19[v21] = v22;
                    v20[2] = var9_6;
                    v20[3] = this.C.a(new Object[0]);
                    v20[4] = Float.valueOf(AutoMace.l.player.getXRot());
                    v20[5] = Float.valueOf(89.5f);
                    v19 = v20;
                    v20 = v20;
                    v21 = 0;
                    if (GhostRotations.x.O != null) break block27;
                    v22 = 6173;
                }
                v23 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>";
                break block28;
            
            }
            v23 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.z>", new Object[]{Float.valueOf(GhostRotations.x.O.b(new Object[0]))});
        }
        v19[v21] = v23;
        v20[0] = AutoMace.l.player.getMainHandItem().getItem();
        v20[0] = AutoMace.l.player.getInventory().getSelectedSlot();
        v20[0] = AutoMace.l.player.getCooldowns().isOnCooldown(AutoMace.l.player.getMainHandItem());
        ZkmStringPool.a("\u00fd", (Object)v12, (Object)v13, (Object)v20, (long)-6196414546266599263L, (long)var2_2);
    }

    private void A(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x7795A2EA759L;
        long l4 = l2 ^ 0x53821847EB8DL;
        long l5 = l2 ^ 0x46854636A29CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)-1893015260612966960L, (long)l);
        this.O.b(new Object[0]);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = this;
        ClientComponent124.a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l5;
        objectArray4[1] = "launch dropped: " + string;
        objectArray4[0] = AcquireLaunchMode.Acquire;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1867171195714031486L, (long)l);
        this.X = 0;
        this.Y = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] var1_1) {
        block27: {
            block30: {
                block31: {
                    block28: {
                        block29: {
                            block25: {
                                block26: {
                                    block23: {
                                        block24: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = AutoMace.bb ^ var2_2;
                                            var4_3 = v0 ^ 80491084446583L;
                                            var6_4 = v0 ^ 123079307363560L;
                                            var8_5 = v0 ^ 14127379502998L;
                                            var10_6 = v0 ^ 125180576518319L;
                                            var12_7 = ZkmStringPool.a("r", (long)-5401036473736414172L, (long)var2_2);
                                            
                                            v1 = this;
                                            v2 = this.T;
                                            if (var12_7 == null) break block23;
                                        
                                            {
                                                v5 = new Object[2];
                                                v5[1] = var4_3;
                                                v5[0] = v2;
                                                if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v5, (long)-5761363665461307335L, (long)var2_2) != false) break block24;
                                            }
                                            v6 = new Object[2];
                                            v6[1] = var8_5;
                                            v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.B>";
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-5210078306596722381L, (long)var2_2);
                                            return;
                                        }
                                        v1 = this;
                                        v2 = this.T;
                                    }
                                    v7 = new Object[2];
                                    v7[1] = var10_6;
                                    v7[0] = v2;
                                    var13_8 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v7, (long)-5285798265951177016L, (long)var2_2);
                                    
                                    this.O.a(new Object[]{var13_8});
                                    v8 = new Object[2];
                                    v8[1] = var6_4;
                                    v8[0] = var13_8;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-5390956885004995830L, (long)var2_2);
                                    v9 = AutoMace.l.player.onGround();
                                    v10 = var12_7;
                                    if (var2_2 > 0L) {
                                        if (v10 == null) break block25;
                                    }
                                    ** GOTO lbl70
                                
                                    {
                                        if (v9 != 0) break block26;
                                        this.V = true;
                                        if (var12_7 != null) break block27;
                                    }
                                }
                                v9 = this.V;
                            }
                            
                            if (var2_2 < 0L) break block28;
                            v10 = var12_7;
lbl70:
                            // 2 sources

                            if (v10 == null) break block28;
                        
                            {
                                if (v9 == 0) break block29;
                            }
                            v16 = new Object[2];
                            v16[1] = var8_5;
                            v16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.B>";
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-5210078306596722381L, (long)var2_2);
                            return;
                        }
                        
                        v17 = this;
                        v18 = var12_7;
                        if (var2_2 <= 0L) break block30;
                        if (v18 == null) break block31;
                        v9 = v17.W = v17.W + 1;
                    
                    }
                    
                    if (v9 <= 0) break block27;
                    v17 = this;
                
                }
                v18 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.B>";
            }
            v21 = new Object[2];
            v21[1] = var8_5;
            v21[0] = v18;
            ZkmStringPool.a("\u00fd", (Object)v17, (Object)v21, (long)-5210078306596722381L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void C(Object[] objectArray) {
        AutoMace autoMace;
        long l;
        long l2;
        long l3;
        ClientComponent11 clientComponent11;
        block22: {
            block21: {
                int n;
                CallSite callSite;
                block20: {
                    clientComponent11 = (ClientComponent11)objectArray[0];
                    l3 = (Long)objectArray[1];
                    long l4 = l3 = bb ^ l3;
                    l2 = l4 ^ 0x2F58EB36EEC5L;
                    l = l4 ^ 0x27D990B1DB41L;
                    callSite = ZkmStringPool.a("r", (long)4084728768553070976L, (long)l3);
                    
                    n = y;
                    if (callSite == null) break block20;
                    if (n == 0) {
                        return;
                    }
                
                    
                    n = this.ag;
                
                }
                
                if (n < 0) break block21;
            
                {
                    autoMace = this;
                    if (callSite == null) break block22;
                }
                if (autoMace.ah < 0 && !AutoMace.l.player.isFallFlying()) {
                    this.ah = AutoMace.l.player.tickCount;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: the client saw the glide flag drop %dt after the chestplate click (the smash did not wait for it)", (Object)new Object[]{this.ah - this.ag}, (long)4287961081624707361L, (long)l3);
                }
            }
            autoMace = this;
        }
        Vec3 vec3 = autoMace.T.getBoundingBox().getCenter().subtract(AutoMace.l.player.getEyePosition());
        Object[] objectArray2 = new Object[21];
        objectArray2[0] = this.W;
        objectArray2[1] = AutoMace.l.player.fallDistance;
        objectArray2[2] = this.G.a(new Object[0]);
        objectArray2[3] = AutoMace.l.player.getY() - this.T.getY();
        objectArray2[4] = vec3.horizontalDistance();
        objectArray2[5] = vec3.length();
        objectArray2[6] = AutoMace.l.player.entityInteractionRange();
        objectArray2[7] = Float.valueOf(clientComponent11.a(new Object[0]));
        objectArray2[8] = Float.valueOf(clientComponent11.b(new Object[0]));
        objectArray2[9] = Float.valueOf(AutoMace.l.player.getYRot());
        objectArray2[10] = Float.valueOf(AutoMace.l.player.getXRot());
        objectArray2[11] = this.O.c(new Object[]{clientComponent11});
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = AutoMace.l.hitResult;
        objectArray2[12] = ClientComponent94.b(objectArray3);
        objectArray2[13] = AutoMace.l.player.getMainHandItem().getItem();
        objectArray2[14] = Float.valueOf(AutoMace.l.player.getAttackStrengthScale(0.5f));
        objectArray2[15] = AutoMace.l.player.isSprinting();
        objectArray2[16] = AutoMace.l.player.isFallFlying();
        objectArray2[17] = AutoMace.l.player.isUsingItem();
        objectArray2[18] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4241963245742513072L, (long)l3);
        objectArray2[19] = this.T.isBlocking();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        objectArray2[20] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4070087312314852643L, (long)l3);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"strike t=%d: fall %.2f (need %.2f), dy %.2f, horizontal %.2f, eye to centre %.2f (entity reach %.2f), aim %.2f/%.2f body %.2f/%.2f (%.2f deg off), crosshair %s, hand %s, strength %.2f, sprinting %s, gliding %s, using item %s, missTime %d, target blocking %s, axe owed %s", (Object)objectArray2, (long)4287961081624707361L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] objectArray) {
        AutoMace autoMace;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x2495FDB9C8D0L;
                CallSite callSite = ZkmStringPool.a("r", (long)5499428097803601278L, (long)l2);
                
                autoMace = this;
                if (callSite == null) break block5;
            
                {
                    if (autoMace.ae == EquipTakeoffMode2.None) break block6;
                }
                ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: reset from %s for a new attempt", (Object)new Object[]{this.ae}, (long)5728541864206710239L, (long)l2);
            }
            this.ae = EquipTakeoffMode2.None;
            this.aj = 0;
            this.ak = 0;
            this.ag = -1;
            this.ah = -1;
            autoMace = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        autoMace.ai.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] var1_1) {
        block79: {
            block77: {
                block78: {
                    block80: {
                        block75: {
                            block76: {
                                block70: {
                                    block73: {
                                        block74: {
                                            block71: {
                                                block72: {
                                                    block68: {
                                                        block69: {
                                                            block67: {
                                                                block66: {
                                                                    block65: {
                                                                        var2_2 = (Long)var1_1[0];
                                                                        v0 = var2_2 = AutoMace.bb ^ var2_2;
                                                                        var4_3 = v0 ^ 101716966395930L;
                                                                        var6_4 = v0 ^ 76395051085553L;
                                                                        var8_5 = v0 ^ 60745662757545L;
                                                                        var10_6 = v0 ^ 133065712124877L;
                                                                        var12_7 = ZkmStringPool.a("r", (long)-2493138226560543671L, (long)var2_2);
                                                                        
                                                                        v1 = this;
                                                                        if (var12_7 == null) break block65;
                                                                    
                                                                        {
                                                                            if (!v1.H.a().booleanValue()) ** GOTO lbl35
                                                                        }
                                                                        v1 = this;
                                                                    }
                                                                    
                                                                    if (var2_2 <= 0L || var12_7 == null) break block66;
                                                                
                                                                    {
                                                                        if (v1.B.a() != WindPearlMode.Pearl) ** GOTO lbl35
                                                                    }
                                                                    v1 = this;
                                                                }
                                                                
                                                                if (v1.ae == EquipTakeoffMode2.None) break block67;
lbl35:
                                                                // 3 sources

                                                                return;
                                                            
                                                            }
                                                            var13_8 = AutoMace.l.player.getItemBySlot(EquipmentSlot.CHEST);
                                                            
                                                            v7 = var13_8.getItem() == Items.ELYTRA;
                                                        
                                                            var14_9 = v7;
                                                            v9 = new Object[2];
                                                            v9[1] = var4_3;
                                                            v9[0] = var13_8;
                                                            var15_10 = ZkmStringPool.a("r", (Object)v9, (long)-2476413622504115402L, (long)var2_2);
                                                            v10 = new Object[1];
                                                            v10[0] = var8_5;
                                                            var16_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-2327135083957744780L, (long)var2_2);
                                                            v11 = new Object[1];
                                                            v11[0] = var10_6;
                                                            var17_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-2453343105029054529L, (long)var2_2);
                                                            var18_13 = EnchantmentHelper.has((ItemStack)var13_8, (DataComponentType)EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE);
                                                            
                                                            v12 /* !! */  = var14_9;
                                                            v13 = var12_7;
                                                            if (var2_2 >= 0L) {
                                                                if (v13 == null) break block68;
                                                            }
                                                            ** GOTO lbl98
                                                        
                                                            {
                                                                if (v12 /* !! */  == false) ** GOTO lbl91
                                                                if (var2_2 <= 0L) ** GOTO lbl88
                                                                if (var17_12 != -1) break block69;
                                                            }
                                                            v17 = new Object[2];
                                                            v17[1] = var6_4;
                                                            v17[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-2337641874566497705L, (long)var2_2);
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>", (Object)new Object[0], (long)-2429501563598461720L, (long)var2_2);
                                                            this.ae = EquipTakeoffMode2.Done;
                                                            return;
                                                        }
                                                        
                                                        this.ae = EquipTakeoffMode2.Takeoff;
lbl88:
                                                        // 2 sources

                                                        if (var2_2 >= 0L) {
                                                            if (var12_7 != null) break block70;
                                                        }
                                                        ** GOTO lbl173
lbl91:
                                                        // 2 sources

                                                        v12 /* !! */  = var16_11;
                                                    
                                                    }
                                                    
                                                    v13 = var12_7;
lbl98:
                                                    // 2 sources

                                                    if (var2_2 >= 0L) {
                                                        if (v13 == null) break block71;
                                                    }
                                                    ** GOTO lbl121
                                                
                                                    {
                                                        if (v12 /* !! */  != -1) break block72;
                                                    }
                                                    v21 = new Object[2];
                                                    v21[1] = var6_4;
                                                    v21[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-2337641874566497705L, (long)var2_2);
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>", (Object)new Object[0], (long)-2429501563598461720L, (long)var2_2);
                                                    this.ae = EquipTakeoffMode2.Done;
                                                    return;
                                                }
                                                v12 /* !! */  = (int)var15_10;
                                            }
                                            
                                            v13 = var12_7;
lbl121:
                                            // 2 sources

                                            if (v13 == null) break block73;
                                        
                                            {
                                                if (v12 /* !! */  != false) break block74;
                                                v12 /* !! */  = (int)var17_12;
                                                ** if (var2_2 <= 0L || var12_7 == null) goto lbl-1000
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                if (v12 /* !! */  == -1) {
                                                    v28 = new Object[2];
                                                    v28[1] = var6_4;
                                                    v28[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-2337641874566497705L, (long)var2_2);
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>", (Object)new Object[]{var13_8.isEmpty() != false ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>" : var13_8.getItem().toString()}, (long)-2429501563598461720L, (long)var2_2);
                                                    this.ae = EquipTakeoffMode2.Done;
                                                    return;
                                                } else {
                                                    ** GOTO lbl153
                                                }
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                break block73;
                                            }
                                        }
                                        v12 /* !! */  = (int)var18_13;
                                    }
                                    
                                    if (v12 /* !! */  != 0) {
                                        v29 = new Object[2];
                                        v29[1] = var6_4;
                                        v29[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-2337641874566497705L, (long)var2_2);
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>", (Object)new Object[]{var13_8.getItem()}, (long)-2429501563598461720L, (long)var2_2);
                                        this.ae = EquipTakeoffMode2.Done;
                                        return;
                                    }
                                
                                    this.ae = EquipTakeoffMode2.Equip;
                                }
                                
                                this.ak = 0;
lbl173:
                                // 2 sources

                                v31 = this;
                                v32 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                v33 = new Object[5];
                                v34 = v33;
                                v35 = v33;
                                v36 = 0;
                                v37 = this.ae == EquipTakeoffMode2.Takeoff ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                            
                                
                                v34[v36] = v37;
                                v39 = v35;
                                v40 = v35;
                                v41 = 1;
                                v42 = var13_8;
                                if (var12_7 == null) break block75;
                            
                                {
                                    if (!v42.isEmpty()) break block76;
                                }
                                v45 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                                break block80;
                            }
                            v42 = var13_8;
                        }
                        v45 = v42.getItem().toString();
                    }
                    
                    v39[v41] = v45;
                    v40[2] = (int)var16_11;
                    v40[3] = (int)var17_12;
                    v46 = v40;
                    v47 = v40;
                    v48 = 4;
                    v49 /* !! */  = var15_10;
                    if (var2_2 <= 0L) break block77;
                    if (v49 /* !! */  == false) break block78;
                    v50 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
                    break block79;
                
                }
                v49 /* !! */  = (CallSite)7083;
            }
            v50 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.E>";
        }
        v46[v48] = v50;
        ZkmStringPool.a("\u00fd", (Object)v31, (Object)v32, (Object)v47, (long)-2429501563598461720L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        KeyBindingAccessor keyBindingAccessor;
        ClientComponent8 clientComponent8;
        long l;
        block17: {
            KeyBindingAccessor keyBindingAccessor2;
            block16: {
                l = (Long)objectArray[0];
                clientComponent8 = (ClientComponent8)objectArray[1];
                long l2 = l = bb ^ l;
                long l3 = l2 ^ 0x6D6FE404EAF7L;
                long l4 = l2 ^ 0x534196FD91A8L;
                CallSite callSite = ZkmStringPool.a("r", (long)5058310131076288285L, (long)l);
                
                if (this.ae != EquipTakeoffMode2.Equip) {
                    return;
                }
            
                
                if (!ClientHelper10.a(AutoMace.l.player.getMainHandItem())) {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l4;
                    objectArray2[1] = () -> {
                        long l = bb ^ 0x93D41FBFE62L;
                        long l2 = l ^ 0x32252BFD617L;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        return "elytra waiting: hand holds " + String.valueOf(AutoMace.l.player.getMainHandItem().getItem()) + ", want the elytra in slot " + (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8289559996794939338L, (long)l);
                    };
                    objectArray2[0] = "elytra waiting: not in hand yet";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4843754366413966763L, (long)l);
                    return;
                }
            
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                String string = ClientComponent94.a(objectArray3);
                
                if (callSite == null) return;
            
                {
                    if (string == null) break block16;
                }
                String string2 = string;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l4;
                objectArray4[1] = () -> "elytra click held: " + string2;
                objectArray4[0] = "elytra click held";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4843754366413966763L, (long)l);
                return;
            }
            keyBindingAccessor = (KeyBindingAccessor)AutoMace.l.options.keyUse;
            
            keyBindingAccessor2 = keyBindingAccessor;
        
            {
                if (keyBindingAccessor2.getClickCount() == 0) break block17;
                return;
            }
        }
        keyBindingAccessor.setClickCount(1);
        clientComponent8.a(new Object[0]);
        this.ad = AutoMace.l.player.tickCount;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: use click to wear it", (Object)new Object[0], (long)4979996632437473212L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void G(Object[] var1_1) {
        block52: {
            block47: {
                block48: {
                    block51: {
                        block50: {
                            block49: {
                                block53: {
                                    block46: {
                                        block45: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = AutoMace.bb ^ var2_2;
                                            var4_3 = v0 ^ 2777148528857L;
                                            var6_4 = v0 ^ 49589099419318L;
                                            var8_5 = v0 ^ 80405477924508L;
                                            var10_6 = v0 ^ 57533340148616L;
                                            var12_7 = ZkmStringPool.a("r", (long)5924464675113458456L, (long)var2_2);
                                            
                                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5935387993355418563L, (long)var2_2);
                                            if (var12_7 == null) break block45;
                                        
                                            {
                                                if (v1 /* !! */  == false) break block46;
                                            }
                                            v4 = new Object[1];
                                            v4[0] = var4_3;
                                            v1 /* !! */  = (CallSite)ClientComponent80.a(v4);
                                        }
                                        if (v1 /* !! */  != false) break block53;
                                    }
                                    return;
                                }
                                
                                v5 = this;
                                if (var12_7 == null) break block47;
                            
                                {
                                    if (v5.ae != EquipTakeoffMode2.Takeoff) break block48;
                                    v10 = AutoMace.l;
                                    if (var2_2 <= 0L) break block49;
                                }
                                if (v10.gui.screen() != null) break block48;
                                v10 = AutoMace.l;
                            }
                            
                            v11 /* !! */  = v10.player.onGround();
                            v12 = var12_7;
                            if (var2_2 >= 0L) {
                                if (v12 == null) break block50;
                            }
                            ** GOTO lbl68
                        
                            {
                                if (v11 /* !! */ ) break block48;
                            }
                            v11 /* !! */  = AutoMace.l.player.isFallFlying();
                        }
                        
                        if (var2_2 <= 0L) break block51;
                        v12 = var12_7;
lbl68:
                        // 2 sources

                        if (v12 == null) break block51;
                    
                        {
                            if (v11 /* !! */ ) break block48;
                            if (var2_2 < 0L) break block52;
                            v18 = this;
                        }
                        v19 = new Object[1];
                        v19[0] = var10_6;
                        v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v18, (Object)v19, (long)5875450426185016070L, (long)var2_2);
                    }
                    
                    if (var2_2 >= 0L) {
                        if (!v11 /* !! */ ) break block48;
                    }
                    ** GOTO lbl100
                
                    {
                        v11 /* !! */  = AutoMace.l.player.isInWater();
lbl100:
                        // 2 sources

                        if (v11 /* !! */ ) break block48;
                    }
                    if (!AutoMace.l.player.onClimbable()) {
                        v23 = new Object[2];
                        v23[1] = true;
                        v23[0] = var8_5;
                        this.ai.a(v23);
                        return;
                    }
                }
                v5 = this;
            }
            v24 = new Object[1];
            v24[0] = var6_4;
            v5.ai.c(v24);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void H(Object[] objectArray) {
        AutoMace autoMace;
        Object object;
        long l;
        long l2;
        block49: {
            int n;
            CallSite callSite;
            block47: {
                block48: {
                    long l3;
                    long l4;
                    block45: {
                        block46: {
                            EquipTakeoffMode2 equipTakeoffMode2;
                            EquipTakeoffMode2 equipTakeoffMode22;
                            long l5;
                            block43: {
                                block44: {
                                    AutoMace autoMace2;
                                    block42: {
                                        block41: {
                                            l2 = (Long)objectArray[0];
                                            long l6 = l2 = bb ^ l2;
                                            l4 = l6 ^ 0x3883691B4F0FL;
                                            l3 = l6 ^ 0x49E3672EBF21L;
                                            l = l6 ^ 0xCBF1FC42B97L;
                                            l5 = l6 ^ 0x50A93DC40A1FL;
                                            callSite = ZkmStringPool.a("r", (long)4296585507203560079L, (long)l2);
                                            
                                            equipTakeoffMode22 = this.ae;
                                            equipTakeoffMode2 = EquipTakeoffMode2.None;
                                            if (callSite == null) break block41;
                                        
                                            {
                                                if (equipTakeoffMode22 == equipTakeoffMode2) return;
                                            }
                                            equipTakeoffMode22 = this.ae;
                                            equipTakeoffMode2 = EquipTakeoffMode2.Done;
                                        }
                                        
                                        if (callSite == null) break block42;
                                        if (equipTakeoffMode22 == equipTakeoffMode2) {
                                            return;
                                        }
                                    
                                        equipTakeoffMode22 = this.ae;
                                        equipTakeoffMode2 = EquipTakeoffMode2.Equip;
                                    }
                                    
                                    if (callSite == null) break block43;
                                
                                    {
                                        if (equipTakeoffMode22 != equipTakeoffMode2) break block44;
                                        autoMace2 = this;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l5;
                                    if (ZkmStringPool.a("\u00fd", (Object)autoMace2, (Object)objectArray2, (long)4043862972691745425L, (long)l2) == false) return;
                                    this.ae = EquipTakeoffMode2.Takeoff;
                                    this.ak = 0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: on, waiting for the teleport to take off", (Object)new Object[0], (long)4075391593755558446L, (long)l2);
                                    return;
                                }
                                
                                equipTakeoffMode22 = this.ae;
                                equipTakeoffMode2 = EquipTakeoffMode2.Takeoff;
                            
                            }
                            if (equipTakeoffMode22 != equipTakeoffMode2) return;
                            
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l5;
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4043862972691745425L, (long)l2);
                            if (callSite == null) break block45;
                        
                            {
                                if (object != false) break block46;
                            }
                            this.ae = EquipTakeoffMode2.Equip;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: came back off, putting it on again", (Object)new Object[0], (long)4075391593755558446L, (long)l2);
                            return;
                        }
                        object = AutoMace.l.player.isFallFlying();
                    }
                    
                    if (callSite == null) break block47;
                
                    {
                        if (object == false) break block48;
                    }
                    this.ae = EquipTakeoffMode2.Glide;
                    this.aj = 0;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l3;
                    this.ai.c(objectArray4);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)AutoArmor.x, (Object)objectArray5, (long)4313030068717676361L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: gliding", (Object)new Object[0], (long)4075391593755558446L, (long)l2);
                    return;
                }
                object = AutoMace.l.player.onGround();
            }
            
            if (callSite == null) break block49;
        
            {
                if (object != false) return;
                n = this.ak + 1;
            }
            object = n;
            v25.ak = n;
        }
        
        if (object <= 20) return;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: no glide after %d airborne ticks, giving the takeoff up", (Object)new Object[]{this.ak}, (long)4075391593755558446L, (long)l2);
        autoMace = this;
    
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = "the glide never started";
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray6, (long)4036072742781145833L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void I(Object[] var1_1) {
        block90: {
            block91: {
                block86: {
                    block92: {
                        block89: {
                            block87: {
                                block88: {
                                    block84: {
                                        block85: {
                                            block83: {
                                                block81: {
                                                    block82: {
                                                        block79: {
                                                            block80: {
                                                                block77: {
                                                                    block78: {
                                                                        block70: {
                                                                            block71: {
                                                                                block75: {
                                                                                    block76: {
                                                                                        block72: {
                                                                                            block73: {
                                                                                                block74: {
                                                                                                    var2_2 = (Long)var1_1[0];
                                                                                                    v0 = var2_2 = AutoMace.bb ^ var2_2;
                                                                                                    var4_3 = v0 ^ 27309486736666L;
                                                                                                    var6_4 = v0 ^ 70178270365028L;
                                                                                                    var8_5 = v0 ^ 55869995088282L;
                                                                                                    var10_6 = v0 ^ 44447115947708L;
                                                                                                    var12_7 = v0 ^ 138309263686514L;
                                                                                                    var14_8 = v0 ^ 67483762874685L;
                                                                                                    var16_9 = v0 ^ 7138683140775L;
                                                                                                    var18_10 = v0 ^ 134407343139205L;
                                                                                                    var20_11 = v0 ^ 41114024106931L;
                                                                                                    var22_12 = ZkmStringPool.a("r", (long)799634219450860087L, (long)var2_2);
                                                                                                    
                                                                                                    v1 = this;
                                                                                                    if (var22_12 == null) break block70;
                                                                                                
                                                                                                    {
                                                                                                        if (v1.ae != EquipTakeoffMode2.Chest) break block71;
                                                                                                        v7 = new Object[1];
                                                                                                        v7[0] = var16_9;
                                                                                                        v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)623459539518077481L, (long)var2_2);
                                                                                                        if (var2_2 <= 0L) break block72;
                                                                                                    }
                                                                                                    if (v8 /* !! */  != false) ** GOTO lbl-1000
                                                                                                    v9 = new Object[3];
                                                                                                    v10 = new Object[2];
                                                                                                    v10[1] = var6_4;
                                                                                                    v10[0] = this.T;
                                                                                                    
                                                                                                    v9[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)1015826295063881258L, (long)var2_2) != false ? String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>", new Object[]{AutoMace.l.player.getY() - this.T.getY()}) : "";
                                                                                                    v9[1] = AutoMace.l.player.fallDistance;
                                                                                                    v9[2] = AutoMace.l.player.isFallFlying();
                                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>", (Object)v9, (long)591913120360952470L, (long)var2_2);
                                                                                                    this.ae = EquipTakeoffMode2.Done;
                                                                                                    v11 = this;
                                                                                                    v12 = var22_12;
                                                                                                    if (var2_2 >= 0L) {
                                                                                                        if (v12 == null) break block73;
                                                                                                    }
                                                                                                    ** GOTO lbl80
                                                                                                
                                                                                                    {
                                                                                                        v16 = new Object[2];
                                                                                                        v16[1] = var6_4;
                                                                                                        v16[0] = this.T;
                                                                                                        if (ZkmStringPool.a("\u00fd", (Object)v11, (Object)v16, (long)1015826295063881258L, (long)var2_2) == false) break block74;
                                                                                                    }
                                                                                                    v17 = new Object[1];
                                                                                                    v17[0] = var14_8;
                                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)852645393648050209L, (long)var2_2);
                                                                                                    return;
                                                                                                }
                                                                                                v11 = this;
                                                                                            }
                                                                                            
                                                                                            v12 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
lbl80:
                                                                                            // 2 sources

                                                                                            v18 = new Object[2];
                                                                                            v18[1] = var18_10;
                                                                                            v18[0] = v12;
                                                                                            ZkmStringPool.a("\u00fd", (Object)v11, (Object)v18, (long)693945240738584352L, (long)var2_2);
                                                                                            if (var2_2 > 0L) {
                                                                                                return;
                                                                                            }
                                                                                        
lbl-1000:
                                                                                            // 2 sources

                                                                                            {
                                                                                                v21 = this;
                                                                                                v22 = var22_12;
                                                                                                if (var2_2 <= 0L) break block75;
                                                                                                if (v22 == null) break block76;
                                                                                            }
                                                                                            v23 = v21.aj + 1;
                                                                                            v8 /* !! */  = (CallSite)v23;
                                                                                            v21.aj = v23;
                                                                                        }
                                                                                        
                                                                                        if (v8 /* !! */  <= false) return;
                                                                                        v21 = this;
                                                                                    
                                                                                    }
                                                                                    v22 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                                                                                }
                                                                                v25 = new Object[2];
                                                                                v25[1] = var12_7;
                                                                                v25[0] = v22;
                                                                                ZkmStringPool.a("\u00fd", (Object)v21, (Object)v25, (long)634883707921467451L, (long)var2_2);
                                                                                return;
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        
                                                                        v26 = new Object[2];
                                                                        v26[1] = var6_4;
                                                                        v26[0] = this.T;
                                                                        v27 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v26, (long)1015826295063881258L, (long)var2_2);
                                                                        if (var2_2 < 0L || var22_12 == null) break block77;
                                                                    
                                                                        {
                                                                            if (v27 /* !! */  != false) break block78;
                                                                        }
                                                                        v30 = new Object[2];
                                                                        v30[1] = var12_7;
                                                                        v30[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)634883707921467451L, (long)var2_2);
                                                                        return;
                                                                    }
                                                                    v27 /* !! */  = (CallSite)AutoMace.l.player.onGround();
                                                                }
                                                                
                                                                if (v27 /* !! */  != false) {
                                                                    v31 = new Object[2];
                                                                    v31[1] = var12_7;
                                                                    v31[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)634883707921467451L, (long)var2_2);
                                                                    return;
                                                                }
                                                            
                                                                v33 = new Object[1];
                                                                v33[0] = var8_5;
                                                                var23_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)596305736346369384L, (long)var2_2);
                                                                
                                                                this.O.a(new Object[]{var23_13});
                                                                v34 = AutoMace.l.player;
                                                                if (var22_12 == null) break block79;
                                                            
                                                                {
                                                                    if (v34.isFallFlying()) break block80;
                                                                }
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>", (Object)new Object[]{AutoMace.l.player.getY() - this.T.getY()}, (long)591913120360952470L, (long)var2_2);
                                                                this.ae = EquipTakeoffMode2.Done;
                                                                v37 = new Object[1];
                                                                v37[0] = var14_8;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)852645393648050209L, (long)var2_2);
                                                                return;
                                                            }
                                                            v34 = AutoMace.l.player;
                                                        }
                                                        var24_14 = v34.getY() - this.T.getY();
                                                        var26_15 = new ClientComponent11((Entity)AutoMace.l.player);
                                                        v38 = new Object[3];
                                                        v38[2] = (double)var26_15.b(new Object[0]);
                                                        v38[1] = var20_11;
                                                        v38[0] = var26_15.a(new Object[0]);
                                                        var27_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)776648705938670458L, (long)var2_2);
                                                        v39 = new Object[1];
                                                        v39[0] = var4_3;
                                                        var28_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)707302320004965011L, (long)var2_2);
                                                        v40 = new Object[6];
                                                        v40[5] = var28_17;
                                                        v40[4] = var10_6;
                                                        v40[3] = var27_16;
                                                        v40[2] = var24_14;
                                                        v40[1] = var26_15;
                                                        v40[0] = var23_13;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)834783663289476352L, (long)var2_2);
                                                        var29_18 = AutoMace.l.player.entityInteractionRange();
                                                        
                                                        cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)var28_17, (long)833241514165561058L, (long)var2_2) - var29_18;
                                                        v41 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                        if (var22_12 == null) break block81;
                                                        if (v41 /* !! */  > 0) break block82;
                                                    
                                                        v41 /* !! */  = (reference)true;
                                                        break block81;
                                                    }
                                                    v41 /* !! */  = (reference)false;
                                                }
                                                var31_19 /* !! */  = v41 /* !! */ ;
                                                
                                                v43 = ZkmStringPool.a("\u00fd", (Object)var28_17, (long)653878600477583822L, (long)var2_2);
                                                if (var22_12 == null) break block83;
                                            
                                                {
                                                    v43 = v43 <= 4 ? (Object)true : (Object)false;
                                                }
                                            }
                                            var32_20 = v43;
                                            
                                            if (var2_2 <= 0L || var22_12 == null) break block84;
                                        
                                            {
                                                if (var31_19 /* !! */  != false) break block85;
                                                v50 /* !! */  = var32_20;
                                                if (var2_2 <= 0L) break block86;
                                            }
                                            if (v50 /* !! */  == false) break block92;
                                        }
                                        this.ae = EquipTakeoffMode2.Chest;
                                        this.aj = 0;
                                    }
                                    
                                    v51 = this;
                                    v52 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                                    v53 = new Object[]{};
                                    v53[0] = var24_14;
                                    v54 = v53;
                                    v55 = v53;
                                    v56 = 1;
                                    v57 /* !! */  = var31_19 /* !! */ ;
                                    if (var2_2 < 0L) break block87;
                                    if (v57 /* !! */  == false) break block88;
                                    v58 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                                    break block89;
                                
                                }
                                v57 /* !! */  = (reference)24266;
                            }
                            v58 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
                        }
                        v54[v56] = v58;
                        v55[2] = (int)ZkmStringPool.a("\u00fd", (Object)var28_17, (long)653878600477583822L, (long)var2_2);
                        v55[3] = (double)ZkmStringPool.a("\u00fd", (Object)var28_17, (long)833241514165561058L, (long)var2_2);
                        v55[4] = var29_18;
                        v55[5] = -AutoMace.l.player.getDeltaMovement().y;
                        v55[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)771434158921897436L, (long)var2_2);
                        v55[0] = AutoMace.l.player.fallDistance;
                        ZkmStringPool.a("\u00fd", (Object)v51, (Object)v52, (Object)v55, (long)591913120360952470L, (long)var2_2);
                        return;
                    }
                    
                    v60 = this;
                    v61 = var22_12;
                    if (var2_2 <= 0L) break block90;
                    if (v61 == null) break block91;
                    v62 = v60.aj + 1;
                    v50 /* !! */  = (CallSite)v62;
                    v60.aj = v62;
                
                }
                
                if (v50 /* !! */  <= false) return;
                v60 = this;
            
            }
            v61 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.I>";
        }
        v65 = new Object[2];
        v65[1] = var12_7;
        v65[0] = v61;
        ZkmStringPool.a("\u00fd", (Object)v60, (Object)v65, (long)634883707921467451L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void J(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        AutoMace autoMace;
        KeyBindingAccessor keyBindingAccessor;
        long l;
        long l2;
        long l3;
        ClientComponent8 clientComponent8;
        block19: {
            KeyBindingAccessor keyBindingAccessor2;
            block18: {
                clientComponent8 = (ClientComponent8)objectArray[0];
                l3 = (Long)objectArray[1];
                long l4 = l3 = bb ^ l3;
                long l5 = l4 ^ 0x2F8AE618E7E7L;
                long l6 = l4 ^ 0x33D9B2DCC65EL;
                l2 = l4 ^ 0x18633AEE055EL;
                long l7 = l4 ^ 0x11A494E19CB8L;
                l = l4 ^ 0x228BC0ACDD10L;
                CallSite callSite = ZkmStringPool.a("r", (long)5414163096527946253L, (long)l3);
                
                if (this.ae != EquipTakeoffMode2.Chest) {
                    return;
                }
            
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l6;
                objectArray3[0] = AutoMace.l.player.getMainHandItem();
                if (ZkmStringPool.a("r", (Object)objectArray3, (long)5469179422463403378L, (long)l3) == false) {
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l7;
                    objectArray4[1] = () -> {
                        long l = bb ^ 0x999E6BD97EEL;
                        long l2 = l ^ 0x4DBC40DF06FFL;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        return "chestplate waiting: hand holds " + String.valueOf(AutoMace.l.player.getMainHandItem().getItem()) + ", want the chestplate in slot " + (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1783933187480165005L, (long)l);
                    };
                    objectArray4[0] = "chestplate waiting: not in hand yet";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)5631815156557545659L, (long)l3);
                    return;
                }
            
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l5;
                String string3 = ClientComponent94.a(objectArray5);
                
                if (callSite == null) return;
            
                {
                    if (string3 == null) break block18;
                }
                String string4 = string3;
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l7;
                objectArray6[1] = () -> "chestplate click held: " + string4;
                objectArray6[0] = "chestplate click held";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)5631815156557545659L, (long)l3);
                return;
            }
            keyBindingAccessor = (KeyBindingAccessor)AutoMace.l.options.keyUse;
            
            keyBindingAccessor2 = keyBindingAccessor;
        
            {
                if (keyBindingAccessor2.getClickCount() == 0) break block19;
                return;
            }
        }
        
        keyBindingAccessor.setClickCount(1);
        clientComponent8.a(new Object[0]);
        this.ad = AutoMace.l.player.tickCount;
        this.ag = AutoMace.l.player.tickCount;
        this.ah = -1;
        autoMace = this;
        string2 = "elytra: chestplate use click%s, fall distance %.2f, velocity %s";
        Object[] objectArray7 = new Object[3];
        Object[] objectArray8 = objectArray7;
        objectArray2 = objectArray7;
        int n = 0;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l2;
        objectArray9[0] = this.T;
        string = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)5630298958669997584L, (long)l3) != false ? String.format(Locale.ROOT, " %.2f blocks above them", AutoMace.l.player.getY() - this.T.getY()) : "";
    
        objectArray8[n] = string;
        objectArray2[1] = AutoMace.l.player.fallDistance;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = AutoMace.l.player.getDeltaMovement();
        objectArray10[0] = l;
        objectArray2[2] = ZkmStringPool.a("r", (Object)objectArray10, (long)5294734618898591470L, (long)l3);
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)string2, (Object)objectArray2, (long)5191738223743709868L, (long)l3);
    }

    private Vec3 c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        Vec3 vec3 = this.T.position().subtract(this.T.xo, this.T.yo, this.T.zo);
        return this.T.position().add(vec3.x * (double)n, vec3.y * (double)n, vec3.z * (double)n).add(0.0, this.I.a(new Object[0]).doubleValue(), 0.0);
    }

    private ClientComponent11 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0xE993EF22B65L;
        Vec3 vec3 = AutoMace.l.player.getEyePosition();
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{0}, (long)8919949586039528864L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("r", (long)8921337204784165601L, (long)l);
        Vec3 vec32 = callSite.subtract(vec3);
        float f = (float)Math.toDegrees(Math.atan2(-vec32.x, vec32.z));
        float f2 = 85.0f;
        Object object = Double.MAX_VALUE;
        float f3 = -10.0f;
        while (f3 <= 85.0f) {
            CallSite callSite3;
            block3: {
                block4: {
                    block5: {
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = (double)f3;
                        objectArray2[1] = l2;
                        objectArray2[0] = new ClientComponent11(f, f3).a(new Object[0]);
                        CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8795844668886791084L, (long)l);
                        
                        callSite3 = callSite2;
                        if (l < 0L) break block3;
                        if (callSite3 == null) break block4;
                        if (!(ZkmStringPool.a("\u00fd", (Object)callSite4, (long)8800865259441516697L, (long)l) < object)) break block5;
                    
                        object = ZkmStringPool.a("\u00fd", (Object)callSite4, (long)8800865259441516697L, (long)l);
                        f2 = f3;
                    }
                    f3 += 2.5f;
                }
                callSite3 = callSite2;
            }
            if (callSite3 != null) continue;
        }
        return new ClientComponent11(f, f2);
    }

    private ClientData39 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        long l2 = (l = bb ^ l) ^ 0x1998E1323819L;
        Object object = AutoMace.l.player.getDeltaMovement();
        Vec3 vec32 = AutoMace.l.player.position();
        double d2 = Math.toRadians(d);
        double d3 = AutoMace.l.player.getGravity();
        double d4 = vec32.distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{0}, (long)-2746332278652141687L, (long)l));
        CallSite callSite = ZkmStringPool.a("r", (long)-2744975450674933560L, (long)l);
        int n = 0;
        block2: for (int i = 1; i <= 0; ++i) {
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = d3;
            objectArray2[3] = d2;
            objectArray2[2] = l2;
            objectArray2[1] = vec3;
            objectArray2[0] = object;
            object = ZkmStringPool.a("r", (Object)objectArray2, (long)-2801100889338151376L, (long)l);
            vec32 = vec32.add(object);
            do {
                double d5;
                block4: {
                    double d6;
                    CallSite callSite2;
                    block5: {
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{i}, (long)-2746332278652141687L, (long)l);
                        double d7 = vec32.distanceTo((Vec3)callSite2);
                        
                        d5 = d7 == d4 ? 0 : (d7 < d4 ? -1 : 1);
                        if (callSite == null) break block4;
                        if (d5 >= 0) break block5;
                    
                        d4 = d7;
                        n = i;
                    }
                    d5 = (d6 = vec32.y - ((Vec3)callSite2).y) == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                }
                if (d5 < 0) continue;
                if (callSite != null) continue block2;
            } while (l < 0L);
        }
        return new ClientData39(n, d4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private ClientData40 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        Vec3 vec3 = AutoMace.l.player.position();
        Vec3 vec32 = AutoMace.l.player.getDeltaMovement();
        double d = AutoMace.l.player.getGravity();
        Vec3 vec33 = this.T.position().subtract(this.T.xo, this.T.yo, this.T.zo);
        CallSite callSite = ZkmStringPool.a("r", (long)526603319827140193L, (long)l);
        int n = 1;
        block5: while (n <= 0) {
            vec32 = new Vec3(vec32.x * 0.91, (vec32.y - d) * 0.98, vec32.z * 0.91);
            vec3 = vec3.add(vec32);
            do {
                CallSite callSite2;
                block7: {
                    block8: {
                        block9: {
                            Vec3 vec34 = this.T.position().add(vec33.x * (double)n, vec33.y * (double)n, vec33.z * (double)n);
                            
                            callSite2 = callSite;
                            if (l < 0L) break block7;
                            if (callSite2 == null) break block8;
                        
                            if (!(vec3.y <= vec34.y)) break block9;
                            return new ClientData40(n, vec3.subtract(vec34).horizontalDistance());
                        }
                        ++n;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null) continue block5;
            } while (l < 0L);
        }
        return new ClientData40(0, Double.MAX_VALUE);
    }

    private double c(Object[] objectArray) {
        return this.T.getBoundingBox().getCenter().subtract(AutoMace.l.player.getEyePosition()).horizontalDistance();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Vec3 d(Object[] var0) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        var1_1 = (Vec3)var0[0];
                        var2_2 = (Vec3)var0[1];
                        var3_3 = (Long)var0[2];
                        var5_4 = (Double)var0[3];
                        var7_5 = (Double)var0[4];
                        var3_3 = AutoMace.bb ^ var3_3;
                        var10_6 = Math.sqrt(var2_2.x * var2_2.x + var2_2.z * var2_2.z);
                        var12_7 = var1_1.horizontalDistance();
                        var14_8 = Math.cos(var5_4) * Math.cos(var5_4);
                        var1_1 = var1_1.add(0.0, var7_5 * (-1.0 + var14_8 * 0.75), 0.0);
                        var9_9 = ZkmStringPool.a("r", (long)7544342922030932381L, (long)var3_3);
                        
                        cfr_temp_0 = var1_1.y - 0.0;
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        if (var9_9 == null) break block19;
                    
                        {
                            if (v0 >= 0) break block20;
                            cfr_temp_1 = var10_6 - 0.0;
                            v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                            v4 = var9_9;
                            if (var3_3 <= 0L) ** GOTO lbl40
                            if (v4 == null) break block19;
                        }
                        if (v0 > 0) {
                            var16_10 = var1_1.y * -0.1 * var14_8;
                            var1_1 = var1_1.add(var2_2.x * var16_10 / var10_6, var16_10, var2_2.z * var16_10 / var10_6);
                        }
                    }
                    v0 = (cfr_temp_2 = var5_4 - 0.0) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                }
                
                v4 = var9_9;
lbl40:
                // 2 sources

                if (v4 == null) break block21;
            
                {
                    if (v0 >= 0) break block22;
                    cfr_temp_3 = var10_6 - 0.0;
                    v0 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                    if (var9_9 == null) break block21;
                }
                if (v0 > 0) {
                    var16_10 = var12_7 * -Math.sin(var5_4) * 0.04;
                    var1_1 = var1_1.add(-var2_2.x * var16_10 / var10_6, var16_10 * 3.2, -var2_2.z * var16_10 / var10_6);
                }
            }
            v0 = (cfr_temp_4 = var10_6 - 0.0) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
        }
        if (v0 > 0) {
            var1_1 = var1_1.add((var2_2.x / var10_6 * var12_7 - var1_1.x) * 0.1, 0.0, (var2_2.z / var10_6 * var12_7 - var1_1.z) * 0.1);
        }
        return var1_1.multiply(0.99, 0.98, 0.99);
    }

    private void K(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        ClientComponent11 clientComponent112 = (ClientComponent11)objectArray[1];
        double d = (Double)objectArray[2];
        ClientData39 clientData39 = (ClientData39)objectArray[3];
        long l = (Long)objectArray[4];
        ClientData40 clientData40 = (ClientData40)objectArray[5];
        long l2 = (l = bb ^ l) ^ 0x347A6126BADAL;
        
        if (!y) {
            return;
        }
    
        Vec3 vec3 = this.T.getBoundingBox().getCenter().subtract(AutoMace.l.player.getEyePosition());
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{0}, (long)3236993430344960646L, (long)l);
        Object[] objectArray2 = new Object[]{};
        objectArray2[0] = this.aj;
        objectArray2[1] = 0;
        objectArray2[2] = d;
        objectArray2[3] = this.I.a(new Object[0]);
        objectArray2[4] = vec3.horizontalDistance();
        objectArray2[5] = AutoMace.l.player.position().distanceTo((Vec3)callSite);
        objectArray2[0] = (double)ZkmStringPool.a("\u00fd", (Object)clientData39, (long)3243980344171243455L, (long)l);
        objectArray2[0] = (int)ZkmStringPool.a("\u00fd", (Object)clientData39, (long)3360338386565309490L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = AutoMace.l.player.getDeltaMovement();
        objectArray3[0] = l2;
        objectArray2[0] = ZkmStringPool.a("r", (Object)objectArray3, (long)3364395513513478436L, (long)l);
        objectArray2[0] = -AutoMace.l.player.getDeltaMovement().y;
        objectArray2[0] = AutoMace.l.player.fallDistance;
        objectArray2[0] = (int)ZkmStringPool.a("\u00fd", (Object)clientData40, (long)3378608322305723966L, (long)l);
        objectArray2[0] = (double)ZkmStringPool.a("\u00fd", (Object)clientData40, (long)3197685474356773138L, (long)l);
        objectArray2[0] = Float.valueOf(clientComponent11.a(new Object[0]));
        objectArray2[0] = Float.valueOf(clientComponent11.b(new Object[0]));
        objectArray2[0] = Float.valueOf(Mth.wrapDegrees((float)clientComponent112.a(new Object[0])));
        objectArray2[0] = Float.valueOf(clientComponent112.b(new Object[0]));
        objectArray2[0] = this.O.c(new Object[]{clientComponent11});
        objectArray2[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)3180129412766646454L, (long)l);
        objectArray2[0] = AutoMace.l.player.isFallFlying();
        objectArray2[0] = AutoMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.K>", (Object)objectArray2, (long)3442672722801710438L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void L(Object[] var1_1) {
        block27: {
            block26: {
                var4_2 = (String)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3 = AutoMace.bb ^ var2_3;
                var5_4 = v0 ^ 68783920212241L;
                var7_5 = v0 ^ 108409858902169L;
                var9_6 = v0 ^ 33917834632123L;
                var11_7 = v0 ^ 93497184577421L;
                v1 = ZkmStringPool.a("r", (long)8729871572423208969L, (long)var2_3);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.L>", (Object)new Object[]{var4_2}, (long)8793420384126664872L, (long)var2_3);
                var13_8 = v1;
                
                v2 = this;
                if (var13_8 == null) break block26;
            
                {
                    if (v2.ae == EquipTakeoffMode2.Chest) ** GOTO lbl-1000
                    v10 = this;
                }
                v11 = new Object[1];
                v12 = v11;
                v11[0] = var7_5;
                v13 = 8833984129281345559L;
                v14 = var2_3;
                if (var2_3 < 0L) ** GOTO lbl76
                if (ZkmStringPool.a("\u00fd", (Object)v10, (Object)v12, (long)v13, (long)v14) == false) ** GOTO lbl-1000
                v2 = this;
                v15 = var13_8;
                if (var2_3 < 0L) break block27;
                if (v15 != null) {
                    v16 = new Object[1];
                    v12 = v16;
                    v16[0] = var11_7;
                    v13 = 8769587632342531071L;
                    v14 = var2_3;
                    if (var2_3 > 0L) {
                        ** if (ZkmStringPool.a("\u00fd", (Object)v2, (Object)v12, (long)v13, (long)v14) == -1) goto lbl-1000
lbl-1000:
                        // 1 sources

                        {
                            if (var2_3 >= 0L) {
                                if (!AutoMace.l.player.onGround()) {
                                    this.ae = EquipTakeoffMode2.Chest;
                                    this.aj = 0;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.L>", (Object)new Object[0], (long)8793420384126664872L, (long)var2_3);
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            } else {
                                ** GOTO lbl65
                            }
lbl65:
                            // 2 sources

                            ** GOTO lbl77
                        }
                    } else {
                        ** GOTO lbl67
                    }
                }
                break block26;
lbl67:
                // 2 sources

                ** GOTO lbl76
lbl-1000:
                // 5 sources

                {
                    v10 = this;
                    v17 = new Object[2];
                    v17[1] = var5_4;
                    v12 = v17;
                    v17[0] = var4_2;
                    v13 = 8828516480199823471L;
                    v14 = var2_3;
lbl76:
                    // 3 sources

                    ZkmStringPool.a("\u00fd", (Object)v10, (Object)v12, (long)v13, (long)v14);
                }
lbl77:
                // 2 sources

                v2 = this;
            }
            v15 = var4_2;
        }
        v18 = new Object[2];
        v18[1] = var9_6;
        v18[0] = v15;
        ZkmStringPool.a("\u00fd", (Object)v2, (Object)v18, (long)8907846706360919326L, (long)var2_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void M(Object[] objectArray) {
        block10: {
            EquipTakeoffMode2 equipTakeoffMode2;
            EquipTakeoffMode2 equipTakeoffMode22;
            long l;
            long l2;
            String string;
            block9: {
                string = (String)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = bb ^ l2) ^ 0x5C71E3E01DFAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7387138880736391084L, (long)l2);
                
                equipTakeoffMode22 = this.ae;
                equipTakeoffMode2 = EquipTakeoffMode2.None;
                if (callSite == null) break block9;
            
                {
                    if (equipTakeoffMode22 == equipTakeoffMode2) break block10;
                    equipTakeoffMode22 = this.ae;
                }
                equipTakeoffMode2 = EquipTakeoffMode2.Done;
            }
            if (equipTakeoffMode22 != equipTakeoffMode2) {
                ZkmStringPool.a("\u00fd", (Object)this, (Object)"elytra: done (%s)", (Object)new Object[]{string}, (long)-7325766023751704331L, (long)l2);
                this.ae = EquipTakeoffMode2.Done;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                this.ai.c(objectArray2);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean w(Object[] objectArray) {
        EquipTakeoffMode2 equipTakeoffMode2;
        EquipTakeoffMode2 equipTakeoffMode22;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)553618135150005889L, (long)l);
            
            equipTakeoffMode22 = this.ae;
            equipTakeoffMode2 = EquipTakeoffMode2.None;
            if (callSite == null) break block7;
        
            {
                if (equipTakeoffMode22 == equipTakeoffMode2) return false;
            }
            equipTakeoffMode22 = this.ae;
            equipTakeoffMode2 = EquipTakeoffMode2.Done;
        }
        
        if (equipTakeoffMode22 == equipTakeoffMode2) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean x(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = bb ^ l) ^ 0x4D7F9A3A2BBDL;
                callSite = ZkmStringPool.a("r", (long)-6530346381341348752L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6541801414668481365L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6525765904543833941L, (long)l);
            }
            
            if (callSite == null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private boolean y(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        
        bl = AutoMace.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
    
        return bl;
    }

    private int d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x346E0930CCC6L;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n3);
        objectArray2[2] = n2;
        objectArray2[1] = n;
        objectArray2[0] = ClientHelper10::a;
        return ClientComponent118.c(objectArray2);
    }

    private int e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x32290551BFF2L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = 0;
        return (int)ZkmStringPool.a("r", (Object)objectArray2, (long)-7513939677524888534L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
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
                CallSite callSite = ZkmStringPool.a("r", (long)301972427704208671L, (long)l);
                
                bl = itemStack.isEmpty();
                if (callSite == null) return bl;
            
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void N(Object[] objectArray) {
        double d;
        Object[] objectArray2;
        String string;
        Locale locale;
        AcquireLaunchMode acquireLaunchMode;
        AutoMace autoMace;
        long l;
        long l2;
        block15: {
            LivingEntity livingEntity;
            block12: {
                block13: {
                    Object object;
                    Object[] objectArray3;
                    CallSite callSite;
                    block14: {
                        LivingEntity livingEntity2;
                        block10: {
                            block11: {
                                l2 = (Long)objectArray[0];
                                l = (l2 = bb ^ l2) ^ 0x4CF62EDE1FBDL;
                                this.af = false;
                                callSite = ZkmStringPool.a("r", (long)6587072301792088646L, (long)l2);
                                
                                autoMace = this;
                                acquireLaunchMode = AcquireLaunchMode.Strike;
                                locale = Locale.ROOT;
                                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.N>";
                                Object[] objectArray4 = new Object[3];
                                Object[] objectArray5 = objectArray4;
                                objectArray3 = objectArray4;
                                int n = 0;
                                livingEntity2 = this.T;
                                if (callSite == null) break block10;
                            
                                {
                                    if (livingEntity2 != null) break block11;
                                }
                                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.N>";
                                break block14;
                            }
                            livingEntity2 = this.T;
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)livingEntity2.getName(), (long)6430460578154306570L, (long)l2);
                    }
                    
                    objectArray5[n] = object;
                    objectArray3[1] = AutoMace.l.player.getY();
                    Object[] objectArray6 = objectArray3;
                    objectArray2 = objectArray3;
                    int n = 2;
                    livingEntity = this.T;
                    if (callSite == null) break block12;
                
                    {
                        if (livingEntity != null) break block13;
                    }
                    d = Double.NaN;
                    break block15;
                }
                livingEntity = this.T;
            }
            d = livingEntity.getY();
        }
        objectArray6[n] = d;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = l;
        objectArray7[1] = String.format(locale, string, objectArray2);
        objectArray7[0] = acquireLaunchMode;
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray7, (long)6572849466158026147L, (long)l2);
        this.V = false;
        this.W = 0;
        this.Y = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void O(Object[] objectArray) {
        block5: {
            AutoMace autoMace;
            long l;
            long l2;
            block6: {
                String string = (String)objectArray[0];
                l2 = (Long)objectArray[1];
                long l3 = l2 = bb ^ l2;
                long l4 = l3 ^ 0x16F0F598EC42L;
                long l5 = l3 ^ 0x4A545E81AAC0L;
                long l6 = l3 ^ 0x1EAF1CE8E614L;
                l = l3 ^ 0xBA84299AF05L;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)"strike over: %s", (Object)new Object[]{string}, (long)-1657457929466801569L, (long)l2);
                CallSite callSite = ZkmStringPool.a("r", (long)-1454174471808720130L, (long)l2);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)-1719278245810386871L, (long)l2);
                this.O.b(new Object[0]);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l6;
                objectArray3[0] = this;
                ClientComponent124.a(objectArray3);
                CallSite callSite2 = callSite;
                
                autoMace = this;
                if (callSite2 == null) break block5;
            
                {
                    if (!autoMace.K.a().booleanValue()) break block6;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1661207040278594744L, (long)l2);
                return;
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = "strike ended";
            objectArray5[0] = AcquireLaunchMode.Acquire;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-1472900701189260005L, (long)l2);
            this.U = null;
            this.V = false;
            this.W = 0;
            this.X = 0;
            autoMace = this;
        }
        autoMace.Y = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void P(Object[] objectArray) {
        boolean bl;
        KeyBindingAccessor keyBindingAccessor;
        long l;
        long l2;
        long l3;
        long l4;
        ClientComponent8 clientComponent8;
        block30: {
            int n;
            long l5;
            block29: {
                CallSite callSite;
                long l6;
                long l7;
                long l8;
                block28: {
                    boolean bl2;
                    ItemStack itemStack;
                    block27: {
                        clientComponent8 = (ClientComponent8)objectArray[0];
                        l4 = (Long)objectArray[1];
                        long l9 = l4 = bb ^ l4;
                        l8 = l9 ^ 0x2D1BE6C103A2L;
                        l3 = l9 ^ 0xA432210790DL;
                        l2 = l9 ^ 0x3BC950EBB751L;
                        l5 = l9 ^ 0x1335943878FDL;
                        l7 = l9 ^ 0x1D801314E405L;
                        l = l9 ^ 0x1841D5617D42L;
                        l6 = l9 ^ 0x376C8A95A57BL;
                        itemStack = AutoMace.l.player.getMainHandItem();
                        CallSite callSite2 = ZkmStringPool.a("r", (long)-5807398077718714808L, (long)l4);
                        
                        if (callSite2 == null) return;
                    
                        {
                            if (itemStack.getItem() == Items.WIND_CHARGE) break block27;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = "charge waiting: hotbar selection";
                        objectArray2[0] = l7;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5852195359605274288L, (long)l4);
                        return;
                    }
                    
                    bl2 = AutoMace.l.player.getCooldowns().isOnCooldown(itemStack);
                
                    {
                        if (!bl2) break block28;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = "charge waiting: cooldown";
                    objectArray3[0] = l7;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5852195359605274288L, (long)l4);
                    return;
                }
                
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6043262128281680351L, (long)l4);
            
                if (callSite == false) {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "charge waiting: body turning down";
                    objectArray5[0] = l7;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5852195359605274288L, (long)l4);
                    return;
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l8;
                String string = ClientComponent94.a(objectArray6);
                
                
                if (string == null) break block29;
            
                String string2 = string;
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = l5;
                objectArray7[1] = () -> "charge click held: " + string2;
                objectArray7[0] = "charge click held";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6166210077106641666L, (long)l4);
                return;
            
            }
            keyBindingAccessor = (KeyBindingAccessor)AutoMace.l.options.keyUse;
            
            n = keyBindingAccessor.getClickCount();
        
            {
                if (n == 0) break block30;
            }
            KeyBindingAccessor keyBindingAccessor2 = keyBindingAccessor;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l5;
            objectArray8[1] = () -> "charge waiting: the use key already has " + keyBindingAccessor2.getClickCount() + " queued clicks";
            objectArray8[0] = "charge waiting: the use key is already queued";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6166210077106641666L, (long)l4);
            return;
        }
        
        keyBindingAccessor.setClickCount(1);
        clientComponent8.a(new Object[0]);
        this.ad = AutoMace.l.player.tickCount;
        Object[] objectArray9 = new Object[4];
        objectArray9[0] = Float.valueOf(AutoMace.l.player.getYRot());
        objectArray9[1] = Float.valueOf(AutoMace.l.player.getXRot());
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l3;
        objectArray10[0] = AutoMace.l.hitResult;
        objectArray9[2] = ClientComponent94.b(objectArray10);
        objectArray9[3] = ((MinecraftClientAccessor)AutoMace.l).getItemUseCooldown();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"charge click queued at %.2f/%.2f, crosshair %s, right click delay %d (the use packet line below is the proof it went out)", (Object)objectArray9, (long)-6032078048833677591L, (long)l4);
        bl = this.D.a();
    
        
        if (bl) {
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray11, (long)-6163190241378526798L, (long)l4);
        }
    
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-5788795308572654498L, (long)l4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean z(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x7FEE77672E82L;
        long l4 = l2 ^ 0x11DF8AA24DEL;
        long l5 = l2 ^ 0x5D279F778B7AL;
        CallSite callSite = ZkmStringPool.a("r", (long)7683952233667879821L, (long)l);
        
        object = this.J.a();
        if (callSite == null) return object;
    
        {
            if (!object) return false;
            object = this.af;
        }
        if (l < 0L) return object;
        if (object) return false;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = this.T;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8044218848771229584L, (long)l);
        if (l < 0L) return object;
        if (!object) return false;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)7495421099794682666L, (long)l) == -1) {
            return false;
        }
        ItemStack itemStack = this.T.getItemBlockingWith();
        
        if (itemStack == null) return false;
    
        {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = itemStack;
            objectArray4[0] = l5;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7633405720476078453L, (long)l) == false) return false;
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
    private boolean b(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (ItemStack)var1_1[1];
        var3_2 = AutoMace.bb ^ var3_2;
        var6_4 = (BlocksAttacks)var2_3.get(DataComponents.BLOCKS_ATTACKS);
        var5_5 = ZkmStringPool.a("r", (long)7535830399380545979L, (long)var3_2);
        
        if (var6_4 == null) {
            return false;
        }
    
        var7_6 = Math.toRadians(this.T.getYHeadRot());
        var9_7 = new Vec3(-Math.sin(var7_6), 0.0, Math.cos(var7_6));
        var10_8 = AutoMace.l.player.position().subtract(this.T.position());
        var11_9 = Math.acos(new Vec3(var10_8.x, 0.0, var10_8.z).normalize().dot(var9_7));
        var13_10 = var6_4.damageReductions().iterator();
        do {
            if (var13_10.hasNext() == false) return (boolean)0;
            var14_11 = (BlocksAttacks.DamageReduction)var13_10.next();
            
            cfr_temp_0 = var11_9 - Math.toRadians(var14_11.horizontalBlockingAngle());
            v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            v2 = var5_5;
            if (var3_2 > 0L) {
                if (v2 == null) return (boolean)v1;
            }
            ** GOTO lbl35
        
            {
                v2 = var5_5;
lbl35:
                // 2 sources

                if (v2 == null) return v5;
            }
            if (v1 > 0) continue;
            return true;
        } while (var5_5 != null);
        return (boolean)0;
    }

    private int f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0xA9AAECF2F29L;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n3);
        objectArray2[2] = n2;
        objectArray2[1] = n;
        objectArray2[0] = itemStack -> itemStack.getItem() instanceof AxeItem;
        return ClientComponent118.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void Q(Object[] var1_1) {
        block25: {
            block26: {
                block24: {
                    block22: {
                        block23: {
                            var2_2 = (ClientComponent8)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            v0 = var3_3 = AutoMace.bb ^ var3_3;
                            var5_4 = v0 ^ 91707104949103L;
                            var7_5 = v0 ^ 103206961377175L;
                            var9_6 = ZkmStringPool.a("r", (long)2663239719912713690L, (long)var3_3);
                            
                            v1 = AutoMace.l;
                            if (var9_6 == null) break block22;
                        
                            {
                                if (v1.player.getMainHandItem().getItem() instanceof AxeItem) break block23;
                            }
                            v4 = new Object[3];
                            v4[2] = var5_4;
                            v4[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickAxe$0(), ()Ljava/lang/String;)((AutoMace)this);
                            v4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Q>";
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)2449809520467013484L, (long)var3_3);
                            return;
                        }
                        v1 = AutoMace.l;
                    }
                    var11_7 = v1.hitResult;
                    
                    if (var9_6 == null) return;
                    if (var11_7 instanceof EntityHitResult) {
                    }
                    ** GOTO lbl44
                
                    var10_8 = (EntityHitResult)var11_7;
                    
                    
                    if (var10_8.getEntity() == this.T) break block24;
                
lbl44:
                    // 2 sources

                    v7 = new Object[3];
                    v7[2] = var5_4;
                    v7[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickAxe$1(), ()Ljava/lang/String;)();
                    v7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Q>";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)2449809520467013484L, (long)var3_3);
                    return;
                
                }
                var11_7 = (KeyBindingAccessor)AutoMace.l.options.keyAttack;
                
                v9 = var11_7;
                if (var3_3 <= 0L) break block25;
            
                {
                    if (v9.getClickCount() == 0) break block26;
                }
                v12 = new Object[2];
                v12[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Q>";
                v12[0] = var7_5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)2691625415911948994L, (long)var3_3);
                return;
            }
            v9 = var11_7;
        }
        
        v9.setClickCount(1);
        var2_2.a(new Object[0]);
        this.af = true;
        this.ab = AutoMace.l.player.tickCount;
        this.ac = this.T.getId();
        v13 = this;
        v14 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Q>";
        v15 = new Object[5];
        v15[0] = AutoMace.l.player.getMainHandItem().getItem();
        v16 = v15;
        v17 = v15;
        v18 = 1;
        v19 = this.T.getItemBlockingWith();
    
        {
            v16[v18] = v19 == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Q>" : this.T.getItemBlockingWith().getItem();
        }
        v17[2] = AutoMace.l.player.getY() - this.T.getY();
        v17[3] = AutoMace.l.player.fallDistance;
        v17[4] = Float.valueOf(AutoMace.l.player.getAttackStrengthScale(0.5f));
        ZkmStringPool.a("\u00fd", (Object)v13, (Object)v14, (Object)v17, (long)2872030633478577531L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void R(Object[] var1_1) {
        block80: {
            block79: {
                block73: {
                    block74: {
                        block78: {
                            block76: {
                                block77: {
                                    block75: {
                                        block72: {
                                            block71: {
                                                block69: {
                                                    block70: {
                                                        block68: {
                                                            block67: {
                                                                block66: {
                                                                    block64: {
                                                                        block65: {
                                                                            var2_2 = (Long)var1_1[0];
                                                                            var4_3 = (ClientComponent8)var1_1[1];
                                                                            v0 = var2_2 = AutoMace.bb ^ var2_2;
                                                                            var5_4 = v0 ^ 69049953771168L;
                                                                            var7_5 = v0 ^ 17654552790840L;
                                                                            var9_6 = v0 ^ 33788548979648L;
                                                                            var11_7 = v0 ^ 35616403939613L;
                                                                            var13_8 = v0 ^ 101312511849023L;
                                                                            var15_9 = ZkmStringPool.a("r", (long)-3412891735290062451L, (long)var2_2);
                                                                            
                                                                            v1 /* !! */  = AutoMace.l.player.getMainHandItem().getItem() instanceof MaceItem;
                                                                            if (var15_9 == null) break block64;
                                                                        
                                                                            {
                                                                                if (v1 /* !! */  != 0) break block65;
                                                                            }
                                                                            v4 = new Object[2];
                                                                            v4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                                                            v4[0] = var9_6;
                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-3382818596971825515L, (long)var2_2);
                                                                            return;
                                                                        }
                                                                        v1 /* !! */  = this.ag;
                                                                    }
                                                                    
                                                                    v5 = var15_9;
                                                                    if (var2_2 >= 0L) {
                                                                        if (v5 == null) break block66;
                                                                    }
                                                                    ** GOTO lbl50
                                                                
                                                                    {
                                                                        if (v1 /* !! */  < 0) break block67;
                                                                    }
                                                                    v8 = new Object[1];
                                                                    v8[0] = var11_7;
                                                                    v1 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-3234464968846122605L, (long)var2_2);
                                                                }
                                                                
                                                                v5 = var15_9;
lbl50:
                                                                // 2 sources

                                                                if (v5 == null) break block68;
                                                                if (v1 /* !! */  != 0) break block67;
                                                            
                                                                v1 /* !! */  = 1;
                                                                break block68;
                                                            }
                                                            v1 /* !! */  = 0;
                                                        }
                                                        var16_10 = v1 /* !! */ ;
                                                        
                                                        v10 = AutoMace.l.player.isFallFlying();
                                                        if (var15_9 == null) break block69;
                                                    
                                                        {
                                                            if (v10 == 0) break block70;
                                                            v10 = var16_10;
                                                            ** if (var2_2 < 0L) goto lbl-1000
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            if (v10 == 0) {
                                                                v15 = new Object[2];
                                                                v15[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                                                v15[0] = var9_6;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-3382818596971825515L, (long)var2_2);
                                                                return;
                                                            } else {
                                                                ** GOTO lbl87
                                                            }
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            break block69;
                                                        }
                                                    }
                                                    
                                                    v10 = this.ag;
                                                
                                                }
                                                
                                                if (var2_2 > 0L) {
                                                    if (v10 < 0) break block71;
                                                }
                                                ** GOTO lbl105
                                            
                                                {
                                                    v10 = AutoMace.l.player.tickCount - this.ag;
lbl105:
                                                    // 2 sources

                                                    if (v10 >= 1) break block71;
                                                }
                                                v19 = new Object[3];
                                                v19[2] = var7_5;
                                                v19[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$0(), ()Ljava/lang/String;)((AutoMace)this);
                                                v19[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-3051123181529162949L, (long)var2_2);
                                                return;
                                            }
                                            v20 = new Object[1];
                                            v20[0] = var5_4;
                                            var17_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-3284547253401650903L, (long)var2_2);
                                            
                                            v21 = ZkmStringPool.a("\u00fd", (Object)var17_11, (long)-3267030551323413900L, (long)var2_2);
                                            if (var15_9 == null) break block72;
                                        
                                            {
                                                v21 = v21 <= true || AutoMace.l.player.getY() <= this.T.getY() ? (Object)true : (Object)false;
                                            }
                                        }
                                        var18_12 = v21;
                                        
                                        v25 = AutoMace.l;
                                        if (var15_9 == null) break block73;
                                    
                                        {
                                            if (!(v25.player.fallDistance <= this.G.a(new Object[0]))) break block74;
                                            if (var2_2 < 0L || var18_12 != false) break block75;
                                        }
                                        var22_13 = var17_11;
                                        var21_14 = this;
                                        v29 = new Object[3];
                                        v29[2] = var7_5;
                                        v29[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$1(dev.boze.client.utils.data.ClientData40 ), ()Ljava/lang/String;)((AutoMace)var21_14, (ClientData40)var22_13);
                                        v29[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-3051123181529162949L, (long)var2_2);
                                        return;
                                    }
                                    
                                    v30 = this;
                                    v31 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                    v32 = new Object[4];
                                    v32[0] = AutoMace.l.player.fallDistance;
                                    v32[1] = this.G.a(new Object[0]);
                                    v32[2] = (int)ZkmStringPool.a("\u00fd", (Object)var17_11, (long)-3267030551323413900L, (long)var2_2);
                                    v33 = v32;
                                    v34 = v32;
                                    v35 = 3;
                                    cfr_temp_0 = AutoMace.l.player.fallDistance - 1.5;
                                    v36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    if (var2_2 < 0L) break block76;
                                    if (v36 <= 0) break block77;
                                    v37 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                                    break block78;
                                
                                }
                                v36 = 13775;
                            }
                            v37 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                        }
                        v33[v35] = v37;
                        ZkmStringPool.a("\u00fd", (Object)v30, (Object)v31, (Object)v34, (long)-3202969995890448084L, (long)var2_2);
                    }
                    v25 = AutoMace.l;
                }
                var20_15 = v25.hitResult;
                
                if (var15_9 == null) return;
                if (var20_15 instanceof EntityHitResult) {
                }
                ** GOTO lbl200
            
                var19_16 = (EntityHitResult)var20_15;
                
                
                if (var19_16.getEntity() == this.T) break block79;
            
lbl200:
                // 2 sources

                v41 = new Object[3];
                v41[2] = var7_5;
                v41[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$2(), ()Ljava/lang/String;)();
                v41[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-3051123181529162949L, (long)var2_2);
                return;
            
            }
            var20_15 = (KeyBindingAccessor)AutoMace.l.options.keyAttack;
            
            if (var2_2 < 0L) return;
            v43 = var20_15;
        
            {
                if (v43.getClickCount() == 0) break block80;
            }
            var23_17 = var20_15;
            v46 = new Object[3];
            v46[2] = var7_5;
            v46[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$clickMace$3(dev.boze.client.mixin.KeyBindingAccessor ), ()Ljava/lang/String;)((KeyBindingAccessor)var23_17);
            v46[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)-3051123181529162949L, (long)var2_2);
            return;
        }
        var20_15.setClickCount(1);
        var4_3.a(new Object[0]);
        this.ab = AutoMace.l.player.tickCount;
        this.ac = this.T.getId();
        v47 = new Object[]{};
        v47[0] = AutoMace.l.player.fallDistance;
        v47[1] = AutoMace.l.player.getY();
        v47[2] = this.T.getY();
        v47[3] = Float.valueOf(AutoMace.l.player.getAttackStrengthScale(0.5f));
        v47[4] = AutoMace.l.player.isSprinting();
        v47[5] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3255155610475744323L, (long)var2_2);
        v47[0] = AutoMace.l.player.isUsingItem();
        v47[0] = AutoMace.l.player.isHandsBusy();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>", (Object)v47, (long)-3202969995890448084L, (long)var2_2);
        v48 = new Object[2];
        v48[1] = var13_8;
        v48[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.R>";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)-3306972949982147430L, (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Vec3 e(Object[] objectArray) {
        int n;
        AutoMace autoMace;
        long l;
        long l2;
        LivingEntity livingEntity;
        block7: {
            block8: {
                livingEntity = (LivingEntity)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = bb ^ l2) ^ 0x21C0803E1040L;
                CallSite callSite = ZkmStringPool.a("r", (long)2854877713093078705L, (long)l2);
                
                autoMace = this;
                if (callSite == null) break block7;
            
                if (autoMace.M.a().booleanValue()) break block8;
                return livingEntity.position();
            }
            autoMace = this;
        }
        
        n = autoMace.B.a() == WindPearlMode.Pearl ? 0 : 0;
    
        int n2 = n;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = n2;
        objectArray2[1] = livingEntity;
        objectArray2[0] = l;
        return ZkmStringPool.a("\u00fd", (Object)this.Q, (Object)objectArray2, (long)2770924840585708919L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void S(Object[] var1_1) {
        block29: {
            block27: {
                block28: {
                    block24: {
                        block25: {
                            block26: {
                                block23: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2 = AutoMace.bb ^ var2_2;
                                    var4_3 = v0 ^ 111879576139951L;
                                    var6_4 = v0 ^ 43926545858177L;
                                    var8_5 = v0 ^ 107847032073318L;
                                    var10_6 = v0 ^ 32004090078927L;
                                    var12_7 = ZkmStringPool.a("r", (long)3530196721232820690L, (long)var2_2);
                                    
                                    v1 /* !! */  = AutoMace.y;
                                    if (var12_7 == null) break block23;
                                    if (v1 /* !! */  == 0) {
                                        return;
                                    }
                                
                                    v3 = new Object[2];
                                    v3[1] = var6_4;
                                    v3[0] = this.T;
                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)3890521301550472655L, (long)var2_2);
                                }
                                var13_8 = v1 /* !! */ ;
                                
                                v4 = this;
                                v5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.S>";
                                v6 = new Object[]{};
                                v6[0] = (int)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)3472542540857705713L, (long)var2_2);
                                v7 = new Object[1];
                                v7[0] = var4_3;
                                v6[1] = ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v7, (long)3675920363742984434L, (long)var2_2);
                                v8 = v6;
                                v9 = v6;
                                v10 = 2;
                                if (var2_2 > 0L) {
                                    v11 = new Object[2];
                                    v11[1] = this.U;
                                    v11[0] = var10_6;
                                    v12 = ZkmStringPool.a("r", (Object)v11, (long)3649484173043733809L, (long)var2_2);
                                    if (var12_7 == null) break block24;
                                }
                                ** GOTO lbl56
                            
                                {
                                    v8[v10] = v12;
                                    v8 = v9;
                                    v9 = v9;
                                    v10 = 3;
lbl56:
                                    // 2 sources

                                    v15 = var13_8;
                                    if (var2_2 < 0L) break block25;
                                    if (v15 == 0) break block26;
                                }
                                v16 = new Object[2];
                                v16[1] = this.T.position();
                                v16[0] = var10_6;
                                v12 = ZkmStringPool.a("r", (Object)v16, (long)3649484173043733809L, (long)var2_2);
                                break block24;
                            }
                            v15 = 8138;
                        }
                        v12 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.S>";
                    }
                    
                    v8[v10] = v12;
                    v17 = v9;
                    v18 = v9;
                    v19 = 4;
                    if (var13_8 == 0) break block27;
                
                    {
                        v23 = this.U;
                        if (var12_7 == null) break block28;
                        if (v23 == null) break block27;
                    }
                    v23 = this.U;
                }
                v24 = v23.distanceTo(this.T.position());
                break block29;
            }
            v24 = NaN;
        }
        
        if (var2_2 >= 0L) {
            v17[v19] = v24;
            v17 = v18;
            v18 = v18;
            v19 = 5;
            v24 = var13_8 != 0 ? (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)3474315714141576355L, (long)var2_2) : NaN;
        }
    
        
        if (var2_2 >= 0L) {
            v17[v19] = v24;
            v17 = v18;
            v18 = v18;
            v19 = 0;
            v24 = var13_8 != 0 ? this.T.position().subtract(AutoMace.l.player.position()).horizontalDistance() : NaN;
        }
    
        v17[v19] = v24;
        v27 = new Object[1];
        v27[0] = var8_5;
        v18[0] = (boolean)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v27, (long)3469858121339076657L, (long)var2_2);
        ZkmStringPool.a("\u00fd", (Object)v4, (Object)v5, (Object)v18, (long)3734607758046579059L, (long)var2_2);
    }

    private ClientComponent11 b(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x74A0151DA26CL;
        Vec3 vec3 = AutoMace.l.player.getEyePosition().add(AutoMace.l.player.getDeltaMovement());
        Vec3 vec32 = livingEntity.position().subtract(livingEntity.xo, livingEntity.yo, livingEntity.zo);
        Vec3 vec33 = livingEntity.getBoundingBox().getCenter().add(vec32);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = vec33;
        objectArray2[0] = vec3;
        float[] fArray = ClientComponent102.b(objectArray2);
        return new ClientComponent11(fArray[0], fArray[1]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(LivingEntity livingEntity) {
        boolean bl;
        CallSite callSite;
        long l;
        block17: {
            AutoMace autoMace;
            long l2;
            block15: {
                block16: {
                    long l3 = l = bb ^ 0x5FD1672B719FL;
                    long l4 = l3 ^ 0x15C95C5DB059L;
                    l2 = l3 ^ 0x1BFCD2E5E17L;
                    callSite = ZkmStringPool.a("r", (long)-133431177852717302L, (long)l);
                    
                    autoMace = this;
                    if (callSite == null) break block15;
                
                    {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l4;
                        objectArray[0] = livingEntity;
                        if (ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray, (long)-349632908409613545L, (long)l) != false) break block16;
                        return false;
                    }
                }
                autoMace = this;
            }
            
            if (autoMace.S == AcquireLaunchMode.Strike) {
                return true;
            }
        
            
            bl = livingEntity.isInWater();
            if (callSite == null) break block17;
        
            {
                if (bl) return false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = livingEntity;
            objectArray[0] = l2;
            bl = ClientComponent151.a(objectArray);
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean q(Object[] objectArray) {
        boolean bl;
        LivingEntity livingEntity;
        CallSite callSite;
        long l;
        long l2;
        LivingEntity livingEntity2;
        block13: {
            block12: {
                livingEntity2 = (LivingEntity)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = bb ^ l2) ^ 0x362086B52B7CL;
                callSite = ZkmStringPool.a("r", (long)-4093497285420823009L, (long)l2);
                
                livingEntity = livingEntity2;
                if (callSite == null) break block12;
                if (livingEntity == null) return false;
            
                livingEntity = livingEntity2;
            }
            
            if (l2 <= 0L || callSite == null) break block13;
        
            {
                if (!livingEntity.isAlive()) return false;
            }
            livingEntity = livingEntity2;
        }
        
        if (livingEntity.level() != AutoMace.l.level) return false;
    
        {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = livingEntity2;
            objectArray2[0] = l;
            bl = this.N.b(objectArray2);
            if (callSite == null) return bl;
        }
        if (!bl) return false;
        return true;
    }

    private int g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x3F3A69EAE58DL;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n3);
        objectArray2[2] = n2;
        objectArray2[1] = n;
        objectArray2[0] = itemStack -> itemStack.getItem() instanceof MaceItem;
        return ClientComponent118.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void T(Object[] objectArray) {
        block5: {
            CallSite callSite;
            long l;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                long l4 = l3 ^ 0x5C13DAFC9F75L;
                long l5 = l3 ^ 0x1032BB375A93L;
                l = l3 ^ 0x2D2B2ABF0E04L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3137230071756947108L, (long)l2);
                CallSite callSite2 = ZkmStringPool.a("r", (long)-3163853898718749384L, (long)l2);
                
                if (callSite2 == null) break block5;
            
                {
                    if (callSite != -1) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.T>";
                objectArray3[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3046523792783199712L, (long)l2);
                return;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l;
            objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.T>";
            objectArray4[0] = (int)callSite;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-3065322562843157305L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void U(Object[] objectArray) {
        AutoMace autoMace;
        Object object;
        long l;
        long l2;
        block30: {
            CallSite callSite;
            block29: {
                Object object2;
                long l3;
                String string;
                block31: {
                    Module module;
                    block27: {
                        block28: {
                            int n;
                            block25: {
                                long l4;
                                int n2;
                                block26: {
                                    n2 = (Integer)objectArray[0];
                                    string = (String)objectArray[1];
                                    l2 = (Long)objectArray[2];
                                    long l5 = l2 = bb ^ l2;
                                    l3 = l5 ^ 0x66A0EC6584C5L;
                                    l4 = l5 ^ 0x2BED1B82F213L;
                                    l = l5 ^ 0x2A8AC17B31C2L;
                                    callSite = ZkmStringPool.a("r", (long)6007678357709773424L, (long)l2);
                                    
                                    n = n2;
                                    if (callSite == null) break block25;
                                
                                    {
                                        if (n != -1) break block26;
                                        return;
                                    }
                                }
                                
                                Object[] objectArray2 = new Object[4];
                                objectArray2[3] = n2;
                                objectArray2[2] = l4;
                                objectArray2[1] = 49;
                                objectArray2[0] = this;
                                n = ClientComponent124.a(objectArray2) ? 1 : 0;
                            
                            }
                            
                            if (n != 0) {
                                this.Y = 0;
                                return;
                            }
                        
                            module = ClientComponent124.a(new Object[0]);
                            
                            if (callSite == null) break block27;
                        
                            {
                                if (module != null) break block28;
                            }
                            object2 = "no owner";
                            break block31;
                        }
                        module = ClientComponent124.a(new Object[0]);
                    }
                    object2 = ZkmStringPool.a("\u00fd", (Object)module, (long)5954367134734188738L, (long)l2);
                }
                object = object2;
                
                Object object3 = object;
                String string2 = string;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l3;
                objectArray3[1] = () -> AutoMace.lambda$select$0(string2, (String)object3);
                objectArray3[0] = "hotbar refused for the " + string;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6220963190050789574L, (long)l2);
                autoMace = this;
                if (callSite == null) break block29;
            
                {
                    if (++autoMace.Y <= 3) return;
                }
                autoMace = this;
            }
            
            if (callSite == null) break block30;
        
            {
                if (autoMace.S != AcquireLaunchMode.Strike) return;
            }
            autoMace = this;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = "hotbar held by " + (String)object;
        ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)objectArray4, (long)5901460651208970087L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean A(Object[] objectArray) {
        float f;
        block9: {
            float f2;
            CallSite callSite;
            long l;
            block10: {
                block8: {
                    ClientComponent11 clientComponent11;
                    block7: {
                        l = (Long)objectArray[0];
                        l = bb ^ l;
                        callSite = ZkmStringPool.a("r", (long)-8984447650953360769L, (long)l);
                        
                        clientComponent11 = GhostRotations.x.O;
                        if (callSite == null) break block7;
                    
                        {
                            if (clientComponent11 == null) break block8;
                        }
                        clientComponent11 = GhostRotations.x.O;
                    }
                    f2 = clientComponent11.b(new Object[0]);
                    break block10;
                }
                f2 = AutoMace.l.player.getXRot();
            }
            float f3 = f2;
            
            float f4 = f3 - 89.5f;
            f = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
            if (callSite == null) return (boolean)f;
            if (f < 0) break block9;
        
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    private void V(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0xCF117ABD46L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)-4961157727377004218L, (long)l)), string, GuiIcon.WARNING, YellowRedMode.Yellow);
        ClientComponent145.a(objectArray2);
    }

    private void W(Object[] objectArray) {
        AcquireLaunchMode acquireLaunchMode = (AcquireLaunchMode)((Object)objectArray[0]);
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        l = bb ^ l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.W>", (Object)new Object[]{this.S, acquireLaunchMode, string}, (long)-3551488190547676138L, (long)l);
        this.S = acquireLaunchMode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String c(Object[] objectArray) {
        int n;
        long l;
        int n2;
        block11: {
            block12: {
                String string;
                String string2;
                n2 = (Integer)objectArray[0];
                int n3 = (Integer)objectArray[1];
                int n4 = (Integer)objectArray[2];
                l = ((long)n2 << 48 | (long)n3 << 48 >>> 16 | (long)n4 << 32 >>> 32) ^ bb;
                CallSite callSite = ZkmStringPool.a("r", (long)2942204198920036859L, (long)l);
                
                n = AutoMace.l.player.isUsingItem();
                if (callSite == null) break block11;
            
                {
                    if (n == 0) break block12;
                    string2 = String.valueOf(AutoMace.l.player.getUseItem().getItem());
                    string = AutoMace.l.player.getUsedItemHand() == InteractionHand.MAIN_HAND ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>";
                }
                int n5 = AutoMace.l.player.getTicksUsingItem();
                String string3 = string;
                String string4 = string2;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>" + n5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>";
            }
            n = AutoMace.l.gameMode.isDestroying();
        }
        
        if (n2 < 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>";
        if (n == 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>";
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.c>";
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String d(Object[] objectArray) {
        String string;
        LivingEntity livingEntity2;
        long l;
        block29: {
            boolean bl;
            block27: {
                long l2;
                block28: {
                    CallSite callSite;
                    block25: {
                        block26: {
                            LivingEntity livingEntity3;
                            block23: {
                                block24: {
                                    l = (Long)objectArray[0];
                                    long l3 = l = bb ^ l;
                                    l2 = l3 ^ 0xE1747E3A056L;
                                    long l4 = l3 ^ 0x35E7C33A4CBFL;
                                    Object[] objectArray2 = new Object[3];
                                    objectArray2[2] = livingEntity -> true;
                                    objectArray2[1] = (double)this.L.a(new Object[0]);
                                    objectArray2[0] = l4;
                                    livingEntity2 = this.N.b(objectArray2);
                                    callSite = ZkmStringPool.a("r", (long)28423081847261515L, (long)l);
                                    
                                    livingEntity3 = livingEntity2;
                                    if (callSite == null) break block23;
                                
                                    {
                                        if (livingEntity3 != null) break block24;
                                    }
                                    return String.format(Locale.ROOT, "the Targets filter accepted nothing within %.0f blocks", this.L.a(new Object[0]));
                                }
                                livingEntity3 = livingEntity2;
                            }
                            
                            bl = livingEntity3.isInWater();
                            if (callSite == null) break block25;
                        
                            {
                                if (!bl) break block26;
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = livingEntity2;
                                objectArray3[0] = l2;
                                if (ClientComponent151.a(objectArray3)) break block26;
                            }
                            string = "it is in water and the sight line is blocked";
                            break block29;
                        }
                        bl = livingEntity2.isInWater();
                    }
                    
                    if (callSite == null) break block27;
                
                    {
                        if (!bl) break block28;
                    }
                    string = "it is in water";
                    break block29;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = livingEntity2;
                objectArray4[0] = l2;
                bl = ClientComponent151.a(objectArray4);
            }
            
            string = !bl ? "the sight line is blocked" : "it moved out of the filter between the two scans";
        
        }
        String string2 = string;
        return String.format(Locale.ROOT, "nearest accepted is %s at %.1fb, dropped because %s", ZkmStringPool.a("\u00fd", (Object)livingEntity2.getName(), (long)157788906975528711L, (long)l), livingEntity2.position().distanceTo(AutoMace.l.player.position()), string2);
    }

    private double d(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        return livingEntity.position().subtract(livingEntity.xo, livingEntity.yo, livingEntity.zo).horizontalDistance();
    }

    private static String a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Vec3 vec3 = (Vec3)objectArray[1];
        return String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.a>", vec3.x, vec3.y, vec3.z);
    }

    private void X(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x17981C2615B4L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$note$0(java.lang.String ), ()Ljava/lang/String;)((String)string);
        objectArray2[0] = string;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4097083552477115977L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void Y(Object[] objectArray) {
        long l;
        Supplier supplier;
        String string;
        block13: {
            Object object;
            AutoMace autoMace;
            block14: {
                block15: {
                    int n;
                    block12: {
                        CallSite callSite;
                        block11: {
                            string = (String)objectArray[0];
                            supplier = (Supplier)objectArray[1];
                            l = (Long)objectArray[2];
                            l = bb ^ l;
                            callSite = ZkmStringPool.a("r", (long)6833913571709605881L, (long)l);
                            
                            n = y;
                            if (callSite == null) break block11;
                            if (n == 0) {
                                return;
                            }
                        
                            n = string.equals(this.Z);
                        }
                        
                        if (callSite == null) break block12;
                    
                        {
                            if (n == 0) break block13;
                            ++this.aa;
                            autoMace = this;
                            object = callSite;
                            if (l < 0L) break block14;
                            if (object == null) break block15;
                        }
                        n = autoMace.aa % 0;
                    }
                    if (n != 0) return;
                    autoMace = this;
                }
                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Y>";
            }
            ZkmStringPool.a("\u00fd", (Object)autoMace, (Object)object, (Object)new Object[]{supplier.get(), this.aa}, (long)6771385109060036440L, (long)l);
            return;
        }
        this.Z = string;
        this.aa = 1;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mb.Y>", (Object)new Object[]{supplier.get()}, (long)6771385109060036440L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(String string, Object[] objectArray) {
        block5: {
            long l = bb ^ 0x2077557872E2L;
            
            if (!y) return;
        
            if (AutoMace.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray);
        int n = AutoMace.l.player.tickCount;
        String string3 = this.c;
        System.out.println("[" + string3 + " @" + n + "] " + string2);
    }

    private static /* synthetic */ String lambda$select$0(String string, String string2) {
        int n = ClientComponent124.a(new Object[0]);
        String string3 = string2;
        String string4 = string;
        return "hotbar refused for the " + string4 + ": " + string3 + " holds it, priority " + n + " over 49";
    }

    private static /* synthetic */ String lambda$clickMace$3(KeyBindingAccessor keyBindingAccessor) {
        return "smash waiting: the attack key already has " + keyBindingAccessor.getClickCount() + " queued clicks";
    }

    private static /* synthetic */ String lambda$clickMace$2() {
        long l = bb ^ 0x1881F3245277L;
        long l2 = l ^ 0x4228D0750BA7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = AutoMace.l.hitResult;
        return "smash waiting: crosshair on " + ClientComponent94.b(objectArray);
    }

    private /* synthetic */ String lambda$clickMace$1(ClientData40 clientData40) {
        long l = bb ^ 0x3CAD8CDE0191L;
        return String.format(Locale.ROOT, "smash waiting: fall distance %.2f is not past MinFall %.2f, the fall has %dt left", AutoMace.l.player.fallDistance, this.G.a(new Object[0]), (int)ZkmStringPool.a("\u00fd", (Object)clientData40, (long)-8349600619623174915L, (long)l));
    }

    private /* synthetic */ String lambda$clickMace$0() {
        return "smash waiting: " + (AutoMace.l.player.tickCount - this.ag) + "t since the chestplate click, need 1";
    }

    private static /* synthetic */ String lambda$clickAxe$1() {
        long l = bb ^ 0x7C14AD6E975CL;
        long l2 = l ^ 0x26BD8E3FCE8CL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = AutoMace.l.hitResult;
        return "axe waiting: crosshair on " + ClientComponent94.b(objectArray);
    }

    private /* synthetic */ String lambda$clickAxe$0() {
        long l = bb ^ 0x6ACC18683C7L;
        long l2 = l ^ 0x3247753D485DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return "axe waiting: hand holds " + String.valueOf(AutoMace.l.player.getMainHandItem().getItem()) + ", want the axe in slot " + (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1070265091416438261L, (long)l);
    }

    private /* synthetic */ String lambda$tickAcquire$2(double d, Vec3 vec3) {
        long l = bb ^ 0x76CFE070D6E9L;
        return String.format(Locale.ROOT, "wind waiting: target is outside Radius (%.2f > %.2f; they are %.2fb away now, moving %.3f b/t, the %dt lead puts them %.2fb from there)", d, this.C.a(new Object[0]), this.T.position().subtract(AutoMace.l.player.position()).horizontalDistance(), (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.T}, (long)6456231807537394957L, (long)l), Math.min(20, 20), vec3.distanceTo(this.T.position()));
    }

    private static /* synthetic */ String lambda$onInteract$1() {
        return "click skipped: " + AutoMace.l.gui.screen().getClass().getSimpleName() + " is open, vanilla input is suppressed";
    }

    private /* synthetic */ String lambda$onInteract$0() {
        long l = bb ^ 0x6DCBBE7AC441L;
        long l2 = l ^ 0x111ADD31EA63L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 48);
        int n3 = (int)(l2 << 32 >>> 32);
        Object[] objectArray = new Object[3];
        objectArray[2] = n3;
        objectArray[1] = (int)((char)n2);
        objectArray[0] = (int)((short)n);
        return "click skipped: " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5265916798895420680L, (long)l));
    }

    private static /* synthetic */ boolean lambda$onHandleInput$0(ItemStack itemStack) {
        boolean bl;
        long l = bb ^ 0x3B59979E2921L;
        
        bl = itemStack.getItem() == Items.WIND_CHARGE;
    
        return bl;
    }

    static {
        bb = 27683665381708L;
        fb = new HashMap(13);
        x = new AutoMace();
        y = false;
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

