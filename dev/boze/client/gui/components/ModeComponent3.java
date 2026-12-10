/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistanceAngleMode;
import dev.boze.client.enums.IdleSneakingMode2;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent134;
import dev.boze.client.gui.components.ClientComponent89;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent96;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.ClientAccessor25;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState4;
import dev.boze.client.utils.state.FloatState6;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeComponent3
implements ClientAccessor2,
MinecraftAccessor {
    public final ValueSetting4 a;
    public final ModeOption b;
    public final ToggleOption c;
    public final ModeOption d;
    public final ModeOption e;
    public final RangeSliderOption f;
    public final RangeSliderOption g;
    public final ValueSetting2 h;
    public final RangeSliderOption i;
    public final RangeSliderOption j;
    public final RangeSliderOption k;
    public final RangeSliderOption m;
    public final ToggleOption n;
    public final SliderOption o;
    public final SliderOption p;
    public final ToggleOption q;
    public final ToggleOption r;
    public final ValueSetting2 s;
    public final ValueSetting2 t;
    public final ModeOption u;
    public final ToggleOption v;
    public final ToggleOption w;
    private final OptionBase[] x;
    private IdleSneakingMode2 y;
    private final LongState16 z;
    private final LongState16 A;
    private static final long R = 117189196960287L;
    private static final Map U;

    public ModeComponent3() {
        long l;
        long l2 = l = R ^ 0x69356528A1AEL;
        long l3 = l2 ^ 0x29B2596C059EL;
        long l4 = l2 ^ 0x523B1ABA2FD1L;
        long l5 = l2 ^ 0x5A2C05EA23EL;
        long l6 = l2 ^ 0x90894390433L;
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 48);
        int n3 = (int)(l6 << 32 >>> 32);
        long l7 = l2 ^ 0x25512EA5E88L;
        this.a = new ValueSetting4("AntiCheat", "AntiCheat settings");
        this.b = new ModeOption(l4, "Mode", NCPGrimMode2.Grim, "The anti-cheat mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n - Ghost: For legit servers\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = R ^ 0x30A7803C0187L;
                    long l2 = l ^ 0xE2A3253599L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2958142442070857207L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-3044639183240249154L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        }, this.a);
        this.c = new ToggleOption("MultiTask", false, "Place while already using items", l7, this::a, this.a);
        this.d = new ModeOption(l4, "GhostRotate", MouseMode.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n", this::b, this.a);
        this.e = new ModeOption(l4, "AimPoint", DistanceAngleMode.Distance, "Aim point to use\n - Distance: Point closest to you\n - Angle: Point with the smallest angle to you\n", this::b, this.a);
        this.f = new RangeSliderOption("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n, 5.0, 0.1, "Aim speed", (char)n2, this::b, this.a, n3);
        this.g = new RangeSliderOption("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n, 0.95, 0.01, "Scale block's bounding box to aim within\nRecommended to keep close to max\n", (char)n2, this::b, this.a, n3);
        this.h = new ValueSetting2("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", this::b, this.a, l3);
        this.i = new RangeSliderOption("SwapDelay", new double[]{1.5, 3.0}, 0.0, (char)n, 10.0, 0.1, "Delay to swap in ticks", (char)n2, this::b, this.a, n3);
        this.j = new RangeSliderOption("PlaceDelay", new double[]{1.5, 3.0}, 0.0, (char)n, 10.0, 0.1, "Delay to place in ticks", (char)n2, this::b, this.a, n3);
        this.k = new RangeSliderOption("SneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n, 10.0, 0.1, "Delay (ticks) to hold sneak before placing on interactable blocks\nOnly applies in Ghost mode when placing against chests, ender chests, etc.\n", (char)n2, this::b, this.a, n3);
        this.m = new RangeSliderOption("UnsneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n, 10.0, 0.1, "Delay (ticks) to wait after placing before releasing sneak\nOnly applies in Ghost mode when placing against interactable blocks\n", (char)n2, this::b, this.a, n3);
        this.n = new ToggleOption("Rotate", true, "Rotate to place blocks", l7, this::a, this.a);
        this.o = new SliderOption("Reach", 4.5, 3.0, 6.0, 0.1, "Reach to place blocks within\n4.5 is vanilla\n5-6 may work on some servers\n", this::a, this.a, l5);
        this.p = new SliderOption("WallsReach", 0.0, 0.0, 6.0, 0.1, "Reach to place through walls within", () -> {
            boolean bl;
            long l = R ^ 0x155B6F0B4FF7L;
            long l2 = l ^ 0x45CAE96F80F8L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.a(objectArray) == NCPGrimMode2.NCP;
        
            return bl;
        }, this.a, l5);
        this.q = new ToggleOption("StrictDirection", true, "Strict direction check\nNeeded on most servers\n", l7, () -> {
            boolean bl;
            long l = R ^ 0x63B5E7534E1DL;
            long l2 = l ^ 0x332461378112L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.a(objectArray) != NCPGrimMode2.Ghost;
        
            return bl;
        }, this.a);
        this.r = new ToggleOption("AirPlace", false, "Place blocks against air\nWorks on 2b2t\n", l7, () -> {
            boolean bl;
            long l = R ^ 0x244D597544FL;
            long l2 = l ^ 0x52D553F39B40L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.a(objectArray) != NCPGrimMode2.Ghost;
        
            return bl;
        }, this.a);
        this.s = new ValueSetting2("PlaceRate", 4, 1, 8, 1, "Maximum blocks to place per tick\n1 is most consistent, but 3-4 tends to work on most servers\n", this::a);
        this.t = new ValueSetting2("Delay", 0, 0, 20, 1, "Ticks to wait between placement rounds\n0 means no delay\n", this::a);
        this.u = new ModeOption("Swap", SilentAltMode.Silent, "Mode for swapping to blocks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to block and back\nWhole inventory modes (you don't need to keep the block(s) in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::a);
        this.v = new ToggleOption("GrimBypass", false, "Bypass grim's item use check by sending a use item packet after swapping", l7, () -> {
            SilentAltMode silentAltMode;
            Enum enum_;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = R ^ 0x3758CAB7FA75L;
                    long l2 = l ^ 0x67C94CD3357AL;
                    callSite = ZkmStringPool.a("r", (long)3242757622601339387L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    enum_ = this.a(objectArray);
                    if (callSite != false) break block12;
                
                    {
                        if (enum_ != NCPGrimMode2.Grim) return false;
                    }
                    enum_ = this.u.a();
                }
                
                silentAltMode = SilentAltMode.Normal;
                if (callSite != false) break block13;
            
                {
                    if (enum_ == silentAltMode) return true;
                }
                enum_ = this.u.a();
                silentAltMode = SilentAltMode.Silent;
            }
            
            if (enum_ != silentAltMode) return false;
            return true;
        
        }, this.u);
        this.w = new ToggleOption("VanillaPlace", false, "Use vanilla interactBlock instead of packet place", l7, () -> false, this.a);
        this.x = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w};
        this.y = IdleSneakingMode2.IDLE;
        this.z = new LongState16();
        this.A = new LongState16();
    }

    public NCPGrimMode2 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = R ^ l) ^ 0xA419909290EL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-3951822462293451735L, (long)l) != false) {
            return NCPGrimMode2.Ghost;
        }
    
        return (NCPGrimMode2)this.b.a();
    }

    public boolean a() {
        boolean bl;
        long l = R ^ 0x3597F89169BL;
        long l2 = l ^ 0x53C8F9EDD994L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = this.a(objectArray) != NCPGrimMode2.Ghost;
    
        return bl;
    }

    public boolean b() {
        boolean bl;
        long l = R ^ 0x1A8E757D9A30L;
        long l2 = l ^ 0x4A1FF319553FL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = this.a(objectArray) == NCPGrimMode2.Ghost;
    
        return bl;
    }

    public boolean c() {
        return this.r.a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int a(Object[] objectArray) {
        NCPGrimMode2 nCPGrimMode2;
        ModeComponent3 modeComponent3;
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block15: {
            long l3;
            block16: {
                l2 = (Long)objectArray[0];
                long l4 = l2 = R ^ l2;
                l = l4 ^ 0x6DA5B4E71452L;
                l3 = l4 ^ 0x536C418C87A5L;
                callSite = ZkmStringPool.a("r", (long)876122254845669587L, (long)l2);
                
                bl = this.a();
                if (callSite != false) break block15;
            
                if (bl) break block16;
                return 1;
            }
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l3;
            objectArray3[1] = this.d(new Object[0]);
            objectArray3[0] = this.a((Object[])objectArray2).interactMode;
            bl = ClientComponent134.c(objectArray3);
        
        }
        
        if (!bl) {
            return 1;
        }
    
        
        modeComponent3 = this;
        if (callSite != false) return modeComponent3.s.a(new Object[0]);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        nCPGrimMode2 = modeComponent3.a(objectArray4);
    
        
        if (nCPGrimMode2 == NCPGrimMode2.NCP) {
            return Math.min(this.s.a(new Object[0]), 1 + FloatState6.a(new Object[0]));
        }
    
        modeComponent3 = this;
        return modeComponent3.s.a(new Object[0]);
    }

    public int b(Object[] objectArray) {
        return this.t.a(new Object[0]);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.x;
    }

    public boolean d(Object[] objectArray) {
        return this.n.a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public SilentAltMode a(Object[] objectArray) {
        ModeComponent3 modeComponent3;
        block5: {
            long l = (Long)objectArray[0];
            l = R ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7173431387929306013L, (long)l);
            
            modeComponent3 = this;
            if (callSite == false) return (SilentAltMode)modeComponent3.u.a();
        
            if (!modeComponent3.b()) break block5;
            return SilentAltMode.Normal;
        }
        modeComponent3 = this;
        return (SilentAltMode)modeComponent3.u.a();
    }

    public HitResult a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        HashSet hashSet = (HashSet)objectArray[1];
        BlockPos blockPos = (BlockPos)objectArray[2];
        long l2 = l = R ^ l;
        long l3 = l2 ^ 0x12A5C5E097E7L;
        long l4 = l2 ^ 0x33170EE046D0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ClientAccessor25 clientAccessor25 = this.a((Object[])objectArray2).ac;
        boolean bl = this.c();
        boolean bl2 = this.q.a();
        double d = this.o.a(new Object[0]);
        double d2 = this.p.a(new Object[0]);
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = d2;
        objectArray3[6] = d;
        objectArray3[5] = bl2;
        objectArray3[4] = l4;
        objectArray3[3] = bl;
        objectArray3[2] = clientAccessor25;
        objectArray3[1] = blockPos;
        objectArray3[0] = hashSet;
        return ModeComponent3.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HitResult b(Object[] objectArray) {
        ArrayList arrayList;
        long l;
        ClientAccessor25 clientAccessor25;
        block66: {
            long l2;
            boolean bl;
            block65: {
                block64: {
                    Direction direction2;
                    ArrayList<Direction> arrayList2;
                    long l3;
                    BlockPos blockPos;
                    block67: {
                        boolean bl2;
                        double d;
                        block63: {
                            long l4;
                            long l5;
                            double d2;
                            boolean bl3;
                            HashSet hashSet;
                            block61: {
                                block60: {
                                    block59: {
                                        int n;
                                        hashSet = (HashSet)objectArray[0];
                                        blockPos = (BlockPos)objectArray[1];
                                        clientAccessor25 = (ClientAccessor25)objectArray[2];
                                        bl = (Boolean)objectArray[3];
                                        l2 = (Long)objectArray[4];
                                        bl3 = (Boolean)objectArray[5];
                                        d = (Double)objectArray[6];
                                        d2 = (Double)objectArray[7];
                                        long l6 = l2 = R ^ l2;
                                        l5 = l6 ^ 0x9141BEE71B7L;
                                        l4 = l6 ^ 0x4A2166EEEEBL;
                                        l3 = l6 ^ 0x5BBAFA3D9532L;
                                        l = l6 ^ 0x14940189869DL;
                                        CallSite callSite = ZkmStringPool.a("r", (long)1922863207076174527L, (long)l2);
                                        
                                        n = blockPos.getY();
                                    
                                        {
                                            if (n <= ModeComponent3.l.level.getMaxY()) break block59;
                                            return null;
                                        }
                                    }
                                    
                                    
                                    if (!bl) break block60;
                                
                                    BooleanState4.c = true;
                                    break block61;
                                
                                }
                                BooleanState4.c = false;
                            }
                            arrayList2 = new ArrayList<Direction>(6);
                            for (Direction direction2 : Direction.values()) {
                                block62: {
                                    
                                    if (!BooleanState4.l) break block62;
                                
                                    {
                                        if (direction2 != Direction.DOWN) continue;
                                    }
                                }
                                BlockPos blockPos2 = blockPos.relative(direction2);
                                
                                
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = blockPos2;
                                objectArray2[1] = hashSet;
                                objectArray2[0] = l4;
                                if (!ModeComponent3.a(objectArray2)) continue;
                            
                            
                                {
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = bl3;
                                    objectArray3[2] = direction2.getOpposite();
                                    objectArray3[1] = l5;
                                    objectArray3[0] = blockPos2;
                                    if (!clientAccessor25.l(objectArray3)) continue;
                                }
                                arrayList2.add(direction2);
                            }
                            arrayList = new ArrayList(arrayList2.size());
                            
                            if (!(clientAccessor25 instanceof ClientComponent89)) break block63;
                        
                            ClientComponent89 clientComponent89 = (ClientComponent89)clientAccessor25;
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = d2;
                            objectArray4[0] = d;
                            clientComponent89.a(objectArray4);
                            break block67;
                        }
                        
                        bl2 = clientAccessor25 instanceof ClientComponent96;
                    
                        if (bl2) {
                            ClientComponent96 clientComponent96 = (ClientComponent96)clientAccessor25;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = d;
                            clientComponent96.a(objectArray5);
                        }
                    }
                    for (Direction direction3 : arrayList2) {
                        Object object;
                        ClientAccessor25 clientAccessor252;
                        boolean bl4;
                        direction2 = blockPos.relative(direction3);
                        boolean bl5 = ModeComponent3.l.level.getBlockState((BlockPos)direction2).isAir();
                        
                        bl4 = bl;
                    
                        {
                            if (bl4 != bl5) continue;
                        }
                        
                        clientAccessor252 = clientAccessor25;
                        object = bl5 ? blockPos : direction2;
                    
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = l3;
                        objectArray6[1] = direction3.getOpposite();
                        objectArray6[0] = object;
                        BlockHitResult blockHitResult = clientAccessor252.c(objectArray6);
                        
                        if (blockHitResult == null) continue;
                        arrayList.add(blockHitResult);
                    
                    }
                    
                    
                    if (!bl) break block64;
                
                
                    {
                        if (!arrayList.isEmpty()) break block64;
                    }
                    for (Direction direction4 : arrayList2) {
                        direction2 = blockPos.relative(direction4);
                        
                        if (ModeComponent3.l.level.getBlockState((BlockPos)direction2).isAir()) {
                            continue;
                        }
                    
                        Object[] objectArray7 = new Object[3];
                        objectArray7[2] = l3;
                        objectArray7[1] = direction4.getOpposite();
                        objectArray7[0] = direction2;
                        BlockHitResult blockHitResult = clientAccessor25.c(objectArray7);
                        
                        if (blockHitResult == null) continue;
                        arrayList.add(blockHitResult);
                    
                    }
                }
                
                if (!(clientAccessor25 instanceof ClientComponent89)) break block65;
            
                Iterator iterator = (ClientComponent89)clientAccessor25;
                ((ClientComponent89)((Object)iterator)).b(new Object[0]);
            }
            
            if (!bl) break block66;
        
            BooleanState4.c = false;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l;
        objectArray8[0] = arrayList;
        return clientAccessor25.b(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        BlockState blockState;
        long l;
        block59: {
            block58: {
                block57: {
                    BlockPos blockPos;
                    block55: {
                        boolean bl2;
                        HashSet hashSet;
                        block54: {
                            l = (Long)objectArray[0];
                            hashSet = (HashSet)objectArray[1];
                            blockPos = (BlockPos)objectArray[2];
                            l = R ^ l;
                            blockState = ModeComponent3.l.level.getBlockState(blockPos);
                            CallSite callSite = ZkmStringPool.a("r", (long)2857204358824254301L, (long)l);
                            
                            boolean bl3 = blockPos.equals((Object)ModeComponent3.l.player.blockPosition());
                            if (callSite != false) return bl3;
                            if (!bl3) break block54;
                            return false;
                        
                        }
                        
                        if (hashSet == null) break block55;
                    
                        
                        bl2 = hashSet.contains(blockPos);
                    
                        {
                            if (!bl2) break block55;
                            return true;
                        }
                    }
                    
                    
                    if (ClientComponent131.a.containsKey(blockPos)) {
                        return true;
                    }
                
                
                    
                    
                    if (blockState.isAir()) break block57;
                
                
                    {
                        boolean bl4 = blockState.getFluidState().isEmpty();
                        if (!bl4) break block57;
                    }
                    boolean bl5 = blockState.canBeReplaced();
                    if (bl5) {
                        return false;
                    }
                }
                
                
                if (!BooleanState4.c) break block58;
            
            
                {
                    if (blockState.isAir()) return true;
                }
            }
            
            
            if (!BooleanState4.d) break block59;
        
        
            {
                if (!blockState.getFluidState().isEmpty()) return true;
            }
        }
        
        
        if (blockState.isAir()) return false;
    
        bl = blockState.getFluidState().isEmpty();
    
        
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        int n;
        int n2;
        int n3;
        Vec3 vec3;
        block5: {
            long l = (Long)objectArray[0];
            vec3 = (Vec3)objectArray[1];
            long l2 = (l = R ^ l) ^ 0x2EA6D677B760L;
            n3 = (int)(l2 >>> 32);
            n2 = (int)(l2 << 32 >>> 48);
            n = (int)(l2 << 48 >>> 48);
            CallSite callSite = ZkmStringPool.a("r", (long)-8345135215143941088L, (long)l);
            
            bl = this.d(new Object[0]);
            if (callSite == false) return bl;
        
            if (bl) break block5;
            return true;
        }
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (int)((char)n);
        objectArray2[3] = (int)((char)n2);
        objectArray2[2] = n3;
        objectArray2[1] = vec3;
        objectArray2[0] = this;
        bl = ClientComponent134.a(objectArray2);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block11: {
            ModeComponent3 modeComponent3;
            block12: {
                CallSite callSite;
                long l;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = R ^ l2) ^ 0xA85CAD51141L;
                    callSite = ZkmStringPool.a("r", (long)4778000865227095733L, (long)l2);
                    
                    modeComponent3 = this;
                    if (callSite != false) break block10;
                
                    {
                        if (modeComponent3.y != IdleSneakingMode2.UNSNEAK) break block11;
                    }
                    modeComponent3 = this;
                }
                
                if (callSite != false) break block12;
            
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = this.m.d(new Object[0]) * 50.0;
                    objectArray2[0] = l;
                    if (!modeComponent3.A.a(objectArray2)) break block11;
                }
                ModeComponent3.l.options.keyShift.setDown(false);
                this.y = IdleSneakingMode2.IDLE;
                modeComponent3 = this;
            }
            modeComponent3.m.e(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        long l;
        block18: {
            ModeComponent3 modeComponent3;
            long l2;
            block17: {
                boolean bl;
                CallSite callSite;
                block16: {
                    block15: {
                        BlockHitResult blockHitResult;
                        long l3;
                        block14: {
                            BlockHitResult blockHitResult2 = (BlockHitResult)objectArray[0];
                            l2 = (Long)objectArray[1];
                            long l4 = l2 = R ^ l2;
                            l3 = l4 ^ 0x2B7CDAA3126CL;
                            l = l4 ^ 0x1DE052DE94E7L;
                            callSite = ZkmStringPool.a("r", (long)-4173408633438845435L, (long)l2);
                            
                            if (this.y == IdleSneakingMode2.UNSNEAK) {
                                return false;
                            }
                        
                            
                            blockHitResult = blockHitResult2;
                            if (callSite == false) break block14;
                            if (blockHitResult == null) break block15;
                        
                            blockHitResult = blockHitResult2;
                        }
                        
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = blockHitResult.getBlockPos();
                        objectArray2[0] = l3;
                        bl = ClientComponent94.e(objectArray2);
                        if (callSite == false) break block16;
                        if (!bl) break block15;
                    
                        bl = true;
                        break block16;
                    }
                    bl = false;
                }
                boolean bl2 = bl;
                
                boolean bl3 = bl2;
                if (callSite == false) return bl3;
                if (bl3) break block17;
                return true;
            
            }
            
            modeComponent3 = this;
        
            {
                if (modeComponent3.y != IdleSneakingMode2.IDLE) break block18;
            }
            ModeComponent3.l.options.keyShift.setDown(true);
            this.y = IdleSneakingMode2.SNEAKING;
            this.z.a(new Object[0]);
            return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.k.d(new Object[0]) * 50.0;
        objectArray3[0] = l;
        return this.z.a(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block6: {
            ModeComponent3 modeComponent3;
            block5: {
                long l = (Long)objectArray[0];
                l = R ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8359270973202232338L, (long)l);
                
                modeComponent3 = this;
                if (callSite == false) break block5;
            
                {
                    if (modeComponent3.y != IdleSneakingMode2.SNEAKING) break block6;
                }
                this.k.e(new Object[0]);
                this.y = IdleSneakingMode2.UNSNEAK;
                modeComponent3 = this;
            }
            modeComponent3.A.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block6: {
            block5: {
                ModeComponent3 modeComponent3;
                long l = (Long)objectArray[0];
                l = R ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1256835053919637857L, (long)l);
                
                modeComponent3 = this;
                if (callSite == false) break block5;
            
                {
                    if (modeComponent3.y == IdleSneakingMode2.IDLE) break block6;
                }
                ModeComponent3.l.options.keyShift.setDown(false);
                modeComponent3 = this;
            }
            modeComponent3.y = IdleSneakingMode2.IDLE;
        }
    }

    public boolean e(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = R ^ l;
        
        bl = this.y == IdleSneakingMode2.UNSNEAK;
    
        return bl;
    }

    static {
        long l = R ^ 0x37157A3D47ADL;
        U = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-7945055727361951798L, (long)l);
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

