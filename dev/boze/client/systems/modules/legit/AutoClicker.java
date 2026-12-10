/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.BucketItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 *  net.minecraft.world.item.equipment.Equippable
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent111;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoClicker
extends Module {
    public static final AutoClicker x;
    private final ValueSetting9 y;
    public final ToggleOption z;
    private final ToggleOption A;
    public final ToggleOption B;
    private final RangeSliderOption C;
    private final ModeOption D;
    private final Value0Setting E;
    private final ToggleOption F;
    private final ValueSetting9 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final RangeSliderOption J;
    private final ModeOption K;
    private final Value0Setting L;
    private final ToggleOption M;
    private final ValueSetting9 N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ToggleOption U;
    private final ToggleOption V;
    private final DoubleState W;
    private final DoubleState X;
    private final ClientComponent111 Y;
    private final ClientComponent111 Z;
    private float aa;
    private final HashMap ab;
    private final HashMap ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;

    public AutoClicker() {
        long l;
        long l2 = l = bb ^ 0xEBC2200C05AL;
        long l3 = l2 ^ 0x768927BF2FFL;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x8880322A9C1L;
        long l6 = l2 ^ 0x139659B259D1L;
        long l7 = l2 ^ 0x4A0312FFD0AEL;
        long l8 = l2 ^ 0x636254BB17EEL;
        long l9 = l2 ^ 0x5C48E9567AB0L;
        int n2 = (int)(l9 >>> 48);
        int n3 = (int)(l9 << 16 >>> 48);
        int n4 = (int)(l9 << 32 >>> 32);
        long l10 = l2 ^ 0x21277688CCFEL;
        super("AutoClicker", "Automatically clicks for you", HudGraphMode.Legit, l10);
        this.y = new ValueSetting9("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new ToggleOption("LeftClick", true, "Left Click");
        this.A = new ToggleOption("OnlyWeapon", false, l8, "Only left click when holding a weapon", (OptionBase)this.z);
        this.B = new ToggleOption("OnlyWhenHolding", false, l8, "Only click when holding left click", (OptionBase)this.z);
        this.C = new RangeSliderOption("StartDelay", new double[]{0.0, 0.0}, 0.0, (char)n2, 10.0, 0.1, "Delay before clicking on hold for OnlyWhenHolding", (char)n3, this.B::a, this.z, n4);
        this.D = new ModeOption("Mode", VanillaDynamicMode.Normal, "Left Click Mode", l6, (OptionBase)this.z);
        ToggleOption toggleOption = this.z;
        String string = "Left clicks per second";
        int n5 = 1;
        int n6 = 20;
        int n7 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.E = new Value0Setting(n, string2, l4, nArray, n7, n6, n5, string, (OptionBase)toggleOption);
        this.F = new ToggleOption("Limit", false, l8, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (OptionBase)this.z);
        this.G = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x231571842E39L;
            
            bl = this.D.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l7, this.z);
        this.H = new ToggleOption("RightClick", false, "Right Click");
        this.I = new ToggleOption("OnlyWhenHolding", false, l8, "Only click when holding right click", (OptionBase)this.H);
        this.J = new RangeSliderOption("StartDelay", new double[]{0.0, 0.0}, 0.0, (char)n2, 10.0, 0.1, "Delay before clicking on hold for OnlyWhenHolding", (char)n3, this.I::a, this.H, n4);
        this.K = new ModeOption("RightMode", VanillaDynamicMode.Normal, "Right Click Mode", l6, (OptionBase)this.H);
        toggleOption = this.H;
        string = "Right clicks per second";
        n5 = 1;
        n6 = 20;
        n7 = 1;
        nArray = new int[]{6, 10};
        string2 = "CPS";
        this.L = new Value0Setting(n, string2, l4, nArray, n7, n6, n5, string, (OptionBase)toggleOption);
        this.M = new ToggleOption("Limit", false, l8, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (OptionBase)this.H);
        this.N = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x33EC706BFCDBL;
            
            bl = this.K.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        }, l7, this.H);
        this.O = new ToggleOption("NoPearls", false, l8, "Don't right click when holding pearls", (OptionBase)this.H);
        this.P = new ToggleOption("NoRods", false, l8, "Don't right click when holding fishing rods", (OptionBase)this.H);
        this.Q = new ToggleOption("NoBuckets", false, l8, "Don't right click when holding buckets", (OptionBase)this.H);
        this.R = new ToggleOption("NoArmor", false, l8, "Don't right click when holding armor", (OptionBase)this.H);
        this.S = new ToggleOption("NoContainers", false, l8, "Don't right click when looking at containers", (OptionBase)this.H);
        this.T = new ToggleOption("NoEntities", false, l8, "Don't right click when looking at entities", (OptionBase)this.H);
        this.U = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.V = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.W = new DoubleState(this.D, this.E, this.F, this.G, l5);
        this.X = new DoubleState(this.K, this.L, this.M, this.N, l5);
        this.Y = new ClientComponent111();
        this.Z = new ClientComponent111();
        this.aa = 0.0f;
        this.ad = true;
        this.ab = new HashMap();
        this.ab.put(AutoClicker.l.options.keyAttack, new LongState16());
        this.ab.put(AutoClicker.l.options.keyUse, new LongState16());
        this.ac = new HashMap();
        this.ac.put(AutoClicker.l.options.keyAttack, this.C);
        this.ac.put(AutoClicker.l.options.keyUse, this.J);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.aa = 0.0f;
        this.ad = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=55)
    public void a(ModuleState4 moduleState4) {
        block13: {
            float f;
            CallSite callSite;
            long l;
            block12: {
                l = bb ^ 0x419DD669278BL;
                callSite = ZkmStringPool.a("r", (long)-1383046017906764444L, (long)l);
                
                float f2 = this.aa - 0.0f;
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
                            d2 = (double)(this.aa * this.y.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.aa * this.y.a(new Object[0]).floatValue()) * Math.random();
                            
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
                this.aa = 0.0f;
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
    public void a(ClientComponent8 var1_1) {
        block112: {
            block111: {
                block110: {
                    block109: {
                        block108: {
                            block107: {
                                v0 = var2_2 = AutoClicker.bb ^ 79705113300062L;
                                var4_3 = v0 ^ 87502013302738L;
                                var6_4 = v0 ^ 41709936725259L;
                                var8_5 = v0 ^ 77640726529271L;
                                var10_6 = v0 ^ 62840322436908L;
                                var12_7 = v0 ^ 72132233514070L;
                                var14_8 = v0 ^ 89274413911780L;
                                var16_9 = ZkmStringPool.a("r", (long)-4288530616171809172L, (long)var2_2);
                                
                                v1 = new Object[2];
                                v1[1] = var4_3;
                                v1[0] = SequentialVanillaMode.Vanilla;
                                if (var1_1.a(v1)) {
                                    return;
                                }
                            
                                
                                v3 = AutoClicker.l.gui.screen();
                            
                                {
                                    if (v3 == null) break block107;
                                }
                                
                                v6 = AutoClicker.l.gui.screen() instanceof ClickGuiScreen;
                            
                                {
                                    if (v6) break block107;
                                }
                                v9 = new Object[1];
                                v9[0] = var10_6;
                                this.W.a(v9);
                                v10 = new Object[1];
                                v10[0] = var10_6;
                                this.X.a(v10);
                                return;
                            }
                            
                            
                            if (!this.ad) break block108;
                        
                            v12 = new Object[1];
                            v12[0] = var10_6;
                            this.W.a(v12);
                            v13 = new Object[1];
                            v13[0] = var10_6;
                            this.X.a(v13);
                            this.ad = false;
                        
                        }
                        
                        v15 = this.H.a();
                    
                        
                        if (v15) {
                        }
                        ** GOTO lbl-1000
                    
                        {
                            if (AutoClicker.l.player.isUsingItem()) ** GOTO lbl-1000
                        }
                        v20 = this.O.a();
                        
                        
                        if (!v20) break block109;
                    
                    
                        {
                            if (AutoClicker.l.player.getMainHandItem().getItem() == Items.ENDER_PEARL) ** GOTO lbl-1000
                        }
                    }
                    v24 = this.P.a();
                    
                    
                    if (!v24) break block110;
                
                
                    {
                        if (AutoClicker.l.player.getMainHandItem().getItem() == Items.FISHING_ROD) ** GOTO lbl-1000
                    }
                }
                v28 = this.Q.a();
                
                
                if (!v28) break block111;
            
            
                {
                    if (AutoClicker.l.player.getMainHandItem().getItem() instanceof BucketItem) ** GOTO lbl-1000
                }
            }
            v34 = new Object[1];
            v34[0] = var12_7;
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)-4291930953940414240L, (long)var2_2) == false) {
            }
            ** GOTO lbl-1000
        
            {
                v41 = new Object[1];
                v41[0] = var14_8;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-4042252581892013611L, (long)var2_2) != false) ** GOTO lbl-1000
            }
            v42 = new Object[1];
            v42[0] = var8_5;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v42, (long)-4072197841686383952L, (long)var2_2) == false) {
                v43 = new Object[5];
                v43[4] = (boolean)this.I.a();
                v43[3] = var1_1;
                v43[2] = var6_4;
                v43[1] = this.X;
                v43[0] = AutoClicker.l.options.keyUse;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)-4047228255000136950L, (long)var2_2);
            } else lbl-1000:
            // 8 sources

            {
                v44 = new Object[1];
                v44[0] = var10_6;
                this.X.a(v44);
            }
            
            v45 = this;
        
            {
                if (!v45.z.a().booleanValue()) ** GOTO lbl246
                if (AutoClicker.l.gameMode.isDestroying()) ** GOTO lbl246
            }
            v51 = this.A.a();
            if (!v51) break block112;
            var17_10 = AutoClicker.l.player.getMainHandItem().getItem();
            
            
            if (AutoClicker.l.player.getMainHandItem().is(ItemTags.SWORDS)) break block112;
        
        
            {
                if (var17_10 instanceof AxeItem) break block112;
            }
            
            
            if (var17_10 instanceof TridentItem) break block112;
        
            v57 = var17_10 instanceof MaceItem;
        
            
            if (!v57) {
                v59 = new Object[1];
                v59[0] = var10_6;
                this.W.a(v59);
                return;
            }
        
        }
        v61 = new Object[5];
        v61[4] = (boolean)this.B.a();
        v61[3] = var1_1;
        v61[2] = var6_4;
        v61[1] = this.W;
        v61[0] = AutoClicker.l.options.keyAttack;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v61, (long)-4047228255000136950L, (long)var2_2);
        
        return;
lbl246:
        // 2 sources

        v62 = this;
    
        v64 = new Object[1];
        v64[0] = var10_6;
        v62.W.a(v64);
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
                l2 = bb ^ 0x77D1993B276EL;
                l = l2 ^ 0x3688D2F7EB63L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1428950921308269183L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.U.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1165565305439650711L, (long)l2);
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
                        long l4 = l2 = bb ^ 0x68AC6B27336CL;
                        l = l4 ^ 0x29F520EBFF61L;
                        l3 = l4 ^ 0x6CBD6D9A321CL;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)-338274708298331810L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.V.a().booleanValue();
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
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-402809014145943561L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AutoClicker.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-522885771089054445L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-301446530535790485L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        String string;
        float f;
        reference var8_8;
        StringBuilder stringBuilder;
        long l;
        long l2;
        block21: {
            block22: {
                float f2;
                block23: {
                    float f3;
                    block19: {
                        float f4;
                        block20: {
                            l2 = (Long)objectArray[0];
                            long l3 = l2;
                            l = l3 ^ 0L;
                            long l4 = l3 ^ 0x1AC6F6172688L;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            f3 = this.Y.a(objectArray2);
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l4;
                            f2 = this.Z.a(objectArray3);
                            stringBuilder = new StringBuilder();
                            var8_8 = ZkmStringPool.a("r", (long)-4979822372250041522L, (long)l2);
                            
                            float f5 = f3 - 0.0f;
                            f = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                            if (var8_8 != false) break block19;
                        
                            {
                                if (f <= 0) break block20;
                            }
                            stringBuilder.append(String.format("%.1f", Float.valueOf(f3))).append("L");
                        }
                        f = (f4 = f2 - 0.0f) == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                    }
                    
                    if (var8_8 != false) break block21;
                
                    {
                        if (f <= 0) break block22;
                        if (!(f3 > 0.0f)) break block23;
                    }
                    stringBuilder.append(", ");
                }
                stringBuilder.append(String.format("%.1f", Float.valueOf(f2))).append("R");
            }
            
            f = stringBuilder.length();
        
        }
        if (f > 0) {
            string = stringBuilder.toString();
        } else {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            string = super.b(objectArray4);
        }
        
        if (ZkmStringPool.a("r", (long)-5131244993180966078L, (long)l2) == false) return string;
        ZkmStringPool.a("r", (int)(++var8_8), (long)-5139901440515847950L, (long)l2);
        return string;
    
    }

    private boolean a(Object[] objectArray) {
        boolean bl;
        block10: {
            block9: {
                Equippable equippable;
                long l;
                block8: {
                    block7: {
                        boolean bl2;
                        block6: {
                            l = (Long)objectArray[0];
                            l = bb ^ l;
                            CallSite callSite = ZkmStringPool.a("r", (long)-4232805414780717230L, (long)l);
                            
                            bl2 = this.R.a();
                            if (callSite == false) break block6;
                            if (bl2) break block7;
                        
                            bl2 = false;
                        }
                        return bl2;
                    }
                    ItemStack itemStack = AutoClicker.l.player.getMainHandItem();
                    Equippable equippable2 = (Equippable)itemStack.get(DataComponents.EQUIPPABLE);
                    
                    equippable = equippable2;
                    if (l <= 0L) break block8;
                    if (equippable == null) break block9;
                
                    equippable = equippable2;
                }
                
                if (!equippable.slot().isArmor()) break block9;
            
                bl = true;
                break block10;
            }
            bl = false;
        }
        return bl;
    }

    private boolean b(Object[] objectArray) {
        block8: {
            boolean bl;
            long l;
            block7: {
                boolean bl2;
                block6: {
                    l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8651382665058421280L, (long)l);
                    
                    bl2 = this.S.a();
                    if (callSite == false) break block6;
                    if (bl2) break block7;
                
                    bl2 = false;
                }
                return bl2;
            }
            HitResult hitResult = AutoClicker.l.hitResult;
            
            if (!(hitResult instanceof BlockHitResult)) break block8;
        
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            
            bl = AutoClicker.l.level.getBlockState(blockHitResult.getBlockPos()).getMenuProvider((Level)AutoClicker.l.level, blockHitResult.getBlockPos()) != null;
        
            return bl;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3565591035077249234L, (long)l);
            
            bl = this.T.a();
            if (callSite != false) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = AutoClicker.l.hitResult instanceof EntityHitResult;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block54: {
            block58: {
                block59: {
                    block61: {
                        block56: {
                            block57: {
                                block55: {
                                    block53: {
                                        block52: {
                                            block60: {
                                                block50: {
                                                    block51: {
                                                        block48: {
                                                            block49: {
                                                                var6_2 = (KeyMapping)var1_1[0];
                                                                var2_3 = (DoubleState)var1_1[1];
                                                                var3_4 = (Long)var1_1[2];
                                                                var7_5 = (ClientComponent8)var1_1[3];
                                                                var5_6 = ((Boolean)var1_1[4]).booleanValue();
                                                                v0 = var3_4 = AutoClicker.bb ^ var3_4;
                                                                var8_7 = v0 ^ 45026238165288L;
                                                                var10_8 = v0 ^ 75404473610063L;
                                                                var12_9 = v0 ^ 125627803768624L;
                                                                var14_10 = v0 ^ 66338434686505L;
                                                                var16_11 = ZkmStringPool.a("r", (long)4908758199231100431L, (long)var3_4);
                                                                
                                                                v1 = var6_2.isDown();
                                                                if (var16_11 == false) break block48;
                                                            
                                                                {
                                                                    if (v1 != 0) break block49;
                                                                }
                                                                ((LongState16)this.ab.get(var6_2)).a(new Object[0]);
                                                            }
                                                            v1 = var6_2.isDown();
                                                        }
                                                        
                                                        v4 = var16_11;
                                                        if (var3_4 > 0L) {
                                                            if (v4 == false) break block50;
                                                        }
                                                        ** GOTO lbl57
                                                    
                                                        {
                                                            if (v1 == 0) break block51;
                                                            v8 = new Object[2];
                                                            v8[1] = 1000.0 * ((RangeSliderOption)this.ac.get(var6_2)).d(new Object[0]);
                                                            v8[0] = var12_9;
                                                            v1 = (int)((LongState16)this.ab.get(var6_2)).a(v8);
                                                            if (var16_11 == false) break block52;
                                                        }
                                                        if (v1 != 0) break block60;
                                                    }
                                                    v1 = var5_6;
                                                }
                                                
                                                v4 = var16_11;
lbl57:
                                                // 2 sources

                                                if (v4 == false) break block52;
                                            
                                                {
                                                    if (v1 != 0) ** GOTO lbl161
                                                }
                                            }
                                            v11 = new Object[1];
                                            v11[0] = var8_7;
                                            v1 = var2_3.a(v11);
                                        }
                                        var17_12 = v1;
                                        
                                        v12 /* !! */  = var17_12;
                                        if (var3_4 < 0L || var16_11 == false) break block53;
                                    
                                        {
                                            if (v12 /* !! */  <= 0) break block54;
                                            v16 = (KeyBindingAccessor)var6_2;
                                            v17 /* !! */  = var16_11;
                                            if (var3_4 <= 0L) ** GOTO lbl102
                                            if (v17 /* !! */  == false) break block55;
                                        }
                                        v12 /* !! */  = v16.getClickCount();
                                    }
                                    
                                    if (var3_4 >= 0L) {
                                        if (v12 /* !! */  != 0) break block54;
                                        v16 = (KeyBindingAccessor)var6_2;
                                    }
                                    ** GOTO lbl160
                                
                                }
                                
                                v17 /* !! */  = (CallSite)var17_12;
lbl102:
                                // 2 sources

                                v16.setClickCount((int)v17 /* !! */ );
                                var7_5.a(new Object[0]);
                                v19 = var6_2;
                                v20 = AutoClicker.l.options.keyAttack;
                                if (var3_4 <= 0L || var16_11 == false) break block56;
                            
                                {
                                    if (v19 != v20) break block57;
                                }
                                v24 = new Object[2];
                                v24[1] = var14_10;
                                v24[0] = var17_12;
                                this.Y.a(v24);
                                if (var3_4 >= 0L) {
                                    // empty if block
                                }
                                break block61;
                            }
                            v19 = var6_2;
                            v20 = AutoClicker.l.options.keyUse;
                        }
                        
                        if (v19 == v20) {
                            v25 = new Object[2];
                            v25[1] = var14_10;
                            v25[0] = var17_12;
                            this.Z.a(v25);
                        }
                    
                    }
                    
                    v27 /* !! */  = this.y.a(new Object[0]);
                    if (var16_11 == false) break block58;
                
                    {
                        if (!(v27 /* !! */ .floatValue() > 0.0f)) break block59;
                    }
                    this.aa += 1.0f;
                }
                v27 /* !! */  = this.ac.get(var6_2);
            }
            ((RangeSliderOption)v27 /* !! */ ).e(new Object[0]);
        }
        
        if (var3_4 <= 0L) return;
        v12 /* !! */  = (int)var16_11;
lbl160:
        // 2 sources

        if (v12 /* !! */  != 0) return;
lbl161:
        // 2 sources

        v30 = new Object[1];
        v30[0] = var10_8;
        var2_3.a(v30);
        return;
    
    }

    static {
        bb = 97152264293736L;
        fb = new HashMap(13);
        x = new AutoClicker();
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

