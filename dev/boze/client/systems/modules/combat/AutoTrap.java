/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CoverMode;
import dev.boze.client.enums.ExcludeMode;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.enums.StrictMode4;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.systems.modules.render.LogoutSpots;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.UuidHelper3;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoTrap
extends Module {
    public static AutoTrap x;
    private final ClientComponent130 y;
    private final AwaitPacketHelper z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ToggleOption C;
    private final ModeOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ValueSetting4 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final TargetComponent1 M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final SlotComponent3 P;
    private HitResult[] Q;
    private BlockHitResult R;
    private ClientComponent11 S;
    private final LongState16 T;
    private final LongState16 U;
    private int V;
    private final ArrayList W;
    private final ArrayList X;
    private Entity Y;
    private UuidHelper3 Z;
    private int aa;
    private static final long ab;
    private static final Map db;

    private AutoTrap() {
        long l;
        long l2 = l = ab ^ 0x7F25D9CCCE4FL;
        long l3 = l2 ^ 0x7440C724F75AL;
        long l4 = l2 ^ 0x3605E5172C4AL;
        super("AutoTrap", "Traps enemies with Obsidian\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", HudGraphMode.Combat, l4);
        this.y = new ClientComponent130();
        this.z = new AwaitPacketHelper();
        this.A = new ToggleOption("FeetOnly", false, "Only trap feet", () -> {
            boolean bl;
            long l = ab ^ 0x2335E7210B71L;
            CallSite callSite = ZkmStringPool.a("r", (long)3302436546017298308L, (long)l);
            
            bl = this.z.b();
            if (callSite != null) return bl;
        
            {
                if (bl) return true;
                if (this.z.c()) return false;
            }
            return true;
        });
        this.B = new ModeOption("Feet", ExcludeMode.Normal, "Feet handling (works with AirPlace)\n - Normal: Place normally at feet\n - Exclude: Don't play at feet\n - Only: Only place at feet\n", () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block7: {
                l = ab ^ 0x546B7E5AE12AL;
                callSite = ZkmStringPool.a("r", (long)-4066772641722470945L, (long)l);
                
                bl = this.z.b();
                if (callSite != null) break block7;
            
                {
                    if (bl) return false;
                }
                bl = this.z.c();
            }
            
            if (callSite != null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.C = new ToggleOption("CoverHead", false, "Cover head with obsidian\nVelocity workaround for 2b2t\n", () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block7: {
                l = ab ^ 0x781EA0F6CCEEL;
                callSite = ZkmStringPool.a("r", (long)-1563936947427688421L, (long)l);
                
                bl = this.z.b();
                if (callSite != null) break block7;
            
                {
                    if (!bl) return false;
                }
                bl = this.A.a();
            }
            
            if (callSite != null) return bl;
            if (bl) return false;
            return true;
        
        });
        this.D = new ModeOption("Head", CoverMode.Cover, "Head mode\n - Open: Leave head open\n - Cover: Cover head with obsidian\n - Only: Only place head block(s)\nOnly is only recommended together with AirPlace\n", () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block16: {
                block17: {
                    block15: {
                        l = ab ^ 0x74E3201CA370L;
                        callSite = ZkmStringPool.a("r", (long)-8802906298923569275L, (long)l);
                        
                        bl = this.z.b();
                        if (callSite != null) break block15;
                    
                        {
                            if (bl) return false;
                        }
                        bl = this.z.c();
                    }
                    
                    if (callSite != null) break block16;
                
                    {
                        if (!bl) break block17;
                        if (this.B.a() == ExcludeMode.Only) return false;
                        return true;
                    }
                }
                bl = this.A.a();
            }
            
            if (callSite != null) return bl;
            if (bl) return false;
            return true;
        
        });
        this.E = new ToggleOption("DoubleHead", false, "Place 2 blocks above head instead of 1", () -> {
            long l;
            block33: {
                boolean bl;
                block31: {
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l = ab ^ 0xFEE33C21063L;
                                callSite = ZkmStringPool.a("r", (long)3947035987359702166L, (long)l);
                                
                                bl = this.z.b();
                                if (callSite != null) break block29;
                            
                                {
                                    if (!bl) break block30;
                                    if (this.A.a() != false) return false;
                                }
                                if (this.C.a() == false) return false;
                                return true;
                            }
                            bl = this.z.c();
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (!bl) break block32;
                            if (this.B.a() == ExcludeMode.Only) return false;
                            break block33;
                        }
                    }
                    
                    bl = this.A.a();
                
                }
                if (bl) return false;
            }
            
            if (this.D.a() == CoverMode.Open) return false;
            return true;
        
        });
        this.F = new ToggleOption("NoFeetReplace", false, "Don't replace blocks around feet\nOnly applies to blocks placed after option's enabled\n");
        this.G = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.H = new ToggleOption("OnJump", false, l3, "Disable when you jump", (OptionBase)this.G);
        this.I = new ToggleOption("OnStep", false, l3, "Disable when you step", (OptionBase)this.G);
        this.J = new ToggleOption("OnTP", false, l3, "Disable when you teleport/chorus", (OptionBase)this.G);
        this.K = new ToggleOption("OnDeath", true, l3, "Disable when you die", (OptionBase)this.G);
        this.L = new ToggleOption("WhenDone", false, l3, "Disable when done auto trapping", (OptionBase)this.G);
        this.M = new TargetComponent1().a(new Object[0]);
        this.N = new ToggleOption("LogoutSpots", false, l3, "Trap logout spots when no live targets\nRequires LogoutSpots to be enabled\n", (OptionBase)this.M.c);
        this.O = new ToggleOption("Crawl", false, l3, "Place obsidian at head level inside logout spot\nForces player to crawl on relog\n", (OptionBase)this.N);
        this.P = new SlotComponent3(this, 75);
        this.Q = null;
        this.R = null;
        this.T = new LongState16();
        this.U = new LongState16();
        this.V = 0;
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = null;
        this.Z = null;
        this.aa = 0;
        Bootstrap.d.subscribe(this.y);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.y.k}, (long)-1612893981986909059L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        AutoTrap autoTrap;
        long l;
        block12: {
            block13: {
                CallSite callSite;
                long l2;
                block10: {
                    block11: {
                        l2 = (Long)objectArray[0];
                        l = l2 ^ 0L;
                        callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                        
                        autoTrap = this;
                        if (callSite != null) break block10;
                    
                        if (autoTrap.Y == null) break block11;
                        return ZkmStringPool.a("\u00fd", (Object)this.Y.getName(), (long)-5157826982340674212L, (long)l2);
                    }
                    autoTrap = this;
                }
                
                if (callSite != null) break block12;
            
                if (autoTrap.Z == null) break block13;
                return this.Z.e + " (logout)";
            }
            autoTrap = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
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
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x288D2387FEB3L;
                long l5 = l3 ^ 0x6DC56EF633CEL;
                l = l3 ^ 0x670AA43A382FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l2);
                
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l2);
                return;
            }
            this.Q = null;
            this.z.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.z.c(objectArray4);
            this.Y = null;
            this.Z = null;
            this.aa = 0;
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = ab ^ 0x4A664B102249L;
        long l3 = l2 ^ 0x2203EF32C679L;
        long l4 = l2 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.z.c(objectArray2);
        this.W.clear();
        this.X.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(DoubleState2 doubleState2) {
        Object object;
        long l;
        long l2;
        block7: {
            l2 = ab ^ 0x794F63A6BA95L;
            l = l2 ^ 0x5EAD40399839L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7192029870176160160L, (long)l2);
            
            object = this.I.a();
            if (callSite != null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)-6934520273611082146L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7167060296145465549L, (long)l2);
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
                l2 = ab ^ 0x4B111A466370L;
                l = l2 ^ 0x6CF339D941DCL;
                CallSite callSite = ZkmStringPool.a("r", (long)5032197188424724357L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.K.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5002460131910309590L, (long)l2);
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
                        long l4 = l2 = ab ^ 0x39C34ABC655CL;
                        l = l4 ^ 0x1E21692347F0L;
                        l3 = l4 ^ 0x5B6924528A8DL;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)4898093937131809193L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != null) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.J.a().booleanValue();
                    if (callSite != null) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != null) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4826126527459086182L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != null) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AutoTrap.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)4625023081955052930L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4845939367541952762L, (long)l2);
        return;
    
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
        block35: {
            block34: {
                v0 = var2_2 = AutoTrap.ab ^ 140035886832247L;
                var4_3 = v0 ^ 91220625238288L;
                var6_4 = v0 ^ 60093477892541L;
                var8_5 = v0 ^ 88929170977421L;
                var10_6 = v0 ^ 103815142780891L;
                var12_7 = v0 ^ 94576031227396L;
                var14_8 = ZkmStringPool.a("r", (long)8994463490773767810L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.z.a()) break block34;
                    return;
                }
            }
            
            if (this.S != null) {
            }
            ** GOTO lbl103
        
            v5 = new Object[3];
            v5[2] = this.z.M;
            v5[1] = var6_4;
            v5[0] = (ObsidianBlastProofMode)this.z.L.a();
            v6 = new Object[2];
            v6[1] = var4_3;
            v6[0] = LongState21.a(v5);
            var15_9 = ClientComponent118.i(v6);
            
            v7 = var15_9;
            v8 = -1;
        
            {
                if (v7 == v8) break block35;
                v12 = AutoTrap.l.player.getInventory().getSelectedSlot();
            }
            
            if (v12 != var15_9) {
            }
            ** GOTO lbl90
        
            {
                v17 = new Object[2];
                v17[1] = this.z.i.d(new Object[0]) * 50.0;
                v17[0] = var10_6;
                v18 = this.T.a(v17);
                if (!v18) break block35;
            }
            v19 = new Object[4];
            v19[3] = var15_9;
            v19[2] = var12_7;
            v19[1] = 75;
            v19[0] = this;
            v20 = ClientComponent124.a(v19);
            
            if (!v20) break block35;
            this.T.a(new Object[0]);
            v21 = this;
        
            
            v21.z.i.e(new Object[0]);
            break block35;
lbl90:
            // 1 sources

            v23 = new Object[4];
            v23[3] = var15_9;
            v23[2] = var12_7;
            v23[1] = 75;
            v23[0] = this;
            ClientComponent124.a(v23);
        
        }
        
        return;
lbl103:
        // 1 sources

        v25 = new Object[2];
        v25[1] = var8_5;
        v25[0] = this;
        ClientComponent124.a(v25);
        v26 = this;
    
        v26.T.a(new Object[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block181: {
            block186: {
                block187: {
                    block178: {
                        block180: {
                            block179: {
                                block177: {
                                    block169: {
                                        block176: {
                                            block175: {
                                                block174: {
                                                    block172: {
                                                        block173: {
                                                            block167: {
                                                                block171: {
                                                                    block170: {
                                                                        block168: {
                                                                            block163: {
                                                                                block164: {
                                                                                    block162: {
                                                                                        block161: {
                                                                                            block160: {
                                                                                                block159: {
                                                                                                    block158: {
                                                                                                        block156: {
                                                                                                            block157: {
                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                v0 = var2_2 = AutoTrap.ab ^ var2_2;
                                                                                                                var4_3 = v0 ^ 6930262059689L;
                                                                                                                var6_4 = v0 ^ 71261098696393L;
                                                                                                                var8_5 = v0 ^ 82399045175098L;
                                                                                                                var10_6 = v0 ^ 114712393851855L;
                                                                                                                var12_7 = v0 ^ 2674098731759L;
                                                                                                                var14_8 = v0 ^ 102789803258660L;
                                                                                                                var16_9 = v0 ^ 39131330373859L;
                                                                                                                var18_10 = v0 ^ 36317869372044L;
                                                                                                                var20_11 = v0 ^ 76213649274806L;
                                                                                                                var22_12 = v0 ^ 57564476925270L;
                                                                                                                var24_13 = v0 ^ 80252554761455L;
                                                                                                                var26_14 = ZkmStringPool.a("r", (long)-1251826900728167184L, (long)var2_2);
                                                                                                                
                                                                                                                v1 = this.H.a();
                                                                                                                if (var26_14 != null) break block156;
                                                                                                                if (!v1) break block157;
                                                                                                                ** GOTO lbl25
                                                                                                            
                                                                                                            }
                                                                                                            v1 = this.z.c.a();
                                                                                                        }
                                                                                                        
                                                                                                        v3 = var26_14;
lbl52:
                                                                                                        // 2 sources

                                                                                                        if (var2_2 < 0L) ** GOTO lbl66
                                                                                                        if (v3 != null) break block158;
                                                                                                        if (!v1) break block159;
                                                                                                        ** GOTO lbl59
                                                                                                    
                                                                                                    }
                                                                                                    
                                                                                                    v3 = var26_14;
lbl66:
                                                                                                    // 2 sources

                                                                                                    if (v3 != null) break block160;
                                                                                                    if (!v1) break block159;
                                                                                                
                                                                                                    v1 = true;
                                                                                                    break block160;
                                                                                                }
                                                                                                v1 = false;
                                                                                            }
                                                                                            
                                                                                            v11 = new Object[2];
                                                                                            v11[1] = var8_5;
                                                                                            v11[0] = v1;
                                                                                            v12 /* !! */  = ZkmStringPool.a("r", (Object)v11, (long)-1397335916049108705L, (long)var2_2);
                                                                                            if (var26_14 != null) break block161;
                                                                                            if (v12 /* !! */  != false) {
                                                                                                return false;
                                                                                            }
                                                                                        
                                                                                            v15 = new Object[3];
                                                                                            v15[2] = this.z.M;
                                                                                            v15[1] = var10_6;
                                                                                            v15[0] = (ObsidianBlastProofMode)this.z.L.a();
                                                                                            v16 = new Object[1];
                                                                                            v16[0] = var6_4;
                                                                                            v17 = new Object[3];
                                                                                            v17[2] = this.z.a(v16);
                                                                                            v17[1] = LongState21.a(v15);
                                                                                            v17[0] = var22_12;
                                                                                            v12 /* !! */  = (CallSite)ClientComponent118.h(v17);
                                                                                        }
                                                                                        var27_15 = v12 /* !! */ ;
                                                                                        
                                                                                        v18 /* !! */  = var27_15;
                                                                                        if (var26_14 != null) return (boolean)v18 /* !! */ ;
                                                                                        if (v18 /* !! */  != -1) break block162;
                                                                                        ** GOTO lbl116
                                                                                    
                                                                                    }
                                                                                    v21 = new Object[1];
                                                                                    v21[0] = var24_13;
                                                                                    var28_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)-1224920242354193460L, (long)var2_2);
                                                                                    
                                                                                    this.Y = null;
                                                                                    this.Z = null;
                                                                                    v22 = this.F.a();
                                                                                    v23 = var26_14;
                                                                                    if (var2_2 >= 0L) {
                                                                                        if (v23 != null) break block163;
                                                                                        if (!v22) break block164;
                                                                                    }
                                                                                    ** GOTO lbl175
                                                                                
                                                                                    for (Object var30_18 : this.W) {
                                                                                        block165: {
                                                                                            block166: {
                                                                                                
                                                                                                v22 = this.X.contains(var30_18);
                                                                                                v23 = var26_14;
                                                                                                if (var2_2 <= 0L) ** GOTO lbl175
                                                                                                if (var2_2 >= 0L) {
                                                                                                    if (v23 != null) break block163;
                                                                                                    v25 = var26_14;
                                                                                                }
                                                                                                if (var2_2 <= 0L) ** GOTO lbl161
                                                                                                if (v25 != null) break block165;
                                                                                                ** GOTO lbl151
                                                                                            
                                                                                                if (var2_2 > 0L) continue;
                                                                                            }
                                                                                            v28 = AutoTrap.l.level.getBlockState((BlockPos)var30_18).isAir();
                                                                                        }
                                                                                        
                                                                                        v25 = var26_14;
lbl161:
                                                                                        // 2 sources

                                                                                        if (v25 != null || v28) continue;
                                                                                        ** GOTO lbl166
                                                                                    
                                                                                    }
                                                                                }
                                                                                v22 = this.z.b();
                                                                            }
                                                                            
                                                                            v23 = var26_14;
lbl175:
                                                                            // 3 sources

                                                                            if (var2_2 < 0L) ** GOTO lbl238
                                                                            if (v23 != null) break block167;
                                                                            if (!v22) ** GOTO lbl231
                                                                            ** GOTO lbl182
                                                                        
                                                                            var29_17 /* !! */  = FlatTallMode.Flat;
                                                                            
                                                                            break block169;
lbl199:
                                                                            // 1 sources

                                                                            v32 = this.C.a();
                                                                        
                                                                        }
                                                                        
                                                                        if (var2_2 <= 0L) break block170;
                                                                        v33 = var26_14;
lbl207:
                                                                        // 2 sources

                                                                        if (v33 != null) break block170;
                                                                        if (!v32) break block171;
                                                                        ** GOTO lbl213
                                                                    
                                                                    }
                                                                    
                                                                    v39 = v32 != false ? FlatTallMode.DoubleTop : FlatTallMode.Top;
                                                                
                                                                    var29_17 /* !! */  = v39;
                                                                    v41 = var26_14;
                                                                    if (var2_2 < 0L) ** GOTO lbl230
                                                                    if (v41 == null) break block169;
                                                                }
                                                                var29_17 /* !! */  = FlatTallMode.Tall;
                                                                
                                                                v41 = var26_14;
lbl230:
                                                                // 2 sources

                                                                if (v41 == null) break block169;
lbl231:
                                                                // 2 sources

                                                                v22 = this.z.c();
                                                            
                                                            }
                                                            
                                                            v23 = var26_14;
lbl238:
                                                            // 2 sources

                                                            if (v23 != null) break block172;
                                                            if (!v22) break block173;
                                                            ** GOTO lbl244
                                                        
                                                        }
                                                        
                                                        v22 = this.A.a();
                                                    
                                                    }
                                                    if (!v22) ** GOTO lbl271
                                                }
                                                var29_17 /* !! */  = FlatTallMode.Flat;
                                                
                                                break block169;
lbl271:
                                                // 2 sources

                                                v49 = this;
                                            
                                                var29_17 /* !! */  = ((CoverMode)v49.D.a()).a;
                                                
                                                if (!this.E.a().booleanValue()) ** GOTO lbl299
                                                ** GOTO lbl282
                                            
                                                var29_17 /* !! */  = FlatTallMode.DoubleTop;
                                                
                                                break block169;
lbl299:
                                                // 2 sources

                                                v52 = this;
                                            
                                            }
                                            
                                            v53 = var26_14;
lbl306:
                                            // 2 sources

                                            if (v53 != null) break block176;
                                            v57 = v52.E.a();
                                        
                                            if (!v57) break block169;
                                            v52 = this;
                                        }
                                        if (v52.D.a() == CoverMode.Only) {
                                            var29_17 /* !! */  = FlatTallMode.DoubleHead;
                                        }
                                    }
                                    var30_18 = var28_16.iterator();
                                    while (var30_18.hasNext()) {
                                        var31_22 = (LivingEntity)var30_18.next();
                                        v59 = new Object[2];
                                        v59[1] = var31_22;
                                        v59[0] = var16_9;
                                        var32_19 /* !! */  = AwaitPacketHelper.b(v59);
                                        
                                        var44_21 = var31_22;
                                        var43_20 = this;
                                        v60 = new Object[5];
                                        v60[4] = (Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$calculate$0(net.minecraft.world.entity.LivingEntity net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((AutoTrap)var43_20, (LivingEntity)var44_21);
                                        v60[3] = var29_17 /* !! */ ;
                                        v60[2] = var18_10;
                                        v60[1] = var32_19 /* !! */ ;
                                        v60[0] = this.z;
                                        this.Q = ClientComponent150.b(v60);
                                        this.Y = var31_22;
                                        if (this.Q.length <= 0) continue;
                                    
                                        if (var2_2 < 0L) continue;
                                    }
                                    
                                    v62 = this;
                                    v63 = var26_14;
                                    if (var2_2 < 0L) ** GOTO lbl504
                                    if (var2_2 <= 0L) ** GOTO lbl373
                                    if (v63 != null) break block177;
                                    if (v62.Q == null) ** GOTO lbl366
                                    ** GOTO lbl353
                                
                                }
                                
                                v63 = var26_14;
lbl373:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v63 != null) break block180;
                                    v69 = v62.N.a();
                                }
                                ** GOTO lbl504
                            
                                if (!v69) break block179;
                                v71 = new Object[1];
                                v71[0] = var12_7;
                                var30_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v71, (long)-1181161995647312675L, (long)var2_2);
                                var31_22 = var30_18.iterator();
                                while (var31_22.hasNext()) {
                                    block185: {
                                        block182: {
                                            block183: {
                                                var32_19 /* !! */  = (UuidHelper3)var31_22.next();
                                                var33_23 = var32_19 /* !! */ .b / 2.0;
                                                var35_24 = new AABB(var32_19 /* !! */ .a.x - var33_23, var32_19 /* !! */ .a.y, var32_19 /* !! */ .a.z - var33_23, var32_19 /* !! */ .a.x + var33_23, var32_19 /* !! */ .a.y + var32_19 /* !! */ .c, var32_19 /* !! */ .a.z + var33_23);
                                                
                                                
                                                var46_33 /* !! */  = var32_19 /* !! */ ;
                                                var45_32 = this;
                                                v72 = new Object[5];
                                                v72[4] = (Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$calculate$1(dev.boze.client.utils.UuidHelper3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((AutoTrap)var45_32, (UuidHelper3)var46_33 /* !! */ );
                                                v72[3] = var29_17 /* !! */ ;
                                                v72[2] = var18_10;
                                                v72[1] = var35_24;
                                                v72[0] = this.z;
                                                this.Q = ClientComponent150.b(v72);
                                                this.Z = var32_19 /* !! */ ;
                                                v73 = this.Q.length;
                                                v74 = var26_14;
                                                if (var2_2 >= 0L) {
                                                    if (v74 != null) break block181;
                                                }
                                                ** GOTO lbl530
                                            
                                                if (v73 != 0) break block182;
                                                ** GOTO lbl416
                                            
                                                var36_25 = (int)Math.floor(var32_19 /* !! */ .a.y);
                                                var37_26 = (int)Math.floor(var32_19 /* !! */ .a.y + var32_19 /* !! */ .c - 0.001);
                                                
                                                v80 = var37_26 - var36_25;
                                                v81 = 1;
                                                if (var2_2 > 0L) {
                                                    v80 = v80 + v81;
                                                    v81 = 2;
                                                }
                                                if (v80 != v81) break block182;
                                            
                                                var38_27 = new HashSet<BlockPos>();
                                                var38_27.add(BlockPos.containing((double)var35_24.minX, (double)var37_26, (double)var35_24.minZ));
                                                var38_27.add(BlockPos.containing((double)var35_24.maxX, (double)var37_26, (double)var35_24.minZ));
                                                var38_27.add(BlockPos.containing((double)var35_24.minX, (double)var37_26, (double)var35_24.maxZ));
                                                var38_27.add(BlockPos.containing((double)var35_24.maxX, (double)var37_26, (double)var35_24.maxZ));
                                                var39_28 = new ArrayList<HitResult>();
                                                for (BlockPos var41_30 : var38_27) {
                                                    block184: {
                                                        
                                                        v83 = new Object[4];
                                                        v83[3] = NotCrystalsAllMode.NotCrystals;
                                                        v83[2] = var41_30;
                                                        v83[1] = null;
                                                        v83[0] = var20_11;
                                                        v84 = (int)ClientComponent131.a(v83);
                                                        v85 = var26_14;
                                                        if (var2_2 >= 0L && var2_2 > 0L) {
                                                            if (v85 != null) break block183;
                                                            if (v84 != 0) break block184;
                                                        }
                                                        ** GOTO lbl484
                                                    
                                                        if (var2_2 > 0L) continue;
                                                    }
                                                    v87 = new Object[3];
                                                    v87[2] = var41_30;
                                                    v87[1] = null;
                                                    v87[0] = var14_8;
                                                    var42_31 = this.z.a(v87);
                                                    
                                                    if (var2_2 <= 0L || var42_31 == null) continue;
                                                    var39_28.add(var42_31);
                                                
                                                }
                                                v84 = (int)var39_28.isEmpty();
                                            }
                                            
                                            v85 = var26_14;
lbl484:
                                            // 2 sources

                                            if (v85 != null) break block185;
                                            if (v84 != 0) break block182;
                                            ** GOTO lbl490
                                        
                                        }
                                        v84 = this.Q.length;
                                    }
                                    if (v84 <= 0) continue;
                                }
                            }
                            if (var2_2 < 0L) return (boolean)0;
                            v62 = this;
                        }
                        
                        v63 = var26_14;
lbl504:
                        // 3 sources

                        if (v63 != null) break block186;
                        v65 = v62.Q;
                    
                    }
                    
                    if (var2_2 > 0L) {
                        if (v65 == null) break block187;
                        v65 = this.Q;
                    }
                    v92 = v65.length;
                    ** GOTO lbl519
                
                }
                v62 = this;
            }
            v73 = v62.L.a().booleanValue();
        }
        
        v74 = var26_14;
lbl530:
        // 2 sources

        if (v74 != null) return (boolean)v73;
        if (v73 == 0) return (boolean)0;
        ** GOTO lbl536
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        long l;
        long l2;
        block33: {
            AutoTrap autoTrap;
            block34: {
                block31: {
                    AutoTrap autoTrap2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = ab ^ l2;
                                l = l3 ^ 0x297FAA64DBAL;
                                long l4 = l3 ^ 0x52BEA2C72444L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)-1644391892609744003L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.z.h;
                                objectArray2[1] = this.z.g;
                                objectArray2[0] = this.z.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                autoTrap2 = this;
                                if (callSite != null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)autoTrap2, (Object)objectArray3, (long)-1538207094886567990L, (long)l2) != false) break block30;
                                }
                                this.S = null;
                                return false;
                            }
                            autoTrap2 = this;
                        }
                        
                        if (callSite != null) break block31;
                    
                        {
                            if (autoTrap2.Q == null) break block32;
                            if (this.Q.length == 0) break block32;
                        }
                        autoTrap = this;
                        if (l2 <= 0L) break block33;
                        if (autoTrap.Q[0] instanceof BlockHitResult) break block34;
                    }
                    autoTrap2 = this;
                }
                autoTrap2.S = null;
                return false;
            }
            autoTrap = this;
        }
        
        autoTrap.R = (BlockHitResult)this.Q[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)AutoTrap.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.R.getLocation();
        objectArray4[0] = AutoTrap.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.z.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.S = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = ab ^ 0xCB840D172BBL;
                l2 = l4 ^ 0x7FA952479EFAL;
                long l5 = l4 ^ 0x1C1D31B80846L;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)6061478991222636110L, (long)l3);
                
                awaitPacketHelper = this.z;
                if (callSite != null) break block12;
            
                {
                    if (awaitPacketHelper.a()) return;
                }
                awaitPacketHelper = this.z;
            }
            
            if (awaitPacketHelper.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite != null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6132935987936608275L, (long)l3);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            BlockHitResult blockHitResult;
            long l;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    CallSite callSite;
                    block12: {
                        block13: {
                            long l2 = l = ab ^ 0x21BA3E2AEE16L;
                            long l3 = l2 ^ 0x7D77397ADCB4L;
                            long l4 = l2 ^ 0x47F75BD92B90L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-3931685154362509009L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)-3984667498905935133L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite != null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite != null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.R.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.R.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.S.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ModuleState4 moduleState4) {
        AwaitPacketHelper awaitPacketHelper;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block41: {
            Screen screen;
            boolean bl2;
            long l8 = l7 = ab ^ 0x4E87E7385238L;
            l6 = l8 ^ 0x3D96F5AEBE79L;
            long l9 = l8 ^ 0x2C2D89D6BDE9L;
            l5 = l8 ^ 0x51B4B47FC6AAL;
            l4 = l8 ^ 0x212511997436L;
            l3 = l8 ^ 0x124AE068609AL;
            l2 = l8 ^ 0x28CA82CB97BEL;
            l = l8 ^ 0x1145BC3B2662L;
            CallSite callSite = ZkmStringPool.a("r", (long)8403137705293668045L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = AutoTrap.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(AutoTrap.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.z.a();
    
        
        if (bl) return;
    
        {
            awaitPacketHelper = this.z;
        }
        
        if (awaitPacketHelper.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8475724978422210704L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)AutoTrap.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent11 clientComponent112 = this.S.b(objectArray);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent113;
        objectArray2[0] = l4;
        Pair[] pairArray = ClientComponent11.a(objectArray2);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block42: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block43: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.d += ((Double)pair.getFirst()).doubleValue();
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = pair2;
                    objectArray4[1] = clientComponent11;
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = true;
                    objectArray5[2] = ClientComponent11.l(objectArray4);
                    objectArray5[1] = l2;
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)8449234568721532161L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.R.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.R.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ClientComponent5 var1_1) {
        block35: {
            v0 = var2_2 = AutoTrap.ab ^ 77363690276490L;
            var4_3 = v0 ^ 73390106294355L;
            var6_4 = v0 ^ 91564706628487L;
            var8_5 = v0 ^ 84508170337368L;
            var10_6 = v0 ^ 96377665266933L;
            var12_7 = v0 ^ 51784328590062L;
            var14_8 = v0 ^ 134069252572833L;
            var16_9 = v0 ^ 97944539163974L;
            var18_10 = v0 ^ 71782728861161L;
            var20_11 = ZkmStringPool.a("r", (long)2319347090343791231L, (long)var2_2);
            
            if (this.z.b()) {
                return;
            }
        
            v2 = new Object[1];
            v2[0] = var6_4;
            this.z.e(v2);
            v3 = new Object[1];
            v3[0] = var4_3;
            v4 = new Object[3];
            v4[2] = this.z.d(new Object[0]);
            v4[1] = var10_6;
            v4[0] = this.z.a((Object[])v3).interactMode;
            
            if (var1_1.b(v4)) {
                return;
            }
        
            v6 = new Object[1];
            v6[0] = var8_5;
            
            if (ZkmStringPool.a("r", (Object)v6, (long)2442287361742895798L, (long)var2_2) != false) {
                return;
            }
        
            
            
            if (this.V <= 0) break block35;
        
            --this.V;
            return;
        
        }
        v10 = new Object[1];
        v10[0] = var16_9;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)2568524475414685384L, (long)var2_2) == false) {
            return;
        }
    
        
        if (this.z.d(new Object[0]) == false) return;
    
        var21_12 = 0;
        while (var21_12 < this.Q.length) {
            block37: {
                block36: {
                    var22_13 = this.Q[var21_12];
                    var23_14 = var22_13.getLocation();
                    var24_15 = false;
                    
                    if (!(var22_13 instanceof BlockHitResult)) break block36;
                
                    var25_16 = (BlockHitResult)var22_13;
                    var26_17 = var25_16.getBlockPos();
                    var27_18 = ((IBlockHitResult)var25_16).boze$getAttack();
                    if (var27_18 == null) ** GOTO lbl-1000
                    var28_19 = Surround.S.makeBoundingBox(var27_18);
                    
                    if (var28_19.contains(AutoTrap.l.player.getEyePosition())) break block37;
                
                    var23_14 = var27_18;
                    var24_15 = true;
                    
                    break block36;
                
lbl-1000:
                    // 1 sources

                    {
                        if (!AutoTrap.l.level.getBlockState(var26_17).isAir()) break block36;
                        v18 = new Object[1];
                        v18[0] = var4_3;
                        v19 = this.z.a(v18) == NCPGrimMode2.Grim;
                    }
                    
                    v20 = new Object[2];
                    v20[1] = v19;
                    v20[0] = var14_8;
                    if (ZkmStringPool.a("r", (Object)v20, (long)2510306841413273676L, (long)var2_2) == false) break block36;
                    break block37;
                
                }
                v23 = new Object[2];
                v23[1] = var23_14;
                v23[0] = var18_10;
                var1_1.c(v23);
                this.aa = var21_12;
                v24 = new Object[3];
                v24[2] = var24_15;
                v24[1] = var1_1;
                v24[0] = var12_7;
                this.z.d(v24);
                return;
            }
            ++var21_12;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ClientComponent8 var1_1) {
        block190: {
            block194: {
                block192: {
                    block191: {
                        block189: {
                            block188: {
                                block202: {
                                    block187: {
                                        v0 = var2_2 = AutoTrap.ab ^ 132521784090741L;
                                        var4_3 = v0 ^ 93653647315730L;
                                        var6_4 = v0 ^ 51426638730017L;
                                        var8_5 = v0 ^ 20112505793642L;
                                        var10_6 = v0 ^ 54409164803007L;
                                        var12_7 = v0 ^ 40240575095094L;
                                        var14_8 = v0 ^ 98616142386649L;
                                        var16_9 = v0 ^ 42915088033159L;
                                        var18_10 = v0 ^ 136773060370092L;
                                        var20_11 = v0 ^ 35303742134565L;
                                        var22_12 = v0 ^ 41532227983241L;
                                        var24_13 = v0 ^ 28481370273465L;
                                        var26_14 = v0 ^ 21825217965898L;
                                        var28_15 = v0 ^ 60685027181021L;
                                        var30_16 = v0 ^ 39192853732500L;
                                        var32_17 = v0 ^ 99396056532926L;
                                        var34_18 = v0 ^ 114053969348791L;
                                        var36_19 = v0 ^ 33854076118515L;
                                        var38_20 = v0 ^ 64516891240028L;
                                        var40_21 = v0 ^ 18565096752197L;
                                        var42_22 = v0 ^ 22493065183184L;
                                        var44_23 = v0 ^ 39900892992215L;
                                        var46_24 = v0 ^ 84499121503215L;
                                        var48_25 = v0 ^ 63360070784647L;
                                        var50_26 = v0 ^ 39086037588228L;
                                        var52_27 = v0 ^ 78292635246686L;
                                        var54_28 = v0 ^ 120337865805094L;
                                        var60_29 = ZkmStringPool.a("r", (long)-8732260632455435136L, (long)var2_2);
                                        
                                        v1 = this.z.c.a();
                                    
                                        {
                                            if (!v1) break block187;
                                        }
                                        
                                        if (!this.z.a()) break block187;
                                    
                                        v5 = true;
                                        break block202;
                                    }
                                    v5 = false;
                                }
                                
                                v6 = new Object[2];
                                v6[1] = var26_14;
                                v6[0] = v5;
                                v7 = ZkmStringPool.a("r", (Object)v6, (long)-8868727534197204625L, (long)var2_2);
                            
                                {
                                    if (v7 != false) return;
                                }
                                v10 = new Object[1];
                                v10[0] = var18_10;
                                v11 = new Object[3];
                                v11[2] = this.z.d(new Object[0]);
                                v11[1] = this.z.a((Object[])v10).type;
                                v11[0] = var30_16;
                                if (var1_1.b(v11)) {
                                    return;
                                }
                                
                                v12 = this;
                            
                                {
                                    if (v12.Q != null) break block188;
                                    return;
                                }
                            }
                            
                            v15 = this.z.h(new Object[0]);
                        
                            {
                                if (!v15) break block189;
                            }
                            this.Q = null;
                            this.aa = 0;
                            return;
                        }
                        
                        
                        if (!this.z.b()) break block190;
                    
                    
                        {
                            v24 = new Object[1];
                            v24[0] = var48_25;
                            this.z.a(v24);
                        }
                        if (this.R == null || this.S == null) {
                            
                            v25 = this.z;
                        
                            {
                                v28 = new Object[1];
                                v28[0] = var8_5;
                                if (v25.e(v28) != false) return;
                            }
                            v29 = new Object[1];
                            v29[0] = var40_21;
                            this.z.c(v29);
                            return;
                        }
                        v30 = new Object[3];
                        v30[2] = this.z.M;
                        v30[1] = var10_6;
                        v30[0] = (ObsidianBlastProofMode)this.z.L.a();
                        v31 = new Object[2];
                        v31[1] = var4_3;
                        v31[0] = LongState21.a(v30);
                        var61_30 = ClientComponent118.i(v31);
                        
                        v32 = var61_30;
                    
                        {
                            if (v32 == -1) break block191;
                            if (AutoTrap.l.player.getInventory().getSelectedSlot() == var61_30) break block192;
                        }
                    }
                    v38 = new Object[1];
                    v38[0] = var8_5;
                    
                    if (!this.z.e(v38)) {
                        v39 = new Object[1];
                        v39[0] = var40_21;
                        this.z.c(v39);
                    }
                
                    this.Q = null;
                    this.R = null;
                    this.U.a(new Object[0]);
                    return;
                }
                
                v41 = GhostRotations.x;
            
                {
                    var62_32 = v41.O == null ? new ClientComponent11((Entity)AutoTrap.l.player) : GhostRotations.x.O;
                }
                v44 = new Object[1];
                v44[0] = var44_23;
                v45 = new Object[4];
                v45[3] = true;
                v45[2] = var62_32;
                v45[1] = var36_19;
                v45[0] = (double)ZkmStringPool.a("r", (Object)v44, (long)-8715450356513048756L, (long)var2_2);
                var63_34 = ClientComponent151.b(v45);
                
                v46 = new Object[3];
                v46[2] = var16_9;
                v46[1] = var63_34;
                v46[0] = this.R;
                v47 = ClientComponent36.a(v46);
            
                {
                    if (!v47) ** GOTO lbl-1000
                    v53 = this;
                }
                v54 = new Object[2];
                v54[1] = this.z.j.d(new Object[0]) * 50.0;
                v54[0] = var14_8;
                if (v53.U.a(v54)) {
                    v55 = new Object[2];
                    v55[1] = var6_4;
                    v55[0] = this.R;
                    if (this.z.c(v55)) {
                        block193: {
                            ((KeyBindingAccessor)AutoTrap.l.options.keyUse).setClickCount(1);
                            v56 = new Object[1];
                            v56[0] = var12_7;
                            this.z.b(v56);
                            this.U.a(new Object[0]);
                            this.z.j.e(new Object[0]);
                            var64_36 = this.R.getBlockPos();
                            
                            if (AutoTrap.l.level.getBlockState(var64_36).isAir()) break block193;
                        
                            var64_36 = var64_36.relative(this.R.getDirection());
                        }
                        v58 = new Object[2];
                        v58[1] = var20_11;
                        v58[0] = var64_36;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-8771861268882312914L, (long)var2_2);
                        v59 = new Object[2];
                        v59[1] = this.R;
                        v59[0] = var32_17;
                        this.y.a(v59);
                        
                        break block194;
                    
                    }
                }
                break block194;
lbl-1000:
                // 1 sources

                {
                    v62 = this;
                }
                v63 = new Object[1];
                v63[0] = var8_5;
                
                if (!v62.z.e(v63)) {
                    v64 = new Object[1];
                    v64[0] = var40_21;
                    this.z.c(v64);
                }
            
                this.U.a(new Object[0]);
            }
            this.Q = null;
            this.R = null;
            return;
        }
        for (var61_31 = 0; var61_31 < this.Q.length; ++var61_31) {
            block201: {
                block200: {
                    block197: {
                        block199: {
                            block198: {
                                block203: {
                                    block196: {
                                        block195: {
                                            var62_33 = this.Q[var61_31];
                                            
                                            if (var62_33.getType() != HitResult.Type.BLOCK) continue;
                                        
                                            v67 = new Object[3];
                                            v67[2] = this.z.M;
                                            v67[1] = var10_6;
                                            v67[0] = (ObsidianBlastProofMode)this.z.L.a();
                                            v68 = new Object[1];
                                            v68[0] = var24_13;
                                            v69 = new Object[3];
                                            v69[2] = this.z.a(v68);
                                            v69[1] = LongState21.a(v67);
                                            v69[0] = var54_28;
                                            var63_35 = ClientComponent118.h(v69);
                                            
                                            if (var63_35 == -1) {
                                                break;
                                            }
                                        
                                            var64_37 = (BlockHitResult)var62_33;
                                            var65_38 = var64_37.getBlockPos();
                                            var66_39 = AutoTrap.l.level.getBlockState(var65_38).isAir();
                                            
                                            if (var66_39) break block195;
                                        
                                            var65_38 = var65_38.relative(var64_37.getDirection());
                                        }
                                        
                                        v72 = new Object[4];
                                        v72[3] = AutoTrap.l.player;
                                        v72[2] = var65_38;
                                        v72[1] = var22_12;
                                        v72[0] = var64_37.getBlockPos();
                                        v73 = this.z.i(v72);
                                    
                                        
                                        if (v73) {
                                            continue;
                                        }
                                    
                                        
                                        v77 = this.P;
                                        v78 = new Object[1];
                                        v78[0] = var24_13;
                                        v79 = this.z.a(v78);
                                        v80 = var63_35;
                                        v81 = this.z.v.a();
                                    
                                        {
                                            if (!v81) break block196;
                                        }
                                        
                                        if (!this.z.v.e(new Object[0])) break block196;
                                    
                                        v85 = true;
                                        break block203;
                                    }
                                    v85 = false;
                                }
                                
                                v86 = new Object[4];
                                v86[3] = v85;
                                v86[2] = v80;
                                v86[1] = var28_15;
                                v86[0] = v79;
                                v87 = v77.b(v86);
                            
                                {
                                    if (!v87) break;
                                }
                                
                                
                                if (!this.z.d(new Object[0])) break block197;
                            
                            
                                {
                                    if (!var66_39) break block198;
                                }
                                v96 = new Object[1];
                                v96[0] = var18_10;
                                
                                v97 = new Object[2];
                                v97[1] = this.z.a(v96) == NCPGrimMode2.Grim;
                                v97[0] = var52_27;
                                if (ZkmStringPool.a("r", (Object)v97, (long)-8923504300161667405L, (long)var2_2) != false) break block199;
                            
                            }
                            
                            v99 = this.aa;
                        
                            {
                                if (var61_31 <= v99) break block199;
                                v103 = new Object[2];
                                v103[1] = var64_37.getLocation();
                                v103[0] = var50_26;
                                ** if (this.z.b((Object[])v103)) goto lbl-1000
                            }
lbl-1000:
                            // 1 sources

                            {
                                break;
                            }
lbl-1000:
                            // 1 sources

                            {
                                break block197;
                            }
                        }
                        
                        v104 = this.aa;
                    
                        if (var61_31 != v104 && (var67_41 = ((IBlockHitResult)var64_37).boze$getAttack()) != null) {
                            var68_43 = Surround.S.makeBoundingBox(var67_41);
                            
                            v106 = var68_43.contains(AutoTrap.l.player.getEyePosition());
                        
                            {
                                if (v106) break block197;
                                v112 = new Object[2];
                                v112[1] = var67_41;
                                v112[0] = var50_26;
                                v113 = this.z.b(v112);
                            }
                            if (!v113) break;
                        }
                    }
                    var67_40 = false;
                    v114 = new Object[3];
                    v114[2] = var64_37;
                    v114[1] = var42_22;
                    v114[0] = this.z;
                    var68_42 = ClientComponent150.b(v114);
                    
                    if (!var68_42 || this.z.F.a() != StrictMode4.On) break block200;
                
                    var67_40 = true;
                }
                var69_44 = new AABB(var65_38);
                
                if (AutoTrap.l.level.getEntitiesOfClass(EndCrystal.class, var69_44, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block201;
            
                var67_40 = true;
            }
            
            if (AutoTrap.l.level.getBlockState(var64_37.getBlockPos()).isAir()) {
            }
            ** GOTO lbl-1000
        
            {
                v120 = var64_37;
                v121 = var63_35 == -2;
            }
            
            v122 = new Object[3];
            v122[2] = var46_24;
            v122[1] = v121;
            v122[0] = v120;
            ZkmStringPool.a("r", (Object)v122, (long)-8788546042451489615L, (long)var2_2);
        
lbl-1000:
            // 1 sources

            {
                v125 = var1_1;
                v126 = this;
                v127 = VanillaPacketMode.Packet;
                v128 = this.z.w.a();
                v129 = this.z.D.a() != TickPacketMode2.Off;
            }
            
            v130 = var64_37;
            v131 = var63_35 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        
            var56_45 = v131;
            var57_46 = v130;
            var58_47 = v129;
            var59_48 = v128;
            v133 = new Object[7];
            v133[6] = var56_45;
            v133[5] = var57_46;
            v133[4] = var58_47;
            v133[3] = var59_48;
            v133[2] = var34_18;
            v133[1] = v127;
            v133[0] = v126;
            v125.e(v133);
            
            ClientComponent131.a.put(var65_38, System.currentTimeMillis());
            v134 = new Object[2];
            v134[1] = var20_11;
            v134[0] = var65_38;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v134, (long)-8771861268882312914L, (long)var2_2);
            v135 = new Object[2];
            v135[1] = var64_37;
            v135[0] = var32_17;
            this.y.a(v135);
            this.V = this.z.b(new Object[0]);
        
            {
                if (!var67_40) continue;
            }
            ClientComponent131.a.remove(var65_38);
        }
        v138 = new Object[1];
        v138[0] = var38_20;
        this.P.a(v138);
        this.Q = null;
        this.aa = 0;
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private List c(Object[] var1_1) {
        block17: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = AutoTrap.ab ^ var2_2) ^ 23546295678544L;
            var7_4 = new ArrayList<E>();
            var8_5 = AutoTrap.l.level.entitiesForRendering().iterator();
            var6_6 = ZkmStringPool.a("r", (long)1839412631144051670L, (long)var2_2);
            while (var8_5.hasNext()) {
                block25: {
                    block23: {
                        block24: {
                            block21: {
                                block22: {
                                    block19: {
                                        block20: {
                                            block18: {
                                                var9_7 = (Entity)var8_5.next();
                                                
                                                v0 /* !! */  = var9_7;
                                                if (var2_2 <= 0L || var6_6 != null) break block17;
                                            
                                                {
                                                    v3 = v0 /* !! */  instanceof LivingEntity;
                                                    v4 = var6_6;
                                                    if (var2_2 < 0L) ** GOTO lbl32
                                                    if (v4 != null) break block18;
                                                }
                                                if (v3 == 0 && var2_2 >= 0L) continue;
                                                v5 = new Object[2];
                                                v5[1] = var9_7;
                                                v5[0] = var4_3;
                                                v3 = (int)this.M.b(v5);
                                            }
                                            
                                            v4 = var6_6;
lbl32:
                                            // 2 sources

                                            if (var2_2 >= 0L) {
                                                if (v4 != null) break block19;
                                                if (v3 != 0) break block20;
                                            }
                                            ** GOTO lbl45
                                        
                                            if (var2_2 > 0L) continue;
                                        }
                                        v3 = (cfr_temp_0 = var9_7.getEyePosition().distanceTo(AutoTrap.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                    
                                    v4 = var6_6;
lbl45:
                                    // 2 sources

                                    if (var2_2 > 0L) {
                                        if (v4 != null) break block21;
                                        if (v3 <= 0) break block22;
                                    }
                                    ** GOTO lbl58
                                
                                    if (var2_2 >= 0L) continue;
                                }
                                v3 = (int)((LivingEntity)var9_7).isDeadOrDying();
                            }
                            
                            v4 = var6_6;
lbl58:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v4 != null) break block23;
                                if (v3 == 0) break block24;
                            }
                            ** GOTO lbl71
                        
                            if (var2_2 >= 0L) continue;
                        }
                        v3 = (cfr_temp_1 = ((LivingEntity)var9_7).getHealth() + ((LivingEntity)var9_7).getAbsorptionAmount() - 0.0f) == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                    }
                    
                    v4 = var6_6;
lbl71:
                    // 2 sources

                    if (v4 != null) continue;
                    if (v3 > 0) break block25;
                
                    if (var2_2 > 0L) continue;
                }
                v3 = (int)var7_4.add((LivingEntity)var9_7);
            }
            v0 /* !! */  = var7_4.stream().sorted(Comparator.comparing((Function<LivingEntity, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getTargets$0(net.minecraft.world.entity.LivingEntity ), (Lnet/minecraft/world/entity/LivingEntity;)Ljava/lang/Float;)())).collect(Collectors.toList());
        }
        return (List)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] var1_1) {
        block18: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = AutoTrap.ab ^ var2_2) ^ 127658225611345L;
            var6_4 = ZkmStringPool.a("r", (long)-5222307939758006826L, (long)var2_2);
            
            if (!this.N.a().booleanValue()) {
                return new ArrayList<E>();
            }
        
            var7_5 = new ArrayList<E>();
            var8_6 = ZkmStringPool.a("\u00fd", (Object)LogoutSpots.x, (Object)new Object[0], (long)-5342919250626421324L, (long)var2_2).iterator();
            while (var8_6.hasNext()) {
                block20: {
                    block21: {
                        block19: {
                            var9_7 = (UuidHelper3)var8_6.next();
                            
                            v1 = this.M.a(new Object[0]).a();
                            if (var2_2 <= 0L || var6_4 != null) break block18;
                        
                            {
                                if (v1.booleanValue()) break block19;
                            }
                            v6 = new Object[2];
                            v6[1] = var4_3;
                            v6[0] = var9_7.e;
                            v7 /* !! */  = (double)ZkmStringPool.a("r", (Object)v6, (long)-5691973455038822006L, (long)var2_2);
                            v8 = var6_4;
                            if (var2_2 < 0L) ** GOTO lbl47
                            if (v8 == null) {
                                if (v7 /* !! */  != false && var2_2 > 0L) continue;
                            }
                            break block21;
                        }
                        v7 /* !! */  = (cfr_temp_0 = var9_7.a.distanceTo(AutoTrap.l.player.getEyePosition()) - (this.z.o.a(new Object[0]) + 2.5)) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    
                    v8 = var6_4;
lbl47:
                    // 2 sources

                    if (v8 != null) continue;
                    if (v7 /* !! */  <= 0) break block20;
                
                    if (var2_2 >= 0L) continue;
                }
                v7 /* !! */  = (double)var7_5.add(var9_7);
            }
            v1 = var7_5.stream().sorted(Comparator.comparing((Function<UuidHelper3, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$getLogoutTargets$0(dev.boze.client.utils.UuidHelper3 ), (Ldev/boze/client/utils/UuidHelper3;)Ljava/lang/Double;)())).collect(Collectors.toList());
        }
        return v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder3 singletonHolder3) {
        block6: {
            AutoTrap autoTrap;
            long l;
            long l2;
            block5: {
                l2 = ab ^ 0xD33B665AC22L;
                l = l2 ^ 0x2AD195FA8E8EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8464600656162479913L, (long)l2);
                
                autoTrap = this;
                if (callSite != null) break block5;
            
                {
                    if (!autoTrap.H.a().booleanValue()) break block6;
                }
                autoTrap = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)autoTrap, (Object)objectArray, (long)-8485334894288660092L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper5 entityHelper5) {
        long l = ab ^ 0x60CCC884607DL;
        
        if (this.Z == null) return;
    
        {
            if (!entityHelper5.b.getUUID().equals(this.Z.d)) return;
        }
        this.Z = null;
        this.Q = null;
    }

    private static /* synthetic */ Double lambda$getLogoutTargets$0(UuidHelper3 uuidHelper3) {
        return uuidHelper3.a.distanceTo(AutoTrap.l.player.position());
    }

    private static /* synthetic */ Float lambda$getTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)AutoTrap.l.player));
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$calculate$1(UuidHelper3 uuidHelper3, BlockPos blockPos) {
        boolean bl;
        int n;
        long l = ab ^ 0x2C11A5C32722L;
        CallSite callSite = ZkmStringPool.a("r", (long)110219095189957591L, (long)l);
        
        n = blockPos.getY();
        if (callSite != null) return n != 0;
    
        {
            if (n != (int)Math.floor(uuidHelper3.a.y)) return 1 != 0;
            bl = this.z.c();
        }
        if (bl) {
            if (this.B.a() == ExcludeMode.Exclude) {
                return false;
            }
        }
        
        
        if (this.F.a() == false) return 1 != 0;
    
    
        {
            if (this.X.contains(blockPos)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$calculate$0(LivingEntity livingEntity, BlockPos blockPos) {
        boolean bl;
        int n;
        long l = ab ^ 0x32B6F6EDCDCL;
        CallSite callSite = ZkmStringPool.a("r", (long)-398079747484102615L, (long)l);
        
        n = blockPos.getY();
        if (callSite != null) return n != 0;
    
        {
            if (n != (int)Math.floor(livingEntity.getY())) return 1 != 0;
            bl = this.z.c();
        }
        if (bl) {
            if (this.B.a() == ExcludeMode.Exclude) {
                return false;
            }
        }
        
        
        if (this.F.a() == false) return 1 != 0;
    
    
        {
            if (this.X.contains(blockPos)) return false;
        }
        return true;
    }

    static {
        ab = 69163710161865L;
        db = new HashMap(13);
        x = new AutoTrap();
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

