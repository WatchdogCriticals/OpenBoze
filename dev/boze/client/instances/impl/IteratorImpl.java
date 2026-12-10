/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package dev.boze.client.instances.impl;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.IteratorImpl2;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.world.level.block.entity.BlockEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IteratorImpl
implements Iterator {
    private final Iterator a;
    private Iterator b;
    private static final long c = 15551281653978L;

    public IteratorImpl() {
        long l;
        long l2 = l = c ^ 0x2E17CD24676BL;
        long l3 = l2 ^ 0x5C4F53D5A939L;
        long l4 = l2 ^ 0x78A6EB2EB209L;
        this.a = new IteratorImpl2(false, l3);
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        this.a(objectArray);
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @Override
    public boolean hasNext() {
        boolean bl;
        long l;
        block12: {
            Iterator iterator;
            CallSite callSite;
            long l2;
            block10: {
                block11: {
                    l2 = c ^ 0x685958E0B9A0L;
                    l = l2 ^ 0x3EE87EEA6CC2L;
                    callSite = ZkmStringPool.a("r", (long)-2891955157306842576L, (long)l2);
                    
                    iterator = this.b;
                    if (callSite == null) break block10;
                
                    if (iterator != null) break block11;
                    return false;
                }
                iterator = this.b;
            }
            
            bl = iterator.hasNext();
            if (callSite == null) return bl;
        
            if (!bl) break block12;
            return true;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.a(objectArray);
        bl = this.b.hasNext();
        return bl;
    }

    public BlockEntity a(Object[] objectArray) {
        return (BlockEntity)this.b.next();
    }

    public Object next() {
        return this.a(new Object[0]);
    }
}

