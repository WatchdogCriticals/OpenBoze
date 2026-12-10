/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.AirBlock
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatComplexMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.AirPlace;
import dev.boze.client.utils.ClientHelper20;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockHighlight
extends Module
implements ClientAccessor9 {
    public static final BlockHighlight x;
    private final ModeOption y;
    private final ClientColorBindingImpl z;
    private final ValueSetting9 A;
    private final ClientComponent71 B;
    private static final long C;
    private static final Map F;

    private BlockHighlight() {
        long l = C ^ 0x3FD6047AE954L;
        long l2 = l ^ 0x1F9ED12FB7A0L;
        super("BlockHighlight", "Custom block highlight", HudGraphMode.Render, l2);
        this.y = new ModeOption("Mode", FlatComplexMode.Complex, "Mode for drawing highlight\n - Normal: Draw bounding box\n - Flat: Draw face being faced\n - Complex: Draw model parts\n");
        this.z = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.i, "Color for block highlight");
        this.A = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.B = new ClientComponent71();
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
        block44: {
            block41: {
                block43: {
                    block42: {
                        var2_2 = BlockHighlight.C ^ 41128261826364L;
                        var4_3 = var2_2 ^ 89950498144477L;
                        var8_4 = BlockHighlight.l.hitResult;
                        var6_5 = ZkmStringPool.a("r", (long)3366509490787394851L, (long)var2_2);
                        
                        v0 = var8_4;
                    
                        {
                            if (v0 instanceof BlockHitResult == false) return;
                        }
                        var7_6 = (BlockHitResult)var8_4;
                        
                        v3 = var7_6.getBlockPos();
                    
                        {
                            if (v3 == null) return;
                        }
                        var8_4 = var7_6.getBlockPos();
                        var9_7 = var7_6.getDirection();
                        var10_8 = BlockHighlight.l.level.getBlockState((BlockPos)var8_4);
                        var11_9 = var10_8.getShape((BlockGetter)BlockHighlight.l.level, (BlockPos)var8_4);
                        var12_10 = null;
                        
                        v6 = var11_9.isEmpty();
                    
                        {
                            if (!v6) break block41;
                        }
                        
                        
                        if (var10_8.getBlock() instanceof AirBlock == false) return;
                    
                        v10 = ZkmStringPool.a("\u00fd", (Object)AirPlace.x, (Object)new Object[0], (long)3358444854444885766L, (long)var2_2);
                    
                        if (v10 == false) return;
                        var15_11 = BlockHighlight.l.player.getMainHandItem().getItem();
                        
                        if (!(var15_11 instanceof BlockItem)) break block42;
                    
                        var13_12 = (BlockItem)var15_11;
                        
                        if (!AirPlace.x.A.contains(var13_12.getBlock())) break block43;
                    
                    }
                    var15_11 = BlockHighlight.l.player.getOffhandItem().getItem();
                    
                    v14 = var15_11 instanceof BlockItem;
                
                    if (v14 == false) return;
                    var14_13 = (BlockItem)var15_11;
                    if (AirPlace.x.A.contains(var14_13.getBlock()) != false) return;
                }
                var12_10 = new AABB((BlockPos)var8_4);
            }
            
            if (var11_9.isEmpty()) {
            }
            ** GOTO lbl101
        
            {
                if (var12_10 == null) ** GOTO lbl101
                v19 = this;
                v20 = var1_1;
                v21 = var12_10;
                v22 = this.y.a() == FlatComplexMode.Flat ? var9_7 : null;
            }
            
            v23 = new Object[4];
            v23[3] = var4_3;
            v23[2] = v22;
            v23[1] = v21;
            v23[0] = v20;
            ZkmStringPool.a("\u00fd", (Object)v19, (Object)v23, (long)3245795430395386259L, (long)var2_2);
            return;
lbl101:
            // 2 sources

            if (this.y.a() != FlatComplexMode.Complex) break block44;
        
            var13_12 = var11_9.toAabbs().iterator();
            while (var13_12.hasNext() != false) {
                var14_13 = (AABB)var13_12.next();
                
                v25 = new Object[4];
                v25[3] = var4_3;
                v25[2] = null;
                v25[1] = var14_13.move((BlockPos)var8_4);
                v25[0] = var1_1;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)3245795430395386259L, (long)var2_2);
            
            }
            return;
        }
        var13_12 = var11_9.bounds();
        
        v27 = this;
        v28 = var1_1;
        v29 = var13_12.move((BlockPos)var8_4);
        v30 /* !! */  = this.y.a() == FlatComplexMode.Flat ? var9_7 : null;
    
        v32 = new Object[4];
        v32[3] = var4_3;
        v32[2] = v30 /* !! */ ;
        v32[1] = v29;
        v32[0] = v28;
        ZkmStringPool.a("\u00fd", (Object)v27, (Object)v32, (long)3245795430395386259L, (long)var2_2);
    }

    private void a(Object[] objectArray) {
        block2: {
            long l;
            Object object;
            RenderHelper renderHelper;
            block3: {
                renderHelper = (RenderHelper)objectArray[0];
                object = (AABB)objectArray[1];
                Direction direction = (Direction)objectArray[2];
                long l2 = (Long)objectArray[3];
                long l3 = l2 = C ^ l2;
                l = l3 ^ 0x43714A63DB8DL;
                long l4 = l3 ^ 0x5DE85BDAC3AEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-866667634734223452L, (long)l2);
                
                if (callSite != false) break block2;
                if (direction == null) break block3;
            
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = direction;
                objectArray2[0] = object;
                object = ZkmStringPool.a("r", (Object)objectArray2, (long)-1010190868362674601L, (long)l2);
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = Float.valueOf(this.A.a(new Object[0]).floatValue());
            objectArray3[3] = this.z.a(new Object[0]);
            objectArray3[2] = l;
            objectArray3[1] = object;
            objectArray3[0] = renderHelper;
            this.B.j(objectArray3);
        }
    }

    /*
     * Unable to fully structure code
     */
    public static AABB a(Object[] var0) {
        block19: {
            var4_1 = (AABB)var0[0];
            var3_2 = (Direction)var0[1];
            var1_3 = (Long)var0[2];
            var1_3 = BlockHighlight.C ^ var1_3;
            var5_4 = ZkmStringPool.a("r", (long)-5923585166332484016L, (long)var1_3);
            
            if (var5_4 != false) {
            }
            ** GOTO lbl16
        
            {
                ** switch (ClientHelper20.a[var3_2.ordinal()])
            }
lbl-1000:
            // 1 sources

            {
                case 1: {
                    var4_1 = new AABB(var4_1.minX, var4_1.minY, var4_1.minZ, var4_1.maxX, var4_1.minY, var4_1.maxZ);
lbl16:
                    // 2 sources

                    v1 = var5_4;
                    if (var1_3 >= 0L) {
                        if (v1 != false) break;
                    }
                    ** GOTO lbl25
                }
lbl20:
                // 2 sources

                case 2: {
                    v2 = new AABB(var4_1.minX, var4_1.maxY, var4_1.minZ, var4_1.maxX, var4_1.maxY, var4_1.maxZ);
                    if (var1_3 < 0L) break block19;
                    var4_1 = v2;
                    v1 = var5_4;
lbl25:
                    // 2 sources

                    if (v1 != false) break;
                }
lbl27:
                // 2 sources

                case 3: {
                    v2 = new AABB(var4_1.minX, var4_1.minY, var4_1.minZ, var4_1.maxX, var4_1.maxY, var4_1.minZ);
                    if (var1_3 >= 0L) {
                        var4_1 = v2;
                        if (var5_4 != false) break;
                    }
                    break block19;
                }
lbl33:
                // 2 sources

                case 4: {
                    v2 = new AABB(var4_1.minX, var4_1.minY, var4_1.maxZ, var4_1.maxX, var4_1.maxY, var4_1.maxZ);
                    if (var1_3 > 0L) {
                        var4_1 = v2;
                        if (var5_4 != false) break;
                    }
                    break block19;
                }
lbl39:
                // 2 sources

                case 5: {
                    v2 = new AABB(var4_1.maxX, var4_1.minY, var4_1.minZ, var4_1.maxX, var4_1.maxY, var4_1.maxZ);
                    if (var1_3 > 0L) {
                        var4_1 = v2;
                        if (var5_4 != false) break;
                    }
                    break block19;
                }
lbl45:
                // 2 sources

                case 6: {
                    var4_1 = new AABB(var4_1.minX, var4_1.minY, var4_1.minZ, var4_1.minX, var4_1.maxY, var4_1.maxZ);
                }
            }
lbl47:
            // 7 sources

            v2 = var4_1;
        }
        return v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        HitResult hitResult;
        long l;
        block13: {
            Object object;
            CallSite callSite;
            block12: {
                l = (Long)objectArray[0];
                long l2 = (l = C ^ l) ^ 0xB1C1B1E0363L;
                callSite = ZkmStringPool.a("r", (long)-8156656524313308527L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8337332832606706218L, (long)l);
                if (callSite != false) break block12;
            
                {
                    if (object == false) return false;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = this.B.a(objectArray2);
            }
            if (object == false) return false;
            HitResult hitResult2 = BlockHighlight.l.hitResult;
            
            hitResult = hitResult2;
            if (callSite != false) break block13;
        
            {
                if (!(hitResult instanceof BlockHitResult)) return false;
            }
            hitResult = hitResult2;
        }
        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
        
        if (blockHitResult.getBlockPos() == null) return false;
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
        boolean bl;
        HitResult hitResult;
        CallSite callSite;
        long l;
        block10: {
            l = (Long)objectArray[0];
            long l2 = l ^ 0x1A987201BE95L;
            callSite = ZkmStringPool.a("r", (long)-5925272940402071970L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5936047772148378452L, (long)l) == false) return false;
            HitResult hitResult2 = BlockHighlight.l.hitResult;
            
            hitResult = hitResult2;
            if (callSite == false) break block10;
        
            {
                if (!(hitResult instanceof BlockHitResult)) return false;
            }
            hitResult = hitResult2;
        }
        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
        
        if (blockHitResult.getBlockPos() == null) return false;
    
        {
            bl = this.z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (callSite == false) return bl;
        }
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
        HitResult hitResult;
        CallSite callSite;
        long l;
        block10: {
            l = (Long)objectArray[0];
            long l2 = l ^ 0x159663281E8EL;
            callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)974434545316230327L, (long)l) == false) return false;
            HitResult hitResult2 = BlockHighlight.l.hitResult;
            
            hitResult = hitResult2;
            if (callSite != false) break block10;
        
            {
                if (!(hitResult instanceof BlockHitResult)) return false;
            }
            hitResult = hitResult2;
        }
        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
        
        if (blockHitResult.getBlockPos() == null) return false;
    
        {
            bl = this.z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            if (callSite != false) return bl;
        }
        if (!bl) return false;
        return true;
    }

    static {
        C = 96273972502328L;
        F = new HashMap(13);
        x = new BlockHighlight();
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

