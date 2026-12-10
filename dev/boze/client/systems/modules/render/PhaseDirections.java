/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.ClientHelper21;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PhaseDirections
extends Module {
    public static final PhaseDirections x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ClientColorBindingImpl A;
    private final ClientColorBindingImpl B;
    private final ClientColorBindingImpl C;
    private final ValueSetting9 D;
    private final ToggleOption E;
    private final Jo8AebRenderHelper F;
    private Jo8AebRenderHelper G;
    private static final long H;
    private static final Map K;

    public PhaseDirections() {
        long l;
        long l2 = l = H ^ 0x4F892E58CEA7L;
        long l3 = l2 ^ 0x1133B18184DFL;
        long l4 = l2 ^ 0x16990D5534BEL;
        super("PhaseDirections", "Shows which directions are safe for pearl phasing", HudGraphMode.Render, l4);
        this.y = new ToggleOption("OnlyInHoles", false, "Only in holes");
        this.z = new ToggleOption("Corners", true, "Show corners");
        this.A = new ClientColorBindingImpl("Safe", ISO88591CryptoHelper3.g, "Color for safe blocks");
        this.B = new ClientColorBindingImpl("Mineable", ISO88591CryptoHelper3.e, "Color for mineable blocks");
        this.C = new ClientColorBindingImpl("Unsafe", ISO88591CryptoHelper3.f, "Color for unsafe blocks");
        this.D = new ValueSetting9("Rectangle", 0.0f, 0.0f, 1.0f, 0.01f, "Height of the rectangles");
        this.E = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.F = new Jo8AebRenderHelper(false, l3, false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper var1_1) {
        block52: {
            block54: {
                block51: {
                    v0 = var2_2 = PhaseDirections.H ^ 6048011895090L;
                    var4_3 = v0 ^ 111995700878444L;
                    var6_4 = v0 ^ 140391413129836L;
                    var8_5 = v0 ^ 53856153092008L;
                    var10_6 = v0 ^ 37096089519308L;
                    var12_7 = v0 ^ 75783656716988L;
                    var14_8 = v0 ^ 140704388345076L;
                    var16_9 = ZkmStringPool.a("r", (long)-72438440374066526L, (long)var2_2);
                    
                    v1 = this;
                
                    {
                        if (!v1.E.a().booleanValue()) break block51;
                    }
                    v5 = new Object[2];
                    v5[1] = var10_6;
                    v5[0] = (int)Shader.x.I.a(new Object[0]);
                    ClientComponent71.e(v5);
                    v6 = new Object[1];
                    v6[0] = var8_5;
                    this.G = ClientComponent71.a(v6);
                    break block54;
                }
                this.G = null;
            }
            
            v7 = this.y.a();
        
            {
                if (!v7) break block52;
            }
            v10 = new Object[2];
            v10[1] = var12_7;
            v10[0] = true;
            if (!ClientComponent94.a(v10)) {
                return;
            }
        }
        var17_10 = PhaseDirections.l.player.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
        var18_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{var17_10}, (long)-97659493292184980L, (long)var2_2);
        var19_12 = var18_11.iterator();
        while (var19_12.hasNext()) {
            var20_13 = (BlockPos)var19_12.next();
            for (Direction var24_17 : Direction.values()) {
                block53: {
                    
                    if (var24_17.getAxis() == Direction.Axis.Y) {
                        continue;
                    }
                
                    var25_18 = var20_13.relative(var24_17);
                    var26_19 = PhaseDirections.l.level.getBlockState(var25_18);
                    
                    v12 = new Object[2];
                    v12[1] = var14_8;
                    v12[0] = var26_19;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-184820051141195322L, (long)var2_2) == false) continue;
                
                    var27_20 = var25_18.below();
                    var28_21 = PhaseDirections.l.level.getBlockState(var27_20);
                    
                    
                    if (var28_21.isAir()) ** GOTO lbl98
                
                
                    {
                        if (var28_21.getBlock() == Blocks.LAVA) ** GOTO lbl98
                    }
                    
                    
                    if (var28_21.getBlock() == Blocks.WATER) {
                    }
                    ** GOTO lbl111
                
lbl98:
                    // 3 sources

                    v19 = new Object[5];
                    v19[4] = var4_3;
                    v19[3] = this.C.a(new Object[0]);
                    v19[2] = var24_17;
                    v19[1] = var25_18;
                    v19[0] = this.F;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-254945094165957215L, (long)var2_2);
                
                    
                    continue;
lbl111:
                    // 1 sources

                    v21 = var28_21.getBlock();
                    v22 = Blocks.BEDROCK;
                
                    
                    
                    if (v21 != v22) break block53;
                
                    v25 = var26_19.getBlock();
                    v26 = Blocks.BEDROCK;
                
                    
                    if (v25 == v26) {
                        v28 = new Object[5];
                        v28[4] = var4_3;
                        v28[3] = this.A.a(new Object[0]);
                        v28[2] = var24_17;
                        v28[1] = var25_18;
                        v28[0] = this.F;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-254945094165957215L, (long)var2_2);
                        continue;
                    }
                
                    v32 = new Object[5];
                    v32[4] = var4_3;
                    v32[3] = this.B.a(new Object[0]);
                    v32[2] = var24_17;
                    v32[1] = var25_18;
                    v32[0] = this.F;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-254945094165957215L, (long)var2_2);
                    continue;
                }
                v33 = new Object[5];
                v33[4] = var4_3;
                v33[3] = this.B.a(new Object[0]);
                v33[2] = var24_17;
                v33[1] = var25_18;
                v33[0] = this.F;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-254945094165957215L, (long)var2_2);
            }
        }
        
        v34 = this.z.a();
    
        if (v34) {
            var19_12 = Map.of(BlockPos.containing((double)(var17_10.minX - 1.0), (double)var17_10.minY, (double)(var17_10.minZ - 1.0)), new Vec3i(1, 0, 1), BlockPos.containing((double)(var17_10.minX - 1.0), (double)var17_10.minY, (double)(var17_10.maxZ + 1.0)), new Vec3i(1, 0, 0), BlockPos.containing((double)(var17_10.maxX + 1.0), (double)var17_10.minY, (double)(var17_10.minZ - 1.0)), new Vec3i(0, 0, 1), BlockPos.containing((double)(var17_10.maxX + 1.0), (double)var17_10.minY, (double)(var17_10.maxZ + 1.0)), new Vec3i(0, 0, 0));
            var30_22 = var1_1;
            var29_23 = this;
            var19_12.forEach((BiConsumer<BlockPos, Vec3i>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$onRender3D$0(dev.boze.client.renderer.RenderHelper net.minecraft.core.BlockPos net.minecraft.core.Vec3i ), (Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Vec3i;)V)((PhaseDirections)var29_23, (RenderHelper)var30_22));
        }
        v36 = new Object[2];
        v36[1] = var6_4;
        v36[0] = var1_1.b;
        this.F.c(v36);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        var4_2 = (RenderHelper)var1_1[0];
        var5_3 = (BlockPos)var1_1[1];
        var6_4 = (Vec3i)var1_1[2];
        var7_5 = (StringState9)var1_1[3];
        var2_6 = (Long)var1_1[4];
        v0 = var2_6 = PhaseDirections.H ^ var2_6;
        var8_7 = v0 ^ 126819024935173L;
        var10_8 = v0 ^ 18603686956079L;
        var12_9 = v0 ^ 39535825285085L;
        var15_10 = new Vec3((double)(var5_3.getX() + var6_4.getX()), (double)var5_3.getY(), (double)(var5_3.getZ() + var6_4.getZ()));
        var16_11 = new Vec3((double)(var5_3.getX() + var6_4.getX()), (double)(var5_3.getY() + 1), (double)(var5_3.getZ() + var6_4.getZ()));
        var14_12 = ZkmStringPool.a("r", (long)-7000732071512926909L, (long)var2_6);
        
        if (this.D.a(new Object[0]).floatValue() > 0.0f) {
        }
        ** GOTO lbl33
    
        var17_13 = new AABB(var15_10, var16_11);
        var17_13 = var17_13.inflate((double)this.D.a(new Object[0]).floatValue() * 0.5, 0.0, (double)this.D.a(new Object[0]).floatValue() * 0.5);
        
        block11: {
            v2 = new Object[3];
            v2[2] = var7_5;
            v2[1] = var12_9;
            v2[0] = var17_13;
            this.F.e(v2);
            if (var2_6 > 0L) {
                return;
            }
            break block11;
lbl33:
            // 1 sources

            v3 = new Object[4];
            v3[3] = var7_5;
            v3[2] = var8_7;
            v3[1] = var16_11;
            v3[0] = var15_10;
            this.F.o(v3);
        }
        v4 = this;
    
        
        v6 = v4.G;
    
        {
            if (v6 == null) return;
        }
        v9 = new Object[10];
        v9[9] = Float.valueOf(var7_5.c);
        v9[8] = Float.valueOf(var7_5.c);
        v9[7] = var7_5.b;
        v9[6] = var16_11.z;
        v9[5] = var10_8;
        v9[4] = var16_11.y;
        v9[3] = var16_11.x;
        v9[2] = var15_10.z;
        v9[1] = var15_10.y;
        v9[0] = var15_10.x;
        this.G.p(v9);
    }

    /*
     * Unable to fully structure code
     */
    private void b(Object[] var1_1) {
        var4_2 = (Jo8AebRenderHelper)var1_1[0];
        var6_3 = (BlockPos)var1_1[1];
        var7_4 = (Direction)var1_1[2];
        var5_5 = (StringState9)var1_1[3];
        var2_6 = (Long)var1_1[4];
        var8_7 = (var2_6 = PhaseDirections.H ^ var2_6) ^ 134962004796524L;
        var10_8 = ZkmStringPool.a("r", (long)6620903054934954105L, (long)var2_6);
        switch (ClientHelper21.a[var7_4.getOpposite().ordinal()]) {
            case 1: {
                var11_9 = new Vec3((double)var6_3.getX(), (double)var6_3.getY(), (double)var6_3.getZ());
                var12_10 = new Vec3((double)(var6_3.getX() + 1), (double)var6_3.getY(), (double)var6_3.getZ());
                v0 = new Object[5];
                v0[4] = var5_5;
                v0[3] = var12_10;
                v0[2] = var11_9;
                v0[1] = var4_2;
                v0[0] = var8_7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)6496031000807875034L, (long)var2_6);
                v1 = var10_8;
                if (var2_6 > 0L) {
                    if (v1 != false) break;
                }
                ** GOTO lbl38
            }
            case 2: {
                var11_9 = new Vec3((double)var6_3.getX(), (double)var6_3.getY(), (double)(var6_3.getZ() + 1));
                var12_10 = new Vec3((double)(var6_3.getX() + 1), (double)var6_3.getY(), (double)(var6_3.getZ() + 1));
                v2 = new Object[5];
                v2[4] = var5_5;
                v2[3] = var12_10;
                v2[2] = var11_9;
                v2[1] = var4_2;
                v2[0] = var8_7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)6496031000807875034L, (long)var2_6);
                v1 = var10_8;
lbl38:
                // 2 sources

                if (var2_6 >= 0L) {
                    if (v1 != false) break;
                }
                ** GOTO lbl54
            }
            case 3: {
                var11_9 = new Vec3((double)(var6_3.getX() + 1), (double)var6_3.getY(), (double)var6_3.getZ());
                var12_10 = new Vec3((double)(var6_3.getX() + 1), (double)var6_3.getY(), (double)(var6_3.getZ() + 1));
                v3 = new Object[5];
                v3[4] = var5_5;
                v3[3] = var12_10;
                v3[2] = var11_9;
                v3[1] = var4_2;
                v3[0] = var8_7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)6496031000807875034L, (long)var2_6);
                if (var2_6 <= 0L) break;
                v1 = var10_8;
lbl54:
                // 2 sources

                if (v1 != false) break;
            }
            case 4: {
                var11_9 = new Vec3((double)var6_3.getX(), (double)var6_3.getY(), (double)var6_3.getZ());
                var12_10 = new Vec3((double)var6_3.getX(), (double)var6_3.getY(), (double)(var6_3.getZ() + 1));
                v4 = new Object[5];
                v4[4] = var5_5;
                v4[3] = var12_10;
                v4[2] = var11_9;
                v4[1] = var4_2;
                v4[0] = var8_7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)6496031000807875034L, (long)var2_6);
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
    private void c(Object[] var1_1) {
        block12: {
            var5_2 = (Long)var1_1[0];
            var4_3 = (Jo8AebRenderHelper)var1_1[1];
            var7_4 = (Vec3)var1_1[2];
            var3_5 = (Vec3)var1_1[3];
            var2_6 = (StringState9)var1_1[4];
            v0 = var5_2 = PhaseDirections.H ^ var5_2;
            var8_7 = v0 ^ 119043700409222L;
            var10_8 = v0 ^ 17565840594604L;
            var12_9 = v0 ^ 121131767746671L;
            var14_10 = ZkmStringPool.a("r", (long)-4107640218607773022L, (long)var5_2);
            
            v1 = this;
        
            {
                if (v1.D.a(new Object[0]).floatValue() != 0.0f) ** GOTO lbl64
            }
            v4 = new Object[4];
            v4[3] = var2_6;
            v4[2] = var8_7;
            v4[1] = var3_5;
            v4[0] = var7_4;
            var4_3.o(v4);
            
            v5 = this.G;
            if (var5_2 <= 0L) break block12;
        
            {
                if (v5 == null) return;
            }
            v5 = this.G;
        }
        
        v8 = new Object[10];
        v8[9] = Float.valueOf(var2_6.c);
        v8[8] = Float.valueOf(var2_6.c);
        v8[7] = var2_6.b;
        v8[6] = var3_5.z;
        v8[5] = var10_8;
        v8[4] = var3_5.y;
        v8[3] = var3_5.x;
        v8[2] = var7_4.z;
        v8[1] = var7_4.y;
        v8[0] = var7_4.x;
        v5.p(v8);
        if (var5_2 <= 0L) return;
        return;
lbl64:
        // 1 sources

        v9 = new Object[15];
        v9[14] = LinesTrianglesMode2.Full;
        v9[13] = var2_6;
        v9[12] = var7_4.z;
        v9[11] = var7_4.y + (double)this.D.a(new Object[0]).floatValue();
        v9[10] = var12_9;
        v9[9] = var7_4.x;
        v9[8] = var3_5.z;
        v9[7] = var3_5.y + (double)this.D.a(new Object[0]).floatValue();
        v9[6] = var3_5.x;
        v9[5] = var3_5.z;
        v9[4] = var3_5.y;
        v9[3] = var3_5.x;
        v9[2] = var7_4.z;
        v9[1] = var7_4.y;
        v9[0] = var7_4.x;
        var4_3.y(v9);
        return;
    
    }

    private boolean a(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                BlockState blockState = (BlockState)objectArray[0];
                long l = (Long)objectArray[1];
                l = H ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3132875982886674657L, (long)l);
                
                float f2 = blockState.getBlock().getExplosionResistance() - 600.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == false) break block2;
                if (f < 0) break block3;
            
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    private Set a(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        return new HashSet<BlockPos>(Arrays.asList(BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.minX, (double)aABB.minY, (double)aABB.maxZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)aABB.minZ), BlockPos.containing((double)aABB.maxX, (double)aABB.minY, (double)aABB.maxZ)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender3D$0(RenderHelper var1_1, BlockPos var2_2, Vec3i var3_3) {
        block28: {
            v0 = var4_4 = PhaseDirections.H ^ 76744687692431L;
            var6_5 = v0 ^ 70046107109193L;
            var8_6 = v0 ^ 121954687038187L;
            var11_7 = PhaseDirections.l.level.getBlockState(var2_2);
            var10_8 = ZkmStringPool.a("r", (long)1532320996515334431L, (long)var4_4);
            v1 = new Object[2];
            v1[1] = var6_5;
            v1[0] = var11_7;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)1644415744099541627L, (long)var4_4) == false) return;
            var12_9 = var2_2.below();
            var13_10 = PhaseDirections.l.level.getBlockState(var12_9);
            
            
            if (var13_10.isAir()) ** GOTO lbl36
        
        
            {
                if (var13_10.getBlock() == Blocks.LAVA) ** GOTO lbl36
            }
            
            
            if (var13_10.getBlock() == Blocks.WATER) {
            }
            ** GOTO lbl49
        
lbl36:
            // 3 sources

            v7 = new Object[5];
            v7[4] = var8_6;
            v7[3] = this.C.a(new Object[0]);
            v7[2] = var3_3;
            v7[1] = var2_2;
            v7[0] = var1_1;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)1639931795877825001L, (long)var4_4);
        
            
            return;
lbl49:
            // 1 sources

            v9 = var13_10.getBlock();
            v10 = Blocks.BEDROCK;
        
            
            
            if (v9 != v10) break block28;
        
            v13 = var11_7.getBlock();
            v14 = Blocks.BEDROCK;
        
            
            if (v13 == v14) {
                v16 = new Object[5];
                v16[4] = var8_6;
                v16[3] = this.A.a(new Object[0]);
                v16[2] = var3_3;
                v16[1] = var2_2;
                v16[0] = var1_1;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)1639931795877825001L, (long)var4_4);
                return;
            }
        
            v20 = new Object[5];
            v20[4] = var8_6;
            v20[3] = this.B.a(new Object[0]);
            v20[2] = var3_3;
            v20[1] = var2_2;
            v20[0] = var1_1;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)1639931795877825001L, (long)var4_4);
            return;
        }
        v21 = new Object[5];
        v21[4] = var8_6;
        v21[3] = this.B.a(new Object[0]);
        v21[2] = var3_3;
        v21[1] = var2_2;
        v21[0] = var1_1;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)1639931795877825001L, (long)var4_4);
    }

    static {
        H = 51502860614613L;
        K = new HashMap(13);
        x = new PhaseDirections();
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

