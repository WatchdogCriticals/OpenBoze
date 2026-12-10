/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.Options
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.gui.screens.inventory.AnvilScreen
 *  net.minecraft.client.gui.screens.inventory.BookEditScreen
 *  net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen
 *  net.minecraft.client.gui.screens.inventory.SignEditScreen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.inventory.ContainerInput
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.ItemUseAnimation
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.GrimV3OldMode;
import dev.boze.client.enums.HorizontalStrictMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPStrictMode2;
import dev.boze.client.enums.VanillaGrimMode2;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.EntityAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.PacketFly;
import dev.boze.client.systems.modules.render.FreeLook;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.FloatState;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState16;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NoSlow
extends Module {
    public static final NoSlow x;
    private ModeOption y;
    private ToggleOption z;
    private final ToggleOption A;
    public final ModeOption B;
    private final ModeOption C;
    private final ValueSetting2 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    public ModeOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    public final ToggleOption M;
    public ToggleOption N;
    public ToggleOption O;
    private long P;
    private LinkedList Q;
    private boolean R;
    private boolean S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    public boolean aa;
    private static final long ab;
    private static final Map db;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public GrimV3OldMode a(Object[] var1_1) {
        block38: {
            block39: {
                block36: {
                    block37: {
                        block35: {
                            block34: {
                                block33: {
                                    block32: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = NoSlow.ab ^ var2_2;
                                        var4_3 = v0 ^ 119467474671698L;
                                        var6_4 = v0 ^ 121450603784768L;
                                        var8_5 = v0 ^ 112795614692569L;
                                        var10_6 = v0 ^ 120808367388485L;
                                        var12_7 = ZkmStringPool.a("r", (long)-1212933232529080102L, (long)var2_2);
                                        
                                        v1 = ElytraFly.x;
                                        if (var12_7 == null) break block32;
                                    
                                        {
                                            if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)new Object[0], (long)-1163143718654130618L, (long)var2_2) == false) break block33;
                                        }
                                        v1 = ElytraFly.x;
                                    }
                                    
                                    v4 = new Object[1];
                                    v4[0] = var8_5;
                                    if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)-1319973939258344475L, (long)var2_2) != CreativeControlMode.Recast) break block33;
                                    v5 = true;
                                    break block34;
                                
                                }
                                v5 = false;
                            }
                            var13_8 = v5;
                            
                            v7 = new Object[1];
                            v7[0] = var10_6;
                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-1383004059589118289L, (long)var2_2);
                            v9 = var12_7;
                            if (var2_2 >= 0L) {
                                if (v9 == null) break block35;
                                if (v8 /* !! */  != false) return GrimV3OldMode.Off;
                            }
                            ** GOTO lbl52
                        
                            v8 /* !! */  = (CallSite)var13_8;
                        }
                        
                        v9 = var12_7;
lbl52:
                        // 2 sources

                        if (v9 == null) break block36;
                    
                        {
                            if (v8 /* !! */  == false) break block37;
                            v16 = new Object[1];
                            v16[0] = var6_4;
                            v17 = new Object[1];
                            v17[0] = var4_3;
                            v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)v16, (long)-1156392833689763699L, (long)var2_2), (Object)v17, (long)-1180222709140301801L, (long)var2_2);
                            if (var12_7 == null) break block36;
                        }
                        if (v8 /* !! */  != false) return GrimV3OldMode.Off;
                    }
                    v18 = ElytraFly.x;
                    if (var2_2 <= 0L || var12_7 == null) break block39;
                    v8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v18, (Object)new Object[0], (long)-1163143718654130618L, (long)var2_2);
                }
                if (v8 /* !! */  == false) break block38;
                v18 = ElytraFly.x;
            }
            
            v19 = new Object[1];
            v19[0] = var8_5;
            v20 = ZkmStringPool.a("\u00fd", (Object)v18, (Object)v19, (long)-1319973939258344475L, (long)var2_2);
            if (var12_7 == null) return (GrimV3OldMode)v20;
        
            {
                if (v20 != CreativeControlMode.Packet) break block38;
                return GrimV3OldMode.Off;
            }
        }
        v20 = this.y.a();
        return (GrimV3OldMode)v20;
    }

    public NoSlow() {
        long l;
        long l2 = l = ab ^ 0x14EFFEBFF48DL;
        long l3 = l2 ^ 0x2C0FE0300AEEL;
        long l4 = l2 ^ 0x1878DB0E3D0BL;
        long l5 = l2 ^ 0x6E4AC203D1FEL;
        long l6 = l2 ^ 0x45781AFDD0F3L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        super("NoSlow", "Prevents items and blocks from slowing you down", HudGraphMode.Movement, l5);
        this.y = new ModeOption("Items", GrimV3OldMode.On, "Mode to use for items\n - Off: Don't NoSlow items\n - On: Vanilla NoSlow\n - GrimV3: Grim V3 NoSlow\n - GrimV3Old: Old Grim V3 NoSlow\n - NCP: NCP NoSlow\n - NCPStrict: NCP Updated NoSlow\n - GrimV2: Grim V2 NoSlow\n - GrimV2Old: Grim V2 old version NoSlow\n - Blink: Blink NoSlow\nGrimV3 only works when you start eating standing still\nYou can move, but only once you start eating\nIf you start eating while moving, it won't NoSlow\n");
        this.z = new ToggleOption("OnlyOffhand", false, l3, "Only apply noslow to offhand items", (OptionBase)this.y);
        this.A = new ToggleOption("GroundCheck", false, "Only start noslowing when on ground", l4, () -> {
            boolean bl;
            long l = ab ^ 0x8DE021EB865L;
            long l2 = l ^ 0x43081E965121L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6602139529301421867L, (long)l) == GrimV3OldMode.Blink;
        
            return bl;
        }, this.y);
        this.B = new ModeOption("Webs", VanillaGrimMode2.Off, "Mode to use for webs\n - Off: Don't NoSlow in webs\n - Vanilla: Vanilla web NoSlow\n - Grim: Grim web NoSlow\n - GrimOld: Old Grim web NoSlow\n - WebTP: WebTP web NoSlow\n");
        this.C = new ModeOption("WebTPMode", HorizontalStrictMode.Strict, "Mode for WebTP", () -> {
            boolean bl;
            long l = ab ^ 0x68F31438326AL;
            
            bl = this.B.a() == VanillaGrimMode2.WebTP;
        
            return bl;
        });
        this.D = new ValueSetting2(n, (short)n2, "ShiftTicks", 3, (char)n3, 0, 10, 1, "Amount of ticks to shift per tick while moving through webs", this.C);
        this.E = new ToggleOption("SoulSand", false, "Prevents Soul Sand from slowing you down");
        this.F = new ToggleOption("SlimeBlocks", false, "Prevents Slime Blocks from slowing you down");
        this.G = new ToggleOption("Ladders", false, "Prevents Ladders from slowing you down");
        this.H = new ModeOption("InvMove", NCPStrictMode2.On, "Lets you move around while in inventories\n - Off: No inventory move\n - On: Normal inventory move\n - NCPStrict: NCP Updated inventory move\n");
        this.I = new ToggleOption("OnlyPickup", false, "Only apply strict to pickups, not swaps or quickmoves", l4, () -> {
            boolean bl;
            long l = ab ^ 0x1523C1871971L;
            
            bl = this.H.a() == NCPStrictMode2.NCPStrict;
        
            return bl;
        }, this.H);
        this.J = new ToggleOption("Sneak", false, l3, "Allows you to sneak while in inventories", (OptionBase)this.H);
        this.K = new ToggleOption("Look", true, l3, "Lets you use arrow keys to look around while in inventories", (OptionBase)this.H);
        this.L = new ToggleOption("IgnoreClientGUI", false, l3, "Don't move in client GUI, only in inventories", (OptionBase)this.H);
        this.M = new ToggleOption("Portals", true, "Lets you use GUIs in Nether Portals");
        this.N = new ToggleOption("Sneaking", false, "Prevents sneaking from slowing you down");
        this.O = new ToggleOption("Crawling", false, "Prevents crawling from slowing you down");
        this.P = 0L;
        this.Q = new LinkedList();
        this.R = false;
        this.S = false;
        this.aa = false;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x69A85425BD8L;
        this.R = false;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-368598906658816399L, (long)l);
    }

    @Override
    public void l() {
        long l = ab ^ 0x79E34B77E53FL;
        long l2 = l ^ 0x4393CE4AA58EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)338962075039039527L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState20 var1_1) {
        block64: {
            block63: {
                block62: {
                    block65: {
                        v0 = var2_2 = NoSlow.ab ^ 38238024142657L;
                        var4_3 = v0 ^ 115521321199109L;
                        var6_4 = v0 ^ 133799166093762L;
                        var8_5 = ZkmStringPool.a("r", (long)7895003473115152992L, (long)var2_2);
                        
                        v1 = this;
                    
                        {
                            v9 = new Object[1];
                            v9[0] = var4_3;
                            if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v9, (long)7835041746430285839L, (long)var2_2) != GrimV3OldMode.NCPStrict) break block62;
                            v10 = NoSlow.l.player.isUsingItem();
                        }
                        if (!v10) break block62;
                        if (NoSlow.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) break block65;
                        if (this.z.a().booleanValue()) break block62;
                    }
                    var1_1.k = true;
                }
                
                v11 = this.Q.isEmpty();
            
                
                if (v11) break block63;
            
                {
                    if (NoSlow.l.player.isUsingItem()) break block63;
                }
                
                if (this.R) break block63;
lbl62:
                // 2 sources

                while (true) {
                    if (this.Q.isEmpty() != false) return;
                    break;
                }
            
                NoSlow.l.player.connection.send((Packet)this.Q.poll());
                ** while (true)
            }
            
            v18 = new Object[1];
            v18[0] = var4_3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)7835041746430285839L, (long)var2_2) != GrimV3OldMode.GrimV2) return;
        
            {
                if (NoSlow.l.player.isUsingItem() == false) return;
            }
            
            
            if (NoSlow.l.player.isHandsBusy() != false) return;
        
        
            {
                v25 = NoSlow.l.player.isFallFlying();
            }
            
            if (v25 != false) return;
            v26 = NoSlow.l.player;
        
            
            v28 = v26.getUsedItemHand();
        
            {
                if (v28 != InteractionHand.OFF_HAND) break block64;
            }
            v32 = new Object[2];
            v32[1] = var6_4;
            v32[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(v32);
            return;
        }
        v33 = new Object[2];
        v33[1] = var6_4;
        v33[0] = InteractionHand.OFF_HAND;
        ClientComponent140.a(v33);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(ModuleState17 moduleState17) {
        int n;
        int n2;
        long l;
        block95: {
            block94: {
                block93: {
                    long l2;
                    block92: {
                        double d;
                        LocalPlayer localPlayer;
                        boolean bl;
                        block90: {
                            block89: {
                                l = ab ^ 0x5060767008B0L;
                                l2 = l ^ 0x2EA86A6C43C0L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-1557720511072860783L, (long)l);
                                
                                if (ClientComponent81.p) {
                                    return;
                                }
                            
                                
                                
                                if (!this.E.a().booleanValue()) break block89;
                            
                            
                                {
                                    if (NoSlow.l.level.getBlockState(NoSlow.l.player.blockPosition()).getBlock() != Blocks.SOUL_SAND) break block89;
                                }
                                NoSlow.l.player.setDeltaMovement(NoSlow.l.player.getDeltaMovement().multiply(2.5, 1.0, 2.5));
                            }
                            
                            
                            if (!this.G.a().booleanValue()) break block90;
                        
                        
                            if (NoSlow.l.player.isSuppressingSlidingDownLadder() && NoSlow.l.player.getDeltaMovement().y > 0.0) {
                                Object[] objectArray = new Object[2];
                                objectArray[1] = Blocks.LADDER;
                                objectArray[0] = l2;
                                if (ClientComponent94.l(objectArray)) {
                                    NoSlow.l.player.setDeltaMovement(NoSlow.l.player.getDeltaMovement().x, 0.169, NoSlow.l.player.getDeltaMovement().z);
                                }
                            }
                        }
                        
                        bl = this.F.a();
                    
                        
                        if (!bl) break block92;
                    
                        {
                            if (NoSlow.l.level.getBlockState(BlockPos.containing((Position)NoSlow.l.player.position().add(0.0, -0.01, 0.0))).getBlock() != Blocks.SLIME_BLOCK) break block92;
                        }
                        
                        localPlayer = NoSlow.l.player;
                    
                        {
                            if (!localPlayer.onGround()) break block92;
                        }
                        double d2 = Math.abs(NoSlow.l.player.getDeltaMovement().y);
                        
                        double d3 = d2 - 0.1;
                        d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                    
                        if (d < 0 && !NoSlow.l.player.isSteppingCarefully()) {
                            double d4 = 1.0 / (0.4 + d2 * 0.2);
                            NoSlow.l.player.setDeltaMovement(NoSlow.l.player.getDeltaMovement().multiply(d4, 1.0, d4));
                        }
                    }
                    
                    if (this.B.a() != VanillaGrimMode2.WebTP) return;
                
                    {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = Blocks.COBWEB;
                        objectArray[0] = l2;
                        if (!ClientComponent94.l(objectArray)) return;
                    }
                    
                    if (Math.floor(NoSlow.l.player.position().y) == NoSlow.l.player.position().y) return;
                
                    {
                        if (this.C.a() != HorizontalStrictMode.Strict) break block93;
                    }
                    moduleState17.e = new Vec3(moduleState17.e.x, Math.min(moduleState17.e.y, 0.0), moduleState17.e.z);
                    moduleState17.f = true;
                    break block95;
                }
                
                if (this.C.a() != HorizontalStrictMode.Horizontal) break block94;
                moduleState17.e = moduleState17.e.multiply(4.0, 1.0, 4.0);
                moduleState17.f = true;
                break block95;
            
            }
            moduleState17.e = moduleState17.e.multiply(4.0, 20.0, 4.0);
            moduleState17.f = true;
        }
        
        n2 = this.D.a(new Object[0]);
    
        {
            if (n2 <= 0) return;
        }
        ClientComponent81.p = true;
        int n3 = n = 1;
        while (true) {
            if (n >= this.D.a(new Object[0])) {
                ClientComponent81.p = false;
                return;
            }
            
            NoSlow.l.player.move(moduleState17.d, moduleState17.e);
            ((IClientPlayerEntity)NoSlow.l.player).sendMovementPackets(NoSlow.l.player.onGround());
            ++n;
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper3 playerHelper3) {
        boolean bl;
        long l;
        long l2;
        block13: {
            long l3 = l2 = ab ^ 0x1C35EE98D858L;
            long l4 = l3 ^ 0x4D1A8011F0FFL;
            l = l3 ^ 0x1175B1C581B9L;
            long l5 = l3 ^ 0x62FDF2849328L;
            CallSite callSite = ZkmStringPool.a("r", (long)4218062124288660857L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (!ClientComponent80.a(objectArray)) {
                return;
            }
        
            
            if (this.B.a() != VanillaGrimMode2.Grim) {
                return;
            }
        
            
            Object[] objectArray = new Object[2];
            objectArray[1] = Blocks.COBWEB;
            objectArray[0] = l5;
            bl = ClientComponent94.l(objectArray);
            if (callSite == null) break block13;
        
            {
                if (!bl) return;
            }
            bl = NoSlow.l.player.onGround();
        }
        
        if (!bl) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = (double)0.64f;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4240000685661425121L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block9: {
            block8: {
                var2_2 = (Double)var1_1[0];
                var4_3 = (Long)var1_1[1];
                var6_4 = (var4_3 = NoSlow.ab ^ var4_3) ^ 117866103277531L;
                var8_5 = ZkmStringPool.a("r", (long)6885877594735194239L, (long)var4_3);
                
                v0 = NoSlow.l.player;
                if (var8_5 == null) break block8;
            
                {
                    if (v0 == null) ** GOTO lbl21
                }
                v0 = NoSlow.l.player;
            }
            
            if (v0.input.getMoveVector().lengthSquared() != 0.0f) break block9;
lbl21:
            // 2 sources

            return;
        
        }
        v4 = new Object[1];
        v4[0] = var6_4;
        var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)6903127750012183200L, (long)var4_3);
        var11_7 = (double)(-Mth.sin((double)((float)var9_6))) * var2_2;
        var13_8 = (double)Mth.cos((double)((float)var9_6)) * var2_2;
        NoSlow.l.player.setDeltaMovement(new Vec3(var11_7, NoSlow.l.player.getDeltaMovement().y, var13_8));
    }

    /*
     * Unable to fully structure code
     */
    private double a(Object[] var1_1) {
        block15: {
            block16: {
                block14: {
                    block13: {
                        block12: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = NoSlow.ab ^ var2_2;
                            var5_3 = NoSlow.l.player.getYRot();
                            var4_4 = ZkmStringPool.a("r", (long)4389861060294955803L, (long)var2_2);
                            if (NoSlow.l.player.input.getMoveVector().y < 0.0f) {
                                var5_3 += 180.0;
                            }
                            var7_5 = 1.0;
                            
                            cfr_temp_0 = NoSlow.l.player.input.getMoveVector().y - 0.0f;
                            v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                            v1 = var4_4;
                            if (var2_2 <= 0L) ** GOTO lbl30
                            if (v1 == null) break block12;
                            if (v0 < 0) {
                            }
                            ** GOTO lbl23
                        
                            var7_5 = -0.5;
                            
                            if (var4_4 != null) break block13;
lbl23:
                            // 2 sources

                            v0 = (cfr_temp_1 = NoSlow.l.player.input.getMoveVector().y - 0.0f) == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                        
                        }
                        
                        v1 = var4_4;
lbl30:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v1 == null) break block14;
                            if (v0 <= 0) break block13;
                        }
                        ** GOTO lbl43
                    
                        var7_5 = 0.5;
                    }
                    v0 = (cfr_temp_2 = NoSlow.l.player.input.getMoveVector().x - 0.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                }
                
                v1 = var4_4;
lbl43:
                // 2 sources

                if (v1 == null) break block15;
                if (v0 <= 0) break block16;
            
                var5_3 -= 90.0 * var7_5;
            }
            v0 = (cfr_temp_3 = NoSlow.l.player.input.getMoveVector().x - 0.0f) == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
        }
        if (v0 < 0) {
            var5_3 += 90.0 * var7_5;
        }
        return Math.toRadians(var5_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        CallSite callSite;
        long l;
        block16: {
            NoSlow noSlow;
            CallSite callSite2;
            long l2;
            long l3;
            block15: {
                l = (Long)objectArray[0];
                long l4 = l = ab ^ l;
                l3 = l4 ^ 0x27844125B5FL;
                l2 = l4 ^ 0x62C5C9C748A5L;
                callSite2 = ZkmStringPool.a("r", (long)5821681783967792954L, (long)l);
                
                noSlow = this;
                if (callSite2 == null) break block15;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)noSlow, (Object)new Object[0], (long)5781392570788706726L, (long)l) == false) return;
                }
                noSlow = this;
            }
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            if (ZkmStringPool.a("\u00fd", (Object)noSlow, (Object)objectArray2, (long)5900212062739981653L, (long)l) != GrimV3OldMode.Blink) return;
        
            {
                callSite = ZkmStringPool.a("\u00fd", (Object)PacketFly.x, (Object)new Object[0], (long)5781392570788706726L, (long)l);
                if (l <= 0L || callSite2 == null) break block16;
                if (callSite != false) return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5993897721722947919L, (long)l);
        }
        
        if (callSite != false) return;
        NoSlow.l.player.releaseUsingItem();
        ((MinecraftClientAccessor)NoSlow.l).setItemUseCooldown(4);
        return;
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block263: {
            block262: {
                block259: {
                    block261: {
                        block260: {
                            block258: {
                                block255: {
                                    block257: {
                                        block256: {
                                            block254: {
                                                block253: {
                                                    block235: {
                                                        block248: {
                                                            block252: {
                                                                block250: {
                                                                    block239: {
                                                                        block247: {
                                                                            block246: {
                                                                                block245: {
                                                                                    block244: {
                                                                                        block243: {
                                                                                            block242: {
                                                                                                block241: {
                                                                                                    block238: {
                                                                                                        block237: {
                                                                                                            v0 = var2_2 = NoSlow.ab ^ 14021141875448L;
                                                                                                            var4_3 = v0 ^ 96185361446117L;
                                                                                                            var6_4 = v0 ^ 80843563554073L;
                                                                                                            var8_5 = v0 ^ 103284897964639L;
                                                                                                            var10_6 = v0 ^ 78162258469820L;
                                                                                                            var12_7 = v0 ^ 28446431351360L;
                                                                                                            var14_8 = v0 ^ 43615870234694L;
                                                                                                            var16_9 = v0 ^ 32453529550092L;
                                                                                                            var18_10 = v0 ^ 100418113596463L;
                                                                                                            var20_11 = ZkmStringPool.a("r", (long)-6329385061318146087L, (long)var2_2);
                                                                                                            v1 = new Object[1];
                                                                                                            v1[0] = var8_5;
                                                                                                            v2 = ClientComponent80.a(v1);
                                                                                                            {
                                                                                                                catch (MatchException v3) {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v3, (long)-6254671677954429712L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            if (!v2) break block235;
                                                                                                            v4 = this;
                                                                                                            break block237;
                                                                                                            catch (MatchException v5) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v5, (long)-6254671677954429712L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        
                                                                                                        v6 = new Object[1];
                                                                                                        v6[0] = var10_6;
                                                                                                        if (ZkmStringPool.a("\u00fd", (Object)v4, (Object)v6, (long)-6268299354878796362L, (long)var2_2) != GrimV3OldMode.GrimV3) break block235;
                                                                                                        v7 = this;
                                                                                                        break block238;
                                                                                                        catch (MatchException v8) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v8, (long)-6254671677954429712L, (long)var2_2);
                                                                                                        }
                                                                                                    
                                                                                                    }
                                                                                                    
                                                                                                    if (v7.Z) break block235;
                                                                                                
                                                                                                    var23_12 = var1_1.c;
                                                                                                    
                                                                                                    if (!(var23_12 instanceof ServerboundUseItemPacket)) break block239;
                                                                                                
                                                                                                    var21_14 = (ServerboundUseItemPacket)var23_12;
                                                                                                    v12 = var21_14;
                                                                                                    {
                                                                                                        catch (MatchException v13) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v13, (long)-6254671677954429712L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)v12, (long)-6133704422420789710L, (long)var2_2) != InteractionHand.MAIN_HAND) break block239;
                                                                                                    v14 = new Object[2];
                                                                                                    v14[1] = NoSlow.l.player.getMainHandItem();
                                                                                                    v14[0] = var16_9;
                                                                                                    v15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-6119914464815601762L, (long)var2_2);
                                                                                                    break block241;
                                                                                                    catch (MatchException v16) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v16, (long)-6254671677954429712L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                if (v15 == false) break block239;
                                                                                                break block242;
                                                                                                catch (MatchException v17) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v17, (long)-6254671677954429712L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6266194911031164980L, (long)var2_2);
                                                                                            cfr_temp_0 = NoSlow.l.player.xo - NoSlow.l.player.getX();
                                                                                            v18 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                            break block243;
                                                                                            catch (MatchException v19) {
                                                                                                throw ZkmStringPool.a("r", (Object)v19, (long)-6254671677954429712L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        if (v18 != false) break block235;
                                                                                        break block244;
                                                                                        catch (MatchException v20) {
                                                                                            throw ZkmStringPool.a("r", (Object)v20, (long)-6254671677954429712L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    cfr_temp_1 = NoSlow.l.player.yo - NoSlow.l.player.getY();
                                                                                    v21 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                    break block245;
                                                                                    catch (MatchException v22) {
                                                                                        throw ZkmStringPool.a("r", (Object)v22, (long)-6254671677954429712L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                if (v21 != false) break block235;
                                                                                break block246;
                                                                                catch (MatchException v23) {
                                                                                    throw ZkmStringPool.a("r", (Object)v23, (long)-6254671677954429712L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            cfr_temp_2 = NoSlow.l.player.zo - NoSlow.l.player.getZ();
                                                                            v24 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                            break block247;
                                                                            catch (MatchException v25) {
                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)-6254671677954429712L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        
                                                                        if (v24 == false) {
                                                                            this.V = true;
                                                                            this.T = 1;
                                                                            this.U = 37;
                                                                            this.W = true;
                                                                            this.X = false;
                                                                        }
                                                                        break block235;
                                                                        catch (MatchException v26) {
                                                                            throw ZkmStringPool.a("r", (Object)v26, (long)-6254671677954429712L, (long)var2_2);
                                                                        }
                                                                    
                                                                    }
                                                                    var23_12 = var1_1.c;
                                                                    
                                                                    if (!(var23_12 instanceof ServerboundMovePlayerPacket)) break block235;
                                                                
                                                                    var22_15 = (ServerboundMovePlayerPacket)var23_12;
                                                                    var23_12 = var22_15;
                                                                    v29 = var22_15 instanceof ServerboundMovePlayerPacket.PosRot;
                                                                    {
                                                                        catch (MatchException v30) {
                                                                            throw ZkmStringPool.a("r", (Object)v30, (long)-6254671677954429712L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    if (v29) break block248;
                                                                    
                                                                    v31 = new Object[1];
                                                                    v31[0] = var6_4;
                                                                    v32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)-6260243238504793803L, (long)var2_2);
                                                                    break block250;
                                                                    catch (MatchException v33) {
                                                                        throw ZkmStringPool.a("r", (Object)v33, (long)-6254671677954429712L, (long)var2_2);
                                                                    }
                                                                
                                                                }
                                                                if (v32 == false) break block248;
                                                                {
                                                                    catch (MatchException v35) {
                                                                        throw ZkmStringPool.a("r", (Object)v35, (long)-6254671677954429712L, (long)var2_2);
                                                                    }
                                                                }
                                                                v36 = ZkmStringPool.a("\u00fd", (Object)var22_15, (long)-6082573256122146072L, (long)var2_2);
                                                                
                                                                if (v36 == false) break block248;
                                                                v37 = ZkmStringPool.a("\u00fd", (Object)var22_15, (long)-6285216341747259226L, (long)var2_2);
                                                                break block252;
                                                                catch (MatchException v38) {
                                                                    throw ZkmStringPool.a("r", (Object)v38, (long)-6254671677954429712L, (long)var2_2);
                                                                }
                                                            
                                                            }
                                                            if (v37 != false) {
                                                                var23_12 = new ServerboundMovePlayerPacket.PosRot((double)ZkmStringPool.a("\u00fd", (Object)var22_15, (double)NoSlow.l.player.getX(), (long)-6084130134654220171L, (long)var2_2), (double)ZkmStringPool.a("\u00fd", (Object)var22_15, (double)NoSlow.l.player.getY(), (long)-6246453229356291085L, (long)var2_2), (double)ZkmStringPool.a("\u00fd", (Object)var22_15, (double)NoSlow.l.player.getZ(), (long)-6267154150557874690L, (long)var2_2), (float)ZkmStringPool.a("\u00fd", (Object)var22_15, (float)NoSlow.l.player.getYRot(), (long)-6081067197387966595L, (long)var2_2), (float)ZkmStringPool.a("\u00fd", (Object)var22_15, (float)NoSlow.l.player.getXRot(), (long)-6280879268018570277L, (long)var2_2), (boolean)ZkmStringPool.a("\u00fd", (Object)var22_15, (long)-6285216341747259226L, (long)var2_2), NoSlow.l.player.horizontalCollision);
                                                                var1_1.a(new Object[0]);
                                                                v40 = new Object[2];
                                                                v40[1] = var23_12;
                                                                v40[0] = var18_10;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)-6284423047981563596L, (long)var2_2);
                                                                this.Z = true;
                                                                try {
                                                                    NoSlow.l.player.connection.send(var23_12);
                                                                    return;
                                                                }
                                                                finally {
                                                                    this.Z = false;
                                                                }
                                                            }
                                                        }
                                                        v41 = new Object[2];
                                                        v41[1] = var23_12;
                                                        v41[0] = var18_10;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-6284423047981563596L, (long)var2_2);
                                                    }
                                                    
                                                    
                                                    if (var1_1.c instanceof ServerboundUseItemPacket) {
                                                    }
                                                    ** GOTO lbl292
                                                
                                                    v43 = new Object[1];
                                                    v43[0] = var8_5;
                                                    v44 = ClientComponent80.a(v43);
                                                    ** GOTO lbl206
                                                
                                                    var23_13 = v55.getInventory().getSelectedSlot();
                                                    
                                                    if (((ClientPlayerInteractionManagerAccessor)NoSlow.l.gameMode).getCarriedIndex() != var23_13) break block253;
                                                    ** GOTO lbl256
                                                
                                                }
                                                v58 = false;
                                            }
                                            var24_17 = v58;
                                            
                                            if (!var24_17) break block255;
                                            if (ZkmStringPool.a("\u00fd", (Object)((ServerboundUseItemPacket)var1_1.c), (long)-6133704422420789710L, (long)var2_2) != InteractionHand.MAIN_HAND) break block256;
                                            ** GOTO lbl271
                                        
                                        }
                                        v61 = NoSlow.l.player.getOffhandItem().getItem();
                                    }
                                    
                                    v63 = new Object[2];
                                    v63[1] = v61;
                                    v63[0] = var4_3;
                                    if (ItemHelper7.a(v63)) {
                                        NoSlow.l.player.connection.send((Packet)new ServerboundSetCarriedItemPacket(var23_13));
                                    }
                                
                                }
                                
                                return;
lbl292:
                                // 4 sources

                                v65 = var1_1.c;
                                ** GOTO lbl297
                            
                                
                                if (!v67) ** GOTO lbl368
                                v69 = NoSlow.l.gui.screen() instanceof AbstractContainerScreen;
                                ** GOTO lbl308
                            
                                if (v74) ** GOTO lbl368
                                
                                
                                if (this.H.a() == NCPStrictMode2.NCPStrict) {
                                }
                                ** GOTO lbl368
                            
                                v77 = this;
                            
                                
                                
                                if (!v77.I.a().booleanValue()) break block258;
                            
                                v80 = ZkmStringPool.a("\u00fd", (Object)((ServerboundContainerClickPacket)var1_1.c), (long)-6259493529856555937L, (long)var2_2);
                                v81 = ContainerInput.PICKUP;
                                ** GOTO lbl348
                            
                                if (v84 != v85) {
                                    return;
                                }
                            }
                            
                            v87 = new Object[1];
                            v87[0] = var12_7;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v87, (long)-6100808456919666015L, (long)var2_2);
                            return;
lbl368:
                            // 4 sources

                            v88 = var1_1.c;
                        
                            var23_12 = v88;
                            
                            if (!(var23_12 instanceof ServerboundMovePlayerPacket)) break block259;
                        
                            var21_14 = (ServerboundMovePlayerPacket)var23_12;
                            
                            
                            v91 = new Object[1];
                            v91[0] = var10_6;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v91, (long)-6268299354878796362L, (long)var2_2) != GrimV3OldMode.Blink) break block259;
                        
                            v93 = ZkmStringPool.a("\u00fd", (Object)PacketFly.x, (Object)new Object[0], (long)-6280018408989425339L, (long)var2_2);
                            ** GOTO lbl393
                        
                            
                            if (v103) {
                                return;
                            }
                        
                            
                            
                            if (!this.A.a().booleanValue()) break block260;
                        
                            v107 = ZkmStringPool.a("\u00fd", (Object)((ServerboundMovePlayerPacket)var1_1.c), (long)-6285216341747259226L, (long)var2_2);
                            ** GOTO lbl447
                        
                            
                            
                            if (!v111) break block260;
                        
                            this.S = false;
                            return;
                        
                        }
                        
                        
                        if (NoSlow.l.player.isUsingItem()) {
                        }
                        ** GOTO lbl502
                    
                        if (NoSlow.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) ** GOTO lbl497
                        ** GOTO lbl485
                    
                        if (v123 == false) return;
                        
                        this.R = false;
                    
                    }
                    var1_1.a(new Object[0]);
                    this.Q.add(var21_14);
                    return;
                }
                var23_12 = var1_1.c;
                
                v126 = var23_12 instanceof ServerboundPlayerCommandPacket;
            
                if (v126 == false) return;
                var22_15 = (ServerboundPlayerCommandPacket)var23_12;
                
                v128 = new Object[1];
                v128[0] = var10_6;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v128, (long)-6268299354878796362L, (long)var2_2) != GrimV3OldMode.Blink) return;
                v129 = ZkmStringPool.a("\u00fd", (Object)PacketFly.x, (Object)new Object[0], (long)-6280018408989425339L, (long)var2_2);
                ** GOTO lbl541
            
                
                
                if (v133 != false) return;
            
                v136 = this.A.a();
            
                
                
                if (!v136) break block262;
            
                v139 = this.Q.isEmpty();
                ** GOTO lbl575
            
            }
            
            
            if (NoSlow.l.player.isUsingItem()) {
            }
            ** GOTO lbl622
        
            if (NoSlow.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) ** GOTO lbl617
            ** GOTO lbl605
        
            
            if (!v151) {
                return;
            }
        
        }
        var1_1.a(new Object[0]);
        this.Q.add(var22_15);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block18: {
            LocalPlayer localPlayer;
            int n;
            long l;
            block16: {
                block17: {
                    CallSite callSite;
                    block14: {
                        block15: {
                            l = (Long)objectArray[0];
                            l = ab ^ l;
                            callSite = ZkmStringPool.a("r", (long)-2389558246686871258L, (long)l);
                            
                            n = ((ClientPlayerEntityAccessor)NoSlow.l.player).getLastSprinting();
                            if (callSite == null) break block14;
                        
                            {
                                if (n == 0) break block15;
                            }
                            NoSlow.l.player.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)NoSlow.l.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                            ((ClientPlayerEntityAccessor)NoSlow.l.player).setLastSprinting(false);
                        }
                        n = NoSlow.l.player.isUsingItem();
                    }
                    
                    if (l < 0L || callSite == null) break block16;
                
                    {
                        if (n == 0) break block17;
                    }
                    NoSlow.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
                    NoSlow.l.player.releaseUsingItem();
                }
                
                double d = NoSlow.l.player.getDeltaMovement().length() - 0.0;
                n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            
            }
            
            if (n <= 0) break block18;
            localPlayer = NoSlow.l.player;
        
            localPlayer.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(NoSlow.l.player.getX(), NoSlow.l.player.getY(), NoSlow.l.player.getZ(), NoSlow.l.player.onGround(), NoSlow.l.player.horizontalCollision));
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
    public void a(ModuleState16 var1_1) {
        block83: {
            block84: {
                block81: {
                    block82: {
                        block79: {
                            block80: {
                                block78: {
                                    block85: {
                                        block77: {
                                            block76: {
                                                block75: {
                                                    v0 = var2_2 = NoSlow.ab ^ 52218193748561L;
                                                    var4_3 = v0 ^ 110689400867605L;
                                                    var6_4 = v0 ^ 4494410537199L;
                                                    var8_5 = ZkmStringPool.a("r", (long)4647893414392246128L, (long)var2_2);
                                                    
                                                    v1 = new Object[1];
                                                    v1[0] = var4_3;
                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)4732057596053058847L, (long)var2_2) == GrimV3OldMode.Off) return;
                                                
                                                    {
                                                        if (NoSlow.l.player.getUsedItemHand() == InteractionHand.OFF_HAND) break block75;
                                                        v7 = this.z.a();
                                                        if (var8_5 == null) break block76;
                                                    }
                                                    if (v7 != false) return;
                                                }
                                                v8 = this;
                                                if (var8_5 == null) break block85;
                                                v7 = v8.A.a();
                                            }
                                            
                                            if (!v7) break block77;
                                        
                                            {
                                                v14 = new Object[1];
                                                v14[0] = var4_3;
                                                v15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)4732057596053058847L, (long)var2_2);
                                                v16 = GrimV3OldMode.Blink;
                                                ** if (var8_5 == null) goto lbl-1000
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                if (v15 == v16 && !this.S) {
                                                    return;
                                                } else {
                                                    ** GOTO lbl61
                                                }
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                break block78;
                                            }
                                        }
                                        v8 = this;
                                    }
                                    v17 = new Object[1];
                                    v17[0] = var4_3;
                                    v15 = ZkmStringPool.a("\u00fd", (Object)v8, (Object)v17, (long)4732057596053058847L, (long)var2_2);
                                    v16 = GrimV3OldMode.Blink;
                                }
                                
                                if (var8_5 == null) break block79;
                            
                                {
                                    if (v15 != v16) break block80;
                                    if (ZkmStringPool.a("\u00fd", (Object)PacketFly.x, (Object)new Object[0], (long)4643711746451204588L, (long)var2_2) != false) return;
                                }
                                v23 = new Object[1];
                                v23[0] = var6_4;
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)4856284385217403141L, (long)var2_2) != false) {
                                    return;
                                }
                            }
                            v24 = new Object[1];
                            v24[0] = var4_3;
                            v15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)4732057596053058847L, (long)var2_2);
                            v16 = GrimV3OldMode.GrimV2Old;
                        }
                        
                        if (var8_5 == null) break block81;
                    
                        {
                            if (v15 != v16 || NoSlow.l.player.getUseItem().getItem() != Items.BOW) break block82;
                            return;
                        }
                    }
                    v28 = new Object[1];
                    v28[0] = var4_3;
                    v15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)4732057596053058847L, (long)var2_2);
                    v16 = GrimV3OldMode.GrimV3Old;
                }
                
                if (var8_5 == null) break block83;
            
                {
                    if (v15 != v16) break block84;
                    ** if (NoSlow.l.player.tickCount % 2 == 0) goto lbl143
                }
lbl-1000:
                // 1 sources

                {
                    
                    if (NoSlow.l.player.getTicksUsingItem() > 1) {
                        return;
                    }
                
                }
            }
            
            v34 = new Object[1];
            v34[0] = var4_3;
            v15 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v34, (long)4732057596053058847L, (long)var2_2);
            v16 = GrimV3OldMode.GrimV3;
        
        }
        if (v15 == v16) {
            
            if (!this.V) {
                return;
            }
        
        }
        var1_1.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void b(PlayerHelper3 var1_1) {
        block38: {
            block37: {
                block35: {
                    block36: {
                        block33: {
                            block34: {
                                block31: {
                                    block32: {
                                        v0 = var2_2 = NoSlow.ab ^ 64923961693356L;
                                        var4_3 = v0 ^ 116699213184011L;
                                        var6_4 = v0 ^ 124083033636328L;
                                        var8_5 = v0 ^ 119179050040704L;
                                        var10_6 = v0 ^ 63186666296214L;
                                        var12_7 = v0 ^ 1635519681565L;
                                        var14_8 = ZkmStringPool.a("r", (long)8538180712723192205L, (long)var2_2);
                                        
                                        v1 = new Object[1];
                                        v1[0] = var4_3;
                                        v2 /* !! */  = ClientComponent80.a(v1);
                                        if (var14_8 == null) break block31;
                                    
                                        {
                                            if (v2 /* !! */ ) break block32;
                                        }
                                        v5 = new Object[1];
                                        v5[0] = var12_7;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)8441855497435574708L, (long)var2_2);
                                        return;
                                    }
                                    v6 = new Object[1];
                                    v6[0] = var10_6;
                                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)8522809643355221442L, (long)var2_2);
                                }
                                var15_9 = v2 /* !! */ ;
                                
                                v7 = this;
                                if (var14_8 == null) break block33;
                            
                                {
                                    v10 = new Object[1];
                                    v10[0] = var6_4;
                                    if (ZkmStringPool.a("\u00fd", (Object)v7, (Object)v10, (long)8599255419734541282L, (long)var2_2) == GrimV3OldMode.GrimV3) break block34;
                                }
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8601372954777002392L, (long)var2_2);
                                this.Y = var15_9;
                                return;
                            }
                            v7 = this;
                        }
                        
                        v11 /* !! */  = v7.Y;
                        if (var14_8 == null) break block35;
                    
                        {
                            if (!v11 /* !! */ ) break block36;
                            ** if (var15_9) goto lbl71
                        }
lbl-1000:
                        // 1 sources

                        {
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8601372954777002392L, (long)var2_2);
                        }
                    }
                    this.Y = var15_9;
                    v11 /* !! */  = var15_9;
                }
                
                if (var14_8 == null) break block37;
            
                {
                    if (v11 /* !! */ ) break block38;
                    v19 = this;
                }
                v20 = new Object[1];
                v20[0] = var8_5;
                v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v19, (Object)v20, (long)8419773771165447688L, (long)var2_2);
            }
            if (!v11 /* !! */ ) {
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8601372954777002392L, (long)var2_2);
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
    private boolean a(Object[] var1_1) {
        block42: {
            block41: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2 = NoSlow.ab ^ var2_2;
                                        var4_3 = v0 ^ 4338525278746L;
                                        var6_4 = v0 ^ 34415465419378L;
                                        var8_5 = v0 ^ 81775030893668L;
                                        var10_6 = ZkmStringPool.a("r", (long)1841907610628093567L, (long)var2_2);
                                        
                                        v1 = this;
                                        if (var10_6 == null) break block35;
                                    
                                        {
                                            v4 = new Object[1];
                                            v4[0] = var4_3;
                                            if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)1775757553427754000L, (long)var2_2) == GrimV3OldMode.GrimV3) break block36;
                                            return false;
                                        }
                                    }
                                    v1 = this;
                                }
                                
                                v5 = new Object[1];
                                v5[0] = var8_5;
                                v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v5, (long)1852502405494620720L, (long)var2_2);
                                v7 = var10_6;
                                if (var2_2 >= 0L) {
                                    if (v7 == null) break block37;
                                }
                                ** GOTO lbl51
                            
                                {
                                    if (v6 /* !! */  == false) break block38;
                                    return true;
                                }
                            }
                            v10 = new Object[1];
                            v10[0] = var6_4;
                            v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)1957791001386015226L, (long)var2_2);
                        }
                        
                        v7 = var10_6;
lbl51:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v7 == null) break block39;
                        }
                        ** GOTO lbl67
                    
                        {
                            if (v6 /* !! */  != false) break block40;
                            return false;
                        }
                    }
                    v6 /* !! */  = (CallSite)this.T;
                }
                
                v7 = var10_6;
lbl67:
                // 2 sources

                if (v7 == null) return (boolean)v6 /* !! */ ;
            
                {
                    if (v6 /* !! */  > 0) break block41;
                    v6 /* !! */  = (CallSite)this.U;
                    if (var10_6 == null) return (boolean)v6 /* !! */ ;
                }
                if (v6 /* !! */  > 0) break block41;
                v18 = this.V;
                if (!v18) break block42;
            }
            v6 /* !! */  = (CallSite)true;
            return (boolean)v6 /* !! */ ;
        }
        v6 /* !! */  = (CallSite)false;
        return (boolean)v6 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block91: {
            block90: {
                block88: {
                    block89: {
                        block86: {
                            block85: {
                                block84: {
                                    block82: {
                                        block83: {
                                            block81: {
                                                block78: {
                                                    block79: {
                                                        block80: {
                                                            block77: {
                                                                block76: {
                                                                    block75: {
                                                                        block74: {
                                                                            var3_2 = (Long)var1_1[0];
                                                                            var2_3 = (ServerboundMovePlayerPacket)var1_1[1];
                                                                            v0 = var3_2 = NoSlow.ab ^ var3_2;
                                                                            var5_4 = v0 ^ 34844467387785L;
                                                                            var7_5 = v0 ^ 18831659248428L;
                                                                            var9_6 = v0 ^ 97362776474962L;
                                                                            var11_7 = ZkmStringPool.a("r", (long)2358153255140020041L, (long)var3_2);
                                                                            v1 = this;
                                                                            if (var11_7 == null) break block74;
                                                                            {
                                                                                catch (MatchException v2) {
                                                                                    throw ZkmStringPool.a("r", (Object)v2, (long)2423683208306418784L, (long)var3_2);
                                                                                }
                                                                                ** try [egrp 1[TRYBLOCK] [3 : 65->109)] { 
lbl17:
                                                                                // 1 sources

                                                                                v3 = new Object[1];
                                                                                v3[0] = var7_5;
                                                                                if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)v3, (long)2419225492522079526L, (long)var3_2) != GrimV3OldMode.GrimV3) {
                                                                                    return;
                                                                                }
                                                                            }
lbl23:
                                                                            // 1 sources

                                                                            catch (MatchException v4) {
                                                                                throw ZkmStringPool.a("r", (Object)v4, (long)2423683208306418784L, (long)var3_2);
                                                                            }
                                                                            v1 = this;
                                                                        }
                                                                        
                                                                        v5 = new Object[1];
                                                                        v5[0] = var5_4;
                                                                        v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v5, (long)2418278825044210085L, (long)var3_2);
                                                                        v7 = var11_7;
                                                                        if (var3_2 >= 0L) {
                                                                            if (v7 == null) break block75;
                                                                            if (v6 /* !! */  == false) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        ** GOTO lbl45
                                                                    
                                                                        v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2523719964347001464L, (long)var3_2);
                                                                    }
                                                                    
                                                                    v7 = var11_7;
lbl45:
                                                                    // 2 sources

                                                                    if (var3_2 > 0L) {
                                                                        if (v7 == null) break block76;
                                                                        if (v6 /* !! */  == false) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    ** GOTO lbl57
                                                                
                                                                    v6 /* !! */  = (CallSite)this.W;
                                                                }
                                                                v7 = var11_7;
lbl57:
                                                                // 2 sources

                                                                if (var3_2 > 0L) {
                                                                    if (v7 == null) break block77;
                                                                }
                                                                ** GOTO lbl74
                                                                {
                                                                    catch (MatchException v10) {
                                                                        throw ZkmStringPool.a("r", (Object)v10, (long)2423683208306418784L, (long)var3_2);
                                                                    }
                                                                    ** try [egrp 5[TRYBLOCK] [9 : 225->247)] { 
lbl64:
                                                                    // 1 sources

                                                                    if (v6 /* !! */  != false) {
                                                                        this.W = false;
                                                                        return;
                                                                    }
                                                                }
lbl68:
                                                                // 1 sources

                                                                catch (MatchException v11) {
                                                                    throw ZkmStringPool.a("r", (Object)v11, (long)2423683208306418784L, (long)var3_2);
                                                                }
                                                                v6 /* !! */  = (CallSite)this.T;
                                                            }
                                                            v7 = var11_7;
lbl74:
                                                            // 2 sources

                                                            if (var3_2 >= 0L) {
                                                                if (v7 == null) break block78;
                                                            }
                                                            ** GOTO lbl109
                                                            {
                                                                catch (MatchException v12) {
                                                                    throw ZkmStringPool.a("r", (Object)v12, (long)2423683208306418784L, (long)var3_2);
                                                                }
                                                                ** try [egrp 7[TRYBLOCK] [13 : 272->288)] { 
lbl81:
                                                                // 1 sources

                                                                if (v6 /* !! */  <= 0) break block79;
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                catch (MatchException v13) {
                                                                    throw ZkmStringPool.a("r", (Object)v13, (long)2423683208306418784L, (long)var3_2);
                                                                }
                                                                ** try [egrp 8[TRYBLOCK] [16 : 288->322)] { 
lbl86:
                                                                // 1 sources

                                                                v14 = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                                                                if (var3_2 <= 0L || var11_7 == null) break block80;
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                catch (MatchException v15) {
                                                                    throw ZkmStringPool.a("r", (Object)v15, (long)2423683208306418784L, (long)var3_2);
                                                                }
                                                                ** try [egrp 9[TRYBLOCK] [19 : 322->351)] { 
lbl92:
                                                                // 1 sources

                                                                if (v14 == false) return;
                                                                v14 = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2505801243550949110L, (long)var3_2);
                                                            }
lbl95:
                                                            // 1 sources

                                                            catch (MatchException v16) {
                                                                throw ZkmStringPool.a("r", (Object)v16, (long)2423683208306418784L, (long)var3_2);
                                                            }
                                                        }
                                                        
                                                        if (v14 == false) return;
                                                        --this.T;
                                                        return;
                                                    
                                                    }
                                                    v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2505801243550949110L, (long)var3_2);
                                                }
                                                
                                                v7 = var11_7;
lbl109:
                                                // 2 sources

                                                if (var3_2 >= 0L) {
                                                    if (v7 == null) break block81;
                                                    if (v6 /* !! */  == false) {
                                                        return;
                                                    }
                                                }
                                                ** GOTO lbl121
                                            
                                                v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                                            }
                                            v7 = var11_7;
lbl121:
                                            // 2 sources

                                            if (v7 == null) break block82;
                                            {
                                                catch (MatchException v19) {
                                                    throw ZkmStringPool.a("r", (Object)v19, (long)2423683208306418784L, (long)var3_2);
                                                }
                                                ** try [egrp 13[TRYBLOCK] [25 : 441->457)] { 
lbl126:
                                                // 1 sources

                                                if (v6 /* !! */  != false) break block83;
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                catch (MatchException v20) {
                                                    throw ZkmStringPool.a("r", (Object)v20, (long)2423683208306418784L, (long)var3_2);
                                                }
                                                ** try [egrp 14[TRYBLOCK] [28 : 457->485)] { 
lbl131:
                                                // 1 sources

                                                v6 /* !! */  = (CallSite)this.X;
                                                if (var11_7 == null) break block82;
                                                if (v6 /* !! */  == false) {
                                                    return;
                                                }
                                            }
lbl136:
                                            // 1 sources

                                            catch (MatchException v21) {
                                                throw ZkmStringPool.a("r", (Object)v21, (long)2423683208306418784L, (long)var3_2);
                                            }
                                        }
                                        v6 /* !! */  = (CallSite)this.U;
                                    }
                                    if (v6 /* !! */  <= 0) {
                                        return;
                                    }
                                    v22 = NoSlow.l.player;
                                    v23 = var11_7;
                                    if (var3_2 >= 0L) {
                                        if (v23 == null) break block84;
                                    }
                                    ** GOTO lbl161
                                    {
                                        catch (MatchException v24) {
                                            throw ZkmStringPool.a("r", (Object)v24, (long)2423683208306418784L, (long)var3_2);
                                        }
                                        ** try [egrp 16[TRYBLOCK] [32 : 521->546)] { 
lbl153:
                                        // 1 sources

                                        if (v22 == null) return;
                                        v22 = NoSlow.l.player;
                                    }
lbl156:
                                    // 1 sources

                                    catch (MatchException v25) {
                                        throw ZkmStringPool.a("r", (Object)v25, (long)2423683208306418784L, (long)var3_2);
                                    }
                                }
                                v23 = var11_7;
lbl161:
                                // 2 sources

                                if (v23 == null) break block85;
                                {
                                    catch (MatchException v26) {
                                        throw ZkmStringPool.a("r", (Object)v26, (long)2423683208306418784L, (long)var3_2);
                                    }
                                    ** try [egrp 18[TRYBLOCK] [36 : 561->581)] { 
lbl166:
                                    // 1 sources

                                    if (v22.connection == null) {
                                        return;
                                    }
                                }
lbl169:
                                // 1 sources

                                catch (MatchException v27) {
                                    throw ZkmStringPool.a("r", (Object)v27, (long)2423683208306418784L, (long)var3_2);
                                }
                                v22 = NoSlow.l.player;
                            }
                            var12_8 = v22.getInventory().getSelectedSlot();
                            
                            v28 = var12_8;
                            if (var3_2 <= 0L || var11_7 == null) break block86;
                            if (v28 < 0) return;
                        
                            v28 = var12_8;
                        }
                        
                        if (v28 > 0) {
                            return;
                        }
                    
                        this.Z = true;
                        try {
                            NoSlow.l.player.connection.send((Packet)new ServerboundSetCarriedItemPacket(var12_8));
                        }
                        finally {
                            this.Z = false;
                        }
                        
                        v31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)2330115001703342134L, (long)var3_2);
                        v32 = var11_7;
                        if (var3_2 >= 0L) {
                            if (v32 == null) break block88;
                        }
                        ** GOTO lbl217
                    
                        {
                            if (v31 /* !! */  == false) break block89;
                        }
                        this.X = true;
                    }
                    --this.U;
                    v31 /* !! */  = (CallSite)this.U;
                }
                
                v32 = var11_7;
lbl217:
                // 2 sources

                if (v32 == null) break block90;
            
                {
                    if (v31 /* !! */  > 0) return;
                    v38 = this;
                    if (var11_7 == null) break block91;
                }
                v39 = new Object[1];
                v39[0] = var9_6;
                v31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v38, (Object)v39, (long)2342852354833808134L, (long)var3_2);
            }
            if (v31 /* !! */  != false) return;
            v38 = this;
        }
        v38.V = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        long l;
        long l2;
        block15: {
            boolean bl;
            LocalPlayer localPlayer;
            CallSite callSite;
            block13: {
                block14: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = ab ^ l2) ^ 0x1E5D4D501471L;
                    callSite = ZkmStringPool.a("r", (long)95844477402246820L, (long)l2);
                    
                    localPlayer = NoSlow.l.player;
                    if (callSite == null) break block13;
                
                    {
                        if (localPlayer != null) break block14;
                        return false;
                    }
                }
                localPlayer = NoSlow.l.player;
            }
            
            bl = localPlayer.isUsingItem();
            if (callSite == null) return bl;
        
            {
                if (!bl) return false;
                if (NoSlow.l.player.getUsedItemHand() == InteractionHand.MAIN_HAND) break block15;
            }
            return false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = NoSlow.l.player.getUseItem();
        objectArray2[0] = l;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)174710067309678307L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        Object object;
        long l;
        long l2;
        block18: {
            Options options;
            CallSite callSite;
            block17: {
                Minecraft minecraft;
                block15: {
                    block16: {
                        l2 = (Long)objectArray[0];
                        l = (l2 = ab ^ l2) ^ 0x4B4E0F6DBA67L;
                        callSite = ZkmStringPool.a("r", (long)-5817851270009732942L, (long)l2);
                        
                        minecraft = NoSlow.l;
                        if (callSite == null) break block15;
                    
                        {
                            if (minecraft.player != null) break block16;
                            return false;
                        }
                    }
                    minecraft = NoSlow.l;
                }
                
                options = minecraft.options;
                if (l2 <= 0L || callSite == null) break block17;
            
                {
                    if (options == null) return false;
                }
                options = NoSlow.l.options;
            }
            
            object = options.keyUse.isDown();
            if (callSite == null) return object;
        
            {
                if (object) break block18;
                return false;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = NoSlow.l.player.getMainHandItem();
        objectArray2[0] = l;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6018246223212830475L, (long)l2);
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        ItemUseAnimation itemUseAnimation;
        ItemUseAnimation itemUseAnimation2;
        long l;
        block17: {
            ItemStack itemStack;
            CallSite callSite;
            block15: {
                ItemStack itemStack2;
                block16: {
                    block14: {
                        l = (Long)objectArray[0];
                        itemStack2 = (ItemStack)objectArray[1];
                        l = ab ^ l;
                        callSite = ZkmStringPool.a("r", (long)-1037357109510300054L, (long)l);
                        
                        itemStack = itemStack2;
                        if (callSite == null) break block14;
                        if (itemStack == null) return false;
                    
                        itemStack = itemStack2;
                    }
                    
                    if (callSite == null) break block15;
                
                    {
                        if (!itemStack.isEmpty()) break block16;
                        return false;
                    }
                }
                itemStack = itemStack2;
            }
            ItemUseAnimation itemUseAnimation3 = itemStack.getUseAnimation();
            
            itemUseAnimation2 = itemUseAnimation3;
            itemUseAnimation = ItemUseAnimation.EAT;
            if (l < 0L || callSite == null) break block17;
        
            {
                if (itemUseAnimation2 == itemUseAnimation) return true;
            }
            itemUseAnimation2 = itemUseAnimation3;
            itemUseAnimation = ItemUseAnimation.DRINK;
        }
        
        if (itemUseAnimation2 != itemUseAnimation) return false;
        return true;
    
    }

    private void e(Object[] objectArray) {
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = ab ^ l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5187086016832639290L, (long)l);
        this.Y = false;
        this.Z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        CallSite callSite;
        NoSlow noSlow;
        long l = (Long)objectArray[0];
        long l2 = l = ab ^ l;
        long l3 = l2 ^ 0x6F08932A8B26L;
        long l4 = l2 ^ 0x5067E5EBEDDFL;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        CallSite callSite2 = ZkmStringPool.a("r", (long)4706458652125048480L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (!ClientComponent80.a(objectArray2)) {
            return;
        }
    
        
        noSlow = this;
    
        {
            if (noSlow.H.a() == NCPStrictMode2.Off) return;
        }
        
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (int)((short)n3);
        objectArray3[2] = NoSlow.l.gui.screen();
        objectArray3[1] = n2;
        objectArray3[0] = n;
        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4889794070633851654L, (long)l);
    
        {
            if (callSite == false) return;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)4729296795241834556L, (long)l) != false) {
            return;
        }
    
        for (KeyMapping keyMapping : new KeyMapping[]{NoSlow.l.options.keyUp, NoSlow.l.options.keyDown, NoSlow.l.options.keyLeft, NoSlow.l.options.keyRight, NoSlow.l.options.keyJump, NoSlow.l.options.keySprint}) {
            
            keyMapping.setDown(InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)InputConstants.getKey((String)keyMapping.saveString()).getValue()));
        
        }
        
        if (this.J.a() == false) return;
        NoSlow.l.options.keyShift.setDown(InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)InputConstants.getKey((String)NoSlow.l.options.keyShift.saveString()).getValue()));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(FloatState floatState) {
        NoSlow noSlow;
        long l;
        long l2;
        block43: {
            block44: {
                NoSlow noSlow2;
                long l3 = l2 = ab ^ 0x47E6C36EF383L;
                l = l3 ^ 0x74A350CAB4BDL;
                long l4 = l3 ^ 0x16C9ADE7DB24L;
                long l5 = l3 ^ 0x29A6DB26BDDDL;
                int n = (int)(l5 >>> 32);
                int n2 = (int)(l5 << 32 >>> 48);
                int n3 = (int)(l5 << 48 >>> 48);
                long l6 = l3 ^ 0x3A5A4759A9DEL;
                CallSite callSite = ZkmStringPool.a("r", (long)1248283197988896418L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (!ClientComponent80.a(objectArray)) {
                    return;
                }
            
                float f = (float)(System.currentTimeMillis() - this.P) / 5.0f;
                
                this.P = System.currentTimeMillis();
                noSlow = this;
                if (callSite == null) break block43;
            
                {
                    if (noSlow.H.a() == NCPStrictMode2.Off) break block44;
                    noSlow2 = this;
                }
                if (noSlow2.K.a().booleanValue()) {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = (int)((short)n3);
                    objectArray[2] = NoSlow.l.gui.screen();
                    objectArray[1] = n2;
                    objectArray[0] = n;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1431704936751332100L, (long)l2) != false) {
                        if (ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)1271052629681977406L, (long)l2) == false) {
                            CallSite callSite2;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l6;
                            
                            
                            if (ZkmStringPool.a("r", (Object)objectArray2, (long)1322386645977799005L, (long)l2) != false) break block44;
                        
                            callSite2 = ZkmStringPool.a("\u00fd", (Object)FreeLook.x, (Object)new Object[0], (long)1271052629681977406L, (long)l2);
                        
                            if (callSite2 == false) {
                                boolean bl;
                                float f2;
                                float f3;
                                block47: {
                                    block46: {
                                        block45: {
                                            f3 = 0.0f;
                                            f2 = 0.0f;
                                            
                                            if (!InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)263)) break block45;
                                        
                                            f3 -= f;
                                        }
                                        
                                        if (!InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)262)) break block46;
                                    
                                        f3 += f;
                                    }
                                    
                                    if (!InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)265)) break block47;
                                
                                    f2 -= f;
                                }
                                
                                bl = InputConstants.isKeyDown((Window)NoSlow.l.getWindow(), (int)264);
                            
                                if (bl) {
                                    f2 += f;
                                }
                                NoSlow.l.player.setYRot(NoSlow.l.player.getYRot() + f3);
                                NoSlow.l.player.setXRot(Mth.clamp((float)(NoSlow.l.player.getXRot() + f2), (float)-90.0f, (float)90.0f));
                            }
                        }
                    }
                }
            }
            noSlow = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)noSlow, (Object)objectArray, (long)1305622192810666848L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean e(Object[] objectArray) {
        LocalPlayer localPlayer;
        block5: {
            long l = (Long)objectArray[0];
            l = ab ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-229495447217794272L, (long)l);
            
            localPlayer = NoSlow.l.player;
            if (callSite == null) return ((EntityAccessor)localPlayer).callGetSharedFlag(0);
        
            if (localPlayer != null) break block5;
            return false;
        }
        localPlayer = NoSlow.l.player;
        return ((EntityAccessor)localPlayer).callGetSharedFlag(0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] var1_1) {
        block58: {
            block57: {
                block56: {
                    block55: {
                        block54: {
                            block53: {
                                block51: {
                                    block52: {
                                        var4_2 = (Integer)var1_1[0];
                                        var3_3 = (Integer)var1_1[1];
                                        var2_4 = (Screen)var1_1[2];
                                        var5_5 = (Integer)var1_1[3];
                                        var6_6 = ((long)var4_2 << 32 | (long)var3_3 << 48 >>> 32 | (long)var5_5 << 48 >>> 48) ^ NoSlow.ab;
                                        var8_7 = var6_6 ^ 99913319398961L;
                                        var10_8 = ZkmStringPool.a("r", (long)5201919462862104512L, (long)var6_6);
                                        
                                        v0 = var2_4;
                                        if (var10_8 == null) break block51;
                                    
                                        {
                                            if (v0 != null) break block52;
                                            return false;
                                        }
                                    }
                                    v0 = var2_4;
                                }
                                
                                v3 = v0 instanceof ChatScreen;
                                v4 = var10_8;
                                if (var5_5 < 0) {
                                    if (v4 == null) break block53;
                                }
                                ** GOTO lbl41
                            
                                {
                                    if (v3 != false) return false;
                                }
                                v3 = var2_4 instanceof BookEditScreen;
                            }
                            
                            v4 = var10_8;
lbl41:
                            // 2 sources

                            if (var3_3 >= 0) {
                                if (v4 == null) break block54;
                            }
                            ** GOTO lbl55
                        
                            {
                                if (v3 != false) return false;
                            }
                            v3 = var2_4 instanceof SignEditScreen;
                        }
                        
                        v4 = var10_8;
lbl55:
                        // 2 sources

                        if (var5_5 < 0) {
                            if (v4 == null) break block55;
                        }
                        ** GOTO lbl69
                    
                        {
                            if (v3 != false) return false;
                        }
                        v3 = var2_4 instanceof CommandBlockEditScreen;
                    }
                    
                    v4 = var10_8;
lbl69:
                    // 2 sources

                    if (var5_5 < 0) {
                        if (v4 == null) break block56;
                    }
                    ** GOTO lbl83
                
                    {
                        if (v3 != false) return false;
                    }
                    v3 = var2_4 instanceof AnvilScreen;
                }
                
                v4 = var10_8;
lbl83:
                // 2 sources

                if (var4_2 > 0) {
                    if (v4 == null) break block57;
                }
                ** GOTO lbl97
            
                {
                    if (v3 != false) return false;
                }
                v3 = var2_4 instanceof ClickGuiScreen;
            }
            
            v4 = var10_8;
lbl97:
            // 2 sources

            if (v4 == null) return v3;
        
            {
                if (v3 == false) return true;
                v19 = this.L.a();
                if (var3_3 <= 0 || var10_8 == null) break block58;
            }
            if (v19 != false) return false;
            v19 = Gui.x.aQ.a();
        }
        
        if (v19 != false) return false;
    
        {
            v22 = new Object[1];
            v22[0] = var8_7;
            if (ClickGuiScreen.j.a(v22) != null) return false;
        }
        return true;
    }

    static {
        ab = 14716403967167L;
        db = new HashMap(13);
        x = new NoSlow();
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

