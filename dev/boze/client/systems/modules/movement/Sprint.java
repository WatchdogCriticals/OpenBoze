/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.StrongStrictMode2;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.KeybindHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public class Sprint
extends Module {
    public static final Sprint x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ToggleOption C;
    private final ValueSetting2 D;
    private final ValueSetting2 E;
    private final KeybindSetting F;
    private float G;
    private float H;
    private float I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private int N;
    private float O;
    private static final long P;
    private static final Map S;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = P ^ l) ^ 0x2E81644178ACL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7438833734139054285L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-7455028961175761525L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != NCPGrimMode.Ghost) break block8;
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
    private boolean b() {
        Sprint sprint;
        long l;
        block7: {
            l = P ^ 0x178ED7C6D3F6L;
            long l2 = l ^ 0x63DFACEA4D5BL;
            CallSite callSite = ZkmStringPool.a("r", (long)5698054402200903907L, (long)l);
            
            sprint = this;
            if (callSite == null) break block7;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)sprint, (Object)objectArray, (long)5557881550890724171L, (long)l) != false) return false;
            }
            sprint = this;
        }
        
        if (sprint.y.a() != NCPGrimMode.NCP) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Object object;
        block13: {
            Sprint sprint;
            CallSite callSite;
            long l;
            block14: {
                block12: {
                    l = (Long)objectArray[0];
                    long l2 = (l = P ^ l) ^ 0x28986AD78CE5L;
                    callSite = ZkmStringPool.a("r", (long)-8165653886301576867L, (long)l);
                    
                    sprint = this;
                    if (callSite == null) break block12;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)sprint, (Object)objectArray2, (long)-8313710242358351115L, (long)l) != false) break block13;
                    }
                    sprint = this;
                }
                
                if (l < 0L || callSite == null) break block14;
            
                {
                    if (sprint.y.a() != NCPGrimMode.Grim) break block13;
                }
                sprint = this;
            }
            
            object = ZkmStringPool.a("\u00fd", (Object)sprint, (Object)new Object[0], (long)-8188493721104898111L, (long)l);
            if (callSite == null) return (boolean)object;
            if (object == false) break block13;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public Sprint() {
        long l;
        long l2 = l = P ^ 0x19A49E95F0E3L;
        long l3 = l2 ^ 0x2A029D341C47L;
        long l4 = l2 ^ 0x77D7CFBFABA4L;
        super("Sprint", "Makes you sprint automatically", HudGraphMode.Movement, l4);
        this.y = new ModeOption("Mode", NCPGrimMode.NCP, "Mode for sprinting", () -> {
            Object object;
            block2: {
                block3: {
                    long l = P ^ 0x4F428B8AA7B0L;
                    long l2 = l ^ 0xC269776DB3AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)4275559293719499941L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)4259358578758463005L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ValueSetting2("JumpDelay", 0, 0, 10, 1, "Ticks to wait after jumping before sprinting again\n0 to disable", this::b);
        this.A = new ToggleOption("Rage", true, "Sprint in every direction", () -> {
            long l = P ^ 0x61F9D0816E83L;
            return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (long)-970626368502701702L, (long)l);
        });
        this.B = new ModeOption("Instant", StrongStrictMode2.Off, "Accelerate instantly\n - Off: Disabled\n - Strong: Directly sets movement velocity\n - Strict: Modifies movement speed calculation\n", () -> {
            Object object;
            CallSite callSite;
            long l;
            block7: {
                l = P ^ 0x5CF6959C157AL;
                callSite = ZkmStringPool.a("r", (long)-8529882349463935377L, (long)l);
                
                object = this.z.a(new Object[0]);
                if (callSite == null) break block7;
            
                {
                    if (object) return false;
                }
                object = ZkmStringPool.a("\u00fd", (Object)this, (long)-8539219091584869757L, (long)l);
            }
            
            if (callSite == null) return object;
            if (!object) return false;
            return true;
        
        });
        this.C = new ToggleOption("Pulsate", false, "Pulsate instant sprint\nThis turns on instant for x (Duration) ticks, then turns it off for y (Interval) ticks, then repeats", () -> {
            Object object;
            block13: {
                CallSite callSite;
                long l;
                block14: {
                    Sprint sprint;
                    block12: {
                        l = P ^ 0x7E34EA9E8C77L;
                        callSite = ZkmStringPool.a("r", (long)1194271870112857954L, (long)l);
                        
                        sprint = this;
                        if (callSite == null) break block12;
                    
                        {
                            if (sprint.B.a() == StrongStrictMode2.Off) break block13;
                        }
                        sprint = this;
                    }
                    
                    object = ZkmStringPool.a("\u00fd", (Object)sprint, (long)1185497529733284750L, (long)l);
                    if (callSite == null) break block14;
                
                    {
                        if (object == false) break block13;
                    }
                    object = this.z.a(new Object[0]);
                }
                
                if (callSite == null) return (boolean)object;
                if (object != false) break block13;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.D = new ValueSetting2("Duration", 10, 1, 80, 1, "Pulse duration\nTicks to instant sprint for", () -> {
            Object object;
            block8: {
                Sprint sprint;
                CallSite callSite;
                long l;
                block7: {
                    l = P ^ 0x6C0EF18D489L;
                    callSite = ZkmStringPool.a("r", (long)5218720908597208988L, (long)l);
                    
                    sprint = this;
                    if (callSite == null) break block7;
                
                    {
                        if (sprint.B.a() == StrongStrictMode2.Off) break block8;
                    }
                    sprint = this;
                }
                
                object = ZkmStringPool.a("\u00fd", (Object)sprint, (long)5228049477396159344L, (long)l);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.C, l3);
        this.E = new ValueSetting2("Interval", 10, 1, 80, 1, "Pulse interval\nThe ticks to wait in-between pulses of instant sprint", () -> {
            Object object;
            block8: {
                Sprint sprint;
                CallSite callSite;
                long l;
                block7: {
                    l = P ^ 0x4FBD9FD34865L;
                    callSite = ZkmStringPool.a("r", (long)-3134269524361299088L, (long)l);
                    
                    sprint = this;
                    if (callSite == null) break block7;
                
                    {
                        if (sprint.B.a() == StrongStrictMode2.Off) break block8;
                    }
                    sprint = this;
                }
                
                object = ZkmStringPool.a("\u00fd", (Object)sprint, (long)-3143079119444064356L, (long)l);
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.C, l3);
        this.F = new KeybindSetting("NoSprint", ClientComponent113.a(new Object[0]), "Override sprint and walk normally when bind held");
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.N = -1;
        this.O = -420.0f;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        long l;
        block88: {
            boolean bl;
            double d;
            long l2;
            block84: {
                boolean bl2;
                block83: {
                    LocalPlayer localPlayer;
                    long l3;
                    block81: {
                        int n;
                        Sprint sprint;
                        block80: {
                            Object object;
                            block79: {
                                l = (Long)objectArray[0];
                                long l4 = l = P ^ l;
                                l3 = l4 ^ 0x5D7D8AA38639L;
                                l2 = l4 ^ 0x687275B0D364L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-1085665718212714722L, (long)l);
                                
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1144031276216428158L, (long)l);
                                if (callSite == null) return (boolean)object;
                            
                                {
                                    if (object == false) break block79;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (long)-1148509710516296718L, (long)l) != false) break block80;
                                }
                            }
                            object = false;
                            return (boolean)object;
                        }
                        
                        
                        if (this.B.a() != StrongStrictMode2.Strict) return false;
                    
                        sprint = this;
                    
                        
                        n = sprint.z.a(new Object[0]);
                    
                        {
                            if (n == 0) break block81;
                            return false;
                        }
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    
                    
                    if (this.F.a(new Object[0]).d(objectArray2)) {
                        return false;
                    }
                
                
                    
                    if (ZkmStringPool.a("\u00fd", (Object)Speed.x, (Object)new Object[0], (long)-1144031276216428158L, (long)l) != false) {
                        return false;
                    }
                
                    
                    localPlayer = Sprint.l.player;
                
                    {
                        if (localPlayer != null) break block83;
                        return false;
                    }
                }
                
                bl2 = Sprint.l.player.onGround();
            
                {
                    if (bl2) break block84;
                    return false;
                }
            }
            
            
            if (Sprint.l.player.getFoodData().getFoodLevel() <= 6) {
                return false;
            }
        
        
            
            
            if (Sprint.l.player.isFallFlying()) {
                return false;
            }
        
        
            
            
            if (Sprint.l.player.getFluidHeight(FluidTags.LAVA) > 0.0) {
                return false;
            }
        
        
            
            double d2 = Sprint.l.player.getFluidHeight(FluidTags.WATER) - 0.0;
            d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
        
            
            if (d > 0) {
                return false;
            }
        
            
            if (Sprint.l.player.getPose() != Pose.STANDING) {
                return false;
            }
        
            
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            bl = BaritoneBlockHelper.c(objectArray3);
        
            {
                if (!bl) break block88;
                return false;
            }
        }
        
        
        if (this.C.a() == false) return true;
    
    
        {
            if (this.J >= this.E.a(new Object[0])) return true;
            return false;
        }
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = this.E.a(new Object[0]);
        this.K = 0;
        this.L = 0;
        this.M = false;
        this.I = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeybindHelper keybindHelper) {
        long l = P ^ 0x2AA9C882707L;
        long l2 = l ^ 0x36DBC2F8CD35L;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (long)-4970910595184482050L, (long)l) != false) {
            return;
        }
    
        
        if (keybindHelper.a(new Object[0]) != Sprint.l.options.keySprint) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (this.F.a(new Object[0]).d(objectArray)) return;
        }
        keybindHelper.a(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(ModuleState15 var1_1) {
        block100: {
            block99: {
                block98: {
                    block97: {
                        block96: {
                            block95: {
                                v0 = var2_2 = Sprint.P ^ 90047810238669L;
                                var4_3 = v0 ^ 22647125012494L;
                                var6_4 = v0 ^ 111689513898751L;
                                var8_5 = ZkmStringPool.a("r", (long)7217238447968357336L, (long)var2_2);
                                
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)7298745744341946446L, (long)var2_2);
                            
                                {
                                    if (v2 == false) return;
                                }
                                
                                
                                if (Sprint.l.player.isPassenger() != false) return;
                            
                                v6 = Sprint.l.player.isShiftKeyDown();
                            
                                
                                
                                if (v6 != false) return;
                            
                                v9 = new Object[1];
                                v9[0] = var6_4;
                                v10 = this.F.a(new Object[0]).d(v9);
                            
                                
                                
                                if (v10 != false) return;
                            
                                cfr_temp_0 = this.G - 0.0f;
                                v13 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            
                                
                                
                                if (v13 != false) break block95;
                            
                            
                                {
                                    if (this.H != 0.0f) break block95;
                                }
                                return;
                            }
                            
                            
                            if (!var1_1.a(new Object[0])) break block96;
                        
                            this.I = -420.0f;
                            return;
                        
                        }
                        
                        
                        if (this.N != Sprint.l.player.tickCount) break block97;
                    
                    
                        {
                            if (this.O == -420.0f) break block97;
                        }
                        var1_1.d = this.O;
                        var1_1.a(new Object[0]);
                        return;
                    }
                    this.I = Sprint.l.player.getYRot();
                    
                    
                    if (this.G != 0.0f) break block98;
                
                
                    {
                        if (this.H != 0.0f) break block98;
                    }
                    this.I = -420.0f;
                    return;
                }
                
                
                if (this.G == 0.0f) ** GOTO lbl-1000
            
            
                {
                    if (!(this.H > 0.0f)) ** GOTO lbl136
                }
                
                this.I = this.I + (float)(this.G > 0.0f ? -45 : 45);
                break block99;
lbl136:
                // 1 sources

                cfr_temp_1 = this.H - 0.0f;
                v33 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
            
                
                
                if (v33 >= 0) break block99;
            
            
                {
                    v38 = this;
                    v38.I = v38.I + (float)(this.G > 0.0f ? 45 : -45);
                }
            }
            
            cfr_temp_2 = this.G - 0.0f;
            v39 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
        
            
            if (v39 >= 0) ** GOTO lbl203
            this.I += 180.0f;
        
lbl-1000:
            // 1 sources

            {
                cfr_temp_3 = this.H - 0.0f;
                v44 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
            }
            
            if (v44 == false) break block100;
        
            {
                if (!(this.H > 0.0f)) ** GOTO lbl-1000
            }
            this.I -= 90.0f;
            break block100;
lbl-1000:
            // 1 sources

            {
                cfr_temp_4 = this.H - 0.0f;
                v50 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
            }
            
            if (v50 < 0) {
                this.I += 90.0f;
            }
        
        }
        this.I %= 360.0f;
        var1_1.d = this.I;
        var1_1.b(new Object[]{true});
        this.N = Sprint.l.player.tickCount;
        this.O = this.I;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(BooleanState booleanState) {
        block54: {
            block53: {
                BooleanState booleanState2;
                float f;
                CallSite callSite;
                long l;
                long l2;
                block57: {
                    boolean bl;
                    block51: {
                        block52: {
                            float f2;
                            block56: {
                                boolean bl2;
                                block49: {
                                    block50: {
                                        block55: {
                                            block45: {
                                                Object object;
                                                block48: {
                                                    Sprint sprint;
                                                    long l3;
                                                    block47: {
                                                        block46: {
                                                            block44: {
                                                                long l4 = l2 = P ^ 0x7E02750F57D9L;
                                                                long l5 = l4 ^ 0x3B7F6765DF1AL;
                                                                l3 = l4 ^ 0x4A732B7FBDEBL;
                                                                l = l4 ^ 0x7BE68EDCEC45L;
                                                                callSite = ZkmStringPool.a("r", (long)-3801909144986802996L, (long)l2);
                                                                
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l5;
                                                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3864522297417662630L, (long)l2);
                                                                if (callSite == null) break block44;
                                                            
                                                                {
                                                                    if (object == false) break block45;
                                                                }
                                                                object = Sprint.l.player.isPassenger();
                                                            }
                                                            
                                                            if (callSite == null) break block46;
                                                        
                                                            {
                                                                if (object != false) break block45;
                                                            }
                                                            object = ClientComponent34.a.a(new Object[0]);
                                                        }
                                                        
                                                        if (callSite == null) break block47;
                                                    
                                                        {
                                                            if (object != false) break block45;
                                                        }
                                                        object = Sprint.l.player.isShiftKeyDown();
                                                    }
                                                    
                                                    if (callSite == null) break block48;
                                                
                                                    {
                                                        if (object != false) break block45;
                                                        sprint = this;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l3;
                                                    object = sprint.F.a(new Object[0]).d(objectArray);
                                                }
                                                if (object == false) break block55;
                                            }
                                            return;
                                        }
                                        
                                        bl2 = booleanState.b;
                                        if (callSite == null) break block49;
                                    
                                        {
                                            if (!bl2) break block50;
                                        }
                                        f2 = 1.0f;
                                        break block56;
                                    }
                                    bl2 = booleanState.c;
                                }
                                
                                f2 = bl2 ? -1.0f : 0.0f;
                            
                            }
                            
                            this.G = f2;
                            Sprint sprint = this;
                            bl = booleanState.d;
                            if (callSite == null) break block51;
                        
                            {
                                if (!bl) break block52;
                            }
                            f = 1.0f;
                            break block57;
                        }
                        bl = booleanState.e;
                    }
                    
                    f = bl ? -1.0f : 0.0f;
                
                }
                
                sprint.H = f;
                booleanState2 = booleanState;
                if (callSite == null) break block53;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    if (!booleanState2.a(objectArray)) break block54;
                }
                booleanState.a(new Object[0]);
                booleanState2 = booleanState;
            }
            booleanState2.b = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        block14: {
            CallSite callSite;
            block13: {
                long l2 = l = P ^ 0x451D9254AD0EL;
                long l3 = l2 ^ 0x60803E25CDL;
                long l4 = l2 ^ 0x73B5F062B633L;
                callSite = ZkmStringPool.a("r", (long)3597211553287069211L, (long)l);
                
                Object[] objectArray = new Object[3];
                objectArray[2] = true;
                objectArray[1] = l4;
                objectArray[0] = NCPGrimMode4.NCP;
                object = clientComponent5.b(objectArray);
                if (callSite == null) break block13;
                if (object) {
                    return;
                }
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3497412819791119757L, (long)l);
            }
            
            if (callSite == null) break block14;
        
            {
                if (!object) return;
                float f = this.I - -420.0f;
                object = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            }
        }
        
        if (!object) return;
        clientComponent5.b(new Object[]{true});
        clientComponent5.e = this.I;
        clientComponent5.f = Sprint.l.player.getXRot();
        Sprint sprint = this;
    
        sprint.I = -420.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=35)
    public void a(ModuleState17 moduleState17) {
        int n;
        long l;
        block73: {
            Object object;
            CallSite callSite;
            long l2;
            long l3;
            long l4;
            block72: {
                block71: {
                    block69: {
                        block70: {
                            block68: {
                                block67: {
                                    long l5;
                                    block65: {
                                        block66: {
                                            int n2;
                                            block64: {
                                                Sprint sprint;
                                                block63: {
                                                    Object object2;
                                                    block62: {
                                                        long l6 = l = P ^ 0x25B89C12EDFEL;
                                                        l5 = l6 ^ 0x11C9C26207CCL;
                                                        l4 = l6 ^ 0x5D9BDCFC0267L;
                                                        l3 = l6 ^ 0x508EF96FB372L;
                                                        l2 = l6 ^ 0x24C63D715291L;
                                                        callSite = ZkmStringPool.a("r", (long)8150315192524021483L, (long)l);
                                                        
                                                        object2 = ZkmStringPool.a("\u00fd", (Object)this, (long)8213123386878419463L, (long)l);
                                                        if (callSite == null) break block62;
                                                    
                                                        {
                                                            if (object2 == false) return;
                                                        }
                                                        object2 = moduleState17.f;
                                                    }
                                                    if (object2 != false) {
                                                        return;
                                                    }
                                                    
                                                    sprint = this;
                                                    if (callSite == null) break block63;
                                                
                                                    {
                                                        if (sprint.B.a() != StrongStrictMode2.Strong) return;
                                                    }
                                                    sprint = this;
                                                }
                                                
                                                object = sprint.z.a(new Object[0]);
                                                if (callSite == null) break block64;
                                                if (object != 0) {
                                                    return;
                                                }
                                            
                                                object = this.C.a();
                                            }
                                            
                                            if (callSite == null) break block65;
                                        
                                            {
                                                if (object == 0) break block66;
                                                n2 = this.J++;
                                            }
                                            if (n2 < this.E.a(new Object[0])) {
                                                this.K = 0;
                                                return;
                                            }
                                        }
                                        object = ZkmStringPool.a("\u00fd", (Object)Speed.x, (Object)new Object[0], (long)8208612044475160695L, (long)l);
                                    }
                                    
                                    if (callSite == null) break block67;
                                    if (object != 0) {
                                        return;
                                    }
                                
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l5;
                                    object = this.F.a(new Object[0]).d(objectArray);
                                }
                                
                                if (callSite == null) break block68;
                                if (object != 0) {
                                    return;
                                }
                            
                                object = Sprint.l.player.getFoodData().getFoodLevel();
                            }
                            
                            if (callSite == null) break block69;
                        
                            {
                                if (object > 6) break block70;
                                return;
                            }
                        }
                        object = Sprint.l.player.isFallFlying();
                    }
                    
                    if (callSite == null) break block71;
                    if (object != 0) {
                        return;
                    }
                
                    double d = Sprint.l.player.getFluidHeight(FluidTags.LAVA) - 0.0;
                    object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                }
                
                if (callSite == null) break block72;
                if (object > 0) {
                    return;
                }
            
                
                double d = Sprint.l.player.getFluidHeight(FluidTags.WATER) - 0.0;
                object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            
            }
            if (object > 0) {
                return;
            }
            
            if (Sprint.l.player.getPose() != Pose.STANDING) {
                return;
            }
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (BaritoneBlockHelper.c(objectArray)) {
                return;
            }
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = ClientComponent94.a(objectArray);
            Vec3 vec3 = ClientComponent94.a(objectArray2);
            
            moduleState17.e = new Vec3(vec3.x, moduleState17.e.y, vec3.z);
            moduleState17.f = true;
            n = this.C.a().booleanValue();
            if (callSite == null) break block73;
        
            {
                if (n == 0) return;
                ++this.K;
                n = this.K;
            }
        }
        
        if (n < this.D.a(new Object[0])) return;
        this.K = 0;
        Sprint sprint = this;
    
        sprint.J = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        block108: {
            block109: {
                block107: {
                    block105: {
                        block106: {
                            block104: {
                                block102: {
                                    block103: {
                                        block101: {
                                            v0 = var2_2 = Sprint.P ^ 6095258588065L;
                                            var4_3 = v0 ^ 54951821310355L;
                                            var6_4 = v0 ^ 128866181702945L;
                                            var8_5 = ZkmStringPool.a("r", (long)-8123195960651751244L, (long)var2_2);
                                            
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (long)-8095853618177205160L, (long)var2_2) == false) {
                                                return;
                                            }
                                        
                                            v2 = new Object[1];
                                            v2[0] = var4_3;
                                            
                                            
                                            if (!this.F.a(new Object[0]).d(v2)) {
                                            }
                                            ** GOTO lbl32
                                        
                                            v4 = Sprint.l.player.horizontalCollision;
                                        
                                            
                                            
                                            if (!v4) break block101;
                                        
lbl32:
                                            // 2 sources

                                            var1_1.a.setSprinting(false);
                                            return;
                                        
                                        }
                                        
                                        
                                        if (this.z.a(new Object[0]) <= 0) break block102;
                                    
                                    
                                        {
                                            v12 = Sprint.l.player.onGround();
                                            if (!v12) break block103;
                                        }
                                        v13 = this.L--;
                                        
                                        
                                        if (v13 > 0) {
                                            return;
                                        }
                                        break block102;
                                    
                                    
                                    }
                                    this.L = this.z.a(new Object[0]);
                                    return;
                                }
                                
                                cfr_temp_0 = var1_1.a.zza - 0.0f;
                                v16 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            
                                
                                if (v16 > 0) break block104;
                            
                                {
                                    if (Sprint.l.gui.screen() == null) ** GOTO lbl-1000
                                    v22 = this.M;
                                }
                                if (!v22) ** GOTO lbl-1000
                            }
                            
                            var1_1.a.setSprinting(true);
                            this.M = false;
                        
lbl-1000:
                            // 2 sources

                            {
                                v25 = this.A.a();
                            }
                            
                            if (!v25) break block105;
                        
                            {
                                if (var1_1.a.zza != 0.0f) break block106;
                            }
                            if (var1_1.a.xxa == 0.0f) break block105;
                        }
                        var1_1.a.setSprinting(true);
                    }
                    
                    v31 = Sprint.l;
                
                    {
                        if (v31.gui.screen() != null) break block107;
                    }
                    v34 = Sprint.l;
                    
                    if (!v34.player.isSprinting()) break block107;
                
                    v36 = true;
                    break block109;
                }
                v36 = false;
            }
            
            this.M = v36;
            v37 = this;
        
            {
                if (v37.B.a() != StrongStrictMode2.Strict) return;
            }
            
            v40 = this.z.a(new Object[0]);
        
            {
                if (v40 != 0) return;
            }
            
            
            if (this.C.a() == false) return;
        
            v44 = this.J++;
        
            
            
            if (v44 >= this.E.a(new Object[0])) break block108;
        
            this.K = 0;
            return;
        
        }
        v49 = new Object[1];
        v49[0] = var6_4;
        
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)-8312639934133093789L, (long)var2_2) == false) return;
    
    
        {
            ++this.K;
            v53 = this.K;
        }
        
        if (v53 < this.D.a(new Object[0])) return;
        this.K = 0;
        v54 = this;
    
        v54.J = 0;
    }

    static {
        P = 28260944681611L;
        S = new HashMap(13);
        x = new Sprint();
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

