/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BudgetStrictMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.OffOnMode4;
import dev.boze.client.enums.StrictStrongMode2;
import dev.boze.client.enums.VersionMode;
import dev.boze.client.gui.components.ClientComponent155;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.PearlPhase;
import dev.boze.client.systems.modules.misc.Nuker;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AntiCheat
extends Module {
    public static final AntiCheat x;
    public final ModeOption y;
    private final ValueSetting2 z;
    public final ToggleOption A;
    private final ModeOption B;
    private final ModeOption C;
    public final ToggleOption D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ValueSetting2 G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ToggleOption J;
    public final ToggleOption K;
    public final ToggleOption L;
    public final ToggleOption M;
    public final ModeOption N;
    public final ToggleOption O;
    public final ToggleOption P;
    public final ValueSetting2 Q;
    public final ValueSetting9 R;
    public final ToggleOption S;
    public final ToggleOption T;
    public static boolean U;
    public static int V;
    private int W;
    private long X;
    private static final long Y;
    private static final Map bb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = AntiCheat.Y ^ var2_2;
                var4_3 = v0 ^ 54084259137282L;
                var6_4 = v0 ^ 74838127820169L;
                var8_5 = ZkmStringPool.a("r", (long)-2027310655228294771L, (long)var2_2);
                
                v1 /* !! */  = this.A.a();
                if (var8_5 != null) break block13;
            
                {
                    if (v1 /* !! */  == false) return false;
                }
                v4 = new Object[1];
                v4[0] = var4_3;
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)PearlPhase.x, (Object)v4, (long)-2055203679312596639L, (long)var2_2);
            }
            
            v5 = var8_5;
            if (var2_2 > 0L) {
                if (v5 != null) break block14;
            }
            ** GOTO lbl42
        
            {
                if (v1 /* !! */  != false) return false;
            }
            v8 = new Object[1];
            v8[0] = var6_4;
            v1 /* !! */  = ZkmStringPool.a("r", (Object)v8, (long)-2041534289484873662L, (long)var2_2);
        }
        
        v5 = var8_5;
lbl42:
        // 2 sources

        if (v5 != null) return v1 /* !! */ ;
        if (v1 /* !! */  != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        VersionMode versionMode;
        Enum enum_;
        long l;
        block23: {
            block24: {
                boolean bl;
                String string;
                block26: {
                    ServerData serverData;
                    block25: {
                        l = (Long)objectArray[0];
                        l = Y ^ l;
                        CallSite callSite = ZkmStringPool.a("r", (long)53745162309217006L, (long)l);
                        
                        enum_ = this.B.a();
                        versionMode = VersionMode.Auto;
                        if (callSite != null) break block23;
                    
                        {
                            if (enum_ != versionMode) break block24;
                            serverData = AntiCheat.l.getCurrentServer();
                            if (l < 0L) break block25;
                        }
                        if (serverData == null) return false;
                        serverData = AntiCheat.l.getCurrentServer();
                    }
                    
                    string = serverData.ip;
                    if (l <= 0L) break block26;
                
                    {
                        if (string == null) return false;
                    }
                    string = AntiCheat.l.getCurrentServer().ip;
                }
                
                bl = string.contains("<UNRESOLVED_ZKM_STRING:dev/boze/client/lg.b>");
            
                {
                    if (!bl) return false;
                    return true;
                }
            }
            enum_ = this.B.a();
            versionMode = VersionMode.V3;
        }
        
        if (enum_ != versionMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c() {
        OffOnMode4 offOnMode4;
        Enum enum_;
        CallSite callSite;
        long l;
        long l2;
        block13: {
            long l3 = l2 = Y ^ 0x3E0264F3074BL;
            l = l3 ^ 0x4FAAF4C50299L;
            long l4 = l3 ^ 0x48AB33EB5651L;
            callSite = ZkmStringPool.a("r", (long)-5387269275584651412L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-5298752680511626378L, (long)l2) != false) return false;
        
            {
                enum_ = this.C.a();
                offOnMode4 = OffOnMode4.On;
                if (callSite != null) break block13;
                if (enum_ == offOnMode4) return true;
            }
            enum_ = this.C.a();
            offOnMode4 = OffOnMode4.Auto;
        }
        if (enum_ != offOnMode4) return false;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5298680319778290990L, (long)l2);
        if (callSite != null) return object;
        if (!object) return false;
        return true;
    
    }

    private AntiCheat() {
        long l = Y ^ 0x2B912EA67128L;
        long l2 = l ^ 0x702F346807FFL;
        super("AntiCheat", "Global Anti-Cheat related options for non-ghost mode\nAdvanced options, only change if you know what you're doing\n", HudGraphMode.Combat, l2);
        this.y = new ModeOption("Limit", StrictStrongMode2.Strict, "Respect spigot (paper)'s interaction limit\nSpigot/paper is used by almost every non-vanilla server\n - Off: Disable limit (not recommended)\n - Strict: Default interactions limit\n - Strong: One extra interaction, but might not work on all servers\n");
        this.z = new ValueSetting2("Threshold", 300, 50, 500, 10, "Spigot threshold to assume\n300 is default in it's config\n", () -> {
            boolean bl;
            long l = Y ^ 0x41C389FE7F0FL;
            
            bl = this.y.a() != StrictStrongMode2.Off;
        
            return bl;
        });
        this.A = new ToggleOption("SilentProtocol", false, "Grim silent rotations for 1.20\nOnly works with ViaFabric to 1.20.x\nWon't work on 1.21+\n");
        this.B = new ModeOption("GrimVer", VersionMode.Auto, "Grim version to assume for Grim mode\n - V2: Grim V2\n - V3: Grim V3\n - Auto: Assume V3 on 2b2t.org, V2 elsewhere\n");
        this.C = new ModeOption("GrimV3MineFix", OffOnMode4.Off, "Grim V3 mining fix - lets you AutoMine after vanilla mining\nNot needed on 2b2t, may be needed on other GrimV3 servers\n - Off: No fix, vanilla mining will break AutoMine\n - On: Always fix vanilla mining\n - Auto: Use GrimVer to determine if fix is needed\n");
        this.D = new ToggleOption("RayCastFix", false, "=When rotating, modify cross-hair ray casts\nMake them use server rotation, not client rotation\nBlockHighlight is highly recommended if this is on\n");
        this.E = new ToggleOption("SensFix", false, "=Vanilla rotations depend on mouse sensitivity\nThis will adjust Boze rotations to match\nMost anarchy servers don't check for this\n");
        this.F = new ToggleOption("StaticFix", false, "=In some edge-cases, Boze rotations may get de-synced\nOnly happens when rotating to same yaw/pitch for a while\nThis will prevent that from happening\nIt will slightly adjust your rotation to avoid de-sync\n");
        this.G = new ValueSetting2("HoldRotations", 0, 0, 20, 1, "=Most modules normally rotate for 1 tick\nThis will hold that rotation for this many ticks after\n");
        this.H = new ToggleOption("AirplaceBypass", false, "Use the offhand swap AirPlace bypass for all air placements\nApplies to the AirPlace module and every module that air places\nOff: vanilla AirPlace everywhere, including Grim mode\n");
        this.I = new ToggleOption("PlaceOnGhost", true, "=Place on ghost blocks\nThis will place on blocks before they're confirmed\n");
        this.J = new ToggleOption("StrictMultiTask", false, "=When MultiTask is off in modules, they pause while eating\nWith this on, they'll also pause while breaking blocks\n");
        this.K = new ToggleOption("SilentSync", true, "=Sync selected slot after Boze silent swap\nThis isn't required, as Vanilla syncs if un-synced on action\nHowever, turning this off breaks MultiTask where it's allowed\n");
        this.L = new ToggleOption("KickDisconnect", false, "=Makes server kick you when you press disconnect\nPrevents logout de-sync\n");
        this.M = new ToggleOption("StrictInventory", false, "Strict Inventory option for inventory-affecting modules\nThis is not needed on most servers\nIf you get stuck after modules move around items in inventory, enable\n");
        this.N = new ModeOption("FastClick", BudgetStrictMode.Off, "Rate-limit inventory clicks for alt swap\n - Off: No rate limiting\n - Budget: NCP FastClick budget tracking (ActionFrequency)\n - Strict: Hard limit of 1 click per tick\n");
        this.O = new ToggleOption("AltSilent", false, "Makes alt swap use raw packets (no local inventory change)\nAllows eating/using items while swapped on servers with MultiTask enabled\nRequires MultiTask to be enabled in the modules swapping\nMay flag/kick on servers with strict inventory checks\n");
        this.P = new ToggleOption("AltSwapCompat", false, "Use PICKUP clicks instead of SWAP for alt swap\nMay fix alt swap issues on older protocol versions\n", ClientComponent93::a);
        this.Q = new ValueSetting2("AltSwapStack", 3, 1, 5, 1, "Max alt swap stack height\nHigher values allow more concurrent swap operations\nLower values are safer but may reject swaps\n");
        this.R = new ValueSetting9("MineDuration", 1.0f, 0.5f, 1.1f, 0.05f, "Duration to assume for predicting mining");
        this.S = new ToggleOption("AssumeDouble", false, "Assume enemies are double mining\nBreakHighlight will show last 2 blocks per player\nSmart HeadBlock will trigger on either block\n");
        this.T = new ToggleOption("PhysicsTimer", false, "When Timer is active, only speed up physics/movement\nEating, mining, interactions, rotations, and packets\nwill run at normal speed. Only movement ticks faster.\n");
        this.X = -1L;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4467107763340465241L, (long)l);
        this.p = false;
        Bootstrap.d.subscribe(this);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block44: {
            block45: {
                block42: {
                    block43: {
                        block41: {
                            block40: {
                                block39: {
                                    v0 = var2_2 = AntiCheat.Y ^ 24901930641678L;
                                    var4_3 = v0 ^ 111732424210110L;
                                    var6_4 = v0 ^ 72990824614026L;
                                    var8_5 = v0 ^ 105607770322964L;
                                    var10_6 = ZkmStringPool.a("r", (long)6591505707612205353L, (long)var2_2);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var8_5;
                                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)v1, (long)6355181767103434035L, (long)var2_2);
                                    if (var10_6 != null) break block39;
                                    if (v2 /* !! */  != false) return;
                                
                                    v2 /* !! */  = (CallSite)AntiCheat.U;
                                }
                                
                                if (var10_6 != null) break block40;
                            
                                {
                                    if (v2 /* !! */  != false) return;
                                }
                                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (long)6348511488602066165L, (long)var2_2);
                            }
                            if (v2 /* !! */  == false) {
                                return;
                            }
                            var12_7 = var1_1.c;
                            
                            v6 = var12_7;
                            if (var10_6 != null) break block41;
                        
                            {
                                if (v6 instanceof ServerboundPlayerActionPacket == false) return;
                            }
                            v6 = var12_7;
                        }
                        var11_8 = (ServerboundPlayerActionPacket)v6;
                        
                        v9 = var11_8;
                        if (var10_6 != null) break block42;
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)v9, (long)6535621534126134542L, (long)var2_2) == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) break block43;
                            ** if (ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6535621534126134542L, (long)var2_2) == ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK) goto lbl70
                        }
lbl-1000:
                        // 1 sources

                        {
                            if (ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6535621534126134542L, (long)var2_2) != ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK) return;
                        }
                    }
                    v9 = var11_8;
                }
                
                v16 = new Object[2];
                v16[1] = ZkmStringPool.a("\u00fd", (Object)v9, (long)6452517086122541785L, (long)var2_2);
                v16[0] = var6_4;
                v17 /* !! */  = ClientComponent155.a(v16);
                if (var10_6 != null) break block44;
            
                {
                    if (!v17 /* !! */ ) break block45;
                }
                var1_1.a(new Object[0]);
                return;
            }
            v20 = new Object[2];
            v20[1] = ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6452517086122541785L, (long)var2_2);
            v20[0] = var4_3;
            v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Nuker.x, (Object)v20, (long)6423344613479330893L, (long)var2_2);
        }
        if (v17 /* !! */ ) {
            return;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6535621534126134542L, (long)var2_2) != ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) return;
        var1_1.a(new Object[0]);
        AntiCheat.U = true;
        AntiCheat.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, (BlockPos)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6452517086122541785L, (long)var2_2), (Direction)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6569369368540075490L, (long)var2_2)));
        AntiCheat.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, (BlockPos)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6452517086122541785L, (long)var2_2), (Direction)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6569369368540075490L, (long)var2_2)));
        AntiCheat.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, (BlockPos)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6452517086122541785L, (long)var2_2), (Direction)ZkmStringPool.a("\u00fd", (Object)var11_8, (long)6569369368540075490L, (long)var2_2)));
        AntiCheat.U = false;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            boolean bl2 = (Boolean)objectArray[1];
            l = Y ^ l;
            callSite = ZkmStringPool.a("r", (long)5878794510344813509L, (long)l);
            
            bl = bl2;
            if (callSite != null) break block7;
        
            {
                if (!bl) return false;
            }
            bl = AntiCheat.x.H.a();
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Object[] objectArray) {
        AntiCheat antiCheat;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = Y ^ l2) ^ 0x3215CE164297L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6094327666695241412L, (long)l2);
                
                antiCheat = x;
                if (callSite != null) break block5;
            
                if (antiCheat.y.a() != StrictStrongMode2.Off) break block6;
                return false;
            }
            antiCheat = x;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 1;
        objectArray2[0] = l;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)antiCheat, (Object)objectArray2, (long)-6168640022598646775L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(Object[] objectArray) {
        AntiCheat antiCheat;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = Y ^ l2) ^ 0x549A7E6F7F2DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7577588084088062842L, (long)l2);
                
                antiCheat = x;
                if (callSite != null) break block5;
            
                if (antiCheat.y.a() != StrictStrongMode2.Off) break block6;
                return false;
            }
            antiCheat = x;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 2;
        objectArray2[0] = l;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)antiCheat, (Object)objectArray2, (long)-7503295931979581005L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean f(Object[] objectArray) {
        int n;
        long l;
        long l2;
        block16: {
            AntiCheat antiCheat;
            block15: {
                int n2;
                l2 = (Long)objectArray[0];
                l = (l2 = Y ^ l2) ^ 0x402E4464A9E3L;
                CallSite callSite = ZkmStringPool.a("r", (long)6553527401132224674L, (long)l2);
                
                n2 = V;
                if (callSite != null) return n2 != 0;
            
                if (n2 != 2) break block15;
                return 1 != 0;
            }
            
            antiCheat = x;
        
            if (antiCheat.y.a() != StrictStrongMode2.Off) break block16;
            return true;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)x, (Object)objectArray2, (long)6590809083948909911L, (long)l2);
        
        n = V;
    
        if (n != 1) return (boolean)callSite;
        return true;
    }

    private int a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = Y ^ l;
        
        n = this.y.a() == StrictStrongMode2.Strong ? 0 : 0;
    
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block17: {
            block18: {
                block16: {
                    var3_2 = (Long)var1_1[0];
                    var2_3 = (Integer)var1_1[1];
                    var5_4 = (var3_2 = AntiCheat.Y ^ var3_2) ^ 68107115190237L;
                    var8_5 = System.currentTimeMillis();
                    var7_6 = ZkmStringPool.a("r", (long)6836612849874793648L, (long)var3_2);
                    v0 = new Object[1];
                    v0[0] = var5_4;
                    var10_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)6636041994541355873L, (long)var3_2);
                    
                    cfr_temp_0 = this.X - 0L;
                    v1 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var7_6 != null) break block16;
                
                    {
                        if (v1 == false) break block17;
                    }
                    cfr_temp_1 = var8_5 - this.X - (long)this.z.a(new Object[0]).intValue();
                    v1 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
                }
                
                v4 = var7_6;
                if (var3_2 > 0L) {
                    if (v4 != null) break block18;
                }
                ** GOTO lbl42
            
                {
                    if (v1 >= 0) break block17;
                }
                v1 = this.W + var2_3;
            }
            
            v4 = var7_6;
lbl42:
            // 2 sources

            if (v4 != null) return (boolean)v1;
        
            {
                if (v1 < var10_7) break block17;
            }
            v1 = 1;
            return (boolean)v1;
        }
        v1 = 0;
        return (boolean)v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block37: {
            block36: {
                block34: {
                    block35: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = AntiCheat.Y ^ var2_2) ^ 27485065923895L;
                        var7_4 = System.currentTimeMillis();
                        v0 = new Object[1];
                        v0[0] = var4_3;
                        var9_5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)5115473479554648459L, (long)var2_2);
                        var6_6 = ZkmStringPool.a("r", (long)4902909420089339482L, (long)var2_2);
                        
                        cfr_temp_0 = this.X - 0L;
                        v1 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                        if (var6_6 != null) break block34;
                    
                        {
                            if (v1 == false) break block35;
                            cfr_temp_1 = var7_4 - this.X - (long)this.z.a(new Object[0]).intValue();
                            if ((cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) >= 0) break block35;
                        }
                        v8 = this.W;
                        v1 = v8;
                        this.W = v8 + 1;
                        v9 = var6_6;
                        if (var2_2 <= 0L) ** GOTO lbl50
                        if (v9 == null) {
                            if (v1 >= var9_5) {
                                return false;
                            } else {
                                ** GOTO lbl45
                            }
                        }
                        break block34;
                    }
                    v1 = (cfr_temp_2 = this.X - 0L) == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
                }
                
                v9 = var6_6;
lbl50:
                // 2 sources

                if (v9 != null) return (boolean)v1;
            
                {
                    if (v1 == false) break block36;
                    cfr_temp_3 = var7_4 - this.X - (long)this.z.a(new Object[0]).intValue();
                    v14 = cfr_temp_3 == 0L ? 0 : (cfr_temp_3 < 0L ? -1 : 1);
                    if (var6_6 != null) return (boolean)v14;
                }
                if (v14 < 0) break block37;
            }
            this.X = var7_4;
            this.W = 0;
            v1 = 1;
            return (boolean)v1;
        }
        v14 = 1;
        return (boolean)v14;
    }

    static {
        Y = 48899418339099L;
        bb = new HashMap(13);
        x = new AntiCheat();
        U = false;
        V = 0;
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

