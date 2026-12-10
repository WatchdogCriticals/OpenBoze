/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.OptionBaseSubclass7;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Search
extends Module
implements ClientAccessor9 {
    public static final Search x;
    public final OptionBaseSubclass5 y;
    public final ToggleOption z;
    public final OptionBaseSubclass7 A;
    private final ClientColorBindingImpl B;
    public final ValueSetting2 C;
    private final ValueSetting9 D;
    private final ToggleOption E;
    private final ClientColorBindingImpl F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ClientComponent71 I;
    public CopyOnWriteArraySet J;
    private Jo8AebRenderHelper K;
    private boolean L;
    private static final long M;
    private static final Map P;

    public Search() {
        long l;
        long l2 = l = M ^ 0x2C687DA81CDBL;
        long l3 = l2 ^ 0x622DA4D25C2DL;
        long l4 = l2 ^ 0x22E714FFDF0EL;
        long l5 = l2 ^ 0x60A236CC041EL;
        super("Search", "Search for blocks and entities, to control which to highlight:\n - Add block: .search add <block name>\n - Remove block: .search del <block name>\n - List blocks: .search list\n - Clear blocks: .search clear\n - Entities: .search entities <add|del|list|clear>\n", HudGraphMode.Render, l5);
        this.y = new OptionBaseSubclass5("Blocks", "Blocks to highlight");
        this.z = new ToggleOption("Entities", false, "Highlight entities from the entity list\n'.search entities add <entity>' - Add an entity\n'.search entities del <entity>' - Remove an entity\n'.search entities list' - List all entities\n'.search entities clear' - Clear all entities\n");
        this.A = new OptionBaseSubclass7("EntityList", "Entities to highlight");
        this.B = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.i, "Color for blocks");
        this.C = new ValueSetting2("Range", 250, 10, 500, 10, "Max render distance for blocks");
        this.D = new ValueSetting9("Animate", 0.0f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.E = new ToggleOption("Tracers", false, "Draw tracers to blocks");
        this.F = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for tracers", (OptionBase)this.E);
        this.G = new ToggleOption("Shader", false, l4, "Apply line bloom to tracers\nThickness in Shader module controls bloom strength\n", (OptionBase)this.E);
        this.H = new ToggleOption("MapColors", false, "Map changing colors to distance not time", () -> {
            boolean bl;
            long l = M ^ 0x751F461DFB0DL;
            CallSite callSite = ZkmStringPool.a("r", (long)2645867468255276835L, (long)l);
            
            bl = this.B.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2;
            if (callSite == false) return bl;
        
            {
                if (bl) return true;
                if (this.E.a() == false) return false;
            }
            
            if (!(this.F.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2)) return false;
            return true;
        
        });
        this.I = new ClientComponent71();
        this.J = new CopyOnWriteArraySet();
        this.K = null;
        this.F.o = true;
    }

    public boolean c(Object[] objectArray) {
        Block block = (Block)objectArray[0];
        return this.y.a(new Object[0]).contains(block);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        boolean bl;
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        Entity entity = (Entity)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ M;
        CallSite callSite = ZkmStringPool.a("r", (long)-2770713666616569321L, (long)l);
        
        if (entity == Search.l.player) return false;
    
        {
            bl = this.A.b(new Object[0]).contains(entity.getType());
            if (callSite == false) return bl;
        }
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            Minecraft minecraft;
            block5: {
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)-474428359885655311L, (long)l);
                
                minecraft = Search.l;
                if (callSite == false) break block5;
            
                {
                    if (minecraft.levelRenderer == null) break block6;
                }
                minecraft = Search.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder4 singletonHolder4) {
        boolean bl;
        boolean bl2;
        long l = M ^ 0x1F24B95E1688L;
        long l2 = l ^ 0x21DED07DC9B8L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        this.L = false;
        CallSite callSite = ZkmStringPool.a("r", (long)-3945883030004055386L, (long)l);
        
        bl2 = this.z.a();
    
        {
            if (!bl2) return;
            bl = this.A.b(new Object[0]).isEmpty();
        }
        if (bl) {
            return;
        }
        Iterator iterator = Search.l.level.entitiesForRendering().iterator();
        while (true) {
            Search search;
            if (!iterator.hasNext()) return;
            Entity entity = (Entity)iterator.next();
            
            search = this;
        
            {
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((char)n3);
                objectArray[2] = entity;
                objectArray[1] = n2;
                objectArray[0] = (int)((char)n);
                if (ZkmStringPool.a("\u00fd", (Object)search, (Object)objectArray, (long)-3970230420309832988L, (long)l) == false) continue;
            }
            break;
        }
        
        this.L = true;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        block53: {
            long l;
            block52: {
                VoxelShape voxelShape;
                AABB aABB;
                BlockState blockState2;
                Object object3;
                Object object2;
                long l2;
                int n;
                int n2;
                int n3;
                long l3;
                long l4;
                block49: {
                    boolean bl;
                    long l5;
                    long l6;
                    block48: {
                        boolean bl2;
                        block47: {
                            long l7 = l4 = M ^ 0x4DB8D775BD1CL;
                            long l8 = l7 ^ 0x6FFD269EF60DL;
                            l3 = l7 ^ 0x70F03F8D3D22L;
                            l = l7 ^ 0x224DFACABC9EL;
                            l6 = l7 ^ 0x6D19CA5A215AL;
                            long l9 = l7 ^ 0x7342BE56622CL;
                            n3 = (int)(l9 >>> 48);
                            n2 = (int)(l9 << 16 >>> 32);
                            n = (int)(l9 << 48 >>> 48);
                            l5 = l7 ^ 0x7C5F8DB89A3EL;
                            l2 = l7 ^ 0x54E69625B192L;
                            this.J.removeIf(blockPos -> {
                                Object object;
                                block2: {
                                    block3: {
                                        long l = M ^ 0x14F76E6983B8L;
                                        CallSite callSite = ZkmStringPool.a("r", (long)6633067337122207638L, (long)l);
                                        
                                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{Search.l.level.getBlockState(blockPos).getBlock()}, (long)6755570661840901611L, (long)l);
                                        if (callSite == false) break block2;
                                        if (object != false) break block3;
                                    
                                        object = true;
                                        break block2;
                                    }
                                    object = false;
                                }
                                return (boolean)object;
                            });
                            object2 = this.J.iterator();
                            CallSite callSite = ZkmStringPool.a("r", (long)6921179946806033488L, (long)l4);
                            while (object2.hasNext()) {
                                VoxelShape voxelShape2;
                                object3 = (BlockPos)object2.next();
                                blockState2 = Search.l.level.getBlockState((BlockPos)object3);
                                aABB = null;
                                voxelShape = blockState2.getShape((BlockGetter)Search.l.level, (BlockPos)object3);
                                
                                voxelShape2 = voxelShape;
                            
                                {
                                    aABB = voxelShape2.isEmpty() ? new AABB((BlockPos)object3) : voxelShape.bounds().move((BlockPos)object3);
                                }
                                
                                if (aABB == null) {
                                    continue;
                                }
                            
                                Object[] objectArray = new Object[3];
                                objectArray[2] = l8;
                                objectArray[1] = aABB;
                                objectArray[0] = renderHelper;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7068958293979639593L, (long)l4);
                            }
                            
                            if (!this.z.a().booleanValue()) break block47;
                        
                            for (Object object3 : Search.l.level.entitiesForRendering()) {
                                
                                CallSite callSite2;
                                
                                Object[] objectArray = new Object[4];
                                objectArray[3] = (int)((char)n);
                                objectArray[2] = object3;
                                objectArray[1] = n2;
                                objectArray[0] = (int)((char)n3);
                                callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7165995478378619248L, (long)l4);
                            
                                if (callSite2 == false) {
                                    continue;
                                }
                            
                                if (object3.getEyePosition().distanceTo(Search.l.player.getEyePosition()) > (double)this.C.a(new Object[0]).intValue()) continue;
                                Object[] objectArray = new Object[3];
                                objectArray[2] = Float.valueOf(renderHelper.e);
                                objectArray[1] = object3;
                                objectArray[0] = l3;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = l8;
                                objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7094513126172202756L, (long)l4);
                                objectArray2[0] = renderHelper;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7068958293979639593L, (long)l4);
                            }
                        }
                        
                        bl2 = this.E.a();
                    
                        if (!bl2) break block53;
                        
                        
                        if (this.K != null) break block48;
                    
                        Search search = this;
                    
                        search.K = new Jo8AebRenderHelper();
                    }
                    object2 = null;
                    
                    bl = this.G.a();
                
                    {
                        if (!bl) break block49;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l5;
                    objectArray[0] = (int)Shader.x.I.a(new Object[0]);
                    ClientComponent71.e(objectArray);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    object2 = ClientComponent71.a(objectArray3);
                }
                for (BlockState blockState2 : this.J) {
                    block54: {
                        VoxelShape voxelShape3;
                        block51: {
                            block50: {
                                aABB = null;
                                voxelShape = Search.l.level.getBlockState((BlockPos)blockState2);
                                voxelShape3 = voxelShape.getShape((BlockGetter)Search.l.level, (BlockPos)blockState2);
                                
                                VoxelShape voxelShape4;
                                
                                voxelShape4 = voxelShape3;
                            
                                if (voxelShape4 == null) break block50;
                            
                                
                                if (!voxelShape3.isEmpty()) break block51;
                            
                            }
                            aABB = new Vec3((double)blockState2.getX() + 0.5, (double)blockState2.getY() + 0.5, (double)blockState2.getZ() + 0.5);
                            break block54;
                        }
                        aABB = voxelShape3.bounds().getCenter().add((double)blockState2.getX(), (double)blockState2.getY(), (double)blockState2.getZ());
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = aABB;
                    objectArray[1] = object2;
                    objectArray[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7039041808937263528L, (long)l4);
                }
                
                if (!this.z.a().booleanValue()) break block52;
            
                object3 = Search.l.level.entitiesForRendering().iterator();
                while (true) {
                    Search search;
                    Object e;
                    
                    if (!object3.hasNext()) break;
                    e = object3.next();
                
                    blockState2 = (Entity)e;
                    
                    
                    search = this;
                
                
                    {
                        Object[] objectArray = new Object[4];
                        objectArray[3] = (int)((char)n);
                        objectArray[2] = blockState2;
                        objectArray[1] = n2;
                        objectArray[0] = (int)((char)n3);
                        if (ZkmStringPool.a("\u00fd", (Object)search, (Object)objectArray, (long)7165995478378619248L, (long)l4) == false) continue;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = Float.valueOf(renderHelper.e);
                    objectArray[1] = blockState2;
                    objectArray[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7094513126172202756L, (long)l4).getCenter();
                    objectArray4[1] = object2;
                    objectArray4[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7039041808937263528L, (long)l4);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = renderHelper.b;
            this.K.c(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block11: {
            var4_2 = (RenderHelper)var1_1[0];
            var5_3 = (AABB)var1_1[1];
            var2_4 = (Long)var1_1[2];
            v0 = var2_4 = Search.M ^ var2_4;
            var6_5 = v0 ^ 123969839481681L;
            var8_6 = v0 ^ 26210859779826L;
            var10_7 = v0 ^ 100817025164257L;
            var12_8 = v0 ^ 112549177919353L;
            var14_9 = v0 ^ 129221277423123L;
            var17_10 = var5_3.getCenter();
            v1 = new Object[1];
            v1[0] = var10_7;
            var18_11 = EntityHelper11.b(v1).distanceTo(var17_10);
            v2 = new Object[2];
            v2[1] = var18_11;
            v2[0] = var12_8;
            var20_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)5677046519598882056L, (long)var2_4);
            var22_13 = this.B.a(new Object[0]);
            var23_14 = (float)var20_12;
            var16_15 = ZkmStringPool.a("r", (long)5694991454237037396L, (long)var2_4);
            
            if (this.H.a().booleanValue()) {
            }
            ** GOTO lbl67
        
            var25_16 = var22_13.b;
            
            v4 = var25_16;
        
            {
                if (!(v4 instanceof ISO88591CryptoHelper2)) ** GOTO lbl67
            }
            var24_18 = (ISO88591CryptoHelper2)var25_16;
            var25_17 = Mth.clamp((double)(var18_11 / (double)this.C.a(new Object[0]).intValue()), (double)0.0, (double)1.0);
            v7 = new Object[2];
            v7[1] = var14_9;
            v7[0] = Float.valueOf((float)var25_17);
            var27_19 = var24_18.b(v7);
            
            v8 = this;
            if (var2_4 >= 0L) {
                v9 = new Object[10];
                v9[9] = 0;
                v9[8] = Float.valueOf(var23_14);
                v9[7] = Float.valueOf(var23_14);
                v9[6] = LinesTrianglesMode2.Full;
                v9[5] = Float.valueOf(var22_13.d);
                v9[4] = Float.valueOf(var22_13.c);
                v9[3] = var27_19;
                v9[2] = var5_3;
                v9[1] = var6_5;
                v9[0] = var4_2;
                v8.I.o(v9);
                return;
            }
            break block11;
lbl67:
            // 2 sources

            v8 = this;
        
        }
        v11 = new Object[8];
        v11[7] = 0;
        v11[6] = Float.valueOf(var23_14);
        v11[5] = Float.valueOf(var23_14);
        v11[4] = var8_6;
        v11[3] = LinesTrianglesMode2.Full;
        v11[2] = var22_13;
        v11[1] = var5_3;
        v11[0] = var4_2;
        v8.I.l(v11);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(Object[] var1_1) {
        block18: {
            block20: {
                block19: {
                    block17: {
                        var4_2 = (Long)var1_1[0];
                        var3_3 = (Jo8AebRenderHelper)var1_1[1];
                        var2_4 = (Vec3)var1_1[2];
                        v0 = var4_2 = Search.M ^ var4_2;
                        var6_5 = v0 ^ 38017060477125L;
                        var8_6 = v0 ^ 134907354365582L;
                        var10_7 = v0 ^ 122468110751444L;
                        var12_8 = v0 ^ 102560958398694L;
                        var14_9 = v0 ^ 126271043197740L;
                        var16_10 = v0 ^ 86436702179724L;
                        var19_11 = var2_4.distanceTo(ClientComponent76.e);
                        var18_12 = ZkmStringPool.a("r", (long)619130145698239691L, (long)var4_2);
                        
                        v1 = var19_11;
                    
                        if (!(v1 > (double)this.C.a(new Object[0]).intValue())) break block17;
                        return;
                    }
                    v4 = new Object[2];
                    v4[1] = var19_11;
                    v4[0] = var12_8;
                    var21_13 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)673236057188489879L, (long)var4_2);
                    var23_14 = this.F.a(new Object[0]);
                    var24_15 = var23_14.c * (float)var21_13;
                    
                    if (var4_2 <= 0L) break block18;
                    if (this.H.a().booleanValue()) {
                    }
                    ** GOTO lbl120
                
                    var26_16 = var23_14.b;
                    
                    if (var4_2 <= 0L) break block18;
                    if (var26_16 instanceof ISO88591CryptoHelper2) {
                    }
                    ** GOTO lbl120
                
                    var25_18 = (ISO88591CryptoHelper2)var26_16;
                    var26_17 = Mth.clamp((double)(var19_11 / (double)this.C.a(new Object[0]).intValue()), (double)0.0, (double)1.0);
                    v7 = new Object[2];
                    v7[1] = var16_10;
                    v7[0] = Float.valueOf((float)var26_17);
                    var28_19 = var25_18.b(v7);
                    
                    v8 = new Object[1];
                    v8[0] = var8_6;
                    this.K.a(v8);
                    v9 = new Object[1];
                    v9[0] = var10_7;
                    this.K.b.h(v9);
                    v10 = this.K;
                    v11 = new Object[12];
                    v11[11] = Float.valueOf(var24_15);
                    v11[10] = Float.valueOf(var24_15);
                    v11[9] = var28_19;
                    v11[8] = var28_19;
                    v11[7] = var2_4.z;
                    v11[6] = var2_4.y;
                    v11[5] = var2_4.x;
                    v11[4] = var14_9;
                    v11[3] = ClientComponent76.e.z;
                    v11[2] = ClientComponent76.e.y;
                    v11[1] = ClientComponent76.e.x;
                    v12 = v11;
                    v11[0] = this.K.b;
                    if (var4_2 < 0L) break block19;
                    v10.w(v12);
                    if (var3_3 == null) break block20;
                
                    v10 = var3_3;
                    v14 = new Object[10];
                    v14[9] = Float.valueOf(var24_15);
                    v14[8] = Float.valueOf(var24_15);
                    v14[7] = var28_19;
                    v14[6] = var2_4.z;
                    v14[5] = var6_5;
                    v14[4] = var2_4.y;
                    v14[3] = var2_4.x;
                    v14[2] = ClientComponent76.e.z;
                    v14[1] = ClientComponent76.e.y;
                    v12 = v14;
                    v14[0] = ClientComponent76.e.x;
                }
                v10.p(v12);
            }
            
            return;
lbl120:
            // 2 sources

            v15 = this;
        
            v17 = new Object[10];
            v17[9] = Float.valueOf(var24_15);
            v17[8] = Float.valueOf(var24_15);
            v17[7] = var23_14.b;
            v17[6] = var2_4.z;
            v17[5] = var6_5;
            v17[4] = var2_4.y;
            v17[3] = var2_4.x;
            v17[2] = ClientComponent76.e.z;
            v17[1] = ClientComponent76.e.y;
            v17[0] = ClientComponent76.e.x;
            v15.K.p(v17);
        }
        
        if (var3_3 == null) return;
    
        v19 = new Object[10];
        v19[9] = Float.valueOf(var24_15);
        v19[8] = Float.valueOf(var24_15);
        v19[7] = var23_14.b;
        v19[6] = var2_4.z;
        v19[5] = var6_5;
        v19[4] = var2_4.y;
        v19[3] = var2_4.x;
        v19[2] = ClientComponent76.e.z;
        v19[1] = ClientComponent76.e.y;
        v19[0] = ClientComponent76.e.x;
        var3_3.p(v19);
    }

    private double a(Object[] objectArray) {
        double d;
        block4: {
            double d2;
            block5: {
                long l = (Long)objectArray[0];
                double d3 = (Double)objectArray[1];
                l = M ^ l;
                double d4 = (1.0 - (double)this.D.a(new Object[0]).floatValue()) * (double)this.C.a(new Object[0]).intValue();
                d2 = 1.0;
                CallSite callSite = ZkmStringPool.a("r", (long)-7964350013395055324L, (long)l);
                
                d = d3;
                if (callSite != false) break block4;
                if (!(d > d4)) break block5;
            
                double d5 = (double)this.C.a(new Object[0]).intValue() - d4;
                
                if (!(d5 > 0.0)) break block5;
            
                d2 = Math.max(0.0, 1.0 - (d3 - d4) / d5);
            }
            d = d2;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private AABB a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        float f;
        Entity entity;
        block21: {
            double d4;
            double d5;
            block18: {
                double d6;
                double d7;
                block20: {
                    double d8;
                    block19: {
                        long l = (Long)objectArray[0];
                        entity = (Entity)objectArray[1];
                        f = ((Float)objectArray[2]).floatValue();
                        l = M ^ l;
                        d8 = entity.xOld;
                        CallSite callSite = ZkmStringPool.a("r", (long)-8754310295634801383L, (long)l);
                        d3 = entity.yOld;
                        d2 = entity.zOld;
                        
                        d5 = d8;
                        d4 = 0.0;
                        if (callSite == false) break block18;
                    
                        {
                            if (d5 != d4) break block19;
                            d7 = d3;
                            d6 = 0.0;
                        }
                        if (l < 0L) break block20;
                        if (d7 != d6) break block19;
                        d = d2;
                        if (l < 0L) break block21;
                        if (d == 0.0) {
                            d8 = entity.getX();
                            d3 = entity.getY();
                            d2 = entity.getZ();
                        }
                    }
                    d7 = f;
                    d6 = d8;
                }
                d5 = Mth.lerp((double)d7, (double)d6, (double)entity.getX());
                d4 = entity.getX();
            }
            d = d5 - d4;
        }
        double d9 = d;
        double d10 = Mth.lerp((double)f, (double)d3, (double)entity.getY()) - entity.getY();
        double d11 = Mth.lerp((double)f, (double)d2, (double)entity.getZ()) - entity.getZ();
        AABB aABB = entity.getBoundingBox();
        return new AABB(d9 + aABB.minX, d10 + aABB.minY, d11 + aABB.minZ, d9 + aABB.maxX, d10 + aABB.maxY, d11 + aABB.maxZ);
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
        block25: {
            CallSite callSite;
            long l;
            block27: {
                block28: {
                    boolean bl;
                    block26: {
                        block24: {
                            l = (Long)objectArray[0];
                            long l2 = l ^ 0x460BEEF122CEL;
                            callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                            
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                            if (callSite != false) break block24;
                        
                            {
                                if (object == false) break block25;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            object = this.I.a(objectArray2);
                        }
                        
                        if (callSite != false) break block26;
                    
                        {
                            if (object == false) break block25;
                        }
                        object = this.J.isEmpty();
                    }
                    
                    if (callSite != false) break block27;
                
                    {
                        if (object == false) break block28;
                        bl = this.L;
                    }
                    if (!bl) break block25;
                }
                object = this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite != false) return (boolean)object;
            if (object != false) break block25;
        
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
        block25: {
            CallSite callSite;
            long l;
            block27: {
                block28: {
                    boolean bl;
                    block26: {
                        block24: {
                            l = (Long)objectArray[0];
                            long l2 = l ^ 0x4905FFD882D5L;
                            callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l);
                            
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                            if (callSite != false) break block24;
                        
                            {
                                if (object == false) break block25;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            object = this.I.a(objectArray2);
                        }
                        
                        if (callSite != false) break block26;
                    
                        {
                            if (object == false) break block25;
                        }
                        object = this.J.isEmpty();
                    }
                    
                    if (callSite != false) break block27;
                
                    {
                        if (object == false) break block28;
                        bl = this.L;
                    }
                    if (!bl) break block25;
                }
                object = this.B.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block25;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    static {
        M = 64927454714121L;
        P = new HashMap(13);
        x = new Search();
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

