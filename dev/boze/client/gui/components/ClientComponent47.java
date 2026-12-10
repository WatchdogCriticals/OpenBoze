/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BreakFullMode;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.StrictCountMode;
import dev.boze.client.enums.StrictStrongMode2;
import dev.boze.client.enums.TickSpawnMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent39;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent55;
import dev.boze.client.gui.components.ClientComponent57;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.ClientAccessor20;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent47
implements MinecraftAccessor,
ClientAccessor2,
ClientAccessor20 {
    public final ModeOption a;
    private final ToggleOption b;
    public final ToggleOption c;
    private final ModeOption d;
    private final ValueSetting9 e;
    public final ToggleOption f;
    public final ToggleOption g;
    public final ModeOption h;
    public final ModeOption i;
    public final ModeOption j;
    public final ToggleOption k;
    public final ValueSetting2 m;
    public final ToggleOption n;
    public final ValueSetting2 o;
    private final OptionBase[] p;
    private final AutoCrystal q;
    private int r;
    private float s;
    private float t;
    private final LongState16 u;
    private boolean v;
    private static final Random w;
    public final ClientComponent55 x;
    public final ClientComponent57 y;
    private static final long z;
    private static final Map C;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = z ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent47.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.a>" + ClientComponent47.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = z ^ l) ^ 0x56D89B49848AL;
            CallSite callSite = ZkmStringPool.a("r", (long)7254390687145927418L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)7254193928194650541L, (long)l);
            if (callSite == false) return (boolean)object;
        
            {
                if (object == false && this.a.a() != NCPGrimMode3.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public boolean h() {
        Object object;
        block2: {
            block3: {
                long l = z ^ 0x3B4DC45DF8AAL;
                long l2 = l ^ 0x374540799A21L;
                CallSite callSite = ZkmStringPool.a("r", (long)5005672072749657662L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5040651331274362019L, (long)l);
                if (callSite != false) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public NCPGrimMode4 a(Object[] objectArray) {
        return ((NCPGrimMode3)this.a.a()).interactMode;
    }

    public ClientComponent47(long l, AutoCrystal autoCrystal) {
        long l2 = l = z ^ l;
        long l3 = l2 ^ 0x2412098DDA4EL;
        long l4 = l2 ^ 0x12E33F7171FDL;
        long l5 = l2 ^ 0x5F9B4A5BF001L;
        long l6 = l2 ^ 0x3B827935B6BDL;
        long l7 = l2 ^ 0xFF5420B8158L;
        this.a = new ModeOption("AntiCheat", NCPGrimMode3.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.\n - Ghost: Undetectable vanilla-pipeline mode", () -> {
            Object object;
            block2: {
                block3: {
                    long l = z ^ 0x2CF2FE205CEBL;
                    long l2 = l ^ 0x24EA49460107L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2224294603355084937L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-2224390347359128544L, (long)l);
                    if (callSite == false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.b = new ToggleOption("MultiTask", false, "Whether or not to multi-task", l7, this::h, this.a);
        this.c = new ToggleOption("Rotate", true, "Rotate\nOn NCP, toggles place and break\nOn Grim, toggles place (break is always on)\n", l7, this::h, this.a);
        this.d = new ModeOption(l5, "YawStep", BreakFullMode.Off, "Mode for slowing down rotations", () -> {
            ClientComponent47 clientComponent47;
            long l;
            block7: {
                l = z ^ 0xB137919D7E3L;
                CallSite callSite = ZkmStringPool.a("r", (long)7655706380242911607L, (long)l);
                
                clientComponent47 = this;
                if (callSite != false) break block7;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (long)7738702288789509552L, (long)l) == false) return false;
                }
                clientComponent47 = this;
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)7527620557283176662L, (long)l) != NCPGrimMode4.NCP) return false;
            return true;
        
        }, this.a);
        this.e = new ValueSetting9("YawAngle", 0.3f, 0.1f, 1.0f, 0.05f, "Maximum angle fraction to rotate by per tick", () -> {
            Object object;
            long l;
            block13: {
                ClientComponent47 clientComponent47;
                CallSite callSite;
                block12: {
                    l = z ^ 0x5576BA9AF33CL;
                    callSite = ZkmStringPool.a("r", (long)5689962037649148064L, (long)l);
                    
                    clientComponent47 = this;
                    if (callSite == false) break block12;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (long)5744969004960592239L, (long)l) == false) return false;
                    }
                    clientComponent47 = this;
                }
                
                object = ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)5523706064249918473L, (long)l);
                if (callSite == false) break block13;
            
                {
                    if (object != NCPGrimMode4.NCP) return false;
                }
                object = this.d.a();
            }
            
            if (object == BreakFullMode.Off) return false;
            return true;
        
        }, l4, this.a);
        this.f = new ToggleOption("StrictDirection", true, "Ensure placements pass Strict Direction check\nMost servers check for this\n", l7, this::h, this.a);
        this.g = new ToggleOption("AssumeMaxArmor", true, "Assume armor has max enchants\n2b2t hides this\n", l7, () -> {
            ClientComponent47 clientComponent47;
            long l;
            block7: {
                l = z ^ 0xDA9F148CAD5L;
                CallSite callSite = ZkmStringPool.a("r", (long)8583744946528006473L, (long)l);
                
                clientComponent47 = this;
                if (callSite == false) break block7;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (long)8526266273722271878L, (long)l) == false) return false;
                }
                clientComponent47 = this;
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)8449172609456385504L, (long)l) != NCPGrimMode4.Grim) return false;
            return true;
        
        }, this.a);
        this.h = new ModeOption(l5, "Check", StrictCountMode.Strict, "How AutoCrystal interacts with the spigot interaction limit\n - Strict: Normal behavior, respects limit fully\n - Count: Adds to limit counter but doesn't skip if limit reached\n - Check: Checks limit but doesn't add to counter\n - Off: Ignores limit completely\n", () -> {
            long l = z ^ 0x24C3D6E7B9F6L;
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (long)391896087800282021L, (long)l) == false) return false;
        
            if (AntiCheat.x.y.a() == StrictStrongMode2.Off) return false;
            return true;
        }, this.a);
        this.i = new ModeOption("React", TickSpawnMode.Packet, "When to react to changes in the world\n - Tick: React to everything during game ticks, most consistent\n - Spawn: Same as tick, but reacts to entity spawns right away\n - Packet: Reacts to everything instantly, as soon as it's received from the server\nSpawn/Packet may crash sound engine at very high CPS\nIf this happens to you, enable NoRender -> Misc -> ExplodeSounds\n");
        this.j = new ModeOption("Swap", SilentAltMode2.Alt, "Auto Swap mode\n - Off: Don't auto swap\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to crystal/sword and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.k = new ToggleOption("AntiWeakness", false, l6, "Auto swap to a sword (or best weapon) to break crystals when weak or holding a spear", (OptionBase)this.j);
        this.m = new ValueSetting2("Penalty", 10, 0, 20, 1, "Tick penalty for swapping\n10 on most NCP servers", () -> {
            SilentAltMode2 silentAltMode2;
            Object object;
            long l;
            block19: {
                CallSite callSite;
                block18: {
                    ClientComponent47 clientComponent47;
                    block17: {
                        l = z ^ 0x65ED32D692E0L;
                        callSite = ZkmStringPool.a("r", (long)3404130444220646516L, (long)l);
                        
                        clientComponent47 = this;
                        if (callSite != false) break block17;
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (long)3343371063663939763L, (long)l) == false) return false;
                        }
                        clientComponent47 = this;
                    }
                    
                    object = ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)3275267008648050133L, (long)l);
                    if (callSite != false) break block18;
                
                    {
                        if (object != NCPGrimMode4.NCP) return false;
                    }
                    object = this.j.a();
                }
                
                silentAltMode2 = SilentAltMode2.Normal;
                if (callSite != false) break block19;
            
                {
                    if (object == silentAltMode2) return true;
                }
                object = this.j.a();
                silentAltMode2 = SilentAltMode2.Silent;
            }
            
            if (object != silentAltMode2) return false;
            return true;
        
        }, this.j, l3);
        this.n = new ToggleOption("GrimBypass", true, "Bypass 2b2t/Grim's swap patch", l7, () -> {
            SilentAltMode2 silentAltMode2;
            Object object;
            long l;
            block19: {
                CallSite callSite;
                block18: {
                    ClientComponent47 clientComponent47;
                    block17: {
                        l = z ^ 0x719C5F3A32C0L;
                        callSite = ZkmStringPool.a("r", (long)-8139435294313559716L, (long)l);
                        
                        clientComponent47 = this;
                        if (callSite == false) break block17;
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (long)-8194829255349178221L, (long)l) == false) return false;
                        }
                        clientComponent47 = this;
                    }
                    
                    object = ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)-8262977712576440843L, (long)l);
                    if (callSite == false) break block18;
                
                    {
                        if (object != NCPGrimMode4.Grim) return false;
                    }
                    object = this.j.a();
                }
                
                silentAltMode2 = SilentAltMode2.Normal;
                if (callSite == false) break block19;
            
                {
                    if (object == silentAltMode2) return true;
                }
                object = this.j.a();
                silentAltMode2 = SilentAltMode2.Silent;
            }
            
            if (object != silentAltMode2) return false;
            return true;
        
        }, this.j);
        this.o = new ValueSetting2("Delay", 0, 0, 20, 1, "Ticks to hold the swapped item before swapping back\nKeeps the crystal in hand even if there's nothing to do\n", () -> {
            boolean bl;
            long l = z ^ 0xFFCDE8F9D22L;
            
            bl = this.j.a() == SilentAltMode2.Alt;
        
            return bl;
        }, this.j, l3);
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = new LongState16();
        this.v = false;
        this.x = new ClientComponent55();
        this.q = autoCrystal;
        this.y = new ClientComponent57(autoCrystal, this);
        this.p = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object[] objectArray) {
        int n;
        PrintStream printStream;
        Object[] objectArray2;
        String string;
        block7: {
            block6: {
                LocalPlayer localPlayer;
                block5: {
                    string = (String)objectArray[0];
                    objectArray2 = (Object[])objectArray[1];
                    long l = (Long)objectArray[2];
                    l = z ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)6007162650639209739L, (long)l);
                    
                    printStream = System.out;
                    localPlayer = ClientComponent47.l.player;
                    if (callSite == false) break block5;
                
                    {
                        if (localPlayer == null) break block6;
                    }
                    localPlayer = ClientComponent47.l.player;
                }
                n = localPlayer.tickCount;
                break block7;
            }
            n = -1;
        }
        printStream.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.b>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.b>" + String.format(string, objectArray2));
    }

    public void c(Object[] objectArray) {
        this.u.a(new Object[0]);
        this.v = true;
    }

    public void d(Object[] objectArray) {
        this.v = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        long l;
        long l2;
        block26: {
            boolean bl;
            ClientComponent47 clientComponent47;
            CallSite callSite;
            long l3;
            long l4;
            block25: {
                int n;
                block23: {
                    block24: {
                        l2 = (Long)objectArray[0];
                        long l5 = l2 = z ^ l2;
                        l4 = l5 ^ 0x3C090E402462L;
                        l3 = l5 ^ 0x2788C68E5948L;
                        l = l5 ^ 0x4FD4AB8C265L;
                        callSite = ZkmStringPool.a("r", (long)-7912601816151885447L, (long)l2);
                        
                        n = this.v;
                        if (callSite != false) break block23;
                    
                        {
                            if (n != 0) break block24;
                            return false;
                        }
                    }
                    
                    clientComponent47 = this;
                    if (l2 <= 0L) break block25;
                    n = clientComponent47.o.a(new Object[0]);
                
                }
                
                if (l2 < 0L) return n != 0;
                if (n == 0) {
                    return 0 != 0;
                }
            
                clientComponent47 = this;
            }
            
            if (clientComponent47.j.a() != SilentAltMode2.Alt) {
                return false;
            }
        
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            bl = PacketComponent2.c(objectArray2);
            if (callSite != false) return bl;
        
            {
                if (!bl) return false;
                if (l2 < 0L) break block26;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                if (PacketComponent2.a(objectArray3) == this.q) break block26;
            }
            return false;
        }
        
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = (double)((float)this.o.a(new Object[0]).intValue() * 50.0f * this.q.ah.b);
        objectArray4[0] = l;
        if (this.u.a(objectArray4)) return false;
        return true;
    
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.p;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean h(Object[] objectArray) {
        boolean bl;
        ClientComponent5 clientComponent5 = (ClientComponent5)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = z ^ l) ^ 0x428C314F7B05L;
        CallSite callSite = ZkmStringPool.a("r", (long)-251150241419978806L, (long)l);
        
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-87170071969913237L, (long)l);
        bl = clientComponent5.b(objectArray2);
        if (callSite != false) return bl;
    
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Object[] objectArray) {
        long l;
        long l2;
        block16: {
            Object object;
            long l3;
            long l4;
            block15: {
                boolean bl;
                l2 = (Long)objectArray[0];
                ClientComponent5 clientComponent5 = (ClientComponent5)objectArray[1];
                long l5 = l2 = z ^ l2;
                long l6 = l5 ^ 0x3877E162C088L;
                long l7 = l5 ^ 0x42D25B25EDC8L;
                l4 = l5 ^ 0x6B5F8D09B811L;
                l = l5 ^ 0x4AEAEDE5DC1CL;
                long l8 = l5 ^ 0x698431CF78D4L;
                l3 = l5 ^ 0x4259BEB05201L;
                CallSite callSite = ZkmStringPool.a("r", (long)7663336714392972303L, (long)l2);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l6;
                objectArray2[0] = (boolean)this.b.a();
                object = ZkmStringPool.a("r", (Object)objectArray2, (long)7721941516969375405L, (long)l2);
                if (callSite == false) return (boolean)object;
            
                {
                    if (object != false) break block15;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l8;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)7736288712362003872L, (long)l2);
                    objectArray4[1] = l7;
                    objectArray4[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7496047062356242598L, (long)l2);
                    bl = clientComponent5.b(objectArray4);
                }
                if (!bl) break block16;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "Skipping due to other module rotating with higher priority";
            objectArray5[0] = l3;
            ZkmStringPool.a("r", (Object)objectArray5, (long)7741180842103957707L, (long)l2);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            ZkmStringPool.a("r", (Object)objectArray6, (long)7541744411092806169L, (long)l2);
            object = true;
            return (boolean)object;
        }
        
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        if (PacketComponent2.a(objectArray7) != AutoMine.x) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block15: {
            long l4;
            long l5;
            ClientComponent8 clientComponent8;
            block14: {
                boolean bl;
                l3 = (Long)objectArray[0];
                clientComponent8 = (ClientComponent8)objectArray[1];
                long l6 = l3 = z ^ l3;
                l5 = l6 ^ 0x7B353370563BL;
                l4 = l6 ^ 0x7138023FBC29L;
                l2 = l6 ^ 0x3A50EB8A0BDL;
                l = l6 ^ 0xB165DED2EA0L;
                CallSite callSite = ZkmStringPool.a("r", (long)1652809235641105830L, (long)l3);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l5;
                objectArray2[0] = SequentialVanillaMode.Sequential;
                bl = clientComponent8.a(objectArray2);
                if (callSite != false) return bl;
            
                {
                    if (bl) break block14;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = (boolean)this.b.a();
                    if (ZkmStringPool.a("r", (Object)objectArray3, (long)1695765420177459724L, (long)l3) == false) break block15;
                }
            }
            Object[] objectArray4 = new Object[3];
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l5;
            objectArray5[0] = SequentialVanillaMode.Sequential;
            objectArray4[0] = clientComponent8.a(objectArray5);
            objectArray4[1] = clientComponent8.f(new Object[0]);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l4;
            objectArray6[0] = (boolean)this.b.a();
            objectArray4[2] = (boolean)ZkmStringPool.a("r", (Object)objectArray6, (long)1695765420177459724L, (long)l3);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = "skip(InteractEvent): true (shouldSkip=%b, dirty=%b, multiTask=%b)".formatted(objectArray4);
            objectArray7[0] = l;
            ZkmStringPool.a("r", (Object)objectArray7, (long)1715726021727556714L, (long)l3);
            return true;
        }
        
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l2;
        if (PacketComponent2.a(objectArray8) != AutoMine.x) return false;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "skip(InteractEvent): true (AutoMine swapped)";
        objectArray9[0] = l;
        ZkmStringPool.a("r", (Object)objectArray9, (long)1715726021727556714L, (long)l3);
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        block106: {
            block102: {
                block105: {
                    block104: {
                        block103: {
                            block90: {
                                block91: {
                                    block99: {
                                        block101: {
                                            block100: {
                                                block108: {
                                                    block98: {
                                                        block97: {
                                                            block96: {
                                                                block95: {
                                                                    block94: {
                                                                        block107: {
                                                                            block92: {
                                                                                block93: {
                                                                                    block88: {
                                                                                        block89: {
                                                                                            block87: {
                                                                                                block86: {
                                                                                                    block85: {
                                                                                                        var2_2 = (Long)var1_1[0];
                                                                                                        var4_3 = (ClientComponent5)var1_1[1];
                                                                                                        v0 = var2_2 = ClientComponent47.z ^ var2_2;
                                                                                                        var5_4 = v0 ^ 136917150050619L;
                                                                                                        var7_5 = v0 ^ 88649399304721L;
                                                                                                        var9_6 = v0 ^ 38424329008891L;
                                                                                                        var11_7 = v0 ^ 80919316069262L;
                                                                                                        var13_8 = v0 ^ 59334723545040L;
                                                                                                        var15_9 = v0 ^ 106500472793996L;
                                                                                                        var17_10 = v0 ^ 36556521855509L;
                                                                                                        var19_11 = v0 ^ 65825262761784L;
                                                                                                        v1 = new Object[1];
                                                                                                        v1[0] = var9_6;
                                                                                                        var22_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)5616468064267891486L, (long)var2_2);
                                                                                                        var21_13 = ZkmStringPool.a("r", (long)5726263113009144894L, (long)var2_2);
                                                                                                        
                                                                                                        if (var21_13 != false) break block85;
                                                                                                    
                                                                                                        {
                                                                                                            if (var22_12 == null) ** GOTO lbl-1000
                                                                                                        }
                                                                                                        v4 = new Object[2];
                                                                                                        v4[1] = var22_12;
                                                                                                        v4[0] = var7_5;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)5529825144844341226L, (long)var2_2);
                                                                                                    }
                                                                                                    
                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5565946190145361311L, (long)var2_2) != NCPGrimMode4.Grim) break block86;
                                                                                                
                                                                                                    {
                                                                                                        v7 = new Object[1];
                                                                                                        v7[0] = var11_7;
                                                                                                        v8 = ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)v7, (long)5719651104628734917L, (long)var2_2);
                                                                                                        v9 = var21_13;
                                                                                                        if (var2_2 <= 0L) ** GOTO lbl59
                                                                                                        if (v9 != false) break block87;
                                                                                                    }
                                                                                                    if (v8 != false) {
                                                                                                        var22_12 = new float[]{(float)(var22_12[0] + ClientComponent47.w.nextFloat(-0.01f, 0.01f)), (float)(var22_12[1] + ClientComponent47.w.nextFloat(-0.01f, 0.01f))};
                                                                                                    }
                                                                                                }
                                                                                                v10 = new Object[1];
                                                                                                v10[0] = var17_10;
                                                                                                v8 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v10, (long)5572332375406312284L, (long)var2_2);
                                                                                            }
                                                                                            
                                                                                            v9 = var21_13;
lbl59:
                                                                                            // 2 sources

                                                                                            if (var2_2 > 0L) {
                                                                                                if (v9 != false) break block88;
                                                                                                if (v8 == false) break block89;
                                                                                            }
                                                                                            ** GOTO lbl79
                                                                                        
                                                                                            var23_14 = (float)(this.r++ % 0) * 0.31415927f;
                                                                                            var22_12 = new float[]{(float)(var22_12[0] + 5.0E-4f * (float)Math.cos(var23_14)), (float)(var22_12[1] + 5.0E-4f * (float)Math.sin(var23_14))};
                                                                                        }
                                                                                        var4_3.b(new Object[]{true});
                                                                                        var4_3.e = (float)var22_12[0];
                                                                                        var4_3.f = (float)var22_12[1];
                                                                                        v12 = new Object[1];
                                                                                        v12[0] = var17_10;
                                                                                        v8 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v12, (long)5572332375406312284L, (long)var2_2);
                                                                                    }
                                                                                    
                                                                                    v9 = var21_13;
lbl79:
                                                                                    // 2 sources

                                                                                    if (var2_2 > 0L) {
                                                                                        if (v9 != false) break block90;
                                                                                    }
                                                                                    ** GOTO lbl218
                                                                                
                                                                                    {
                                                                                        if (v8 == false) break block91;
                                                                                        v17 /* !! */  = this.s;
                                                                                        if (var21_13 != false) ** GOTO lbl101
                                                                                    }
                                                                                    if (Float.isNaN(v17 /* !! */ )) {
                                                                                        v18 = NaNf;
                                                                                    } else {
                                                                                        v17 /* !! */  = (float)var22_12[0];
lbl101:
                                                                                        // 2 sources

                                                                                        v18 = v17 /* !! */  - this.s;
                                                                                    }
                                                                                    var23_14 = v18;
                                                                                    
                                                                                    v19 /* !! */  = this.t;
                                                                                    if (var21_13 != false) break block92;
                                                                                
                                                                                    {
                                                                                        if (!Float.isNaN(v19 /* !! */ )) break block93;
                                                                                    }
                                                                                    v22 = NaNf;
                                                                                    break block107;
                                                                                }
                                                                                v19 /* !! */  = (float)var22_12[1];
                                                                            }
                                                                            v22 = v19 /* !! */  - this.t;
                                                                        }
                                                                        var24_16 = v22;
                                                                        
                                                                        cfr_temp_0 = var22_12[0] - this.s;
                                                                        v23 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                        v24 = var21_13;
                                                                        if (var2_2 > 0L) {
                                                                            if (v24 != false) break block94;
                                                                        }
                                                                        ** GOTO lbl140
                                                                    
                                                                        {
                                                                            if (v23 != false) break block95;
                                                                        }
                                                                        cfr_temp_1 = var22_12[1] - this.t;
                                                                        v23 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                                    }
                                                                    
                                                                    v24 = var21_13;
lbl140:
                                                                    // 2 sources

                                                                    if (v24 != false) break block96;
                                                                    if (v23 != false) break block95;
                                                                
                                                                    v23 = (reference)true;
                                                                    break block96;
                                                                }
                                                                v23 = (reference)false;
                                                            }
                                                            var25_18 /* !! */  = v23;
                                                            
                                                            v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
                                                            v29 = new Object[]{};
                                                            v29[0] = Float.valueOf((float)var22_12[0]);
                                                            v29[1] = Float.valueOf((float)var22_12[1]);
                                                            v29[2] = Float.valueOf(var23_14);
                                                            v29[3] = Float.valueOf(var24_16);
                                                            v29[4] = (boolean)var25_18 /* !! */ ;
                                                            v30 = v29;
                                                            v31 = v29;
                                                            v32 = 5;
                                                            v33 = this.q.ah.k;
                                                            if (var21_13 != false) break block97;
                                                        
                                                            {
                                                                if (v33 == null) break block98;
                                                            }
                                                            v33 = this.q.ah.k;
                                                        }
                                                        v36 = ZkmStringPool.a("\u00fd", (Object)v33, (long)5517109636460416338L, (long)var2_2).toShortString();
                                                        break block108;
                                                    }
                                                    v36 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
                                                }
                                                
                                                if (var2_2 <= 0L) break block99;
                                                v30[v32] = v36;
                                                v30 = v31;
                                                v31 = v31;
                                                v32 = 0;
                                                v37 = this.q.ah.f;
                                                if (var21_13 != false) break block100;
                                            
                                                {
                                                    if (v37 == null) break block101;
                                                }
                                                v37 = this.q.ah.f;
                                            }
                                            v36 = v37.blockPosition().toShortString();
                                            break block99;
                                        }
                                        v36 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
                                    }
                                    v30[v32] = v36;
                                    v40 = new Object[3];
                                    v40[2] = var13_8;
                                    v40[1] = v31;
                                    v40[0] = v28;
                                    ZkmStringPool.a("r", (Object)v40, (long)5488449268255914079L, (long)var2_2);
                                    this.s = (float)var22_12[0];
                                    this.t = (float)var22_12[1];
                                }
                                v41 = new Object[1];
                                v41[0] = var17_10;
                                v8 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v41, (long)5572332375406312284L, (long)var2_2);
                            }
                            
                            if (var2_2 < 0L) break block102;
                            v9 = var21_13;
lbl218:
                            // 2 sources

                            if (v9 != false) break block102;
                        
                            {
                                if (v8 == false) ** GOTO lbl285
                                v46 = this.q.ah.k;
                                if (var21_13 != false) break block103;
                            }
                            if (v46 == null) ** GOTO lbl285
                            v46 = this.q.ah.k;
                        }
                        var23_15 = ZkmStringPool.a("\u00fd", (Object)v46, (long)5517109636460416338L, (long)var2_2);
                        var24_17 = new Vec3((double)var23_15.getX() + 0.5, (double)var23_15.getY() + 1.0, (double)var23_15.getZ() + 0.5);
                        
                        v8 = var21_13;
                        if (var2_2 > 0L) {
                            if (v8 != false) break block104;
                        }
                        ** GOTO lbl266
                    
                        {
                            v49 = new Object[3];
                            v49[2] = ClientComponent47.l.player.position();
                            v49[1] = var15_9;
                            v49[0] = var24_17;
                            v50 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)5538426834210197839L, (long)var2_2);
                            if (var2_2 <= 0L) ** GOTO lbl270
                            if (v50 /* !! */  == 0) ** GOTO lbl269
                        }
                        v51 = new Object[2];
                        v51[1] = var23_15;
                        v51[0] = var5_4;
                        ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v51, (long)5729759605405596090L, (long)var2_2);
                    }
                    
                    v8 = var21_13;
lbl266:
                    // 2 sources

                    if (var2_2 >= 0L) {
                        if (v8 == false) break block105;
                    }
                    ** GOTO lbl282
lbl269:
                    // 2 sources

                    v50 /* !! */  = 14868;
lbl270:
                    // 2 sources

                    v52 = new Object[3];
                    v52[2] = var13_8;
                    v52[1] = new Object[]{var23_15.toShortString()};
                    v52[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
                    ZkmStringPool.a("r", (Object)v52, (long)5488449268255914079L, (long)var2_2);
                
                }
                
                v8 = var21_13;
lbl282:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v8 == false) break block106;
                }
                ** GOTO lbl314
lbl285:
                // 3 sources

                v54 = new Object[1];
                v54[0] = var17_10;
                v8 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v54, (long)5572332375406312284L, (long)var2_2);
            
            }
            
            if (var2_2 >= 0L) {
                if (v8 != false) {
                    v56 = new Object[3];
                    v56[2] = var13_8;
                    v56[1] = new Object[0];
                    v56[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
                    ZkmStringPool.a("r", (Object)v56, (long)5488449268255914079L, (long)var2_2);
                }
            }
            ** GOTO lbl314
        
        }
        
        v58 = new Object[2];
        v58[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
        v58[0] = var19_11;
        ZkmStringPool.a("r", (Object)v58, (long)5645063608891952626L, (long)var2_2);
        v8 = var21_13;
lbl314:
        // 3 sources

        if (var2_2 >= 0L) {
            if (v8 == false) return;
        }
        ** GOTO lbl327
    
lbl-1000:
        // 2 sources

        {
            v61 = new Object[1];
            v61[0] = var17_10;
            v8 = ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)v61, (long)5572332375406312284L, (long)var2_2);
lbl327:
            // 2 sources

            if (v8 == false) return;
        }
        v62 = new Object[3];
        v62[2] = var13_8;
        v62[1] = new Object[0];
        v62[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.e>";
        ZkmStringPool.a("r", (Object)v62, (long)5488449268255914079L, (long)var2_2);
    }

    public void f(Object[] objectArray) {
        this.r = 0;
        this.s = Float.NaN;
        this.t = Float.NaN;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void g(Object[] var1_1) {
        block8: {
            block9: {
                block10: {
                    block7: {
                        var2_2 = (ClientComponent8)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        v0 = var3_3 = ClientComponent47.z ^ var3_3;
                        var5_4 = v0 ^ 3043196519868L;
                        var7_5 = v0 ^ 14598834358568L;
                        var9_6 = v0 ^ 89680627647013L;
                        var11_7 = v0 ^ 80864263146812L;
                        var13_8 = v0 ^ 17958739417201L;
                        var15_9 = ZkmStringPool.a("r", (long)-6905717870372395393L, (long)var3_3);
                        v1 = new Object[2];
                        v1[1] = var2_2;
                        v1[0] = var11_7;
                        v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-6663526346068341436L, (long)var3_3);
                        if (var15_9 == false) ** GOTO lbl52
                        {
                            catch (MatchException v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-6893256053878230148L, (long)var3_3);
                            }
                        }
                        
                        if (v2 == false) break block7;
                        v4 = new Object[2];
                        v4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.g>";
                        v4[0] = var13_8;
                        ZkmStringPool.a("r", (Object)v4, (long)-6836920553193692485L, (long)var3_3);
                        return;
                    
                    }
                    v6 = new Object[2];
                    v6[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.g>".formatted(new Object[]{var2_2.f(new Object[0]), var2_2.b});
                    v6[0] = var13_8;
                    ZkmStringPool.a("r", (Object)v6, (long)-6836920553193692485L, (long)var3_3);
                    v7 = new Object[1];
                    v7[0] = var7_5;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-6642353799103899947L, (long)var3_3);
                    try {
                        v8 = this;
                        v9 /* !! */  = (int)var15_9;
                        if (var3_3 <= 0L) break block8;
                        if (v9 /* !! */  == 0) break block9;
                        v10 = new Object[2];
                        v10[1] = var2_2;
                        v10[0] = var5_4;
                        v2 = ZkmStringPool.a("\u00fd", (Object)v8.q.ad, (Object)v10, (long)-6725217701759002657L, (long)var3_3);
lbl52:
                        // 2 sources

                        if (v2 == false) break block10;
                    }
                    catch (Throwable var16_10) {
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6875362101074208347L, (long)var3_3);
                        throw var16_10;
                    }
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6875362101074208347L, (long)var3_3);
                    return;
                }
                v11 = new Object[1];
                v11[0] = var9_6;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-6819673354309979276L, (long)var3_3);
                v8 = this;
            }
            v9 /* !! */  = 0;
        }
        ZkmStringPool.a("\u00fd", (Object)v8, (Object)new Object[v9 /* !! */ ], (long)-6875362101074208347L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        block20: {
            long l;
            long l2;
            long l3;
            block21: {
                Object object;
                block17: {
                    block18: {
                        ClientComponent39 clientComponent39;
                        block19: {
                            ClientComponent47 clientComponent47;
                            CallSite callSite;
                            long l4;
                            block15: {
                                block16: {
                                    l3 = (Long)objectArray[0];
                                    long l5 = l3 = z ^ l3;
                                    l4 = l5 ^ 0x3E08B9BD2F85L;
                                    l2 = l5 ^ 0x130D95B761B9L;
                                    l = l5 ^ 0x2191F2B92C07L;
                                    callSite = ZkmStringPool.a("r", (long)6476727633078722487L, (long)l3);
                                    
                                    clientComponent47 = this;
                                    if (callSite == false) break block15;
                                
                                    {
                                        if (clientComponent47.i.a() != TickSpawnMode.Tick) break block16;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l4;
                                    ZkmStringPool.a("\u00fd", (Object)this.q.F, (Object)objectArray2, (long)6582297048623715282L, (long)l3);
                                    if (l3 <= 0L) break block20;
                                    break block21;
                                }
                                clientComponent47 = this;
                            }
                            
                            clientComponent39 = clientComponent47.q.ah;
                            object = callSite;
                            if (l3 < 0L) break block17;
                            if (object == false) break block18;
                        
                            {
                                if (clientComponent39.h) break block19;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l4;
                                ZkmStringPool.a("\u00fd", (Object)this.q.F, (Object)objectArray3, (long)6582297048623715282L, (long)l3);
                                if (l3 <= 0L) break block20;
                                if (callSite != false) break block21;
                            }
                        }
                        clientComponent39 = this.q.ah;
                    }
                    object = false;
                }
                clientComponent39.h = object;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this.q.G, (Object)objectArray4, (long)6416731251967129656L, (long)l3);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.h>";
            objectArray5[0] = l2;
            ZkmStringPool.a("r", (Object)objectArray5, (long)6401413468606258035L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float[] a(Object[] var1_1) {
        block57: {
            block59: {
                block58: {
                    block51: {
                        block52: {
                            block55: {
                                block56: {
                                    block54: {
                                        block53: {
                                            block50: {
                                                block49: {
                                                    block48: {
                                                        block47: {
                                                            block46: {
                                                                var2_2 = (Long)var1_1[0];
                                                                v0 = var2_2 = ClientComponent47.z ^ var2_2;
                                                                var4_3 = v0 ^ 132404555429883L;
                                                                var6_4 = v0 ^ 2333292077587L;
                                                                var8_5 = v0 ^ 36890781049182L;
                                                                var10_6 = v0 ^ 55652415557854L;
                                                                var12_7 = v0 ^ 74899944899330L;
                                                                var14_8 = v0 ^ 105799412666619L;
                                                                var17_9 = null;
                                                                var16_10 = ZkmStringPool.a("r", (long)-4434165885388880864L, (long)var2_2);
                                                                
                                                                v1 = new Object[1];
                                                                v1[0] = var14_8;
                                                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-4362905960338676337L, (long)var2_2);
                                                                if (var16_10 == false) break block46;
                                                            
                                                                {
                                                                    if (v2 /* !! */  == false) return var17_9;
                                                                    v2 /* !! */  = (CallSite)this.c.a();
                                                                }
                                                            }
                                                            
                                                            if (v2 /* !! */  == false) break block47;
                                                        
                                                            {
                                                                v9 = ZkmStringPool.a("\u00fd", (Object)this.q.ad, (Object)new Object[0], (long)-4411521199238125034L, (long)var2_2);
                                                                if (var16_10 == false) break block48;
                                                                if (v9 == null) break block47;
                                                            }
                                                            v10 = new Object[2];
                                                            v10[1] = var8_5;
                                                            v10[0] = ZkmStringPool.a("\u00fd", (Object)this.q.ad, (Object)new Object[0], (long)-4411521199238125034L, (long)var2_2);
                                                            return ClientComponent102.a(v10);
                                                        }
                                                        v11 = new Object[1];
                                                        v11[0] = var10_6;
                                                        v9 = ZkmStringPool.a("\u00fd", (Object)this.q.G, (Object)v11, (long)-4534905787366174646L, (long)var2_2);
                                                    }
                                                    var18_11 = v9;
                                                    
                                                    v12 = var18_11;
                                                    if (var16_10 == false) break block49;
                                                    if (v12 == null) break block50;
                                                
                                                    v12 = var18_11;
                                                }
                                                v14 = new Object[2];
                                                v14[1] = var8_5;
                                                v14[0] = v12;
                                                var17_9 = ClientComponent102.a(v14);
                                            }
                                            var19_12 = false;
                                            
                                            v15 = var17_9;
                                            if (var2_2 <= 0L || var16_10 == false) break block51;
                                        
                                            {
                                                if (v15 == null) break block52;
                                                v20 = this;
                                                if (var2_2 < 0L) break block53;
                                            }
                                            if (v20.q.ah.f == null) break block52;
                                            v20 = this;
                                        }
                                        
                                        v21 /* !! */  = v20.c.a();
                                        v22 = var16_10;
                                        if (var2_2 >= 0L) {
                                            if (v22 == false) break block54;
                                        }
                                        ** GOTO lbl117
                                    
                                        {
                                            if (!v21 /* !! */ ) break block52;
                                        }
                                        v25 = new Object[3];
                                        v25[2] = var17_9;
                                        v25[1] = this.q.ah.f.position();
                                        v25[0] = var4_3;
                                        v21 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)-4469231247013719560L, (long)var2_2);
                                    }
                                    
                                    v22 = var16_10;
lbl117:
                                    // 2 sources

                                    if (v22 == false) break block55;
                                    if (v21 /* !! */ ) break block56;
                                
                                    v21 /* !! */  = true;
                                    break block55;
                                }
                                v21 /* !! */  = false;
                            }
                            var19_12 = v21 /* !! */ ;
                        }
                        v15 = var17_9;
                    }
                    
                    if (v15 != null && !var19_12) break block57;
                
                    v28 = new Object[1];
                    v28[0] = var12_7;
                    var18_11 = ZkmStringPool.a("\u00fd", (Object)this.q.F, (Object)v28, (long)-4453459324013860445L, (long)var2_2);
                    
                    v29 = var18_11;
                    if (var16_10 == false) break block58;
                    if (v29 == null) break block59;
                
                    v29 = var18_11;
                }
                v31 = new Object[2];
                v31[1] = var8_5;
                v31[0] = v29;
                var17_9 = ClientComponent102.a(v31);
            }
            
            if (var2_2 >= 0L && var19_12) {
                v32 = new Object[1];
                v32[0] = var6_4;
                ZkmStringPool.a("\u00fd", (Object)this.q.G, (Object)v32, (long)-4520838137863077305L, (long)var2_2);
            }
        
        }
        
        if (var2_2 <= 0L) return var17_9;
        if (var18_11 == null) return var17_9;
        this.q.B.u = var18_11;
        return var17_9;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i(Object[] var1_1) {
        block23: {
            block27: {
                block26: {
                    block24: {
                        block25: {
                            block22: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (float[])var1_1[1];
                                var2_2 = ClientComponent47.z ^ var2_2;
                                var5_4 = ZkmStringPool.a("r", (long)8542140602721639874L, (long)var2_2);
                                
                                v0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8413345298427063395L, (long)var2_2);
                                if (var5_4 != false) break block22;
                            
                                {
                                    if (v0 != NCPGrimMode4.NCP) break block23;
                                }
                                v0 = this.d.a();
                            }
                            
                            v3 = BreakFullMode.Break;
                            if (var5_4 != false) break block24;
                        
                            {
                                if (v0 != v3) break block25;
                                if (this.q.ah.f != null) break block26;
                            }
                        }
                        v0 = this.d.a();
                        v3 = BreakFullMode.Full;
                    }
                    if (v0 != v3) break block23;
                }
                var6_5 = Mth.wrapDegrees((float)(var4_3[0] - ((ClientPlayerEntityAccessor)ClientComponent47.l.player).getLastYawClient()));
                
                v8 /* !! */  = var5_4;
                if (var2_2 > 0L) {
                    if (v8 /* !! */  != false) break block27;
                }
                ** GOTO lbl55
            
                {
                    cfr_temp_0 = Math.abs(var6_5) - 180.0f * this.e.a(new Object[0]).floatValue();
                    v8 /* !! */  = (CallSite)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1));
lbl55:
                    // 2 sources

                    if (v8 /* !! */  <= 0) break block23;
                }
                var4_3[0] = ((ClientPlayerEntityAccessor)ClientComponent47.l.player).getLastYawClient() + var6_5 * (180.0f * this.e.a(new Object[0]).floatValue() / Math.abs(var6_5));
                ZkmStringPool.a("\u00fd", (Object)this.q.F, (Object)new Object[0], (long)8531583558402338730L, (long)var2_2);
            }
            ZkmStringPool.a("\u00fd", (Object)this.q.G, (Object)new Object[0], (long)8364756734244481216L, (long)var2_2);
        }
    }

    @Override
    public BlockHitResult a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x1C0C9F475F50L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = blockPos;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4409424571839663913L, (long)l), (Object)objectArray3, (long)-4416993515099534473L, (long)l);
    }

    @Override
    public Vec3 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x6268FF03FC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = vec3;
        objectArray3[0] = l3;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6747085359946313660L, (long)l), (Object)objectArray3, (long)-6662737059564884738L, (long)l);
    }

    @Override
    public boolean c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x69B40A1FCF6EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = vec3;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5976529654914654441L, (long)l), (Object)objectArray3, (long)6020199197184454945L, (long)l);
    }

    @Override
    public boolean d(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x2BDDE71BA06L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = vec32;
        objectArray3[1] = l3;
        objectArray3[0] = vec3;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2853185427469817217L, (long)l), (Object)objectArray3, (long)2600780704278548799L, (long)l);
    }

    @Override
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        float[] fArray = (float[])objectArray[2];
        long l2 = l;
        long l3 = l2 ^ 0x6A306EA66B67L;
        long l4 = l2 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = fArray;
        objectArray3[1] = vec3;
        objectArray3[0] = l4;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-650236289328675616L, (long)l), (Object)objectArray3, (long)-625569727675843168L, (long)l);
    }

    @Override
    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        float[] fArray = (float[])objectArray[3];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x4F1A62BBC96EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = fArray;
        objectArray3[2] = vec32;
        objectArray3[1] = vec3;
        objectArray3[0] = l3;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6120603687936239337L, (long)l), (Object)objectArray3, (long)6272332673768746147L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean l(Object[] var1_1) {
        block9: {
            block8: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = ClientComponent47.z ^ var2_2) ^ 129913406015065L;
                var7_4 = (StrictCountMode)this.h.a();
                var6_5 = ZkmStringPool.a("r", (long)-2777995292510473669L, (long)var2_2);
                
                v0 = var7_4;
                v1 = StrictCountMode.Count;
                if (var6_5 != false) break block8;
            
                {
                    if (v0 == v1) ** GOTO lbl23
                }
                v0 = var7_4;
                v1 = StrictCountMode.Off;
            }
            
            if (v0 != v1) break block9;
lbl23:
            // 2 sources

            return false;
        
        }
        v5 = new Object[1];
        v5[0] = var4_3;
        return (boolean)ZkmStringPool.a("r", (Object)v5, (long)-2601526349083475785L, (long)var2_2);
    }

    /*
     * Exception decompiling
     */
    public void j(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    public void k(Object[] objectArray) {
        AntiCheat.V = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            l = z ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-5314086828134895594L, (long)l);
            
            Object[] objectArray2 = new Object[]{};
            objectArray2[0] = this.j.a();
            objectArray2[1] = this.i.a();
            objectArray2[2] = this.a.a();
            objectArray2[3] = this.b.a();
            objectArray2[4] = this.c.a();
            objectArray2[5] = this.o.a(new Object[0]);
            objectArray2[0] = this.n.a();
            objectArray2[0] = this.m.a(new Object[0]);
            objectArray2[0] = this.h.a();
            objectArray2[0] = this.k.a();
            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh.a>".formatted(objectArray2);
            if (callSite != false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-5448204597539147796L, (long)l) == false ? 1 : 0) != 0, (long)-5423552820137773510L, (long)l);
            }
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean m(Object[] objectArray) {
        ClientComponent47 clientComponent47;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = z ^ l;
            callSite = ZkmStringPool.a("r", (long)-6241813783801565386L, (long)l);
            
            clientComponent47 = this;
            if (callSite == false) break block7;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)-6107316110567246945L, (long)l) == NCPGrimMode4.Grim) return true;
            }
            clientComponent47 = this;
        }
        
        boolean bl = clientComponent47.c.a();
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
    }

    public boolean n(Object[] objectArray) {
        return this.c.a();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientAccessor20 a(Object[] objectArray) {
        MinecraftAccessor minecraftAccessor;
        ClientComponent47 clientComponent47;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = z ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2670904370387111513L, (long)l);
                
                clientComponent47 = this;
                if (callSite != false) break block5;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[0], (long)2835304278433660920L, (long)l) != NCPGrimMode4.Grim) break block6;
                }
                minecraftAccessor = this.x;
                return minecraftAccessor;
            }
            clientComponent47 = this;
        }
        minecraftAccessor = clientComponent47.y;
        return minecraftAccessor;
    }

    static {
        z = 91021766278125L;
        C = new HashMap(13);
        w = new Random();
    }

    private static String a(byte[] byArray) {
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

