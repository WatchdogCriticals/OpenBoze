/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent126
implements MinecraftAccessor {
    private static final long a = 89679145316196L;

    /*
     * Exception decompiling
     */
    public static AABB a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[CATCHBLOCK], 19[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static AABB b(Object[] objectArray) {
        VoxelShape voxelShape;
        AABB aABB;
        BlockPos blockPos;
        block5: {
            VoxelShape voxelShape2;
            block6: {
                blockPos = (BlockPos)objectArray[0];
                long l = (Long)objectArray[1];
                l = a ^ l;
                voxelShape2 = ClientComponent126.l.level.getBlockState(blockPos).getShape((BlockGetter)ClientComponent126.l.level, blockPos);
                aABB = new AABB(blockPos);
                CallSite callSite = ZkmStringPool.a("r", (long)8356022376951793179L, (long)l);
                try {
                    voxelShape = voxelShape2;
                    if (callSite == null) break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8151626529865869095L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)8151626529865869095L, (long)l);
                    }
                }
                if (!voxelShape.isEmpty()) break block6;
                return aABB;
            }
            voxelShape = voxelShape2;
        }
        AABB aABB2 = voxelShape.bounds().move((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ());
        return new AABB(Math.max(aABB2.minX, aABB.minX), Math.max(aABB2.minY, aABB.minY), Math.max(aABB2.minZ, aABB.minZ), Math.min(aABB2.maxX, aABB.maxX), Math.min(aABB2.maxY, aABB.maxY), Math.min(aABB2.maxZ, aABB.maxZ));
    }

    /*
     * Exception decompiling
     */
    public static AABB c(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static AABB d(Object[] objectArray) {
        AABB aABB;
        block2: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            VoxelShape voxelShape = ClientComponent126.l.level.getBlockState(blockPos).getCollisionShape((BlockGetter)ClientComponent126.l.level, blockPos).move((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ());
            AABB aABB2 = new AABB(blockPos);
            CallSite callSite = ZkmStringPool.a("r", (long)-4963634697203249424L, (long)l);
            for (AABB aABB3 : voxelShape.toAabbs()) {
                double d = Math.max(aABB3.minX, aABB2.minX);
                double d2 = Math.max(aABB3.minY, aABB2.minY);
                double d3 = Math.max(aABB3.minZ, aABB2.minZ);
                double d4 = Math.min(aABB3.maxX, aABB2.maxX);
                double d5 = Math.min(aABB3.maxY, aABB2.maxY);
                double d6 = Math.min(aABB3.maxZ, aABB2.maxZ);
                aABB = new AABB(d, d2, d3, d4, d5, d6);
                if (callSite != null) {
                    aABB2 = aABB;
                    continue;
                }
                break block2;
            }
            aABB = aABB2;
        }
        return aABB;
    }

    public static List a(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        long l = (Long)objectArray[1];
        BlockPos blockPos = (BlockPos)objectArray[2];
        l = a ^ l;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        int n = (int)Math.floor(aABB.minX);
        CallSite callSite = ZkmStringPool.a("r", (long)-473499675009627008L, (long)l);
        while ((double)n < Math.ceil(aABB.maxX)) {
            block5: {
                int n2 = (int)Math.floor(aABB.minZ);
                while ((double)n2 < Math.ceil(aABB.maxZ)) {
                    try {
                        arrayList.add(new BlockPos(n, blockPos.getY(), n2));
                        ++n2;
                        if (callSite != null) {
                            continue;
                        }
                        break block5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-307615065540219460L, (long)l);
                    }
                }
                ++n;
            }
            if (callSite != null) continue;
        }
        return arrayList;
    }

    public static List b(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        int n = (int)Math.floor(aABB.minX);
        CallSite callSite = ZkmStringPool.a("r", (long)-6525769926244396926L, (long)l);
        block2: while (true) {
            double d;
            int n2 = (d = (double)n - Math.ceil(aABB.maxX)) == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            block3: while (n2 < 0) {
                int n3 = (int)Math.floor(aABB.minY);
                while ((double)n3 < Math.ceil(aABB.maxY)) {
                    n2 = (int)Math.floor(aABB.minZ);
                    if (callSite == null) continue block3;
                    int n4 = n2;
                    while ((double)n4 < Math.ceil(aABB.maxZ)) {
                        try {
                            arrayList.add(new BlockPos(n, n3, n4));
                            ++n4;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6361011337175895618L, (long)l);
                        }
                    }
                    ++n3;
                }
                ++n;
                if (callSite != null) continue block2;
            }
            break;
        }
        return arrayList;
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

