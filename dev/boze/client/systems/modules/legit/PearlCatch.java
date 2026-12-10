/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CrosshairElevatorMode;
import dev.boze.client.enums.EquipTakeoffMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode2;
import dev.boze.client.enums.SilentMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent10;
import dev.boze.client.gui.components.ClientComponent115;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.ModeComponent1;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.AutoArmor;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.EntityHelper7;
import dev.boze.client.utils.access.ClientAccessor16;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState3;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PearlCatch
extends Module
implements ClientAccessor16 {
    public static final PearlCatch x;
    public static boolean y;
    private final ModeOption z;
    private final RangeSliderOption A;
    private final ModeOption B;
    private final ValueSetting2 C;
    private final Value0Setting D;
    private final SliderOption E;
    private final SliderOption F;
    private final TargetComponent1 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final Value0Setting J;
    private final ToggleOption K;
    private final ModeOption L;
    private final ToggleOption M;
    private final RangeSliderOption N;
    private final RangeSliderOption O;
    private final RangeSliderOption P;
    private final ClientComponent10 Q;
    private final ModeComponent1 R;
    private Vec3 S;
    private String T;
    private EquipTakeoffMode U;
    private final LongState16 V;
    private final LongState16 W;
    private final LongState16 X;
    private boolean Y;
    private int Z;
    private int aa;
    private int ab;
    private final ClientComponent115 ac;
    private static final long bb;
    private static final Map fb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x5FCA17215590L;
        CallSite callSite = ZkmStringPool.a("r", (long)3435545714612070339L, (long)l);
        
        n = this.M.a().booleanValue();
        if (callSite != false) return n;
    
        {
            if (n == 0) return -1;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 8;
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = ClientHelper10::a;
        n = ClientComponent118.e(objectArray2);
        return n;
    }

    private PearlCatch() {
        long l;
        long l2 = l = bb ^ 0x5D2A9D3D460BL;
        long l3 = l2 ^ 0x70D83560438CL;
        long l4 = l2 ^ 0x68DB7FB12954L;
        long l5 = l2 ^ 0x2BEBBBE3686EL;
        int n = (int)(l5 >>> 48);
        int n2 = (int)(l5 << 16 >>> 48);
        int n3 = (int)(l5 << 32 >>> 32);
        long l6 = l2 ^ 0x3ECA61D74051L;
        long l7 = l2 ^ 0x20B63D3032D5L;
        long l8 = l2 ^ 0x5684243DDE20L;
        super("PearlCatch", "Throws a pearl and catches it with a wind charge inside a distance window", HudGraphMode.Legit, l8);
        this.z = new ModeOption("Rotate", MouseMode2.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n");
        this.A = new RangeSliderOption("AimSpeed", new double[]{4.0, 6.0}, 0.1, 10.0, 0.1, "Aim speed\nA faster aim allows closer catches\n");
        this.B = new ModeOption("Mode", CrosshairElevatorMode.Crosshair, "Where the catch has to happen\n - Crosshair: along the crosshair, inside the Range window\n - Elevator: straight up, inside the Height window\n - Target: straight up over a target, inside the Height window\n");
        this.C = new ValueSetting2("GoalRange", 22, 4, 64, 1, "Distance along the crosshair to aim the catch for\nThe closest catch to it is taken, so a distance that cannot be reached does not fail the run\n", () -> {
            boolean bl;
            long l = bb ^ 0x5B83DF6F8017L;
            
            bl = this.B.a() == CrosshairElevatorMode.Crosshair;
        
            return bl;
        });
        this.D = new Value0Setting("ChargeDelay", new int[]{1, 2}, 1, 20, 1, "Delay in ticks for throwing the charge after the pearl", () -> {
            boolean bl;
            long l = bb ^ 0x6B872295B63BL;
            
            bl = this.B.a() == CrosshairElevatorMode.Elevator;
        
            return bl;
        });
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        this.E = new SliderOption("GoalHeight", 12.0, 1.0, (double)ZkmStringPool.a("r", (Object)objectArray, (long)1810824363350543389L, (long)l), 0.5, "Height above the target to aim the catch for\nThe closest catch to it is taken\n", () -> {
            boolean bl;
            long l = bb ^ 0x20E7C765CFEFL;
            
            bl = this.B.a() == CrosshairElevatorMode.Target;
        
            return bl;
        });
        this.F = new SliderOption("TargetRange", 24.0, 2.0, 64.0, 1.0, "How far away a target may be", () -> {
            boolean bl;
            long l = bb ^ 0x9B2417902C4L;
            
            bl = this.B.a() == CrosshairElevatorMode.Target;
        
            return bl;
        });
        this.G = new TargetComponent1(() -> {
            boolean bl;
            long l = bb ^ 0x4C434D0BE96CL;
            
            bl = this.B.a() == CrosshairElevatorMode.Target;
        
            return bl;
        }, l6);
        this.H = new ToggleOption("Extrapolate", false, "Extrapolate the pearl arc from the throw, on our own clock\nOff flies the arc the server's own pearl entity reports instead\nWorth toggling if catches keep missing, especially on high ping\nThe server's version arrives delayed due to ping\n");
        this.I = new ToggleOption("SwapBack", false, "Swap back to the original slot after the wind charge");
        this.J = new Value0Setting("SwapBackDelay", new int[]{2, 4}, 1, 20, 1, "Ticks to wait before swapping back", this.I::a);
        this.K = new ToggleOption("Elytra", false, "Put an elytra on after the wind charge and glide once the pearl drops you in the air\nIf AutoArmor is on, it is told to leave the elytra on until you land\n");
        this.L = new ModeOption(l3, "Inventory", SilentMode.Auto, "How to handle inventory when putting the elytra on\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", this.K::a, this.K);
        this.M = new ToggleOption("HotbarSwap", true, "Swap from hotbar by right-clicking", l7, this.K::a, this.K);
        this.N = new RangeSliderOption("OpenDelay", new double[]{0.1, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before opening inventory", (char)n2, this.K::a, this.K, n3);
        this.O = new RangeSliderOption("SwapDelay", new double[]{0.2, 0.4}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before swapping item", (char)n2, this.K::a, this.K, n3);
        this.P = new RangeSliderOption("CloseDelay", new double[]{0.15, 0.3}, 0.0, (char)n, 1.0, 0.01, "Delay in seconds before closing inventory", (char)n2, this.K::a, this.K, n3);
        this.Q = new ClientComponent10(this.A::a, this.z::a);
        this.R = new ModeComponent1(this);
        this.U = EquipTakeoffMode.None;
        this.V = new LongState16();
        this.W = new LongState16();
        this.X = new LongState16();
        this.Z = -1;
        this.aa = -1;
        this.ac = new ClientComponent115();
    }

    @Override
    public Module a(Object[] objectArray) {
        return this;
    }

    @Override
    public ClientComponent10 a(Object[] objectArray) {
        return this.Q;
    }

    @Override
    public CrosshairElevatorMode a(Object[] objectArray) {
        return (CrosshairElevatorMode)this.B.a();
    }

    @Override
    public Vec3 b(Object[] objectArray) {
        return this.S;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double a(Object[] objectArray) {
        double d;
        PearlCatch pearlCatch;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)-2572847219504251009L, (long)l);
                
                pearlCatch = this;
                if (callSite == false) break block5;
            
                {
                    if (pearlCatch.B.a() != CrosshairElevatorMode.Crosshair) break block6;
                }
                d = this.C.a(new Object[0]).intValue();
                return d;
            }
            pearlCatch = this;
        }
        d = pearlCatch.E.a(new Object[0]);
        return d;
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
    public boolean g(Object[] objectArray) {
        return this.H.a();
    }

    @Override
    public boolean h(Object[] objectArray) {
        return this.I.a();
    }

    @Override
    public int a(Object[] objectArray) {
        return this.J.g(new Object[0]);
    }

    @Override
    public int b(Object[] objectArray) {
        return this.D.g(new Object[0]);
    }

    @Override
    public boolean i(Object[] objectArray) {
        return y;
    }

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x7DF9E3F21A4DL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3858374754163466051L, (long)l);
    }

    @Override
    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x1970067FB4F4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2165568424001442296L, (long)l);
    }

    @Override
    public void f(Object[] objectArray) {
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x10B85F3C3D80L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = clientComponent8;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5382703320371346888L, (long)l);
    }

    @Override
    public boolean j(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        
        bl = this.U == EquipTakeoffMode.Equip;
    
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
        EquipTakeoffMode equipTakeoffMode;
        EquipTakeoffMode equipTakeoffMode2;
        long l;
        block7: {
            l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)6398896441781025785L, (long)l);
            
            equipTakeoffMode2 = this.U;
            equipTakeoffMode = EquipTakeoffMode.Equip;
            if (l <= 0L || callSite == false) break block7;
        
            {
                if (equipTakeoffMode2 == equipTakeoffMode) return true;
            }
            equipTakeoffMode2 = this.U;
            equipTakeoffMode = EquipTakeoffMode.Takeoff;
        }
        
        if (equipTakeoffMode2 != equipTakeoffMode) return false;
        return true;
    
    }

    @Override
    public void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ((Boolean)objectArray[1]).booleanValue();
        long l2 = l ^ 0x5E455362135L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2703611042407003711L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        CallSite callSite;
        PearlCatch pearlCatch;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        block18: {
            block19: {
                LivingEntity livingEntity;
                block20: {
                    long l4;
                    long l5;
                    block16: {
                        block17: {
                            l3 = (Long)objectArray[0];
                            long l6 = l3;
                            long l7 = l6 ^ 0x6DC56EF633CEL;
                            l2 = l6 ^ 0x4B470763DDA4L;
                            l = l6 ^ 0x3D997572FDFCL;
                            l5 = l6 ^ 0x31F85EAFB080L;
                            l4 = l6 ^ 0x58D14435E35AL;
                            callSite2 = ZkmStringPool.a("r", (long)-489241774274924197L, (long)l3);
                            
                            if (callSite2 != false) break block16;
                        
                            {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l7;
                                if (ClientComponent80.a(objectArray2)) break block17;
                            }
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l;
                            objectArray3[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l3);
                            return;
                        }
                        this.U = EquipTakeoffMode.None;
                        this.Y = false;
                        this.Z = -1;
                        this.aa = -1;
                        this.ab = 0;
                        this.ac.d(new Object[0]);
                        this.S = null;
                        this.T = null;
                    }
                    
                    pearlCatch = this;
                    if (callSite2 != false) break block18;
                    if (pearlCatch.B.a() != CrosshairElevatorMode.Target) break block19;
                
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = (double)this.F.a(new Object[0]);
                    objectArray4[0] = l4;
                    livingEntity = this.G.a(objectArray4);
                    
                    
                    if (livingEntity != null) break block20;
                
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l5;
                    objectArray5[0] = "No target in range";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-523911842549171871L, (long)l3);
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l;
                    objectArray6[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-407551864203720644L, (long)l3);
                    return;
                
                }
                this.S = livingEntity.position();
            }
            pearlCatch = this;
        }
        
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        callSite = ZkmStringPool.a("\u00fd", (Object)pearlCatch.R, (Object)objectArray7, (long)-370506553206215628L, (long)l3);
        if (callSite2 != false) return;
    
        {
            if (callSite != false) return;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l;
        objectArray8[0] = false;
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-407551864203720644L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block16: {
            PearlCatch pearlCatch;
            block17: {
                boolean bl;
                long l;
                long l2 = l = bb ^ 0x8E8CECB5867L;
                long l3 = l2 ^ 0x75363AA83F7L;
                long l4 = l2 ^ 0x28CC25FECD98L;
                long l5 = l2 ^ 0x558FB3E129B7L;
                CallSite callSite = ZkmStringPool.a("r", (long)532436562278305549L, (long)l);
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)425967437894537992L, (long)l);
                CallSite callSite2 = callSite;
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                this.ac.c(objectArray2);
                pearlCatch = this;
                if (callSite2 != false) break block16;
            
                {
                    if (!pearlCatch.Y) break block17;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    bl = ClientComponent80.a(objectArray3);
                }
                if (bl) {
                    boolean bl2 = PearlCatch.l.gui.screen() instanceof InventoryScreen;
                    if (bl2) {
                        PearlCatch.l.player.closeContainer();
                    }
                }
            }
            this.Y = false;
            this.U = EquipTakeoffMode.None;
            this.Z = -1;
            pearlCatch = this;
        }
        pearlCatch.aa = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean v(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = bb ^ l) ^ 0x359BCB6C4D74L;
                callSite = ZkmStringPool.a("r", (long)1565361454451930765L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1667904844874268344L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1503997963522190877L, (long)l);
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public void a(SingletonHolder5 singletonHolder5) {
        block17: {
            Object object;
            long l;
            long l2;
            block16: {
                PearlCatch pearlCatch;
                CallSite callSite;
                long l3;
                block14: {
                    long l4;
                    block15: {
                        long l5 = l2 = bb ^ 0x2182261D73EFL;
                        long l6 = l5 ^ 0x44EE80592B6DL;
                        l3 = l5 ^ 0x218F74FA5B7L;
                        long l7 = l5 ^ 0x1A6CD28E610L;
                        l4 = l5 ^ 0x721BF8CDF88DL;
                        l = l5 ^ 0x65736613ACB6L;
                        callSite = ZkmStringPool.a("r", (long)3317861698946862399L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l7;
                        object = ClientComponent80.a(objectArray);
                        if (callSite == false) break block14;
                    
                        {
                            if (object) break block15;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3449026010015677543L, (long)l2);
                        return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)3349541956790543696L, (long)l2);
                    object = ClientComponent81.s;
                }
                
                if (callSite == false) break block16;
            
                {
                    if (object) break block17;
                    pearlCatch = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)pearlCatch.R, (Object)objectArray, (long)3345495442824854244L, (long)l2);
            }
            if (object) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3268088672663378058L, (long)l2);
                return;
            }
        }
    }

    @EventHandler
    public void a(ModuleState11 moduleState11) {
        long l = bb ^ 0x50C8A3E53B1BL;
        long l2 = l ^ 0x6E008EA73499L;
        Object[] objectArray = new Object[2];
        objectArray[1] = moduleState11;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)7347438459331287180L, (long)l);
    }

    @EventHandler
    public void a(ModuleState10 moduleState10) {
        long l = bb ^ 0x7117367A4143L;
        long l2 = l ^ 0x4C8B578DBFB9L;
        Object[] objectArray = new Object[2];
        objectArray[1] = moduleState10;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)2093382290579591700L, (long)l);
    }

    @EventHandler
    public void a(EntityHelper5 entityHelper5) {
        long l = bb ^ 0x724B495AA3E5L;
        long l2 = l ^ 0x7AC55295064EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = entityHelper5;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)-243679685621435738L, (long)l);
    }

    @EventHandler
    public void a(EntityHelper7 entityHelper7) {
        long l = bb ^ 0x54E794951D8AL;
        long l2 = l ^ 0x4BC6AF1E2453L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = entityHelper7;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)4633494746422304145L, (long)l);
    }

    @EventHandler
    public void a(SingletonHolder2 singletonHolder2) {
        long l = bb ^ 0x25D44B92D59DL;
        long l2 = l ^ 0x7D081CFC204CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)-8101059935656438936L, (long)l);
    }

    @EventHandler(priority=1000)
    public void a(BooleanState2 booleanState2) {
        long l = bb ^ 0x817D2811EACL;
        long l2 = l ^ 0x29D7A2C633ADL;
        Object[] objectArray = new Object[2];
        objectArray[1] = booleanState2;
        objectArray[0] = l2;
        this.Q.c(objectArray);
    }

    @EventHandler(priority=1000)
    public void a(ModuleState4 moduleState4) {
        long l = bb ^ 0x1C2BB0D90206L;
        long l2 = l ^ 0x2775EFF3244DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = moduleState4;
        this.Q.d(objectArray);
    }

    @EventHandler(priority=1000)
    public void d(ClientComponent8 clientComponent8) {
        long l = bb ^ 0x2AB3B97F43BDL;
        long l2 = l ^ 0x6182E336A799L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = clientComponent8;
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)2043007281890122055L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] var1_1) {
        block95: {
            block96: {
                block94: {
                    block93: {
                        block92: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = PearlCatch.bb ^ var2_2;
                            var4_3 = v0 ^ 77253725760768L;
                            var6_4 = v0 ^ 60623577963822L;
                            var8_5 = v0 ^ 94178495810788L;
                            var10_6 = ZkmStringPool.a("r", (long)-2757706777885044268L, (long)var2_2);
                            
                            v1 = this.U;
                            v2 = EquipTakeoffMode.None;
                        
                            if (v1 == v2 || this.U == EquipTakeoffMode.Done) {
                                return;
                            }
                            
                            v5 = PearlCatch.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
                        
                            var11_7 = v5;
                            
                            if (this.U == EquipTakeoffMode.Equip) {
                            }
                            ** GOTO lbl-1000
                        
                            if (var11_7 && this.Z == -1 && this.aa == -1 && PearlCatch.l.player.containerMenu.getCarried().isEmpty()) {
                                this.U = EquipTakeoffMode.Takeoff;
                                this.X.a(new Object[0]);
                                v20 = new Object[3];
                                v20[2] = var8_5;
                                v20[1] = new Object[0];
                                v20[0] = "elytra on, waiting for the teleport to take off";
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-2806274571398515538L, (long)var2_2);
                            }
                            break block93;
lbl-1000:
                            // 1 sources

                            {
                                if (var11_7) break block92;
                            }
                            this.U = EquipTakeoffMode.Equip;
                            this.W.a(new Object[0]);
                            break block93;
                        }
                        
                        
                        if (!PearlCatch.l.player.isFallFlying()) break block93;
                    
                        v22 = new Object[1];
                        v22[0] = var4_3;
                        ZkmStringPool.a("\u00fd", (Object)AutoArmor.x, (Object)v22, (long)-2750138896376134330L, (long)var2_2);
                        this.U = EquipTakeoffMode.Done;
                        v23 = new Object[1];
                        v23[0] = var6_4;
                        this.ac.c(v23);
                        v24 = new Object[3];
                        v24[2] = var8_5;
                        v24[1] = new Object[0];
                        v24[0] = "gliding, released the chest";
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-2806274571398515538L, (long)var2_2);
                        return;
                    
                    }
                    
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-2734244358319652859L, (long)var2_2) != false) break block94;
                
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-2696135227228663418L, (long)var2_2) == false) break block95;
                    }
                }
                
                
                if (!PearlCatch.l.player.onGround()) {
                    break block96;
                }
                ** GOTO lbl-1000
            
            
            }
            if (PearlCatch.l.player.isInWater() || PearlCatch.l.player.isInLava() || PearlCatch.l.player.isPassenger()) lbl-1000:
            // 2 sources

            {
                v37 = true;
            } else {
                v37 = false;
            }
            var12_8 = v37;
            
            v38 = this;
            v39 = var12_8;
        
            {
                v42 = v39 != false ? this.ab + 1 : 0;
            }
            
            v38.ab = v42;
            v43 = this;
        
            {
                if (v43.ab < 5) break block95;
            }
            this.U = EquipTakeoffMode.Done;
            v46 = new Object[1];
            v46[0] = var6_4;
            this.ac.c(v46);
            v47 = new Object[3];
            v47[2] = var8_5;
            v47[1] = new Object[0];
            v47[0] = "elytra: landed without a glide, done";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)-2806274571398515538L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void y(Object[] var1_1) {
        block50: {
            block48: {
                block49: {
                    block53: {
                        block52: {
                            block51: {
                                block55: {
                                    block54: {
                                        block47: {
                                            block46: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = PearlCatch.bb ^ var2_2;
                                                var4_3 = v0 ^ 99611719889227L;
                                                var6_4 = v0 ^ 128676942954276L;
                                                var8_5 = v0 ^ 18961880938254L;
                                                var10_6 = ZkmStringPool.a("r", (long)4301195406816343006L, (long)var2_2);
                                                
                                                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)4309069567307485777L, (long)var2_2);
                                                if (var10_6 != false) break block46;
                                            
                                                {
                                                    if (v1 /* !! */  == false) break block47;
                                                }
                                                v4 = new Object[1];
                                                v4[0] = var4_3;
                                                v1 /* !! */  = (CallSite)ClientComponent80.a(v4);
                                            }
                                            if (v1 /* !! */  != false) break block54;
                                        }
                                        return;
                                    }
                                    
                                    v5 = this;
                                    if (var10_6 != false) break block48;
                                
                                    {
                                        if (v5.U != EquipTakeoffMode.Takeoff) break block49;
                                        if (var2_2 <= 0L) break block50;
                                        if (ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)4036422749387760143L, (long)var2_2) == false) break block49;
                                    }
                                    v12 = PearlCatch.l;
                                    if (var2_2 < 0L) break block55;
                                    if (v12.gui.screen() != null) break block49;
                                    v12 = PearlCatch.l;
                                }
                                
                                v13 = v12.player.onGround();
                                if (var2_2 <= 0L) break block51;
                            
                                {
                                    if (v13) break block49;
                                    v17 = PearlCatch.l.player;
                                    v18 = var10_6;
                                    if (var2_2 < 0L) ** GOTO lbl86
                                    if (v18 != false) break block52;
                                }
                                v13 = v17.isFallFlying();
                            }
                            
                            if (v13) break block49;
                            v17 = PearlCatch.l.player;
                        
                        }
                        
                        if (var2_2 <= 0L) break block53;
                        v18 = var10_6;
lbl86:
                        // 2 sources

                        if (v18 != false) break block53;
                    
                        {
                            if (v17.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) break block49;
                        }
                        v17 = PearlCatch.l.player;
                    }
                    
                    v22 = v17.isInWater();
                
                    {
                        if (v22) break block49;
                    }
                    if (!PearlCatch.l.player.onClimbable()) {
                        v25 = new Object[2];
                        v25[1] = true;
                        v25[0] = var8_5;
                        this.ac.a(v25);
                        return;
                    }
                }
                v5 = this;
            }
            v26 = new Object[1];
            v26[0] = var6_4;
            v5.ac.c(v26);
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
        block18: {
            block16: {
                block17: {
                    block15: {
                        block14: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = PearlCatch.bb ^ var2_2) ^ 85760941464582L;
                            var6_4 = ZkmStringPool.a("r", (long)-8549890294751706826L, (long)var2_2);
                            
                            v0 = this;
                            if (var6_4 != false) break block14;
                        
                            {
                                if (!v0.K.a().booleanValue()) ** GOTO lbl20
                            }
                            v0 = this;
                        }
                        
                        if (v0.U == EquipTakeoffMode.None) break block15;
lbl20:
                        // 2 sources

                        return;
                    
                    }
                    
                    v4 = PearlCatch.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA ? 1 : 0;
                
                    var7_5 = v4;
                    
                    v6 = this;
                    v7 = var7_5 != 0 ? EquipTakeoffMode.Takeoff : EquipTakeoffMode.Equip;
                
                    
                    v6.U = v7;
                    this.ab = 0;
                    this.V.a(new Object[0]);
                    this.W.a(new Object[0]);
                    this.X.a(new Object[0]);
                    v9 = this;
                    v10 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.z>";
                    v11 = new Object[1];
                    v12 = v11;
                    v13 = v11;
                    v14 = 0;
                    v15 = var7_5;
                    if (var2_2 <= 0L) break block16;
                    if (v15 == 0) break block17;
                    v16 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.z>";
                    break block18;
                
                }
                v15 = 7555;
            }
            v16 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.z>";
        }
        v12[v14] = v16;
        v18 = new Object[3];
        v18[2] = var4_3;
        v18[1] = v13;
        v18[0] = v10;
        ZkmStringPool.a("\u00fd", (Object)v9, (Object)v18, (long)-8508420660552391604L, (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void A(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        block15: {
            long l;
            block16: {
                Object object;
                CallSite callSite;
                block13: {
                    long l2;
                    block14: {
                        PearlCatch pearlCatch;
                        long l3;
                        block11: {
                            block12: {
                                l = (Long)objectArray[0];
                                long l4 = l = bb ^ l;
                                l2 = l4 ^ 0xB3A137D8645L;
                                l3 = l4 ^ 0x699C73FA089L;
                                callSite = ZkmStringPool.a("r", (long)-941484317151014437L, (long)l);
                                
                                pearlCatch = this;
                                if (callSite == false) break block11;
                            
                                if (pearlCatch.U == EquipTakeoffMode.Equip) break block12;
                                return;
                            }
                            pearlCatch = this;
                        }
                        
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = this.O.d(new Object[0]) * 1000.0;
                        objectArray2[0] = l3;
                        object = pearlCatch.W.a(objectArray2);
                        if (callSite == false) break block13;
                        if (object != 0) break block14;
                        return;
                    
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-950078986615245536L, (long)l);
                }
                n3 = object;
                
                n2 = n3;
                n = -1;
                if (callSite == false) break block15;
                if (n2 != n) break block16;
                return;
            
            }
            
            n2 = PearlCatch.l.player.getInventory().getSelectedSlot();
            n = n3;
        
        }
        if (n2 == n) return;
        ((KeyBindingAccessor)PearlCatch.l.options.keyHotbarSlots[n3]).setClickCount(1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] objectArray) {
        KeyBindingAccessor keyBindingAccessor;
        long l;
        long l2;
        ClientComponent8 clientComponent8;
        block29: {
            KeyBindingAccessor keyBindingAccessor2;
            block28: {
                Object object;
                CallSite callSite;
                long l3;
                long l4;
                block27: {
                    long l5;
                    block25: {
                        block26: {
                            PearlCatch pearlCatch;
                            long l6;
                            block24: {
                                clientComponent8 = (ClientComponent8)objectArray[0];
                                l2 = (Long)objectArray[1];
                                long l7 = l2 = bb ^ l2;
                                l6 = l7 ^ 0x1E53B84A77CL;
                                l4 = l7 ^ 0x774A00D37DE6L;
                                l = l7 ^ 0x2C09F9EC468L;
                                l3 = l7 ^ 0x4BF1AF2B612L;
                                l5 = l7 ^ 0xC46EFC681B0L;
                                callSite = ZkmStringPool.a("r", (long)-3371226702952883880L, (long)l2);
                                
                                pearlCatch = this;
                                if (callSite != false) break block24;
                            
                                {
                                    if (pearlCatch.U != EquipTakeoffMode.Equip) return;
                                }
                                pearlCatch = this;
                            }
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l6;
                            object = ZkmStringPool.a("\u00fd", (Object)pearlCatch, (Object)objectArray2, (long)-3176815728418024423L, (long)l2);
                            if (callSite != false) break block25;
                        
                            {
                                if (object != -1) break block26;
                                return;
                            }
                        }
                        object = ClientHelper10.a(PearlCatch.l.player.getMainHandItem());
                    }
                    
                    if (callSite != false) break block27;
                    if (object == false) {
                        return;
                    }
                
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = this.O.d(new Object[0]) * 1000.0;
                    objectArray3[0] = l5;
                    object = this.W.a(objectArray3);
                }
                if (object == false) {
                    return;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l4;
                String string = ClientComponent94.a(objectArray4);
                
                if (callSite != false) return;
            
                {
                    if (string == null) break block28;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "elytra click held: " + string;
                objectArray5[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-3190865957167033822L, (long)l2);
                return;
            }
            keyBindingAccessor = (KeyBindingAccessor)PearlCatch.l.options.keyUse;
            
            keyBindingAccessor2 = keyBindingAccessor;
        
            {
                if (keyBindingAccessor2.getClickCount() == 0) break block29;
                return;
            }
        }
        keyBindingAccessor.setClickCount(1);
        clientComponent8.a(new Object[0]);
        this.O.e(new Object[0]);
        this.W.a(new Object[0]);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = new Object[0];
        objectArray6[0] = "elytra: use click";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-3350032423927448542L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState3 moduleState3) {
        int n;
        long l;
        block125: {
            int n2;
            block126: {
                int n3;
                block124: {
                    int n4;
                    int n5;
                    block123: {
                        int n6;
                        int n7;
                        boolean bl;
                        long l2;
                        long l3;
                        long l4;
                        block121: {
                            block122: {
                                int n8;
                                int n9;
                                block120: {
                                    int n10;
                                    long l5;
                                    block119: {
                                        PearlCatch pearlCatch;
                                        boolean bl2;
                                        boolean bl3;
                                        long l6;
                                        block117: {
                                            LongState16 longState16;
                                            LongState16 longState162;
                                            boolean bl4;
                                            block118: {
                                                boolean bl5;
                                                PearlCatch pearlCatch2;
                                                block116: {
                                                    CallSite callSite;
                                                    PearlCatch pearlCatch3;
                                                    boolean bl6;
                                                    boolean bl7;
                                                    boolean bl8;
                                                    CallSite callSite2;
                                                    long l7 = l = bb ^ 0x126FF4025A42L;
                                                    long l8 = l7 ^ 0x31F525508C1AL;
                                                    long l9 = l7 ^ 0x7C755864730CL;
                                                    long l10 = l7 ^ 0x324B1F37CFBDL;
                                                    l4 = l7 ^ 0x7F50FC7E1018L;
                                                    l3 = l7 ^ 0x6E762F6E4CF3L;
                                                    l6 = l7 ^ 0x7C6EEE73383L;
                                                    l5 = l7 ^ 0x71D68C2655C0L;
                                                    l2 = l7 ^ 0x5FD6A4FE7F7BL;
                                                    CallSite callSite3 = ZkmStringPool.a("r", (long)551227300713407634L, (long)l);
                                                    
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l8;
                                                    callSite2 = ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)558628377080910665L, (long)l);
                                                
                                                    {
                                                        if (callSite2 == false) return;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l10;
                                                    
                                                    
                                                    if (!ClientComponent80.a(objectArray)) return;
                                                
                                                    bl8 = moduleState3.a(new Object[0]);
                                                
                                                    
                                                    
                                                    if (bl8) return;
                                                
                                                    bl7 = this.K.a();
                                                
                                                    
                                                    if (!bl7) {
                                                        return;
                                                    }
                                                
                                                    
                                                    
                                                    if (PearlCatch.l.player.isCreative()) return;
                                                
                                                    bl6 = PearlCatch.l.player.isSpectator();
                                                
                                                    if (bl6) {
                                                        return;
                                                    }
                                                    
                                                    pearlCatch3 = this;
                                                
                                                    {
                                                        if (pearlCatch3.U != EquipTakeoffMode.Equip) break block116;
                                                    }
                                                    
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = l9;
                                                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)547701364820918377L, (long)l);
                                                
                                                    {
                                                        if (callSite == -1) break block116;
                                                        return;
                                                    }
                                                }
                                                bl3 = PearlCatch.l.gui.screen() instanceof InventoryScreen;
                                                
                                                pearlCatch2 = this;
                                            
                                                {
                                                    if (pearlCatch2.U == EquipTakeoffMode.Equip) break block117;
                                                }
                                                this.Z = -1;
                                                
                                                this.aa = -1;
                                                bl5 = bl3;
                                            
                                                {
                                                    if (bl5) break block118;
                                                }
                                                this.Y = false;
                                                return;
                                            }
                                            
                                            
                                            if (!this.Y) return;
                                        
                                            bl4 = PearlCatch.l.player.containerMenu.getCarried().isEmpty();
                                        
                                            
                                            
                                            if (!bl4) return;
                                        
                                        
                                            {
                                                longState162 = this.X;
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = this.P.d(new Object[0]) * 1000.0;
                                            objectArray[0] = l5;
                                            
                                            if (!longState162.a(objectArray)) return;
                                            PearlCatch.l.player.closeContainer();
                                            this.P.e(new Object[0]);
                                            longState16 = this.X;
                                        
                                            longState16.a(new Object[0]);
                                            this.Y = false;
                                            Object[] objectArray3 = new Object[3];
                                            objectArray3[2] = l4;
                                            objectArray3[1] = new Object[0];
                                            objectArray3[0] = "elytra: inventory closed";
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)428465190563194962L, (long)l);
                                            return;
                                        }
                                        
                                        bl2 = bl3;
                                    
                                        {
                                            if (bl2) break block119;
                                        }
                                        this.Z = -1;
                                        this.aa = -1;
                                        this.W.a(new Object[0]);
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l6;
                                        
                                        if (ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)382818264174138134L, (long)l) == false) return;
                                    
                                        {
                                            if (PearlCatch.l.gui.screen() != null) return;
                                            pearlCatch = this;
                                        }
                                        Object[] objectArray4 = new Object[2];
                                        objectArray4[1] = this.N.d(new Object[0]) * 1000.0;
                                        objectArray4[0] = l5;
                                        if (!pearlCatch.V.a(objectArray4)) return;
                                        this.Y = true;
                                        this.N.e(new Object[0]);
                                        
                                        if (this.L.a() == SilentMode.Silent) {
                                            ClientComponent81.q = true;
                                        }
                                    
                                        ((KeyBindingAccessor)PearlCatch.l.options.keyInventory).setClickCount(1);
                                        return;
                                    }
                                    
                                    if (PearlCatch.l.player.containerMenu != PearlCatch.l.player.inventoryMenu) {
                                        return;
                                    }
                                
                                    
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = this.O.d(new Object[0]) * 1000.0;
                                    objectArray[0] = l5;
                                    if (!this.W.a(objectArray)) {
                                        return;
                                    }
                                
                                    
                                    n10 = -1;
                                
                                    {
                                        if (this.Z == n10) break block120;
                                    }
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = ContainerInput.PICKUP;
                                    objectArray[1] = this.Z;
                                    objectArray[0] = moduleState3;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)441410591656787076L, (long)l);
                                    this.Z = -1;
                                    return;
                                }
                                
                                n9 = this.aa;
                                n8 = -1;
                            
                                
                                if (n9 == n8) break block121;
                            
                                {
                                    if (!PearlCatch.l.player.containerMenu.getCarried().isEmpty()) break block122;
                                }
                                this.aa = -1;
                                return;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = ContainerInput.PICKUP;
                            objectArray[1] = this.aa;
                            objectArray[0] = moduleState3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)441410591656787076L, (long)l);
                            this.aa = -1;
                            return;
                        }
                        
                        bl = PearlCatch.l.player.containerMenu.getCarried().isEmpty();
                    
                        if (!bl) {
                            return;
                        }
                        
                        if (PearlCatch.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) {
                            return;
                        }
                    
                        Object[] objectArray = new Object[4];
                        objectArray[3] = 35;
                        objectArray[2] = 0;
                        objectArray[1] = l2;
                        objectArray[0] = ClientHelper10::a;
                        n3 = ClientComponent118.e(objectArray);
                        
                        n7 = n3;
                        n6 = -1;
                    
                        {
                            if (n7 != n6) break block123;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l3;
                        objectArray5[0] = "No elytra found";
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)345070153919989010L, (long)l);
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = l4;
                        objectArray6[1] = new Object[0];
                        objectArray6[0] = "elytra: none in the inventory";
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)428465190563194962L, (long)l);
                        this.U = EquipTakeoffMode.Done;
                        return;
                    }
                    
                    
                    if (n3 >= 9) break block124;
                
                    n5 = 36;
                    n4 = n3;
                
                    n2 = n5 + n4;
                    break block126;
                }
                n2 = n3;
            }
            n = n2;
            
            
            if (!PearlCatch.l.player.getItemBySlot(EquipmentSlot.CHEST).isEmpty()) break block125;
        
            Object[] objectArray = new Object[3];
            objectArray[2] = ContainerInput.QUICK_MOVE;
            objectArray[1] = n;
            objectArray[0] = moduleState3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)441410591656787076L, (long)l);
            return;
        
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = ContainerInput.PICKUP;
        objectArray[1] = n;
        objectArray[0] = moduleState3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)441410591656787076L, (long)l);
        this.Z = 8 - EquipmentSlot.CHEST.getIndex();
        this.aa = n;
    }

    private void C(Object[] objectArray) {
        ModuleState3 moduleState3 = (ModuleState3)objectArray[0];
        int n = (Integer)objectArray[1];
        ContainerInput containerInput = (ContainerInput)objectArray[2];
        PearlCatch.l.gameMode.handleContainerInput(PearlCatch.l.player.containerMenu.containerId, n, 0, containerInput, (Player)PearlCatch.l.player);
        this.O.e(new Object[0]);
        this.W.a(new Object[0]);
        this.X.a(new Object[0]);
        moduleState3.b(new Object[]{true});
    }

    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x48DB11517DAL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)1277448994794882010L, (long)l)), string, GuiIcon.WARNING, YellowRedMode.Yellow);
        ClientComponent145.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void E(Object[] objectArray) {
        long l;
        String string;
        long l2;
        block5: {
            l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = bb ^ l2) ^ 0x7A166ED72B9DL;
            CallSite callSite = ZkmStringPool.a("r", (long)4522607959299552941L, (long)l2);
            
            if (callSite != false) return;
        
            if (!string.equals(this.T)) break block5;
            return;
        }
        this.T = string;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[]{string};
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.E>";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4501123065619059671L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void F(Object[] objectArray) {
        Object[] objectArray2;
        String string;
        block5: {
            string = (String)objectArray[0];
            objectArray2 = (Object[])objectArray[1];
            long l = (Long)objectArray[2];
            l = bb ^ l;
            
            if (!y) return;
        
            if (PearlCatch.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray2);
        int n = PearlCatch.l.player.tickCount;
        String string3 = this.c;
        System.out.println("[" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.F>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mc.F>" + string2);
    }

    static {
        bb = 136794368334311L;
        fb = new HashMap(13);
        x = new PearlCatch();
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

