/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GrimNCPMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper9;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState21;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;

public class BoatFly
extends Module {
    public static final BoatFly x;
    private final ModeOption y;
    public final ValueSetting9 z;
    public final ValueSetting9 A;
    public final ValueSetting9 B;
    public final KeybindSetting C;
    public final ToggleOption D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ToggleOption G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ValueSetting2 J;
    public final SliderOption K;
    public final SliderOption L;
    public final KeybindSetting M;
    public final SliderOption N;
    public final ValueSetting2 O;
    public final ToggleOption P;
    public final ToggleOption Q;
    public final ToggleOption R;
    public final ValueSetting2 S;
    public final ToggleOption T;
    public final ValueSetting2 U;
    public final ValueSetting2 V;
    public final SliderOption W;
    public final SliderOption X;
    public final ToggleOption Y;
    private static final long Z;
    private static final Map cb;

    public BoatFly() {
        long l;
        long l2 = l = Z ^ 0x66C0D7885C03L;
        long l3 = l2 ^ 0x5F572AB7FA9FL;
        long l4 = l2 ^ 0x7347B3855D3FL;
        long l5 = l2 ^ 0x40C75A0F966CL;
        long l6 = l2 ^ 0x74B06131A189L;
        long l7 = l2 ^ 0x404D0EE562D3L;
        long l8 = l2 ^ 0x282783C4D7CL;
        long l9 = l2 ^ 0x29B0A0C24C71L;
        int n = (int)(l9 >>> 32);
        int n2 = (int)(l9 << 32 >>> 48);
        int n3 = (int)(l9 << 48 >>> 48);
        super("BoatFly", "Fly with boats\nFor Grim mode:\n 1. Logout inside boat\n 2. Turn on module\n 3. Log back in\n 4. Turn off module before leaving boat\n", HudGraphMode.Movement, l8);
        this.y = new ModeOption("Mode", GrimNCPMode.NCP, "The mode to use\n - Grim: Grim BoatFly for 2b2t\n - NCP: 1.12.2 NCP BoatFly - may work on some servers\n");
        this.z = new ValueSetting9("Speed", 1.0f, 0.1f, 50.0f, 0.1f, "Speed", () -> {
            boolean bl;
            long l = Z ^ 0x766D3074A568L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.A = new ValueSetting9("UpSpeed", 0.5f, 0.0f, 10.0f, 0.1f, "Upwards speed", () -> {
            boolean bl;
            long l = Z ^ 0x79FBBA3E0D6EL;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.B = new ValueSetting9("DownSpeed", 1.0f, 0.0f, 10.0f, 0.1f, "Downwards speed", () -> {
            boolean bl;
            long l = Z ^ 0x1FDE809212B6L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.C = new KeybindSetting("Down", ClientComponent113.b(new Object[]{341}), "Key to go down");
        this.D = new ToggleOption("Sync", true, "Sync with server position", () -> {
            boolean bl;
            long l = Z ^ 0x19D92CDF0D9BL;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.E = new ToggleOption("Hover", true, "Hover", () -> {
            boolean bl;
            long l = Z ^ 0x59BDDF126705L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.F = new ToggleOption("Vanilla", false, "Vanilla BoatFly\nBypass will still send non-vanilla packets\nThis controls non-bypass related mechanics\n", () -> {
            boolean bl;
            long l = Z ^ 0x4DE2AFEFEA4AL;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.G = new ToggleOption("Bypass", true, "Try bypass boat fly patch", () -> {
            boolean bl;
            long l = Z ^ 0x6FEA28C790A3L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.H = new ToggleOption("Strong", false, "Strong", l6, () -> {
            boolean bl;
            long l = Z ^ 0x4F8B4C94EB98L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        }, this.G);
        this.I = new ToggleOption("Semi", true, "Semi", l6, () -> {
            boolean bl;
            long l = Z ^ 0x1A4769B78957L;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        }, this.G);
        this.J = new ValueSetting2("MaxFrequency", 21, 1, 21, 1, "Max setback frequency", () -> {
            boolean bl;
            long l = Z ^ 0x61C41BA955AEL;
            
            bl = this.y.a() == GrimNCPMode.NCP;
        
            return bl;
        });
        this.K = new SliderOption("HorizSpeed", 1.0, 0.01, 1.0, 0.01, "Horizontal speed factor", () -> {
            boolean bl;
            long l = Z ^ 0x4EE7622D6B31L;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.L = new SliderOption("VerticalSpeed", 1.0, 0.01, 1.0, 0.01, "Vertical speed factor", () -> {
            boolean bl;
            long l = Z ^ 0x795315FEC2CBL;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.M = new KeybindSetting("SlowDown", ClientComponent113.b(new Object[]{342}), "Key to slow down", () -> {
            boolean bl;
            long l = Z ^ 0x1A22F9C8BDAFL;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.N = new SliderOption("Factor", 0.95, 0.01, 1.0, 0.01, "Slow down factor", () -> {
            boolean bl;
            long l = Z ^ 0x69DE2958B122L;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        }, this.M, l4);
        this.O = new ValueSetting2("SyncInterval", 10, 1, 100, 1, "Sync interval\nIf you get kicked, try lowering this\nIt's ping-dependent\n", () -> {
            boolean bl;
            long l = Z ^ 0x66399A9E924AL;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.P = new ToggleOption("RayCast", true, "RayCast to prevent teleporting into blocks or nether roof", () -> {
            boolean bl;
            long l = Z ^ 0x35E258B1A3A9L;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.Q = new ToggleOption("AutoPilot", false, "Automatically path-finds and avoids obstacles\nExperimental feature\nUse at y=121 for best results\n", () -> {
            boolean bl;
            long l = Z ^ 0xD023F09CD32L;
            
            bl = this.y.a() == GrimNCPMode.Grim;
        
            return bl;
        });
        this.R = new ToggleOption("LockOn", false, l5, "Lock onto initial direction when enabled", (OptionBase)this.Q);
        this.S = new ValueSetting2("MaxBlocks", 5, 1, 20, 1, "Max blocks to steer off course for lock on", this.R::a, this.Q, l3);
        this.T = new ToggleOption("AllowDiagonal", false, l5, "Allow diagonal movement\nReduces consistency\nNeeded for diagonal highways\n", (OptionBase)this.Q);
        this.U = new ValueSetting2(n, (short)n2, "TicksAhead", 10, (char)n3, 5, 15, 1, "How many fly ticks ahead to pathfind", this.Q);
        this.V = new ValueSetting2(n, (short)n2, "MaxFails", 10, (char)n3, 1, 20, 1, "Max pathfinding fails before autopilot is disabled", this.Q);
        this.W = new SliderOption("RetryDelay", 5.0, 0.1, 20.0, 0.1, "Delay in seconds before retrying pathfinding on fail\nIf too many mobs are in the way to avoid\nThis helps wait long enough for them to move\n", l7, this.Q);
        this.X = new SliderOption("BoxExpand", 0.0, 0.0, 1.0, 0.1, "Boat hitbox expand factor\nIncrease if you get stuck around mobs\n", l7, this.Q);
        this.Y = new ToggleOption("Cache", false, l5, "Cache pathfinding data for future pathfinding\nReduces CPU usage\nWill break if mobs move in the way after caching\nNot recommended for highways\n", (OptionBase)this.Q);
        this.Q.f(new Object[]{bl -> {
            long l;
            long l2 = l = Z ^ 0x51D8BD531FA9L;
            long l3 = l2 ^ 0x4C49AFAF905CL;
            long l4 = l2 ^ 0x267CA976AD6BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)((PacketHelper9)((Object)ZkmStringPool.a("\u00fd", (Object)((Object)GrimNCPMode.Grim), (Object)objectArray, (long)-3817338499092715816L, (long)l))), (Object)objectArray2, (long)-3895613985859624084L, (long)l);
        }});
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x3F9C818BA090L;
        long l4 = l2 ^ 0x2B0E7934ECD7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray2, (long)-303318935162071532L, (long)l), (Object)objectArray3, (long)-385171190993610354L, (long)l);
    }

    @Override
    public void l() {
        long l;
        long l2 = l = Z ^ 0x6704D87FD133L;
        long l3 = l2 ^ 0x7A95CA835EC6L;
        long l4 = l2 ^ 0xEC32064F18BL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)404233252321830978L, (long)l), (Object)objectArray2, (long)338025601054867533L, (long)l);
    }

    @EventHandler
    private void a(ModuleState11 moduleState11) {
        long l;
        long l2 = l = Z ^ 0x166DED3CD06BL;
        long l3 = l2 ^ 0x38140665498L;
        long l4 = l2 ^ 0xBFCFFC05F9EL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = moduleState11;
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)343488984716421402L, (long)l), (Object)objectArray2, (long)541903067006681613L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block5: {
            l2 = (Long)objectArray[0];
            l = (l2 = Z ^ l2) ^ 0x4D4F2AE4818FL;
            CallSite callSite2 = ZkmStringPool.a("r", (long)-2642656314992565499L, (long)l2);
            
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2857913851083755061L, (long)l2);
            if (callSite2 != false) return (boolean)callSite;
        
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l;
        callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray2, (long)-2678208175321319669L, (long)l2), (Object)new Object[0], (long)-2504363425324066092L, (long)l2);
        return (boolean)callSite;
    }

    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        long l;
        long l2 = l = Z ^ 0x417D2F34F748L;
        long l3 = l2 ^ 0x713AA9EC58C5L;
        long l4 = l2 ^ 0x5CEC3DC878BDL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = singletonHolder5;
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)2587043630464110137L, (long)l), (Object)objectArray2, (long)2442386062900376367L, (long)l);
    }

    @EventHandler
    private void a(ModuleState21 moduleState21) {
        long l;
        long l2 = l = Z ^ 0x4F13CD00CE4DL;
        long l3 = l2 ^ 0x5282DFFC41B8L;
        long l4 = l2 ^ 0x5F7C333D772DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = moduleState21;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)1937119685782026044L, (long)l), (Object)objectArray2, (long)1848918256674867514L, (long)l);
    }

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        long l;
        long l2 = l = Z ^ 0x4A56A9370EA4L;
        long l3 = l2 ^ 0x350A553571DL;
        long l4 = l2 ^ 0x57C7BBCB8151L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = moduleState10;
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)-2735077702284085291L, (long)l), (Object)objectArray2, (long)-2853935529812311570L, (long)l);
    }

    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l = Z ^ 0x655B6D424C8DL;
        long l2 = l ^ 0x78CA7FBEC378L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray, (long)-7484381835456760324L, (long)l), (Object)new Object[]{renderHelper}, (long)-7424631964150920306L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block5: {
            l3 = (Long)objectArray[0];
            long l4 = l3 = Z ^ l3;
            l2 = l4 ^ 0x51A6457CBFD2L;
            l = l4 ^ 0x44941BBF1576L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)-1941479165140869800L, (long)l3);
            
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1870196058699346026L, (long)l3);
            if (callSite2 != false) return (boolean)callSite;
        
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray2, (long)-1979319718851065514L, (long)l3), (Object)objectArray3, (long)-1949682188599767694L, (long)l3);
        return (boolean)callSite;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        ClientboundMoveVehiclePacket clientboundMoveVehiclePacket;
        long l3;
        block5: {
            l3 = (Long)objectArray[0];
            clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)objectArray[1];
            long l4 = l3 = Z ^ l3;
            l2 = l4 ^ 0x3A5B0AF9C88L;
            l = l4 ^ 0x5AF29A4210AFL;
            CallSite callSite2 = ZkmStringPool.a("r", (long)5474638798202322253L, (long)l3);
            
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5293613864101699819L, (long)l3);
            if (callSite2 == false) return (boolean)callSite;
        
            if (callSite != false) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = clientboundMoveVehiclePacket;
        callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)((Object)((GrimNCPMode)this.y.a())), (Object)objectArray2, (long)5473281364583933483L, (long)l3), (Object)objectArray3, (long)5305809553337744994L, (long)l3);
        return (boolean)callSite;
    }

    static {
        Z = 21466197250227L;
        cb = new HashMap(13);
        x = new BoatFly();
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

