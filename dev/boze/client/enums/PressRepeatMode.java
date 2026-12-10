/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class PressRepeatMode
extends Enum {
    public static final PressRepeatMode Press;
    public static final PressRepeatMode Repeat;
    public static final PressRepeatMode Release;
    private static final /* synthetic */ PressRepeatMode[] a;
    private static final long b;

    public static PressRepeatMode[] values() {
        return (PressRepeatMode[])a.clone();
    }

    public static PressRepeatMode valueOf(String string) {
        return Enum.valueOf(PressRepeatMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PressRepeatMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static PressRepeatMode a(Object[] objectArray) {
        int n;
        long l;
        block7: {
            int n2;
            block8: {
                l = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                l = b ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6476180720436129056L, (long)l);
                
                n = n2;
                if (callSite == null) break block7;
            
                if (n != 1) break block8;
                return Press;
            }
            n = n2;
        }
        
        if (n != 0) return Repeat;
        return Release;
    
    }

    /*
     * Exception decompiling
     */
    public int a(Object[] var1_1) {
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

    private static PressRepeatMode[] a(Object[] objectArray) {
        return new PressRepeatMode[]{Press, Repeat, Release};
    }

    static {
        b = 19592258008734L;
        Press = new PressRepeatMode("Press", 0);
        Repeat = new PressRepeatMode("Repeat", 1);
        Release = new PressRepeatMode("Release", 2);
        a = PressRepeatMode.a(new Object[0]);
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

