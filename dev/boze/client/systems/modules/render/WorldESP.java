/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.block.AirBlock
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.StairBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.SignBlockEntity
 *  net.minecraft.world.level.block.entity.SignText
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Half
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.block.state.properties.SlabType
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.Shapes
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent105;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.BlockHelper11;
import dev.boze.client.utils.BlockHelper12;
import dev.boze.client.utils.BlockHelper7;
import dev.boze.client.utils.ClientHelper11;
import dev.boze.client.utils.ClientHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.DataRecord14;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WorldESP
extends Module
implements ClientAccessor9 {
    public static final WorldESP x;
    private final ClientComponent71 y;
    private final ToggleOption z;
    private final ClientColorBindingImpl A;
    private final ToggleOption B;
    private final ValueSetting2 C;
    private final ClientColorBindingImpl D;
    private final ClientColorBindingImpl E;
    private final ToggleOption F;
    public final ClientColorBindingImpl G;
    public final ValueSetting9 H;
    private final ToggleOption I;
    public final ToggleOption J;
    public final ValueSetting9 K;
    public final ValueSetting9 L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ValueSetting9 O;
    private final ClientColorBindingImpl P;
    private final ClientColorBindingImpl Q;
    private int R;
    private final List S;
    private final CopyOnWriteArrayList T;
    private final ConcurrentHashMap U;
    private final List V;
    private int W;
    private static final long X;
    private static final Map ab;
    private static final long fb;

    public WorldESP() {
        long l;
        long l2 = l = X ^ 0x402F3D7DAA8DL;
        long l3 = l2 ^ 0x45FA22A28238L;
        long l4 = l2 ^ 0x27FABB87DD50L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x530928F011BL;
        long l6 = l2 ^ 0x4775B0BCDA0BL;
        long l7 = l2 ^ 0x6C476842DB06L;
        int n4 = (int)(l7 >>> 32);
        int n5 = (int)(l7 << 32 >>> 48);
        int n6 = (int)(l7 << 48 >>> 48);
        super("WorldESP", "Various miscellaneous world renders", HudGraphMode.Render, l6);
        this.y = new ClientComponent71();
        this.z = new ToggleOption("OldSigns", false, "Highlights pre 1.9 signs");
        this.A = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.i, "Color for old signs", (OptionBase)this.z);
        this.B = new ToggleOption("MobSpawns", false, "Shows where mobs can spawn");
        this.C = new ValueSetting2(n4, (short)n5, "Range", 4, (char)n6, 3, 20, 1, "Range for mob spawn renders", this.B);
        this.D = new ClientColorBindingImpl(l3, "Current", ISO88591CryptoHelper3.l, "Color for blocks where mobs can currently spawn", (OptionBase)this.B);
        this.E = new ClientColorBindingImpl(l3, "Later", ISO88591CryptoHelper3.m, "Color for blocks where mobs might spawn later", (OptionBase)this.B);
        this.F = new ToggleOption("CrystalCircles", false, "Shows circles around crystal spawns");
        this.G = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Circle color", (OptionBase)this.F);
        this.H = new ValueSetting9("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Circle rise animation duration", (short)n2, this.F, n3);
        this.I = new ToggleOption("OnlyOwn", false, l5, "Only show for self-placed crystals", (OptionBase)this.F);
        this.J = new ToggleOption("Fade", true, l5, "Fade out circles over time", (OptionBase)this.F);
        this.K = new ValueSetting9("Diameter", 1.0f, 0.1f, 1.5f, n, 0.1f, "Circle diameter", (short)n2, this.F, n3);
        this.L = new ValueSetting9("Height", 1.0f, 0.1f, 2.0f, n, 0.1f, "Circle rise height", (short)n2, this.F, n3);
        this.M = new ToggleOption("Shader", false, l5, "Apply line bloom to circles\nThickness in Shader module controls bloom strength\n", (OptionBase)this.F);
        this.N = new ToggleOption("BedPaths", false, "Highlights beds and calculates fastest mining paths");
        this.O = new ValueSetting9("Radius", 20.0f, 10.0f, 100.0f, n, 5.0f, "Radius to search for beds", (short)n2, this.N, n3);
        this.P = new ClientColorBindingImpl(l3, "Bed", ISO88591CryptoHelper3.l, "Color for bed blocks", (OptionBase)this.N);
        this.Q = new ClientColorBindingImpl(l3, "Path", ISO88591CryptoHelper3.n, "Color for fastest mining path", (OptionBase)this.N);
        this.R = 0;
        this.S = new ArrayList();
        this.T = new CopyOnWriteArrayList();
        this.U = new ConcurrentHashMap();
        this.V = new ArrayList();
        this.W = 0;
        this.G.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] var1_1) {
        block12: {
            var2_2 = (Long)var1_1[0];
            var4_3 = ZkmStringPool.a("r", (long)-5011056453220388370L, (long)var2_2);
            
            v0 = this.N.a().booleanValue();
            if (var4_3 == false) return String.valueOf(v0);
        
            {
                if (v0 == 0) break block12;
                ** if (this.V.isEmpty()) goto lbl22
            }
lbl21:
            // 1 sources

            return this.V.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/n8.b>";
        }
        v0 = this.R;
        return String.valueOf(v0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper var1_1) {
        block69: {
            block72: {
                block71: {
                    v0 = var2_2 = WorldESP.X ^ 124005444982770L;
                    var4_3 = v0 ^ 131789203324638L;
                    var6_4 = v0 ^ 71187550509015L;
                    var8_5 = v0 ^ 59128178469723L;
                    var10_6 = v0 ^ 30758944465911L;
                    var12_7 = v0 ^ 11819080472723L;
                    var14_8 = v0 ^ 109259731275367L;
                    var16_9 = ZkmStringPool.a("r", (long)2495432475887632125L, (long)var2_2);
                    
                    if (this.z.a().booleanValue()) {
                    }
                    ** GOTO lbl28
                
                    this.R = 0;
                    v2 = new Object[1];
                    v2[0] = var14_8;
                    var17_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)2430198022876354241L, (long)var2_2).iterator();
                    while (true) {
                        if (var17_10.hasNext()) {
                            var18_11 = (BlockEntity)var17_10.next();
                            v3 = var18_11;
                        }
lbl28:
                        // 4 sources

                        
                        if (this.B.a().booleanValue()) {
                            break;
                        }
                        ** GOTO lbl84
                    
                        
                        v5 = v3 instanceof SignBlockEntity;
                    
                        if (!v5) continue;
                        var19_12 = (SignBlockEntity)var18_11;
                        
                        v8 = new Object[2];
                        v8[1] = var19_12;
                        v8[0] = var4_3;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)2586418922241119217L, (long)var2_2) == false) continue;
                    
                        ++this.R;
                        v11 = new Object[4];
                        v11[3] = this.A.a(new Object[0]);
                        v11[2] = new AABB(var19_12.getBlockPos());
                        v11[1] = var6_4;
                        v11[0] = var1_1;
                        this.y.g(v11);
                    }
                    
                    v12 = this.S.isEmpty();
                
                    if (v12) ** GOTO lbl84
                    var17_10 = this.S.iterator();
                    while (true) {
                        block73: {
                            block70: {
                                if (var17_10.hasNext()) {
                                    var18_11 = (DataRecord14)var17_10.next();
                                    var19_12 = new AABB((double)var18_11.a.getX(), (double)var18_11.a.getY(), (double)var18_11.a.getZ(), (double)(var18_11.a.getX() + 1), (double)var18_11.a.getY(), (double)(var18_11.a.getZ() + 1));
                                    v15 = this.y;
                                }
lbl84:
                                // 5 sources

                                
                                if (this.F.a().booleanValue()) {
                                    break;
                                }
                                break block69;
                            
                                
                                v17 = var1_1;
                                v18 = var19_12;
                                if (var18_11.b) {
                                }
                                break block70;
                            
                                v21 = this.D.a(new Object[0]);
                                break block73;
                            }
                            v21 = this.E.a(new Object[0]);
                        }
                        v22 = new Object[8];
                        v22[7] = 0;
                        v22[6] = Float.valueOf(1.0f);
                        v22[5] = Float.valueOf(1.0f);
                        v22[4] = var8_5;
                        v22[3] = LinesTrianglesMode2.Lines;
                        v22[2] = v21;
                        v22[1] = v18;
                        v22[0] = v17;
                        v15.l(v22);
                    }
                    
                    v23 = WorldESP.l.player;
                    ** GOTO lbl130
                
                    
                    if (WorldESP.l.player.tickCount % 20 != 0) break block71;
                    ** GOTO lbl144
                
                    v31 = v30.I.a();
                    if (v31) {
                        this.U.forEach((BiConsumer<BlockPos, Long>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$onRender3D$0(net.minecraft.core.BlockPos java.lang.Long ), (Lnet/minecraft/core/BlockPos;Ljava/lang/Long;)V)((WorldESP)this));
                    }
                }
                var17_10 = null;
                
                v32 = this.M.a();
                if (!v32) break block72;
            
                v35 = new Object[2];
                v35[1] = var12_7;
                v35[0] = (int)Shader.x.I.a(new Object[0]);
                ClientComponent71.e(v35);
                v36 = new Object[1];
                v36[0] = var10_6;
                var17_10 = ClientComponent71.a(v36);
            }
            var25_13 = var18_11 = var17_10;
            var24_14 = var1_1;
            this.T.removeIf((Predicate<ClientHelper2>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender3D$1(dev.boze.client.renderer.RenderHelper dev.boze.client.renderer.Jo8AebRenderHelper dev.boze.client.utils.ClientHelper2 ), (Ldev/boze/client/utils/ClientHelper2;)Z)((RenderHelper)var24_14, var25_13));
        }
        
        v37 = this.N.a();
    
        if (v37) {
            for (Iterator<E> var18_11 : this.V) {
                for (SignBlockEntity var22_19 : var18_11.a) {
                    var23_20 = new AABB((BlockPos)var22_19);
                    
                    v39 = new Object[4];
                    v39[3] = this.P.a(new Object[0]);
                    v39[2] = var23_20;
                    v39[1] = var6_4;
                    v39[0] = var1_1;
                    this.y.g(v39);
                
                }
                
                if (var18_11.c == null) continue;
            
                for (BlockPos var20_16 : var18_11.c) {
                    var21_18 = new AABB(var20_16);
                    v43 = new Object[4];
                    v43[3] = this.Q.a(new Object[0]);
                    v43[2] = var21_18;
                    v43[1] = var6_4;
                    v43[0] = var1_1;
                    this.y.g(v43);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 var1_1) {
        block57: {
            v0 = var2_2 = WorldESP.X ^ 128848180876453L;
            var4_3 = v0 ^ 128740651507106L;
            var6_4 = v0 ^ 80619680184495L;
            var8_5 = ZkmStringPool.a("r", (long)-6776075233159545430L, (long)var2_2);
            
            if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
                return;
            }
        
            
            if (!this.B.a().booleanValue()) break block57;
        
            this.S.clear();
            var9_6 = WorldESP.l.player.blockPosition();
            block39: for (var10_7 = -this.C.a(new Object[0]).intValue(); var10_7 <= this.C.a(new Object[0]); ++var10_7) {
                var11_8 = -this.C.a(new Object[0]).intValue();
                block40: while (true) {
                    if (var11_8 > this.C.a(new Object[0])) {
                        continue block39;
                    }
                    var12_10 = -this.C.a(new Object[0]).intValue();
                    while (true) {
                        block58: {
                            block64: {
                                block59: {
                                    if (var12_10 <= this.C.a(new Object[0])) {
                                        var13_13 = var9_6.offset(var10_7, var11_8, var12_10);
                                        v3 = new Object[3];
                                        v3[2] = WorldESP.l.level.getBlockState(var13_13);
                                        v3[1] = var6_4;
                                        v3[0] = var13_13;
                                        var14_17 /* !! */  = (int)ZkmStringPool.a("r", (Object)v3, (long)-6858764234694792236L, (long)var2_2);
                                        
                                        v4 /* !! */  = var14_17 /* !! */ ;
                                    
                                        if (v4 /* !! */  > 0) {
                                        }
                                        break block58;
                                    }
                                    ++var11_8;
                                    continue block40;
                                    
                                    v6 = this.S;
                                    v7 = v8;
                                    v9 = v8;
                                    v10 = var13_13;
                                    if (var14_17 /* !! */  == 1) {
                                    }
                                    break block59;
                                
                                    v13 = true;
                                    break block64;
                                }
                                v13 = false;
                            }
                            v7(v10, v13);
                            v6.add(v9);
                        }
                        ++var12_10;
                    }
                    break;
                }
            }
        }
        
        
        if (this.N.a().booleanValue()) {
        }
        ** GOTO lbl136
    
        ++this.W;
        v15 = this;
    
        if (v15.W % 20 != 0) {
            return;
        }
        this.V.clear();
        var9_6 = WorldESP.l.player.blockPosition();
        var10_7 = this.O.a(new Object[0]).intValue();
        var11_9 = new ArrayList<BlockPos>();
        var12_10 = -var10_7;
        block42: while (true) {
            if (var12_10 > var10_7) break;
            var13_14 = -var10_7;
            while (true) {
                if (var13_14 <= var10_7) {
                } else {
                    ++var12_10;
                    continue block42;
                }
                for (var14_17 /* !! */  = -var10_7; var14_17 /* !! */  <= var10_7; ++var14_17 /* !! */ ) {
                    var15_19 /* !! */  = var9_6.offset(var12_10, var13_14, var14_17 /* !! */ );
                    
                    v18 = WorldESP.l.level.getBlockState(var15_19 /* !! */ ).getBlock() instanceof BedBlock;
                
                    
                    if (!v18) continue;
                    var11_9.add(var15_19 /* !! */ );
                    continue;
                
                }
                ++var13_14;
            }
            break;
        }
        v21 = new Object[4];
        v21[3] = (ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, a(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((WorldESP)this);
        v21[2] = var4_3;
        v21[1] = var11_9;
        v21[0] = WorldESP.l.level;
        var12_11 = ClientHelper11.a(v21).iterator();
        while (true) {
            block65: {
                block63: {
                    block62: {
                        block61: {
                            block60: {
                                if (var12_11.hasNext()) {
                                    var13_15 = (BlockHelper11)var12_11.next();
                                    
                                    v22 = var13_15.b6();
                                    break block60;
                                
                                }
                                for (var12_12 = 0; var12_12 < this.V.size(); ++var12_12) {
                                    var13_16 = (BlockHelper7)this.V.get(var12_12);
                                }
lbl136:
                                // 2 sources

                                return;
                            }
                            
                            if (v22) ** GOTO lbl155
                            ** GOTO lbl150
                        
                            v28 = v27.isEmpty();
                            
                            if (!v28) break block61;
lbl155:
                            // 2 sources

                            v29 = null;
                            break block62;
                        
                        }
                        v29 = ((BlockHelper12)var13_15.b5().get(0)).b9();
                    }
                    var14_18 = v29;
                    
                    v31 = var13_15;
                    if (!v31.b7()) break block63;
                
                    v34 = null;
                    break block65;
                }
                v34 = var13_15.b4();
            }
            var15_19 /* !! */  = v34;
            this.V.add(new BlockHelper7((BlockPos[])var13_15.b3().toArray((IntFunction<BlockPos[]>)LambdaMetafactory.metafactory(null, null, null, (I)Ljava/lang/Object;, lambda$onRotate$0(int ), (I)[Lnet/minecraft/core/BlockPos;)()), (List)var15_19 /* !! */ , var14_18));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        Object object;
        Object object2;
        block23: {
            Packet packet;
            CallSite callSite;
            long l;
            long l2;
            block22: {
                boolean bl;
                block21: {
                    l2 = X ^ 0x48411E3199ECL;
                    l = l2 ^ 0x5ADADB70E277L;
                    callSite = ZkmStringPool.a("r", (long)3224496058793947363L, (long)l2);
                    
                    bl = this.F.a();
                    if (callSite != false) break block21;
                
                    {
                        if (!bl) return;
                    }
                    bl = this.I.a();
                }
                if (!bl) return;
                object2 = moduleState11.c;
                
                packet = object2;
                if (callSite != false) break block22;
            
                {
                    if (!(packet instanceof ServerboundUseItemOnPacket)) return;
                }
                packet = object2;
            }
            ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
            object2 = ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)3297412469907271941L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            object = PacketComponent2.c(objectArray).getItem();
            if (callSite != false) return;
        
            {
                if (object == Items.END_CRYSTAL) break block23;
                if (WorldESP.l.player.getOffhandItem().getItem() != Items.END_CRYSTAL) return;
            }
        }
        object = this.U.put(object2.getBlockPos(), System.currentTimeMillis());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        boolean bl;
        Packet packet;
        long l;
        block28: {
            ClientboundAddEntityPacket clientboundAddEntityPacket;
            block29: {
                ClientboundAddEntityPacket clientboundAddEntityPacket2;
                CallSite callSite;
                block27: {
                    Packet packet2;
                    block26: {
                        l = X ^ 0xE3BBA6FD215L;
                        callSite = ZkmStringPool.a("r", (long)7341767641696661112L, (long)l);
                        if (this.F.a() == false) return;
                        packet = moduleState10.c;
                        
                        packet2 = packet;
                        if (callSite == false) break block26;
                    
                        {
                            if (!(packet2 instanceof ClientboundAddEntityPacket)) return;
                        }
                        packet2 = packet;
                    }
                    clientboundAddEntityPacket = (ClientboundAddEntityPacket)packet2;
                    
                    clientboundAddEntityPacket2 = clientboundAddEntityPacket;
                    if (callSite == false) break block27;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)7213136276792869693L, (long)l) != EntityTypes.END_CRYSTAL) return;
                    }
                    clientboundAddEntityPacket2 = clientboundAddEntityPacket;
                }
                packet = BlockPos.containing((double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)7483118316939377046L, (long)l), (double)(ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7226982856701840656L, (long)l) - 1.0), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7226650135530341519L, (long)l));
                
                bl = this.I.a();
                if (callSite == false) break block28;
            
                {
                    if (!bl) break block29;
                    if (!this.U.containsKey(packet)) return;
                }
            }
            this.T.add(new ClientHelper2(this, new Vec3((double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7483118316939377046L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7226982856701840656L, (long)l), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)7226650135530341519L, (long)l))));
            bl = this.I.a();
        }
        
        if (!bl) return;
        this.U.remove(packet);
        return;
    
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        ArrayList arrayList;
        long l = (Long)objectArray[0];
        long l2 = (l = X ^ l) ^ 0x29E8A0DAF70AL;
        ArrayList arrayList2 = new ArrayList();
        CallSite callSite = ZkmStringPool.a("r", (long)2245431393764709554L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2167817498206108475L, (long)l).iterator();
        block2: while (iterator.hasNext()) {
            LevelChunk levelChunk = (LevelChunk)iterator.next();
            
            do {
                if (l > 0L) {
                    arrayList = arrayList2;
                    if (callSite == false) return arrayList;
                    arrayList.addAll(levelChunk.getBlockEntities().values());
                }
                if (callSite != false) continue block2;
            } while (l < 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        ArrayList<LevelChunk> arrayList = new ArrayList<LevelChunk>();
        CallSite callSite = ZkmStringPool.a("r", (long)6614877638137939856L, (long)l);
        int n = (Integer)WorldESP.l.options.renderDistance().get();
        int n2 = -n;
        while (n2 <= n) {
            CallSite callSite2;
            block11: {
                block12: {
                    int n3 = -n;
                    while (n3 <= n) {
                        CallSite callSite3;
                        block13: {
                            block14: {
                                block15: {
                                    LevelChunk levelChunk = WorldESP.l.level.getChunkSource().getChunkNow((int)WorldESP.l.player.getX() / 0 + n2, (int)WorldESP.l.player.getZ() / 0 + n3);
                                    
                                    callSite2 = callSite;
                                    if (l <= 0L) break block11;
                                    if (callSite2 != false) break block12;
                                
                                    {
                                        callSite3 = callSite;
                                        if (l <= 0L) break block13;
                                        if (callSite3 != false) break block14;
                                        if (levelChunk == null) break block15;
                                    }
                                    arrayList.add(levelChunk);
                                }
                                ++n3;
                            }
                            callSite3 = callSite;
                        }
                        if (callSite3 == false) continue;
                    }
                    if (l >= 0L) {
                        ++n2;
                    }
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        CallSite callSite;
        SignText signText;
        CallSite callSite2;
        long l;
        block16: {
            l = (Long)objectArray[0];
            SignBlockEntity signBlockEntity = (SignBlockEntity)objectArray[1];
            l = X ^ l;
            SignText signText2 = signBlockEntity.getText(true);
            callSite2 = ZkmStringPool.a("r", (long)-5965710550148189847L, (long)l);
            int n = 0;
            while (n < 4) {
                CallSite callSite3;
                block17: {
                    block18: {
                        block19: {
                            signText = signText2;
                            Object object = callSite2;
                            if (l >= 0L) {
                                if (object != false) break block16;
                                object = n;
                            }
                            Component component = signText.getMessage((int)object, true);
                            
                            callSite3 = callSite2;
                            if (l < 0L) break block17;
                            if (callSite3 != false) break block18;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)component, (long)-5885309297105344257L, (long)l).isEmpty()) break block19;
                                return false;
                            }
                        }
                        ++n;
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 == false) continue;
            }
            signText = signBlockEntity.getText(false);
        }
        SignText signText3 = signText;
        int n = 0;
        do {
            block20: {
                block21: {
                    if (n >= 4) return true;
                    Component component = signText3.getMessage(n, true);
                    
                    callSite = callSite2;
                    if (l <= 0L) continue;
                    if (callSite != false) break block20;
                
                    {
                        boolean bl = ZkmStringPool.a("\u00fd", (Object)component, (long)-5885309297105344257L, (long)l).isEmpty();
                        if (callSite2 != false) return bl;
                        if (bl) break block21;
                        return false;
                    }
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite == false);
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
        block42: {
            block43: {
                block41: {
                    block39: {
                        block40: {
                            block37: {
                                block38: {
                                    block36: {
                                        var3_1 = (BlockPos)var0[0];
                                        var1_2 = (Long)var0[1];
                                        var4_3 = (BlockState)var0[2];
                                        var5_4 = (var1_2 = WorldESP.X ^ var1_2) ^ 40702238282782L;
                                        var7_5 = ZkmStringPool.a("r", (long)2887848278147167311L, (long)var1_2);
                                        
                                        v0 = var4_3.getBlock() instanceof AirBlock;
                                        if (var7_5 != false) return v0;
                                        if (v0 != 0) break block36;
                                        return 0;
                                    
                                    }
                                    var8_6 = var3_1.below();
                                    var9_7 = WorldESP.l.level.getBlockState(var8_6);
                                    
                                    v2 = var9_7;
                                    if (var1_2 <= 0L) break block37;
                                
                                    {
                                        if (v2.getBlock() != Blocks.BEDROCK) break block38;
                                        return 0;
                                    }
                                }
                                v2 = var9_7;
                            }
                            
                            v5 = new Object[2];
                            v5[1] = var5_4;
                            v5[0] = v2;
                            v6 = ZkmStringPool.a("r", (Object)v5, (long)3088892008272856448L, (long)var1_2);
                        
                            {
                                if (v6 != false) break block39;
                                v11 = var9_7;
                                if (var1_2 <= 0L) break block40;
                            }
                            if (v11.getCollisionShape((BlockGetter)WorldESP.l.level, var8_6) != Shapes.block()) {
                                return 0;
                            }
                            v11 = var9_7;
                        }
                        
                        v12 = (int)v11.propagatesSkylightDown();
                        v13 = var7_5;
                        if (var1_2 >= 0L) {
                            if (v13 != false) break block41;
                        }
                        ** GOTO lbl76
                    
                        {
                            if (v12 == 0) break block39;
                            return 0;
                        }
                    }
                    v12 = WorldESP.l.level.getBrightness(LightLayer.BLOCK, var3_1);
                }
                
                v13 = var7_5;
lbl76:
                // 2 sources

                if (var1_2 > 0L) {
                    if (v13 != false) break block42;
                }
                ** GOTO lbl92
            
                {
                    if (v12 <= 0) break block43;
                    return 0;
                }
            }
            v12 = WorldESP.l.level.getBrightness(LightLayer.SKY, var3_1);
        }
        
        v13 = var7_5;
lbl92:
        // 2 sources

        if (v13 != false) return v12;
    
        {
            if (v12 <= 0) return 2;
            return 1;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] var0) {
        block19: {
            block16: {
                block18: {
                    block17: {
                        var3_1 = (BlockState)var0[0];
                        var1_2 = (Long)var0[1];
                        var1_2 = WorldESP.X ^ var1_2;
                        var4_3 = ZkmStringPool.a("r", (long)-3654698396337204965L, (long)var1_2);
                        
                        v0 = var3_1.getBlock() instanceof SlabBlock;
                        if (var4_3 != false) break block16;
                        if (!v0) break block17;
                        ** GOTO lbl14
                    
                    }
                    v2 = var3_1;
                }
                
                if (var1_2 <= 0L) break block19;
                v3 = var4_3;
lbl38:
                // 2 sources

                if (v3 != false) break block19;
                v0 = v2.getBlock() instanceof StairBlock;
            
            }
            if (v0 == false) return false;
            v2 = var3_1;
        }
        
        if (v2.getValue((Property)StairBlock.HALF) != Half.TOP) return false;
        return true;
    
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
        block27: {
            block29: {
                CallSite callSite;
                long l;
                long l2;
                long l3;
                block28: {
                    long l4;
                    block26: {
                        l3 = (Long)objectArray[0];
                        long l5 = l3;
                        long l6 = l5 ^ 0x460BEEF122CEL;
                        l2 = l5 ^ 0x7FFA67A29DB9L;
                        l = l5 ^ 0x7E776F7E0B6CL;
                        l4 = l5 ^ 0x442FD72FA4DL;
                        callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l3);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l3);
                        if (callSite != false) break block26;
                    
                        {
                            if (object == false) break block27;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        object = this.y.a(objectArray2);
                    }
                    
                    if (callSite != false) break block28;
                
                    {
                        if (object == false) break block27;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6298790251618705075L, (long)l3);
                }
                
                if (callSite != false) return (boolean)object;
            
                {
                    if (object != false) break block29;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-5951243057235634234L, (long)l3) != false) break block29;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6024849034723869078L, (long)l3) == false) break block27;
            }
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
        block27: {
            block29: {
                CallSite callSite;
                long l;
                long l2;
                long l3;
                block28: {
                    long l4;
                    block26: {
                        l3 = (Long)objectArray[0];
                        long l5 = l3;
                        l2 = l5 ^ 0x69D04E5A6DEAL;
                        long l6 = l5 ^ 0x4905FFD882D5L;
                        l = l5 ^ 0x3A570811B2B1L;
                        l4 = l5 ^ 0x17DBC28A582EL;
                        callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l3);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l3);
                        if (callSite != false) break block26;
                    
                        {
                            if (object == false) break block27;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        object = this.y.a(objectArray2);
                    }
                    
                    if (callSite != false) break block28;
                
                    {
                        if (object == false) break block27;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1092519547709201268L, (long)l3);
                }
                
                if (callSite != false) return (boolean)object;
            
                {
                    if (object != false) break block29;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)1117519673064595506L, (long)l3) != false) break block29;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)1077817756549454985L, (long)l3) == false) break block27;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block20: {
            block19: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-1818812717372150439L, (long)var2_2);
                
                v0 = this.B.a();
                if (var4_3 == false) break block19;
            
                {
                    if (v0 == false) return false;
                }
                v0 = this.S.isEmpty();
            }
            
            v3 = var4_3;
            if (var2_2 >= 0L) {
                if (v3 == false) break block20;
            }
            ** GOTO lbl33
        
            {
                if (v0 != false) return false;
            }
            v0 = this.D.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 == false) return v0;
    
        {
            if (v0 == false) return true;
            v0 = this.E.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (var4_3 == false) return v0;
        }
        if (v0 != false) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] var1_1) {
        block20: {
            block19: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-1864603200815318461L, (long)var2_2);
                
                v0 = this.B.a();
                if (var4_3 != false) break block19;
            
                {
                    if (v0 == false) return false;
                }
                v0 = this.S.isEmpty();
            }
            
            v3 = var4_3;
            if (var2_2 >= 0L) {
                if (v3 != false) break block20;
            }
            ** GOTO lbl33
        
            {
                if (v0 != false) return false;
            }
            v0 = this.D.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 != false) return v0;
    
        {
            if (v0 != false) return true;
            v0 = this.E.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (var4_3 != false) return v0;
        }
        if (v0 == false) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-8965542696905482289L, (long)var2_2);
                
                v0 = this.z.a().booleanValue();
                if (var4_3 != false) break block13;
            
                {
                    if (v0 == 0) return (boolean)0;
                }
                v0 = this.R;
            }
            
            v3 = var4_3;
            if (var2_2 >= 0L) {
                if (v3 != false) break block14;
            }
            ** GOTO lbl33
        
            {
                if (v0 <= 0) return (boolean)0;
            }
            v0 = this.A.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 != false) return (boolean)v0;
        if (v0 != 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block14: {
            block13: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)1019351061201880510L, (long)var2_2);
                
                v0 = this.z.a().booleanValue();
                if (var4_3 == false) break block13;
            
                {
                    if (v0 == 0) return (boolean)0;
                }
                v0 = this.R;
            }
            
            v3 = var4_3;
            if (var2_2 > 0L) {
                if (v3 == false) break block14;
            }
            ** GOTO lbl33
        
            {
                if (v0 <= 0) return (boolean)0;
            }
            v0 = this.A.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 == false) return (boolean)v0;
        if (v0 == 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] var1_1) {
        block20: {
            block19: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)1533194087086508314L, (long)var2_2);
                
                v0 = this.N.a();
                if (var4_3 != false) break block19;
            
                {
                    if (v0 == false) return false;
                }
                v0 = this.V.isEmpty();
            }
            
            v3 = var4_3;
            if (var2_2 > 0L) {
                if (v3 != false) break block20;
            }
            ** GOTO lbl33
        
            {
                if (v0 != false) return false;
            }
            v0 = this.P.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 != false) return v0;
    
        {
            if (v0 == false) return true;
            v0 = this.Q.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (var4_3 != false) return v0;
        }
        if (v0 != false) return false;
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
        block20: {
            block19: {
                var2_2 = (Long)var1_1[0];
                var2_2 = WorldESP.X ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-3180694384974196857L, (long)var2_2);
                
                v0 = this.N.a();
                if (var4_3 != false) break block19;
            
                {
                    if (v0 == false) return false;
                }
                v0 = this.V.isEmpty();
            }
            
            v3 = var4_3;
            if (var2_2 > 0L) {
                if (v3 != false) break block20;
            }
            ** GOTO lbl33
        
            {
                if (v0 != false) return false;
            }
            v0 = this.P.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v3 = var4_3;
lbl33:
        // 2 sources

        if (v3 != false) return v0;
    
        {
            if (v0 != false) return true;
            v0 = this.Q.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (var4_3 != false) return v0;
        }
        if (v0 == false) return false;
        return true;
    }

    private double a(BlockPos blockPos) {
        double d;
        long l;
        long l2 = l = X ^ 0x4C87D8148B26L;
        long l3 = l2 ^ 0x78A89DB091BBL;
        long l4 = l2 ^ 0x3C4A6B3E9B74L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = blockPos;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4419070582697858552L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = callSite;
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        float f = ClientComponent105.a(objectArray2);
        
        d = f > 0.0f ? 1.0 / (double)f : Double.MAX_VALUE;
    
        return d;
    }

    private ItemStack a(Object[] objectArray) {
        ItemStack itemStack;
        block3: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            l = X ^ l;
            BlockState blockState = WorldESP.l.level.getBlockState(blockPos);
            ItemStack itemStack2 = WorldESP.l.player.getMainHandItem();
            float f = itemStack2.getDestroySpeed(blockState);
            int n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)1652324832470506869L, (long)l);
            while (n < WorldESP.l.player.getInventory().getContainerSize()) {
                CallSite callSite2;
                block4: {
                    block5: {
                        block6: {
                            ItemStack itemStack3;
                            itemStack = itemStack3 = WorldESP.l.player.getInventory().getItem(n);
                            if (callSite == false) break block3;
                            float f2 = itemStack.getDestroySpeed(blockState);
                            
                            callSite2 = callSite;
                            if (l < 0L) break block4;
                            if (callSite2 == false) break block5;
                            if (!(f2 > f)) break block6;
                        
                            f = f2;
                            itemStack2 = itemStack3;
                        }
                        ++n;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) continue;
            }
            itemStack = itemStack2;
        }
        return itemStack;
    }

    private static /* synthetic */ BlockPos[] lambda$onRotate$0(int n) {
        return new BlockPos[n];
    }

    private static /* synthetic */ boolean lambda$onRender3D$1(RenderHelper renderHelper, Jo8AebRenderHelper jo8AebRenderHelper, ClientHelper2 clientHelper2) {
        long l = X ^ 0x224684FF7EE3L;
        long l2 = l ^ 0x15ED95E622F1L;
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 48);
        int n3 = (int)(l2 << 32 >>> 32);
        Object[] objectArray = new Object[5];
        objectArray[4] = n3;
        objectArray[3] = (int)((short)n2);
        objectArray[2] = jo8AebRenderHelper;
        objectArray[1] = renderHelper;
        objectArray[0] = (int)((short)n);
        return (boolean)ZkmStringPool.a("\u00fd", (Object)clientHelper2, (Object)objectArray, (long)-3981314848541288219L, (long)l);
    }

    private /* synthetic */ void lambda$onRender3D$0(BlockPos blockPos, Long l) {
        long l2 = X ^ 0x6864BC50C0E2L;
        
        if (System.currentTimeMillis() - l > fb) {
            this.U.remove(blockPos);
        }
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        X = 123823361536330L;
        ab = new HashMap(13);
        long l = X ^ 0x27D71FB4AF34L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4448496262811523425L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                fb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new WorldESP();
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

