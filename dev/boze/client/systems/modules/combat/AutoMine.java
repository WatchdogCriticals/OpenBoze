/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundRespawnPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.ShulkerBoxBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BomberMode;
import dev.boze.client.enums.BomberSurroundPPMode;
import dev.boze.client.enums.DelayPostMode;
import dev.boze.client.enums.ForceMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.StrictStrongMode;
import dev.boze.client.enums.StrongStrictMode;
import dev.boze.client.enums.WhitelistBlacklistMode4;
import dev.boze.client.gui.components.BindComponent1;
import dev.boze.client.gui.components.BlockComponent1;
import dev.boze.client.gui.components.BlockComponent2;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent123;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent41;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ColorComponent1;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.PlayerComponent1;
import dev.boze.client.gui.components.ShulkerComponent1;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.ClientHelper19;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.DataRecord23;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState31;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiPredicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoMine
extends Module
implements ClientAccessor9 {
    public static AutoMine x;
    public static boolean y;
    public static BiPredicate z;
    public final ColorComponent1 A;
    public final PlayerComponent1 B;
    public final ClientComponent41 C;
    public final BlockComponent1 D;
    private final ValueSetting4 E;
    public final ModeOption F;
    public final ToggleOption G;
    private final ToggleOption H;
    private final KeybindSetting I;
    private final ToggleOption J;
    private final ToggleOption K;
    public final ModeOption L;
    public final ValueSetting2 M;
    private final ToggleOption N;
    public final ValueSetting2 O;
    public final BlockComponent2 P;
    private final BindComponent1 Q;
    private final ShulkerComponent1 R;
    public final OptionBaseSubclass5 S;
    public final ModeOption T;
    public BlockPos U;
    public boolean V;
    public int W;
    private boolean X;
    private final LongState16 Y;
    private long Z;
    private boolean aa;
    private boolean ab;
    public boolean ac;
    private BlockHelper5 ad;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    public static boolean c(Object[] objectArray) {
        boolean bl;
        block6: {
            block5: {
                BiPredicate biPredicate;
                CallSite callSite;
                BlockState blockState;
                long l;
                BlockPos blockPos;
                block4: {
                    blockPos = (BlockPos)objectArray[0];
                    l = (Long)objectArray[1];
                    blockState = (BlockState)objectArray[2];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)6029134179799435469L, (long)l);
                    
                    biPredicate = z;
                    if (callSite == null) break block4;
                    if (biPredicate == null) break block5;
                
                    biPredicate = z;
                }
                
                bl = biPredicate.test(blockPos, blockState);
                if (callSite == null) break block6;
                if (!bl) break block5;
            
                bl = true;
                break block6;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = bb ^ l2) ^ 0x47B21A5C2BCCL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3736350999986497725L, (long)l2);
            
            if (!y) return;
        
            {
                localPlayer = AutoMine.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = AutoMine.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = l ^ 0xD40BB2EDA00L;
                callSite = ZkmStringPool.a("r", (long)-5853294334911941214L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this.A, (Object)objectArray2, (long)-5820703501411231635L, (long)l);
            }
            
            if (callSite == null) return (boolean)object;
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
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = l ^ 0x1E5B2339250EL;
                callSite = ZkmStringPool.a("r", (long)1071826880902845881L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this.A, (Object)objectArray2, (long)1143509139825621620L, (long)l);
            }
            
            if (callSite == null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private AutoMine() {
        long l;
        long l2 = l = bb ^ 0x10FBBAB8152FL;
        long l3 = l2 ^ 0x6C52D1CC46C6L;
        long l4 = l2 ^ 0x1CA6DCC508F9L;
        long l5 = l2 ^ 0x6BBAFE81DC82L;
        long l6 = l2 ^ 0x62CB57AACEC0L;
        long l7 = l2 ^ 0x28D1E7FB3F1CL;
        long l8 = l2 ^ 0x5EE3FEF6D3E9L;
        long l9 = l2 ^ 0x75D12608D2E4L;
        int n = (int)(l9 >>> 32);
        int n2 = (int)(l9 << 32 >>> 48);
        int n3 = (int)(l9 << 48 >>> 48);
        super("AutoMine", "Automatically mines blocks using packets", HudGraphMode.Combat, l8);
        this.A = new ColorComponent1();
        this.B = new PlayerComponent1();
        this.C = new ClientComponent41();
        this.D = new BlockComponent1(l5, this);
        this.E = new ValueSetting4("ReMine", "Re-mine options");
        this.F = new ModeOption("Instant", StrictStrongMode.Off, "Instantly re-mine blocks\n - Off: Don't instant re-mine\n - Strict: Instant re-mine normally, awaiting server response\n - Strong: Instant re-mine without awaiting server response\n - Bypass: Strict for the first re-mine, then Strong after server confirms\nStrict will be more consistent, Strong will be faster\nStrong will ignore any delay/interval\nStrong may block you from eating on some servers\n", l3, (OptionBase)this.E);
        this.G = new ToggleOption("Swap", true, "Swap to tool for instant re-mines", l7, () -> {
            boolean bl;
            long l = bb ^ 0x5A8B486E6E16L;
            
            bl = this.F.a() != StrictStrongMode.Off;
        
            return bl;
        }, this.E);
        this.H = new ToggleOption("Auto", false, l4, "Automatically always re-mine blocks", (OptionBase)this.E);
        this.I = new KeybindSetting("Bind", ClientComponent113.a(new Object[0]), l6, "Re-mine keybind", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x36DBA942A087L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6759732544444925610L, (long)l);
                    
                    bl = this.H.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.E);
        this.J = new ToggleOption("IgnoreSelf", false, "Don't re-mine self-placed blocks", l7, () -> {
            boolean bl;
            long l = bb ^ 0x222F96644D4AL;
            long l2 = l ^ 0x23EF8F9A1A35L;
            CallSite callSite = ZkmStringPool.a("r", (long)5763921309676377243L, (long)l);
            
            bl = this.H.a();
            if (callSite == null) return bl;
        
            {
                if (bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!this.I.a(new Object[0]).a(objectArray)) return false;
            }
            return true;
        }, this.E);
        this.K = new ToggleOption("ExceptEChest", false, "Exception for ender chests\nAllows re-mining self-placed ender chests\nUseful for regearing on obsidian\n", l7, this.J::a, this.E);
        this.L = new ModeOption("Swap", SilentAltMode2.Silent, "Mode for swapping to pickaxe/tool\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.M = new ValueSetting2(n, (short)n2, "Delay", 0, (char)n3, 0, 20, 1, "Swap tick delay", this.L);
        this.N = new ToggleOption("OnlyPickaxe", false, "Only Packet Mine when holding a pickaxe", () -> {
            boolean bl;
            long l = bb ^ 0x2119FD375394L;
            
            bl = this.L.a() == SilentAltMode2.Off;
        
            return bl;
        });
        this.O = new ValueSetting2("Interval", 0, 0, 20, 1, "Min mining interval in ticks\nTurn this up if you're getting kicked\n(for re-mining too frequently)\n");
        this.P = new BlockComponent2();
        this.Q = new BindComponent1();
        this.R = new ShulkerComponent1();
        this.S = new OptionBaseSubclass5("Blocks", "Blocks to filter");
        this.T = new ModeOption("Filter", WhitelistBlacklistMode4.Off, "Block filter\nOnly mine blocks in the list or mine all blocks except the ones in the list\nUse '.set automine blocks add <block>' to add blocks to the list\nUse '.set automine blocks remove <block>' to remove blocks from the list\nUse '.set automine blocks list to list all blocks in the list");
        this.U = null;
        this.V = false;
        this.W = 0;
        this.X = false;
        this.Y = new LongState16();
        this.Z = 0L;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ad = null;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.A.o}}, (long)1602913810034715614L, (long)l);
    }

    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x26E5ADA5293L;
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = (int)((char)n);
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)972523299661454327L, (long)l);
    }

    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x23BF3DD72737L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)-5753305042045820967L, (long)l);
    }

    public int a(Object[] objectArray) {
        return this.D.t.size();
    }

    public boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x287CBAC421E0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray2, (long)-4003593603743720223L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        long l;
        Direction direction;
        long l2;
        BlockPos blockPos;
        block34: {
            int n4;
            boolean bl;
            boolean bl2;
            BlockComponent1 blockComponent1;
            long l3;
            long l4;
            long l5;
            block33: {
                blockPos = (BlockPos)objectArray[0];
                l2 = (Long)objectArray[1];
                direction = (Direction)objectArray[2];
                long l6 = l2 = bb ^ l2;
                long l7 = l6 ^ 0xE9C9B2F2B2DL;
                l = l6 ^ 0x158879F78CB4L;
                l5 = l6 ^ 0x592EAA340BBL;
                long l8 = l6 ^ 0x2B0CC76B518AL;
                long l9 = l6 ^ 0xD06A3443B65L;
                n3 = (int)(l9 >>> 32);
                n2 = (int)(l9 << 32 >>> 48);
                n = (int)(l9 << 48 >>> 48);
                l4 = l6 ^ 0x655CBB8E2113L;
                long l10 = l6 ^ 0x57A78ADCBF86L;
                l3 = l6 ^ 0x245387D487D0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4392807600639960977L, (long)l2);
                
                if (direction == null) return false;
            
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = blockPos;
                    objectArray2[0] = l8;
                    Object object = ZkmStringPool.a("r", (Object)objectArray2, (long)-4354575088286941879L, (long)l2);
                    if (callSite == null) return object;
                    if (!object) return false;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l10;
                objectArray3[0] = blockPos;
                Object object = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray3, (long)-4551392735951494589L, (long)l2);
                if (l2 > 0L) {
                    if (object != false) {
                        return false;
                    }
                    
                    blockComponent1 = this.D;
                    if (l2 <= 0L) break block33;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l7;
                    object = ZkmStringPool.a("\u00fd", (Object)blockComponent1, (Object)objectArray4, (long)-4414294868751329748L, (long)l2);
                
                }
                
                if (l2 < 0L) return (boolean)object;
                if (object == false) {
                    object = false;
                    return (boolean)object;
                }
            
                blockComponent1 = this.D;
            }
            
            bl2 = blockComponent1.c.a() == StrongStrictMode.Strict;
        
            boolean bl3 = bl2;
            
            bl = bl3;
        
            {
                if (!bl || !((SilentAltMode2)this.L.a()).swapBack) break block34;
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l3;
            objectArray5[1] = (SilentAltMode2)this.L.a();
            objectArray5[0] = blockPos;
            int n5 = ClientComponent123.a(objectArray5);
            
            n4 = n5;
        
            {
                if (n4 == -1) break block34;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l5;
            Object[] objectArray7 = new Object[5];
            objectArray7[4] = l4;
            objectArray7[3] = n5;
            objectArray7[2] = (SilentAltMode2)this.L.a();
            objectArray7[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-4540498803773655397L, (long)l2);
            objectArray7[0] = this;
            PacketComponent2.e(objectArray7);
            this.D.A = n5;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = new BlockHelper5(blockPos, direction, n3, BomberMode.Manual, n2, n);
        objectArray8[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray8, (long)-4550501356606332530L, (long)l2);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x6A59491794C7L;
        long l4 = l2 ^ 0x4C532D38FE28L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x226DF1B79B92L;
        long l6 = l2 ^ 0x16F204A07ACBL;
        CallSite callSite = ZkmStringPool.a("r", (long)451729505053367586L, (long)l);
        
        if (direction == null) return false;
    
        {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockPos;
            objectArray2[0] = l3;
            Object object = ZkmStringPool.a("r", (Object)objectArray2, (long)494323191416158212L, (long)l);
            if (callSite == null) return object;
            if (!object) return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l6;
        objectArray3[0] = blockPos;
        if (ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray3, (long)404045501972719374L, (long)l) != false) {
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = new BlockHelper5(blockPos, direction, n, BomberMode.Manual, n2, n3);
        objectArray4[0] = l5;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)objectArray4, (long)355243188644640182L, (long)l);
    }

    public int b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        return (int)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)2409139949983848022L, (long)l);
    }

    public boolean i(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        
        bl = this.D.c.a() == StrongStrictMode.Strict;
    
        return bl;
    }

    public int c(Object[] objectArray) {
        return this.D.A;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        long l;
        long l2;
        block78: {
            boolean bl;
            ServerboundUseItemOnPacket serverboundUseItemOnPacket;
            Object object;
            block77: {
                BlockPos blockPos;
                AutoMine autoMine;
                boolean bl2;
                block71: {
                    block76: {
                        block75: {
                            CallSite callSite;
                            long l3;
                            long l4;
                            block74: {
                                ServerboundPlayerActionPacket serverboundPlayerActionPacket;
                                block73: {
                                    long l5;
                                    block72: {
                                        ServerboundPlayerActionPacket serverboundPlayerActionPacket2;
                                        long l6 = l2 = bb ^ 0x393DFEC74038L;
                                        l = l6 ^ 0x7DA63F6789A0L;
                                        l4 = l6 ^ 0x2338CA60D00CL;
                                        l5 = l6 ^ 0x64BE3CDA162EL;
                                        l3 = l6 ^ 0x333E7E428B98L;
                                        object = moduleState11.c;
                                        CallSite callSite2 = ZkmStringPool.a("r", (long)4796215916351429097L, (long)l2);
                                        
                                        if (!(object instanceof ServerboundPlayerActionPacket)) break block71;
                                    
                                        serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)object;
                                        
                                        serverboundPlayerActionPacket2 = serverboundPlayerActionPacket;
                                    
                                        {
                                            if (ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket2, (long)4869529287168248873L, (long)l2) == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) break block72;
                                            if (ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)4869529287168248873L, (long)l2) == ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK) break block72;
                                        }
                                        if (ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)4869529287168248873L, (long)l2) != ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK) break block71;
                                    }
                                    object = ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)4660319771760532478L, (long)l2);
                                    
                                    if (object == null) {
                                        return;
                                    }
                                
                                    BlockState blockState = AutoMine.l.level.getBlockState((BlockPos)object);
                                    
                                    if (blockState.getBlock() != Blocks.BEDROCK) break block73;
                                
                                    {
                                        Object[] objectArray = new Object[3];
                                        objectArray[2] = blockState;
                                        objectArray[1] = l5;
                                        objectArray[0] = object;
                                        if (ZkmStringPool.a("r", (Object)objectArray, (long)4633476509531345131L, (long)l2) != false) break block73;
                                    }
                                    moduleState11.a(new Object[0]);
                                    return;
                                }
                                
                                if (ZkmStringPool.a("\u00fd", (Object)serverboundPlayerActionPacket, (long)4869529287168248873L, (long)l2) != ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) return;
                            
                                {
                                    boolean bl3 = this.ac;
                                    if (!bl3) break block74;
                                }
                                this.ac = false;
                                return;
                            }
                            
                            
                            if (object.equals((Object)this.U)) return;
                        
                            Object[] objectArray = new Object[2];
                            objectArray[1] = object;
                            objectArray[0] = l4;
                            callSite = ZkmStringPool.a("r", (Object)objectArray, (long)4762408392393211087L, (long)l2);
                        
                            
                            if (callSite == false) break block75;
                            this.U = object;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = object;
                            objectArray[0] = l3;
                            this.X = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4642532242697292159L, (long)l2);
                            break block76;
                        
                        }
                        this.U = null;
                        this.X = false;
                    }
                    this.V = false;
                    this.W = 0;
                    this.ab = false;
                    ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)4611749326062809262L, (long)l2);
                    this.Y.a(new Object[0]);
                    return;
                }
                object = moduleState11.c;
                
                bl2 = object instanceof ServerboundUseItemOnPacket;
            
                if (!bl2) return;
                serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)object;
                
                autoMine = this;
            
                {
                    if (autoMine.J.a() == false) return;
                }
                
                blockPos = this.U;
            
                {
                    if (blockPos == null) return;
                }
                object = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)4780284126068301457L, (long)l2).getBlockPos();
                boolean bl4 = AutoMine.l.level.getBlockState((BlockPos)object).isAir();
                
                if (bl4) break block77;
            
                object = object.relative(ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)4780284126068301457L, (long)l2).getDirection());
            }
            
            
            if (!this.U.equals(object)) return;
        
        
            {
                bl = this.K.a();
            }
            if (bl) {
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)4751991328584037917L, (long)l2);
                
                
                if (AutoMine.l.player.getItemInHand((InteractionHand)callSite).getItem() != Blocks.ENDER_CHEST.asItem()) break block78;
            
                Object[] objectArray = new Object[2];
                objectArray[1] = "Allowing re-mine at " + this.U.toShortString() + " (ender chest exception)";
                objectArray[0] = l;
                ZkmStringPool.a("r", (Object)objectArray, (long)4789163174287239424L, (long)l2);
                return;
            
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = "Ignoring re-mine at " + this.U.toShortString() + " as it's placed by yourself";
        objectArray[0] = l;
        ZkmStringPool.a("r", (Object)objectArray, (long)4789163174287239424L, (long)l2);
        this.ab = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        v0 = var2_2 = AutoMine.bb ^ 130689717461660L;
        var4_3 = v0 ^ 55281925991172L;
        var6_4 = v0 ^ 139139402078784L;
        var10_5 = var1_1.c;
        var8_6 = ZkmStringPool.a("r", (long)6929873345699363661L, (long)var2_2);
        
        if (var10_5 instanceof ClientboundBlockUpdatePacket) {
        }
        ** GOTO lbl66
    
        var9_7 = (ClientboundBlockUpdatePacket)var10_5;
        
        v2 = this.U;
    
        {
            if (v2 == null) return;
        }
        
        v5 = this.U.equals((Object)ZkmStringPool.a("\u00fd", (Object)var9_7, (long)6938648363941203704L, (long)var2_2));
    
        {
            if (v5 == false) return;
        }
        
        
        if (ZkmStringPool.a("\u00fd", (Object)var9_7, (long)7163485383844934644L, (long)var2_2).isAir() == false) return;
    
    
        {
            v11 = this.V;
        }
        
        if (!v11) {
            v12 = new Object[2];
            v12[1] = "Mine at " + this.U.toShortString() + " confirmed by server";
            v12[0] = var4_3;
            ZkmStringPool.a("r", (Object)v12, (long)6976860225595624356L, (long)var2_2);
            this.V = true;
        }
    
        ++this.W;
        
        v14 = new Object[2];
        v14[1] = "Air update at " + this.U.toShortString() + " (count=" + this.W + ")";
        v14[0] = var4_3;
        ZkmStringPool.a("r", (Object)v14, (long)6976860225595624356L, (long)var2_2);
        return;
lbl66:
        // 1 sources

        v15 = var1_1.c instanceof ClientboundRespawnPacket;
    
        
        if (v15 == false) return;
        v17 = new Object[2];
        v17[1] = "PlayerRespawn received, resetting state and arming respawn cooldown";
        v17[0] = var4_3;
        ZkmStringPool.a("r", (Object)v17, (long)6976860225595624356L, (long)var2_2);
        this.Z = System.currentTimeMillis();
        v18 = new Object[1];
        v18[0] = var6_4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)6977168981540440312L, (long)var2_2);
        return;
    
    }

    private boolean j(Object[] objectArray) {
        long l;
        block2: {
            block3: {
                long l2 = (Long)objectArray[0];
                l2 = bb ^ l2;
                CallSite callSite = ZkmStringPool.a("r", (long)-857498852076277889L, (long)l2);
                
                long l3 = System.currentTimeMillis() - this.Z - mb;
                l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                if (callSite == null) break block2;
                if (l >= 0) break block3;
            
                l = 1;
                break block2;
            }
            l = 0;
        }
        return (boolean)l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block18: {
            block17: {
                var1_1 = AutoMine.bb ^ 85066986620554L;
                var3_2 = var1_1 ^ 44857275895192L;
                var5_3 = ZkmStringPool.a("r", (long)305647280914030427L, (long)var1_1);
                
                v0 = new Object[1];
                v0[0] = var3_2;
                v1 = ClientComponent80.a(v0);
            
                {
                    if (!v1) break block17;
                    if (this.D.a.a() == NCPGrimMode4.Grim) ** GOTO lbl30
                }
            }
            
            if (!this.D.f.a().booleanValue()) break block18;
lbl30:
            // 2 sources

            v7 = this.D;
        
            for (ClientHelper19 var7_5 : v7.t) {
                ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[]{var7_5}, (long)370261817753236707L, (long)var1_1);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block12: {
            AutoMine autoMine;
            CallSite callSite;
            long l;
            long l2;
            block10: {
                block11: {
                    l2 = (Long)objectArray[0];
                    long l3 = l2;
                    long l4 = l3 ^ 0x55F6141B773FL;
                    l = l3 ^ 0x2BF12239D4E8L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)this.B, (Object)objectArray2, (long)-450478887528474851L, (long)l2);
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-402045650432614131L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-331553624405153568L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)-435928742697800429L, (long)l2);
                    ZkmStringPool.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-477192664979943899L, (long)l2);
                    this.D.t.clear();
                    this.D.y.clear();
                    ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)-382099981461547465L, (long)l2);
                    this.U = null;
                    this.V = false;
                    this.W = 0;
                    this.X = false;
                    callSite = callSite2;
                    
                    this.aa = false;
                    this.ab = false;
                    this.ac = false;
                    this.ad = null;
                    autoMine = this;
                    if (callSite == null) break block10;
                
                    {
                        if (autoMine.D.A == -1) break block11;
                    }
                    this.D.A = -1;
                }
                autoMine = this;
            }
            
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = autoMine;
            PacketComponent2.i(objectArray3);
            if (callSite != null) break block12;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-300196900348878755L, (long)l2) == false ? 1 : 0) != 0, (long)-357260760015832693L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        BomberMode bomberMode;
        BomberMode bomberMode2;
        long l;
        block17: {
            BlockHelper5 blockHelper5;
            ClientHelper19 clientHelper19;
            block16: {
                l = (Long)objectArray[0];
                BlockPos blockPos = (BlockPos)objectArray[1];
                l = bb ^ l;
                Iterator iterator = this.D.t.iterator();
                CallSite callSite = ZkmStringPool.a("r", (long)-3594543103794211461L, (long)l);
                while (true) {
                    if (!iterator.hasNext()) return false;
                    clientHelper19 = (ClientHelper19)iterator.next();
                    
                    blockHelper5 = clientHelper19.a;
                    if (l < 0L) break block16;
                
                    {
                        boolean bl = blockHelper5.a.equals((Object)blockPos);
                        if (!bl) continue;
                    }
                    break;
                }
                blockHelper5 = clientHelper19.a;
            }
            
            bomberMode2 = blockHelper5.d;
            bomberMode = BomberMode.Auto;
            if (l <= 0L) break block17;
        
            {
                if (bomberMode2 == bomberMode) return true;
            }
            bomberMode2 = clientHelper19.a.d;
            bomberMode = BomberMode.Bomber;
        }
        
        if (bomberMode2 != bomberMode) return false;
        return true;
    
    }

    @EventHandler(priority=-100)
    public void a(RenderHelper renderHelper) {
        long l = bb ^ 0x82961526591L;
        long l2 = l ^ 0x24400C0CE45DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = renderHelper;
        ZkmStringPool.a("\u00fd", (Object)this.A, (Object)objectArray, (long)7476544871891206939L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState31 var1_1) {
        block149: {
            block148: {
                block146: {
                    block145: {
                        block144: {
                            block143: {
                                block142: {
                                    block141: {
                                        block140: {
                                            block139: {
                                                v0 = var2_2 = AutoMine.bb ^ 28465014634814L;
                                                var4_3 = v0 ^ 695006922906L;
                                                var6_4 = v0 ^ 102771163738278L;
                                                var8_5 = v0 ^ 42292273877933L;
                                                var10_6 = v0 ^ 67491337253940L;
                                                var12_7 = v0 ^ 49996078151739L;
                                                var14_8 = v0 ^ 4289392175370L;
                                                v1 = v0 ^ 41699159901157L;
                                                var16_9 = (int)(v1 >>> 32);
                                                var17_10 = (int)(v1 << 32 >>> 48);
                                                var18_11 = (int)(v1 << 48 >>> 48);
                                                var19_12 = v0 ^ 85447557978515L;
                                                var21_13 = v0 ^ 83365500970591L;
                                                var23_14 = v0 ^ 139972950984454L;
                                                v2 = v0 ^ 39898802201865L;
                                                var25_15 = (int)(v2 >>> 48);
                                                var26_16 = v2 << 16 >>> 16;
                                                var28_17 = v0 ^ 13992786247504L;
                                                var30_18 = ZkmStringPool.a("r", (long)-321527812041137937L, (long)var2_2);
                                                
                                                if (var1_1.a(new Object[0]) == null) return;
                                            
                                                {
                                                    if (!ClientComponent129.b) break block139;
                                                }
                                                return;
                                            }
                                            v5 = new Object[1];
                                            v5[0] = var4_3;
                                            
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-556501003450788854L, (long)var2_2) != false) {
                                                return;
                                            }
                                        
                                            
                                            v7 = this.N.a();
                                        
                                            if (v7) {
                                                
                                                if (this.L.a() != SilentAltMode2.Off) break block140;
                                            
                                                {
                                                    if (AutoMine.l.player.getMainHandItem().is(ItemTags.PICKAXES)) break block140;
                                                    return;
                                                }
                                            }
                                        }
                                        var31_19 = var1_1.a(new Object[0]);
                                        var32_20 = var1_1.a(new Object[0]);
                                        
                                        v11 = new Object[2];
                                        v11[1] = "Detected click on " + var31_19.toShortString();
                                        v11[0] = var6_4;
                                        ZkmStringPool.a("r", (Object)v11, (long)-328579884113244154L, (long)var2_2);
                                        v12 = new Object[2];
                                        v12[1] = var23_14;
                                        v12[0] = var31_19;
                                        v13 = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v12, (long)-552222560968222013L, (long)var2_2);
                                    
                                        {
                                            if (v13 == false) break block141;
                                        }
                                        v16 = new Object[2];
                                        v16[1] = "Miner already contains " + var31_19.toShortString() + " ignoring click";
                                        v16[0] = var6_4;
                                        ZkmStringPool.a("r", (Object)v16, (long)-328579884113244154L, (long)var2_2);
                                        var1_1.a(new Object[0]);
                                        return;
                                    }
                                    v17 = new Object[2];
                                    v17[1] = var31_19;
                                    v17[0] = var14_8;
                                    
                                    
                                    if (ZkmStringPool.a("r", (Object)v17, (long)-355404020367686199L, (long)var2_2) == false) return;
                                
                                
                                    {
                                        v21 = this.D;
                                    }
                                    v22 = new Object[2];
                                    v22[1] = var23_14;
                                    v22[0] = var31_19;
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)v21, (Object)v22, (long)-552222560968222013L, (long)var2_2) != false) return;
                                    v23 = this.D;
                                
                                    
                                    v25 = v23.c.a() == StrongStrictMode.Strict;
                                
                                    var33_21 = v25;
                                    
                                    v27 = var33_21;
                                
                                    {
                                        if (v27) break block142;
                                    }
                                    var1_1.b(new Object[]{true});
                                }
                                
                                
                                if (var1_1.j) ** GOTO lbl153
                            
                            
                                {
                                    if (this.P.d.a() == false) return;
                                }
                                
                                
                                if (this.P.b.a(new Object[0]) <= 0) return;
                            
lbl153:
                                // 2 sources

                                v35 = this.P.b.a(new Object[0]);
                            
                                
                                
                                if (v35 != 0) ** GOTO lbl401
                            
                            
                                {
                                    if (this.D.y.isEmpty()) break block143;
                                }
                                v41 = new Object[2];
                                v41[1] = "Miner is awaiting break for completed tasks, ignoring " + var31_19.toShortString();
                                v41[0] = var6_4;
                                ZkmStringPool.a("r", (Object)v41, (long)-328579884113244154L, (long)var2_2);
                                return;
                            }
                            
                            v42 = new Object[1];
                            v42[0] = var8_5;
                            v43 = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v42, (long)-415053690435113300L, (long)var2_2);
                        
                            
                            if (v43 != false) {
                            }
                            ** GOTO lbl245
                        
                            {
                                v47 = new Object[2];
                                v47[1] = "Adding task at " + var31_19.toShortString() + " to miner";
                                v47[0] = var6_4;
                                ZkmStringPool.a("r", (Object)v47, (long)-328579884113244154L, (long)var2_2);
                                if (!var33_21) break block144;
                            }
                            
                            v48 = ((SilentAltMode2)this.L.a()).swapBack;
                        
                            if (v48) {
                                v50 = new Object[3];
                                v50[2] = var28_17;
                                v50[1] = (SilentAltMode2)this.L.a();
                                v50[0] = var31_19;
                                var34_22 = ClientComponent123.a(v50);
                                
                                
                                if (var34_22 == -1) break block144;
                            
                                v52 = new Object[1];
                                v52[0] = var12_7;
                                v53 = new Object[5];
                                v53[4] = var19_12;
                                v53[3] = var34_22;
                                v53[2] = (SilentAltMode2)this.L.a();
                                v53[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-541346132813083109L, (long)var2_2);
                                v53[0] = this;
                                PacketComponent2.e(v53);
                                this.D.A = var34_22;
                            
                            }
                        }
                        v55 = new Object[2];
                        v55[1] = new BlockHelper5(var31_19, var32_20, var16_9, BomberMode.Manual, var17_10, var18_11);
                        v55[0] = var10_6;
                        ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v55, (long)-551277768746018546L, (long)var2_2);
                        
                        return;
lbl245:
                        // 1 sources

                        v56 = new Object[2];
                        v56[1] = "Couldn't add task at " + var31_19.toShortString() + " to miner, as miner can't accept tasks right now";
                        v56[0] = var6_4;
                        ZkmStringPool.a("r", (Object)v56, (long)-328579884113244154L, (long)var2_2);
                        v57 = this.D;
                    
                        
                        
                        if (v57.a.a() != NCPGrimMode4.NCP) break block145;
                    
                        v60 = this.D;
                    
                        
                        if (!v60.f.a().booleanValue()) {
                            return;
                        }
                    
                    }
                    var34_23 = null;
                    
                    v63 = new Object[2];
                    v63[1] = var26_16;
                    v63[0] = (int)((char)var25_15);
                    v64 = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v63, (long)-367818601980728211L, (long)var2_2);
                
                    {
                        if (v64 == false) break block146;
                        v68 = this.D.t.isEmpty();
                    }
                    
                    if (v68) break block146;
                    v69 = this.D.t;
                
                    for (ClientHelper19 var36_28 : v69) {
                        block147: {
                            
                            
                            v71 = var34_23;
                        
                        
                            {
                                if (v71 == null) break block147;
                                v77 = var36_28;
                            }
                            if (!(v77.b > var34_23.b)) continue;
                        }
                        var34_23 = var36_28;
                    }
                }
                for (ClientHelper19 var36_28 : new ArrayList<E>(this.D.t)) {
                    
                    v78 = var36_28;
                
                    {
                        if (v78 == var34_23) continue;
                    }
                    
                    if (var33_21) continue;
                    ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[]{var36_28}, (long)-389777331918304425L, (long)var2_2);
                
                }
                
                this.D.t.clear();
                v82 = var34_23;
            
                
                if (v82 == null) break block148;
                v84 = this.D.t;
            
                v84.add(var34_23);
            }
            
            v86 = var33_21;
        
            {
                if (!v86) break block149;
                v90 = ((SilentAltMode2)this.L.a()).swapBack;
            }
            if (v90) {
                v91 = new Object[3];
                v91[2] = var28_17;
                v91[1] = (SilentAltMode2)this.L.a();
                v91[0] = var31_19;
                var35_26 = ClientComponent123.a(v91);
                
                
                if (var35_26 == -1) break block149;
            
                v93 = new Object[1];
                v93[0] = var12_7;
                v94 = new Object[5];
                v94[4] = var19_12;
                v94[3] = var35_26;
                v94[2] = (SilentAltMode2)this.L.a();
                v94[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v93, (long)-541346132813083109L, (long)var2_2);
                v94[0] = this;
                PacketComponent2.e(v94);
                this.D.A = var35_26;
            
            }
        }
        v96 = new Object[2];
        v96[1] = new BlockHelper5(var31_19, var32_20, var16_9, BomberMode.Manual, var17_10, var18_11);
        v96[0] = var10_6;
        ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v96, (long)-551277768746018546L, (long)var2_2);
        
        return;
lbl401:
        // 1 sources

        v97 = new Object[2];
        v97[1] = new BlockHelper5(var31_19, var32_20, var16_9, BomberMode.Manual, var17_10, var18_11);
        v97[0] = var21_13;
        ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v97, (long)-494416896541620101L, (long)var2_2);
        v98 = 0;
    
        var34_24 = v98;
        while (var34_24 < this.P.e.a(new Object[0])) {
            block151: {
                block150: {
                    var35_27 = var31_19.relative(var32_20.getOpposite(), var34_24 + 1);
                    
                    v100 = new Object[2];
                    v100[1] = var35_27;
                    v100[0] = var14_8;
                    if (ZkmStringPool.a("r", (Object)v100, (long)-355404020367686199L, (long)var2_2) != false) break block150;
                    break block151;
                
                }
                v102 = new Object[2];
                v102[1] = new BlockHelper5(var35_27, var32_20, var16_9, BomberMode.Manual, var17_10, var18_11);
                v102[0] = var21_13;
                ZkmStringPool.a("\u00fd", (Object)this.P, (Object)v102, (long)-494416896541620101L, (long)var2_2);
            }
            ++var34_24;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(ClientComponent8 var1_1) {
        block66: {
            block69: {
                block70: {
                    block72: {
                        block71: {
                            block67: {
                                block68: {
                                    v0 = var2_2 = AutoMine.bb ^ 57777089728351L;
                                    var4_3 = v0 ^ 103020003685678L;
                                    var6_4 = v0 ^ 34262898698520L;
                                    var8_5 = v0 ^ 50363060797179L;
                                    var10_6 = v0 ^ 123246356203207L;
                                    var12_7 = v0 ^ 100386950746L;
                                    var14_8 = v0 ^ 33135213715935L;
                                    var16_9 = v0 ^ 106485370204146L;
                                    var18_10 = v0 ^ 30035196982748L;
                                    var20_11 = v0 ^ 25469631914859L;
                                    var22_12 = v0 ^ 37203861342513L;
                                    var24_13 = ZkmStringPool.a("r", (long)-3609466569771706738L, (long)var2_2);
                                    
                                    if (var1_1.b != SequentialVanillaMode.Sequential) break block66;
                                
                                    {
                                        v4 = this;
                                        if (var24_13 == null) break block67;
                                        v5 = new Object[1];
                                        v5[0] = var8_5;
                                        if (ZkmStringPool.a("\u00fd", (Object)v4, (Object)v5, (long)-3591686506326531477L, (long)var2_2) == false) break block68;
                                    }
                                    this.ad = null;
                                    return;
                                }
                                v4 = this;
                            }
                            
                            if (var24_13 == null) break block69;
                        
                            {
                                if (v4.ad == null) break block70;
                                if (this.D.b.a().booleanValue() && this.D.d.a() == DelayPostMode.Off) ** GOTO lbl62
                            }
                            
                            
                            if (!AutoMine.l.player.isUsingItem()) {
                            }
                            ** GOTO lbl-1000
                        
lbl62:
                            // 2 sources

                            v12 = AutoMine.l.gui.screen() instanceof AbstractContainerScreen;
                        
                            
                            
                            if (!v12) break block71;
                        
                        
lbl-1000:
                            // 2 sources

                            {
                                ** if (this.D.d.a() != DelayPostMode.Post || !AutoMine.l.player.isUsingItem()) goto lbl90
                            }
lbl-1000:
                            // 1 sources

                            {
                                v19 = new Object[3];
                                v19[2] = var14_8;
                                v19[1] = this.ad.b;
                                v19[0] = this.ad.a;
                                ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v19, (long)-3522951368229790227L, (long)var2_2);
                            }
lbl90:
                            // 2 sources

                            this.ad = null;
                            return;
                        }
                        
                        if (!this.G.a().booleanValue()) break block72;
                    
                        v21 = new Object[3];
                        v21[2] = var22_12;
                        v21[1] = (SilentAltMode2)this.L.a();
                        v21[0] = this.ad.a;
                        var25_14 = ClientComponent123.a(v21);
                        
                        v22 = var25_14;
                    
                        {
                            if (v22 == -1) break block72;
                            ** if (var25_14 == AutoMine.l.player.getInventory().getSelectedSlot() && var25_14 == ((ClientPlayerInteractionManagerAccessor)AutoMine.l.gameMode).getCarriedIndex()) goto lbl137
                        }
lbl-1000:
                        // 1 sources

                        {
                            v29 = new Object[1];
                            v29[0] = var12_7;
                            v30 = new Object[5];
                            v30[4] = var16_9;
                            v30[3] = var25_14;
                            v30[2] = (SilentAltMode2)this.L.a();
                            v30[1] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-3594455378209261446L, (long)var2_2);
                            v30[0] = this;
                            PacketComponent2.e(v30);
                        }
                    }
                    
                    v31 = new Object[4];
                    v31[3] = this.ad.b;
                    v31[2] = var4_3;
                    v31[1] = this.ad.a;
                    v31[0] = ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK;
                    ClientComponent140.a(v31);
                    v32 = this.G.a();
                
                    
                    if (v32) {
                        v34 = new Object[2];
                        v34[1] = var20_11;
                        v34[0] = this;
                        PacketComponent2.i(v34);
                    }
                
                    v36 = new Object[2];
                    v36[1] = "Strongly re-mining at " + this.ad.a.toShortString();
                    v36[0] = var10_6;
                    ZkmStringPool.a("r", (Object)v36, (long)-3669999140795160985L, (long)var2_2);
                    this.ad = null;
                    return;
                }
                v37 = new Object[1];
                v37[0] = var18_10;
                ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v37, (long)-3711657031385628001L, (long)var2_2);
                v4 = this;
            }
            v38 = new Object[3];
            v38[2] = var6_4;
            v38[1] = this.D.y;
            v38[0] = this.D.t;
            ZkmStringPool.a("\u00fd", (Object)v4.C, (Object)v38, (long)-3521320510695344455L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = AutoMine.bb ^ var2_2;
        var4_3 = v0 ^ 101807867742881L;
        var6_4 = v0 ^ 130877690117211L;
        var8_5 = v0 ^ 78628487589176L;
        var10_6 = v0 ^ 43539501803946L;
        var13_7 = 0;
        var12_8 = ZkmStringPool.a("r", (long)2487621734088178147L, (long)var2_2);
        block11: while (true) {
            v1 = new Object[1];
            v1[0] = var4_3;
            if (ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v1, (long)2535830326150346656L, (long)var2_2) == false || var13_7 >= 3) ** GOTO lbl58
            do {
                block15: {
                    block16: {
                        v2 = new Object[1];
                        v2[0] = var6_4;
                        var14_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)2486514995462623731L, (long)var2_2);
                        
                        if (var2_2 > 0L && var14_9 == null) {
                        }
                        ** GOTO lbl37
                    
                        {
                            if (var12_8 != null) continue;
lbl37:
                            // 2 sources

                            if (var2_2 < 0L) break block15;
                            v7 = this;
                            if (var12_8 == null) break block16;
                        }
                        if (v7.P.b.a(new Object[0]) == 0) {
                            ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)2477495071089783537L, (long)var2_2);
                        }
                        v7 = this;
                    }
                    v8 = new Object[2];
                    v8[1] = var14_9;
                    v8[0] = var8_5;
                    ZkmStringPool.a("\u00fd", (Object)v7.D, (Object)v8, (long)2401840456073609218L, (long)var2_2);
                    v9 = new Object[2];
                    v9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.b>" + var14_9.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.b>";
                    v9[0] = var10_6;
                    ZkmStringPool.a("r", (Object)v9, (long)2485103773025536266L, (long)var2_2);
                    ++var13_7;
                }
                if (var12_8 != null) continue block11;
lbl58:
                // 3 sources

            } while (var2_2 <= 0L);
            break;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockHelper5 a(Object[] var1_1) {
        block294: {
            block293: {
                block292: {
                    block290: {
                        block291: {
                            block287: {
                                block286: {
                                    block289: {
                                        block288: {
                                            block285: {
                                                block284: {
                                                    block282: {
                                                        block283: {
                                                            block280: {
                                                                block278: {
                                                                    block279: {
                                                                        block281: {
                                                                            block276: {
                                                                                block277: {
                                                                                    block275: {
                                                                                        block273: {
                                                                                            block274: {
                                                                                                block271: {
                                                                                                    block272: {
                                                                                                        block263: {
                                                                                                            block261: {
                                                                                                                block264: {
                                                                                                                    block295: {
                                                                                                                        block270: {
                                                                                                                            block268: {
                                                                                                                                block269: {
                                                                                                                                    block267: {
                                                                                                                                        block266: {
                                                                                                                                            block265: {
                                                                                                                                                block262: {
                                                                                                                                                    block260: {
                                                                                                                                                        block257: {
                                                                                                                                                            block259: {
                                                                                                                                                                block258: {
                                                                                                                                                                    block255: {
                                                                                                                                                                        block256: {
                                                                                                                                                                            block254: {
                                                                                                                                                                                block252: {
                                                                                                                                                                                    block253: {
                                                                                                                                                                                        var2_2 = (Long)var1_1[0];
                                                                                                                                                                                        v0 = var2_2 = AutoMine.bb ^ var2_2;
                                                                                                                                                                                        var4_3 = v0 ^ 42001376976407L;
                                                                                                                                                                                        var6_4 = v0 ^ 75961355564358L;
                                                                                                                                                                                        var8_5 = v0 ^ 56551976390065L;
                                                                                                                                                                                        var10_6 = v0 ^ 115784068535035L;
                                                                                                                                                                                        var12_7 = v0 ^ 61370271910743L;
                                                                                                                                                                                        var14_8 = v0 ^ 23388992316623L;
                                                                                                                                                                                        var16_9 = v0 ^ 17535895218189L;
                                                                                                                                                                                        var18_10 = v0 ^ 123646629696640L;
                                                                                                                                                                                        var20_11 = v0 ^ 7686345379018L;
                                                                                                                                                                                        var22_12 = v0 ^ 29086061514024L;
                                                                                                                                                                                        var24_13 = v0 ^ 3235630682705L;
                                                                                                                                                                                        var26_14 = v0 ^ 104653305133540L;
                                                                                                                                                                                        var28_15 = v0 ^ 82994554873179L;
                                                                                                                                                                                        var30_16 = ZkmStringPool.a("r", (long)6472939434048389810L, (long)var2_2);
                                                                                                                                                                                        
                                                                                                                                                                                        v1 = this;
                                                                                                                                                                                        if (var30_16 == null) break block252;
                                                                                                                                                                                        if (v1.P.c.a() == ForceMode2.Off) break block253;
                                                                                                                                                                                        ** GOTO lbl27
                                                                                                                                                                                    
                                                                                                                                                                                        var31_17 = ZkmStringPool.a("\u00fd", (Object)v1.P, (Object)new Object[0], (long)6575843357513100941L, (long)var2_2);
                                                                                                                                                                                        
                                                                                                                                                                                        v7 = var31_17;
                                                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                                                            if (v7 == null) break block253;
                                                                                                                                                                                            v7 = var31_17;
                                                                                                                                                                                        }
                                                                                                                                                                                        v8 = new Object[2];
                                                                                                                                                                                        v8[1] = v7.a;
                                                                                                                                                                                        v8[0] = var12_7;
                                                                                                                                                                                        v9 = ZkmStringPool.a("r", (Object)v8, (long)6434638757064779668L, (long)var2_2);
                                                                                                                                                                                        ** GOTO lbl60
                                                                                                                                                                                    
                                                                                                                                                                                    }
                                                                                                                                                                                    v1 = this;
                                                                                                                                                                                }
                                                                                                                                                                                
                                                                                                                                                                                v17 = v1.Q;
                                                                                                                                                                                v18 = var30_16;
                                                                                                                                                                                if (var2_2 <= 0L) break block255;
                                                                                                                                                                                if (v18 == null) break block256;
                                                                                                                                                                                v13 /* !! */  = v17.a.a();
                                                                                                                                                                            
                                                                                                                                                                            }
                                                                                                                                                                            
                                                                                                                                                                            if (!v13 /* !! */ ) break block257;
                                                                                                                                                                            v17 = this.Q;
                                                                                                                                                                        
                                                                                                                                                                        }
                                                                                                                                                                        v21 = new Object[1];
                                                                                                                                                                        v18 = v21;
                                                                                                                                                                        v21[0] = var20_11;
                                                                                                                                                                    }
                                                                                                                                                                    var31_17 = ZkmStringPool.a("\u00fd", (Object)v17, (Object)v18, (long)6396377708048986004L, (long)var2_2);
                                                                                                                                                                    
                                                                                                                                                                    v22 = var31_17;
                                                                                                                                                                    if (var2_2 <= 0L || var30_16 == null) break block258;
                                                                                                                                                                    if (v22 == null) break block257;
                                                                                                                                                                
                                                                                                                                                                    v22 = var31_17;
                                                                                                                                                                }
                                                                                                                                                                
                                                                                                                                                                v24 = new Object[2];
                                                                                                                                                                v24[1] = v22.a;
                                                                                                                                                                v24[0] = var12_7;
                                                                                                                                                                v25 = ZkmStringPool.a("r", (Object)v24, (long)6434638757064779668L, (long)var2_2);
                                                                                                                                                                if (var2_2 <= 0L || var30_16 == null) break block259;
                                                                                                                                                                if (v25 == false) break block257;
                                                                                                                                                                ** GOTO lbl134
                                                                                                                                                            
                                                                                                                                                            }
                                                                                                                                                            
                                                                                                                                                            if (v25 == false) {
                                                                                                                                                                return var31_17;
                                                                                                                                                            }
                                                                                                                                                        
                                                                                                                                                        }
                                                                                                                                                        var31_17 = null;
                                                                                                                                                        
                                                                                                                                                        v30 /* !! */  = this.H.a();
                                                                                                                                                        if (var2_2 < 0L || var30_16 == null) break block260;
                                                                                                                                                        if (v30 /* !! */ ) ** GOTO lbl172
                                                                                                                                                        ** GOTO lbl159
                                                                                                                                                    
                                                                                                                                                    }
                                                                                                                                                    
                                                                                                                                                    if (!v30 /* !! */ ) ** GOTO lbl441
                                                                                                                                                    v32 = this;
                                                                                                                                                    if (var30_16 == null) break block261;
                                                                                                                                                    ** GOTO lbl191
                                                                                                                                                
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                if (v41 /* !! */  == false) ** GOTO lbl441
                                                                                                                                                v32 = this;
                                                                                                                                                ** GOTO lbl251
                                                                                                                                            
                                                                                                                                                if (v68 != false) break block295;
                                                                                                                                                v70 = new Object[2];
                                                                                                                                                v70[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.a>" + this.U.toShortString();
                                                                                                                                                v70[0] = var10_6;
                                                                                                                                                ZkmStringPool.a("r", (Object)v70, (long)6425953185514713691L, (long)var2_2);
                                                                                                                                                var32_18 = ZkmStringPool.a("\u00fd", (Object)new DataRecord23(this.U, false), (long)6502655922661346080L, (long)var2_2);
                                                                                                                                                
                                                                                                                                                if (this.F.a() == StrictStrongMode.Strong) ** GOTO lbl368
                                                                                                                                                ** GOTO lbl347
                                                                                                                                            
                                                                                                                                                if (v74 != v75) break block266;
                                                                                                                                                v72 = this;
                                                                                                                                            }
                                                                                                                                            
                                                                                                                                            if (v72.W < 2) break block266;
                                                                                                                                            ** GOTO lbl368
                                                                                                                                        
                                                                                                                                        }
                                                                                                                                        v78 = false;
                                                                                                                                    }
                                                                                                                                    var33_19 = v78;
                                                                                                                                    
                                                                                                                                    v80 /* !! */  = var33_19;
                                                                                                                                    if (var2_2 <= 0L) break block268;
                                                                                                                                    if (!v80 /* !! */ ) break block269;
                                                                                                                                
                                                                                                                                    var31_17 = var32_18;
                                                                                                                                    break block263;
                                                                                                                                }
                                                                                                                                
                                                                                                                                v82 = new Object[2];
                                                                                                                                v82[1] = var32_18.a;
                                                                                                                                v82[0] = var12_7;
                                                                                                                                v80 /* !! */  = ZkmStringPool.a("r", (Object)v82, (long)6434638757064779668L, (long)var2_2);
                                                                                                                            
                                                                                                                            }
                                                                                                                            
                                                                                                                            if (!v80 /* !! */ ) break block270;
                                                                                                                            v84 = this;
                                                                                                                            ** GOTO lbl404
                                                                                                                        
                                                                                                                        }
                                                                                                                        v90 = new Object[2];
                                                                                                                        v90[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.a>" + this.U.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.a>";
                                                                                                                        v90[0] = var10_6;
                                                                                                                        ZkmStringPool.a("r", (Object)v90, (long)6425953185514713691L, (long)var2_2);
                                                                                                                        break block263;
                                                                                                                    }
                                                                                                                    v32 = this;
                                                                                                                }
                                                                                                                
                                                                                                                if (var2_2 <= 0L) break block261;
                                                                                                                v91 = new Object[2];
                                                                                                                v91[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.a>" + v32.U.toShortString();
                                                                                                                v91[0] = var10_6;
                                                                                                                ZkmStringPool.a("r", (Object)v91, (long)6425953185514713691L, (long)var2_2);
                                                                                                                break block263;
lbl441:
                                                                                                                // 6 sources

                                                                                                                v32 = this;
                                                                                                            
                                                                                                            }
                                                                                                            v32.aa = false;
                                                                                                        }
                                                                                                        
                                                                                                        v93 = this;
                                                                                                        if (var30_16 == null) break block271;
                                                                                                        if (!v93.R.a.a().booleanValue()) break block272;
                                                                                                    
                                                                                                        v95 = new Object[1];
                                                                                                        v95[0] = var6_4;
                                                                                                        var32_18 = ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v95, (long)6558103211329758977L, (long)var2_2);
                                                                                                        
                                                                                                        if (var32_18 == null) break block272;
                                                                                                        ** GOTO lbl465
                                                                                                    
                                                                                                    }
                                                                                                    v93 = this;
                                                                                                }
                                                                                                v107 = new Object[1];
                                                                                                v107[0] = var14_8;
                                                                                                var32_18 = ZkmStringPool.a("\u00fd", (Object)v93.B, (Object)v107, (long)6517950717774731320L, (long)var2_2);
                                                                                            }
                                                                                            v97 = var32_18;
                                                                                        }
                                                                                        
                                                                                        if (var2_2 <= 0L) break block275;
                                                                                        v98 = var30_16;
lbl518:
                                                                                        // 2 sources

                                                                                        if (v98 == null) break block275;
                                                                                        if (v97 == null) break block276;
                                                                                    
                                                                                        v97 = var32_18;
                                                                                    }
                                                                                    
                                                                                    v109 = new Object[2];
                                                                                    v109[1] = v97.a;
                                                                                    v109[0] = var12_7;
                                                                                    v110 = ZkmStringPool.a("r", (Object)v109, (long)6434638757064779668L, (long)var2_2);
                                                                                    if (var30_16 == null) break block277;
                                                                                    if (v110 == false) break block276;
                                                                                    ** GOTO lbl538
                                                                                
                                                                                }
                                                                                if (v110 == false) {
                                                                                    this.B.A = false;
                                                                                    return var32_18;
                                                                                }
                                                                            }
                                                                            var33_20 = null;
                                                                            
                                                                            v116 = this.B;
                                                                            if (var30_16 == null) break block278;
                                                                            if (v116.o.a() != BomberSurroundPPMode.Bomber) break block279;
                                                                            ** GOTO lbl567
                                                                        
                                                                            v122 = new Object[1];
                                                                            v122[0] = var8_5;
                                                                            var34_21 = ZkmStringPool.a("\u00fd", (Object)this.B, (Object)v122, (long)6505166271172210504L, (long)var2_2);
                                                                            
                                                                            if (var34_21 != false) break block281;
                                                                        
                                                                            v124 = new Object[1];
                                                                            v124[0] = var22_12;
                                                                            var33_20 = ZkmStringPool.a("\u00fd", (Object)this.B, (Object)v124, (long)6362425612373322563L, (long)var2_2);
                                                                            break block284;
                                                                        }
                                                                        if (var34_21 == 2) {
                                                                            v125 = new Object[1];
                                                                            v125[0] = var4_3;
                                                                            var33_20 = ZkmStringPool.a("\u00fd", (Object)this.B, (Object)v125, (long)6629107606133858716L, (long)var2_2);
                                                                        }
                                                                        break block284;
                                                                    }
                                                                    v116 = this.B;
                                                                }
                                                                v126 = new Object[1];
                                                                v118 = v126;
                                                                v126[0] = var22_12;
                                                            }
                                                            var33_20 = ZkmStringPool.a("\u00fd", (Object)v116, (Object)v118, (long)6362425612373322563L, (long)var2_2);
                                                            
                                                            if (var33_20 != null) ** GOTO lbl642
                                                            v127 = this.B;
                                                            v128 = var30_16;
                                                            if (var2_2 <= 0L) break block282;
                                                            if (v128 == null) break block283;
                                                            ** GOTO lbl623
                                                        
                                                            v132 = new Object[1];
                                                            v132[0] = var8_5;
                                                            var34_21 = ZkmStringPool.a("\u00fd", (Object)this.B, (Object)v132, (long)6505166271172210504L, (long)var2_2);
                                                            if (var2_2 > 0L && var34_21 == 2) {
                                                                v133 = new Object[1];
                                                                v133[0] = var4_3;
                                                                var33_20 = ZkmStringPool.a("\u00fd", (Object)this.B, (Object)v133, (long)6629107606133858716L, (long)var2_2);
                                                            }
                                                            
                                                            if (var2_2 <= 0L || var30_16 != null) break block284;
lbl642:
                                                            // 3 sources

                                                            v127 = this.B;
                                                        
                                                        }
                                                        v128 = new Object[]{};
                                                    }
                                                    ZkmStringPool.a("\u00fd", (Object)v127, (Object)v128, (long)6626034969268424668L, (long)var2_2);
                                                }
                                                
                                                v135 = var33_20;
                                                if (var2_2 <= 0L || var30_16 == null) break block285;
                                                if (v135 == null) break block286;
                                            
                                                v135 = var33_20;
                                            }
                                            
                                            v137 = new Object[2];
                                            v137[1] = v135.a;
                                            v137[0] = var12_7;
                                            v138 = ZkmStringPool.a("r", (Object)v137, (long)6434638757064779668L, (long)var2_2);
                                            if (var30_16 == null) break block287;
                                            if (v138 == false) break block286;
                                            ** GOTO lbl673
                                        
                                        }
                                        
                                        v146 = var30_16;
lbl737:
                                        // 2 sources

                                        if (v146 == null) return v143;
                                        if (v143.d != BomberMode.Auto) break block289;
                                        ** GOTO lbl743
                                    
                                    }
                                    this.B.A = false;
                                    v143 = var33_20;
                                    return v143;
                                }
                                
                                this.B.A = false;
lbl754:
                                // 2 sources

                                v154 = this.P;
                                v155 = var30_16;
                                if (var2_2 <= 0L) break block290;
                                if (v155 == null) break block291;
                                v138 = ZkmStringPool.a("\u00fd", (Object)v154, (Object)new Object[0], (long)6550103995347591421L, (long)var2_2);
                            
                            }
                            
                            if (v138 != false) break block292;
                            v154 = this.P;
                        
                        }
                        v155 = new Object[]{};
                    }
                    var34_22 = ZkmStringPool.a("\u00fd", (Object)v154, (Object)v155, (long)6575843357513100941L, (long)var2_2);
                    
                    v158 = var34_22;
                    if (var30_16 == null) break block293;
                    if (v158 == null) break block292;
                    ** GOTO lbl781
                
                }
                v158 = var31_17;
            }
            
            if (v158 == null) return null;
            v166 = this.D.t.isEmpty();
            if (var2_2 <= 0L || var30_16 == null) break block294;
            ** GOTO lbl823
        
        }
        
        if (v166 == false) return null;
        v172 = new Object[2];
        v172[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.a>" + this.U.toShortString();
        v172[0] = var10_6;
        ZkmStringPool.a("r", (Object)v172, (long)6425953185514713691L, (long)var2_2);
        v173 = this;
    
        v173.ad = var31_17;
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(ClientComponent5 clientComponent5) {
        block21: {
            float[] fArray;
            block22: {
                CallSite callSite;
                CallSite callSite2;
                long l;
                long l2;
                block20: {
                    ClientComponent5 clientComponent52;
                    long l3;
                    long l4;
                    block18: {
                        block19: {
                            long l5 = l2 = bb ^ 0x39CB95789C40L;
                            long l6 = l5 ^ 0x2089C3C96DE4L;
                            l4 = l5 ^ 0x2F08E22A1AFCL;
                            l = l5 ^ 0x45EA9D4E3E45L;
                            long l7 = l5 ^ 0x631616A4BB78L;
                            l3 = l5 ^ 0x625A9D1866F4L;
                            callSite2 = ZkmStringPool.a("r", (long)-6991957166541486703L, (long)l2);
                            
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l6;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7117717791565172364L, (long)l2) != false) {
                                return;
                            }
                        
                            
                            clientComponent52 = clientComponent5;
                            if (callSite2 == null) break block18;
                        
                            {
                                if (clientComponent52.a(new Object[0]) != NCPGrimMode4.Grim) break block19;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l7;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7115232038423347113L, (long)l2);
                        }
                        clientComponent52 = clientComponent5;
                    }
                    
                    Object[] objectArray = new Object[3];
                    objectArray[2] = true;
                    objectArray[1] = l4;
                    objectArray[0] = (NCPGrimMode4)this.D.a.a();
                    if (clientComponent52.b(objectArray)) {
                        return;
                    }
                
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)objectArray, (long)-7174541891410199970L, (long)l2);
                    
                    callSite = callSite3;
                    if (callSite2 == null) break block20;
                    if (callSite == null) break block21;
                
                    callSite = callSite3;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = callSite;
                fArray = ClientComponent102.a(objectArray);
                
                if (callSite2 == null) break block22;
            
                {
                    if (fArray == null) break block21;
                }
                clientComponent5.b(new Object[]{true});
                clientComponent5.e = fArray[0];
            }
            clientComponent5.f = fArray[1];
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int d(Object[] objectArray) {
        PlayerComponent1 playerComponent1;
        long l;
        block13: {
            block14: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8883173728520871970L, (long)l);
                
                playerComponent1 = this.B;
                if (callSite == null) break block13;
            
                {
                    if (playerComponent1.b.a().booleanValue()) break block14;
                    playerComponent1 = this.B;
                    if (l < 0L) break block13;
                }
                int n = playerComponent1.k.a().booleanValue() ? 1 : 0;
                if (l < 0L) return 0;
                if (n == 0) return 0;
            }
            playerComponent1 = this.B;
        }
        
        if (playerComponent1.u == null) return 0;
        return 0;
    
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public String b(Object[] var1_1) {
        block8: {
            block7: {
                block6: {
                    var2_2 = (Long)var1_1[0];
                    var5_3 = String.valueOf((int)ZkmStringPool.a("\u00fd", (Object)this.P, (Object)new Object[0], (long)-5064927736769884531L, (long)var2_2));
                    var4_4 = ZkmStringPool.a("r", (long)-5083157964118597102L, (long)var2_2);
                    
                    v0 = this.B;
                    if (var4_4 == null) break block6;
                    if (v0.u != null) {
                    }
                    ** GOTO lbl18
                
                    v2 = (String)var5_3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.b>";
                    if (var2_2 < 0L) break block8;
                    var5_3 = v2;
                    
                    break block7;
lbl18:
                    // 1 sources

                    v0 = this.B;
                
                }
                if (v0.b.a().booleanValue()) {
                    var5_3 = (String)var5_3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lL.b>";
                }
            }
            v2 = var5_3;
        }
        return v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState var1_1) {
        block54: {
            v0 = var2_2 = AutoMine.bb ^ 27266263107672L;
            var4_3 = v0 ^ 113442697853198L;
            var6_4 = v0 ^ 41187741794069L;
            var8_5 = ZkmStringPool.a("r", (long)5399733522008740233L, (long)var2_2);
            
            if (var1_1.f != PressRepeatMode.Press) return;
        
            {
                v5 = new Object[3];
                v5[2] = var1_1.d;
                v5[1] = false;
                v5[0] = var4_3;
                if (!this.B.f.a(new Object[0]).b(v5)) break block54;
            }
            this.B.A = true;
            return;
        }
        v6 = new Object[3];
        v6[2] = var1_1.d;
        v6[1] = false;
        v6[0] = var4_3;
        
        
        if (!this.B.e.a(new Object[0]).b(v6)) ** GOTO lbl56
    
    
        {
            v10 = this.B.b;
            v11 = this.B.b.a() == false;
        }
        
        v12 = new Object[2];
        v12[1] = v11;
        v12[0] = var6_4;
        v10.a(v12);
        return;
lbl56:
        // 1 sources

        v13 = new Object[3];
        v13[2] = var1_1.d;
        v13[1] = false;
        v13[0] = var4_3;
        v14 = this.B.m.a(new Object[0]).b(v13);
    
        
        
        if (!v14) ** GOTO lbl87
    
    
        {
            v19 = this.B.k;
            v20 = this.B.k.a() == false;
        }
        
        v21 = new Object[2];
        v21[1] = v20;
        v21[0] = var6_4;
        v19.a(v21);
        return;
lbl87:
        // 1 sources

        v22 = new Object[3];
        v22[2] = var1_1.d;
        v22[1] = false;
        v22[0] = var4_3;
        v23 = this.R.b.a(new Object[0]).b(v22);
    
        
        
        if (!v23) ** GOTO lbl128
    
    
        {
            v28 = this.R.a;
            v29 = this.R.a.a() == false;
        }
        
        v30 = new Object[2];
        v30[1] = v29;
        v30[0] = var6_4;
        v28.a(v30);
        v31 = this.R;
    
        {
            if (v31.a.a() == false) return;
        }
        
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)5467938563351304292L, (long)var2_2);
        return;
lbl128:
        // 1 sources

        v34 = new Object[3];
        v34[2] = var1_1.d;
        v34[1] = false;
        v34[0] = var4_3;
        v35 = this.Q.b.a(new Object[0]).b(v34);
    
        
        
        if (!v35) ** GOTO lbl-1000
    
    
        {
            v40 = this.Q.a;
            v41 = this.Q.a.a() == false;
        }
        
        v42 = new Object[2];
        v42[1] = v41;
        v42[0] = var6_4;
        v40.a(v42);
        return;
    
lbl-1000:
        // 1 sources

        {
            v45 = this;
        }
        v46 = new Object[3];
        v46[2] = var1_1.d;
        v46[1] = false;
        v46[0] = var4_3;
        if (v45.I.a(new Object[0]).b(v46) == false) return;
        this.aa = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState var1_1) {
        block54: {
            v0 = var2_2 = AutoMine.bb ^ 123015128198511L;
            var4_3 = v0 ^ 17597376289849L;
            var6_4 = v0 ^ 90538420083234L;
            var8_5 = ZkmStringPool.a("r", (long)-5775653033640692546L, (long)var2_2);
            
            if (var1_1.g != PressRepeatMode.Press) return;
        
            {
                v5 = new Object[3];
                v5[2] = var1_1.d;
                v5[1] = true;
                v5[0] = var4_3;
                if (!this.B.f.a(new Object[0]).b(v5)) break block54;
            }
            this.B.A = true;
            return;
        }
        v6 = new Object[3];
        v6[2] = var1_1.d;
        v6[1] = true;
        v6[0] = var4_3;
        
        
        if (!this.B.e.a(new Object[0]).b(v6)) ** GOTO lbl56
    
    
        {
            v10 = this.B.b;
            v11 = this.B.b.a() == false;
        }
        
        v12 = new Object[2];
        v12[1] = v11;
        v12[0] = var6_4;
        v10.a(v12);
        return;
lbl56:
        // 1 sources

        v13 = new Object[3];
        v13[2] = var1_1.d;
        v13[1] = true;
        v13[0] = var4_3;
        v14 = this.B.m.a(new Object[0]).b(v13);
    
        
        
        if (!v14) ** GOTO lbl87
    
    
        {
            v19 = this.B.k;
            v20 = this.B.k.a() == false;
        }
        
        v21 = new Object[2];
        v21[1] = v20;
        v21[0] = var6_4;
        v19.a(v21);
        return;
lbl87:
        // 1 sources

        v22 = new Object[3];
        v22[2] = var1_1.d;
        v22[1] = true;
        v22[0] = var4_3;
        v23 = this.R.b.a(new Object[0]).b(v22);
    
        
        
        if (!v23) ** GOTO lbl128
    
    
        {
            v28 = this.R.a;
            v29 = this.R.a.a() == false;
        }
        
        v30 = new Object[2];
        v30[1] = v29;
        v30[0] = var6_4;
        v28.a(v30);
        v31 = this.R;
    
        {
            if (v31.a.a() == false) return;
        }
        
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)new Object[0], (long)-5848643149754319533L, (long)var2_2);
        return;
lbl128:
        // 1 sources

        v34 = new Object[3];
        v34[2] = var1_1.d;
        v34[1] = true;
        v34[0] = var4_3;
        v35 = this.Q.b.a(new Object[0]).b(v34);
    
        
        
        if (!v35) ** GOTO lbl-1000
    
    
        {
            v40 = this.Q.a;
            v41 = this.Q.a.a() == false;
        }
        
        v42 = new Object[2];
        v42[1] = v41;
        v42[0] = var6_4;
        v40.a(v42);
        return;
    
lbl-1000:
        // 1 sources

        {
            v45 = this;
        }
        v46 = new Object[3];
        v46[2] = var1_1.d;
        v46[1] = true;
        v46[0] = var4_3;
        if (v45.I.a(new Object[0]).b(v46) == false) return;
        this.aa = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        Item item;
        long l;
        BlockHitResult blockHitResult;
        long l2;
        block7: {
            l2 = (Long)objectArray[0];
            InteractionHand interactionHand = (InteractionHand)objectArray[1];
            blockHitResult = (BlockHitResult)objectArray[2];
            l = (l2 = bb ^ l2) ^ 0x5A1C421EC6C8L;
            Item item2 = AutoMine.l.player.getItemInHand(interactionHand).getItem();
            CallSite callSite = ZkmStringPool.a("r", (long)772081593360175568L, (long)l2);
            
            item = item2;
            if (callSite == null) break block7;
        
            {
                if (!(item instanceof BlockItem)) return;
            }
            item = item2;
        }
        BlockItem blockItem = (BlockItem)item;
        
        if (l2 <= 0L) return;
        if (!(blockItem.getBlock() instanceof ShulkerBoxBlock)) return;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = blockHitResult.getBlockPos().relative(blockHitResult.getDirection());
        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray2, (long)748265202168612511L, (long)l2);
        return;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 63630325647114L;
        fb = new HashMap(13);
        long l = bb ^ 0x78B7EDE910A4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8404399900587453405L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AutoMine();
                y = false;
                z = null;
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

