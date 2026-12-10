/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import net.minecraft.world.phys.Vec3;

public class VectorHelper2 {
    public static final Vec3[] a;
    public static final Vec3[] b;
    public static final Vec3[] c;
    private static final long d;

    /*
     * Exception decompiling
     */
    public static Vec3[] a(Object[] var0) {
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

    static {
        d = 113339097397326L;
        a = new Vec3[]{new Vec3(0.0, -0.45, -0.45), new Vec3(0.0, -0.45, 0.45), new Vec3(0.0, 0.45, -0.45), new Vec3(0.0, 0.45, 0.45)};
        b = new Vec3[]{new Vec3(-0.45, 0.0, -0.45), new Vec3(-0.45, 0.0, 0.45), new Vec3(0.45, 0.0, -0.45), new Vec3(0.45, 0.0, 0.45)};
        c = new Vec3[]{new Vec3(-0.45, -0.45, 0.0), new Vec3(-0.45, 0.45, 0.0), new Vec3(0.45, -0.45, 0.0), new Vec3(0.45, 0.45, 0.0)};
    }
}

