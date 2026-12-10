/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SemiFullMode2;
import dev.boze.client.enums.StrictMode2;
import dev.boze.client.enums.VanillaNCPMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.KeybindHelper;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Speed
extends Module {
    public static final Speed x;
    public static boolean y;
    private final ModeOption z;
    public final ValueSetting9 A;
    public final ToggleOption B;
    public final SliderOption C;
    public final ToggleOption D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ModeOption G;
    public boolean H;
    public final SliderOption I;
    public final ToggleOption J;
    public final ValueSetting2 K;
    public final ToggleOption L;
    public final ValueSetting9 M;
    public final ValueSetting2 N;
    public final ToggleOption O;
    public final SliderOption P;
    public final ToggleOption Q;
    public final ModeOption R;
    public final SliderOption S;
    public final RangeSliderOption T;
    private static final long U;
    private static final Map X;
    private static final long Y;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = U ^ l;
            
            if (!y) return;
        
            if (Speed.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/nA.a>" + Speed.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/nA.a>" + string);
    }

    public Speed() {
        long l;
        long l2 = l = U ^ 0x5137EFDA99EL;
        long l3 = l2 ^ 0x5E1E891C625DL;
        long l4 = l2 ^ 0x4104AD4EFA11L;
        long l5 = l2 ^ 0x3CBDB97D5BEL;
        super("Speed", "Makes you move faster\nGhost only works with GhostRotations -> Silent on\n", HudGraphMode.Movement, l5);
        this.z = new ModeOption("Mode", VanillaNCPMode.Grim, "Mode for speed\n - Vanilla: Vanilla speed\n - Grim: Grim Strafe\n - NCP: NCP Strafe\n - Ghost: Ghost Strafe\n - BHop: Generic BHop, customizable speed\n - OnGround: OnGround (packet) speed\nGhost only works with GhostRotations -> Silent on\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = U ^ 0x40EDC3D149F2L;
                    long l2 = l ^ 0x6B222B6D121FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-974781277929443230L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-992710515112089800L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new ValueSetting9("Speed", 1.0f, 0.1f, 50.0f, 0.02f, "Speed multiplier");
        this.B = new ToggleOption("UseTimer", true, "Use timer to go slightly faster", () -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            long l;
            block7: {
                l = U ^ 0x5FD270BFE8C9L;
                long l2 = l ^ 0x744C77981A8BL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)5999919126368145753L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5899847343691410486L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Grim;
                if (callSite2 != null) break block7;
            
                {
                    if (callSite == vanillaNCPMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5899847343691410486L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Ghost;
            }
            
            if (callSite == vanillaNCPMode) return false;
            return true;
        
        });
        this.C = new SliderOption("TimerSpeed", 1.087, 1.0, 1.5, 0.001, "Timer speed\nDefault is 1.087\n", () -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block10: {
                Speed speed;
                l = U ^ 0x176BD7520146L;
                long l2 = l ^ 0x3CF5D075F304L;
                callSite2 = ZkmStringPool.a("r", (long)-4986410500191209258L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5156833367400921671L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Grim;
                if (callSite2 != null) break block10;
            
                {
                    if (callSite == vanillaNCPMode) return false;
                    speed = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)speed, (Object)objectArray, (long)-5156833367400921671L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Ghost;
            }
            if (callSite == vanillaNCPMode) return false;
            
            boolean bl = this.B.a();
            if (callSite2 != null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.D = new ToggleOption("WhileSneaking", false, "Speed while sneaking", () -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            long l;
            block7: {
                l = U ^ 0x380091C499FEL;
                long l2 = l ^ 0x139E96E36BBCL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)2482778047900917870L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2366377947360222465L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Grim;
                if (callSite2 != null) break block7;
            
                {
                    if (callSite == vanillaNCPMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2366377947360222465L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Ghost;
            }
            
            if (callSite == vanillaNCPMode) return false;
            return true;
        
        });
        this.E = new ToggleOption("InLiquid", true, "Speed in liquids");
        this.F = new ToggleOption("InWebs", true, "Speed in webs");
        this.G = new ModeOption("WhileFlying", StrictMode2.Off, "Speed while flying (elytra)\n - On: Speed while flying\n - Off: No speed while flying\n - Strict: No speed while flying, wait until on ground\n");
        this.H = false;
        this.I = new SliderOption("AccelSpeed", 1.0, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            boolean bl;
            long l = U ^ 0x6AB6DC17B0FDL;
            long l2 = l ^ 0x4128DB3042BFL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)708264171030606850L, (long)l) == VanillaNCPMode.Vanilla;
        
            return bl;
        });
        this.J = new ToggleOption("AvoidUnloaded", true, "Avoid flying into unloaded chunks", () -> {
            boolean bl;
            long l = U ^ 0x40BBBDC87384L;
            long l2 = l ^ 0x6B25BAEF81C6L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3842299940722854021L, (long)l) == VanillaNCPMode.Vanilla;
        
            return bl;
        });
        this.K = new ValueSetting2("Ticks", 5, 1, (int)Y, 1, "Amount of ticks to simulate\nHigher value = less chance of rubber-banding", () -> {
            boolean bl;
            long l = U ^ 0x868BE9BED42L;
            long l2 = l ^ 0x23F6B9BC1F00L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6082991304221272509L, (long)l) == VanillaNCPMode.Vanilla;
        
            return bl;
        }, this.J, l3);
        this.L = new ToggleOption("Strict", true, "Makes speed work better on stricter servers", () -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            long l;
            block7: {
                l = U ^ 0x9B501DB4FBDL;
                long l2 = l ^ 0x222B06FCBDFFL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-849024396091034067L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-678880805679363262L, (long)l);
                vanillaNCPMode = VanillaNCPMode.BHop;
                if (callSite2 != null) break block7;
            
                {
                    if (callSite == vanillaNCPMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-678880805679363262L, (long)l);
                vanillaNCPMode = VanillaNCPMode.NCP;
            }
            
            if (callSite != vanillaNCPMode) return false;
            return true;
        
        });
        this.M = new ValueSetting9("HopReduction", 0.0f, 0.0f, 1.0f, 0.05f, "Hop reduction", () -> {
            boolean bl;
            long l = U ^ 0x3579C1F18FFBL;
            long l2 = l ^ 0x1EE7C6D67DB9L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3950252043138779908L, (long)l) == VanillaNCPMode.BHop;
        
            return bl;
        });
        this.N = new ValueSetting2("HopPulse", 0, 0, 5, 1, "Hop pulse", () -> {
            boolean bl;
            long l = U ^ 0x1D3436C32F21L;
            long l2 = l ^ 0x36AA31E4DD63L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7635794893088035874L, (long)l) == VanillaNCPMode.BHop;
        
            return bl;
        });
        this.O = new ToggleOption("CrystalBoost", false, "Use crystal explosions to go faster momentarily", () -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            long l;
            block7: {
                l = U ^ 0x1A0884089D90L;
                long l2 = l ^ 0x3196832F6FD2L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)2745713024970630144L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2646201491642472815L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Ghost;
                if (callSite2 != null) break block7;
            
                {
                    if (callSite == vanillaNCPMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2646201491642472815L, (long)l);
                vanillaNCPMode = VanillaNCPMode.Grim;
            }
            
            if (callSite == vanillaNCPMode) return false;
            return true;
        
        });
        this.P = new SliderOption("Factor", 1.0, 0.1, 2.0, 0.05, "Boost factor", l4, this.O);
        this.Q = new ToggleOption("NoJump", false, "Don't jump", () -> {
            boolean bl;
            long l = U ^ 0x79465E307998L;
            long l2 = l ^ 0x52D859178BDAL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4561775396083876505L, (long)l) == VanillaNCPMode.Grim;
        
            return bl;
        });
        this.R = new ModeOption("Boost", SemiFullMode2.Semi, "Slightly boost sprint jumping speed\n - Off: Disabled\n - Semi: Boost diagonal input\n - Full: Boost all input\nNote: Full won't let you walk fully straight\n", () -> {
            boolean bl;
            long l = U ^ 0x5F681CA23CB7L;
            long l2 = l ^ 0x74F61B85CEF5L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8818479783024265144L, (long)l) == VanillaNCPMode.Grim;
        
            return bl;
        });
        this.S = new SliderOption("EntityBoost", 0.0, 0.0, 0.5, 0.05, "Boost when passing by entities", () -> {
            boolean bl;
            long l = U ^ 0xD5ADAB74CC5L;
            long l2 = l ^ 0x26C4DD90BE87L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-726164281916487622L, (long)l) == VanillaNCPMode.Grim;
        
            return bl;
        });
        this.T = new RangeSliderOption("AimSpeed", new double[]{4.0, 6.0}, 2.0, 10.0, 0.1, "Aim speed", () -> {
            boolean bl;
            long l = U ^ 0x18293DECA273L;
            long l2 = l ^ 0x33B73ACB5031L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1970940688855033484L, (long)l) == VanillaNCPMode.Ghost;
        
            return bl;
        });
        this.A.d(new Object[]{() -> {
            VanillaNCPMode vanillaNCPMode;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block16: {
                Speed speed;
                long l2;
                block15: {
                    l = U ^ 0x642C5114EF88L;
                    l2 = l ^ 0x4FB256331DCAL;
                    callSite2 = ZkmStringPool.a("r", (long)6053617823129130520L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6242354226025540471L, (long)l);
                    vanillaNCPMode = VanillaNCPMode.Ghost;
                    if (callSite2 != null) break block15;
                
                    {
                        if (callSite == vanillaNCPMode) return false;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6242354226025540471L, (long)l);
                    vanillaNCPMode = VanillaNCPMode.Grim;
                }
                
                if (callSite2 != null) break block16;
            
                {
                    if (callSite == vanillaNCPMode) return false;
                    speed = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)speed, (Object)objectArray, (long)6242354226025540471L, (long)l);
                vanillaNCPMode = VanillaNCPMode.NCP;
            }
            if (callSite != vanillaNCPMode) return true;
            
            boolean bl = this.L.a();
            if (callSite2 != null) return bl;
            if (bl) return false;
            return true;
        
        }});
        this.p = true;
    }

    public VanillaNCPMode a(Object[] objectArray) {
        VanillaNCPMode vanillaNCPMode;
        long l = (Long)objectArray[0];
        long l2 = (l = U ^ l) ^ 0x714E184A1443L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        vanillaNCPMode = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-836203435034025628L, (long)l) != false ? VanillaNCPMode.Ghost : (VanillaNCPMode)this.z.a();
    
        return vanillaNCPMode;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x2908F4D1EBEEL;
        long l4 = l2 ^ 0x1947D6014A14L;
        long l5 = l2 ^ 0x6B099E8EB078L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = this;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-354824893846223163L, (long)l), (Object)objectArray3, (long)-490019321284304988L, (long)l), (Object)objectArray4, (long)-271762253377713117L, (long)l);
    }

    @Override
    public void l() {
        long l;
        long l2 = l = U ^ 0x59ED2A1BC6CL;
        long l3 = l2 ^ 0x6C01BFD915B8L;
        long l4 = l2 ^ 0x21D039D933BFL;
        long l5 = l2 ^ 0x2E00D5864E2EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)379759955506133139L, (long)l), (Object)objectArray2, (long)532936650264519154L, (long)l), (Object)objectArray3, (long)546700842160368929L, (long)l);
    }

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        long l;
        long l2 = l = U ^ 0x466AC68E772AL;
        long l3 = l2 ^ 0x2FF5ABF6DEFEL;
        long l4 = l2 ^ 0x6DF4C1A98568L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3601913923538537515L, (long)l), (Object)objectArray2, (long)-3737111399900222796L, (long)l), (Object)new Object[]{moduleState10}, (long)-3676334764724839988L, (long)l);
    }

    @EventHandler
    private void a(ModuleState17 moduleState17) {
        long l;
        long l2 = l = U ^ 0x6967D4C62718L;
        long l3 = l2 ^ 0xF8B9BE8ECCL;
        long l4 = l2 ^ 0x22B98E14B247L;
        long l5 = l2 ^ 0x42F9D3E1D55AL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = moduleState17;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7047780113467055129L, (long)l), (Object)objectArray2, (long)-7200917196314625402L, (long)l), (Object)objectArray3, (long)-7058452713600965570L, (long)l);
    }

    @EventHandler
    private void a(ModuleState20 moduleState20) {
        long l;
        long l2 = l = U ^ 0x525C210D6BAAL;
        long l3 = l2 ^ 0x3BC34C75C27EL;
        long l4 = l2 ^ 0x79C2262A99E8L;
        long l5 = l2 ^ 0x6FB58BDBA3A2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = moduleState20;
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3277641515954819243L, (long)l), (Object)objectArray2, (long)-3412874412878105036L, (long)l), (Object)objectArray3, (long)-3254452517104690602L, (long)l);
    }

    @EventHandler
    private void a(ModuleState15 moduleState15) {
        long l;
        long l2 = l = U ^ 0x220C0316B7B7L;
        long l3 = l2 ^ 0x4B936E6E1E63L;
        long l4 = l2 ^ 0x992043145F5L;
        long l5 = l2 ^ 0x3E8A7A818365L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = moduleState15;
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1053290598727643976L, (long)l), (Object)objectArray2, (long)918303992410974761L, (long)l), (Object)objectArray3, (long)903489814670103045L, (long)l);
    }

    @EventHandler
    private void a(BooleanState booleanState) {
        long l;
        long l2 = l = U ^ 0x4B30488F7FCEL;
        long l3 = l2 ^ 0x22AF25F7D61AL;
        long l4 = l2 ^ 0x54F3EF5316C7L;
        long l5 = l2 ^ 0x60AE4FA88D8CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = booleanState;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4114210864575104207L, (long)l), (Object)objectArray2, (long)-4267422735151177136L, (long)l), (Object)objectArray3, (long)-4113818917119266007L, (long)l);
    }

    @EventHandler(priority=2)
    private void a(BooleanState2 booleanState2) {
        long l;
        long l2 = l = U ^ 0x13BBE7160FF7L;
        long l3 = l2 ^ 0x7A248A6EA623L;
        long l4 = l2 ^ 0x3825E031FDB5L;
        long l5 = l2 ^ 0x7774AD0729FFL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = this;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l5;
        objectArray3[0] = booleanState2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5269709024677606648L, (long)l), (Object)objectArray2, (long)-5404802055988964759L, (long)l), (Object)objectArray3, (long)-5397683141388362705L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeybindHelper keybindHelper) {
        block8: {
            KeybindHelper keybindHelper2;
            block9: {
                long l = U ^ 0x15A2E107F485L;
                long l2 = l ^ 0x3E3CE62006C7L;
                CallSite callSite = ZkmStringPool.a("r", (long)5696970895625997589L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5596916155336503418L, (long)l) != VanillaNCPMode.Ghost) break block8;
            
                {
                    keybindHelper2 = keybindHelper;
                    if (callSite != null) break block9;
                    if (keybindHelper2.a(new Object[0]) != Speed.l.options.keySprint) break block8;
                }
                keybindHelper2 = keybindHelper;
            }
            keybindHelper2.a(new Object[]{true});
        }
    }

    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x30569B74F367L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return ((Enum)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5184711911149746726L, (long)l))).name();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        U = 124382115642860L;
        X = new HashMap(13);
        long l = U ^ 0x7CBD9B72B328L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7662682874997006834L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Y = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Speed();
                y = false;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

