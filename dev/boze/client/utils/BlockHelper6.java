/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.level.chunk.status.ChunkStatus
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Tunnels;
import dev.boze.client.utils.access.MinecraftAccessor;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockHelper6 {
    private final BlockPos.MutableBlockPos a;
    private ChunkAccess b;
    private static final long c = 71387824629967L;
    private static final Map f = new HashMap(13);

    public BlockHelper6(Tunnels tunnels) {
        Objects.requireNonNull(tunnels);
        this.a = new BlockPos.MutableBlockPos();
        this.b = null;
    }

    /*
     * Exception decompiling
     */
    private IntSet a(Object[] var1_1) {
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
    private boolean a(Object[] var1_1) {
        block78: {
            block82: {
                block80: {
                    block79: {
                        block77: {
                            block81: {
                                block75: {
                                    block76: {
                                        block73: {
                                            block74: {
                                                block71: {
                                                    block72: {
                                                        block69: {
                                                            block70: {
                                                                block67: {
                                                                    block68: {
                                                                        block65: {
                                                                            block66: {
                                                                                var4_2 = (Integer)var1_1[0];
                                                                                var5_3 = (Integer)var1_1[1];
                                                                                var6_4 = (Integer)var1_1[2];
                                                                                var2_5 = (Long)var1_1[3];
                                                                                v0 = var2_5 = BlockHelper6.c ^ var2_5;
                                                                                var7_6 = v0 ^ 66714224335039L;
                                                                                var9_7 = v0 ^ 2882792835911L;
                                                                                var11_8 = ZkmStringPool.a("r", (long)-4378271967129319258L, (long)var2_5);
                                                                                
                                                                                v1 = new Object[4];
                                                                                v1[3] = var9_7;
                                                                                v1[2] = var6_4;
                                                                                v1[1] = var5_3;
                                                                                v1[0] = var4_2;
                                                                                v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-4430271864975763501L, (long)var2_5);
                                                                                if (var11_8 == false) break block65;
                                                                            
                                                                                {
                                                                                    if (v2 != false) break block66;
                                                                                    return false;
                                                                                }
                                                                            }
                                                                            v5 = new Object[4];
                                                                            v5[3] = var6_4;
                                                                            v5[2] = var7_6;
                                                                            v5[1] = var5_3;
                                                                            v5[0] = var4_2 + 1;
                                                                            v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-4509520677234470093L, (long)var2_5);
                                                                        }
                                                                        var12_9 = v2;
                                                                        
                                                                        v6 = var12_9;
                                                                        v7 /* !! */  = var11_8;
                                                                        if (var2_5 >= 0L) {
                                                                            if (v7 /* !! */  == false) break block67;
                                                                        }
                                                                        ** GOTO lbl51
                                                                    
                                                                        {
                                                                            v7 /* !! */  = (CallSite)true;
lbl51:
                                                                            // 2 sources

                                                                            if (v6 != v7 /* !! */ ) break block68;
                                                                            return false;
                                                                        }
                                                                    }
                                                                    v10 = new Object[4];
                                                                    v10[3] = var6_4;
                                                                    v10[2] = var7_6;
                                                                    v10[1] = var5_3;
                                                                    v10[0] = var4_2 - 1;
                                                                    v6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-4509520677234470093L, (long)var2_5);
                                                                }
                                                                var13_10 = v6;
                                                                
                                                                v11 = var13_10;
                                                                v12 /* !! */  = var11_8;
                                                                if (var2_5 >= 0L) {
                                                                    if (v12 /* !! */  == false) break block69;
                                                                }
                                                                ** GOTO lbl76
                                                            
                                                                {
                                                                    v12 /* !! */  = (CallSite)true;
lbl76:
                                                                    // 2 sources

                                                                    if (v11 != v12 /* !! */ ) break block70;
                                                                    return false;
                                                                }
                                                            }
                                                            v15 = new Object[4];
                                                            v15[3] = var6_4 + 1;
                                                            v15[2] = var7_6;
                                                            v15[1] = var5_3;
                                                            v15[0] = var4_2;
                                                            v11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-4509520677234470093L, (long)var2_5);
                                                        }
                                                        var14_11 = v11;
                                                        
                                                        v16 = var14_11;
                                                        v17 /* !! */  = var11_8;
                                                        if (var2_5 > 0L) {
                                                            if (v17 /* !! */  == false) break block71;
                                                        }
                                                        ** GOTO lbl101
                                                    
                                                        {
                                                            v17 /* !! */  = (CallSite)true;
lbl101:
                                                            // 2 sources

                                                            if (v16 != v17 /* !! */ ) break block72;
                                                            return false;
                                                        }
                                                    }
                                                    v20 = new Object[4];
                                                    v20[3] = var6_4 - 1;
                                                    v20[2] = var7_6;
                                                    v20[1] = var5_3;
                                                    v20[0] = var4_2;
                                                    v16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-4509520677234470093L, (long)var2_5);
                                                }
                                                var15_12 = v16;
                                                
                                                v21 /* !! */  = var15_12;
                                                v22 = var11_8;
                                                if (var2_5 > 0L) {
                                                    if (v22 == false) break block73;
                                                }
                                                ** GOTO lbl132
                                            
                                                {
                                                    if (v21 /* !! */  != true) break block74;
                                                    return false;
                                                }
                                            }
                                            v21 /* !! */  = var12_9;
                                        }
                                        
                                        v22 = var11_8;
lbl132:
                                        // 2 sources

                                        if (v22 == false) break block75;
                                    
                                        {
                                            if (v21 /* !! */  != false) break block76;
                                            v21 /* !! */  = var13_10;
                                        }
                                        if (var11_8 == false || var2_5 <= 0L) break block75;
                                        if (v21 /* !! */  != false) break block76;
                                        v21 /* !! */  = var14_11;
                                        v33 = 2;
                                        v34 = var11_8;
                                        if (var2_5 <= 0L) ** GOTO lbl174
                                        if (v34 == false) break block81;
                                        if (v21 /* !! */  == v33 && var15_12 == 2) break block82;
                                    }
                                    v21 /* !! */  = var12_9;
                                }
                                v33 = 2;
                            }
                            
                            v34 = var11_8;
lbl174:
                            // 2 sources

                            if (v34 == false) break block77;
                        
                            {
                                if (v21 /* !! */  != v33) break block78;
                                v21 /* !! */  = var13_10;
                                v38 = var11_8;
                                if (var2_5 <= 0L) ** GOTO lbl196
                                if (v38 == false) break block79;
                            }
                            v33 = 2;
                        }
                        if (v21 /* !! */  != v33) break block78;
                        v21 /* !! */  = var14_11;
                    }
                    
                    v38 = var11_8;
lbl196:
                    // 2 sources

                    if (var2_5 > 0L) {
                        if (v38 == false) break block80;
                        if (v21 /* !! */  != false) break block78;
                    }
                    ** GOTO lbl207
                
                    v21 /* !! */  = var15_12;
                }
                
                v38 = var11_8;
lbl207:
                // 2 sources

                if (v38 == false) return (boolean)v21 /* !! */ ;
                if (v21 /* !! */  != false) break block78;
            
            }
            v21 /* !! */  = (CallSite)true;
            return (boolean)v21 /* !! */ ;
        }
        v21 /* !! */  = (CallSite)false;
        return (boolean)v21 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block19: {
            block17: {
                block18: {
                    var2_2 = (Integer)var1_1[0];
                    var6_3 = (Integer)var1_1[1];
                    var3_4 = (Long)var1_1[2];
                    var5_5 = (Integer)var1_1[3];
                    v0 = var3_4 = BlockHelper6.c ^ var3_4;
                    var7_6 = v0 ^ 139498048387895L;
                    var9_7 = v0 ^ 105646747962343L;
                    var11_8 = ZkmStringPool.a("r", (long)-1015282180309013068L, (long)var3_4);
                    
                    v1 = new Object[4];
                    v1[3] = var7_6;
                    v1[2] = var5_5;
                    v1[1] = var6_3;
                    v1[0] = var2_2;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-939845538768001117L, (long)var3_4);
                    if (var11_8 != false) break block17;
                
                    {
                        if (v2 /* !! */  == false) break block18;
                        return 0;
                    }
                }
                v5 = new Object[4];
                v5[3] = var5_5;
                v5[2] = var6_3;
                v5[1] = var2_2;
                v5[0] = var9_7;
                v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-1020171179548881095L, (long)var3_4);
            }
            
            if (var11_8 != false) return (int)v2 /* !! */ ;
        
            {
                if (v2 /* !! */  != false) break block19;
                v10 = new Object[4];
                v10[3] = var5_5;
                v10[2] = var6_3 + 1;
                v10[1] = var2_2;
                v10[0] = var9_7;
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-1020171179548881095L, (long)var3_4) != false) goto lbl60
            }
lbl59:
            // 1 sources

            return 2;
        }
        v2 /* !! */  = (CallSite)true;
        return (int)v2 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] var1_1) {
        block14: {
            block15: {
                block12: {
                    block13: {
                        var6_2 = (Integer)var1_1[0];
                        var2_3 = (Integer)var1_1[1];
                        var4_4 = (Long)var1_1[2];
                        var3_5 = (Integer)var1_1[3];
                        var7_6 = (var4_4 = BlockHelper6.c ^ var4_4) ^ 17991031448951L;
                        v0 = new Object[4];
                        v0[3] = var7_6;
                        v0[2] = var3_5;
                        v0[1] = var2_3;
                        v0[0] = var6_2;
                        var10_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)-8985794849637161469L, (long)var4_4);
                        var9_8 = ZkmStringPool.a("r", (long)-9211410566354990159L, (long)var4_4);
                        
                        v1 = var10_7.isAir();
                        if (var9_8 == false) break block12;
                    
                        if (!v1) break block13;
                        return false;
                    }
                    v1 = var10_7.getFluidState().isEmpty();
                }
                
                v4 = var9_8;
                if (var4_4 <= 0L) ** GOTO lbl47
                if (v4 == false) break block14;
            
                if (v1) break block15;
                return false;
            }
            v1 = var10_7.getCollisionShape((BlockGetter)MinecraftAccessor.l.level, (BlockPos)this.a.set(var6_2, var2_3, var3_5)).isEmpty();
        }
        
        v4 = var9_8;
lbl47:
        // 2 sources

        if (v4 == false) return v1;
        if (v1 != false) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        int n;
        int n2;
        int n3;
        block12: {
            CallSite callSite2;
            long l;
            block10: {
                block11: {
                    l = (Long)objectArray[0];
                    n3 = (Integer)objectArray[1];
                    n2 = (Integer)objectArray[2];
                    n = (Integer)objectArray[3];
                    long l2 = (l = c ^ l) ^ 0x72D7215A7538L;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l2;
                    objectArray2[2] = n;
                    objectArray2[1] = n2;
                    objectArray2[0] = n3;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1370054961760843340L, (long)l);
                    callSite2 = ZkmStringPool.a("r", (long)1181381740798811134L, (long)l);
                    
                    bl = callSite.isAir();
                    if (callSite2 == false) break block10;
                
                    if (!bl) break block11;
                    return true;
                }
                bl = callSite.getFluidState().isEmpty();
            }
            
            if (callSite2 == false) return bl;
        
            if (bl) break block12;
            return false;
        }
        bl = callSite.getCollisionShape((BlockGetter)MinecraftAccessor.l.level, (BlockPos)this.a.set(n3, n2, n)).isEmpty();
        return bl;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean d(Object[] var1_1) {
        block19: {
            block17: {
                block18: {
                    block15: {
                        block16: {
                            var6_2 = (Integer)var1_1[0];
                            var4_3 = (Integer)var1_1[1];
                            var5_4 = (Integer)var1_1[2];
                            var2_5 = (Long)var1_1[3];
                            v0 = var2_5 = BlockHelper6.c ^ var2_5;
                            var7_6 = v0 ^ 66709948106832L;
                            var9_7 = v0 ^ 103525397895199L;
                            var11_8 = ZkmStringPool.a("r", (long)-6866579146025293010L, (long)var2_5);
                            
                            v1 = new Object[4];
                            v1[3] = var5_4;
                            v1[2] = var7_6;
                            v1[1] = var4_3 - 1;
                            v1[0] = var6_2;
                            v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-6663045617358049422L, (long)var2_5);
                            if (var11_8 == false) break block15;
                        
                            if (v2 != false) break block16;
                            return false;
                        }
                        v5 = new Object[4];
                        v5[3] = var5_4;
                        v5[2] = var4_3;
                        v5[1] = var6_2;
                        v5[0] = var9_7;
                        v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-6760006920664867647L, (long)var2_5);
                    }
                    
                    v6 = var11_8;
                    if (var2_5 < 0L) ** GOTO lbl60
                    if (v6 == false) break block17;
                
                    if (v2 != false) break block18;
                    return false;
                }
                v9 = new Object[4];
                v9[3] = var5_4;
                v9[2] = var4_3 + 2;
                v9[1] = var6_2;
                v9[0] = var9_7;
                v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-6760006920664867647L, (long)var2_5);
            }
            
            v6 = var11_8;
lbl60:
            // 2 sources

            if (v6 == false) return (boolean)v2;
        
            if (v2 == false) break block19;
            return false;
        }
        v12 = new Object[4];
        v12[3] = var5_4;
        v12[2] = var4_3 + 1;
        v12[1] = var6_2;
        v12[0] = var9_7;
        v2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-6760006920664867647L, (long)var2_5);
        return (boolean)v2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockState a(Object[] var1_1) {
        block35: {
            block36: {
                block34: {
                    block33: {
                        block37: {
                            block32: {
                                var3_2 = (Integer)var1_1[0];
                                var2_3 = (Integer)var1_1[1];
                                var6_4 = (Integer)var1_1[2];
                                var4_5 = (Long)var1_1[3];
                                var4_5 = BlockHelper6.c ^ var4_5;
                                var7_6 = ZkmStringPool.a("r", (long)-3515080405883710613L, (long)var4_5);
                                
                                v0 = MinecraftAccessor.l.level.isOutsideBuildHeight(var2_3);
                            
                                {
                                    if (!v0) break block32;
                                    return Blocks.VOID_AIR.defaultBlockState();
                                }
                            }
                            var8_7 = var3_2 >> 4;
                            var9_8 = var6_4 >> 4;
                            var11_9 = this.b;
                            
                            v3 = var11_9;
                        
                            {
                                if (v3 == null) ** GOTO lbl49
                                v9 = var11_9;
                            }
                            if (var4_5 <= 0L) break block37;
                            if (v9.getPos().x != var8_7) ** GOTO lbl49
                            if (var11_9.getPos().z != var9_8) ** GOTO lbl49
                            var10_10 = var11_9;
                            
                            if (var4_5 > 0L) {
                                // empty if block
                            }
                            break block33;
lbl49:
                            // 3 sources

                            v9 = MinecraftAccessor.l.level.getChunk(var8_7, var9_8, ChunkStatus.FULL, false);
                        
                        }
                        var10_10 = v9;
                    }
                    
                    v11 = var10_10;
                
                    {
                        if (v11 != null) break block34;
                        return Blocks.VOID_AIR.defaultBlockState();
                    }
                }
                var12_11 = var10_10.getSections()[var10_10.getSectionIndex(var2_3)];
                
                v14 = var12_11;
                v15 /* !! */  = var7_6;
                if (var4_5 <= 0L) return v14.getBlockState((int)v15 /* !! */ , var2_3 & 0, var6_4 & 0);
                if (v15 /* !! */  != false) break block35;
            
                {
                    if (v14 != null) break block36;
                    return Blocks.VOID_AIR.defaultBlockState();
                }
            }
            this.b = var10_10;
            v14 = var12_11;
        }
        v15 /* !! */  = (CallSite)(var3_2 & 0);
        return v14.getBlockState((int)v15 /* !! */ , var2_3 & 0, var6_4 & 0);
    }
}

