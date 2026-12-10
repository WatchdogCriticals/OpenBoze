/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent126;
import dev.boze.client.utils.VectorHelper8;
import dev.boze.client.utils.access.ClientAccessor25;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent96
implements ClientAccessor25 {
    public static final ClientComponent96 a;
    private double b = 4.5;
    private static final long c;

    private ClientComponent96() {
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.b = d;
    }

    @Override
    public BlockHitResult b(Object[] objectArray) {
        ArrayList arrayList = (ArrayList)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = this.a(new Object[0]);
        BlockHitResult blockHitResult = null;
        double d = Double.MAX_VALUE;
        Iterator iterator = arrayList.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-7196235142094287131L, (long)l);
        while (iterator.hasNext()) {
            BlockHitResult blockHitResult2 = (BlockHitResult)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = aABB;
            objectArray2[0] = blockHitResult2.getLocation();
            double d2 = VectorHelper8.a(objectArray2);
            
            if (!(d2 < d)) continue;
        
            blockHitResult = blockHitResult2;
            d = d2;
        }
        return blockHitResult;
    }

    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l;
        long l3 = l2 ^ 0xB180A98CF8FL;
        long l4 = l2 ^ 0xBE5EA8699D4L;
        long l5 = l2 ^ 0x10DEE7ADF09EL;
        AABB aABB = this.a(new Object[0]);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l5;
        objectArray3[1] = ClientComponent126.c(objectArray2);
        objectArray3[0] = aABB;
        Vec3 vec3 = VectorHelper8.b(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = aABB;
        objectArray4[0] = vec3;
        double d = VectorHelper8.a(objectArray4);
        if (d <= this.b) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l4;
            objectArray5[0] = blockPos;
            AABB aABB2 = ClientComponent126.d(objectArray5);
            return new BlockHitResult(vec3, direction, blockPos, aABB2.intersects(aABB));
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        double d;
        block28: {
            CallSite callSite;
            long l;
            block32: {
                AABB aABB;
                AABB aABB2;
                block31: {
                    block30: {
                        block29: {
                            block27: {
                                aABB2 = (AABB)objectArray[0];
                                aABB = (AABB)objectArray[1];
                                l = (Long)objectArray[2];
                                l = c ^ l;
                                callSite = ZkmStringPool.a("r", (long)4582074071677807954L, (long)l);
                                
                                double d2 = aABB.maxX - 1.0E-6 - aABB2.minX;
                                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                if (callSite == false) break block27;
                            
                                {
                                    if (d <= 0) break block28;
                                }
                                double d3 = aABB.minX + 1.0E-6 - aABB2.maxX;
                                d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                            }
                            
                            if (callSite == false) break block29;
                        
                            {
                                if (d >= 0) break block28;
                            }
                            double d4 = aABB.maxY - 1.0E-6 - aABB2.minY;
                            d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        }
                        
                        if (callSite == false) break block30;
                    
                        {
                            if (d <= 0) break block28;
                        }
                        double d5 = aABB.minY + 1.0E-6 - aABB2.maxY;
                        d = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    }
                    
                    if (callSite == false) break block31;
                
                    {
                        if (d >= 0) break block28;
                    }
                    double d6 = aABB.maxZ - 1.0E-6 - aABB2.minZ;
                    d = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                }
                
                if (callSite == false) break block32;
            
                {
                    if (d <= 0) break block28;
                }
                double d7 = aABB.minZ + 1.0E-6 - aABB2.maxZ;
                d = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
            }
            
            if (callSite == false) return (boolean)d;
            if (d >= 0) break block28;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    private AABB a(Object[] objectArray) {
        return new AABB(ClientComponent96.l.player.getX(), ClientComponent96.l.player.getY() + 0.4, ClientComponent96.l.player.getZ(), ClientComponent96.l.player.getX(), ClientComponent96.l.player.getY() + 1.62, ClientComponent96.l.player.getZ()).inflate(2.0E-4);
    }

    static {
        c = 109517959800884L;
        a = new ClientComponent96();
    }
}

