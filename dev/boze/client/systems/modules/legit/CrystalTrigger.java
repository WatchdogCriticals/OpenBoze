/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent111;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CrystalTrigger
extends Module {
    public static final CrystalTrigger x;
    private final ValueSetting9 y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ModeOption E;
    private final Value0Setting F;
    private final ToggleOption G;
    private final ValueSetting9 H;
    private final Value0Setting I;
    private final RangeSliderOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ModeOption M;
    private final Value0Setting N;
    private final ToggleOption O;
    private final ValueSetting9 P;
    private final Value0Setting Q;
    private final RangeSliderOption R;
    private KeybindSetting S;
    private final ToggleOption T;
    private final SliderOption U;
    private final ToggleOption V;
    private final SliderOption W;
    private final SliderOption X;
    private final ToggleOption Y;
    private final ToggleOption Z;
    private final TargetComponent1 aa;
    private float ab;
    private final DoubleState ac;
    private final DoubleState ad;
    private final ClientComponent111 ae;
    private boolean af;
    private LongState16 ag;
    private long ah;
    private long ai;
    private LongState16 aj;
    private long ak;
    private LongState16 al;
    private long am;
    private LongState16 an;
    private LongState16 ao;
    private long ap;
    private final ConcurrentHashMap aq;
    private boolean ar;
    private static final long bb;
    private static final Map fb;

    public CrystalTrigger() {
        long l;
        long l2 = l = bb ^ 0x74FEB6126A3EL;
        long l3 = l2 ^ 0x1B1141E89420L;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x282F739BAD0EL;
        long l6 = l2 ^ 0x14F1D0B1CF1EL;
        long l7 = l2 ^ 0xFEF8A213F0EL;
        long l8 = l2 ^ 0x567AC16CB671L;
        long l9 = l2 ^ 0x7F1B87287131L;
        long l10 = l2 ^ 0x3D5EA51BAA21L;
        super("CrystalTrigger", "Automatically left-and-right clicks for crystal pvp", HudGraphMode.Legit, l10);
        this.y = new ValueSetting9("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new ToggleOption("AutoSwap", true, "Automatically swap");
        this.A = new ToggleOption("CrystalOnly", false, "Only break/place when holding a crystal", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x1D977809ED36L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1608022622756529217L, (long)l);
                    
                    bl = this.z.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.B = new ToggleOption("Break", true, "Break crystals (left click on crystals)");
        this.C = new ToggleOption("OnlyOwn", false, l9, "Only break crystals that you placed", (OptionBase)this.B);
        this.D = new ToggleOption("OnlyWhenHolding", false, l9, "Only break when holding right click", (OptionBase)this.B);
        this.E = new ModeOption("BreakClicking", VanillaDynamicMode.Normal, "Break (left) click mode", l7, (OptionBase)this.B);
        ToggleOption toggleOption = this.B;
        String string = "Left clicks per second";
        int n2 = 1;
        int n3 = 20;
        int n4 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.F = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.G = new ToggleOption("Limit", false, l9, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (OptionBase)this.B);
        this.H = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x7C23FA7170AFL;
            
            bl = this.E.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l8, this.B);
        toggleOption = this.B;
        string = "Delay after swapping to break";
        n2 = 1;
        n3 = 20;
        n4 = 0;
        nArray = new int[]{4, 6};
        string2 = "SwapDelay";
        this.I = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.J = new RangeSliderOption("ReactionTime", new double[]{1.0, 3.0}, 0.0, l5, 10.0, 0.01, "Reaction time in ticks for break target changes", this.B);
        this.K = new ToggleOption("Place", true, "Place crystals (right click on obsidian)");
        this.L = new ToggleOption("OnlyWhenHolding", false, l9, "Only place when holding right click", (OptionBase)this.K);
        this.M = new ModeOption("PlaceClicking", VanillaDynamicMode.Normal, "Place (right) click mode", l7, (OptionBase)this.K);
        toggleOption = this.K;
        string = "Right clicks per second";
        n2 = 1;
        n3 = 20;
        n4 = 1;
        nArray = new int[]{4, 8};
        string2 = "CPS";
        this.N = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.O = new ToggleOption("Limit", false, l9, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (OptionBase)this.K);
        this.P = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0xC294D6241BBL;
            
            bl = this.M.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l8, this.K);
        toggleOption = this.K;
        string = "Delay after swapping to place";
        n2 = 1;
        n3 = 20;
        n4 = 0;
        nArray = new int[]{2, 5};
        string2 = "SwapDelay";
        this.Q = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.R = new RangeSliderOption("ReactionTime", new double[]{1.0, 3.0}, 0.0, l5, 10.0, 0.01, "Reaction time in ticks for place target changes", this.K);
        this.S = new KeybindSetting("Obsidian", ClientComponent113.a(new Object[0]), "Place obsidian");
        this.T = new ToggleOption("AntiSuicide", true, "Don't break/place crystals if you'll die");
        this.U = new SliderOption("MaxSelfDmg", 20.0, 0.0, 36.0, 0.01, "Max self damage to break/place");
        this.V = new ToggleOption("Targeting", false, "Do targeting");
        this.W = new SliderOption("BreakMinDmg", 2.0, 0.0, 20.0, 0.01, "Min damage to break crystals", this.V::a);
        this.X = new SliderOption("PlaceMinDmg", 4.0, 0.0, 20.0, 0.01, "Min damage to place crystals", this.V::a);
        this.Y = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.Z = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.aa = new TargetComponent1();
        this.ab = 0.0f;
        this.ac = new DoubleState(this.E, this.F, this.G, this.H, l6);
        this.ad = new DoubleState(this.M, this.N, this.O, this.P, l6);
        this.ae = new ClientComponent111();
        this.af = false;
        this.ag = new LongState16();
        this.ah = 0L;
        this.ai = 0L;
        this.aj = new LongState16();
        this.ak = 0L;
        this.al = new LongState16();
        this.am = 0L;
        this.an = new LongState16();
        this.ao = new LongState16();
        this.ap = 0L;
        this.aq = new ConcurrentHashMap();
        this.ar = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        Object object;
        Packet packet;
        CallSite callSite;
        long l;
        block10: {
            l = bb ^ 0x4D164DF71CAL;
            callSite = ZkmStringPool.a("r", (long)8454169884007892803L, (long)l);
            if (this.C.a() == false) return;
            Packet packet2 = moduleState11.c;
            
            packet = packet2;
            if (callSite == false) break block10;
        
            {
                if (!(packet instanceof ServerboundUseItemOnPacket)) return;
            }
            packet = packet2;
        }
        ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
        
        object = CrystalTrigger.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)8563960534186311990L, (long)l)).getItem();
        if (callSite == false) return;
    
        {
            if (object != Items.END_CRYSTAL) return;
        }
        object = this.aq.put(ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)8466135360095807930L, (long)l).getBlockPos(), System.currentTimeMillis());
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            boolean bl;
            block6: {
                long l = bb ^ 0x14BE12249E48L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7290994812966967103L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                
                bl = this.C.a();
                if (callSite == false) break block5;
                if (bl) break block6;
            
                return;
            }
            bl = this.aq.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l2 = bb ^ 0x8CC2CD56BCBL;
                        CallSite callSite = ZkmStringPool.a("r", (long)7797210432960959903L, (long)l2);
                        
                        long l3 = System.currentTimeMillis() - (Long)entry.getValue() - 10000L;
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (callSite != false) break block2;
                        if (l <= 0) break block3;
                    
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.ab = 0.0f;
        this.ar = true;
        this.af = false;
        this.ah = (long)this.I.g(new Object[0]) * 0L;
        this.ai = (long)this.Q.g(new Object[0]) * 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        block14: {
            CrystalTrigger crystalTrigger;
            int n;
            long l;
            block13: {
                l = bb ^ 0x405DC5E1978L;
                CallSite callSite = ZkmStringPool.a("r", (long)2199530518017533740L, (long)l);
                
                if (keyRepeatState.g != PressRepeatMode.Press) {
                    return;
                }
            
                
                n = this.S.a(new Object[0]).c(new Object[0]);
                if (callSite != false) break block13;
            
                {
                    if (n == 0) break block14;
                    n = this.S.a(new Object[0]).a(new Object[0]);
                }
            }
            
            if (n != keyRepeatState.d) break block14;
            this.af = true;
            crystalTrigger = this;
        
            crystalTrigger.ao.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState moduleState) {
        block14: {
            CrystalTrigger crystalTrigger;
            int n;
            long l;
            block13: {
                l = bb ^ 0x3DBFE5CCE2E8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1841682143390264223L, (long)l);
                
                if (moduleState.f != PressRepeatMode.Press) {
                    return;
                }
            
                
                n = this.S.a(new Object[0]).c(new Object[0]);
                if (callSite == false) break block13;
            
                {
                    if (n != 0) break block14;
                    n = this.S.a(new Object[0]).a(new Object[0]);
                }
            }
            
            if (n != moduleState.d) break block14;
            this.af = true;
            crystalTrigger = this;
        
            crystalTrigger.ao.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=51)
    public void a(ModuleState4 moduleState4) {
        block13: {
            float f;
            CallSite callSite;
            long l;
            block12: {
                l = bb ^ 0x243A2FB7150CL;
                callSite = ZkmStringPool.a("r", (long)1365273921044736856L, (long)l);
                
                float f2 = this.ab - 0.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite != false) break block12;
            
                {
                    if (f <= 0) break block13;
                }
                f = (float)moduleState4.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d2;
                block16: {
                    double d3;
                    double d4;
                    double d5;
                    block14: {
                        block15: {
                            d2 = (double)(this.ab * this.y.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.ab * this.y.a(new Object[0]).floatValue()) * Math.random();
                            
                            double d6 = Math.random() - 0.5;
                            d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                            if (callSite != false) break block14;
                            if (d5 <= 0) break block15;
                        
                            d2 *= -1.0;
                        }
                        
                        double d7 = Math.random() - 0.5;
                        d5 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                    
                    }
                    
                    if (d5 <= 0) break block16;
                    d4 = d;
                    d3 = -1.0;
                
                    d = d4 * d3;
                }
                moduleState4.d += d2;
                moduleState4.e += d;
                moduleState4.b(new Object[]{true});
                this.ab = 0.0f;
            }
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
    public void a(SingletonHolder2 var1_1) {
        block40: {
            block39: {
                var2_2 = CrystalTrigger.bb ^ 28593975959700L;
                var4_3 = var2_2 ^ 20769730059471L;
                var6_4 = ZkmStringPool.a("r", (long)-6383197856797729088L, (long)var2_2);
                
                if (!this.z.a().booleanValue()) {
                    return;
                }
            
                var7_5 = null;
                
                if (!this.af) break block39;
            
                var7_5 = Items.OBSIDIAN;
                break block40;
            }
            
            if (this.K.a() == false) return;
        
            {
                if (CrystalTrigger.l.hitResult == null) return;
            }
            var9_6 = CrystalTrigger.l.hitResult;
            
            v5 = var9_6;
        
            {
                if (v5 instanceof BlockHitResult == false) return;
            }
            var8_7 = (BlockHitResult)var9_6;
            
            v8 = CrystalTrigger.l.level.getBlockState(var8_7.getBlockPos()).getBlock();
            v9 = Blocks.OBSIDIAN;
        
            {
                if (v8 == v9) ** GOTO lbl56
            }
            
            if (CrystalTrigger.l.level.getBlockState(var8_7.getBlockPos()).getBlock() != Blocks.BEDROCK) return;
lbl56:
            // 2 sources

            v12 = new Object[2];
            v12[1] = var8_7.getBlockPos();
            v12[0] = var4_3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-6567910973767614598L, (long)var2_2) == false) return;
        
            var7_5 = Items.END_CRYSTAL;
        }
        
        v14 = CrystalTrigger.l.player.getMainHandItem().getItem();
        v15 = var7_5;
    
        {
            if (v14 == v15) return;
        }
        if (CrystalTrigger.l.player.getOffhandItem().getItem() == var7_5) {
            return;
        }
        var8_8 = 0;
        while (var8_8 < 9) {
            
            v18 = CrystalTrigger.l;
        
            {
                if (v18.player.getInventory().getItem(var8_8).getItem() != var7_5) ** GOTO lbl95
            }
            
            ((KeyBindingAccessor)CrystalTrigger.l.options.keyHotbarSlots[var8_8]).setClickCount(1);
            this.ag.a(new Object[0]);
            this.ah = (long)this.I.g(new Object[0]) * 50L;
            this.ai = (long)this.Q.g(new Object[0]) * 50L;
            return;
lbl95:
            // 1 sources

            ++var8_8;
        
        }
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
        long l2;
        block109: {
            boolean bl2;
            boolean bl3;
            boolean bl4;
            block111: {
                block108: {
                    CallSite callSite;
                    boolean bl5;
                    boolean bl6;
                    boolean bl7;
                    long l3;
                    long l4;
                    block110: {
                        block107: {
                            CallSite callSite2;
                            boolean bl8;
                            boolean bl9;
                            long l5;
                            block106: {
                                block103: {
                                    CrystalTrigger crystalTrigger;
                                    long l6;
                                    block105: {
                                        block104: {
                                            block102: {
                                                boolean bl10;
                                                Screen screen;
                                                long l7;
                                                block101: {
                                                    boolean bl11;
                                                    long l8 = l2 = bb ^ 0xA7286FB5AE3L;
                                                    long l9 = l8 ^ 0x6BA12DE61DD4L;
                                                    l5 = l8 ^ 0x3815B660FFF4L;
                                                    l = l8 ^ 0x5917CF993DCAL;
                                                    l4 = l8 ^ 0x4693D68F68D5L;
                                                    l7 = l8 ^ 0x1D132C95352AL;
                                                    l6 = l8 ^ 0x6C5AF6BEED75L;
                                                    l3 = l8 ^ 0x2BC554D60D55L;
                                                    CallSite callSite3 = ZkmStringPool.a("r", (long)6709592882110899383L, (long)l2);
                                                    
                                                    Object[] objectArray = new Object[2];
                                                    objectArray[1] = l9;
                                                    objectArray[0] = SequentialVanillaMode.Vanilla;
                                                    if (clientComponent8.a(objectArray)) {
                                                        return;
                                                    }
                                                
                                                    
                                                    bl11 = this.ar;
                                                
                                                    
                                                    if (!bl11) break block101;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l7;
                                                    this.ac.a(objectArray);
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l7;
                                                    this.ad.a(objectArray2);
                                                    CrystalTrigger crystalTrigger2 = this;
                                                
                                                    crystalTrigger2.ar = false;
                                                }
                                                
                                                screen = CrystalTrigger.l.gui.screen();
                                            
                                                {
                                                    if (screen == null) break block102;
                                                }
                                                
                                                bl10 = CrystalTrigger.l.gui.screen() instanceof ClickGuiScreen;
                                            
                                                {
                                                    if (bl10) break block102;
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l7;
                                                this.ac.a(objectArray);
                                                Object[] objectArray3 = new Object[1];
                                                objectArray3[0] = l7;
                                                this.ad.a(objectArray3);
                                                return;
                                            }
                                            
                                            
                                            if (!this.af) break block103;
                                        
                                        
                                            {
                                                CrystalTrigger crystalTrigger3 = this;
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = 1000.0;
                                                objectArray[0] = l3;
                                                if (!crystalTrigger3.ao.a(objectArray)) break block104;
                                            }
                                            this.af = false;
                                            break block103;
                                        }
                                        HitResult hitResult = CrystalTrigger.l.hitResult;
                                        
                                        if (!(hitResult instanceof BlockHitResult)) break block105;
                                    
                                        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                                        
                                        
                                        if (CrystalTrigger.l.level.getBlockState(blockHitResult.getBlockPos()).getBlock() != Blocks.OBSIDIAN) break block105;
                                    
                                        this.af = false;
                                        return;
                                    
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = (double)this.ai;
                                    objectArray[0] = l3;
                                    
                                    if (!this.ag.a(objectArray)) {
                                        return;
                                    }
                                
                                    
                                    
                                    if (CrystalTrigger.l.player.isUsingItem()) return;
                                
                                
                                    {
                                        crystalTrigger = this;
                                    }
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l6;
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)crystalTrigger, (Object)objectArray4, (long)6753513414712590682L, (long)l2) == false) return;
                                    Object[] objectArray5 = new Object[5];
                                    objectArray5[4] = false;
                                    objectArray5[3] = clientComponent8;
                                    objectArray5[2] = l;
                                    objectArray5[1] = this.ad;
                                    objectArray5[0] = CrystalTrigger.l.options.keyUse;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)6907627924613324779L, (long)l2);
                                    this.an.a(new Object[0]);
                                    CrystalTrigger crystalTrigger4 = this;
                                
                                    crystalTrigger4.ap = (long)(Math.random() * 250.0 + 250.0);
                                    return;
                                }
                                
                                
                                if (this.z.a().booleanValue()) break block106;
                            
                            
                                {
                                    boolean bl12 = this.A.a();
                                    if (!bl12) break block106;
                                }
                                if (CrystalTrigger.l.player.getMainHandItem().getItem() != Items.END_CRYSTAL) {
                                    if (CrystalTrigger.l.player.getOffhandItem().getItem() != Items.END_CRYSTAL) {
                                        return;
                                    }
                                }
                            }
                            
                            
                            if (!this.B.a().booleanValue()) break block107;
                        
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (double)this.ah;
                            objectArray[0] = l3;
                            bl9 = this.ag.a(objectArray);
                        
                            
                            
                            if (!bl9) break block107;
                        
                            bl8 = CrystalTrigger.l.gameMode.isDestroying();
                        
                            
                            
                            if (bl8) break block107;
                        
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l5;
                            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6643943574526599004L, (long)l2);
                        
                            
                            if (callSite2 == false) break block107;
                        
                            bl7 = true;
                            break block110;
                        }
                        bl7 = false;
                    }
                    bl4 = bl7;
                    
                    bl6 = this.K.a();
                
                    {
                        if (!bl6) break block108;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)this.ai;
                    objectArray[0] = l3;
                    boolean bl13 = this.ag.a(objectArray);
                    
                    
                    if (!bl13) break block108;
                
                    bl5 = CrystalTrigger.l.player.isUsingItem();
                
                    
                    
                    if (bl5) break block108;
                
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l4;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)6883748305996765312L, (long)l2);
                
                    
                    if (callSite == false) break block108;
                
                    bl3 = true;
                    break block111;
                }
                bl3 = false;
            }
            bl = bl3;
            
            bl2 = bl4;
        
            {
                if (!bl2) break block109;
            }
            Object[] objectArray = new Object[5];
            objectArray[4] = (boolean)this.D.a();
            objectArray[3] = clientComponent8;
            objectArray[2] = l;
            objectArray[1] = this.ac;
            objectArray[0] = CrystalTrigger.l.options.keyAttack;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6907627924613324779L, (long)l2);
            return;
        }
        
        if (!bl) return;
        Object[] objectArray = new Object[5];
        objectArray[4] = (boolean)this.L.a();
        objectArray[3] = clientComponent8;
        objectArray[2] = l;
        objectArray[1] = this.ad;
        objectArray[0] = CrystalTrigger.l.options.keyUse;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6907627924613324779L, (long)l2);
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
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = bb ^ 0x85A0A1C792EL;
                l = l2 ^ 0x2F3806517998L;
                CallSite callSite = ZkmStringPool.a("r", (long)9137875137579878266L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.Y.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)9018472785329614482L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        int n;
        long l;
        long l2;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            CallSite callSite;
            block24: {
                block23: {
                    Packet packet;
                    long l3;
                    block22: {
                        long l4 = l2 = bb ^ 0x144483CD211EL;
                        l = l4 ^ 0x33268F8021A8L;
                        l3 = l4 ^ 0x766EC2F1ECD5L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)2704180825897490327L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.Z.a().booleanValue();
                    if (callSite == false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite == false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2639660813982017854L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = CrystalTrigger.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2771768736377121754L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2672905250591487650L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        block27: {
            boolean bl;
            long l;
            block28: {
                CallSite callSite;
                long l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                l = l3 ^ 0x2DB7A304F372L;
                long l4 = l3 ^ 0x6BE7B359C18FL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-6684954420097623408L, (long)l2);
                
                if (callSite2 != false) return false;
                if (CrystalTrigger.l.hitResult == null) break block27;
            
                HitResult hitResult = CrystalTrigger.l.hitResult;
                
                if (!(hitResult instanceof EntityHitResult)) break block27;
            
                EntityHitResult entityHitResult = (EntityHitResult)hitResult;
                
                if (entityHitResult.getEntity() == null) break block27;
            
                hitResult = entityHitResult.getEntity();
                
                if (!(hitResult instanceof EndCrystal)) break block27;
            
                EndCrystal endCrystal = (EndCrystal)hitResult;
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = false;
                objectArray2[0] = endCrystal.position();
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6773558689409754350L, (long)l2);
            
                {
                    if (callSite == false) break block27;
                    bl = this.C.a();
                }
                if (l2 < 0L) return bl;
                if (!bl) break block28;
                boolean bl2 = this.aq.containsKey(endCrystal.blockPosition().below());
                if (!bl2) break block27;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = (double)this.ak;
            objectArray3[0] = l;
            bl = this.aj.a(objectArray3);
            return bl;
        }
        this.aj.a(new Object[0]);
        this.ak = (long)(this.J.e(new Object[0]) * 50.0);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block36: {
            block37: {
                block35: {
                    block33: {
                        block34: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = CrystalTrigger.bb ^ var2_2;
                            var4_3 = v0 ^ 91473205486675L;
                            var6_4 = v0 ^ 134571129589694L;
                            var8_5 = ZkmStringPool.a("r", (long)3998150699631363436L, (long)var2_2);
                            
                            v1 = CrystalTrigger.l;
                            if (var8_5 == false) break block33;
                        
                            {
                                if (v1.player.getMainHandItem().getItem() == Items.END_CRYSTAL) break block34;
                                v1 = CrystalTrigger.l;
                                ** if (var2_2 <= 0L) goto lbl-1000
                            }
lbl-1000:
                            // 1 sources

                            {
                                if (v1.player.getOffhandItem().getItem() != Items.END_CRYSTAL) {
                                    return false;
                                } else {
                                    ** GOTO lbl29
                                }
                            }
lbl-1000:
                            // 1 sources

                            {
                                break block33;
                            }
                        }
                        v1 = CrystalTrigger.l;
                    }
                    
                    v6 = v1.hitResult;
                    if (var8_5 == false) break block35;
                
                    {
                        if (v6 == null) break block36;
                    }
                    v6 = CrystalTrigger.l.hitResult;
                }
                var10_6 = v6;
                
                v9 = var10_6 instanceof BlockHitResult;
                if (var8_5 == false) return v9;
                if (!v9) break block36;
            
                var9_7 = (BlockHitResult)var10_6;
                
                v11 = CrystalTrigger.l.level.getBlockState(var9_7.getBlockPos()).getBlock();
                v12 = Blocks.OBSIDIAN;
                if (var2_2 <= 0L) break block37;
            
                {
                    if (v11 == v12) ** GOTO lbl-1000
                }
                v11 = CrystalTrigger.l.level.getBlockState(var9_7.getBlockPos()).getBlock();
                v12 = Blocks.BEDROCK;
            }
            
            if (v11 != v12) break block36;
        
lbl-1000:
            // 2 sources

            {
                v18 = new Object[2];
                v18[1] = var9_7.getBlockPos();
                v18[0] = var6_4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)4011439819248987147L, (long)var2_2) == false) break block36;
            }
            v19 = new Object[2];
            v19[1] = (double)this.am;
            v19[0] = var4_3;
            return this.al.a(v19);
        }
        this.al.a(new Object[0]);
        this.am = (long)(this.R.e(new Object[0]) * 50.0);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block30: {
            block31: {
                block29: {
                    block28: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = CrystalTrigger.bb ^ var2_2;
                        var4_3 = v0 ^ 87292721457016L;
                        var6_4 = v0 ^ 134109881623027L;
                        var8_5 = ZkmStringPool.a("r", (long)-5639895344398907375L, (long)var2_2);
                        
                        v1 = new Object[2];
                        v1[1] = (double)this.ap;
                        v1[0] = var6_4;
                        v2 = this.an.a(v1);
                        if (var8_5 != false) return v2;
                        if (v2) break block28;
                        return false;
                    
                    }
                    
                    v4 = CrystalTrigger.l;
                
                    {
                        if (v4.player.getMainHandItem().getItem() == Items.OBSIDIAN) break block29;
                        ** if (CrystalTrigger.l.player.getOffhandItem().getItem() == Items.OBSIDIAN) goto lbl39
                    }
lbl38:
                    // 1 sources

                    return false;
                }
                var10_6 = CrystalTrigger.l.hitResult;
                
                if (!(var10_6 instanceof BlockHitResult)) break block30;
            
                var9_7 = (BlockHitResult)var10_6;
                
                v10 = new Object[2];
                v10[1] = var9_7.getBlockPos();
                v10[0] = var4_3;
                v11 = ClientComponent94.e(v10);
            
                {
                    if (!v11) break block31;
                    ** if (CrystalTrigger.l.player.isShiftKeyDown()) goto lbl69
                }
lbl68:
                // 1 sources

                return false;
            }
            v16 = new Object[2];
            v16[1] = (double)this.am;
            v16[0] = var6_4;
            return this.al.a(v16);
        }
        this.al.a(new Object[0]);
        this.am = (long)(this.R.e(new Object[0]) * 50.0);
        return false;
    }

    /*
     * Exception decompiling
     */
    private boolean d(Object[] var1_1) {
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

    private boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x5162DA6418C3L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = true;
        objectArray2[0] = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() + 0.5);
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8697373129875735134L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] var1_1) {
        var4_2 = (Vec3)var1_1[0];
        var2_3 = (Long)var1_1[1];
        var5_4 = (var2_3 = CrystalTrigger.bb ^ var2_3) ^ 54119936175614L;
        var8_5 = new ArrayList<E>();
        var7_6 = ZkmStringPool.a("r", (long)-4510009536007030589L, (long)var2_3);
        block10: for (ArrayList<E> v0 : CrystalTrigger.l.level.entitiesForRendering()) {
            do {
                block14: {
                    block13: {
                        var10_8 = (Entity)v0 /* !! */ ;
                        
                        v1 = new Object[2];
                        v1[1] = var10_8;
                        v1[0] = var5_4;
                        v2 = this.aa.b(v1);
                        v3 = var7_6;
                        if (var2_3 >= 0L) {
                            if (v3 != false) break block13;
                        }
                        ** GOTO lbl33
                    
                        {
                            if (v2 == 0) break block14;
                        }
                        cfr_temp_0 = var10_8.distanceToSqr(var4_2.x, var4_2.y, var4_2.z) - 100.0;
                        v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var7_6;
lbl33:
                    // 2 sources

                    if (v3 != false) break block14;
                
                    {
                        if (v2 > 0) break block14;
                    }
                    v2 = (int)var8_5.add((LivingEntity)var10_8);
                }
                if (var7_6 == false) continue block10;
                v0 /* !! */  = var8_5;
            } while (var2_3 < 0L);
        }
        return v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block33: {
            block35: {
                block34: {
                    block32: {
                        block30: {
                            block31: {
                                var5_2 = (KeyMapping)var1_1[0];
                                var3_3 = (DoubleState)var1_1[1];
                                var6_4 = (Long)var1_1[2];
                                var2_5 = (ClientComponent8)var1_1[3];
                                var4_6 = ((Boolean)var1_1[4]).booleanValue();
                                v0 = var6_4 = CrystalTrigger.bb ^ var6_4;
                                var8_7 = v0 ^ 24209229961044L;
                                var10_8 = v0 ^ 134568350714163L;
                                var12_9 = v0 ^ 2895960782933L;
                                var14_10 = ZkmStringPool.a("r", (long)6990752507389450414L, (long)var6_4);
                                
                                v1 = var4_6;
                                if (var14_10 != false) break block30;
                            
                                {
                                    if (v1 == 0) break block31;
                                    ** if (CrystalTrigger.l.options.keyUse.isDown()) goto lbl35
                                }
lbl-1000:
                                // 1 sources

                                {
                                    v6 = new Object[1];
                                    v6[0] = var10_8;
                                    var3_3.a(v6);
                                    return;
                                }
                            }
                            v7 = new Object[1];
                            v7[0] = var8_7;
                            v1 = var3_3.a(v7);
                        }
                        var15_11 = v1;
                        
                        v8 = var15_11;
                        if (var6_4 <= 0L || var14_10 != false) break block32;
                    
                        {
                            if (v8 <= 0) break block33;
                            v12 = (KeyBindingAccessor)var5_2;
                            v13 /* !! */  = (int)var14_10;
                            if (var6_4 < 0L) ** GOTO lbl70
                            if (v13 /* !! */  != 0) break block34;
                        }
                        v8 = v12.getClickCount();
                    }
                    
                    if (v8 != 0) break block33;
                    v12 = (KeyBindingAccessor)var5_2;
                
                }
                
                v13 /* !! */  = var15_11;
lbl70:
                // 2 sources

                v12.setClickCount(v13 /* !! */ );
                var2_5.a(new Object[0]);
                if (var6_4 > 0L && var5_2 == CrystalTrigger.l.options.keyAttack) {
                    v15 = new Object[2];
                    v15[1] = var12_9;
                    v15[0] = var15_11;
                    this.ae.a(v15);
                }
            
                
                v17 = this;
                if (var14_10 != false) break block35;
            
                {
                    if (!(v17.y.a(new Object[0]).floatValue() > 0.0f)) break block33;
                }
                v17 = this;
            }
            v17.ab += 1.0f;
        }
    }

    @Override
    public String b(Object[] objectArray) {
        String string;
        block3: {
            long l;
            block2: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                l = l3 ^ 0L;
                long l4 = l3 ^ 0x1AC6F6172688L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                float f = this.ae.a(objectArray2);
                
                if (!(f > 0.0f)) break block2;
                string = String.format("%.1f", Float.valueOf(f));
                break block3;
            
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            string = super.b(objectArray3);
        }
        return string;
    }

    static {
        bb = 68613204738515L;
        fb = new HashMap(13);
        x = new CrystalTrigger();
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

