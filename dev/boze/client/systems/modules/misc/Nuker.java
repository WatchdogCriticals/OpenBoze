/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.tags.BlockItemTags
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.CocoaBlock
 *  net.minecraft.world.level.block.CropBlock
 *  net.minecraft.world.level.block.NetherWartBlock
 *  net.minecraft.world.level.block.PitcherCropBlock
 *  net.minecraft.world.level.block.SweetBerryBushBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ClosestFurthestMode;
import dev.boze.client.enums.CreativeGhostMode;
import dev.boze.client.enums.DistanceAngleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.enums.WhitelistBlacklistMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent105;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent123;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.gui.components.ClientComponent129;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.BlockHelper11;
import dev.boze.client.utils.BlockHelper12;
import dev.boze.client.utils.BlockHelper3;
import dev.boze.client.utils.ClientHelper11;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.PacketHelper10;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.access.ClientAccessor25;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.DataRecord10;
import dev.boze.client.utils.data.DataRecord9;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.BooleanState3;
import dev.boze.client.utils.state.ModuleState31;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.PitcherCropBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Nuker
extends Module
implements ClientAccessor9 {
    public static final Nuker x;
    public static boolean y;
    private final ModeOption z;
    private final ToggleOption A;
    public final ClientColorBindingImpl B;
    private final ClientComponent71 C;
    private final ToggleOption D;
    public final ToggleOption E;
    private final ValueSetting9 F;
    private final ClientColorBindingImpl G;
    private final ToggleOption H;
    private final ValueSetting4 I;
    private final ModeOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final SliderOption M;
    private final ToggleOption N;
    private final ModeOption O;
    private final RangeSliderOption P;
    private final RangeSliderOption Q;
    private final ValueSetting2 R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final ValueSetting2 U;
    private final ToggleOption V;
    private final ToggleOption W;
    private final ModeOption X;
    private final ValueSetting2 Y;
    private final ValueSetting2 Z;
    private final ValueSetting2 aa;
    private final ToggleOption ab;
    private final ModeOption ac;
    private final ModeOption ad;
    public final OptionBaseSubclass5 ae;
    private final ValueSetting2 af;
    private final ClientColorBindingImpl ag;
    private final ToggleOption ah;
    private final ModeOption ai;
    private boolean aj;
    private int ak;
    private int al;
    private final BlockPos.MutableBlockPos am;
    private BlockPos an;
    private BooleanState3 ao;
    private Block ap;
    private final LinkedHashSet aq;
    private CreativeGhostMode ar;
    private WhitelistBlacklistMode as;
    private int at;
    private BlockPos au;
    private final List av;
    private final SlotComponent3 aw;
    private int ax;
    private final HashMap ay;
    private final SlotComponent3 az;
    private BlockHitResult aA;
    private int aB;
    private BlockPos aC;
    private Direction aD;
    private ClientComponent11 aE;
    private BlockHitResult aF;
    private final HashSet aG;
    private Vec3 aH;
    private boolean aI;
    private boolean aJ;
    private BlockPos aK;
    private Item aL;
    private Item aM;
    private BlockPos aN;
    private final List aO;
    private List aP;
    private List aQ;
    private boolean aR;
    private int aS;
    private final ConcurrentHashMap aT;
    public final HashMap aU;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = bb ^ l;
            
            if (!y) return;
        
            if (Nuker.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.a>" + Nuker.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.a>" + string);
    }

    public Nuker() {
        long l;
        long l2 = l = bb ^ 0x50DA21E5B855L;
        long l3 = l2 ^ 0x77F8F6C1D8AAL;
        long l4 = l2 ^ 0x28A23654377AL;
        long l5 = l2 ^ 0x6E0E62480CCEL;
        long l6 = l2 ^ 0x15F86FE487C2L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x532B75821D35L;
        long l8 = l2 ^ 0x4B2AF6690DAL;
        long l9 = l2 ^ 0x818FB0136D7L;
        int n4 = (int)(l9 >>> 48);
        int n5 = (int)(l9 << 16 >>> 48);
        int n6 = (int)(l9 << 32 >>> 32);
        long l10 = l2 ^ 0x3457DD26C6CL;
        long l11 = l2 ^ 0x6E43DB5682A8L;
        long l12 = l2 ^ 0x757764DF8099L;
        super("Nuker", "Destroys blocks around you", HudGraphMode.Misc, l12);
        this.z = new ModeOption("Mode", CreativeGhostMode.Normal, "Nuker mode\n - Normal: Vanilla nuker or use AutoMine when enabled\n - Creative: Creative nuker\n - Ghost: Ghost mode nuker", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x667AE996F2FDL;
                    long l2 = l ^ 0x6EC0E17AEDFCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)922332512857181923L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)998157447764187355L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.A = new ToggleOption("Render", true, "Render block being mined\n", () -> {
            Object object;
            CreativeGhostMode creativeGhostMode;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block10: {
                l = bb ^ 0x2D44EEC20D78L;
                long l2 = l ^ 0x716409441C99L;
                callSite2 = ZkmStringPool.a("r", (long)-916056228685041306L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1151215647955630289L, (long)l);
                creativeGhostMode = CreativeGhostMode.Creative;
                if (callSite2 == null) break block10;
            
                {
                    if (callSite == creativeGhostMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1151215647955630289L, (long)l);
                creativeGhostMode = CreativeGhostMode.Ghost;
            }
            
            if (callSite == creativeGhostMode) return true;
        
            {
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-943616221802144902L, (long)l);
                if (callSite2 == null) return object;
            }
            if (object) return 0;
            return true;
        });
        this.B = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.k, "Color for blocks", (OptionBase)this.A);
        this.C = new ClientComponent71();
        this.D = new ToggleOption("MapColors", true, "Map changing colors to break progress", l10, () -> this.B.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2, this.A);
        this.E = new ToggleOption("Fade", true, "Fade render", () -> {
            Nuker nuker;
            CallSite callSite;
            long l;
            block17: {
                block18: {
                    Nuker nuker2;
                    l = bb ^ 0xE3799C7D8CBL;
                    long l2 = l ^ 0x52177E41C92AL;
                    callSite = ZkmStringPool.a("r", (long)2808734089110381781L, (long)l);
                    
                    nuker = this;
                    if (callSite == null) break block17;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray, (long)2717126349180244636L, (long)l) == CreativeGhostMode.Creative) break block18;
                        nuker2 = this;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)nuker2, (Object)objectArray, (long)2717126349180244636L, (long)l) != CreativeGhostMode.Ghost) {
                        if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)2834093993794080457L, (long)l) != false) return false;
                    }
                }
                nuker = this;
            }
            boolean bl = nuker.A.a();
            
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.F = new ValueSetting9("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Fade duration in seconds", (short)n2, this.E, n3);
        this.G = new ClientColorBindingImpl(l3, "Fade", ISO88591CryptoHelper3.n, "Color for faded blocks", (OptionBase)this.E);
        this.H = new ToggleOption("MapColors", true, "Map changing colors to break progress\nSince this is for fade, will always map to last color\n", l10, () -> this.G.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2, this.E);
        this.I = new ValueSetting4("AntiCheat", "Mining interaction and rotation settings");
        this.J = new ModeOption(l7, "Mode", NCPGrimMode4.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.\n", () -> {
            boolean bl;
            long l = bb ^ 0x28722225041L;
            long l2 = l ^ 0x5EA7C5A441A0L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5963011422012335594L, (long)l) != CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I);
        this.K = new ToggleOption("MultiTask", false, "Multi Task", l10, () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x393A3F314DE7L;
                    long l2 = l ^ 0x3B2475522DC7L;
                    callSite = ZkmStringPool.a("r", (long)-5488032208658435591L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5512386244659789331L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-5586558702865048603L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object != false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.I);
        this.L = new ToggleOption("Rotate", true, "Rotate", l10, () -> {
            Object object;
            CreativeGhostMode creativeGhostMode;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block10: {
                l = bb ^ 0x56783AEA9B47L;
                long l2 = l ^ 0xA58DD6C8AA6L;
                callSite2 = ZkmStringPool.a("r", (long)7311304318598588249L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7366046532750233872L, (long)l);
                creativeGhostMode = CreativeGhostMode.Ghost;
                if (callSite2 == null) break block10;
            
                {
                    if (callSite == creativeGhostMode) return false;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7366046532750233872L, (long)l);
                creativeGhostMode = CreativeGhostMode.Creative;
            }
            
            if (callSite == creativeGhostMode) return true;
        
            {
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)7266805626763169093L, (long)l);
                if (callSite2 == null) return object;
            }
            if (object) return false;
            return true;
        }, this.I);
        this.M = new SliderOption("Range", 4.5, 1.0, 6.0, 0.1, "Range", () -> {
            boolean bl;
            long l = bb ^ 0x461FF764331EL;
            long l2 = l ^ 0x1A3F10E222FFL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3575747961136744119L, (long)l) != CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I, l8);
        this.N = new ToggleOption("RayCast", false, "Ray cast to see if block is visible", l10, () -> {
            boolean bl;
            long l = bb ^ 0x4D7167A45FC0L;
            long l2 = l ^ 0x115180224E21L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6719811263744076393L, (long)l) != CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I);
        this.O = new ModeOption(l7, "AimPoint", DistanceAngleMode.Distance, "Aim point to use\n - Distance: Point closest to you\n - Angle: Point with the smallest angle to you\n", () -> {
            boolean bl;
            long l = bb ^ 0x97CF3DD924CL;
            long l2 = l ^ 0x555C145B83ADL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8012514308277950491L, (long)l) == CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I);
        this.P = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n4, 10.0, 0.1, "Aim speed", (char)n5, () -> {
            boolean bl;
            long l = bb ^ 0x18AC9AD3A06DL;
            long l2 = l ^ 0x448C7D55B18CL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6706768728008845882L, (long)l) == CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I, n6);
        this.Q = new RangeSliderOption("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n4, 0.95, 0.01, "Scale the target block's bounding box when choosing an aim point\nRecommended to keep close to max\n", (char)n5, () -> {
            boolean bl;
            long l = bb ^ 0x6EF13E2E00FCL;
            long l2 = l ^ 0x32D1D9A8111DL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-179496637367334229L, (long)l) == CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I, n6);
        this.R = new ValueSetting2("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", () -> {
            boolean bl;
            long l = bb ^ 0x23B907F2E12AL;
            long l2 = l ^ 0x7F99E074F0CBL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2041258224841862013L, (long)l) == CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I, l4);
        this.S = new ToggleOption("AutoSwap", true, "Automatically swap to the best hotbar tool", l10, () -> {
            boolean bl;
            long l = bb ^ 0x566156A9D9AAL;
            long l2 = l ^ 0xA41B12FC84BL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2653873976162391037L, (long)l) == CreativeGhostMode.Ghost;
        
            return bl;
        }, this.I);
        this.T = new ToggleOption("SkipMineFix", false, "Skip Grim V3 MineFix for mining owned by Nuker", l10, AntiCheat.x::c, this.I);
        this.U = new ValueSetting2("MaxActions", 3, 1, 8, 1, "Max mines per tick", () -> {
            boolean bl;
            long l = bb ^ 0x101D1E4C4542L;
            long l2 = l ^ 0x4C3DF9CA54A3L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5171203097850704107L, (long)l) == CreativeGhostMode.Creative;
        
            return bl;
        });
        this.V = new ToggleOption("PacketMine", false, "Packet mine blocks", () -> {
            boolean bl;
            long l = bb ^ 0x6BBB1B2CFBC1L;
            long l2 = l ^ 0x379BFCAAEA20L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)486188134423671190L, (long)l) == CreativeGhostMode.Creative;
        
            return bl;
        });
        this.W = new ToggleOption("Swing", true, "Swing hand when mining", () -> {
            boolean bl;
            long l = bb ^ 0x646023F52805L;
            long l2 = l ^ 0x3840C47339E4L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3063777797076098478L, (long)l) == CreativeGhostMode.Creative;
        
            return bl;
        });
        this.X = new ModeOption("Swap", SilentAltMode2.Off, "Mode for swapping to the best tool when mining\n - Off: No automatic tool swapping\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to tool and back\n - Alt: Alternative silent swap mode, may work where silent is patched", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x624467B22E83L;
                    long l2 = l ^ 0x605A2DD14EA3L;
                    callSite = ZkmStringPool.a("r", (long)-3408436885112909155L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3394506216145247607L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-3378591376166881151L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object != false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.Y = new ValueSetting2("Interval", 0, 0, 5, 1, "Mining interval", () -> {
            Object object;
            CreativeGhostMode creativeGhostMode;
            CallSite callSite;
            CallSite callSite2;
            long l;
            block10: {
                l = bb ^ 0x35FD49C46F7BL;
                long l2 = l ^ 0x69DDAE427E9AL;
                callSite2 = ZkmStringPool.a("r", (long)-7977393301173578907L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7924901795409844948L, (long)l);
                creativeGhostMode = CreativeGhostMode.Creative;
                if (callSite2 == null) break block10;
            
                {
                    if (callSite == creativeGhostMode) return true;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7924901795409844948L, (long)l);
                creativeGhostMode = CreativeGhostMode.Ghost;
            }
            
            if (callSite == creativeGhostMode) return true;
        
            {
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-8006130536270939783L, (long)l);
                if (callSite2 == null) return object;
            }
            if (object) return 0;
            return true;
        });
        this.Z = new ValueSetting2("FailDelay", 5, 0, 20, 1, "Delay in seconds after failing before next mine", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x6E59A2F50D2EL;
                    long l2 = l ^ 0x6C47E8966D0EL;
                    callSite = ZkmStringPool.a("r", (long)-927811153604202192L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-916123494775160540L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-958746552927986900L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.aa = new ValueSetting2("Delay", 1, 1, 10, 1, "Delay in ticks before adding second block when double mine is on", () -> {
            Object object;
            block13: {
                CallSite callSite;
                long l;
                block14: {
                    long l2;
                    block12: {
                        long l3 = l = bb ^ 0x586B875EE79BL;
                        l2 = l3 ^ 0x35C5E4FE103FL;
                        long l4 = l3 ^ 0x5A75CD3D87BBL;
                        callSite = ZkmStringPool.a("r", (long)1849561737459489669L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1872495494314486673L, (long)l);
                        if (callSite == null) break block12;
                    
                        {
                            if (object == false) break block13;
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)1730771098451259801L, (long)l);
                    }
                    
                    if (callSite == null) break block14;
                
                    {
                        if (object == false) break block13;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)objectArray, (long)1806187222009367940L, (long)l);
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block13;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.ab = new ToggleOption("Flatten", true, "Flatten");
        this.ac = new ModeOption("Priority", ClosestFurthestMode.Closest, "Block priority");
        this.ad = new ModeOption("Filter", WhitelistBlacklistMode.Off, "Block filter\n - Off: Mine every valid block\n - Whitelist: Only mine blocks in the block list\n - Blacklist: Mine every valid block except blocks in the block list\n - CropFarmer: Only mine fully grown crops, with optional replanting\n - Bed: In Ghost mode, mine the fastest path through a bed defense\n - Vein: After you mine an ore, mine its face-connected blocks of the same type\nTo control which blocks are filtered:\n - Add block: .nuker add <block name>\n - Remove block: .nuker del <block name>\n - List blocks: .nuker list\n - Clear blocks: .nuker clear");
        this.ae = new OptionBaseSubclass5("Blocks", "Blocks to filter", () -> {
            WhitelistBlacklistMode whitelistBlacklistMode;
            Enum enum_;
            long l;
            block7: {
                l = bb ^ 0x460FDA21BAAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1901738870545733708L, (long)l);
                
                enum_ = this.ad.a();
                whitelistBlacklistMode = WhitelistBlacklistMode.Whitelist;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == whitelistBlacklistMode) return true;
                }
                enum_ = this.ad.a();
                whitelistBlacklistMode = WhitelistBlacklistMode.Blacklist;
            }
            
            if (enum_ != whitelistBlacklistMode) return false;
            return true;
        
        }, l11, (OptionBase)this.ad);
        this.af = new ValueSetting2("BedRange", 20, 5, 40, 1, "Range to search for defended beds", this::e, this.ad, l4);
        this.ag = new ClientColorBindingImpl(l5, "BedStart", ISO88591CryptoHelper3.n, "Color for the block to approach before mining a bed path", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = bb ^ 0x71EE37BC823L;
                    callSite = ZkmStringPool.a("r", (long)3896363461579928637L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)3882672528416127713L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = this.A.a();
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        }, this.ad);
        this.ah = new ToggleOption("Replant", false, "Replant crops after breaking", l10, () -> {
            boolean bl;
            long l = bb ^ 0x430490990B61L;
            
            bl = this.ad.a() == WhitelistBlacklistMode.CropFarmer;
        
            return bl;
        }, this.ad);
        this.ai = new ModeOption(l7, "Swap", SilentAltMode.Silent, "Mode for swapping to seeds\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to seed and back\n - Alt: Alternative silent swap mode, may work where silent is patched", () -> {
            boolean bl;
            long l = bb ^ 0x4DF5F633F5E4L;
            long l2 = l ^ 0x11D511B5E405L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)619930797784842163L, (long)l) != CreativeGhostMode.Ghost;
        
            return bl;
        }, this.ah);
        this.am = new BlockPos.MutableBlockPos();
        this.an = null;
        this.ao = null;
        this.ap = null;
        this.aq = new LinkedHashSet();
        this.ar = null;
        this.as = null;
        this.at = 0;
        this.au = null;
        this.av = new ArrayList();
        this.aw = new SlotComponent3(this, 121);
        this.ax = -1;
        this.ay = new HashMap();
        this.az = new SlotComponent3(this, 20);
        this.aA = null;
        this.aB = -1;
        this.aC = null;
        this.aD = null;
        this.aE = null;
        this.aF = null;
        this.aG = new HashSet();
        this.aH = null;
        this.aI = false;
        this.aJ = false;
        this.aK = null;
        this.aL = null;
        this.aM = null;
        this.aN = null;
        this.aO = new ArrayList();
        this.aP = List.of();
        this.aQ = List.of();
        this.aR = false;
        this.aS = 0;
        this.aT = new ConcurrentHashMap();
        this.aU = new HashMap();
        this.p = true;
        this.ae.q = false;
        this.C.b(new Object[]{this.A});
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.A, this.B, this.D, this.ag, this.E, this.F, this.G, this.H, this.C.a}}, (long)4994098406797785262L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block57: {
            block56: {
                block55: {
                    block53: {
                        block54: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = Nuker.bb ^ var2_2) ^ 72417980652204L;
                            var6_4 = ZkmStringPool.a("r", (long)-757533757888088237L, (long)var2_2);
                            
                            v0 = this;
                            if (var6_4 == null) break block53;
                        
                            {
                                v7 = new Object[1];
                                v7[0] = var4_3;
                                if (ZkmStringPool.a("\u00fd", (Object)v0, (Object)v7, (long)-706150559970967270L, (long)var2_2) != CreativeGhostMode.Ghost) break block54;
                                v8 = this.A.a();
                            }
                            if (var2_2 < 0L) return v8;
                            if (v8 == false) return false;
                            v9 = this;
                            if (var2_2 > 0L) {
                                if (v9.aC == null) return false;
                                v9 = this;
                            }
                            
                            v10 = v9.aJ;
                        
                            {
                                if (v10 != false) return false;
                                v8 = Nuker.l.options.keyAttack.isDown();
                            }
                            if (var2_2 <= 0L) return v8;
                            if (v8 == false) return false;
                            if (!Nuker.l.gameMode.isDestroying()) {
                                return false;
                            }
                            var7_5 = ((ClientPlayerInteractionManagerAccessor)Nuker.l.gameMode).getDestroyBlockPos();
                            return this.aC.equals((Object)var7_5);
                        }
                        v0 = this;
                    }
                    
                    v17 /* !! */  = v0.A.a();
                    v18 = var6_4;
                    if (var2_2 > 0L) {
                        if (v18 == null) break block55;
                    }
                    ** GOTO lbl86
                
                    {
                        if (v17 /* !! */  == false) return false;
                    }
                    v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-805393699207324337L, (long)var2_2);
                }
                
                v18 = var6_4;
lbl86:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v18 == null) break block56;
                    if (v17 /* !! */  != false) return false;
                }
                ** GOTO lbl97
            
                v17 /* !! */  = ClientComponent129.a;
            }
            
            v18 = var6_4;
lbl97:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v18 == null) break block57;
            }
            ** GOTO lbl111
        
            {
                if (v17 /* !! */  == false) return false;
            }
            v17 /* !! */  = Nuker.l.gameMode.isDestroying();
        }
        
        v18 = var6_4;
lbl111:
        // 2 sources

        if (v18 == null) return v17 /* !! */ ;
        if (v17 /* !! */  == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        Nuker nuker;
        long l;
        long l2;
        block21: {
            block22: {
                Nuker nuker2;
                CreativeGhostMode creativeGhostMode;
                CallSite callSite;
                CallSite callSite2;
                long l3;
                long l4;
                long l5;
                block19: {
                    long l6;
                    block20: {
                        long l7 = l2 = bb ^ 0x6CD11FC643EBL;
                        l5 = l7 ^ 0x4C5BEA22D6E0L;
                        l6 = l7 ^ 0x30F1F840520AL;
                        l4 = l7 ^ 0x2346CFC2B1A6L;
                        long l8 = l7 ^ 0xB95C88D75C4L;
                        l = l7 ^ 0x568CAA710D3FL;
                        l3 = l7 ^ 0x1021439AFC9CL;
                        callSite2 = ZkmStringPool.a("r", (long)-4766283798562865163L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4713774701283931716L, (long)l2);
                        creativeGhostMode = CreativeGhostMode.Ghost;
                        if (callSite2 == null) break block19;
                    
                        {
                            if (callSite != creativeGhostMode) break block20;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l8;
                        objectArray[0] = renderHelper;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4668592617411820260L, (long)l2);
                        return;
                    }
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4713774701283931716L, (long)l2);
                    creativeGhostMode = CreativeGhostMode.Creative;
                
                }
                
                if (callSite == creativeGhostMode) {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l3;
                    objectArray[0] = renderHelper;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4696181203761775773L, (long)l2);
                    return;
                }
            
                nuker = this;
                
                if (callSite2 == null) break block21;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray, (long)-4752406198236775721L, (long)l2) == false) break block22;
            
                BlockPos blockPos = ((ClientPlayerInteractionManagerAccessor)Nuker.l.gameMode).getDestroyBlockPos();
                
                if (blockPos == null) break block22;
            
                float f = Mth.clamp((float)((float)Nuker.l.gameMode.getDestroyStage() * 0.1f), (float)0.0f, (float)1.0f);
                
                Object[] objectArray = new Object[4];
                objectArray[3] = Float.valueOf(f);
                objectArray[2] = blockPos;
                objectArray[1] = l5;
                objectArray[0] = renderHelper;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4840352321544770816L, (long)l2);
                nuker2 = this;
            
                {
                    if (!nuker2.E.a().booleanValue()) break block22;
                }
                this.aU.put(blockPos, System.currentTimeMillis());
            }
            nuker = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = renderHelper;
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray, (long)-4884913040289056137L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (RenderHelper)var1_1[0];
                var3_3 = (Long)var1_1[1];
                v0 = var3_3 = Nuker.bb ^ var3_3;
                var5_4 = v0 ^ 22849199409315L;
                var7_5 = v0 ^ 14430171277451L;
                var9_6 = v0 ^ 47498074874485L;
                var11_7 = ZkmStringPool.a("r", (long)-5168302338130118039L, (long)var3_3);
                
                v1 = this.A.a();
                if (var11_7 == null) break block13;
                if (!v1) {
                    return;
                }
            
                v1 = this.aT.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$renderCreative$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((Nuker)this));
            }
            for (Map.Entry<K, V> var13_9 : this.aT.entrySet()) {
                block16: {
                    block17: {
                        block15: {
                            block18: {
                                var14_10 = (BlockPos)var13_9.getKey();
                                var15_11 = new AABB(var14_10);
                                
                                
                                if (var3_3 <= 0L) return;
                                v3 = this;
                                if (var11_7 == null) break block14;
                            
                            
                                {
                                    if (var3_3 <= 0L) break block15;
                                    if (!v3.D.a().booleanValue()) ** GOTO lbl64
                                }
                                v7 = var17_13 = this.B.a((Object[])new Object[0]).b;
                                if (var3_3 < 0L) break block18;
                                if (!(v7 instanceof ISO88591CryptoHelper2)) ** GOTO lbl64
                                v7 = var17_13;
                            }
                            var16_12 = (ISO88591CryptoHelper2)v7;
                            
                            v8 = new Object[2];
                            v8[1] = var9_6;
                            v8[0] = Float.valueOf(1.0f);
                            v9 = new Object[9];
                            v9[8] = 0;
                            v9[7] = Float.valueOf(0.0f);
                            v9[6] = LinesTrianglesMode2.Full;
                            v9[5] = var7_5;
                            v9[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                            v9[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                            v9[2] = var16_12.b(v8);
                            v9[1] = var15_11;
                            v9[0] = var2_2;
                            this.C.m(v9);
                            v10 = var11_7;
                            if (var3_3 <= 0L) break block16;
                            if (v10 != null) break block17;
lbl64:
                            // 3 sources

                            v11 = this;
                        
                        }
                        v13 = new Object[9];
                        v13[8] = 0;
                        v13[7] = Float.valueOf(0.0f);
                        v13[6] = LinesTrianglesMode2.Full;
                        v13[5] = var7_5;
                        v13[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                        v13[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                        v13[2] = this.B.a((Object[])new Object[0]).b;
                        v13[1] = var15_11;
                        v13[0] = var2_2;
                        v11.C.m(v13);
                    }
                    v10 = var11_7;
                }
                if (v10 != null) continue;
            }
            if (var3_3 <= 0L) return;
            v3 = this;
        }
        v14 = new Object[2];
        v14[1] = var2_2;
        v14[0] = var5_4;
        ZkmStringPool.a("\u00fd", (Object)v3, (Object)v14, (long)-5068503189767143445L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        block22: {
            block21: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (RenderHelper)var1_1[1];
                v0 = var2_2 = Nuker.bb ^ var2_2;
                var5_4 = v0 ^ 83228426787112L;
                var7_5 = v0 ^ 120529265267670L;
                var9_6 = ZkmStringPool.a("r", (long)5324880687772535754L, (long)var2_2);
                
                v1 = this.E.a();
                if (var9_6 == null) break block21;
            
                {
                    if (v1 == false) return;
                }
                v1 = this.A.a();
            }
            
            if (var9_6 == null) break block22;
            if (!v1) {
                return;
            }
        
            v1 = this.aU.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$renderFade$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((Nuker)this));
        }
        var10_7 = this.aU.entrySet().iterator();
        while (true) {
            block27: {
                block25: {
                    block26: {
                        block24: {
                            block28: {
                                block23: {
                                    if (!var10_7.hasNext()) break block27;
                                    var11_8 = var10_7.next();
                                    var12_9 = (BlockPos)var11_8.getKey();
                                    
                                    v5 /* !! */  = Nuker.l.level.getBlockState(var12_9);
                                    if (var9_6 == null) break block23;
                                
                                    {
                                        if (!v5 /* !! */ .isAir()) continue;
                                    }
                                    v5 /* !! */  = var11_8.getValue();
                                }
                                var13_10 = (Long)v5 /* !! */ ;
                                var15_11 = new AABB(var12_9);
                                var16_12 = Mth.clamp((float)((float)(System.currentTimeMillis() - var13_10) / (1000.0f * this.F.a(new Object[0]).floatValue())), (float)0.0f, (float)1.0f);
                                var17_13 = 1.0f - var16_12;
                                
                                v8 = this;
                                if (var9_6 == null) break block24;
                            
                                {
                                    if (!v8.H.a().booleanValue()) ** GOTO lbl87
                                }
                                v11 = var19_15 = this.G.a((Object[])new Object[0]).b;
                                if (var2_2 < 0L) break block28;
                                if (!(v11 instanceof ISO88591CryptoHelper2)) ** GOTO lbl87
                                v11 = var19_15;
                            }
                            var18_14 = (ISO88591CryptoHelper2)v11;
                            
                            v12 = new Object[2];
                            v12[1] = var7_5;
                            v12[0] = Float.valueOf(1.0f);
                            v13 = new Object[9];
                            v13[8] = 0;
                            v13[7] = Float.valueOf(0.0f);
                            v13[6] = LinesTrianglesMode2.Full;
                            v13[5] = var5_4;
                            v13[4] = Float.valueOf(this.G.a((Object[])new Object[0]).d * var17_13);
                            v13[3] = Float.valueOf(this.G.a((Object[])new Object[0]).c * var17_13);
                            v13[2] = var18_14.b(v12);
                            v13[1] = var15_11;
                            v13[0] = var4_3;
                            this.C.m(v13);
                            v14 = var9_6;
                            if (var2_2 <= 0L) break block25;
                            if (v14 != null) break block26;
lbl87:
                            // 3 sources

                            v8 = this;
                        
                        }
                        v16 = new Object[9];
                        v16[8] = 0;
                        v16[7] = Float.valueOf(0.0f);
                        v16[6] = LinesTrianglesMode2.Full;
                        v16[5] = var5_4;
                        v16[4] = Float.valueOf(this.G.a((Object[])new Object[0]).d * var17_13);
                        v16[3] = Float.valueOf(this.G.a((Object[])new Object[0]).c * var17_13);
                        v16[2] = this.G.a((Object[])new Object[0]).b;
                        v16[1] = var15_11;
                        v16[0] = var4_3;
                        v8.C.m(v16);
                    }
                    v14 = var9_6;
                }
                if (v14 != null) continue;
            }
            if (var2_2 > 0L) break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (RenderHelper)var1_1[0];
                    var5_3 = (Long)var1_1[1];
                    var4_4 = (BlockPos)var1_1[2];
                    var3_5 = ((Float)var1_1[3]).floatValue();
                    v0 = var5_3 = Nuker.bb ^ var5_3;
                    var7_6 = v0 ^ 89495852778231L;
                    var9_7 = v0 ^ 131158240741385L;
                    var11_8 = ZkmStringPool.a("r", (long)-7909767822797516779L, (long)var5_3);
                    
                    v1 = var3_5;
                
                    {
                        if (!(v1 > 1.0f)) break block13;
                    }
                    var3_5 = 1.0f;
                }
                var12_9 = 0.5 * (double)var3_5;
                var14_10 = new AABB((double)var4_4.getX() + 0.5 - var12_9, (double)var4_4.getY() + 0.5 - var12_9, (double)var4_4.getZ() + 0.5 - var12_9, (double)var4_4.getX() + 0.5 + var12_9, (double)var4_4.getY() + 0.5 + var12_9, (double)var4_4.getZ() + 0.5 + var12_9);
                
                v4 = this;
            
                {
                    if (!v4.D.a().booleanValue()) ** GOTO lbl60
                }
                v7 = var16_11 = this.B.a((Object[])new Object[0]).b;
                if (var5_3 <= 0L) break block15;
                if (!(v7 instanceof ISO88591CryptoHelper2)) ** GOTO lbl60
                v7 = var16_11;
            }
            var15_12 = (ISO88591CryptoHelper2)v7;
            
            v8 = this;
            if (var5_3 >= 0L) {
                v9 = new Object[2];
                v9[1] = var9_7;
                v9[0] = Float.valueOf(var3_5);
                v10 = new Object[9];
                v10[8] = 0;
                v10[7] = Float.valueOf(0.0f);
                v10[6] = LinesTrianglesMode2.Full;
                v10[5] = var7_6;
                v10[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
                v10[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
                v10[2] = var15_12.b(v9);
                v10[1] = var14_10;
                v10[0] = var2_2;
                v8.C.m(v10);
                return;
            }
            break block14;
lbl60:
            // 2 sources

            v8 = this;
        
        }
        v12 = new Object[9];
        v12[8] = 0;
        v12[7] = Float.valueOf(0.0f);
        v12[6] = LinesTrianglesMode2.Full;
        v12[5] = var7_6;
        v12[4] = Float.valueOf(this.B.a((Object[])new Object[0]).d);
        v12[3] = Float.valueOf(this.B.a((Object[])new Object[0]).c);
        v12[2] = this.B.a((Object[])new Object[0]).b;
        v12[1] = var14_10;
        v12[0] = var2_2;
        v8.C.m(v12);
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
            long l2 = l ^ 0x3FC29E7F1737L;
            this.aj = true;
            this.ak = 0;
            this.al = 0;
            this.at = 0;
            this.au = null;
            CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l);
            this.ax = -1;
            this.av.clear();
            this.ay.clear();
            this.aA = null;
            this.aB = -1;
            this.aC = null;
            this.aD = null;
            this.aF = null;
            this.aE = null;
            this.aJ = false;
            this.aK = null;
            this.aL = null;
            this.aM = null;
            this.aI = false;
            this.aG.clear();
            this.aH = null;
            CallSite callSite2 = callSite;
            
            this.an = null;
            this.ao = null;
            this.ap = null;
            this.aq.clear();
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-435995125052476688L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            this.ar = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-312927807585858431L, (long)l);
            this.as = (WhitelistBlacklistMode)this.ad.a();
            if (callSite2 != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-366239117869447074L, (long)l) == false ? 1 : 0) != 0, (long)-357260760015832693L, (long)l);
            }
        }
    }

    @Override
    public void l() {
        long l = bb ^ 0x26EB32F1F880L;
        long l2 = l ^ 0x84CE8AFE460L;
        this.av.clear();
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.aw.a(objectArray);
        this.ax = -1;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.az.a(objectArray2);
        this.aA = null;
        this.aB = -1;
        this.ay.clear();
        Nuker.l.options.keyAttack.setDown(false);
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aE = null;
        this.aJ = false;
        CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l);
        
        this.aK = null;
        this.aL = null;
        this.aM = null;
        this.aI = false;
        this.aG.clear();
        this.aH = null;
        this.an = null;
        this.ao = null;
        this.ap = null;
        this.aq.clear();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)550931978543238310L, (long)l);
        this.ar = null;
        this.as = null;
        if (ZkmStringPool.a("r", (long)397224462157667851L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)"qMUlU", (long)520403978244595505L, (long)l);
        }
    
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=17)
    public void a(ClientComponent5 var1_1) {
        block211: {
            block210: {
                block209: {
                    block216: {
                        block207: {
                            block215: {
                                block206: {
                                    block203: {
                                        block204: {
                                            block205: {
                                                block202: {
                                                    block201: {
                                                        block214: {
                                                            block200: {
                                                                block198: {
                                                                    block199: {
                                                                        block196: {
                                                                            block197: {
                                                                                block193: {
                                                                                    block195: {
                                                                                        block194: {
                                                                                            block191: {
                                                                                                block192: {
                                                                                                    block190: {
                                                                                                        block189: {
                                                                                                            block213: {
                                                                                                                block188: {
                                                                                                                    block212: {
                                                                                                                        block187: {
                                                                                                                            block186: {
                                                                                                                                v0 = var2_2 = Nuker.bb ^ 136610598488757L;
                                                                                                                                var4_3 = v0 ^ 1414454866435L;
                                                                                                                                var6_4 = v0 ^ 47662318442179L;
                                                                                                                                var8_5 = v0 ^ 19315568082193L;
                                                                                                                                var10_6 = v0 ^ 61514450833931L;
                                                                                                                                var12_7 = v0 ^ 21921564387479L;
                                                                                                                                var14_8 = v0 ^ 49685417771948L;
                                                                                                                                var16_9 = v0 ^ 118382912362170L;
                                                                                                                                var18_10 = v0 ^ 96941517592039L;
                                                                                                                                var20_11 = v0 ^ 3093842277073L;
                                                                                                                                var22_12 = v0 ^ 35320832990036L;
                                                                                                                                var24_13 = v0 ^ 136257540939587L;
                                                                                                                                var26_14 = v0 ^ 136316135215998L;
                                                                                                                                var28_15 = v0 ^ 7184018933998L;
                                                                                                                                var30_16 = v0 ^ 85561230887327L;
                                                                                                                                var32_17 = v0 ^ 36617025718581L;
                                                                                                                                var34_18 = v0 ^ 101370994266149L;
                                                                                                                                var36_19 = v0 ^ 26300827679438L;
                                                                                                                                v1 = ZkmStringPool.a("r", (long)-827304651840702805L, (long)var2_2);
                                                                                                                                v2 = new Object[1];
                                                                                                                                v2[0] = var18_10;
                                                                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-612041180260444584L, (long)var2_2);
                                                                                                                                var38_20 = v1;
                                                                                                                                
                                                                                                                                v3 = new Object[1];
                                                                                                                                v3[0] = var22_12;
                                                                                                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-591275518300798750L, (long)var2_2) != CreativeGhostMode.Ghost) break block186;
                                                                                                                            
                                                                                                                                v6 = new Object[1];
                                                                                                                                v6[0] = var10_6;
                                                                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-827100104386259725L, (long)var2_2);
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            
                                                                                                                            v7 = new Object[1];
                                                                                                                            v7[0] = var22_12;
                                                                                                                            v8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-591275518300798750L, (long)var2_2);
                                                                                                                            v9 = CreativeGhostMode.Creative;
                                                                                                                        
                                                                                                                            if (v8 == v9) {
                                                                                                                                v11 = new Object[2];
                                                                                                                                v11[1] = var26_14;
                                                                                                                                v11[0] = var1_1;
                                                                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-705442014346586710L, (long)var2_2);
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            
                                                                                                                            v12 = var1_1;
                                                                                                                            v13 = (NCPGrimMode4)this.J.a();
                                                                                                                            if (!this.L.a().booleanValue()) break block187;
                                                                                                                        
                                                                                                                            
                                                                                                                            if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2) != false) break block187;
                                                                                                                        
                                                                                                                            v17 = true;
                                                                                                                            break block212;
                                                                                                                        }
                                                                                                                        v17 = false;
                                                                                                                    }
                                                                                                                    
                                                                                                                    v18 = new Object[3];
                                                                                                                    v18[2] = v17;
                                                                                                                    v18[1] = var4_3;
                                                                                                                    v18[0] = v13;
                                                                                                                    if (v12.b(v18)) {
                                                                                                                        return;
                                                                                                                    }
                                                                                                                
                                                                                                                    
                                                                                                                    
                                                                                                                    if (!this.K.a().booleanValue()) break block188;
                                                                                                                
                                                                                                                    v21 = ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2);
                                                                                                                
                                                                                                                    
                                                                                                                    if (v21 != false) break block188;
                                                                                                                
                                                                                                                    v24 = true;
                                                                                                                    break block213;
                                                                                                                }
                                                                                                                v24 = false;
                                                                                                            }
                                                                                                            
                                                                                                            v25 = new Object[2];
                                                                                                            v25[1] = var24_13;
                                                                                                            v25[0] = v24;
                                                                                                            if (ZkmStringPool.a("r", (Object)v25, (long)-800906815423551130L, (long)var2_2) != false) {
                                                                                                                return;
                                                                                                            }
                                                                                                        
                                                                                                            
                                                                                                            if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2) == false) break block189;
                                                                                                            break block190;
                                                                                                        
                                                                                                        }
                                                                                                        
                                                                                                        
                                                                                                        if (this.ak <= 0) break block191;
                                                                                                    
                                                                                                        --this.ak;
                                                                                                        return;
                                                                                                    
                                                                                                    }
                                                                                                    
                                                                                                    v30 = this;
                                                                                                    ** GOTO lbl151
                                                                                                
                                                                                                    
                                                                                                    v34 = this.at;
                                                                                                
                                                                                                }
                                                                                                
                                                                                                v37 = new Object[1];
                                                                                                v37[0] = var14_8;
                                                                                                if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)v37, (long)-805419159126417266L, (long)var2_2) != false) {
                                                                                                    return;
                                                                                                }
                                                                                            
                                                                                                this.aT.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((Nuker)this));
                                                                                                
                                                                                                if (!this.aT.isEmpty()) {
                                                                                                    return;
                                                                                                }
                                                                                            
                                                                                            }
                                                                                            var39_22 = Nuker.l.player.getBlockX();
                                                                                            var40_24 = Nuker.l.player.getBlockY();
                                                                                            var41_25 = Nuker.l.player.getBlockZ();
                                                                                            var42_26 = ClientComponent102.a(new Object[]{Nuker.l.player});
                                                                                            var43_27 = (int)Math.ceil(this.M.a(new Object[0])) + 1;
                                                                                            var44_28 = new ArrayList<Object>();
                                                                                            v40 = this.an;
                                                                                            break block193;
                                                                                            if (v34 > 0) {
                                                                                            }
                                                                                            break block194;
                                                                                            --this.at;
                                                                                            return;
                                                                                        }
                                                                                        
                                                                                        v41 = new Object[2];
                                                                                        v41[1] = this.au;
                                                                                        v41[0] = var6_4;
                                                                                        v42 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)-600144874679213531L, (long)var2_2);
                                                                                    
                                                                                        if (v42 != false) {
                                                                                            v44 = new Object[1];
                                                                                            v44[0] = var32_17;
                                                                                            v45 = new Object[4];
                                                                                            v45[3] = (double)this.M.a(new Object[0]);
                                                                                            v45[2] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-705336922675514776L, (long)var2_2);
                                                                                            v45[1] = this.au;
                                                                                            v45[0] = var30_16;
                                                                                            var39_21 = ClientComponent129.a(v45);
                                                                                            
                                                                                            if (var39_21 == null) break block195;
                                                                                        
                                                                                            v47 = new Object[6];
                                                                                            v47[5] = true;
                                                                                            v47[4] = Float.valueOf(0.0f);
                                                                                            v47[3] = var12_7;
                                                                                            v47[2] = 0;
                                                                                            v47[1] = var39_21;
                                                                                            v47[0] = this.au;
                                                                                            var40_23 = ModuleState31.a(v47);
                                                                                            ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)var40_23, (long)-714004309418982074L, (long)var2_2);
                                                                                            this.aT.put(this.au, System.currentTimeMillis());
                                                                                        }
                                                                                    }
                                                                                    this.au = null;
                                                                                    return;
                                                                                }
                                                                                
                                                                                if (v40 == null) break block196;
                                                                                ** GOTO lbl246
                                                                            
                                                                                var44_28.add(this.an);
                                                                                break block196;
                                                                            }
                                                                            v55 = new Object[2];
                                                                            v55[1] = var28_15;
                                                                            v55[0] = "Sticky target " + this.an.toShortString() + " no longer valid, rescanning";
                                                                            ZkmStringPool.a("r", (Object)v55, (long)-638303937471130164L, (long)var2_2);
                                                                            this.an = null;
                                                                        }
                                                                        
                                                                        v56 = this.an;
                                                                    
                                                                        
                                                                        if (v56 != null) break block198;
                                                                        v58 = this;
                                                                        ** GOTO lbl297
                                                                    
                                                                        this.aq.removeIf((Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$1(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)Z)((Nuker)this));
                                                                        var44_28.addAll(this.aq);
                                                                        break block198;
                                                                    }
                                                                    block168: for (var45_29 = var39_22 - var43_27; var45_29 <= var39_22 + var43_27; ++var45_29) {
                                                                        var46_30 = var41_25 - var43_27;
                                                                        while (true) {
                                                                            if (var46_30 > var41_25 + var43_27) continue block168;
                                                                            for (var47_31 = Math.max(Nuker.l.level.getMinY(), var40_24 - var43_27); var47_31 <= var40_24 + var43_27; ++var47_31) {
                                                                                var48_32 = new BlockPos(var45_29, var47_31, var46_30);
                                                                                
                                                                                v62 = new Object[2];
                                                                                v62[1] = var48_32;
                                                                                v62[0] = var6_4;
                                                                                v63 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v62, (long)-600144874679213531L, (long)var2_2);
                                                                            
                                                                                
                                                                                if (v63 == false) continue;
                                                                                var44_28.add(var48_32);
                                                                                continue;
                                                                            
                                                                            }
                                                                            ++var46_30;
                                                                        }
                                                                    }
                                                                }
                                                                
                                                                if (this.ac.a() != ClosestFurthestMode.Highest) break block200;
                                                            
                                                                var44_28.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotate$2(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)()));
                                                                break block214;
                                                            }
                                                            
                                                            if (this.ac.a() != ClosestFurthestMode.Random) {
                                                                var60_33 = var42_26;
                                                                var59_34 = this;
                                                                var44_28.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotate$3(net.minecraft.world.phys.Vec3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((Nuker)var59_34, (Vec3)var60_33)));
                                                            }
                                                        
                                                        }
                                                        
                                                        if (!var44_28.isEmpty()) break block201;
                                                        break block202;
                                                    
                                                    }
                                                    this.al = 0;
                                                    
                                                    if (this.aj) break block203;
                                                    break block204;
                                                
                                                }
                                                
                                                v72 = new Object[2];
                                                v72[1] = var28_15;
                                                v72[0] = "No valid blocks in range (range/Flatten/Filter rejected all)";
                                                ZkmStringPool.a("r", (Object)v72, (long)-638303937471130164L, (long)var2_2);
                                                v73 = this.al;
                                                v74 = v73;
                                                this.al = v73 + 1;
                                                ** GOTO lbl387
                                            
                                                this.aj = true;
                                            }
                                            
                                            if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2) != false) return;
                                            v78 = this;
                                            ** GOTO lbl404
                                        
                                            
                                            
                                            if (this.ah.a() == false) return;
                                        
                                            v83 = this;
                                        
                                            v85 = new Object[2];
                                            v85[1] = var34_18;
                                            v85[0] = var1_1;
                                            ZkmStringPool.a("\u00fd", (Object)v83, (Object)v85, (long)-854212843635344187L, (long)var2_2);
                                            return;
                                        }
                                        
                                        v86 = this.am.equals(var44_28.get(0));
                                        ** GOTO lbl429
                                    
                                        if (v91 > 0) {
                                            return;
                                        }
                                    }
                                    var45_29 = 0;
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2) == false) break block206;
                                
                                    v94 = new Object[1];
                                    v94[0] = var8_5;
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)v94, (long)-846964931632095062L, (long)var2_2) == false) break block206;
                                
                                    v96 = 1;
                                    break block215;
                                }
                                v96 = 0;
                            }
                            var46_30 = v96;
                            
                            if (var46_30 == 0) break block207;
                        
                            v98 = 2;
                            break block216;
                        }
                        v98 = 1;
                    }
                    var47_31 = v98;
                    var48_32 = var44_28.iterator();
                    while (var48_32.hasNext() != false) {
                        block208: {
                            var49_35 = (BlockPos)var48_32.next();
                            
                            if (var45_29 >= var47_31) {
                                return;
                            }
                        
                            v100 = new Object[1];
                            v100[0] = var32_17;
                            v101 = new Object[4];
                            v101[3] = (double)this.M.a(new Object[0]);
                            v101[2] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v100, (long)-705336922675514776L, (long)var2_2);
                            v101[1] = var49_35;
                            v101[0] = var30_16;
                            var50_36 = ClientComponent129.a(v101);
                            
                            if (var50_36 != null) break block208;
                        
                            var56_40 = this.M.a(new Object[0]);
                            var57_41 = this.N.a();
                            var58_42 = var49_35.toShortString();
                            v103 = new Object[2];
                            v103[1] = var28_15;
                            v103[0] = "Candidate " + var58_42 + " has no reachable face (RayCast=" + var57_41 + ", Range=" + var56_40 + ")";
                            ZkmStringPool.a("r", (Object)v103, (long)-638303937471130164L, (long)var2_2);
                            continue;
                        }
                        var51_37 = new Vec3((double)var49_35.getX() + 0.5 + (double)var50_36.getUnitVec3i().getX() * 0.5, (double)var49_35.getY() + 0.5 + (double)var50_36.getUnitVec3i().getY() * 0.5, (double)var49_35.getZ() + 0.5 + (double)var50_36.getUnitVec3i().getZ() * 0.5);
                        v104 = new Object[2];
                        v104[1] = var16_9;
                        v104[0] = var51_37;
                        var52_38 = ClientComponent102.a(v104);
                        
                        this.ao = null;
                        this.aj = false;
                        if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-780587901420315465L, (long)var2_2) == false) break block209;
                        ** GOTO lbl539
                    
                        if (v108 != 0) ** GOTO lbl558
                        v109 = new Object[6];
                        v109[5] = true;
                        v109[4] = Float.valueOf(0.0f);
                        v109[3] = var12_7;
                        v109[2] = 0;
                        v109[1] = var50_36;
                        v109[0] = var49_35;
                        var53_39 = ModuleState31.a(v109);
                        
                        ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)var53_39, (long)-714004309418982074L, (long)var2_2);
                        this.am.set((Vec3i)var49_35);
                        this.aT.put(var49_35, System.currentTimeMillis());
                        continue;
lbl558:
                        // 1 sources

                        v110 = var45_29++;
                    
                        
                        if (v110 != 1) continue;
                        this.au = var49_35;
                        this.at = this.aa.a(new Object[0]);
                    
                    }
                    return;
                }
                
                
                if (this.ad.a() == WhitelistBlacklistMode.CropFarmer) {
                }
                ** GOTO lbl-1000
            
                v115 = this;
            
                if (v115.ah.a().booleanValue()) {
                    v117 = new Object[2];
                    v117[1] = var36_19;
                    v117[0] = Nuker.l.level.getBlockState(var49_35).getBlock();
                    var53_39 = ZkmStringPool.a("r", (Object)v117, (long)-580909318558280877L, (long)var2_2);
                } else lbl-1000:
                // 2 sources

                {
                    var53_39 = null;
                }
                
                v118 = this.X.a() != SilentAltMode2.Off;
            
                var54_43 = v118;
                
                
                if (var54_43) {
                }
                ** GOTO lbl616
            
                v121 = new Object[3];
                v121[2] = var20_11;
                v121[1] = (SilentAltMode2)this.X.a();
                v121[0] = var49_35;
                this.ax = ClientComponent123.a(v121);
            
                
                break block210;
lbl616:
                // 1 sources

                this.ax = -1;
            
            }
            var55_44 = var54_43;
            
            var64_45 = var53_39;
            var63_46 = var55_44;
            var62_47 = var49_35;
            var61_48 = this;
            this.ao = new BooleanState3((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onRotate$4(net.minecraft.core.BlockPos boolean net.minecraft.world.item.Item ), ()V)((Nuker)var61_48, (BlockPos)var62_47, (boolean)var63_46, (Item)var64_45), var52_38[0], var52_38[1], this.L.a());
            if (!this.ao.a) break block211;
        
            var1_1.e = this.ao.c;
            var1_1.f = this.ao.d;
            var1_1.a(new Object[0]);
        }
        this.am.set((Vec3i)var49_35);
        
        this.an = var49_35;
        v126 = new Object[2];
        v126[1] = var28_15;
        v126[0] = "Mining " + var49_35.toShortString() + " face=" + String.valueOf(var50_36);
        ZkmStringPool.a("r", (Object)v126, (long)-638303937471130164L, (long)var2_2);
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
    public void a(ClientComponent8 var1_1) {
        block51: {
            block49: {
                block50: {
                    block47: {
                        block48: {
                            block46: {
                                v0 = var2_2 = Nuker.bb ^ 9325908001398L;
                                var4_3 = v0 ^ 92752988148631L;
                                var6_4 = v0 ^ 42728502140566L;
                                var8_5 = v0 ^ 63380217988103L;
                                var10_6 = v0 ^ 3221596897452L;
                                var12_7 = v0 ^ 25372664753547L;
                                var14_8 = v0 ^ 74808447503905L;
                                var16_9 = ZkmStringPool.a("r", (long)-268062545139679640L, (long)var2_2);
                                
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-69759305396074463L, (long)var2_2) != CreativeGhostMode.Ghost) break block46;
                            
                                {
                                    if (var1_1.b != SequentialVanillaMode.Vanilla) return;
                                }
                                v4 = new Object[2];
                                v4[1] = var1_1;
                                v4[0] = var10_6;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-112294110770224420L, (long)var2_2);
                                return;
                            }
                            
                            if (var1_1.b == SequentialVanillaMode.Vanilla) {
                                return;
                            }
                        
                            
                            v6 = this;
                            if (var16_9 == null) break block47;
                        
                            {
                                v9 = new Object[1];
                                v9[0] = var4_3;
                                if (ZkmStringPool.a("\u00fd", (Object)v6, (Object)v9, (long)-69759305396074463L, (long)var2_2) != CreativeGhostMode.Creative) break block48;
                            }
                            v10 = new Object[1];
                            v10[0] = var12_7;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-115530127882767237L, (long)var2_2);
                            return;
                        }
                        v6 = this;
                    }
                    
                    if (var16_9 == null) break block49;
                
                    {
                        if (v6.ao == null) break block50;
                        ** if (this.ax == -1) goto lbl87
                    }
lbl-1000:
                    // 1 sources

                    {
                        if (this.X.a() != SilentAltMode2.Off) {
                            v17 = new Object[3];
                            v17[2] = this.ax;
                            v17[1] = var8_5;
                            v17[0] = ((SilentAltMode2)this.X.a()).swapMode;
                            this.aw.a(v17);
                        }
                    }
lbl87:
                    // 4 sources

                    this.ao.e.run();
                    v18 = new Object[1];
                    v18[0] = var6_4;
                    this.aw.a(v18);
                    this.ax = -1;
                    this.ao = null;
                }
                v6 = this;
            }
            
            if (v6.aA == null) return;
        
            {
                v23 = var1_1.f(new Object[0]);
                if (var16_9 == null) break block51;
                if (v23 != false) return;
            }
            v24 = new Object[3];
            v24[2] = this.aB;
            v24[1] = var8_5;
            v24[0] = (SilentAltMode)this.ai.a();
            v23 = this.az.a(v24);
        }
        
        if (v23) {
            v25 = new Object[5];
            v25[4] = InteractionHand.MAIN_HAND;
            v25[3] = var14_8;
            v25[2] = this.aA;
            v25[1] = VanillaPacketMode.Packet;
            v25[0] = this;
            var1_1.d(v25);
        }
    
        v27 = new Object[1];
        v27[0] = var6_4;
        this.az.a(v27);
        this.aA = null;
        this.aB = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        block104: {
            block105: {
                block102: {
                    block106: {
                        block93: {
                            block101: {
                                block98: {
                                    block99: {
                                        block100: {
                                            block90: {
                                                block96: {
                                                    block97: {
                                                        block94: {
                                                            block95: {
                                                                block88: {
                                                                    block89: {
                                                                        block87: {
                                                                            var4_2 = (ClientComponent5)var1_1[0];
                                                                            var2_3 = (Long)var1_1[1];
                                                                            v0 = var2_3 = Nuker.bb ^ var2_3;
                                                                            var5_4 = v0 ^ 44915983947901L;
                                                                            var7_5 = v0 ^ 3065446907069L;
                                                                            var9_6 = v0 ^ 72824091884740L;
                                                                            var11_7 = v0 ^ 49773490965287L;
                                                                            var13_8 = v0 ^ 110233617097697L;
                                                                            var15_9 = v0 ^ 9745643561803L;
                                                                            var17_10 = ZkmStringPool.a("r", (long)2232372946181119189L, (long)var2_3);
                                                                            
                                                                            v1 = new Object[3];
                                                                            v1[2] = (boolean)this.L.a();
                                                                            v1[1] = var5_4;
                                                                            v1[0] = (NCPGrimMode4)this.J.a();
                                                                            v2 = var4_2.b(v1);
                                                                            if (var17_10 == null) break block87;
                                                                            if (v2 != 0) {
                                                                                return;
                                                                            }
                                                                        
                                                                            v2 = this.ak;
                                                                        }
                                                                        
                                                                        if (var17_10 == null) break block88;
                                                                    
                                                                        {
                                                                            if (v2 <= 0) break block89;
                                                                        }
                                                                        --this.ak;
                                                                        return;
                                                                    }
                                                                    v2 = Nuker.l.player.getBlockX();
                                                                }
                                                                var18_11 = v2;
                                                                var19_12 = Nuker.l.player.getBlockY();
                                                                var20_13 = Nuker.l.player.getBlockZ();
                                                                var21_14 = ClientComponent102.a(new Object[]{Nuker.l.player});
                                                                var22_15 = (int)Math.ceil(this.M.a(new Object[0])) + 1;
                                                                var23_16 = new ArrayList<BlockPos>();
                                                                var24_17 = var18_11 - var22_15;
                                                                block72: while (true) {
                                                                    v6 = var24_17;
                                                                    block73: while (v6 <= var18_11 + var22_15) {
                                                                        v7 = var20_13 - var22_15;
                                                                        v8 = var17_10;
                                                                        if (var2_3 < 0L) ** GOTO lbl139
                                                                        if (v8 == null) break block90;
                                                                        block74: for (var25_19 = v5257244; var25_19 <= var20_13 + var22_15; ++var25_19) {
                                                                            v6 = Math.max(Nuker.l.level.getMinY(), var19_12 - var22_15);
                                                                            block75: while (var17_10 != null) {
                                                                                var26_23 = v6;
                                                                                while (var26_23 <= var19_12 + var22_15) {
                                                                                    block91: {
                                                                                        block92: {
                                                                                            var27_25 = new BlockPos(var24_17, var26_23, var25_19);
                                                                                            
                                                                                            v9 = var17_10;
                                                                                            if (var2_3 < 0L) break block91;
                                                                                            if (v9 == null) break block92;
                                                                                            v10 = new Object[2];
                                                                                            v10[1] = var27_25;
                                                                                            v10[0] = var7_5;
                                                                                            v11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)2149891552957794395L, (long)var2_3);
                                                                                            if (var2_3 <= 0L) continue block75;
                                                                                        
                                                                                            
                                                                                            if (var2_3 >= 0L && v11 != false) {
                                                                                                var23_16.add(var27_25);
                                                                                            }
                                                                                        
                                                                                            ++var26_23;
                                                                                        }
                                                                                        v9 = var17_10;
                                                                                    }
                                                                                    if (v9 != null) continue;
                                                                                }
                                                                                v14 = var17_10;
                                                                                if (var2_3 < 0L) continue block72;
                                                                                if (v14 != null) continue block74;
                                                                            }
                                                                            continue block73;
                                                                        }
                                                                        {
                                                                            ++var24_17;
                                                                            v14 = var17_10;
                                                                            if (var2_3 < 0L) ** GOTO lbl118
                                                                            if (v14 != null) continue block72;
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                
                                                                v15 = this;
                                                                if (var2_3 < 0L) break block93;
                                                                v16 = v15.ac.a();
                                                                v17 = ClosestFurthestMode.Highest;
                                                                if (var2_3 < 0L || var17_10 == null) break block94;
                                                            
                                                                {
                                                                    if (v16 != v17) break block95;
                                                                    v21 = var23_16;
                                                                    if (var2_3 <= 0L) break block96;
                                                                    v21.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotateCreative$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)()));
                                                                    v14 = var17_10;
lbl118:
                                                                    // 2 sources

                                                                    if (v14 != null) break block97;
                                                                }
                                                            }
                                                            v16 = this.ac.a();
                                                            v17 = ClosestFurthestMode.Random;
                                                        }
                                                        
                                                        if (v16 != v17) {
                                                            var29_26 = var21_14;
                                                            var28_27 = this;
                                                            var23_16.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRotateCreative$1(net.minecraft.world.phys.Vec3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((Nuker)var28_27, (Vec3)var29_26)));
                                                        }
                                                    
                                                    }
                                                    v21 = var23_16;
                                                }
                                                v7 = (int)v21.isEmpty();
                                            }
                                            
                                            if (var2_3 <= 0L) break block98;
                                            v8 = var17_10;
lbl139:
                                            // 2 sources

                                            if (v8 == null) break block98;
                                        
                                            {
                                                if (v7 == 0) break block99;
                                                v27 = this;
                                                v28 = v27;
                                                v29 = v27.al;
                                                if (var17_10 == null) break block100;
                                            }
                                            v28.al = v29 + 1;
                                            if (v29 < this.Y.a(new Object[0])) return;
                                            v28 = this;
                                            v29 = 1;
                                        }
                                        v28.aj = v29;
                                        return;
                                    }
                                    
                                    this.al = 0;
                                    v15 = this;
                                    if (var17_10 == null) break block93;
                                    v7 = (int)v15.aj;
                                
                                }
                                
                                if (v7 != 0) break block101;
                            
                                {
                                    v15 = this;
                                    if (var17_10 == null) break block93;
                                    if (v15.am.equals(var23_16.get(0))) break block101;
                                }
                                this.ak = this.Y.a(new Object[0]);
                                this.aj = false;
                                this.am.set((Vec3i)var23_16.get(0));
                                if (var2_3 >= 0L) {
                                    if (this.ak > 0) {
                                        return;
                                    } else {
                                        ** GOTO lbl202
                                    }
                                }
                                break block106;
                            }
                            v15 = this;
                        }
                        v15.av.clear();
                    }
                    for (BlockPos var25_21 : var23_16) {
                        block103: {
                            
                            
                            v36 = this.av.size();
                            if (var2_3 <= 0L || var2_3 <= 0L || var17_10 == null) break block102;
                        
                        
                            {
                                if (v36 >= this.U.a(new Object[0])) break;
                            }
                            v40 = new Object[2];
                            v40[1] = var25_21;
                            v40[0] = var11_7;
                            var26_23 = (int)ClientComponent129.d(v40);
                            v41 = new Object[1];
                            v41[0] = var15_9;
                            v42 = new Object[4];
                            v42[3] = (double)this.M.a(new Object[0]);
                            v42[2] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v41, (long)2037890233611425814L, (long)var2_3);
                            v42[1] = var25_21;
                            v42[0] = var13_8;
                            var27_25 = ClientComponent129.a(v42);
                            
                            if (var2_3 < 0L) break block103;
                        
                            {
                                if (var27_25 == null) continue;
                            }
                            this.av.add(new DataRecord9(var25_21, (Direction)var27_25));
                            this.am.set((Vec3i)var25_21);
                        }
                        
                        v45 = var26_23;
                    
                        if (v45 != 0 || this.V.a().booleanValue()) continue;
                    }
                    
                    v48 = this;
                    if (var17_10 == null) break block104;
                    v36 = v48.av.isEmpty();
                
                }
                
                if (v36 != 0) break block105;
            
                {
                    v48 = this;
                    if (var17_10 == null) break block104;
                }
                if (v48.L.a().booleanValue()) {
                    var24_18 = (DataRecord9)this.av.get(0);
                    var25_22 = new Vec3((double)var24_18.bo.getX() + 0.5 + (double)var24_18.a.getUnitVec3i().getX() * 0.5, (double)var24_18.bo.getY() + 0.5 + (double)var24_18.a.getUnitVec3i().getY() * 0.5, (double)var24_18.bo.getZ() + 0.5 + (double)var24_18.a.getUnitVec3i().getZ() * 0.5);
                    v52 = new Object[2];
                    v52[1] = var9_6;
                    v52[0] = var25_22;
                    var26_24 = ClientComponent102.a(v52);
                    var4_2.e = var26_24[0];
                    var4_2.f = var26_24[1];
                    var4_2.a(new Object[0]);
                }
            }
            v48 = this;
        }
        v48.aj = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block39: {
            block40: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = Nuker.bb ^ var2_2;
                var4_3 = v0 ^ 127482978186697L;
                var6_4 = v0 ^ 18075214157181L;
                var8_5 = v0 ^ 138290375365117L;
                var11_6 = this.av.iterator();
                var10_7 = ZkmStringPool.a("r", (long)7551661297481689827L, (long)var2_2);
                while (var11_6.hasNext()) {
                    block44: {
                        block45: {
                            block43: {
                                block42: {
                                    block46: {
                                        block41: {
                                            var12_8 = (DataRecord9)var11_6.next();
                                            
                                            if (var2_2 < 0L) break block39;
                                            v1 = this;
                                            if (var10_7 == null) break block40;
                                        
                                            {
                                                if (!v1.V.a().booleanValue()) break block41;
                                            }
                                            v6 = new Object[2];
                                            v6[1] = 2;
                                            v6[0] = var4_3;
                                            v7 = PacketHelper10.b(v6);
                                            v8 = var10_7;
                                            if (var2_2 <= 0L) ** GOTO lbl44
                                            if (v8 != null) {
                                                if (!v7 && var2_2 >= 0L) break;
                                            }
                                            break block46;
                                        }
                                        v7 = this.V.a();
                                    }
                                    
                                    v8 = var10_7;
lbl44:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v8 == null) break block42;
                                    }
                                    ** GOTO lbl61
                                
                                    {
                                        if (!v7) break block43;
                                    }
                                    Nuker.l.getConnection().send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, var12_8.bo, var12_8.a));
                                    Nuker.l.getConnection().send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, var12_8.bo, var12_8.a));
                                    v7 = this.W.a();
                                }
                                
                                if (var2_2 < 0L) break block44;
                                v8 = var10_7;
lbl61:
                                // 2 sources

                                if (v8 == null) break block44;
                            
                                {
                                    ** if (!v7) goto lbl-1000
                                }
lbl-1000:
                                // 1 sources

                                {
                                    Nuker.l.player.swing(InteractionHand.MAIN_HAND);
                                    if (var2_2 >= 0L) {
                                        // empty if block
                                    }
                                }
lbl-1000:
                                // 3 sources

                                {
                                    break block45;
                                }
                            }
                            v14 = new Object[1];
                            v14[0] = var6_4;
                            v15 = new Object[4];
                            v15[3] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)7673591652832964128L, (long)var2_2);
                            v15[2] = (double)this.M.a(new Object[0]);
                            v15[1] = var8_5;
                            v15[0] = var12_8.bo;
                            ClientComponent129.a(v15);
                        }
                        
                        v7 = this.A.a();
                    
                    }
                    
                    if (!v7) continue;
                    this.aT.put(var12_8.bo, System.currentTimeMillis());
                
                }
                if (var2_2 < 0L) break block39;
                v1 = this;
            }
            v1.av.clear();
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
    private void a(BlockHelper3 var1_1) {
        block46: {
            block45: {
                v0 = var2_2 = Nuker.bb ^ 32994593774287L;
                var4_3 = v0 ^ 47426944185837L;
                var6_4 = v0 ^ 110731468806292L;
                var8_5 = v0 ^ 63874510407069L;
                var10_6 = v0 ^ 98561303288360L;
                var12_7 = ZkmStringPool.a("r", (long)7277448594581956305L, (long)var2_2);
                
                if (this.ad.a() != WhitelistBlacklistMode.Vein) return;
            
                {
                    if (Nuker.l.level == null) return;
                }
                
                if (Nuker.l.player == null) {
                    return;
                }
            
                v5 = new Object[1];
                v5[0] = var8_5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)7492852846460847650L, (long)var2_2);
                var13_8 = var1_1.a(new Object[0]).immutable();
                
                v6 = this;
            
                {
                    v9 = new Object[2];
                    v9[1] = var1_1.a(new Object[0]);
                    v9[0] = var10_6;
                    if (ZkmStringPool.a("\u00fd", (Object)v6, (Object)v9, (long)7457245551404982182L, (long)var2_2) != false) break block45;
                }
                this.ap = null;
                this.aq.clear();
                return;
            }
            
            
            if (this.ap != var1_1.a(new Object[0]).getBlock()) break block46;
        
        
            {
                v14 = this.aq;
                if (!v14.remove(var13_8)) break block46;
                return;
            }
        }
        this.ap = var1_1.a(new Object[0]).getBlock();
        this.aq.clear();
        this.an = null;
        this.ao = null;
        this.au = null;
        var14_9 = new ArrayDeque<BlockPos>();
        var15_10 = new HashSet<BlockPos>();
        var14_9.add(var13_8);
        block39: while (true) {
            if (var14_9.isEmpty()) {
                this.aq.remove(var13_8);
                v15 = new Object[2];
                v15[1] = var6_4;
                v15[0] = "Captured " + this.aq.size() + " connected " + (String)ZkmStringPool.a("\u00fd", (Object)this.ap.getName(), (long)6927671901070125975L, (long)var2_2) + " block(s)";
                ZkmStringPool.a("r", (Object)v15, (long)7448438999115646390L, (long)var2_2);
                return;
            }
            var16_11 = (BlockPos)var14_9.removeFirst();
            
            
            v16 = var15_10.add(var16_11);
        
            if (!v16) continue;
        
            v19 = new Object[3];
            v19[2] = (double)this.M.a(new Object[0]);
            v19[1] = var4_3;
            v19[0] = var16_11;
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)7360673422617350360L, (long)var2_2) == false) continue;
        
            
            v21 = Nuker.l.level.hasChunkAt(var16_11);
        
            if (!v21) continue;
            
            if (Nuker.l.level.getBlockState(var16_11).getBlock() != this.ap) {
                continue;
            }
        
            this.aq.add(var16_11.immutable());
            var17_12 = Direction.values();
            var18_13 = var17_12.length;
            var19_14 = 0;
            while (true) {
                if (var19_14 < var18_13) ** break;
                continue block39;
                var20_15 = var17_12[var19_14];
                var21_16 = var16_11.relative(var20_15);
                
                v24 = var15_10.contains(var21_16);
            
                
                if (!v24) {
                    var14_9.addLast(var21_16);
                }
            
                ++var19_14;
            }
            break;
        }
    }

    private CreativeGhostMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x6F0F8EBF7E0L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)1713130208547308231L, (long)l) != false) {
            return CreativeGhostMode.Ghost;
        }
    
        return (CreativeGhostMode)this.z.a();
    }

    private boolean d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0xC54BA6488C1L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7232343700882019191L, (long)l) == CreativeGhostMode.Normal;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e() {
        Object object;
        long l;
        block7: {
            l = bb ^ 0xA317AC3C5F2L;
            long l2 = l ^ 0x56119D45D413L;
            CallSite callSite = ZkmStringPool.a("r", (long)4306466826976524780L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4074675752585007013L, (long)l);
            if (callSite == null) break block7;
        
            {
                if (object != CreativeGhostMode.Ghost) return false;
            }
            object = this.ad.a();
        }
        
        if (object != WhitelistBlacklistMode.Bed) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        WhitelistBlacklistMode whitelistBlacklistMode;
        CallSite callSite;
        long l;
        block8: {
            l = (Long)objectArray[0];
            long l2 = (l = bb ^ l) ^ 0x2A5F268DB7B3L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6569718644445703173L, (long)l);
            CallSite callSite2 = ZkmStringPool.a("r", (long)6369172400436157004L, (long)l);
            whitelistBlacklistMode = (WhitelistBlacklistMode)this.ad.a();
            
            if (callSite2 == null) return;
        
            {
                if (callSite != this.ar) break block8;
                if (l <= 0L) return;
                if (whitelistBlacklistMode != this.as) break block8;
                return;
            }
        }
        Nuker.l.options.keyAttack.setDown(false);
        this.an = null;
        this.ao = null;
        this.au = null;
        this.av.clear();
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aG.clear();
        this.ap = null;
        this.aq.clear();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6446653431515140724L, (long)l);
        this.aj = true;
        this.ak = 0;
        this.ar = callSite;
        this.as = whitelistBlacklistMode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] var1_1) {
        block52: {
            block50: {
                block51: {
                    block49: {
                        block53: {
                            block48: {
                                var3_2 = (Long)var1_1[0];
                                var2_3 = (BlockPos)var1_1[1];
                                var5_4 = (var3_2 = Nuker.bb ^ var3_2) ^ 3723639994698L;
                                var7_5 = ZkmStringPool.a("r", (long)-2982806063527979851L, (long)var3_2);
                                
                                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2939469513087320407L, (long)var3_2);
                                if (var7_5 == null) return (boolean)v0 /* !! */ ;
                            
                                {
                                    if (v0 /* !! */  == false) break block48;
                                    v0 /* !! */  = (CallSite)this.T.a();
                                }
                                if (var3_2 < 0L) return (boolean)v0 /* !! */ ;
                                if (v0 /* !! */  != false && (var3_2 < 0L || var2_3 != null)) break block53;
                            }
                            v0 /* !! */  = (CallSite)false;
                            return (boolean)v0 /* !! */ ;
                        }
                        
                        v6 = this;
                        if (var3_2 < 0L) break block49;
                    
                        {
                            v9 = new Object[1];
                            v9[0] = var5_4;
                            if (ZkmStringPool.a("\u00fd", (Object)v6, (Object)v9, (long)-3038384448220241156L, (long)var3_2) != CreativeGhostMode.Ghost) break block50;
                        }
                        v6 = this;
                    }
                    
                    v10 = v6.aJ;
                    v11 = var7_5;
                    if (var3_2 > 0L) {
                        if (v11 == null) break block51;
                    }
                    ** GOTO lbl65
                
                    {
                        if (v10 != false) return false;
                    }
                    v10 = var2_3.equals((Object)this.aC);
                }
                
                v11 = var7_5;
lbl65:
                // 2 sources

                if (v11 == null) return v10;
                if (v10 == false) return false;
                return true;
            
            }
            
            v15 = var2_3.equals((Object)this.an);
        
            {
                if (v15 != false) return true;
                if (!var2_3.equals((Object)this.au)) break block52;
            }
            return true;
        }
        var8_6 = this.av.iterator();
        do {
            if (!var8_6.hasNext()) {
                return false;
            }
            var9_7 = (DataRecord9)var8_6.next();
            
            v19 = var2_3.equals((Object)ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-3045036456460186404L, (long)var3_2));
            v20 = var7_5;
            if (var3_2 >= 0L) {
                if (v20 == null) return v19;
            }
            ** GOTO lbl104
        
            {
                v20 = var7_5;
lbl104:
                // 2 sources

                if (v20 == null) return v19;
            }
        } while (!v19);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] var1_1) {
        block220: {
            block219: {
                block214: {
                    block223: {
                        block218: {
                            block217: {
                                block216: {
                                    block215: {
                                        block222: {
                                            block213: {
                                                block211: {
                                                    block212: {
                                                        block221: {
                                                            block210: {
                                                                block208: {
                                                                    block207: {
                                                                        block206: {
                                                                            block205: {
                                                                                var2_2 = (Long)var1_1[0];
                                                                                v0 = var2_2 = Nuker.bb ^ var2_2;
                                                                                var4_3 = v0 ^ 86592361545160L;
                                                                                var6_4 = v0 ^ 130029249785691L;
                                                                                var8_5 = v0 ^ 108923820041189L;
                                                                                var10_6 = v0 ^ 46073087232469L;
                                                                                var12_7 = v0 ^ 44294597141140L;
                                                                                var14_8 = v0 ^ 125841568813509L;
                                                                                var16_9 = v0 ^ 57117764970741L;
                                                                                var18_10 = ZkmStringPool.a("r", (long)-6949134124049375840L, (long)var2_2);
                                                                                
                                                                                v1 = this;
                                                                            
                                                                                {
                                                                                    if (ZkmStringPool.a("\u00fd", (Object)v1, (long)-7169984944949914756L, (long)var2_2) == false) break block205;
                                                                                }
                                                                                v4 = new Object[1];
                                                                                v4[0] = var6_4;
                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6990278547960477769L, (long)var2_2);
                                                                                return;
                                                                            }
                                                                            var19_11 = Nuker.l.player.getEyePosition();
                                                                            
                                                                            v5 = this.aG.isEmpty();
                                                                        
                                                                            {
                                                                                if (v5) break block206;
                                                                                ** if (this.aH != null && !(this.aH.distanceToSqr((Vec3)var19_11) > 0.01)) goto lbl57
                                                                            }
lbl-1000:
                                                                            // 1 sources

                                                                            {
                                                                                v12 = new Object[2];
                                                                                v12[1] = var8_5;
                                                                                v12[0] = "View moved, clearing " + this.aG.size() + " occluded target(s) for re-evaluation";
                                                                                ZkmStringPool.a("r", (Object)v12, (long)-7192481241794298169L, (long)var2_2);
                                                                                this.aG.clear();
                                                                            }
                                                                        }
                                                                        this.aH = var19_11;
                                                                        
                                                                        
                                                                        if (this.ak <= 0) break block207;
                                                                    
                                                                        v14 = this.ak--;
                                                                    
                                                                        v16 = new Object[2];
                                                                        v16[1] = var8_5;
                                                                        v16[0] = "Gated by Interval setting (" + v14 + " ticks left)";
                                                                        ZkmStringPool.a("r", (Object)v16, (long)-7192481241794298169L, (long)var2_2);
                                                                        return;
                                                                    }
                                                                    v17 = new Object[1];
                                                                    v17[0] = var10_6;
                                                                    var20_12 = ZkmStringPool.a("r", (Object)v17, (long)-7201662903226799026L, (long)var2_2);
                                                                    
                                                                    v18 = this;
                                                                
                                                                    {
                                                                        if (v18.aC == null) break block208;
                                                                        if (this.aJ) break block208;
                                                                    }
                                                                    v31 = new Object[2];
                                                                    v31[1] = this.aC;
                                                                    v31[0] = var4_3;
                                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v31, (long)-7160513456909252306L, (long)var2_2) == false) {
                                                                        block209: {
                                                                            v32 = new Object[2];
                                                                            v32[1] = var8_5;
                                                                            v32[0] = "Ghost target " + this.aC.toShortString() + " no longer valid, clearing";
                                                                            ZkmStringPool.a("r", (Object)v32, (long)-7192481241794298169L, (long)var2_2);
                                                                            Nuker.l.options.keyAttack.setDown(false);
                                                                            this.aG.clear();
                                                                            if (this.ah.a().booleanValue() && this.aM != null && Nuker.l.level.getBlockState(this.aC).isAir()) {
                                                                                this.ay.put(new BlockPos((Vec3i)this.aC), new DataRecord10(System.currentTimeMillis(), this.aM));
                                                                            }
                                                                            
                                                                            v33 = this.E.a();
                                                                        
                                                                            
                                                                            if (!v33) break block209;
                                                                        
                                                                            if (this.A.a().booleanValue() && Nuker.l.level.getBlockState(this.aC).isAir()) {
                                                                                this.aU.put(this.aC, System.currentTimeMillis());
                                                                            }
                                                                        }
                                                                        this.aC = null;
                                                                        this.aD = null;
                                                                        this.aF = null;
                                                                        this.aM = null;
                                                                    }
                                                                }
                                                                
                                                                v40 = this.aJ;
                                                            
                                                                
                                                                if (!v40) break block210;
                                                            
                                                                if (this.aK == null || !Nuker.l.level.getBlockState(this.aK).isAir()) {
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)var2_2);
                                                                }
                                                            }
                                                            
                                                            
                                                            if (this.aC == null) break block211;
                                                        
                                                            v47 = this;
                                                        
                                                            
                                                            v49 = v47.aJ;
                                                        
                                                            {
                                                                if (v49) break block211;
                                                                v55 = this;
                                                            }
                                                            if (!v55.aG.contains(this.aC)) break block221;
                                                            v56 = new Object[2];
                                                            v56[1] = var8_5;
                                                            v56[0] = "Sticky ghost target " + this.aC.toShortString() + " has no unoccluded aim point, dropping to rescan";
                                                            ZkmStringPool.a("r", (Object)v56, (long)-7192481241794298169L, (long)var2_2);
                                                            Nuker.l.options.keyAttack.setDown(false);
                                                            this.aC = null;
                                                            this.aD = null;
                                                            this.aF = null;
                                                            break block211;
                                                        }
                                                        v57 = new Object[4];
                                                        v57[3] = (double)var20_12;
                                                        v57[2] = true;
                                                        v57[1] = this.aC;
                                                        v57[0] = var12_7;
                                                        var22_13 = ClientComponent129.a(v57);
                                                        
                                                        
                                                        if (var22_13 == null) break block212;
                                                    
                                                    
                                                        {
                                                            this.aD = this.ad.a() == WhitelistBlacklistMode.CropFarmer ? Direction.UP : var22_13;
                                                        }
                                                        return;
                                                    }
                                                    v61 = new Object[2];
                                                    v61[1] = var8_5;
                                                    v61[0] = "Sticky ghost target " + this.aC.toShortString() + " out of reach, dropping";
                                                    ZkmStringPool.a("r", (Object)v61, (long)-7192481241794298169L, (long)var2_2);
                                                    Nuker.l.options.keyAttack.setDown(false);
                                                    this.aC = null;
                                                    this.aD = null;
                                                    this.aF = null;
                                                }
                                                var22_14 = Nuker.l.player.getBlockX();
                                                var23_15 = Nuker.l.player.getBlockY();
                                                var24_16 = Nuker.l.player.getBlockZ();
                                                var25_17 = ClientComponent102.a(new Object[]{Nuker.l.player});
                                                var26_18 = (int)Math.ceil((double)var20_12) + 1;
                                                var27_19 = new ArrayList<BlockPos>();
                                                for (var28_20 = var22_14 - var26_18; var28_20 <= var22_14 + var26_18; ++var28_20) {
                                                    for (var29_23 = var24_16 - var26_18; var29_23 <= var24_16 + var26_18; ++var29_23) {
                                                        for (var30_25 = Math.max(Nuker.l.level.getMinY(), var23_15 - var26_18); var30_25 <= var23_15 + var26_18; ++var30_25) {
                                                            var31_26 = new BlockPos(var28_20, var30_25, var29_23);
                                                            
                                                            v62 = new Object[2];
                                                            v62[1] = var31_26;
                                                            v62[0] = var4_3;
                                                            v63 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v62, (long)-7160513456909252306L, (long)var2_2);
                                                        
                                                            
                                                            if (v63 == false) continue;
                                                        
                                                            {
                                                                if (this.aG.contains(var31_26)) continue;
                                                            }
                                                            var27_19.add(var31_26);
                                                        }
                                                    }
                                                }
                                                
                                                v68 = this.ac.a();
                                                v69 = ClosestFurthestMode.Highest;
                                            
                                                {
                                                    if (v68 != v69) break block213;
                                                }
                                                var27_19.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$ghostTick$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)()));
                                                break block222;
                                            }
                                            
                                            if (this.ac.a() != ClosestFurthestMode.Random) {
                                                var36_27 = var25_17;
                                                var35_28 = this;
                                                var27_19.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$ghostTick$1(net.minecraft.world.phys.Vec3 net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((Nuker)var35_28, (Vec3)var36_27)));
                                            }
                                        
                                        }
                                        
                                        
                                        if (var27_19.isEmpty()) break block214;
                                    
                                    
                                        {
                                            if (!this.aJ) break block215;
                                        }
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)var2_2);
                                    }
                                    this.al = 0;
                                    var28_21 = (BlockPos)var27_19.get(0);
                                    v78 = new Object[4];
                                    v78[3] = (double)var20_12;
                                    v78[2] = true;
                                    v78[1] = var28_21;
                                    v78[0] = var12_7;
                                    var29_24 = ClientComponent129.a(v78);
                                    
                                    if (var29_24 != null) break block216;
                                
                                    var32_29 = var20_12;
                                    var34_30 = var28_21.toShortString();
                                    v80 = new Object[2];
                                    v80[1] = var8_5;
                                    v80[0] = "Best candidate " + var34_30 + " has no reachable face (reach=" + (double)var32_29 + ")";
                                    ZkmStringPool.a("r", (Object)v80, (long)-7192481241794298169L, (long)var2_2);
                                    return;
                                }
                                
                                v81 = this.ad.a();
                            
                                if (v81 == WhitelistBlacklistMode.CropFarmer) {
                                    var29_24 = Direction.UP;
                                }
                                
                                v83 = this.aj;
                            
                                {
                                    if (v83) break block217;
                                    ** if (this.am.equals((Object)var28_21)) goto lbl394
                                }
lbl-1000:
                                // 1 sources

                                {
                                    this.ak = this.Y.a(new Object[0]);
                                    this.aj = false;
                                    this.am.set((Vec3i)var28_21);
                                    if (this.ak > 0) {
                                        return;
                                    }
                                }
                            }
                            
                            v89 = new Object[2];
                            v89[1] = var8_5;
                            v89[0] = "New ghost target " + var28_21.toShortString() + " face=" + String.valueOf(var29_24);
                            ZkmStringPool.a("r", (Object)v89, (long)-7192481241794298169L, (long)var2_2);
                            this.aC = var28_21;
                            this.aD = var29_24;
                            this.aF = null;
                            this.aJ = false;
                            v90 = this.ah.a();
                        
                            
                            if (!v90) break block218;
                        
                            {
                                if (this.ad.a() != WhitelistBlacklistMode.CropFarmer) break block218;
                            }
                            v96 = new Object[2];
                            v96[1] = var14_8;
                            v96[0] = Nuker.l.level.getBlockState(var28_21).getBlock();
                            this.aM = ZkmStringPool.a("r", (Object)v96, (long)-7135012886876587944L, (long)var2_2);
                            break block223;
                        }
                        this.aM = null;
                    }
                    this.am.set((Vec3i)var28_21);
                    this.aj = false;
                    return;
                }
                
                
                if (this.al++ < this.Y.a(new Object[0])) break block219;
            
                this.aj = true;
            
            }
            
            
            if (!this.aJ) break block220;
        
        
            {
                if (this.aC == null) break block220;
            }
            var28_22 = new Vec3((double)this.aC.getX() + 0.5, (double)this.aC.getY() + 1.0, (double)this.aC.getZ() + 0.5);
            
            if (Nuker.l.player.getEyePosition().distanceTo(var28_22) <= var20_12) {
                return;
            }
        
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6942024437354086539L, (long)var2_2);
        }
        
        v103 = this.ah.a();
    
        if (v103 == false) return;
        
        
        if (this.ad.a() != WhitelistBlacklistMode.CropFarmer) return;
    
        v106 = this;
    
        v108 = new Object[1];
        v108[0] = var16_9;
        ZkmStringPool.a("\u00fd", (Object)v106, (Object)v108, (long)-7070492450953288796L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] var1_1) {
        block210: {
            block208: {
                block209: {
                    block207: {
                        block206: {
                            block205: {
                                block203: {
                                    block218: {
                                        block204: {
                                            block216: {
                                                block217: {
                                                    block201: {
                                                        block202: {
                                                            block199: {
                                                                block191: {
                                                                    block214: {
                                                                        block192: {
                                                                            block195: {
                                                                                block196: {
                                                                                    block215: {
                                                                                        block194: {
                                                                                            block193: {
                                                                                                block190: {
                                                                                                    block189: {
                                                                                                        block188: {
                                                                                                            block187: {
                                                                                                                block185: {
                                                                                                                    block213: {
                                                                                                                        block186: {
                                                                                                                            block211: {
                                                                                                                                block212: {
                                                                                                                                    var2_2 = (Long)var1_1[0];
                                                                                                                                    v0 = var2_2 = Nuker.bb ^ var2_2;
                                                                                                                                    var4_3 = v0 ^ 17877463923623L;
                                                                                                                                    var6_4 = v0 ^ 9551182190791L;
                                                                                                                                    var8_5 = v0 ^ 54811565704259L;
                                                                                                                                    var10_6 = v0 ^ 15186555576206L;
                                                                                                                                    var12_7 = v0 ^ 13615029941455L;
                                                                                                                                    var14_8 = v0 ^ 108419003947452L;
                                                                                                                                    var16_9 = v0 ^ 117640767415915L;
                                                                                                                                    var19_10 = Nuker.l.player.getEyePosition();
                                                                                                                                    var18_11 = ZkmStringPool.a("r", (long)708353210036931579L, (long)var2_2);
                                                                                                                                    
                                                                                                                                    v1 = this;
                                                                                                                                    if (var18_11 == null) break block185;
                                                                                                                                
                                                                                                                                    {
                                                                                                                                        if (v1.aG.isEmpty()) break block186;
                                                                                                                                        v8 = this;
                                                                                                                                    }
                                                                                                                                    if (var2_2 < 0L) break block211;
                                                                                                                                    if (v8.aH == null) break block212;
                                                                                                                                    v1 = this;
                                                                                                                                    if (var2_2 < 0L) break block185;
                                                                                                                                    if (var2_2 <= 0L) break block213;
                                                                                                                                    if (!(v1.aH.distanceToSqr(var19_10) > 0.01)) break block186;
                                                                                                                                }
                                                                                                                                v8 = this;
                                                                                                                            }
                                                                                                                            v8.aG.clear();
                                                                                                                        }
                                                                                                                        v9 = this;
                                                                                                                    }
                                                                                                                    v9.aH = var19_10;
                                                                                                                    v1 = this;
                                                                                                                }
                                                                                                                
                                                                                                                if (v1.aC != null) {
                                                                                                                }
                                                                                                                ** GOTO lbl-1000
                                                                                                            
                                                                                                                {
                                                                                                                    v12 = Nuker.l.level.getBlockState(this.aC).isAir();
                                                                                                                    ** if (var18_11 == null) goto lbl-1000
                                                                                                                }
lbl-1000:
                                                                                                                // 1 sources

                                                                                                                {
                                                                                                                    ** if (!v12) goto lbl-1000
lbl-1000:
                                                                                                                    // 1 sources

                                                                                                                    {
                                                                                                                        v12 = true;
                                                                                                                        ** GOTO lbl69
                                                                                                                    }
                                                                                                                }
lbl-1000:
                                                                                                                // 1 sources

                                                                                                                {
                                                                                                                    break block187;
                                                                                                                }
lbl-1000:
                                                                                                                // 2 sources

                                                                                                                {
                                                                                                                    v12 = false;
                                                                                                                }
                                                                                                            }
                                                                                                            var20_12 = v12;
                                                                                                            
                                                                                                            v13 = this.aC;
                                                                                                            if (var2_2 < 0L || var18_11 == null) break block188;
                                                                                                        
                                                                                                            {
                                                                                                                if (v13 == null) break block189;
                                                                                                            }
                                                                                                            v13 = this.aC;
                                                                                                        }
                                                                                                        
                                                                                                        v16 = new Object[2];
                                                                                                        v16[1] = v13;
                                                                                                        v16[0] = var4_3;
                                                                                                        v17 = ClientComponent129.b(v16);
                                                                                                        if (var18_11 == null) break block190;
                                                                                                        if (v17) break block189;
                                                                                                    
                                                                                                        v17 = true;
                                                                                                        break block190;
                                                                                                    }
                                                                                                    v17 = false;
                                                                                                }
                                                                                                var21_13 = v17;
                                                                                                
                                                                                                v19 = this.aC;
                                                                                                if (var18_11 == null) break block191;
                                                                                            
                                                                                                {
                                                                                                    if (v19 == null) break block192;
                                                                                                    if (var21_13) break block193;
                                                                                                }
                                                                                                v25 = this;
                                                                                                v26 = var18_11;
                                                                                                if (var2_2 <= 0L) ** GOTO lbl223
                                                                                                if (v26 == null) break block214;
                                                                                                if (!v25.aG.contains(this.aC)) break block192;
                                                                                            }
                                                                                            var22_14 = this.aC;
                                                                                            
                                                                                            v27 = this.E.a();
                                                                                        
                                                                                            {
                                                                                                if (!v27) break block194;
                                                                                                v34 = this.A.a();
                                                                                            }
                                                                                            if (!v34) break block194;
                                                                                            v35 = var20_12;
                                                                                            v36 = var18_11;
                                                                                            if (var2_2 <= 0L) ** GOTO lbl163
                                                                                            if (v36 == null) break block215;
                                                                                            if (v35) {
                                                                                                this.aU.put(this.aC, System.currentTimeMillis());
                                                                                            }
                                                                                        }
                                                                                        v35 = var20_12;
                                                                                    }
                                                                                    
                                                                                    v36 = var18_11;
lbl163:
                                                                                    // 2 sources

                                                                                    if (var2_2 > 0L) {
                                                                                        if (v36 == null) break block195;
                                                                                    }
                                                                                    ** GOTO lbl182
                                                                                
                                                                                    {
                                                                                        if (!v35) break block196;
                                                                                    }
                                                                                    this.aG.clear();
                                                                                }
                                                                                this.aC = null;
                                                                                this.aD = null;
                                                                                this.aF = null;
                                                                                v35 = var20_12;
                                                                            }
                                                                            
                                                                            v36 = var18_11;
lbl182:
                                                                            // 2 sources

                                                                            if (v36 == null) break block197;
                                                                        
                                                                            {
                                                                                if (!v35) ** break block198
                                                                                v35 = this.aR;
                                                                            }
                                                                            if (var2_2 > 0L && var2_2 > 0L) {
                                                                                ** if (!v35) goto lbl-1000
lbl-1000:
                                                                                // 1 sources

                                                                                {
                                                                                    v44 = new Object[2];
                                                                                    v44[1] = Long.valueOf((long)var14_8);
                                                                                    v44[0] = var22_14;
                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)850903668535124641L, (long)var2_2);
                                                                                    ** GOTO lbl218
                                                                                }
                                                                            }
                                                                            ** GOTO lbl211
lbl-1000:
                                                                            // 2 sources

                                                                            {
                                                                                block197: {
                                                                                    v35 = var21_13;
                                                                                }
                                                                                
                                                                                if (v35) {
                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)630599414309258179L, (long)var2_2);
                                                                                }
                                                                            
                                                                            }
                                                                        }
                                                                        v25 = this;
                                                                    }
                                                                    
                                                                    v26 = var18_11;
lbl223:
                                                                    // 2 sources

                                                                    if (var2_2 > 0L) {
                                                                        if (v26 == null) break block199;
                                                                        v19 = v25.aC;
                                                                    }
                                                                    ** GOTO lbl269
                                                                
                                                                }
                                                                if (v19 != null) {
                                                                    block200: {
                                                                        v47 = new Object[1];
                                                                        v47[0] = var10_6;
                                                                        var22_15 = ZkmStringPool.a("r", (Object)v47, (long)744687775138282005L, (long)var2_2);
                                                                        
                                                                        v48 = this;
                                                                        if (var2_2 < 0L || var18_11 == null) break block200;
                                                                    
                                                                        {
                                                                            v51 = new Object[3];
                                                                            v51[2] = (double)var22_15;
                                                                            v51[1] = var6_4;
                                                                            v51[0] = this.aC;
                                                                            if (ZkmStringPool.a("\u00fd", (Object)v48, (Object)v51, (long)796150833631690226L, (long)var2_2) != false) return;
                                                                        }
                                                                        Nuker.l.options.keyAttack.setDown(false);
                                                                        this.aC = null;
                                                                        this.aD = null;
                                                                        v48 = this;
                                                                    }
                                                                    
                                                                    v48.aF = null;
                                                                    if (var18_11 == null) {
                                                                        return;
                                                                    }
                                                                
                                                                }
                                                                v25 = this;
                                                            }
                                                            
                                                            if (var2_2 <= 0L) break block201;
                                                            v26 = var18_11;
lbl269:
                                                            // 2 sources

                                                            if (v26 == null) break block201;
                                                        
                                                            {
                                                                if (v25.aR) break block202;
                                                                v58 = this;
                                                            }
                                                            if (var18_11 == null || var2_2 <= 0L) ** GOTO lbl296
                                                            if (v58.aS <= 0) {
                                                                v59 = new Object[1];
                                                                v59[0] = var8_5;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v59, (long)734972003753280489L, (long)var2_2);
                                                            } else {
                                                                --this.aS;
                                                                v58 = this;
lbl296:
                                                                // 2 sources

                                                                v60 = new Object[1];
                                                                v60[0] = var16_9;
                                                                ZkmStringPool.a("\u00fd", (Object)v58, (Object)v60, (long)585507505083718246L, (long)var2_2);
                                                            }
                                                        }
                                                        v25 = this;
                                                    }
                                                    
                                                    v61 = v25.aN;
                                                    if (var18_11 == null) break block203;
                                                
                                                    {
                                                        if (v61 == null) break block204;
                                                        v61 = this.aN;
                                                        v70 = var18_11;
                                                        if (var2_2 < 0L) ** GOTO lbl367
                                                        if (v70 == null) break block203;
                                                    }
                                                    v71 = new Object[2];
                                                    v71[1] = v61;
                                                    v71[0] = var4_3;
                                                    if (ClientComponent129.b(v71)) break block204;
                                                    v72 = this;
                                                    if (var2_2 <= 0L) break block216;
                                                    if (!v72.aR || !Nuker.l.level.getBlockState(this.aN).isAir()) break block217;
                                                    v73 = this;
                                                    if (var2_2 <= 0L) break block218;
                                                    v74 = new Object[2];
                                                    v74[1] = var14_8;
                                                    v74[0] = this.aN;
                                                    ZkmStringPool.a("\u00fd", (Object)v73, (Object)v74, (long)850903668535124641L, (long)var2_2);
                                                    break block204;
                                                }
                                                v72 = this;
                                            }
                                            v75 = new Object[1];
                                            v75[0] = var8_5;
                                            ZkmStringPool.a("\u00fd", (Object)v72, (Object)v75, (long)734972003753280489L, (long)var2_2);
                                        }
                                        v73 = this;
                                    }
                                    v61 = v73.aN;
                                }
                                
                                if (var2_2 <= 0L) break block205;
                                v70 = var18_11;
lbl367:
                                // 2 sources

                                if (v70 == null) break block205;
                            
                                {
                                    if (v61 == null) return;
                                }
                                v61 = this.aN;
                            }
                            
                            v78 = new Object[2];
                            v78[1] = v61;
                            v78[0] = var4_3;
                            v79 = ClientComponent129.b(v78);
                            if (var18_11 == null) break block206;
                        
                            {
                                if (v79 == false) return;
                            }
                            v79 = this.aG.contains(this.aN);
                        }
                        if (v79) {
                            return;
                        }
                        v82 = new Object[1];
                        v82[0] = var10_6;
                        var22_16 = ZkmStringPool.a("r", (Object)v82, (long)744687775138282005L, (long)var2_2);
                        v83 = new Object[4];
                        v83[3] = (double)var22_16;
                        v83[2] = true;
                        v83[1] = this.aN;
                        v83[0] = var12_7;
                        var24_17 = ClientComponent129.a(v83);
                        
                        if (var24_17 == null) return;
                    
                        {
                            v86 = new Object[3];
                            v86[2] = (double)var22_16;
                            v86[1] = var6_4;
                            v86[0] = this.aN;
                            v87 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v86, (long)796150833631690226L, (long)var2_2);
                            v88 = var18_11;
                            if (var2_2 < 0L) ** GOTO lbl433
                            if (v88 == null) break block207;
                        }
                        if (v87 /* !! */  == false) {
                            return;
                        }
                        v87 /* !! */  = (CallSite)this.aj;
                    }
                    
                    v88 = var18_11;
lbl433:
                    // 2 sources

                    if (v88 == null) break block208;
                
                    {
                        if (v87 /* !! */  != false) break block209;
                        v87 /* !! */  = (CallSite)this.am.equals((Object)this.aN);
                        if (var2_2 < 0L || var18_11 == null) break block208;
                    }
                    if (v87 /* !! */  == false) {
                        this.ak = this.Y.a(new Object[0]);
                        this.am.set((Vec3i)this.aN);
                    }
                }
                
                if (var2_2 <= 0L) return;
                v93 = this;
                if (var18_11 == null) break block210;
                v87 /* !! */  = (CallSite)v93.ak;
            
            }
            
            if (v87 /* !! */  > 0) {
                --this.ak;
                return;
            }
        
            this.aC = this.aN;
            this.aD = var24_17;
            this.aF = null;
            this.aJ = false;
            this.am.set((Vec3i)this.aC);
            this.aj = false;
            v93 = this;
        }
        v93.aR = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x7CF281AC0BEBL;
        long l4 = l2 ^ 0x6C3CA1A4455AL;
        long l5 = l2 ^ 0x94DB8419B28L;
        CallSite callSite = ZkmStringPool.a("r", (long)-5433609657649924424L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5367387642900005248L, (long)l);
        this.aS = 20;
        CallSite callSite2 = callSite;
        BlockPos blockPos = Nuker.l.player.blockPosition();
        int n = this.af.a(new Object[0]);
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        for (Object object : BlockPos.betweenClosed((BlockPos)blockPos.offset(-n, -n, -n), (BlockPos)blockPos.offset(n, n, n))) {
            boolean bl3;
            
            
            bl3 = Nuker.l.level.hasChunkAt((BlockPos)object);
        
        
            {
                if (!bl3) continue;
            }
            boolean bl4 = Nuker.l.level.getBlockState((BlockPos)object).getBlock() instanceof BedBlock;
            
            
            if (!bl4) continue;
        
            arrayList.add(object.immutable());
        
        }
        
        bl2 = arrayList.isEmpty();
    
        if (bl2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this::a;
        objectArray2[2] = l3;
        objectArray2[1] = arrayList;
        objectArray2[0] = Nuker.l.level;
        for (BlockHelper11 blockHelper11 : ClientHelper11.a(objectArray2)) {
            boolean bl5;
            
            
            bl5 = blockHelper11.b7();
        
        
            {
                if (bl5) continue;
            }
            arrayList2.addAll(blockHelper11.b5());
        }
        
        bl = arrayList2.isEmpty();
    
        if (bl) {
            return;
        }
        double d = arrayList2.stream().mapToDouble(BlockHelper12::b_).min().orElse(Double.POSITIVE_INFINITY);
        
        if (!Double.isFinite(d)) {
            return;
        }
    
        HashMap<BlockPos, BlockHelper12> hashMap = new HashMap<BlockPos, BlockHelper12>();
        Iterator iterator = arrayList2.iterator();
        while (true) {
            BlockHelper12 blockHelper123;
            if (!iterator.hasNext()) {
                this.aQ = hashMap.values().stream().sorted(Comparator.comparingInt(blockHelper12 -> blockHelper12.b8().getX()).thenComparingInt(blockHelper12 -> blockHelper12.b8().getY()).thenComparingInt(blockHelper12 -> blockHelper12.b8().getZ())).toList();
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5376382840932817115L, (long)l);
                return;
            }
            BlockHelper12 blockHelper124 = (BlockHelper12)iterator.next();
            
            
            blockHelper123 = blockHelper124;
        
        
            {
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = d;
                objectArray4[1] = l4;
                objectArray4[0] = blockHelper123.b_();
                if (ZkmStringPool.a("r", (Object)objectArray4, (long)-5378217723057305386L, (long)l) == false) continue;
            }
            hashMap.merge(blockHelper124.b8(), blockHelper124, (blockHelper12, blockHelper122) -> {
                BlockHelper12 blockHelper123;
                block5: {
                    long l = bb ^ 0x5490D7499D46L;
                    long l2 = l ^ 0x58AE537F05D6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)7167472633472754008L, (long)l);
                    
                    blockHelper123 = blockHelper122;
                    if (callSite == null) return blockHelper123;
                
                    {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = blockHelper12.b9();
                        objectArray[1] = l2;
                        objectArray[0] = blockHelper123.b9();
                        if (ZkmStringPool.a("r", (Object)objectArray, (long)7050585860068728748L, (long)l) >= 0) break block5;
                    }
                    blockHelper123 = blockHelper122;
                    return blockHelper123;
                }
                blockHelper123 = blockHelper12;
                return blockHelper123;
            });
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        BlockHelper12 blockHelper122;
        BlockPos blockPos;
        BlockHelper12 blockHelper123;
        Vec3 vec3;
        long l;
        block24: {
            List list;
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2972468209067453296L, (long)l);
            
            list = this.aQ;
        
            {
                if (!list.isEmpty()) break block24;
            }
            this.aN = null;
            this.aO.clear();
            return;
        }
        Vec3 vec32 = vec3 = Nuker.l.player.getEyePosition();
        BlockHelper12 blockHelper124 = this.aQ.stream().min(Comparator.comparingDouble(blockHelper12 -> {
            long l = bb ^ 0x21C36FD51057L;
            long l2 = l ^ 0x7C4BDA833362L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = blockHelper12.b8();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = ClientComponent126.b(objectArray);
            objectArray2[0] = vec32;
            return ClientComponent99.a(objectArray2).distanceToSqr(vec32);
        }).thenComparingInt(blockHelper12 -> blockHelper12.b8().getX()).thenComparingInt(blockHelper12 -> blockHelper12.b8().getY()).thenComparingInt(blockHelper12 -> blockHelper12.b8().getZ())).orElse(null);
        
        Nuker nuker = this;
        blockHelper123 = blockHelper124;
    
        {
            blockPos = blockHelper123 == null ? null : blockHelper124.b8();
        }
        
        nuker.aN = blockPos;
        Nuker nuker = this;
        blockHelper122 = blockHelper124;
    
        {
            nuker.aP = blockHelper122 == null ? List.of() : blockHelper124.b9();
        }
        this.aO.clear();
        Iterator iterator = this.aQ.iterator();
        while (true) {
            BlockHelper12 blockHelper125;
            block26: {
                boolean bl;
                BlockHelper12 blockHelper126;
                block25: {
                    if (!iterator.hasNext()) {
                        return;
                    }
                    blockHelper125 = (BlockHelper12)iterator.next();
                    
                    blockHelper126 = blockHelper124;
                    if (l < 0L) break block25;
                    if (blockHelper126 == null) break block26;
                
                    blockHelper126 = blockHelper125;
                }
                
                bl = blockHelper126.b8().equals((Object)blockHelper124.b8());
            
                {
                    if (bl) continue;
                }
            }
            this.aO.add(blockHelper125.b8());
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void B(Object[] var1_1) {
        block21: {
            block20: {
                var2_2 = (BlockPos)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var3_3 = Nuker.bb ^ var3_3;
                var6_4 = this.aP.indexOf(var2_2);
                var5_5 = ZkmStringPool.a("r", (long)7595500595406187335L, (long)var3_3);
                
                if (var5_5 == null) return;
            
                {
                    if (var6_4 >= 0) break block20;
                }
                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7529004976875463551L, (long)var3_3);
                return;
            }
            var7_6 = new ArrayList<E>(this.aP.subList(var6_4 + 1, this.aP.size()));
            while (!var7_6.isEmpty()) {
                
                v2 = Nuker.l.level.getBlockState((BlockPos)var7_6.get(0)).isAir();
                v3 = var5_5;
                if (var3_3 > 0L) {
                    if (v3 == null) break block21;
                }
                ** GOTO lbl37
            
                {
                    v3 = var5_5;
lbl37:
                    // 2 sources

                    if (v3 == null) break block21;
                    if (!v2) break;
                }
                var7_6.remove(0);
            }
            
            if (var3_3 < 0L) return;
            v2 = var7_6.isEmpty();
        
        }
        
        if (v2) {
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7529004976875463551L, (long)var3_3);
            return;
        }
    
        this.aP = List.copyOf(var7_6);
        this.aN = (BlockPos)this.aP.get(0);
        this.aO.clear();
        this.aQ = List.of();
        this.aR = true;
    }

    private double a(BlockPos blockPos) {
        double d;
        block10: {
            block9: {
                long l;
                long l2 = l = bb ^ 0x5AD8C1FDC3F7L;
                long l3 = l2 ^ 0x4C004CA29120L;
                long l4 = l2 ^ 0x771531EECFB5L;
                CallSite callSite = ZkmStringPool.a("r", (long)4451513745240129513L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l4;
                if (!ClientComponent129.b(objectArray)) {
                    return Double.POSITIVE_INFINITY;
                }
            
                float f = 0.0f;
                for (int i = 0; i < 9; ++i) {
                    ItemStack itemStack = Nuker.l.player.getInventory().getItem(i);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = itemStack;
                    objectArray[1] = l3;
                    objectArray[0] = blockPos;
                    f = Math.max(f, ClientComponent105.a(objectArray));
                    
                    if (callSite != null) {
                        continue;
                    }
                    break block9;
                
                }
                
                if (!(f > 0.0f)) break block9;
                d = 1.0 / (double)f;
                break block10;
            
            }
            d = Double.POSITIVE_INFINITY;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean f(Object[] var0) {
        block20: {
            block21: {
                block19: {
                    block17: {
                        block18: {
                            var1_1 = (Double)var0[0];
                            var3_2 = (Long)var0[1];
                            var5_3 = (Double)var0[2];
                            var3_2 = Nuker.bb ^ var3_2;
                            var7_4 = ZkmStringPool.a("r", (long)634390277938825954L, (long)var3_2);
                            
                            v0 = var1_1 == var5_3 ? 0 : (var1_1 > var5_3 ? 1 : -1);
                            if (var7_4 == null) break block17;
                        
                            {
                                if (v0 != false) break block18;
                                return true;
                            }
                        }
                        v0 = (double)Double.isFinite(var1_1);
                    }
                    
                    if (var7_4 == null) return (boolean)v0;
                
                    {
                        if (v0 == false) break block19;
                        v6 = Double.isFinite(var5_3);
                        v7 = var7_4;
                        if (var3_2 < 0L) ** GOTO lbl47
                        if (v7 == null) break block20;
                    }
                    if (v6) break block21;
                }
                v0 = (double)false;
                return (boolean)v0;
            }
            cfr_temp_0 = Math.abs(var1_1 - var5_3) - 1.0E-6 * Math.max(1.0, Math.max(Math.abs(var1_1), Math.abs(var5_3)));
            v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        v7 = var7_4;
lbl47:
        // 2 sources

        if (v7 == null) return v6;
        if (v6 > false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int a(Object[] var0) {
        block14: {
            var4_1 = (List)var0[0];
            var2_2 = (Long)var0[1];
            var1_3 = (List)var0[2];
            var2_2 = Nuker.bb ^ var2_2;
            var6_4 = Math.min(var4_1.size(), var1_3.size());
            var5_6 = ZkmStringPool.a("r", (long)-6944004550990439026L, (long)var2_2);
            for (var7_5 = 0; var7_5 < var6_4; ++var7_5) {
                block18: {
                    block16: {
                        block17: {
                            block15: {
                                var8_7 = (BlockPos)var4_1.get(var7_5);
                                var9_8 = (BlockPos)var1_3.get(var7_5);
                                var10_9 = Integer.compare(var8_7.getX(), var9_8.getX());
                                
                                v0 = var10_9;
                                v1 = var5_6;
                                if (var2_2 >= 0L) {
                                    if (v1 == null) break block14;
                                }
                                ** GOTO lbl25
                            
                                {
                                    v1 = var5_6;
lbl25:
                                    // 2 sources

                                    if (var2_2 <= 0L) ** GOTO lbl33
                                    if (v1 == null) break block15;
                                }
                                if (v0 == 0) {
                                    var10_9 = Integer.compare(var8_7.getY(), var9_8.getY());
                                }
                                v4 = var10_9;
                            }
                            
                            v1 = var5_6;
lbl33:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v1 == null) break block16;
                                if (v4 != 0) break block17;
                            }
                            ** GOTO lbl46
                        
                            var10_9 = Integer.compare(var8_7.getZ(), var9_8.getZ());
                        }
                        v4 = var10_9;
                    }
                    
                    v1 = var5_6;
lbl46:
                    // 2 sources

                    if (v1 == null) break block18;
                    if (v4 == 0) continue;
                
                    v4 = var10_9;
                }
                return v4;
            }
            v0 = var4_1.size();
            if (var2_2 > 0L) {
                v0 = Integer.compare(v0, var1_3.size());
            }
        }
        return v0;
    }

    private void C(Object[] objectArray) {
        this.aN = null;
        this.aO.clear();
        this.aP = List.of();
        this.aQ = List.of();
        this.aR = false;
        this.aS = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int b(Object[] var0) {
        block53: {
            block52: {
                block50: {
                    block51: {
                        block49: {
                            block48: {
                                block46: {
                                    block47: {
                                        block44: {
                                            block45: {
                                                block42: {
                                                    block43: {
                                                        var2_1 = (Long)var0[0];
                                                        var5_2 = (Vec3)var0[1];
                                                        var1_3 = (AABB)var0[2];
                                                        var4_4 = (Direction[])var0[3];
                                                        var2_1 = Nuker.bb ^ var2_1;
                                                        var7_5 = 0;
                                                        var6_6 = ZkmStringPool.a("r", (long)5342626947211986955L, (long)var2_1);
                                                        
                                                        cfr_temp_0 = var5_2.x - var1_3.maxX;
                                                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        if (var6_6 == null) break block42;
                                                    
                                                        {
                                                            if (v0 <= 0) break block43;
                                                        }
                                                        var4_4[var7_5++] = Direction.EAST;
                                                        break block45;
                                                    }
                                                    cfr_temp_1 = var5_2.x - var1_3.minX;
                                                    v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                }
                                                
                                                v4 = var6_6;
                                                if (var2_1 > 0L) {
                                                    if (v4 == null) break block44;
                                                }
                                                ** GOTO lbl47
                                            
                                                {
                                                    if (v0 >= 0) break block45;
                                                }
                                                var4_4[var7_5++] = Direction.WEST;
                                            }
                                            v0 = (cfr_temp_2 = var5_2.y - var1_3.maxY) == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        }
                                        
                                        v4 = var6_6;
lbl47:
                                        // 2 sources

                                        if (var2_1 > 0L) {
                                            if (v4 == null) break block46;
                                        }
                                        ** GOTO lbl67
                                    
                                        {
                                            if (v0 <= 0) break block47;
                                            var4_4[var7_5++] = Direction.UP;
                                            if (var6_6 != null) break block48;
                                        }
                                    }
                                    v0 = (cfr_temp_3 = var5_2.y - var1_3.minY) == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                }
                                
                                v4 = var6_6;
lbl67:
                                // 2 sources

                                if (var2_1 >= 0L) {
                                    if (v4 == null) break block49;
                                }
                                ** GOTO lbl83
                            
                                {
                                    if (v0 >= 0) break block48;
                                }
                                var4_4[var7_5++] = Direction.DOWN;
                            }
                            v0 = (cfr_temp_4 = var5_2.z - var1_3.maxZ) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        }
                        
                        v4 = var6_6;
lbl83:
                        // 2 sources

                        if (var2_1 > 0L) {
                            if (v4 == null) break block50;
                        }
                        ** GOTO lbl103
                    
                        {
                            if (v0 <= 0) break block51;
                            var4_4[var7_5++] = Direction.SOUTH;
                            if (var6_6 != null) break block52;
                        }
                    }
                    v0 = (cfr_temp_5 = var5_2.z - var1_3.minZ) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                }
                
                v4 = var6_6;
lbl103:
                // 2 sources

                if (v4 == null) break block53;
            
                {
                    if (v0 >= 0) break block52;
                }
                var4_4[var7_5++] = Direction.NORTH;
            }
            v0 = var7_5;
        }
        return (int)v0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block42: {
            block43: {
                block40: {
                    block39: {
                        block38: {
                            block37: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = Nuker.bb ^ var2_2;
                                var4_3 = v0 ^ 112530114678279L;
                                var6_4 = v0 ^ 13252586720407L;
                                var8_5 = v0 ^ 26647040652745L;
                                var10_6 = v0 ^ 57953579109308L;
                                var12_7 = v0 ^ 71911879126889L;
                                var14_8 = v0 ^ 12716297471321L;
                                var16_9 = v0 ^ 23839004647463L;
                                var18_10 = v0 ^ 73819214405432L;
                                var20_11 = ZkmStringPool.a("r", (long)-3241583331218386644L, (long)var2_2);
                                
                                if (this.aC == null) {
                                    return false;
                                }
                            
                                v2 = new Object[3];
                                v2[2] = this.R;
                                v2[1] = this.Q;
                                v2[0] = this.O;
                                ClientComponent95.a.a(v2);
                                var21_12 = Nuker.l.player.getEyePosition();
                                var22_13 = null;
                                
                                if (!this.aJ) break block37;
                            
                                v4 = new Object[3];
                                v4[2] = var18_10;
                                v4[1] = Direction.UP;
                                v4[0] = this.aC;
                                var22_13 = ClientComponent95.a.c(v4);
                                break block42;
                            }
                            var23_14 /* !! */  = new Direction[3];
                            v5 = this;
                            {
                                catch (MatchException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)-3350755855232326817L, (long)var2_2);
                                }
                                ** try [egrp 3[TRYBLOCK] [7 : 240->269)] { 
lbl47:
                                // 1 sources

                                if (ZkmStringPool.a("\u00fd", (Object)v5, (long)-3390301387563212816L, (long)var2_2) != false) break block38;
                                v7 = this;
                            }
lbl50:
                            // 1 sources

                            catch (MatchException v8) {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-3350755855232326817L, (long)var2_2);
                            }
                            
                            if (v7.ad.a() != WhitelistBlacklistMode.CropFarmer) break block38;
                            v9 = true;
                            break block39;
                        
                        }
                        v9 = false;
                    }
                    var26_15 = v9;
                    v11 = var26_15;
                    {
                        catch (MatchException v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)-3350755855232326817L, (long)var2_2);
                        }
                        ** try [egrp 6[TRYBLOCK] [12 : 310->337)] { 
lbl68:
                        // 1 sources

                        if (!v11) break block40;
                        var23_14 /* !! */ [0] = Direction.UP;
                        v13 = 1;
                    }
lbl72:
                    // 1 sources

                    catch (MatchException v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)-3350755855232326817L, (long)var2_2);
                    }
                    var24_16 /* !! */  = v13;
                    var25_18 = new AABB(this.aC);
                    break block43;
                }
                v15 = new Object[2];
                v15[1] = var4_3;
                v15[0] = this.aC;
                var25_18 = ClientComponent126.b(v15);
                v16 = new Object[4];
                v16[3] = var23_14 /* !! */ ;
                v16[2] = var25_18;
                v16[1] = var21_12;
                v16[0] = var16_9;
                var24_16 /* !! */  = (int)ZkmStringPool.a("r", (Object)v16, (long)-3411177214212793864L, (long)var2_2);
            }
            var27_19 = new ArrayList<BlockHitResult>(var24_16 /* !! */ );
            var28_20 = ClientComponent151.a;
            v17 = var26_15;
            {
                catch (MatchException v18) {
                    throw ZkmStringPool.a("r", (Object)v18, (long)-3350755855232326817L, (long)var2_2);
                }
                ** try [egrp 8[TRYBLOCK] [16 : 459->484)] { 
lbl99:
                // 1 sources

                if (!v17) {
                    ClientComponent151.a = ClipContext.Block.OUTLINE;
                }
            }
lbl102:
            // 1 sources

            catch (MatchException v19) {
                throw ZkmStringPool.a("r", (Object)v19, (long)-3350755855232326817L, (long)var2_2);
            }
            try {
                for (var29_21 = 0; var29_21 < var24_16 /* !! */ ; ++var29_21) {
                    v20 = new Object[4];
                    v20[3] = var25_18;
                    v20[2] = var23_14 /* !! */ [var29_21];
                    v20[1] = this.aC;
                    v20[0] = var10_6;
                    var30_23 = ClientComponent95.a.d(v20);
                    v21 = var30_23;
                    {
                        catch (MatchException v22) {
                            throw ZkmStringPool.a("r", (Object)v22, (long)-3350755855232326817L, (long)var2_2);
                        }
                        ** try [egrp 11[TRYBLOCK] [26 : 570->597)] { 
lbl120:
                        // 1 sources

                        if (v21 == null) continue;
                        var27_19.add(var30_23);
                        continue;
                    }
lbl124:
                    // 1 sources

                    catch (MatchException v23) {
                        throw ZkmStringPool.a("r", (Object)v23, (long)-3350755855232326817L, (long)var2_2);
                    }
                }
            }
            finally {
                ClientComponent151.a = var28_20;
            }
            if (var27_19.isEmpty()) {
                var29_22 = var21_12.distanceTo(Vec3.atCenterOf((Vec3i)this.aC));
                v24 = new Object[1];
                v25 = new Object[1];
                v25[0] = var14_8;
                v24[0] = (double)ZkmStringPool.a("r", (Object)v25, (long)-3421979487505112894L, (long)var2_2);
                var32_25 = String.format("%.2f", v24);
                var33_26 = String.format("%.2f", new Object[]{var29_22});
                var34_27 = this.aC.toShortString();
                var35_28 = var24_16 /* !! */ ;
                v26 = new Object[2];
                v26[1] = var12_7;
                v26[0] = "No aim point on " + var35_28 + " visible face(s) of " + var34_27 + " (all candidates rejected, likely occluded; dist=" + var33_26 + " reach=" + var32_25 + ") -> excluding from selection until view changes";
                ZkmStringPool.a("r", (Object)v26, (long)-3412868576935415221L, (long)var2_2);
                this.aG.add(this.aC.immutable());
                this.aF = null;
                return false;
            }
            v27 = new Object[2];
            v27[1] = var6_4;
            v27[0] = var27_19;
            var22_13 = ClientComponent95.a.b(v27);
        }
        
        if (var22_13 == null) {
            v28 = new Object[2];
            v28[1] = var12_7;
            v28[0] = "No best aim point chosen for " + this.aC.toShortString();
            ZkmStringPool.a("r", (Object)v28, (long)-3412868576935415221L, (long)var2_2);
            this.aF = null;
            return false;
        }
    
        this.aF = var22_13;
        v30 = new Object[2];
        v30[1] = var22_13.getLocation();
        v30[0] = var21_12;
        var23_14 /* !! */  = VectorHelper.a(v30);
        
        v31 = GhostRotations.x.O;
    
        {
            var24_17 = v31 != null ? GhostRotations.x.O : new ClientComponent11((Entity)Nuker.l.player);
        }
        v34 = new Object[3];
        v34[2] = this.P.a();
        v34[1] = var8_5;
        v34[0] = var23_14 /* !! */ ;
        this.aE = var24_17.e(v34);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=17)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        long l2;
        long l3;
        block21: {
            CallSite callSite;
            block19: {
                long l4;
                block20: {
                    long l5 = l3 = bb ^ 0x47CC83C14F91L;
                    long l6 = l5 ^ 0x1BEC64475E70L;
                    l2 = l5 ^ 0x3D7B0916CDCAL;
                    long l7 = l5 ^ 0x3BE48B49EFA5L;
                    n = (int)(l7 >>> 32);
                    l = l7 << 32 >>> 32;
                    l4 = l5 ^ 0x2E7654959BA3L;
                    callSite = ZkmStringPool.a("r", (long)-5647257476803660913L, (long)l3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5553107665896831546L, (long)l3) != CreativeGhostMode.Ghost) {
                        return;
                    }
                
                    
                    object = booleanState2.a(new Object[0]);
                    if (callSite == null) break block19;
                
                    {
                        if (object == 0) break block20;
                        if (this.aC == null) return;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = "Another module owns rotation this tick, can't aim at " + this.aC.toShortString();
                    ZkmStringPool.a("r", (Object)objectArray, (long)-5620366987315146520L, (long)l3);
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5574772038598884789L, (long)l3);
            }
            
            if (callSite == null) break block21;
            if (object == 0) {
                return;
            }
        
            object = 1;
        }
        boolean[] blArray = new boolean[object];
        blArray[0] = false;
        boolean[] blArray2 = blArray;
        
        boolean[] blArray3 = blArray2;
        Nuker nuker = this;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            block15: {
                boolean bl2;
                block16: {
                    boolean bl3;
                    CallSite callSite;
                    long l;
                    block14: {
                        block13: {
                            CallSite callSite2;
                            block12: {
                                long l2 = l = bb ^ 0x707194EF5AE7L;
                                long l3 = l2 ^ 0x564494EC31F0L;
                                long l4 = l2 ^ 0x4031EA5EB28CL;
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = clientComponent11;
                                objectArray2[1] = l3;
                                objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-6388386410827622633L, (long)l);
                                CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6567709881719577882L, (long)l);
                                callSite = ZkmStringPool.a("r", (long)-6568818348545743111L, (long)l);
                                
                                callSite2 = callSite3;
                                if (callSite == null) break block12;
                            
                                {
                                    if (callSite2.getType() == HitResult.Type.MISS) break block13;
                                }
                                callSite2 = callSite3;
                            }
                            
                            bl3 = callSite2.getBlockPos().equals((Object)this.aC);
                            if (callSite == null) break block14;
                            if (!bl3) break block13;
                        
                            bl3 = true;
                            break block14;
                        }
                        bl3 = false;
                    }
                    bl2 = bl3;
                    
                    bl = bl2;
                    if (callSite == null) break block15;
                
                    {
                        if (!bl) break block16;
                    }
                    blArray[0] = true;
                }
                bl = bl2;
            }
            return bl;
        };
        booleanState2.a(new Object[]{this.aE.c(objectArray)});
        if (blArray2[0]) return;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = "Aim point found but no rotation lands on " + this.aC.toShortString() + " this tick (fell back to closest angle; crosshair will miss)";
        ZkmStringPool.a("r", (Object)objectArray2, (long)-5620366987315146520L, (long)l3);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void D(Object[] var1_1) {
        block99: {
            block100: {
                block102: {
                    block101: {
                        block98: {
                            block96: {
                                block97: {
                                    block95: {
                                        block89: {
                                            block90: {
                                                block87: {
                                                    block88: {
                                                        block85: {
                                                            block86: {
                                                                var2_2 = (Long)var1_1[0];
                                                                var4_3 = (ClientComponent8)var1_1[1];
                                                                v0 = var2_2 = Nuker.bb ^ var2_2;
                                                                var5_4 = v0 ^ 134797211717740L;
                                                                var7_5 = v0 ^ 38080396111882L;
                                                                var9_6 = v0 ^ 37696124418433L;
                                                                var11_7 = ZkmStringPool.a("r", (long)-8796666911124437052L, (long)var2_2);
                                                                
                                                                if (Nuker.l.gui.screen() == null) break block85;
                                                            
                                                                {
                                                                    v4 = this;
                                                                    if (var11_7 == null) break block86;
                                                                    if (v4.aC == null) return;
                                                                }
                                                                Nuker.l.options.keyAttack.setDown(false);
                                                                v4 = this;
                                                            }
                                                            v4.aI = true;
                                                            return;
                                                        }
                                                        
                                                        v5 = this;
                                                        v6 = var11_7;
                                                        if (var2_2 > 0L) {
                                                            if (v6 == null) break block87;
                                                        }
                                                        ** GOTO lbl51
                                                    
                                                        {
                                                            if (!v5.aI) break block88;
                                                        }
                                                        this.aI = false;
                                                        Nuker.l.options.keyAttack.setDown(false);
                                                        return;
                                                    }
                                                    v5 = this;
                                                }
                                                
                                                v6 = var11_7;
lbl51:
                                                // 2 sources

                                                if (v6 == null) break block89;
                                            
                                                {
                                                    if (v5.aC != null) break block90;
                                                    return;
                                                }
                                            }
                                            v5 = this;
                                        }
                                        if (v5.aJ) {
                                            block94: {
                                                block93: {
                                                    block92: {
                                                        block91: {
                                                            var12_8 = Nuker.l.hitResult;
                                                            
                                                            v11 = var12_8;
                                                            if (var11_7 == null) break block91;
                                                        
                                                            {
                                                                if (v11 instanceof BlockHitResult == false) return;
                                                            }
                                                            v11 = var12_8;
                                                        }
                                                        var13_10 = (BlockHitResult)v11;
                                                        
                                                        v14 = var13_10;
                                                        if (var2_2 <= 0L || var11_7 == null) break block92;
                                                    
                                                        {
                                                            if (v14.getType() != HitResult.Type.BLOCK) return;
                                                        }
                                                        v14 = var13_10;
                                                    }
                                                    
                                                    v17 /* !! */  = v14.getBlockPos().equals((Object)this.aC);
                                                    if (var11_7 == null) break block93;
                                                
                                                    {
                                                        if (v17 /* !! */  == 0) return;
                                                    }
                                                    v20 = new Object[2];
                                                    v20[1] = this.aL;
                                                    v20[0] = var5_4;
                                                    v17 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-8709009757559738979L, (long)var2_2);
                                                }
                                                var14_12 = v17 /* !! */ ;
                                                
                                                v21 = var14_12;
                                                v22 = -1;
                                                if (var2_2 < 0L || var11_7 == null) break block94;
                                                if (v21 == v22) {
                                                    return;
                                                }
                                            
                                                v21 = var14_12;
                                                v22 = Nuker.l.player.getInventory().getSelectedSlot();
                                            }
                                            
                                            if (v21 != v22) {
                                                ((KeyBindingAccessor)Nuker.l.options.keyHotbarSlots[var14_12]).setClickCount(1);
                                            }
                                        
                                            ((KeyBindingAccessor)Nuker.l.options.keyUse).setClickCount(1);
                                            var4_3.a(new Object[0]);
                                            return;
                                        }
                                        var12_9 = Nuker.l.hitResult;
                                        
                                        v25 = var12_9;
                                        if (var11_7 == null) break block95;
                                    
                                        {
                                            if (!(v25 instanceof BlockHitResult)) break block96;
                                        }
                                        v25 = var12_9;
                                    }
                                    var14_13 = (BlockHitResult)v25;
                                    
                                    v28 = var14_13;
                                    if (var2_2 <= 0L || var11_7 == null) break block97;
                                
                                    {
                                        if (v28.getType() != HitResult.Type.BLOCK) break block96;
                                    }
                                    v28 = var14_13;
                                }
                                
                                v31 = v28.getBlockPos().equals((Object)this.aC);
                                if (var11_7 == null) break block98;
                                if (!v31) break block96;
                            
                                v31 = true;
                                break block98;
                            }
                            v31 = false;
                        }
                        var13_11 = v31;
                        
                        v33 = var13_11;
                        if (var11_7 == null) break block99;
                    
                        {
                            if (!v33) ** GOTO lbl-1000
                            v37 = new Object[2];
                            v37[1] = var9_6;
                            v37[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + this.aC.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
                            ZkmStringPool.a("r", (Object)v37, (long)-8769795783081614173L, (long)var2_2);
                        }
                        if (!this.S.a().booleanValue()) break block101;
                        v38 = new Object[2];
                        v38[1] = this.aC;
                        v38[0] = var7_5;
                        var14_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-8703994386856493857L, (long)var2_2);
                        
                        v39 = var11_7;
                        if (var2_2 > 0L) {
                            if (v39 == null) break block100;
                        }
                        ** GOTO lbl219
                    
                        {
                            if (var14_14 == -1) break block101;
                            if (var2_2 < 0L) break block102;
                            if (var14_14 == Nuker.l.player.getInventory().getSelectedSlot()) break block101;
                        }
                        ((KeyBindingAccessor)Nuker.l.options.keyHotbarSlots[var14_14]).setClickCount(1);
                    }
                    Nuker.l.options.keyAttack.setDown(true);
                }
                var4_3.a(new Object[0]);
            }
            
            if (var2_2 <= 0L) ** GOTO lbl-1000
            v39 = var11_7;
lbl219:
            // 2 sources

            if (v39 != null) return;
        
lbl-1000:
            // 3 sources

            {
                v33 = var12_9 instanceof BlockHitResult;
            }
        }
        if (v33) {
            block103: {
                var15_16 = (BlockHitResult)var12_9;
                
                v45 = var15_16;
                if (var11_7 == null) break block103;
            
                {
                    if (v45.getType() != HitResult.Type.BLOCK) ** break block104
                }
                v45 = var15_16;
            }
            v48 = v45.getBlockPos().toShortString();
        } else {
            v48 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
        }
        var14_15 = v48;
        v49 = new Object[2];
        v49[1] = var9_6;
        v49[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + this.aC.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>" + var14_15 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mJ.D>";
        ZkmStringPool.a("r", (Object)v49, (long)-8769795783081614173L, (long)var2_2);
        Nuker.l.options.keyAttack.setDown(false);
    }

    private BlockHitResult a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[2];
        long l2 = (l = bb ^ l) ^ 0x1222798A1B44L;
        ClientComponent151.a = ClipContext.Block.OUTLINE;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = clientComponent11;
        objectArray2[1] = l2;
        objectArray2[0] = d;
        BlockHitResult blockHitResult = ClientComponent151.a(objectArray2);
        ClientComponent151.a = ClipContext.Block.COLLIDER;
        return blockHitResult;
    }

    private void E(Object[] objectArray) {
        this.aJ = false;
        this.aC = null;
        this.aD = null;
        this.aF = null;
        this.aK = null;
        this.aL = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] var1_1) {
        block34: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = Nuker.bb ^ var2_2;
            var4_3 = v0 ^ 99334641048573L;
            var6_4 = v0 ^ 91684045520073L;
            var8_5 = v0 ^ 79714230802464L;
            v1 = new Object[1];
            v1[0] = var8_5;
            var11_6 = ZkmStringPool.a("r", (Object)v1, (long)1007658589845224891L, (long)var2_2);
            var13_7 = Nuker.l.player.getEyePosition();
            var10_8 = ZkmStringPool.a("r", (long)1043382443352738901L, (long)var2_2);
            var14_9 = this.ay.entrySet().iterator();
            block22: while (true) {
                block33: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    v2 = var14_9;
                                    while (true) {
                                        block27: {
                                            block28: {
                                                if (!v2.hasNext()) {
                                                    return;
                                                }
                                                var15_10 = var14_9.next();
                                                var16_11 = (BlockPos)var15_10.getKey();
                                                var17_12 = (DataRecord10)var15_10.getValue();
                                                
                                                cfr_temp_0 = System.currentTimeMillis() - var17_12.a - 0L;
                                                v3 /* !! */  = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                v4 = var10_8;
                                                if (var2_2 >= 0L) {
                                                    if (v4 == null) break block27;
                                                }
                                                ** GOTO lbl46
                                            
                                                {
                                                    if (v3 /* !! */  <= 0) break block28;
                                                }
                                                v2 = var14_9;
                                                if (var2_2 <= 0L) continue;
                                                v2.remove();
                                                if (var10_8 != null) continue block22;
                                            }
                                            v3 /* !! */  = (long)Nuker.l.level.getBlockState(var16_11).isAir();
                                        }
                                        
                                        v4 = var10_8;
lbl46:
                                        // 2 sources

                                        if (v4 == null) break block29;
                                    
                                        {
                                            if (v3 /* !! */  != false) break block30;
                                        }
                                        v2 = var14_9;
                                        if (var2_2 >= 0L) break;
                                    }
                                    v2.remove();
                                    if (var10_8 != null) continue;
                                }
                                v9 = new Object[2];
                                v9[1] = var17_12.b;
                                v9[0] = var4_3;
                                v3 /* !! */  = (long)ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)914865160838456844L, (long)var2_2);
                            }
                            var18_13 = v3 /* !! */ ;
                            
                            if (var18_13 == -1) {
                                continue;
                            }
                        
                            var19_14 = var16_11.below();
                            var20_15 = Nuker.l.level.getBlockState(var19_14).getBlock();
                            
                            v11 = var10_8;
                            if (var2_2 <= 0L) break block31;
                            if (v11 == null) break block32;
                        
                            {
                                v14 = new Object[3];
                                v14[2] = var6_4;
                                v14[1] = var20_15;
                                v14[0] = var17_12.b;
                                if (ZkmStringPool.a("r", (Object)v14, (long)968244618037141519L, (long)var2_2) != false) break block33;
                            }
                            var14_9.remove();
                        }
                        v11 = var10_8;
                    }
                    if (v11 != null) continue;
                }
                var21_16 = new Vec3((double)var19_14.getX() + 0.5, (double)var19_14.getY() + 1.0, (double)var19_14.getZ() + 0.5);
                
                if (var10_8 == null) break block34;
            
                {
                    if (!(var13_7.distanceTo(var21_16) > var11_6)) break;
                    continue;
                }
                break;
            }
            Nuker.l.options.keyAttack.setDown(false);
            this.aC = var19_14;
            this.aD = Direction.UP;
            this.aF = null;
            this.aJ = true;
            this.aK = var16_11;
            this.aL = var17_12.b;
            var14_9.remove();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = bb ^ l;
        BlockState blockState = Nuker.l.level.getBlockState(blockPos);
        float f = Nuker.l.player.getMainHandItem().getDestroySpeed(blockState);
        CallSite callSite = ZkmStringPool.a("r", (long)-3683514838253531442L, (long)l);
        int n = -1;
        float f2 = f;
        int n2 = 0;
        while (n2 < 0) {
            CallSite callSite2;
            block10: {
                block11: {
                    block9: {
                        ItemStack itemStack;
                        block8: {
                            ItemStack itemStack2 = Nuker.l.player.getInventory().getItem(n2);
                            
                            itemStack = itemStack2;
                            if (callSite == null) break block8;
                        
                            {
                                if (itemStack.isEmpty() && l > 0L) break block9;
                            }
                            itemStack = itemStack2;
                        }
                        float f3 = itemStack.getDestroySpeed(blockState);
                        
                        callSite2 = callSite;
                        if (l < 0L) break block10;
                        if (callSite2 == null) break block11;
                        if (!(f3 > f2)) break block9;
                    
                        f2 = f3;
                        n = n2;
                    }
                    ++n2;
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) continue;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void G(Object[] objectArray) {
        block11: {
            Nuker nuker;
            long l;
            long l2;
            RenderHelper renderHelper;
            block9: {
                block10: {
                    Nuker nuker2;
                    renderHelper = (RenderHelper)objectArray[0];
                    l2 = (Long)objectArray[1];
                    long l3 = l2 = bb ^ l2;
                    long l4 = l3 ^ 0x15A4352E5A24L;
                    long l5 = l3 ^ 0x7AB910CE3D62L;
                    long l6 = l3 ^ 0x372CC70ACBDCL;
                    l = l3 ^ 0xF73757D81FBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3539437728652948273L, (long)l2);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l6;
                    objectArray2[0] = renderHelper;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)3690037870609514993L, (long)l2);
                    CallSite callSite2 = callSite;
                    
                    nuker = this;
                    if (callSite2 == null) break block9;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray3, (long)3659269539423057427L, (long)l2) == false) break block10;
                
                    BlockPos blockPos = ((ClientPlayerInteractionManagerAccessor)Nuker.l.gameMode).getDestroyBlockPos();
                    
                    if (blockPos == null) break block10;
                
                    float f = Mth.clamp((float)((float)Nuker.l.gameMode.getDestroyStage() * 0.1f), (float)0.0f, (float)1.0f);
                    
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = Float.valueOf(f);
                    objectArray4[2] = blockPos;
                    objectArray4[1] = l4;
                    objectArray4[0] = renderHelper;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)3465454812992808900L, (long)l2);
                    if (l2 < 0L) break block11;
                    nuker2 = this;
                
                    {
                        if (!nuker2.E.a().booleanValue()) break block10;
                    }
                    this.aU.put(blockPos, System.currentTimeMillis());
                }
                nuker = this;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = renderHelper;
            objectArray5[0] = l;
            ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray5, (long)3526622555373385395L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void H(Object[] var1_1) {
        block35: {
            block36: {
                block34: {
                    block33: {
                        block32: {
                            var4_2 = (RenderHelper)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            v0 = var2_3 = Nuker.bb ^ var2_3;
                            var5_4 = v0 ^ 138151386608049L;
                            var7_5 = v0 ^ 78140175546957L;
                            var9_6 = ZkmStringPool.a("r", (long)271058866457952749L, (long)var2_3);
                            
                            v1 = this.A.a();
                        
                            {
                                if (!v1) ** GOTO lbl28
                                v5 = this;
                                if (var2_3 <= 0L) break block32;
                            }
                            if (ZkmStringPool.a("\u00fd", (Object)v5, (long)14163226163089201L, (long)var2_3) == false) ** GOTO lbl28
                            v5 = this;
                        }
                        
                        if (v5.aN != null) break block33;
lbl28:
                        // 3 sources

                        return;
                    
                    }
                    
                    v7 = Nuker.l.gameMode;
                
                    {
                        if (!v7.isDestroying()) break block34;
                    }
                    v10 = ((ClientPlayerInteractionManagerAccessor)Nuker.l.gameMode).getDestroyBlockPos();
                    break block36;
                }
                v10 = null;
            }
            var10_7 = v10;
            
            v11 = this;
        
            {
                if (v11.aN.equals((Object)var10_7)) break block35;
                v16 = this;
            }
            v17 = new Object[2];
            v17[1] = v16.aN;
            v17[0] = var5_4;
            if (ClientComponent129.b(v17)) {
                v18 = new Object[10];
                v18[9] = Float.valueOf(1.0f);
                v18[8] = 0;
                v18[7] = Float.valueOf(0.0f);
                v18[6] = LinesTrianglesMode2.Full;
                v18[5] = Float.valueOf(this.ag.a((Object[])new Object[0]).d);
                v18[4] = var7_5;
                v18[3] = Float.valueOf(this.ag.a((Object[])new Object[0]).c);
                v18[2] = this.ag.a((Object[])new Object[0]).b;
                v18[1] = new AABB(this.aN);
                v18[0] = var4_2;
                this.C.n(v18);
            }
        }
        var11_8 = this.aO.iterator();
        while (true) {
            if (!var11_8.hasNext()) {
                return;
            }
            var12_9 = (BlockPos)var11_8.next();
            
            if (var12_9.equals((Object)var10_7)) continue;
        
            v20 = new Object[2];
            v20[1] = var12_9;
            v20[0] = var5_4;
            if (!ClientComponent129.b(v20)) continue;
            v21 = new Object[10];
            v21[9] = Float.valueOf(0.5f);
            v21[8] = 0;
            v21[7] = Float.valueOf(0.0f);
            v21[6] = LinesTrianglesMode2.Full;
            v21[5] = Float.valueOf(this.ag.a((Object[])new Object[0]).d);
            v21[4] = var7_5;
            v21[3] = Float.valueOf(this.ag.a((Object[])new Object[0]).c);
            v21[2] = this.ag.a((Object[])new Object[0]).b;
            v21[1] = new AABB(var12_9);
            v21[0] = var4_2;
            this.C.n(v21);
        }
    }

    private ClientAccessor25 a(Object[] objectArray) {
        ClientAccessor25 clientAccessor25;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        
        clientAccessor25 = this.J.a() == NCPGrimMode4.NCP ? ClientComponent89.a : ClientComponent96.a;
    
        return clientAccessor25;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-8885142559449430370L, (long)l);
        
        bl = this.N.a();
        if (callSite == null) return bl;
    
        {
            if (!bl) return true;
            if (this.ad.a() != WhitelistBlacklistMode.CropFarmer) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        boolean bl;
        Nuker nuker;
        CallSite callSite;
        long l;
        Block block;
        block20: {
            WhitelistBlacklistMode whitelistBlacklistMode;
            Enum enum_;
            block18: {
                block19: {
                    block = (Block)objectArray[0];
                    l = (Long)objectArray[1];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)-1272922030665454470L, (long)l);
                    
                    enum_ = this.ad.a();
                    whitelistBlacklistMode = WhitelistBlacklistMode.Blacklist;
                    if (callSite == null) break block18;
                
                    {
                        if (enum_ != whitelistBlacklistMode) break block19;
                        if (!this.ae.a(new Object[0]).contains(block)) return true;
                    }
                    return false;
                }
                
                nuker = this;
                if (l <= 0L) break block20;
                enum_ = nuker.ad.a();
                whitelistBlacklistMode = WhitelistBlacklistMode.Whitelist;
            
            }
            if (enum_ != whitelistBlacklistMode) return true;
            nuker = this;
        }
        
        bl = nuker.ae.a(new Object[0]).contains(block);
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            return false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(Object[] objectArray) {
        Object object;
        Nuker nuker;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                long l2 = l = bb ^ l;
                long l3 = l2 ^ 0x1B9B9E2D7C50L;
                long l4 = l2 ^ 0x77FB071A85DAL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7817992452541197905L, (long)l);
                
                nuker = this;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray2, (long)-8012073576661080090L, (long)l) != CreativeGhostMode.Ghost) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                object = ZkmStringPool.a("r", (Object)objectArray3, (long)-8069936360709169087L, (long)l);
                return object;
            }
            nuker = this;
        }
        object = nuker.M.a(new Object[0]);
        return object;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] var1_1) {
        block62: {
            block59: {
                block60: {
                    block61: {
                        block58: {
                            block57: {
                                block55: {
                                    block56: {
                                        block54: {
                                            var3_2 = (Long)var1_1[0];
                                            var2_3 = (BlockPos)var1_1[1];
                                            v0 = var3_2 = Nuker.bb ^ var3_2;
                                            var5_4 = v0 ^ 8455212474123L;
                                            var7_5 = v0 ^ 44813591226676L;
                                            var9_6 = v0 ^ 94266259164178L;
                                            var11_7 = v0 ^ 18543052992967L;
                                            var13_8 = v0 ^ 52967132564052L;
                                            v1 = new Object[1];
                                            v1[0] = var11_7;
                                            var16_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)6473023760759026552L, (long)var3_2);
                                            var15_10 = ZkmStringPool.a("r", (long)6577414889316227432L, (long)var3_2);
                                            
                                            v2 = new Object[3];
                                            v2[2] = (double)var16_9;
                                            v2[1] = var13_8;
                                            v2[0] = var2_3;
                                            v3 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)6457957857319071585L, (long)var3_2);
                                            if (var15_10 == null) break block54;
                                            if (v3 /* !! */  == false) {
                                                return false;
                                            }
                                        
                                            v3 /* !! */  = (CallSite)this.ab.a();
                                        }
                                        
                                        if (var15_10 == null) break block55;
                                        if (v3 /* !! */  == false) break block56;
                                        ** GOTO lbl42
                                    
                                    }
                                    v11 = new Object[2];
                                    v11[1] = var2_3;
                                    v11[0] = var7_5;
                                    v3 /* !! */  = (CallSite)ClientComponent129.b(v11);
                                }
                                
                                v7 = var15_10;
lbl69:
                                // 2 sources

                                if (v7 == null) return (boolean)v3 /* !! */ ;
                                if (v3 /* !! */  != false) break block57;
                            
                                v3 /* !! */  = (CallSite)false;
                                return (boolean)v3 /* !! */ ;
                            }
                            var18_11 = Nuker.l.level.getBlockState(var2_3);
                            
                            v13 = this.ad.a();
                            v14 = WhitelistBlacklistMode.Bed;
                            v15 = var15_10;
                            if (var3_2 > 0L) {
                                if (v15 == null) break block58;
                                if (v13 == v14) {
                                    return false;
                                }
                            }
                            ** GOTO lbl99
                        
                            v13 = this.ad.a();
                            v14 = WhitelistBlacklistMode.Vein;
                        }
                        
                        if (var3_2 <= 0L) break block59;
                        v15 = var15_10;
lbl99:
                        // 2 sources

                        if (v15 == null) break block59;
                        if (v13 != v14) break block60;
                        ** GOTO lbl105
                    
                    }
                    
                    if (v19.aq.contains(var2_3) == false) return false;
                    if (var18_11.getBlock() != this.ap) return false;
                    return true;
                
                }
                
                v25 = this;
                if (var3_2 <= 0L || var15_10 == null) break block62;
                v13 = v25.ad.a();
                v14 = WhitelistBlacklistMode.CropFarmer;
            
            }
            
            if (v13 == v14) {
                v27 = new Object[2];
                v27[1] = var5_4;
                v27[0] = var18_11;
                return (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)v27, (long)6625800517289109301L, (long)var3_2);
            }
        
            v25 = this;
        }
        
        v29 = new Object[2];
        v29[1] = var9_6;
        v29[0] = var18_11.getBlock();
        v30 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v25, (Object)v29, (long)6493228347475846692L, (long)var3_2);
        if (var15_10 == null) return (boolean)v30 /* !! */ ;
        if (v30 /* !! */  == false) {
            return false;
        }
    
        v30 /* !! */  = (CallSite)true;
        return (boolean)v30 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        Nuker nuker;
        CallSite callSite;
        long l;
        BlockPos blockPos;
        long l2;
        block7: {
            l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = (l2 = bb ^ l2) ^ 0x55020E134749L;
            callSite = ZkmStringPool.a("r", (long)-1941424627567974623L, (long)l2);
            
            nuker = this;
            if (callSite == null) break block7;
        
            {
                if (nuker.ad.a() != WhitelistBlacklistMode.Vein) return false;
            }
            nuker = this;
        }
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockPos;
        objectArray2[0] = l;
        Object object = ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray2, (long)-1864027137738706001L, (long)l2);
        if (callSite == null) return object;
        if (!object) return false;
        return 1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean q(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        BlockState blockState = (BlockState)objectArray[1];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)564844680118814201L, (long)l);
        
        bl = blockState.is(BlockItemTags.COAL_ORES.block());
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (blockState.is(BlockTags.COPPER_ORES)) return true;
        }
        if (blockState.is(BlockTags.IRON_ORES)) return true;
        if (blockState.is(BlockTags.GOLD_ORES)) return true;
        if (blockState.is(BlockItemTags.REDSTONE_ORES.block())) return true;
        if (blockState.is(BlockItemTags.LAPIS_ORES.block())) return true;
        if (blockState.is(BlockItemTags.DIAMOND_ORES.block())) return true;
        if (blockState.is(BlockItemTags.EMERALD_ORES.block())) return true;
        if (blockState.is((Object)Blocks.NETHER_QUARTZ_ORE)) return true;
        if (!blockState.is((Object)Blocks.ANCIENT_DEBRIS)) return false;
        return true;
    }

    private boolean t(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                BlockPos blockPos = (BlockPos)objectArray[0];
                long l = (Long)objectArray[1];
                double d2 = (Double)objectArray[2];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6335498458491655620L, (long)l);
                
                double d3 = ClientComponent102.a(new Object[]{Nuker.l.player}).distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5) - d2 * d2;
                d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                if (callSite == null) break block2;
                if (d > 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    private int d(Object[] objectArray) {
        return (int)Math.ceil(Nuker.l.player.getY() - 1.0E-5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean u(Object[] var1_1) {
        block55: {
            block56: {
                block53: {
                    block54: {
                        block51: {
                            block52: {
                                block49: {
                                    block50: {
                                        var4_2 = (BlockState)var1_1[0];
                                        var2_3 = (Long)var1_1[1];
                                        var2_3 = Nuker.bb ^ var2_3;
                                        var6_4 = var4_2.getBlock();
                                        var5_5 = ZkmStringPool.a("r", (long)4417184769215922019L, (long)var2_3);
                                        
                                        v0 = var6_4 instanceof CropBlock;
                                        if (var5_5 == null) break block49;
                                        if (!v0) break block50;
                                    
                                        var7_6 = (CropBlock)var6_4;
                                        return var7_6.isMaxAge(var4_2);
                                    }
                                    v0 = var6_4 instanceof NetherWartBlock;
                                }
                                
                                v2 = var5_5;
                                if (var2_3 >= 0L) {
                                    if (v2 == null) break block51;
                                }
                                ** GOTO lbl46
                            
                                {
                                    if (!v0) break block52;
                                    v7 = (Integer)var4_2.getValue((Property)NetherWartBlock.AGE);
                                    if (var5_5 == null) return (boolean)v7;
                                }
                                if (v7 != 3) return (boolean)0;
                                return (boolean)1;
                            }
                            v0 = var6_4 instanceof CocoaBlock;
                        }
                        
                        v2 = var5_5;
lbl46:
                        // 2 sources

                        if (var2_3 > 0L) {
                            if (v2 == null) break block53;
                        }
                        ** GOTO lbl71
                    
                        {
                            if (!v0) break block54;
                            v12 = (Integer)var4_2.getValue((Property)CocoaBlock.AGE);
                            if (var5_5 == null) return (boolean)v12;
                        }
                        if (v12 != 2) return (boolean)0;
                        return (boolean)1;
                    }
                    v0 = var6_4 instanceof SweetBerryBushBlock;
                }
                
                v2 = var5_5;
lbl71:
                // 2 sources

                if (var2_3 > 0L) {
                    if (v2 == null) break block55;
                }
                ** GOTO lbl96
            
                {
                    if (!v0) break block56;
                    v17 = (Integer)var4_2.getValue((Property)SweetBerryBushBlock.AGE);
                    if (var5_5 == null) return (boolean)v17;
                }
                if (v17 != 3) return (boolean)0;
                return (boolean)1;
            }
            v0 = var6_4 instanceof PitcherCropBlock;
        }
        
        v2 = var5_5;
lbl96:
        // 2 sources

        if (v2 == null) return v0;
    
        {
            if (v0 == false) return false;
            v22 = (Integer)var4_2.getValue((Property)PitcherCropBlock.AGE);
            if (var5_5 == null) return (boolean)v22;
        }
        if (v22 != 4) return (boolean)0;
        return (boolean)1;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Item a(Object[] var0) {
        block49: {
            block50: {
                block47: {
                    block48: {
                        block45: {
                            block46: {
                                block43: {
                                    block44: {
                                        block41: {
                                            block42: {
                                                block39: {
                                                    block40: {
                                                        block37: {
                                                            block38: {
                                                                var1_1 = (Block)var0[0];
                                                                var2_2 = (Long)var0[1];
                                                                var2_2 = Nuker.bb ^ var2_2;
                                                                var4_3 = ZkmStringPool.a("r", (long)-5239208860077656731L, (long)var2_2);
                                                                
                                                                v0 = var1_1;
                                                                v1 = Blocks.WHEAT;
                                                                if (var4_3 == null) break block37;
                                                            
                                                                if (v0 != v1) break block38;
                                                                return Items.WHEAT_SEEDS;
                                                            }
                                                            v0 = var1_1;
                                                            v1 = Blocks.CARROTS;
                                                        }
                                                        
                                                        v4 = var4_3;
                                                        if (var2_2 <= 0L) ** GOTO lbl40
                                                        if (v4 == null) break block39;
                                                    
                                                        if (v0 != v1) break block40;
                                                        return Items.CARROT;
                                                    }
                                                    v0 = var1_1;
                                                    v1 = Blocks.POTATOES;
                                                }
                                                
                                                v4 = var4_3;
lbl40:
                                                // 2 sources

                                                if (var2_2 <= 0L) ** GOTO lbl56
                                                if (v4 == null) break block41;
                                            
                                                if (v0 != v1) break block42;
                                                return Items.POTATO;
                                            }
                                            v0 = var1_1;
                                            v1 = Blocks.BEETROOTS;
                                        }
                                        
                                        v4 = var4_3;
lbl56:
                                        // 2 sources

                                        if (var2_2 <= 0L) ** GOTO lbl72
                                        if (v4 == null) break block43;
                                    
                                        if (v0 != v1) break block44;
                                        return Items.BEETROOT_SEEDS;
                                    }
                                    v0 = var1_1;
                                    v1 = Blocks.NETHER_WART;
                                }
                                
                                v4 = var4_3;
lbl72:
                                // 2 sources

                                if (var2_2 <= 0L) ** GOTO lbl88
                                if (v4 == null) break block45;
                            
                                if (v0 != v1) break block46;
                                return Items.NETHER_WART;
                            }
                            v0 = var1_1;
                            v1 = Blocks.SWEET_BERRY_BUSH;
                        }
                        
                        v4 = var4_3;
lbl88:
                        // 2 sources

                        if (var2_2 < 0L) ** GOTO lbl105
                        if (v4 == null) break block47;
                    
                        if (v0 != v1) break block48;
                        return Items.SWEET_BERRIES;
                    }
                    v0 = var1_1;
                    v1 = Blocks.PITCHER_CROP;
                }
                
                if (var2_2 < 0L) break block49;
                v4 = var4_3;
lbl105:
                // 2 sources

                if (v4 == null) break block49;
            
                if (v0 != v1) break block50;
                return Items.PITCHER_POD;
            }
            v0 = var1_1;
            v1 = Blocks.TORCHFLOWER_CROP;
        }
        
        if (v0 != v1) return null;
        return Items.TORCHFLOWER_SEEDS;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean v(Object[] objectArray) {
        long l;
        Block block;
        block17: {
            boolean bl;
            Item item;
            Item item2;
            CallSite callSite;
            block15: {
                Item item3;
                block16: {
                    item3 = (Item)objectArray[0];
                    block = (Block)objectArray[1];
                    l = (Long)objectArray[2];
                    l = bb ^ l;
                    callSite = ZkmStringPool.a("r", (long)843254796652399004L, (long)l);
                    
                    item2 = item3;
                    item = Items.NETHER_WART;
                    if (callSite == null) break block15;
                
                    {
                        if (item2 != item) break block16;
                        if (block != Blocks.SOUL_SAND) return false;
                    }
                    return true;
                }
                item2 = item3;
                item = Items.SWEET_BERRIES;
            }
            
            if (item2 != item) break block17;
        
            {
                bl = block.defaultBlockState().isAir();
                if (callSite == null) return bl;
            }
            if (bl) return false;
            return true;
        }
        
        if (block != Blocks.FARMLAND) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int e(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        l = bb ^ l;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-6014593586529243480L, (long)l);
        while (n2 < 0) {
            block4: {
                block5: {
                    
                    if (l <= 0L) break block4;
                    if (Nuker.l.player.getInventory().getItem(n2).getItem() != item) break block5;
                    n = n2;
                    return n;
                
                }
                ++n2;
            }
            if (callSite != null) continue;
        }
        n = -1;
        if (l <= 0L) return n;
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void I(Object[] objectArray) {
        HitResult hitResult;
        long l;
        Iterator iterator;
        long l2;
        long l3;
        ClientComponent5 clientComponent5;
        block35: {
            clientComponent5 = (ClientComponent5)objectArray[0];
            l3 = (Long)objectArray[1];
            long l4 = l3 = bb ^ l3;
            long l5 = l4 ^ 0x5000C28FC826L;
            long l6 = l4 ^ 0x593A3D876F12L;
            long l7 = l4 ^ 0x3BBB153856B7L;
            long l8 = l4 ^ 0x642063C900CDL;
            l2 = l4 ^ 0x19FF9101BA3AL;
            long l9 = System.currentTimeMillis();
            CallSite callSite = ZkmStringPool.a("r", (long)-7088141804996206706L, (long)l3);
            iterator = this.ay.entrySet().iterator();
            while (iterator.hasNext()) {
                HitResult hitResult2;
                block34: {
                    BlockPos blockPos;
                    block33: {
                        block32: {
                            Object object;
                            DataRecord10 dataRecord10;
                            block30: {
                                block31: {
                                    block28: {
                                        block29: {
                                            Map.Entry entry = iterator.next();
                                            blockPos = (BlockPos)entry.getKey();
                                            dataRecord10 = (DataRecord10)entry.getValue();
                                            
                                            long l10 = l9 - dataRecord10.a - 60000L;
                                            object = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                                            if (callSite == null) break block28;
                                        
                                            {
                                                if (object <= 0) break block29;
                                            }
                                            iterator.remove();
                                            continue;
                                        }
                                        object = Nuker.l.level.getBlockState(blockPos).isAir();
                                    }
                                    
                                    if (callSite == null) break block30;
                                
                                    {
                                        if (object != false) break block31;
                                    }
                                    iterator.remove();
                                    continue;
                                }
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = dataRecord10.b;
                                objectArray2[0] = l5;
                                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6959948887824419369L, (long)l3);
                            }
                            l = object;
                            
                            if (l == -1) {
                                continue;
                            }
                        
                            Vec3 vec3 = ClientComponent102.a(new Object[]{Nuker.l.player});
                            
                            if (vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5) > this.M.a(new Object[0]) * this.M.a(new Object[0]) && callSite != null) continue;
                        
                            BlockPos blockPos2 = blockPos.below();
                            Block block = Nuker.l.level.getBlockState(blockPos2).getBlock();
                            
                            if (callSite == null) break block32;
                        
                            {
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = l6;
                                objectArray3[1] = block;
                                objectArray3[0] = dataRecord10.b;
                                if (ZkmStringPool.a("r", (Object)objectArray3, (long)-7010715931148536876L, (long)l3) != false) break block33;
                            }
                            iterator.remove();
                        }
                        if (callSite != null) continue;
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l8;
                    CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6956463080807616026L, (long)l3);
                    Object[] objectArray5 = new Object[8];
                    objectArray5[7] = 0.0;
                    objectArray5[6] = (double)this.M.a(new Object[0]);
                    objectArray5[5] = true;
                    objectArray5[4] = l7;
                    objectArray5[3] = false;
                    objectArray5[2] = callSite2;
                    objectArray5[1] = blockPos;
                    objectArray5[0] = null;
                    hitResult = ModeComponent3.b(objectArray5);
                    
                    hitResult2 = hitResult;
                    if (callSite == null) break block34;
                    if (hitResult2 == null) continue;
                
                    hitResult2 = hitResult;
                }
                
                if (hitResult2.getType() != HitResult.Type.BLOCK) {
                    continue;
                }
                break block35;
            
            }
            return;
        }
        
        iterator.remove();
        this.aA = (BlockHitResult)hitResult;
        this.aB = (int)l;
        if (this.L.a() == false) return;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = this.aA.getLocation();
        objectArray6[0] = l2;
        clientComponent5.c(objectArray6);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block79: {
            block78: {
                block76: {
                    block77: {
                        block74: {
                            boolean bl2;
                            block75: {
                                boolean bl3;
                                boolean bl4;
                                block73: {
                                    block72: {
                                        Object object;
                                        block71: {
                                            Object object2;
                                            block68: {
                                                block70: {
                                                    block69: {
                                                        Nuker nuker;
                                                        long l2;
                                                        block66: {
                                                            long l3;
                                                            block67: {
                                                                l = (Long)objectArray[0];
                                                                long l4 = l;
                                                                long l5 = l4 ^ 0x460BEEF122CEL;
                                                                l3 = l4 ^ 0x62394640A034L;
                                                                l2 = l4 ^ 0x718E71C24398L;
                                                                callSite = ZkmStringPool.a("r", (long)-6032427265970147737L, (long)l);
                                                                
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l5;
                                                                object2 = this.C.a(objectArray2);
                                                                if (callSite == null) break block66;
                                                            
                                                                {
                                                                    if (object2) break block67;
                                                                    return false;
                                                                }
                                                            }
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = l3;
                                                            object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5792105473537119419L, (long)l);
                                                        }
                                                        
                                                        if (callSite == null) break block68;
                                                    
                                                        {
                                                            if (object2) break block69;
                                                            nuker = this;
                                                        }
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l2;
                                                        if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray4, (long)-5834677621841094610L, (long)l) == CreativeGhostMode.Creative) {
                                                            boolean bl5;
                                                            
                                                            bl5 = this.A.a();
                                                        
                                                            {
                                                                if (!bl5) break block70;
                                                            }
                                                            
                                                            if (this.aT.isEmpty()) break block70;
                                                        
                                                        }
                                                        break block70;
                                                    }
                                                    object2 = true;
                                                    break block68;
                                                }
                                                object2 = 0;
                                            }
                                            bl4 = object2;
                                            
                                            object = this.A.a();
                                            if (callSite == null) break block71;
                                        
                                            {
                                                if (!object) break block72;
                                                object = ZkmStringPool.a("\u00fd", (Object)this, (long)-5784824623063981893L, (long)l);
                                            }
                                        }
                                        if (object) {
                                            
                                            if (this.aN == null) break block72;
                                            bl3 = true;
                                            break block73;
                                        
                                        }
                                    }
                                    bl3 = false;
                                }
                                bl2 = bl3;
                                
                                bl = bl4;
                                if (callSite == null) break block74;
                            
                                {
                                    if (!bl) break block75;
                                    if (!(this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) return true;
                                }
                            }
                            bl = bl2;
                        }
                        
                        if (callSite == null) break block76;
                    
                        {
                            if (!bl) break block77;
                            if (!(this.ag.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) return true;
                        }
                    }
                    bl = this.E.a();
                }
                
                if (callSite == null) break block78;
            
                {
                    if (!bl) return false;
                }
                bl = this.aU.isEmpty();
            }
            
            if (callSite == null) break block79;
        
            {
                if (bl) return false;
            }
            bl = this.G.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block79: {
            block78: {
                block76: {
                    block77: {
                        block74: {
                            boolean bl2;
                            block75: {
                                boolean bl3;
                                boolean bl4;
                                block73: {
                                    block72: {
                                        Object object;
                                        block71: {
                                            Object object2;
                                            block68: {
                                                block70: {
                                                    block69: {
                                                        Nuker nuker;
                                                        long l2;
                                                        block66: {
                                                            long l3;
                                                            block67: {
                                                                l = (Long)objectArray[0];
                                                                long l4 = l;
                                                                long l5 = l4 ^ 0x4905FFD882D5L;
                                                                l3 = l4 ^ 0x6D375769002FL;
                                                                l2 = l4 ^ 0x7E8060EBE383L;
                                                                callSite = ZkmStringPool.a("r", (long)888207838816390780L, (long)l);
                                                                
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l5;
                                                                object2 = this.C.a(objectArray2);
                                                                if (callSite == null) break block66;
                                                            
                                                                {
                                                                    if (object2) break block67;
                                                                    return false;
                                                                }
                                                            }
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = l3;
                                                            object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1118372428730387294L, (long)l);
                                                        }
                                                        
                                                        if (callSite == null) break block68;
                                                    
                                                        {
                                                            if (object2) break block69;
                                                            nuker = this;
                                                        }
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l2;
                                                        if (ZkmStringPool.a("\u00fd", (Object)nuker, (Object)objectArray4, (long)1088745844935768117L, (long)l) == CreativeGhostMode.Creative) {
                                                            boolean bl5;
                                                            
                                                            bl5 = this.A.a();
                                                        
                                                            {
                                                                if (!bl5) break block70;
                                                            }
                                                            
                                                            if (this.aT.isEmpty()) break block70;
                                                        
                                                        }
                                                        break block70;
                                                    }
                                                    object2 = true;
                                                    break block68;
                                                }
                                                object2 = 0;
                                            }
                                            bl4 = object2;
                                            
                                            object = this.A.a();
                                            if (callSite == null) break block71;
                                        
                                            {
                                                if (!object) break block72;
                                                object = ZkmStringPool.a("\u00fd", (Object)this, (long)1126783542802448544L, (long)l);
                                            }
                                        }
                                        if (object) {
                                            
                                            if (this.aN == null) break block72;
                                            bl3 = true;
                                            break block73;
                                        
                                        }
                                    }
                                    bl3 = false;
                                }
                                bl2 = bl3;
                                
                                bl = bl4;
                                if (callSite == null) break block74;
                            
                                {
                                    if (!bl) break block75;
                                    if (this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) return true;
                                }
                            }
                            bl = bl2;
                        }
                        
                        if (callSite == null) break block76;
                    
                        {
                            if (!bl) break block77;
                            if (this.ag.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) return true;
                        }
                    }
                    bl = this.E.a();
                }
                
                if (callSite == null) break block78;
            
                {
                    if (!bl) return false;
                }
                bl = this.aU.isEmpty();
            }
            
            if (callSite == null) break block79;
        
            {
                if (bl) return false;
            }
            bl = this.G.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    private /* synthetic */ double lambda$ghostTick$1(Vec3 vec3, BlockPos blockPos) {
        int n;
        double d;
        long l = bb ^ 0x4C38FDB8914BL;
        
        d = vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        n = this.ac.a() == ClosestFurthestMode.Closest ? 1 : -1;
    
        return d * (double)n;
    }

    private static /* synthetic */ double lambda$ghostTick$0(BlockPos blockPos) {
        return -1 * blockPos.getY();
    }

    private /* synthetic */ double lambda$onRotateCreative$1(Vec3 vec3, BlockPos blockPos) {
        int n;
        double d;
        long l = bb ^ 0x35B37B05BB7DL;
        
        d = vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        n = this.ac.a() == ClosestFurthestMode.Closest ? 1 : -1;
    
        return d * (double)n;
    }

    private static /* synthetic */ double lambda$onRotateCreative$0(BlockPos blockPos) {
        return -1 * blockPos.getY();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$4(BlockPos blockPos, boolean bl, Item item) {
        Object object;
        long l;
        long l2 = l = bb ^ 0x3E3BAB0E633L;
        long l3 = l2 ^ 0x214B057D86A9L;
        long l4 = l2 ^ 0x5E91084D65B3L;
        CallSite callSite = ZkmStringPool.a("r", (long)1730135499458435629L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = bl;
        objectArray2[3] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1923138276830977774L, (long)l);
        objectArray2[2] = l3;
        objectArray2[1] = (double)this.M.a(new Object[0]);
        objectArray2[0] = blockPos;
        ClientComponent129.b(objectArray2);
        CallSite callSite2 = callSite;
        
        object = item;
        if (callSite2 == null) return;
    
        {
            if (object == null) return;
        }
        object = this.ay.put(blockPos, new DataRecord10(System.currentTimeMillis(), item));
    }

    private /* synthetic */ double lambda$onRotate$3(Vec3 vec3, BlockPos blockPos) {
        int n;
        double d;
        long l = bb ^ 0x34B47FB78CDEL;
        
        d = vec3.distanceToSqr((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5);
        n = this.ac.a() == ClosestFurthestMode.Closest ? 1 : -1;
    
        return d * (double)n;
    }

    private static /* synthetic */ double lambda$onRotate$2(BlockPos blockPos) {
        return -1 * blockPos.getY();
    }

    private /* synthetic */ boolean lambda$onRotate$1(BlockPos blockPos) {
        Object object;
        block2: {
            block3: {
                long l = bb ^ 0x6E3E51E8D2EDL;
                long l2 = l ^ 0x3E3055C730D2L;
                CallSite callSite = ZkmStringPool.a("r", (long)3232670615384846067L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = blockPos;
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3237546092008979054L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$onRotate$0(Map.Entry entry) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            block8: {
                l = bb ^ 0x2E69F018CF97L;
                callSite = ZkmStringPool.a("r", (long)3577688360290579337L, (long)l);
                
                bl = Nuker.l.level.getBlockState((BlockPos)entry.getKey()).isAir();
                if (callSite == null) break block7;
            
                if (!bl) break block8;
                return true;
            }
            long l2 = System.currentTimeMillis() - (Long)entry.getValue() - (long)(this.Z.a(new Object[0]) * 1000);
            bl = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
        }
        
        if (callSite == null) return bl;
        if (bl <= false) return false;
        return true;
    
    }

    private /* synthetic */ boolean lambda$renderFade$0(Map.Entry entry) {
        float f;
        block2: {
            block3: {
                long l = bb ^ 0xA20D9A9F5ACL;
                CallSite callSite = ZkmStringPool.a("r", (long)837006330053675442L, (long)l);
                
                float f2 = (float)(System.currentTimeMillis() - (Long)entry.getValue()) - 1000.0f * this.F.a(new Object[0]).floatValue();
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == null) break block2;
                if (f < 0) break block3;
            
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$renderCreative$0(Map.Entry entry) {
        boolean bl;
        long l;
        CallSite callSite;
        long l2;
        block24: {
            boolean bl2;
            block25: {
                boolean bl3;
                long l3;
                block22: {
                    block23: {
                        l2 = bb ^ 0x5FB4BA4E9BACL;
                        bl2 = Nuker.l.level.getBlockState((BlockPos)entry.getKey()).isAir();
                        callSite = ZkmStringPool.a("r", (long)7322273856192587698L, (long)l2);
                        
                        long l4 = System.currentTimeMillis() - (Long)entry.getValue() - 1000L;
                        l3 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                        if (callSite == null) break block22;
                        if (l3 <= 0) break block23;
                    
                        l3 = 1;
                        break block22;
                    }
                    l3 = 0;
                }
                l = l3;
                
                bl = bl2;
                if (callSite == null) break block24;
            
                {
                    if (!bl) break block25;
                    bl3 = this.E.a();
                }
                if (bl3) {
                    this.aU.putIfAbsent((BlockPos)entry.getKey(), System.currentTimeMillis());
                }
            }
            bl = bl2;
        }
        
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (l == false) return false;
        }
        return true;
    }

    static {
        bb = 90615614404864L;
        fb = new HashMap(13);
        x = new Nuker();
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

