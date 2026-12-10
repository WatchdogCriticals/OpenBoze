/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.vehicle.boat.Boat
 *  net.minecraft.world.level.block.BaseFireBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.CactusBlock
 *  net.minecraft.world.level.block.FenceBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.world.level.block.LadderBlock
 *  net.minecraft.world.level.block.LiquidBlock
 *  net.minecraft.world.level.block.PressurePlateBlock
 *  net.minecraft.world.level.block.SignBlock
 *  net.minecraft.world.level.block.SlimeBlock
 *  net.minecraft.world.level.block.SoulSandBlock
 *  net.minecraft.world.level.block.TripWireBlock
 *  net.minecraft.world.level.block.VineBlock
 *  net.minecraft.world.level.block.WallBlock
 *  net.minecraft.world.level.block.WebBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.LavaFluid
 *  net.minecraft.world.level.material.WaterFluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.utils.BlockHelper10;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData30;
import dev.boze.client.utils.data.ClientData46;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.SoulSandBlock;
import net.minecraft.world.level.block.TripWireBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.LavaFluid;
import net.minecraft.world.level.material.WaterFluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent147
implements MinecraftAccessor {
    private static final EntityDimensions a;
    private final BlockHelper10 b;
    public BlockHelper10 c;
    public final BlockPos d;
    private Vec3 e;
    private Vec3 f;
    private double g;
    private boolean h;
    private final ClientData46 i;
    private final HashMap j;
    public final HashMap k;
    private final ClientData30 m;
    public int n;
    public int o;
    private int p;
    public boolean q;
    public boolean r;
    private final ArrayList s;
    private static final long t;
    private static final Map w;

    public ClientComponent147(BlockPos blockPos, long l, ClientData46 clientData46, byte by) {
        block6: {
            ClientComponent147 clientComponent147;
            block7: {
                long l2 = (l << 8 | (long)by << 56 >>> 56) ^ t;
                CallSite callSite = ZkmStringPool.a("r", (long)1107859627955761256L, (long)l2);
                this.j = new HashMap();
                this.k = new HashMap();
                this.m = new ClientData30();
                CallSite callSite2 = callSite;
                
                this.n = 8192;
                this.o = 20;
                clientComponent147 = this;
                if (callSite2 == null) break block6;
                clientComponent147.s = new ArrayList();
                if (!ClientComponent147.l.player.onGround()) break block7;
            
                
                this.b = new BlockHelper10(BlockPos.containing((double)ClientComponent147.l.player.getX(), (double)(ClientComponent147.l.player.getY() + 0.5), (double)ClientComponent147.l.player.getZ()));
            
            }
            clientComponent147 = this;
        }
        clientComponent147.b = new BlockHelper10(BlockPos.containing((double)ClientComponent147.l.player.getX(), (double)ClientComponent147.l.player.getY(), (double)ClientComponent147.l.player.getZ()));
        this.d = blockPos;
        this.i = clientData46;
        this.j.put(new BlockHelper10(this.b), Float.valueOf(0.0f));
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(this.b(new Object[]{this.b}));
        objectArray[0] = this.b;
        this.m.b(objectArray);
    }

    public ClientComponent147(BlockPos blockPos, BlockPos blockPos2, ClientData46 clientData46, long l) {
        l = t ^ l;
        this.j = new HashMap();
        this.k = new HashMap();
        CallSite callSite = ZkmStringPool.a("r", (long)5507816628822668120L, (long)l);
        this.m = new ClientData30();
        this.n = 8192;
        this.o = 20;
        this.s = new ArrayList();
        this.b = new BlockHelper10(blockPos);
        this.d = blockPos2;
        this.i = clientData46;
        this.j.put(new BlockHelper10(this.b), Float.valueOf(0.0f));
        Object[] objectArray = new Object[2];
        objectArray[1] = Float.valueOf(this.b(new Object[]{this.b}));
        objectArray[0] = this.b;
        this.m.b(objectArray);
        CallSite callSite2 = callSite;
        
        if (ZkmStringPool.a("r", (long)5492955845771771534L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new String[5], (long)5697804546626723940L, (long)l);
        }
    
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = ClientComponent147.t ^ var2_2;
        var4_3 = v0 ^ 8842358132696L;
        var6_4 = v0 ^ 127665116808142L;
        var8_5 = v0 ^ 93174363655404L;
        var10_6 = ZkmStringPool.a("r", (long)-6132231586568137262L, (long)var2_2);
        
        if (this.q) {
            return;
        }
    
        block25: for (var11_7 = 0; var11_7 < this.n; ++var11_7) {
            
            
            v2 = this;
        
            v4 = new Object[1];
            v4[0] = var4_3;
            if (v2.p(v4)) break;
            ** GOTO lbl30
        
            v10 = new Object[2];
            v10[1] = this.c;
            v10[0] = var6_4;
            var12_8 = this.a(v10).iterator();
            while (true) {
                block30: {
                    if (!var12_8.hasNext()) continue block25;
                    var13_9 = (BlockHelper10)var12_8.next();
                    v11 = new Object[3];
                    v11[2] = var13_9;
                    v11[1] = var8_5;
                    v11[0] = this.c;
                    var14_10 = ((Float)this.j.get((Object)this.c)).floatValue() + this.a(v11);
                    
                    if (!this.j.containsKey((Object)var13_9)) break block30;
                
                    
                    cfr_temp_0 = ((Float)this.j.get((Object)var13_9)).floatValue() - var14_10;
                    v13 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                    ** GOTO lbl79
                
                }
                this.j.put(var13_9, Float.valueOf(var14_10));
                this.k.put(var13_9, this.c);
                v17 = new Object[2];
                v17[1] = Float.valueOf(var14_10 + this.b(new Object[]{var13_9}));
                v17[0] = var13_9;
                this.m.b(v17);
            }
        }
        this.p += var11_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        int n;
        int n2;
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        BlockPos blockPos2 = (BlockPos)objectArray[2];
        l = t ^ l;
        float[] fArray = new float[]{0.5f, 0.5f};
        CallSite callSite = ZkmStringPool.a("r", (long)-8230174131781029121L, (long)l);
        BlockPos[] blockPosArray = new BlockPos[]{blockPos, blockPos2};
        for (int i = 0; i < blockPosArray.length; ++i) {
            boolean bl;
            BlockPos blockPos3;
            block25: {
                Block block;
                block24: {
                    Block block2;
                    Block block3;
                    blockPos3 = blockPosArray[i];
                    block = ClientComponent147.l.level.getBlockState(blockPos3).getBlock();
                    
                    block3 = block;
                    block2 = Blocks.WATER;
                
                    {
                        if (block3 != block2) break block24;
                    }
                    int n3 = i;
                    fArray[n3] = fArray[n3] * 1.3164438f;
                    break block25;
                }
                
                if (block == Blocks.LAVA) {
                    int n4 = i;
                    fArray[n4] = fArray[n4] * 4.5395155f;
                }
            
            }
            
            bl = this.i.bZ();
        
            {
                if (bl) continue;
            }
            
            if (!(ClientComponent147.l.level.getBlockState(blockPos3.below()).getBlock() instanceof SoulSandBlock)) continue;
            int n5 = i;
            fArray[n5] = fArray[n5] * 2.5f;
            continue;
        
        }
        float f = fArray[0] + fArray[1];
        
        n2 = blockPos.getX();
        n = blockPos2.getX();
    
        if (n2 != n && blockPos.getZ() != blockPos2.getZ()) {
            f *= 1.4142135f;
        }
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ArrayList a(Object[] objectArray) {
        boolean bl;
        BlockPos blockPos;
        ArrayList<BlockHelper10> arrayList;
        block213: {
            CallSite callSite;
            long l;
            BlockHelper10 blockHelper10;
            long l2;
            block212: {
                block211: {
                    int n;
                    int n2;
                    long l3;
                    long l4;
                    block208: {
                        block209: {
                            boolean bl2;
                            BlockPos blockPos2;
                            block210: {
                                BlockPos blockPos3;
                                BlockPos blockPos4;
                                BlockPos blockPos5;
                                BlockPos blockPos6;
                                long l5;
                                long l6;
                                block214: {
                                    boolean bl3;
                                    block207: {
                                        block205: {
                                            block206: {
                                                BlockPos blockPos7;
                                                block203: {
                                                    long l7;
                                                    block204: {
                                                        BlockPos blockPos8;
                                                        block201: {
                                                            block202: {
                                                                BlockPos blockPos9;
                                                                block199: {
                                                                    block200: {
                                                                        BlockPos blockPos10;
                                                                        block197: {
                                                                            block198: {
                                                                                block195: {
                                                                                    long l8;
                                                                                    block196: {
                                                                                        block193: {
                                                                                            block194: {
                                                                                                block191: {
                                                                                                    block192: {
                                                                                                        block189: {
                                                                                                            block190: {
                                                                                                                int n3;
                                                                                                                int n4;
                                                                                                                long l9;
                                                                                                                long l10;
                                                                                                                block188: {
                                                                                                                    l2 = (Long)objectArray[0];
                                                                                                                    blockHelper10 = (BlockHelper10)((Object)objectArray[1]);
                                                                                                                    long l11 = l2 = t ^ l2;
                                                                                                                    l7 = l11 ^ 0x3FBED785062EL;
                                                                                                                    l6 = l11 ^ 0x664F4A1C0A57L;
                                                                                                                    l4 = l11 ^ 0x5F808093A50EL;
                                                                                                                    l = l11 ^ 0x6F9ACE695216L;
                                                                                                                    l10 = l11 ^ 0x142692021A43L;
                                                                                                                    l5 = l11 ^ 0x1B34FE0AF89AL;
                                                                                                                    l9 = l11 ^ 0x118EE194DF56L;
                                                                                                                    l3 = l11 ^ 0xF915A33BF35L;
                                                                                                                    l8 = l11 ^ 0x2047CB018372L;
                                                                                                                    arrayList = new ArrayList<BlockHelper10>();
                                                                                                                    callSite = ZkmStringPool.a("r", (long)-9013201926757794339L, (long)l2);
                                                                                                                    
                                                                                                                    n4 = Math.abs(this.b.getX() - blockHelper10.getX());
                                                                                                                    n3 = 256;
                                                                                                                    if (callSite == null) break block188;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (n4 > n3) return arrayList;
                                                                                                                        n4 = Math.abs(this.b.getZ() - blockHelper10.getZ());
                                                                                                                    }
                                                                                                                    n3 = 256;
                                                                                                                }
                                                                                                                
                                                                                                                if (n4 > n3) {
                                                                                                                    return arrayList;
                                                                                                                }
                                                                                                            
                                                                                                                if (this.h) {
                                                                                                                    blockPos6 = new Vec3((double)blockHelper10.getX() + 0.5, (double)blockHelper10.getY() + 0.5, (double)blockHelper10.getZ() + 0.5);
                                                                                                                    Object[] objectArray2 = new Object[3];
                                                                                                                    objectArray2[2] = this.f;
                                                                                                                    objectArray2[1] = this.e;
                                                                                                                    objectArray2[0] = blockPos6;
                                                                                                                    blockPos5 = this.a(objectArray2);
                                                                                                                    
                                                                                                                    if (blockPos6.distanceTo((Vec3)blockPos5) > this.g) {
                                                                                                                        return arrayList;
                                                                                                                    }
                                                                                                                
                                                                                                                }
                                                                                                                blockPos6 = blockHelper10.north();
                                                                                                                blockPos5 = blockHelper10.east();
                                                                                                                blockPos4 = blockHelper10.south();
                                                                                                                blockPos3 = blockHelper10.west();
                                                                                                                blockPos10 = blockPos6.east();
                                                                                                                blockPos9 = blockPos4.east();
                                                                                                                blockPos8 = blockPos4.west();
                                                                                                                blockPos7 = blockPos6.west();
                                                                                                                blockPos2 = blockHelper10.above();
                                                                                                                blockPos = blockHelper10.below();
                                                                                                                Object[] objectArray3 = new Object[2];
                                                                                                                objectArray3[1] = l9;
                                                                                                                objectArray3[0] = blockPos;
                                                                                                                bl2 = this.a(objectArray3);
                                                                                                                
                                                                                                                n2 = this.i.bZ();
                                                                                                                if (callSite == null) break block189;
                                                                                                            
                                                                                                                {
                                                                                                                    if (n2 != 0) break block190;
                                                                                                                    if (bl2) break block190;
                                                                                                                }
                                                                                                                if (blockHelper10.a) break block190;
                                                                                                                Object[] objectArray4 = new Object[2];
                                                                                                                objectArray4[1] = blockHelper10;
                                                                                                                objectArray4[0] = l10;
                                                                                                                if (this.b(objectArray4)) break block190;
                                                                                                                Object[] objectArray5 = new Object[2];
                                                                                                                objectArray5[1] = blockHelper10.below();
                                                                                                                objectArray5[0] = l5;
                                                                                                                boolean bl4 = this.c(objectArray5);
                                                                                                                if (!bl4) break block206;
                                                                                                            }
                                                                                                            Object[] objectArray6 = new Object[3];
                                                                                                            objectArray6[2] = l8;
                                                                                                            objectArray6[1] = blockPos6;
                                                                                                            objectArray6[0] = blockHelper10;
                                                                                                            n2 = this.d(objectArray6);
                                                                                                        }
                                                                                                        
                                                                                                        if (callSite == null) break block191;
                                                                                                    
                                                                                                        {
                                                                                                            if (n2 == 0) break block192;
                                                                                                        }
                                                                                                        arrayList.add(new BlockHelper10(blockPos6));
                                                                                                    }
                                                                                                    Object[] objectArray7 = new Object[3];
                                                                                                    objectArray7[2] = l8;
                                                                                                    objectArray7[1] = blockPos5;
                                                                                                    objectArray7[0] = blockHelper10;
                                                                                                    n2 = this.d(objectArray7);
                                                                                                }
                                                                                                
                                                                                                if (callSite == null) break block193;
                                                                                            
                                                                                                {
                                                                                                    if (n2 == 0) break block194;
                                                                                                }
                                                                                                arrayList.add(new BlockHelper10(blockPos5));
                                                                                            }
                                                                                            Object[] objectArray8 = new Object[3];
                                                                                            objectArray8[2] = l8;
                                                                                            objectArray8[1] = blockPos4;
                                                                                            objectArray8[0] = blockHelper10;
                                                                                            n2 = this.d(objectArray8);
                                                                                        }
                                                                                        
                                                                                        if (callSite == null) break block195;
                                                                                    
                                                                                        {
                                                                                            if (n2 == 0) break block196;
                                                                                        }
                                                                                        arrayList.add(new BlockHelper10(blockPos4));
                                                                                    }
                                                                                    Object[] objectArray9 = new Object[3];
                                                                                    objectArray9[2] = l8;
                                                                                    objectArray9[1] = blockPos3;
                                                                                    objectArray9[0] = blockHelper10;
                                                                                    n2 = this.d(objectArray9) ? 1 : 0;
                                                                                }
                                                                                
                                                                                if (callSite == null) break block197;
                                                                            
                                                                                {
                                                                                    if (n2 == 0) break block198;
                                                                                }
                                                                                arrayList.add(new BlockHelper10(blockPos3));
                                                                            }
                                                                            Object[] objectArray10 = new Object[4];
                                                                            objectArray10[3] = Direction.EAST;
                                                                            objectArray10[2] = Direction.NORTH;
                                                                            objectArray10[1] = l7;
                                                                            objectArray10[0] = blockHelper10;
                                                                            n2 = this.e(objectArray10) ? 1 : 0;
                                                                        }
                                                                        
                                                                        if (callSite == null) break block199;
                                                                    
                                                                        {
                                                                            if (n2 == 0) break block200;
                                                                        }
                                                                        arrayList.add(new BlockHelper10(blockPos10));
                                                                    }
                                                                    Object[] objectArray11 = new Object[4];
                                                                    objectArray11[3] = Direction.EAST;
                                                                    objectArray11[2] = Direction.SOUTH;
                                                                    objectArray11[1] = l7;
                                                                    objectArray11[0] = blockHelper10;
                                                                    n2 = this.e(objectArray11) ? 1 : 0;
                                                                }
                                                                
                                                                if (callSite == null) break block201;
                                                            
                                                                {
                                                                    if (n2 == 0) break block202;
                                                                }
                                                                arrayList.add(new BlockHelper10(blockPos9));
                                                            }
                                                            Object[] objectArray12 = new Object[4];
                                                            objectArray12[3] = Direction.WEST;
                                                            objectArray12[2] = Direction.SOUTH;
                                                            objectArray12[1] = l7;
                                                            objectArray12[0] = blockHelper10;
                                                            n2 = this.e(objectArray12) ? 1 : 0;
                                                        }
                                                        
                                                        if (callSite == null) break block203;
                                                    
                                                        {
                                                            if (n2 == 0) break block204;
                                                        }
                                                        arrayList.add(new BlockHelper10(blockPos8));
                                                    }
                                                    Object[] objectArray13 = new Object[4];
                                                    objectArray13[3] = Direction.WEST;
                                                    objectArray13[2] = Direction.NORTH;
                                                    objectArray13[1] = l7;
                                                    objectArray13[0] = blockHelper10;
                                                    n2 = this.e(objectArray13) ? 1 : 0;
                                                }
                                                
                                                if (callSite == null) break block205;
                                            
                                                {
                                                    if (n2 == 0) break block206;
                                                }
                                                arrayList.add(new BlockHelper10(blockPos7));
                                            }
                                            n2 = this.i.b2();
                                        }
                                        
                                        if (callSite == null) break block207;
                                    
                                        {
                                            if (n2 != 0) return arrayList;
                                        }
                                        n2 = blockHelper10.getY();
                                    }
                                    
                                    n = ClientComponent147.l.level.getMaxY();
                                    if (callSite == null) break block208;
                                
                                    {
                                        if (n2 >= n) break block209;
                                        Object[] objectArray14 = new Object[2];
                                        objectArray14[1] = blockPos2.above();
                                        objectArray14[0] = l3;
                                        bl3 = this.j(objectArray14);
                                    }
                                    if (!bl3) break block209;
                                    if (this.i.bZ()) break block214;
                                    if (bl2) break block214;
                                    Object[] objectArray15 = new Object[2];
                                    objectArray15[1] = blockHelper10;
                                    objectArray15[0] = l5;
                                    boolean bl5 = this.c(objectArray15);
                                    if (!bl5) break block209;
                                }
                                
                                
                                if (this.i.bZ()) break block210;
                            
                            
                                {
                                    Object[] objectArray16 = new Object[2];
                                    objectArray16[1] = blockHelper10;
                                    objectArray16[0] = l5;
                                    if (this.c(objectArray16)) break block210;
                                }
                                if (this.d.equals((Object)blockPos2)) break block210;
                                Object[] objectArray17 = new Object[2];
                                objectArray17[1] = l6;
                                objectArray17[0] = blockPos6;
                                if (this.l(objectArray17)) break block210;
                                Object[] objectArray18 = new Object[2];
                                objectArray18[1] = l6;
                                objectArray18[0] = blockPos5;
                                if (this.l(objectArray18)) break block210;
                                Object[] objectArray19 = new Object[2];
                                objectArray19[1] = l6;
                                objectArray19[0] = blockPos4;
                                if (this.l(objectArray19)) break block210;
                                Object[] objectArray20 = new Object[2];
                                objectArray20[1] = l6;
                                objectArray20[0] = blockPos3;
                                boolean bl6 = this.l(objectArray20);
                                if (!bl6) break block209;
                            }
                            arrayList.add(new BlockHelper10(blockPos2, bl2));
                        }
                        n2 = blockHelper10.getY();
                        
                        n = ClientComponent147.l.level.getMinY();
                    
                    }
                    
                    if (n2 <= n) return arrayList;
                    Object[] objectArray21 = new Object[2];
                    objectArray21[1] = blockPos;
                    objectArray21[0] = l3;
                    bl = this.j(objectArray21);
                
                    
                    if (callSite == null) break block211;
                
                    {
                        if (!bl) return arrayList;
                    }
                    Object[] objectArray22 = new Object[2];
                    objectArray22[1] = blockPos.below();
                    objectArray22[0] = l4;
                    bl = this.k(objectArray22);
                }
                
                if (callSite == null) break block212;
            
                {
                    if (!bl) return arrayList;
                }
                bl = this.i.bZ();
            }
            
            if (callSite == null) return arrayList;
        
            {
                if (bl) break block213;
                Object[] objectArray23 = new Object[2];
                objectArray23[1] = l;
                objectArray23[0] = blockHelper10;
                if (!this.m(objectArray23)) return arrayList;
            }
        }
        bl = arrayList.add(new BlockHelper10(blockPos));
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        Block block;
        long l;
        block25: {
            block26: {
                BlockPos blockPos = (BlockPos)objectArray[0];
                l = (Long)objectArray[1];
                l = t ^ l;
                BlockState blockState = ClientComponent147.l.level.getBlockState(blockPos);
                block = blockState.getBlock();
                callSite = ZkmStringPool.a("r", (long)8538132536483236170L, (long)l);
                
                bl = blockState.blocksMotion();
                if (callSite == null) break block25;
            
                {
                    if (!bl) break block26;
                    if (!(block instanceof SignBlock)) return true;
                }
            }
            bl = block instanceof LadderBlock;
        }
        
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (!this.i.b0()) return false;
        }
        if (block == Blocks.WATER) return true;
        if (block != Blocks.LAVA) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = t ^ l;
        Block block = ClientComponent147.l.level.getBlockState(blockPos).getBlock();
        CallSite callSite = ZkmStringPool.a("r", (long)-5519003123695285153L, (long)l);
        
        bl2 = block instanceof LiquidBlock;
        if (callSite == null) return bl2;
    
        {
            if (bl2) return true;
            if (block instanceof LadderBlock) return true;
        }
        if (block instanceof VineBlock) return true;
        Block block2 = block;
        if (block2 instanceof WebBlock) {
            return true;
        }
        Block block3 = ClientComponent147.l.level.getBlockState(blockPos.above()).getBlock();
        
        bl = block3 instanceof LiquidBlock;
    
        {
            if (bl) return true;
            if (!(block3 instanceof WebBlock)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        long l2;
        block52: {
            boolean bl2;
            CallSite callSite;
            block51: {
                l2 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                l = (l2 = t ^ l2) ^ 0x3DE0EEFF0C0DL;
                Block block = ClientComponent147.l.level.getBlockState(blockPos).getBlock();
                callSite = ZkmStringPool.a("r", (long)5886627973642579590L, (long)l2);
                
                bl2 = block instanceof LadderBlock;
                if (callSite == null) break block51;
            
                {
                    if (bl2) break block52;
                }
                bl2 = block instanceof VineBlock;
            }
            
            if (callSite == null) return bl2;
            if (bl2) break block52;
            return false;
        
        }
        BlockPos blockPos2 = blockPos.above();
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = blockPos.north();
        bl = this.a(objectArray2);
    
        {
            if (bl) return true;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = blockPos.east();
            if (this.a(objectArray3)) return true;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = blockPos.south();
        if (this.a(objectArray4)) return true;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = blockPos.west();
        if (this.a(objectArray5)) return true;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = blockPos2.north();
        if (this.a(objectArray6)) return true;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = blockPos2.east();
        if (this.a(objectArray7)) return true;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = l;
        objectArray8[0] = blockPos2.south();
        if (this.a(objectArray8)) return true;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l;
        objectArray9[0] = blockPos2.west();
        if (!this.a(objectArray9)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        boolean bl;
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockPos blockPos2 = (BlockPos)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = t ^ l;
        long l3 = l2 ^ 0x7152707CA2E4L;
        long l4 = l2 ^ 0x6870C607FE03L;
        long l5 = l2 ^ 0x188C60531786L;
        CallSite callSite = ZkmStringPool.a("r", (long)3051676411969181038L, (long)l);
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = blockPos2;
        bl = this.f(objectArray2);
        if (callSite == null) return bl;
    
        {
            if (!bl) return false;
            if (this.i.bZ()) return true;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = blockPos2.below();
        objectArray3[0] = l5;
        if (this.j(objectArray3)) return true;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l3;
        objectArray4[0] = blockPos2.below();
        if (!this.l(objectArray4)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l;
        long l2;
        Direction direction;
        Direction direction2;
        long l3;
        BlockPos blockPos;
        block19: {
            boolean bl3;
            CallSite callSite;
            block18: {
                blockPos = (BlockPos)objectArray[0];
                l3 = (Long)objectArray[1];
                direction2 = (Direction)objectArray[2];
                direction = (Direction)objectArray[3];
                long l4 = l3 = t ^ l3;
                l2 = l4 ^ 0x3CBED112696L;
                l = l4 ^ 0x28A3EDE5AE9DL;
                callSite = ZkmStringPool.a("r", (long)-5835076880506023886L, (long)l3);
                
                bl3 = this.i.b2();
                if (callSite == null) break block18;
            
                {
                    if (!bl3) break block19;
                }
                bl3 = BoatFly.x.T.a();
            }
            
            if (callSite == null) return bl3;
            if (bl3) break block19;
            return false;
        
        }
        BlockPos blockPos2 = blockPos.relative(direction2);
        BlockPos blockPos3 = blockPos.relative(direction);
        BlockPos blockPos4 = blockPos2.relative(direction);
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = blockPos2;
        bl2 = this.g(objectArray2);
    
        {
            if (!bl2) return false;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = blockPos3;
        
        
        if (!this.g(objectArray3)) return false;
    
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l;
        objectArray4[1] = blockPos4;
        objectArray4[0] = blockPos;
        bl = this.d(objectArray4);
    
        
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean f(Object[] objectArray) {
        long l;
        BlockPos blockPos;
        block8: {
            boolean bl;
            long l2;
            long l3;
            block7: {
                blockPos = (BlockPos)objectArray[0];
                l3 = (Long)objectArray[1];
                long l4 = l3 = t ^ l3;
                l = l4 ^ 0x17B78D95D87FL;
                long l5 = l4 ^ 0x7F783DA09725L;
                l2 = l4 ^ 0x47A65735C244L;
                CallSite callSite = ZkmStringPool.a("r", (long)-28177540703436628L, (long)l3);
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = blockPos;
                objectArray2[0] = l5;
                boolean bl2 = this.h(objectArray2);
                if (callSite == null) return bl2;
                if (bl2) break block7;
                return false;
            
            }
            BlockPos blockPos2 = blockPos.above();
            
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockPos2;
            objectArray3[0] = l2;
            bl = this.j(objectArray3);
        
            if (bl) break block8;
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = blockPos.below();
        objectArray4[0] = l;
        return this.k(objectArray4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean g(Object[] objectArray) {
        long l;
        long l2;
        BlockPos blockPos;
        block12: {
            boolean bl;
            long l3;
            block11: {
                blockPos = (BlockPos)objectArray[0];
                l2 = (Long)objectArray[1];
                long l4 = l2 = t ^ l2;
                l = l4 ^ 0x63F5BA0785B6L;
                long l5 = l4 ^ 0xB3A0A32CAECL;
                l3 = l4 ^ 0x33E460A79F8DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6750173534361215643L, (long)l2);
                
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = true;
                objectArray2[1] = blockPos;
                objectArray2[0] = l5;
                boolean bl2 = this.h(objectArray2);
                if (callSite == null) return bl2;
                if (bl2) break block11;
                return false;
            
            }
            BlockPos blockPos2 = blockPos.above();
            
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockPos2;
            objectArray3[0] = l3;
            bl = this.j(objectArray3);
        
            if (bl) break block12;
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = blockPos.below();
        objectArray4[0] = l;
        
        
        if (this.k(objectArray4)) return true;
        return false;
    
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block30: {
            boolean bl2;
            long l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            boolean bl3 = (Boolean)objectArray[2];
            long l3 = l2 = t ^ l2;
            long l4 = l3 ^ 0x5EC40A5E4859L;
            l = l3 ^ 0xF849BF47EA0L;
            CallSite callSite = ZkmStringPool.a("r", (long)4863795856043408456L, (long)l2);
            
            bl = this.i.b2();
            if (callSite == null) return bl;
        
            {
                if (!bl) break block30;
                bl2 = bl3;
            }
            if (bl2) {
                boolean bl4;
                BlockPos blockPos2;
                BlockPos blockPos3;
                block33: {
                    boolean bl5;
                    Boat boat;
                    double d;
                    block32: {
                        boolean bl6;
                        block31: {
                            Entity entity2;
                            d = blockPos.getY();
                            Entity entity3 = ClientComponent147.l.player.getVehicle();
                            
                            entity2 = entity3;
                        
                            {
                                if (!(entity2 instanceof Boat)) break block31;
                            }
                            boat = (Boat)entity3;
                            d = boat.getY();
                        }
                        boat = a.makeBoundingBox((double)blockPos.getX() + 0.5, (double)blockPos.getY(), (double)blockPos.getZ() + 0.5);
                        boat = boat.inflate(BoatFly.x.X.a(new Object[0]).doubleValue(), 0.0, BoatFly.x.X.a(new Object[0]).doubleValue());
                        
                        bl6 = ClientComponent147.l.level.getEntities((Entity)ClientComponent147.l.player, (AABB)boat, entity -> {
                            boolean bl;
                            CallSite callSite;
                            long l;
                            block7: {
                                l = t ^ 0xF8420051BCAL;
                                callSite = ZkmStringPool.a("r", (long)3846784466030791253L, (long)l);
                                
                                bl = entity instanceof Boat;
                                if (callSite == null) break block7;
                            
                                {
                                    if (bl) return false;
                                }
                                bl = entity instanceof EndCrystal;
                            }
                            
                            if (callSite == null) return bl;
                            if (bl) return false;
                            return true;
                        
                        }).isEmpty();
                    
                        {
                            if (bl6) break block32;
                            return false;
                        }
                    }
                    double d2 = (double)blockPos.getY() + boat.getYsize();
                    int n = (int)Math.floor(d);
                    int n2 = (int)Math.ceil(d2);
                    blockPos3 = new BlockPos(blockPos.getX(), n, blockPos.getZ());
                    blockPos2 = new BlockPos(blockPos.getX(), n2, blockPos.getZ());
                    
                    bl5 = blockPos3.equals((Object)blockPos2);
                
                    {
                        if (!bl5) break block33;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l4;
                    objectArray2[0] = blockPos3;
                    return this.i(objectArray2);
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = blockPos3;
                
                
                if (!this.i(objectArray3)) return false;
            
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l4;
                objectArray4[0] = blockPos2;
                bl4 = this.i(objectArray4);
            
                
                if (!bl4) return false;
                return true;
            
            }
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = blockPos;
        objectArray5[0] = l;
        bl = this.j(objectArray5);
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block49: {
            long l2;
            BlockPos blockPos;
            block48: {
                block47: {
                    block46: {
                        block45: {
                            block44: {
                                block43: {
                                    block42: {
                                        blockPos = (BlockPos)objectArray[0];
                                        l = (Long)objectArray[1];
                                        l2 = (l = t ^ l) ^ 0x661A60CB1D38L;
                                        callSite = ZkmStringPool.a("r", (long)2371080406582992848L, (long)l);
                                        
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = blockPos;
                                        objectArray2[0] = l2;
                                        bl = this.j(objectArray2);
                                        if (callSite == null) break block42;
                                    
                                        {
                                            if (!bl) return false;
                                        }
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = blockPos.north();
                                        objectArray3[0] = l2;
                                        bl = this.j(objectArray3);
                                    }
                                    
                                    if (callSite == null) break block43;
                                
                                    {
                                        if (!bl) return false;
                                    }
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = blockPos.east();
                                    objectArray4[0] = l2;
                                    bl = this.j(objectArray4);
                                }
                                
                                if (callSite == null) break block44;
                            
                                {
                                    if (!bl) return false;
                                }
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = blockPos.south();
                                objectArray5[0] = l2;
                                bl = this.j(objectArray5);
                            }
                            
                            if (callSite == null) break block45;
                        
                            {
                                if (!bl) return false;
                            }
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = blockPos.west();
                            objectArray6[0] = l2;
                            bl = this.j(objectArray6);
                        }
                        
                        if (callSite == null) break block46;
                    
                        {
                            if (!bl) return false;
                        }
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = blockPos.north().east();
                        objectArray7[0] = l2;
                        bl = this.j(objectArray7);
                    }
                    
                    if (callSite == null) break block47;
                
                    {
                        if (!bl) return false;
                    }
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = blockPos.south().east();
                    objectArray8[0] = l2;
                    bl = this.j(objectArray8);
                }
                
                if (callSite == null) break block48;
            
                {
                    if (!bl) return false;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = blockPos.south().west();
                objectArray9[0] = l2;
                bl = this.j(objectArray9);
            }
            
            if (callSite == null) break block49;
        
            {
                if (!bl) return false;
            }
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = blockPos.north().west();
            objectArray10[0] = l2;
            bl = this.j(objectArray10);
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] var1_1) {
        block40: {
            block41: {
                block38: {
                    block39: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (BlockPos)var1_1[1];
                        var3_2 = ClientComponent147.t ^ var3_2;
                        var5_4 = ZkmStringPool.a("r", (long)1593874396599986473L, (long)var3_2);
                        
                        v0 = ClientComponent147.l.level;
                        v1 = var2_3;
                        if (var5_4 == null) break block38;
                    
                        {
                            if (v0.hasChunkAt(v1)) break block39;
                            return false;
                        }
                    }
                    v0 = ClientComponent147.l.level;
                    v1 = var2_3;
                }
                var6_5 = v0.getBlockState(v1);
                var7_6 = var6_5.getBlock();
                
                v4 = var6_5.blocksMotion();
                if (var5_4 == null) break block40;
            
                {
                    if (!v4) break block41;
                    ** if (var7_6 instanceof SignBlock) goto lbl42
                }
lbl41:
                // 1 sources

                return false;
            }
            v4 = var7_6 instanceof TripWireBlock;
        }
        
        if (var5_4 == null) return v4;
    
        {
            if (v4 != false) return false;
            v12 = var7_6 instanceof PressurePlateBlock;
        }
        if (v12) {
            return false;
        }
        
        
        if (this.n(new Object[0]) != false) return true;
    
    
        {
            if (var7_6 == Blocks.LAVA) return false;
        }
        
        if (var7_6 instanceof BaseFireBlock != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block13: {
            Block block;
            block12: {
                l = (Long)objectArray[0];
                BlockPos blockPos = (BlockPos)objectArray[1];
                l = t ^ l;
                block = ClientComponent147.l.level.getBlockState(blockPos).getBlock();
                callSite = ZkmStringPool.a("r", (long)875321483684918034L, (long)l);
                
                bl = block instanceof FenceBlock;
                if (callSite == null) break block12;
            
                {
                    if (bl) return false;
                }
                bl = block instanceof WallBlock;
            }
            
            if (callSite == null) break block13;
        
            {
                if (bl) return false;
            }
            bl = block instanceof FenceGateBlock;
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
    private boolean l(Object[] objectArray) {
        boolean bl;
        long l;
        BlockPos blockPos;
        block16: {
            blockPos = (BlockPos)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = (l = t ^ l) ^ 0x409B5AE9FEC0L;
            CallSite callSite = ZkmStringPool.a("r", (long)-6666174554676585397L, (long)l);
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = blockPos;
            boolean bl2 = this.a(objectArray2);
            if (callSite == null) return bl2;
            if (bl2) break block16;
            return false;
        
        }
        BlockState blockState = ClientComponent147.l.level.getBlockState(blockPos);
        Fluid fluid = blockState.getFluidState().getType();
        
        bl = blockState.getBlock() instanceof CactusBlock;
    
        {
            if (bl) return false;
            if (!(fluid instanceof LavaFluid)) return true;
        }
        if (this.n(new Object[0])) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        BlockPos blockPos;
        long l;
        long l2;
        BlockHelper10 blockHelper10;
        block58: {
            boolean bl;
            boolean bl2;
            blockHelper10 = (BlockHelper10)((Object)objectArray[0]);
            l2 = (Long)objectArray[1];
            long l3 = l2 = t ^ l2;
            l = l3 ^ 0x3E8F75147380L;
            long l4 = l3 ^ 0x5751653BC6E2L;
            blockPos = blockHelper10.below(2);
            CallSite callSite = ZkmStringPool.a("r", (long)-342849328190831606L, (long)l2);
            
            bl2 = this.i.b1();
        
            {
                if (!bl2) break block58;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = blockPos;
                objectArray2[0] = l4;
                bl = this.j(objectArray2);
            }
            if (bl) {
                return true;
            }
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = blockPos;
        
        
        if (!this.l(objectArray3)) {
            return false;
        }
    
    
        
        
        if (this.i.b1()) {
            return true;
        }
    
    
        
        if (ClientComponent147.l.level.getBlockState(blockPos).getBlock() instanceof SlimeBlock) {
            return true;
        }
    
        BlockHelper10 blockHelper102 = blockHelper10;
        int n = 0;
        while (n <= 3) {
            boolean bl;
            block61: {
                BlockHelper10 blockHelper103;
                
                blockHelper103 = blockHelper102;
            
                {
                    if (blockHelper103 != null) break block61;
                    return true;
                }
            }
            
            if (!blockHelper10.above(n).equals((Object)blockHelper102)) {
                return true;
            }
        
            BlockState blockState = ClientComponent147.l.level.getBlockState((BlockPos)blockHelper102);
            Block block = blockState.getBlock();
            
            bl = blockState.getFluidState().getType() instanceof WaterFluid;
        
            {
                if (bl) return true;
                if (block instanceof LadderBlock) return true;
            }
            if (block instanceof VineBlock) return true;
            Block block2 = block;
            if (block2 instanceof WebBlock) {
                return true;
            }
            blockHelper102 = (BlockPos)this.k.get((Object)blockHelper102);
            ++n;
        }
        return false;
    }

    private boolean n(Object[] objectArray) {
        return ClientComponent147.l.player.hasEffect(MobEffects.FIRE_RESISTANCE);
    }

    public boolean o(Object[] objectArray) {
        this.q = this.d.equals((Object)this.c);
        return this.q;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean p(Object[] var1_1) {
        block13: {
            var2_2 = (Long)var1_1[0];
            var2_2 = ClientComponent147.t ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)1079967313040617931L, (long)var2_2);
            
            v0 = this;
            v1 = this.m.a(new Object[0]);
            if (var4_3 == null) break block13;
        
            {
                if (v1) ** GOTO lbl-1000
                ** if (this.p < this.n * this.o) goto lbl-1000
            }
lbl-1000:
            // 2 sources

            {
                v1 = true;
                ** GOTO lbl26
            }
lbl-1000:
            // 1 sources

            {
                v1 = false;
            }
        }
        v0.r = v1;
        return v1;
    }

    public boolean q(Object[] objectArray) {
        return this.q;
    }

    public boolean r(Object[] objectArray) {
        return this.r;
    }

    private float b(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        float f = Math.abs(blockPos.getX() - this.d.getX());
        float f2 = Math.abs(blockPos.getY() - this.d.getY());
        float f3 = Math.abs(blockPos.getZ() - this.d.getZ());
        return 1.001f * (f + f2 + f3 - 0.58578646f * Math.min(f, f3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ArrayList b(Object[] var1_1) {
        block39: {
            block37: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = ClientComponent147.t ^ var2_2) ^ 95653985533536L;
                var6_4 = ZkmStringPool.a("r", (long)7195885702653730027L, (long)var2_2);
                
                v0 = this.q;
            
                {
                    if (v0) break block37;
                    ** if (this.r) goto lbl23
                }
lbl22:
                // 1 sources

                return null;
            }
            
            
            if (!this.s.isEmpty()) {
                return this.s;
            }
        
        
            
            v7 = this.r;
        
            if (v7) ** GOTO lbl43
            var7_5 = this.c;
            
            break block39;
lbl43:
            // 1 sources

            v9 = this;
        
            var7_5 = v9.b;
            for (BlockHelper10 var9_7 : this.k.keySet()) {
                block40: {
                    
                    
                    cfr_temp_0 = this.b(new Object[]{var9_7}) - this.b(new Object[]{var7_5});
                    v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                
                
                    {
                        if (v11 >= 0) continue;
                    }
                    
                    
                    if (this.i.bZ()) break block40;
                
                    v16 = new Object[2];
                    v16[1] = var4_3;
                    v16[0] = var9_7.below();
                    v17 = this.a(v16);
                
                    if (!v17) continue;
                }
                var7_5 = var9_7;
            }
        }
        while (true) {
            if (var7_5 == null) {
                Collections.reverse(this.s);
                return this.s;
            }
            this.s.add(var7_5);
            var7_5 = (BlockHelper10)this.k.get((Object)var7_5);
            
        
        }
    }

    public void b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        double d = (Double)objectArray[2];
        this.e = vec3;
        this.f = vec32;
        this.g = d;
        this.h = true;
    }

    private Vec3 a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        Vec3 vec34 = vec3.subtract(vec32);
        double d = vec34.dot(vec33);
        return vec32.add(vec33.scale(d));
    }

    static {
        t = 60863736261569L;
        w = new HashMap(13);
        a = EntityDimensions.fixed((float)1.375f, (float)0.5625f);
    }
}

