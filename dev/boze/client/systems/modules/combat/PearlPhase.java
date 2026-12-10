/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.decoration.ItemFrame
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AlwaysForwardMode;
import dev.boze.client.enums.AlwaysMode;
import dev.boze.client.enums.CrawlAnyMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.NotCrystalsAllMode;
import dev.boze.client.enums.OnceRepeatMode;
import dev.boze.client.enums.OnlySurroundOSPlusMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.enums.YawFOVMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.TeleportedToPacketHelper;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PearlPhase
extends Module {
    public static final PearlPhase x;
    public static boolean y;
    private final ModeOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final ToggleOption F;
    private final ModeOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ModeOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final boolean M = false;
    private final boolean N = true;
    private final double O = 4.5;
    private final double P = 4.5;
    private final SlotComponent3 Q;
    private boolean R;
    public final LongState16 S;
    private final LongState16 T;
    private HitResult U;
    private float[] V;
    private static final long W;
    private static final Map Z;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = W ^ l;
            
            if (!y) return;
        
            if (PearlPhase.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.a>" + PearlPhase.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private AlwaysForwardMode a(Object[] objectArray) {
        Enum enum_;
        block12: {
            PearlPhase pearlPhase;
            long l = (Long)objectArray[0];
            long l2 = (l = W ^ l) ^ 0x769F18A9A0E0L;
            CallSite callSite = ZkmStringPool.a("r", (long)8182917240899918815L, (long)l);
            
            enum_ = this.D.a();
            if (callSite != null) return (AlwaysForwardMode)enum_;
        
            {
                if (enum_ != OnlySurroundOSPlusMode.OSPlus) break block12;
                pearlPhase = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)pearlPhase, (Object)objectArray2, (long)8285562162948484837L, (long)l) != false) {
                return AlwaysForwardMode.Always;
            }
        }
        enum_ = this.A.a();
        return (AlwaysForwardMode)enum_;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block29: {
            block27: {
                block28: {
                    block26: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = PearlPhase.W ^ var2_2) ^ 79522685722335L;
                        var6_4 = ZkmStringPool.a("r", (long)-3159359975805747593L, (long)var2_2);
                        
                        v0 = this.D.a();
                        v1 = OnlySurroundOSPlusMode.On;
                        if (var6_4 != null) break block26;
                    
                        {
                            if (v0 == v1) return true;
                        }
                        v0 = this.D.a();
                        v1 = OnlySurroundOSPlusMode.OnlySurround;
                    }
                    
                    if (var2_2 < 0L || var6_4 != null) break block27;
                
                    {
                        if (v0 != v1) break block28;
                        if (ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)-2894452634170753463L, (long)var2_2) != false) return true;
                    }
                }
                v0 = this.D.a();
                v1 = OnlySurroundOSPlusMode.OSPlus;
            }
            
            if (v0 != v1) return false;
        
            {
                v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)-2894452634170753463L, (long)var2_2);
                v12 = var6_4;
                if (var2_2 < 0L) ** GOTO lbl63
                if (v12 != null) break block29;
                if (v11 /* !! */  == false) return false;
            }
            v13 = new Object[1];
            v13[0] = var4_3;
            v11 /* !! */  = ClientComponent94.m(v13);
        }
        
        v12 = var6_4;
lbl63:
        // 2 sources

        if (v12 != null) return v11 /* !! */ ;
        if (v11 /* !! */  != false) return false;
        return true;
    
    }

    public PearlPhase() {
        long l = W ^ 0x15D4578CAE88L;
        long l2 = l ^ 0x29BB7B5E6A0CL;
        super("PearlPhase", "Automatically pearl phases", HudGraphMode.Combat, l2);
        this.z = new ModeOption("Mode", NCPGrimMode4.Grim, "Interaction mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n");
        this.A = new ModeOption("When", AlwaysForwardMode.Always, "When to pearl\n - Always: Always pearl\n - Forward: Only pearl when moving forward\n - Omni: Pearl when moving in any direction\n");
        this.B = new ModeOption("Await", OnceRepeatMode.Off, "Await horizontal collision/input to phase\n - Off: Don't wait, phase or disable instantly\n - Once: Wait once, disable after phasing\n - Repeat: Wait, stay enabled after phasing\nPlaceBlock won't work if Await is Off\n");
        this.C = new ModeOption("Swap", SilentAltMode.Silent, "Auto swap mode");
        this.D = new ModeOption("OnlyMining", OnlySurroundOSPlusMode.Off, "Only phase into blocks being mined\nUseful for countering Surround mine-outs\n - Off: Don't check if block being mined\n - On: Always check if block being mined\n - OnlySurround: Only check when Surround is on\n - OSPlus: OnlySurrounded, but more:\nOSPlus overwrites When to Always for mining phases\nSo you can use When -> Omni and use WASD to normal phase\n", () -> {
            boolean bl;
            long l = W ^ 0x15EE5D90D61DL;
            
            bl = this.B.a() != OnceRepeatMode.Off;
        
            return bl;
        });
        this.E = new ModeOption("PlaceBlock", AlwaysMode.On, "Place a block before throwing the pearl\n - Off: Won't place a block, even if no blocks found\n - On: Will place a block if no blocks in any direction found\n - Always: Will always place a block in best direction if missing\n", () -> {
            PearlPhase pearlPhase;
            CallSite callSite;
            long l;
            long l2;
            block7: {
                l2 = W ^ 0x74E7966867CDL;
                l = l2 ^ 0x4768F10AB686L;
                callSite = ZkmStringPool.a("r", (long)7487724864760008121L, (long)l2);
                
                pearlPhase = this;
                if (callSite != null) break block7;
            
                {
                    if (pearlPhase.B.a() == OnceRepeatMode.Off) return false;
                }
                pearlPhase = this;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object object = ZkmStringPool.a("\u00fd", (Object)pearlPhase, (Object)objectArray, (long)7249118733003995267L, (long)l2);
            if (callSite != null) return object;
            if (object) return false;
            return 1;
        
        });
        this.F = new ToggleOption("Sequential", true, "Sequence pearl throw after block place", () -> {
            PearlPhase pearlPhase;
            Enum enum_;
            CallSite callSite;
            long l;
            long l2;
            block12: {
                l2 = W ^ 0x2E9F768CE162L;
                l = l2 ^ 0x1D1011EE3029L;
                callSite = ZkmStringPool.a("r", (long)-2213831000825935082L, (long)l2);
                
                enum_ = this.E.a();
                if (callSite != null) break block12;
            
                {
                    if (enum_ == AlwaysMode.Off) return false;
                    enum_ = this.B.a();
                }
            }
            
            if (enum_ == OnceRepeatMode.Off) return false;
            pearlPhase = this;
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            Object object = ZkmStringPool.a("\u00fd", (Object)pearlPhase, (Object)objectArray, (long)-2146720121334153684L, (long)l2);
            if (callSite != null) return object;
            if (object) return false;
            return 1;
        
        });
        this.G = new ModeOption("Priority", YawFOVMode.Yaw, "Priority for selecting phase direction\n - Yaw: Closest direction to line*\n - FOV: Closest direction in FOV\n - Distance: Closest direction by distance\n*line from player block center through player center\n");
        this.H = new ToggleOption("Corners", true, "Consider corner blocks");
        this.I = new ToggleOption("AvoidEntities", true, "Avoid directions with entities in the way\nUseful for avoiding crystals\n");
        this.J = new ModeOption("InBlocks", CrawlAnyMode.Off, "Allow phasing while already in a block\n - Off: Don't allow phasing when in blocks\n - Crawl: Allow phasing when in blocks while crawling\n - Any: Allow phasing when in blocks regardless of crawling\n - Protocol: Don't allow phasing when in blocks or while crawling\nCrawl works on 2b2t - lets you phase through multiple blocks\nProtocol is for 1.20 and below\n");
        this.K = new ToggleOption("SkipCheck", false, "Don't check if block being pearled to is solid\nIf enabled, will only check block underneath\nThis is useful for countering self trap being mined out\n");
        this.L = new ToggleOption("FeetPhase", true, "Phase straight down into a non-air block sharing your own feet block(s)\nFor thin blocks like glass panes that sit inside your bounding box without colliding\nWhen your BB can still move but a feet cell isn't air, pearl into it instead of a wall\n");
        this.M = false;
        this.N = true;
        this.O = 4.5;
        this.P = 4.5;
        this.Q = new SlotComponent3(this, 400);
        this.S = new LongState16();
        this.T = new LongState16();
        this.U = null;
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
            long l = (Long)objectArray[0];
            long l2 = l ^ 0x2D151220132DL;
            this.R = false;
            CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l);
            this.U = null;
            this.V = null;
            String string = String.valueOf(this.J.a());
            String string2 = String.valueOf(this.G.a());
            String string3 = String.valueOf(this.E.a());
            String string4 = String.valueOf(this.B.a());
            String string5 = String.valueOf(this.A.a());
            String string6 = String.valueOf(this.z.a());
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string6 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lC.k>" + string;
            ZkmStringPool.a("r", (Object)objectArray2, (long)-336880023509106656L, (long)l);
            Bootstrap.d.unsubscribe(TeleportedToPacketHelper.class);
            CallSite callSite2 = callSite;
            
            if (callSite2 == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-300196900348878755L, (long)l) == false ? 1 : 0) != 0, (long)-357260760015832693L, (long)l);
            }
        }
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l2 = (l = W ^ l) ^ 0x6FA3FEDB729EL;
                CallSite callSite = ZkmStringPool.a("r", (long)2420668492905974727L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 1000.0;
                objectArray2[0] = l2;
                bl = this.S.a(objectArray2);
                if (callSite != null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=400)
    public void a(ClientComponent5 var1_1) {
        block80: {
            block77: {
                block78: {
                    block81: {
                        block79: {
                            block76: {
                                block75: {
                                    v0 = var2_2 = PearlPhase.W ^ 28350171197782L;
                                    var4_3 = v0 ^ 24093337170110L;
                                    var6_4 = v0 ^ 82901365699963L;
                                    var8_5 = v0 ^ 112182093491461L;
                                    var10_6 = v0 ^ 137975122671016L;
                                    var12_7 = v0 ^ 81186803939385L;
                                    var14_8 = v0 ^ 25970212376849L;
                                    var16_9 = v0 ^ 77376949091685L;
                                    var18_10 = v0 ^ 86851953350885L;
                                    var20_11 = v0 ^ 85418914898555L;
                                    var22_12 = v0 ^ 118275927315636L;
                                    var24_13 = v0 ^ 82074048335758L;
                                    var26_14 = v0 ^ 12256946505421L;
                                    var28_15 = v0 ^ 33734986738697L;
                                    var30_16 = v0 ^ 46487358726173L;
                                    var32_17 = v0 ^ 9314555603044L;
                                    var34_18 = v0 ^ 133533478173316L;
                                    var36_19 = v0 ^ 108682115035767L;
                                    var38_20 = ZkmStringPool.a("r", (long)3563142495299377954L, (long)var2_2);
                                    
                                    v1 = new Object[3];
                                    v1[2] = true;
                                    v1[1] = var10_6;
                                    v1[0] = (NCPGrimMode4)this.z.a();
                                    if (var1_1.b(v1)) {
                                        return;
                                    }
                                
                                    v3 = new Object[2];
                                    v3[1] = 350.0;
                                    v3[0] = var20_11;
                                    
                                    
                                    if (this.T.a(v3)) break block75;
                                
                                    v5 = new Object[2];
                                    v5[1] = var18_10;
                                    v5[0] = "On cooldown (" + this.T.b(new Object[0]) + " of 350ms)";
                                    ZkmStringPool.a("r", (Object)v5, (long)3502475115720035304L, (long)var2_2);
                                    return;
                                
                                }
                                v7 = new Object[1];
                                v7[0] = var8_5;
                                
                                if (ZkmStringPool.a("r", (Object)v7, (long)3511001972334423019L, (long)var2_2) != false) {
                                    v8 = new Object[2];
                                    v8[1] = var18_10;
                                    v8[0] = "Paused - hit the anticheat rotation limit";
                                    ZkmStringPool.a("r", (Object)v8, (long)3502475115720035304L, (long)var2_2);
                                    return;
                                }
                            
                                v10 = new Object[1];
                                v10[0] = var4_3;
                                var39_21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)3589011371515383994L, (long)var2_2);
                                
                                if (var39_21 != null) break block76;
                            
                                {
                                    v13 = this.B.a() == OnceRepeatMode.Off ? "disabling" : "waiting";
                                }
                                
                                v14 = new Object[2];
                                v14[1] = var18_10;
                                v14[0] = "No block to phase into, " + v13;
                                ZkmStringPool.a("r", (Object)v14, (long)3502475115720035304L, (long)var2_2);
                                v15 = this;
                            
                                {
                                    if (v15.B.a() != OnceRepeatMode.Off) return;
                                }
                                v18 = new Object[1];
                                v18[0] = var6_4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)3588077434772922993L, (long)var2_2);
                                return;
                            }
                            v19 = new Object[1];
                            v19[0] = var36_19;
                            var40_22 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)3597996309177622234L, (long)var2_2);
                            v20 = new Object[2];
                            v20[1] = var39_21;
                            v20[0] = var28_15;
                            var41_23 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)3592996641573214574L, (long)var2_2);
                            
                            if (var40_22 == false) {
                            }
                            ** GOTO lbl-1000
                        
                            
                            if (var41_23 == false) break block77;
                        
lbl-1000:
                            // 2 sources

                            {
                                v24 = new Object[2];
                                v24[1] = var39_21;
                                v24[0] = var26_14;
                                var44_24 = var41_23 != false ? " - target no longer solid" : " - currently blocked";
                                var45_25 = ZkmStringPool.a("r", (Object)v24, (long)3647555886131931526L, (long)var2_2);
                                var46_26 = var39_21.toShortString();
                            }
                            
                            v25 = new Object[2];
                            v25[1] = var18_10;
                            v25[0] = "Can't phase into " + var46_26 + " (" + (String)var45_25 + ") right now" + var44_24;
                            ZkmStringPool.a("r", (Object)v25, (long)3502475115720035304L, (long)var2_2);
                            v26 = this;
                        
                            {
                                if (v26.B.a() != OnceRepeatMode.Off) ** GOTO lbl-1000
                            }
                            
                            v29 = new Object[1];
                            v29[0] = var6_4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)3588077434772922993L, (long)var2_2);
                        
lbl-1000:
                            // 1 sources

                            {
                                if (var40_22 != false) break block78;
                                if (this.E.a() == AlwaysMode.Off) break block78;
                            }
                            v38 = new Object[1];
                            v38[0] = var30_16;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)3603273584100732440L, (long)var2_2) != false) break block78;
                            v39 = new Object[3];
                            v39[2] = (SilentAltMode)this.C.a();
                            v39[1] = LongState21.d;
                            v39[0] = var34_18;
                            if (ClientComponent118.h(v39) == -1) break block78;
                            v40 = new Object[4];
                            v40[3] = NotCrystalsAllMode.All;
                            v40[2] = var39_21;
                            v40[1] = null;
                            v40[0] = var32_17;
                            
                            if (!ClientComponent131.a(v40)) break block78;
                        
                            {
                                var42_27 /* !! */  = this.z.a() == NCPGrimMode4.NCP ? ClientComponent89.a : ClientComponent96.a;
                            }
                            
                            v43 = new Object[8];
                            v43[7] = 4.5;
                            v43[6] = 4.5;
                            v43[5] = true;
                            v43[4] = var12_7;
                            v43[3] = false;
                            v43[2] = var42_27 /* !! */ ;
                            v43[1] = var39_21;
                            v43[0] = null;
                            this.U = ModeComponent3.b(v43);
                            v44 = var39_21.toShortString();
                            v45 = this.U;
                        
                            {
                                if (v45 == null) break block79;
                            }
                            v48 = " (against " + ((BlockHitResult)this.U).getBlockPos().toShortString() + ", side " + String.valueOf(((BlockHitResult)this.U).getDirection()) + ")";
                            break block81;
                        }
                        v48 = " - no spot found";
                    }
                    
                    v49 = new Object[2];
                    v49[1] = var18_10;
                    v49[0] = "Placing a block at " + v44 + " first" + (String)v48;
                    ZkmStringPool.a("r", (Object)v49, (long)3502475115720035304L, (long)var2_2);
                    v50 = this;
                
                    {
                        if (v50.U == null) break block78;
                    }
                    v53 = new Object[2];
                    v53[1] = this.U.getLocation();
                    v53[0] = var22_12;
                    var1_1.c(v53);
                }
                this.R = false;
                return;
            }
            this.S.a(new Object[0]);
            v54 = new Object[2];
            v54[1] = var39_21;
            v54[0] = var24_13;
            this.V = (float[])ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)3503795553923875666L, (long)var2_2);
            v55 = new Object[2];
            v55[1] = var39_21;
            v55[0] = var16_9;
            var42_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v55, (long)3577256018135158116L, (long)var2_2);
            
            
            if (var42_28 == null) break block80;
        
            if (this.R) break block80;
        
            v58 = new Object[2];
            v58[1] = var14_8;
            v58[0] = var42_28.position();
            var43_29 = ClientComponent102.a(v58);
            v59 = new Object[2];
            v59[1] = var18_10;
            v59[0] = "Item frame in the way at " + var42_28.blockPosition().toShortString() + ", aiming at it to clear";
            ZkmStringPool.a("r", (Object)v59, (long)3502475115720035304L, (long)var2_2);
            var1_1.e = var43_29[0];
            var1_1.f = var43_29[1];
            var1_1.b(new Object[]{true});
            return;
        }
        var47_30 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
        var48_31 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
        var49_32 = var39_21.toShortString();
        v60 = new Object[2];
        v60[1] = var18_10;
        v60[0] = "Aiming at " + var49_32 + " to phase (yaw " + var48_31 + ", pitch " + var47_30 + ")";
        ZkmStringPool.a("r", (Object)v60, (long)3502475115720035304L, (long)var2_2);
        var1_1.e = this.V[0];
        var1_1.f = this.V[1];
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=400)
    public void a(ClientComponent8 var1_1) {
        block90: {
            block88: {
                block89: {
                    block87: {
                        block86: {
                            block85: {
                                block84: {
                                    block82: {
                                        block91: {
                                            block83: {
                                                block81: {
                                                    block76: {
                                                        block80: {
                                                            block79: {
                                                                block78: {
                                                                    block77: {
                                                                        block75: {
                                                                            v0 = var2_2 = PearlPhase.W ^ 76316504970274L;
                                                                            var4_3 = v0 ^ 89559847999374L;
                                                                            var6_4 = v0 ^ 80580851324362L;
                                                                            var8_5 = v0 ^ 26138663276559L;
                                                                            var10_6 = v0 ^ 125401797866634L;
                                                                            var12_7 = v0 ^ 97670548493142L;
                                                                            var14_8 = v0 ^ 29685242730513L;
                                                                            var16_9 = v0 ^ 20194132671889L;
                                                                            var18_10 = v0 ^ 18600629349562L;
                                                                            var20_11 = v0 ^ 18761488598799L;
                                                                            var22_12 = v0 ^ 96232252384185L;
                                                                            var24_13 = v0 ^ 72630349580669L;
                                                                            var26_14 = v0 ^ 95591088028838L;
                                                                            var28_15 = v0 ^ 135798583543469L;
                                                                            var30_16 = v0 ^ 120350281936411L;
                                                                            var32_17 = v0 ^ 41586897543152L;
                                                                            var34_18 = v0 ^ 18521280750653L;
                                                                            var36_19 = v0 ^ 68687752419075L;
                                                                            var38_20 = v0 ^ 22788559829588L;
                                                                            var40_21 = ZkmStringPool.a("r", (long)6054684634319584854L, (long)var2_2);
                                                                            
                                                                            v1 = new Object[2];
                                                                            v1[1] = var4_3;
                                                                            v1[0] = SequentialVanillaMode.Sequential;
                                                                            if (var1_1.a(v1)) {
                                                                                return;
                                                                            }
                                                                        
                                                                            v3 = new Object[1];
                                                                            v3[0] = var6_4;
                                                                            var41_22 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)6105445629365482958L, (long)var2_2);
                                                                            
                                                                            if (var41_22 != null) break block75;
                                                                        
                                                                            {
                                                                                v6 = this.B.a() == OnceRepeatMode.Off ? "disabling" : "waiting";
                                                                            }
                                                                            
                                                                            v7 = new Object[2];
                                                                            v7[1] = var16_9;
                                                                            v7[0] = "No block to phase into, " + v6;
                                                                            ZkmStringPool.a("r", (Object)v7, (long)6192192406074044060L, (long)var2_2);
                                                                            v8 = this;
                                                                        
                                                                            {
                                                                                if (v8.B.a() != OnceRepeatMode.Off) return;
                                                                            }
                                                                            v11 = new Object[1];
                                                                            v11[0] = var8_5;
                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)6106658763684792069L, (long)var2_2);
                                                                            return;
                                                                        }
                                                                        
                                                                        if (this.U == null) break block76;
                                                                    
                                                                        v13 = new Object[3];
                                                                        v13[2] = (SilentAltMode)this.C.a();
                                                                        v13[1] = LongState21.d;
                                                                        v13[0] = var32_17;
                                                                        var42_23 = ClientComponent118.h(v13);
                                                                        
                                                                        
                                                                        if (var42_23 != -1) break block77;
                                                                    
                                                                        v15 = new Object[2];
                                                                        v15[1] = var16_9;
                                                                        v15[0] = "Wanted to place a block first but none in inventory";
                                                                        ZkmStringPool.a("r", (Object)v15, (long)6192192406074044060L, (long)var2_2);
                                                                        this.U = null;
                                                                        return;
                                                                    
                                                                    }
                                                                    var43_25 = (BlockHitResult)this.U;
                                                                    var44_27 = var43_25.getBlockPos().relative(var43_25.getDirection());
                                                                    
                                                                    
                                                                    v17 = new Object[3];
                                                                    v17[2] = var42_23;
                                                                    v17[1] = var30_16;
                                                                    v17[0] = (SilentAltMode)this.C.a();
                                                                    if (this.Q.a(v17)) break block78;
                                                                
                                                                    v19 = new Object[2];
                                                                    v19[1] = var16_9;
                                                                    v19[0] = "Couldn't switch to the block to place (slot " + var42_23 + ")";
                                                                    ZkmStringPool.a("r", (Object)v19, (long)6192192406074044060L, (long)var2_2);
                                                                    this.U = null;
                                                                    return;
                                                                
                                                                }
                                                                var48_29 = var42_23;
                                                                var49_30 = String.valueOf(var43_25.getDirection());
                                                                var50_31 = var43_25.getBlockPos().toShortString();
                                                                var51_32 = var44_27.toShortString();
                                                                v21 = new Object[2];
                                                                v21[1] = var16_9;
                                                                v21[0] = "Placing a block at " + var51_32 + " (against " + var50_31 + ", side " + var49_30 + ", slot " + var48_29 + ")";
                                                                ZkmStringPool.a("r", (Object)v21, (long)6192192406074044060L, (long)var2_2);
                                                                
                                                                v22 = var1_1;
                                                                v23 = this;
                                                                v24 = VanillaPacketMode.Packet;
                                                                v25 = var43_25;
                                                                if (var42_23 != -2) break block79;
                                                                v26 = InteractionHand.OFF_HAND;
                                                                break block80;
                                                            
                                                            }
                                                            v26 = InteractionHand.MAIN_HAND;
                                                        }
                                                        v28 = new Object[5];
                                                        v28[4] = v26;
                                                        v28[3] = var34_18;
                                                        v28[2] = v25;
                                                        v28[1] = v24;
                                                        v28[0] = v23;
                                                        v22.d(v28);
                                                        ClientComponent131.a.put(var44_27, System.currentTimeMillis());
                                                        this.U = null;
                                                        v29 = new Object[1];
                                                        v29[0] = var10_6;
                                                        this.Q.a(v29);
                                                        return;
                                                    }
                                                    
                                                    v30 = new Object[2];
                                                    v30[1] = 350.0;
                                                    v30[0] = var20_11;
                                                    v31 = this.T.a(v30);
                                                
                                                    {
                                                        if (v31) break block81;
                                                    }
                                                    v34 = new Object[2];
                                                    v34[1] = var16_9;
                                                    v34[0] = "On cooldown (" + this.T.b(new Object[0]) + " of 350ms)";
                                                    ZkmStringPool.a("r", (Object)v34, (long)6192192406074044060L, (long)var2_2);
                                                    return;
                                                }
                                                v35 = new Object[1];
                                                v35[0] = var36_19;
                                                var42_24 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)6096460149469985710L, (long)var2_2);
                                                v36 = new Object[2];
                                                v36[1] = var41_22;
                                                v36[0] = var24_13;
                                                var43_26 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)6100336563939310618L, (long)var2_2);
                                                
                                                if (var42_24 == false) {
                                                }
                                                ** GOTO lbl-1000
                                            
                                                
                                                if (var43_26 == false) break block82;
                                            
lbl-1000:
                                                // 2 sources

                                                {
                                                    v40 = var41_22.toShortString();
                                                    if (var43_26 == false) break block83;
                                                }
                                                v41 = " - target no longer solid";
                                                break block91;
                                            }
                                            v41 = " - currently blocked";
                                        }
                                        v42 = new Object[2];
                                        v42[1] = var16_9;
                                        v42[0] = "Can't phase into " + v40 + " right now" + v41;
                                        ZkmStringPool.a("r", (Object)v42, (long)6192192406074044060L, (long)var2_2);
                                        return;
                                    }
                                    v43 = new Object[2];
                                    v43[1] = var41_22;
                                    v43[0] = var14_8;
                                    var44_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)6111573557682792464L, (long)var2_2);
                                    
                                    if (var44_28 == null) break block84;
                                
                                    {
                                        if (this.R) break block84;
                                    }
                                    v47 = new Object[2];
                                    v47[1] = var16_9;
                                    v47[0] = "Item frame in the way at " + var44_28.blockPosition().toShortString() + ", hitting it to clear";
                                    ZkmStringPool.a("r", (Object)v47, (long)6192192406074044060L, (long)var2_2);
                                    PearlPhase.l.player.connection.send((Packet)new ServerboundAttackPacket(var44_28.getId()));
                                    PearlPhase.l.player.swing(InteractionHand.MAIN_HAND);
                                    this.R = true;
                                }
                                v48 = new Object[3];
                                v48[2] = var26_14;
                                v48[1] = (SilentAltMode)this.C.a();
                                v48[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                var45_33 = ClientComponent118.b(v48);
                                
                                
                                if (var45_33 != -1) break block85;
                            
                                v50 = new Object[2];
                                v50[1] = var16_9;
                                v50[0] = "No pearls in inventory, disabling";
                                ZkmStringPool.a("r", (Object)v50, (long)6192192406074044060L, (long)var2_2);
                                v51 = new Object[3];
                                v51[2] = new Object[0];
                                v51[1] = var28_15;
                                v51[0] = "No pearls found";
                                ChatImpl.h(v51);
                                v52 = new Object[1];
                                v52[0] = var8_5;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)6106658763684792069L, (long)var2_2);
                                return;
                            
                            }
                            
                            v54 = this;
                        
                            {
                                if (v54.V != null) break block86;
                            }
                            v57 = new Object[2];
                            v57[1] = var16_9;
                            v57[0] = "Aim isn't ready yet, waiting";
                            ZkmStringPool.a("r", (Object)v57, (long)6192192406074044060L, (long)var2_2);
                            return;
                        }
                        
                        if (!this.R) break block87;
                        v58 = new Object[2];
                        v58[1] = var16_9;
                        v58[0] = "Throwing pearl (yaw " + String.format("%.1f", new Object[]{Float.valueOf(this.V[0])}) + ", pitch " + String.format("%.1f", new Object[]{Float.valueOf(this.V[1])}) + ")";
                        ZkmStringPool.a("r", (Object)v58, (long)6192192406074044060L, (long)var2_2);
                        PearlPhase.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastXClient(), ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastYClient(), ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastZClient(), this.V[0], this.V[1], ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastOnGround(), ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastHorizontalCollision()));
                        break block88;
                    
                    }
                    var46_34 = ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastPitchClient();
                    var47_35 = ((ClientPlayerEntityAccessor)PearlPhase.l.player).getLastYawClient();
                    
                    
                    if (var46_34 < this.V[1] - 2.0f) break block89;
                
                
                    {
                        if (!(Math.abs(var47_35 - this.V[0]) > 5.0f)) break block88;
                    }
                }
                var52_36 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
                var53_37 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
                var54_38 = String.format("%.1f", new Object[]{Float.valueOf(var46_34)});
                var55_39 = String.format("%.1f", new Object[]{Float.valueOf(var47_35)});
                v63 = new Object[2];
                v63[1] = var16_9;
                v63[0] = "Waiting for my aim to line up (now yaw " + var55_39 + " pitch " + var54_38 + ", need yaw " + var53_37 + " pitch " + var52_36 + ")";
                ZkmStringPool.a("r", (Object)v63, (long)6192192406074044060L, (long)var2_2);
                return;
            }
            
            v64 = new Object[5];
            v64[4] = var45_33;
            v64[3] = var18_10;
            v64[2] = (SilentAltMode)this.C.a();
            v64[1] = 400;
            v64[0] = this;
            v65 = PacketComponent2.f(v64);
        
            
            if (!v65) {
                v67 = new Object[2];
                v67[1] = var16_9;
                v67[0] = "Couldn't switch to pearls (slot " + var45_33 + ")";
                ZkmStringPool.a("r", (Object)v67, (long)6192192406074044060L, (long)var2_2);
                return;
            }
        
            v69 = new Object[2];
            v69[1] = var41_22;
            v69[0] = var22_12;
            var56_40 = String.format("%.1f", new Object[]{Float.valueOf(this.V[1])});
            var57_41 = String.format("%.1f", new Object[]{Float.valueOf(this.V[0])});
            var58_42 = ZkmStringPool.a("r", (Object)v69, (long)6335126929511681266L, (long)var2_2);
            var59_43 = var41_22.toShortString();
            v70 = new Object[2];
            v70[1] = var16_9;
            v70[0] = "Throwing pearl at " + var59_43 + " (" + (String)var58_42 + "), aim yaw " + var57_41 + " pitch " + var56_40;
            ZkmStringPool.a("r", (Object)v70, (long)6192192406074044060L, (long)var2_2);
            Bootstrap.d.subscribe(TeleportedToPacketHelper.class);
            v71 = new Object[2];
            v71[1] = var12_7;
            v71[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(v71);
            PearlPhase.l.player.swing(InteractionHand.MAIN_HAND);
            v72 = new Object[2];
            v72[1] = var38_20;
            v72[0] = this;
            PacketComponent2.i(v72);
            
            
            if (this.B.a() == OnceRepeatMode.Repeat) break block90;
        
            v74 = new Object[1];
            v74[0] = var8_5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v74, (long)6106658763684792069L, (long)var2_2);
            return;
        
        }
        this.R = false;
        this.T.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ItemFrame a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = l = W ^ l;
        long l3 = l2 ^ 0x5075D2A59606L;
        long l4 = l2 ^ 0x54ED77474AEBL;
        Vec3 vec3 = PearlPhase.l.player.getEyePosition();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = 1.0;
        objectArray3[2] = l4;
        objectArray3[1] = Direction.DOWN;
        objectArray3[0] = ClientComponent126.b(objectArray2);
        AABB aABB = ClientComponent126.a(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = aABB;
        objectArray4[0] = vec3;
        Vec3 vec32 = EntityHelper12.a(objectArray4).add(0.0, 0.01, 0.0);
        AABB aABB2 = new AABB(vec3, vec32).inflate(0.15);
        CallSite callSite = ZkmStringPool.a("r", (long)5287189469732168463L, (long)l);
        ItemFrame itemFrame2 = null;
        double d = Double.MAX_VALUE;
        Iterator iterator = PearlPhase.l.level.getEntitiesOfClass(ItemFrame.class, aABB2, itemFrame -> true).iterator();
        while (true) {
            ItemFrame itemFrame3;
            block7: {
                double d2;
                if (!iterator.hasNext()) {
                    return itemFrame2;
                }
                itemFrame3 = (ItemFrame)iterator.next();
                Optional optional = itemFrame3.getBoundingBox().clip(vec3, vec32);
                if (!optional.isPresent()) continue;
                double d3 = vec3.distanceToSqr((Vec3)optional.get());
                
                if (l < 0L) break block7;
                d2 = d3;
            
                {
                    if (!(d2 < d)) continue;
                }
                d = d3;
            }
            itemFrame2 = itemFrame3;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block18: {
            block17: {
                block15: {
                    block16: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (BlockPos)var1_1[1];
                        var3_2 = PearlPhase.W ^ var3_2;
                        var5_4 = ZkmStringPool.a("r", (long)-7479486953476017565L, (long)var3_2);
                        
                        v0 = this.K.a();
                        if (var5_4 != null) break block15;
                    
                        {
                            if (!v0) break block16;
                            return false;
                        }
                    }
                    v0 = this.F.a();
                }
                
                v3 = var5_4;
                if (var3_2 >= 0L) {
                    if (v3 != null) break block17;
                }
                ** GOTO lbl36
            
                {
                    if (!v0) break block18;
                }
                v0 = ClientComponent131.a.containsKey(var2_3);
            }
            
            v3 = var5_4;
lbl36:
            // 2 sources

            if (v3 != null) return v0;
            if (!v0) break block18;
            return false;
        
        }
        var6_5 = PearlPhase.l.level.getBlockState(var2_3);
        
        v7 = var6_5.blocksMotion();
        if (var5_4 != null) return v7;
        if (v7 != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block64: {
            block63: {
                block61: {
                    block62: {
                        block65: {
                            block60: {
                                block59: {
                                    var2_2 = (Long)var1_1[0];
                                    v0 = var2_2 = PearlPhase.W ^ var2_2;
                                    var4_3 = v0 ^ 43281722429241L;
                                    var6_4 = v0 ^ 113856150433754L;
                                    var8_5 = v0 ^ 878206766261L;
                                    var10_6 = v0 ^ 96400743701976L;
                                    var12_7 = v0 ^ 68170542314122L;
                                    var14_8 = ZkmStringPool.a("r", (long)454294326271159325L, (long)var2_2);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    v2 = ClientComponent80.a(v1);
                                    if (var14_8 != null) return v2;
                                    if (v2) break block59;
                                    return true;
                                
                                }
                                var15_9 = PearlPhase.l.player.getLocalBoundsForPose(PearlPhase.l.player.getPose()).move(PearlPhase.l.player.position());
                                
                                if (PearlPhase.l.level.noCollision(var15_9)) break block60;
                            
                                v5 = true;
                                break block65;
                            }
                            v5 = false;
                        }
                        var16_10 = v5;
                        v6 = new Object[1];
                        v6[0] = var10_6;
                        var17_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)433873183028692141L, (long)var2_2);
                        
                        if (!var16_10) break block61;
                    
                        {
                            if (this.J.a() == CrawlAnyMode.Off) ** GOTO lbl56
                        }
                        
                        
                        if (this.J.a() != CrawlAnyMode.Protocol) break block62;
                    
lbl56:
                        // 2 sources

                        v11 = new Object[2];
                        v11[1] = var6_4;
                        v11[0] = "Can't phase - already inside a block";
                        ZkmStringPool.a("r", (Object)v11, (long)550675003118877911L, (long)var2_2);
                        return true;
                    
                    }
                    
                    
                    if (this.J.a() != CrawlAnyMode.Crawl) break block61;
                
                
                    {
                        if (var17_11 != false) break block61;
                    }
                    v17 = new Object[2];
                    v17[1] = var6_4;
                    v17[0] = "Can't phase - inside a block and not crawling";
                    ZkmStringPool.a("r", (Object)v17, (long)550675003118877911L, (long)var2_2);
                    return true;
                }
                
                v18 = this.J.a();
                v19 = CrawlAnyMode.Protocol;
            
                
                if (v18 != v19) break block63;
            
                {
                    if (var17_11 == false) break block63;
                }
                v24 = new Object[2];
                v24[1] = var6_4;
                v24[0] = "Can't phase - crawling (Protocol mode)";
                ZkmStringPool.a("r", (Object)v24, (long)550675003118877911L, (long)var2_2);
                return true;
            }
            
            v25 = new Object[1];
            v25[0] = var12_7;
            v26 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)381524333118756123L, (long)var2_2);
            v27 = AlwaysForwardMode.Forward;
        
            {
                if (v26 != v27) break block64;
                var18_12 = PearlPhase.l.options.keyUp.isDown() == false;
            }
            
            v31 = var18_12;
        
            {
                if (v31 == false) return var18_12;
            }
            v34 = new Object[2];
            v34[1] = var6_4;
            v34[0] = "Can't phase - not holding forward";
            ZkmStringPool.a("r", (Object)v34, (long)550675003118877911L, (long)var2_2);
            return var18_12;
        }
        v35 = new Object[1];
        v35[0] = var12_7;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v35, (long)381524333118756123L, (long)var2_2) != AlwaysForwardMode.Omni) return false;
    
        {
            v38 = new Object[1];
            v38[0] = var8_5;
            var18_13 = ClientComponent94.m(v38) == false;
        }
        
        v39 = var18_13;
    
        {
            if (v39 == false) return var18_13;
        }
        v42 = new Object[2];
        v42[1] = var6_4;
        v42[0] = "Can't phase - not moving";
        ZkmStringPool.a("r", (Object)v42, (long)550675003118877911L, (long)var2_2);
        return var18_13;
    }

    private boolean e(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = W ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6999185027097250675L, (long)l);
                
                double d2 = Math.floor(PearlPhase.l.player.getEyeY()) - Math.floor(PearlPhase.l.player.getY());
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != null) break block2;
                if (d != false) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    private int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = W ^ l) ^ 0x1B7ABB89535L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = ZkmStringPool.a("r", (Object)new Object[0], (long)3973740262503528541L, (long)l);
        return Math.round(ClientComponent102.a(objectArray2)[0]) + 180;
    }

    private float[] a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = l = W ^ l;
        long l3 = l2 ^ 0x5C8F314AE4EDL;
        long l4 = l2 ^ 0xA28EEE74C0BL;
        long l5 = l2 ^ 0x16938D5E9BD7L;
        long l6 = l2 ^ 0x4FF0EFC5D223L;
        long l7 = l2 ^ 0x581794A83800L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = 1.0;
        objectArray3[2] = l7;
        objectArray3[1] = Direction.DOWN;
        objectArray3[0] = ClientComponent126.b(objectArray2);
        AABB aABB = ClientComponent126.a(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = aABB;
        objectArray4[0] = PearlPhase.l.player.getEyePosition();
        Vec3 vec3 = EntityHelper12.a(objectArray4).add(0.0, 0.01, 0.0);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l5;
        objectArray5[0] = vec3;
        float[] fArray = ClientComponent102.a(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = blockPos;
        objectArray6[0] = l4;
        String string = String.format("%.1f", Float.valueOf(fArray[1]));
        String string2 = String.format("%.1f", Float.valueOf(fArray[0]));
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray6, (long)4060199356866847552L, (long)l);
        String string3 = blockPos.toShortString();
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l6;
        objectArray7[0] = "Aiming at " + string3 + " (" + (String)((Object)callSite) + ") with yaw " + string2 + ", pitch " + string;
        ZkmStringPool.a("r", (Object)objectArray7, (long)4205600651825463598L, (long)l);
        return fArray;
    }

    private static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = W ^ l;
        return ZkmStringPool.a("\u00fd", (Object)PearlPhase.l.level.getBlockState(blockPos).getBlock().getName(), (long)8390301104229154755L, (long)l);
    }

    private static Vec3 a(Object[] objectArray) {
        return new Vec3(Math.floor(PearlPhase.l.player.getX()) + 0.5, PearlPhase.l.player.getY(), Math.floor(PearlPhase.l.player.getZ()) + 0.5);
    }

    /*
     * Exception decompiling
     */
    private BlockPos a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    private BlockPos b(Object[] var1_1) {
        block116: {
            block117: {
                block113: {
                    block112: {
                        block115: {
                            block101: {
                                block100: {
                                    block99: {
                                        block98: {
                                            block97: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = PearlPhase.W ^ var2_2;
                                                var4_3 = v0 ^ 30139832744798L;
                                                var6_4 = v0 ^ 96310766178402L;
                                                var8_5 = v0 ^ 81224239162599L;
                                                var10_6 = v0 ^ 106844924798212L;
                                                var12_7 = v0 ^ 18400167816467L;
                                                var14_8 = v0 ^ 37169143570589L;
                                                var16_9 = v0 ^ 14426964198501L;
                                                var18_10 = v0 ^ 4125991220378L;
                                                var20_11 = v0 ^ 4139307785181L;
                                                var22_12 = v0 ^ 93888494039867L;
                                                var24_13 = v0 ^ 71396805974527L;
                                                var26_14 = v0 ^ 127571167827435L;
                                                var28_15 = v0 ^ 8089102878512L;
                                                v1 = new Object[1];
                                                v1[0] = var16_9;
                                                var31_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-8672406493573277345L, (long)var2_2);
                                                var30_17 = ZkmStringPool.a("r", (long)-8897831411725127980L, (long)var2_2);
                                                
                                                v2 = var31_16;
                                            
                                                {
                                                    if (v2 == null) break block97;
                                                }
                                                v5 = new Object[2];
                                                v5[1] = var31_16;
                                                v5[0] = var22_12;
                                                v6 = new Object[2];
                                                v6[1] = var12_7;
                                                v6[0] = "Phasing into block at my feet: " + var31_16.toShortString() + " (" + (String)ZkmStringPool.a("r", (Object)v5, (long)-8689442037408998288L, (long)var2_2) + ")";
                                                ZkmStringPool.a("r", (Object)v6, (long)-8832380418007761378L, (long)var2_2);
                                                return var31_16;
                                            }
                                            v7 = new Object[1];
                                            v7[0] = var18_10;
                                            var32_18 = (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8850442252212641246L, (long)var2_2);
                                            v8 = new Object[1];
                                            v8[0] = var10_6;
                                            var33_19 = AwaitPacketHelper.a(v8);
                                            
                                            v9 = v10;
                                            v11 = v10;
                                            if (!this.H.a().booleanValue()) break block98;
                                            v12 = new Object[2];
                                            v12[1] = var33_19;
                                            v12[0] = var4_3;
                                            v13 = ClientComponent150.c(v12);
                                            break block99;
                                        
                                        }
                                        v15 = new Object[2];
                                        v15[1] = var33_19;
                                        v15[0] = var14_8;
                                        v13 = ClientComponent150.b(v15);
                                    }
                                    v9(Arrays.asList(v13));
                                    var34_20 = v11;
                                    var35_21 = var32_18 % 360.0f;
                                    
                                    v16 = var35_21;
                                    v17 = 0.0f;
                                
                                    {
                                        if (!(v16 < v17)) break block100;
                                    }
                                    var35_21 = var35_21 + 360.0f;
                                }
                                var36_22 = null;
                                var37_23 = 3.4028235E38f;
                                var47_24 = var34_20.size();
                                var48_25 = String.valueOf(this.G.a());
                                var49_26 = PearlPhase.l.player.blockPosition().toShortString();
                                
                                v20 = new Object[2];
                                v20[1] = var12_7;
                                v20[0] = "Looking for a block to phase into from " + var49_26 + " (priority " + var48_25 + ", " + var47_24 + " nearby blocks)";
                                ZkmStringPool.a("r", (Object)v20, (long)-8832380418007761378L, (long)var2_2);
                                v21 = this.E.a();
                            
                                {
                                    if (v21 != AlwaysMode.Always) break block101;
                                    v25 = this.B.a();
                                }
                                
                                if (v25 == OnceRepeatMode.Off) break block101;
                                v26 = this;
                            
                                v28 = new Object[1];
                                v28[0] = var26_14;
                                if (ZkmStringPool.a("\u00fd", (Object)v26, (Object)v28, (long)-8649382462495138834L, (long)var2_2) == false) break block115;
                            }
                            for (BlockPos var39_28 : var34_20) {
                                block111: {
                                    block110: {
                                        block108: {
                                            block107: {
                                                block106: {
                                                    block105: {
                                                        block104: {
                                                            block103: {
                                                                block102: {
                                                                    
                                                                    
                                                                    v29 = new Object[1];
                                                                    v29[0] = var26_14;
                                                                    v30 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-8649382462495138834L, (long)var2_2);
                                                                
                                                                    if (v30 == false) break block102;
                                                                
                                                                    v33 = new Object[2];
                                                                    v33[1] = true;
                                                                    v33[0] = var6_4;
                                                                    var40_29 = ClientComponent154.a.a(v33);
                                                                    
                                                                    v34 = var40_29.containsKey(var39_28);
                                                                
                                                                    {
                                                                        if (v34) break block102;
                                                                    }
                                                                    v37 = new Object[2];
                                                                    v37[1] = var12_7;
                                                                    v37[0] = "Skipping " + var39_28.toShortString() + " - not being mined";
                                                                    ZkmStringPool.a("r", (Object)v37, (long)-8832380418007761378L, (long)var2_2);
                                                                    continue;
                                                                }
                                                                v38 = new Object[2];
                                                                v38[1] = var39_28;
                                                                v38[0] = var24_13;
                                                                
                                                                
                                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-8923111726270894952L, (long)var2_2) == false) break block103;
                                                            
                                                                v40 = new Object[2];
                                                                v40[1] = var39_28;
                                                                v40[0] = var22_12;
                                                                v41 = new Object[2];
                                                                v41[1] = var12_7;
                                                                v41[0] = "Skipping " + var39_28.toShortString() + " (" + (String)ZkmStringPool.a("r", (Object)v40, (long)-8689442037408998288L, (long)var2_2) + ") - nothing solid to phase into";
                                                                ZkmStringPool.a("r", (Object)v41, (long)-8832380418007761378L, (long)var2_2);
                                                                continue;
                                                            
                                                            }
                                                            if (!this.I.a().booleanValue()) break block105;
                                                            var40_29 = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)PearlPhase.l.level, var39_28, CollisionContext.empty());
                                                            var41_30 = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)PearlPhase.l.level, var39_28.above(), CollisionContext.empty());
                                                            
                                                            
                                                            if (!PearlPhase.l.level.isUnobstructed((Entity)PearlPhase.l.player, (VoxelShape)var40_29)) break block104;
                                                        
                                                        
                                                            {
                                                                if (PearlPhase.l.level.isUnobstructed((Entity)PearlPhase.l.player, var41_30)) break block105;
                                                            }
                                                        }
                                                        v46 = new Object[2];
                                                        v46[1] = var12_7;
                                                        v46[0] = "Skipping " + var39_28.toShortString() + " - an entity is in the way";
                                                        ZkmStringPool.a("r", (Object)v46, (long)-8832380418007761378L, (long)var2_2);
                                                        continue;
                                                    }
                                                    var40_29 = var39_28.below();
                                                    
                                                    
                                                    if (PearlPhase.l.level.getBlockState((BlockPos)var40_29).blocksMotion()) break block106;
                                                
                                                    v48 = new Object[2];
                                                    v48[1] = var12_7;
                                                    v48[0] = "Skipping " + var39_28.toShortString() + " - no floor below it";
                                                    ZkmStringPool.a("r", (Object)v48, (long)-8832380418007761378L, (long)var2_2);
                                                    continue;
                                                
                                                }
                                                v50 = new Object[2];
                                                v50[1] = var20_11;
                                                v50[0] = var39_28;
                                                v51 = new Object[4];
                                                v51[3] = 1.0;
                                                v51[2] = var28_15;
                                                v51[1] = Direction.DOWN;
                                                v51[0] = ClientComponent126.b(v50);
                                                var41_30 = ClientComponent126.a(v51);
                                                var42_31 = PearlPhase.l.player.getEyePosition();
                                                v52 = new Object[2];
                                                v52[1] = var41_30;
                                                v52[0] = var42_31;
                                                var43_32 = EntityHelper12.a(v52).add(0.0, 0.01, 0.0);
                                                v53 = new Object[2];
                                                v53[1] = var8_5;
                                                v53[0] = new Vec3((double)var39_28.getX() + 0.5, var42_31.y, (double)var39_28.getZ() + 0.5);
                                                var44_33 = ClientComponent102.a(v53)[0] % 360.0f;
                                                
                                                v54 = var44_33;
                                                v55 = 0.0f;
                                            
                                                {
                                                    if (!(v54 < v55)) break block107;
                                                }
                                                var44_33 = var44_33 + 360.0f;
                                            }
                                            
                                            if (this.G.a() == YawFOVMode.Yaw) {
                                            }
                                            ** GOTO lbl261
                                        
                                            var45_34 = Math.abs(var35_21 - var44_33);
                                            
                                            break block108;
lbl261:
                                            // 1 sources

                                            v59 = this.G.a();
                                            v60 = YawFOVMode.FOV;
                                        
                                            if (v59 == v60) {
                                                block109: {
                                                    var46_35 = PearlPhase.l.player.getYRot() % 360.0f;
                                                    
                                                    if (!(var46_35 < 0.0f)) break block109;
                                                
                                                    var46_35 += 360.0f;
                                                }
                                                var45_34 = Math.abs(var46_35 - var44_33);
                                            } else {
                                                var45_34 = (float)var42_31.distanceTo(var43_32);
                                            }
                                        }
                                        
                                        v63 = var39_28.toShortString();
                                        v64 = new Object[2];
                                        v64[1] = var39_28;
                                        v64[0] = var22_12;
                                        v65 = ZkmStringPool.a("r", (Object)v64, (long)-8689442037408998288L, (long)var2_2);
                                        v66 = String.format("%.2f", new Object[]{Float.valueOf(var45_34)});
                                        if (!(var45_34 < var37_23)) break block110;
                                        v67 = " (best so far)";
                                        break block111;
                                    
                                    }
                                    v67 = "";
                                }
                                var50_36 = v67;
                                var51_37 = v66;
                                var52_38 = v65;
                                
                                v69 = new Object[2];
                                v69[1] = var12_7;
                                v69[0] = v63 + " (" + (String)var52_38 + ") is an option, score " + var51_37 + var50_36;
                                ZkmStringPool.a("r", (Object)v69, (long)-8832380418007761378L, (long)var2_2);
                                v70 = var45_34;
                            
                                {
                                    if (!(v70 < var37_23)) continue;
                                }
                                var37_23 = var45_34;
                                var36_22 = var39_28;
                            }
                        }
                        
                        v73 = var36_22;
                    
                        {
                            if (v73 != null) break block112;
                        }
                        v76 = new Object[1];
                        v76[0] = var26_14;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v76, (long)-8649382462495138834L, (long)var2_2) == false) break block116;
                    }
                    
                    if (var36_22 == null) break block113;
                
                    v78 = new Object[2];
                    v78[1] = var36_22;
                    v78[0] = var22_12;
                    v79 = "Chose " + var36_22.toShortString() + " (" + (String)ZkmStringPool.a("r", (Object)v78, (long)-8689442037408998288L, (long)var2_2) + ") to phase into";
                    break block117;
                }
                v79 = "Found nothing to phase into";
            }
            v80 = new Object[2];
            v80[1] = var12_7;
            v80[0] = v79;
            ZkmStringPool.a("r", (Object)v80, (long)-8832380418007761378L, (long)var2_2);
            return var36_22;
        }
        var38_27 = var34_20.iterator();
        while (true) {
            block114: {
                
                if (var38_27.hasNext() == false) return var36_22;
                v81 = (BlockPos)var38_27.next();
            
                var39_28 = v81;
                if (this.I.a().booleanValue()) {
                    var40_29 = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)PearlPhase.l.level, var39_28, CollisionContext.empty());
                    var41_30 = Blocks.DIRT.defaultBlockState().getCollisionShape((BlockGetter)PearlPhase.l.level, var39_28.above(), CollisionContext.empty());
                    
                    if (!PearlPhase.l.level.isUnobstructed((Entity)PearlPhase.l.player, (VoxelShape)var40_29)) continue;
                
                    
                    if (!PearlPhase.l.level.isUnobstructed((Entity)PearlPhase.l.player, var41_30)) {
                        continue;
                    }
                
                }
                var40_29 = var39_28.below();
                
                if (!PearlPhase.l.level.getBlockState((BlockPos)var40_29).blocksMotion()) {
                    continue;
                }
            
                v86 = new Object[2];
                v86[1] = var20_11;
                v86[0] = var39_28;
                v87 = new Object[4];
                v87[3] = 1.0;
                v87[2] = var28_15;
                v87[1] = Direction.DOWN;
                v87[0] = ClientComponent126.b(v86);
                var41_30 = ClientComponent126.a(v87);
                var42_31 = PearlPhase.l.player.getEyePosition();
                v88 = new Object[2];
                v88[1] = var41_30;
                v88[0] = var42_31;
                var43_32 = EntityHelper12.a(v88).add(0.0, 0.01, 0.0);
                v89 = new Object[2];
                v89[1] = var8_5;
                v89[0] = new Vec3((double)var39_28.getX() + 0.5, var42_31.y, (double)var39_28.getZ() + 0.5);
                var44_33 = ClientComponent102.a(v89)[0] % 360.0f;
                
                v90 = var44_33;
                v91 = 0.0f;
            
                {
                    if (!(v90 < v91)) break block114;
                }
                var44_33 = var44_33 + 360.0f;
            }
            var45_34 = this.G.a() == YawFOVMode.FOV ? Math.abs(var35_21 - var44_33) : (float)var42_31.distanceTo(var43_32);
            
            v94 = var45_34;
        
            {
                if (!(v94 < var37_23)) continue;
            }
            var37_23 = var45_34;
            var36_22 = var39_28;
        }
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = W ^ 0x3F9E3628AD6DL;
        
        bl = itemStack.getItem() == Items.ENDER_PEARL;
    
        return bl;
    }

    static {
        W = 83187047400776L;
        Z = new HashMap(13);
        x = new PearlPhase();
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

