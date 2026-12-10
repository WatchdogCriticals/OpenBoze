/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FocusedDistractedMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent7;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.utils.TaskHelper;
import dev.boze.client.utils.data.ClientData2;
import dev.boze.client.utils.state.LongState2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class DoubleState {
    private final ModeOption a;
    private final Value0Setting b;
    private final ToggleOption c;
    private double d;
    private int e;
    private FocusedDistractedMode f;
    private int g;
    private int h;
    private static final double[][] i;
    private double j;
    private double k;
    private final ClientData2[] l;
    private static final long m;
    private static final Map p;

    public DoubleState(ModeOption modeOption, Value0Setting value0Setting, ToggleOption toggleOption, ValueSetting9 valueSetting9, long l) {
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x776BC421DAD8L;
        long l4 = l2 ^ 0x5D1A81542EC2L;
        this.e = 0;
        this.f = FocusedDistractedMode.FOCUSED;
        this.g = 0;
        this.h = 0;
        this.j = Math.random() * 1000.0;
        this.k = 0.0;
        this.a = modeOption;
        this.b = value0Setting;
        this.c = toggleOption;
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        double d = Math.min(value0Setting.a(objectArray), value0Setting.b(objectArray2));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        double d2 = Math.max(value0Setting.a(objectArray3), value0Setting.b(objectArray4));
        this.d = d + (d2 - d) * Math.random();
        this.l = new ClientData2[]{new LongState2(), new ClientComponent7(valueSetting9), new TaskHelper()};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        int n;
        block9: {
            int n2;
            int n3;
            int n4;
            CallSite callSite;
            long l;
            block7: {
                block8: {
                    l = (Long)objectArray[0];
                    long l2 = l = m ^ l;
                    long l3 = l2 ^ 0x39B36C973ABDL;
                    long l4 = l2 ^ 0x1DB8BE13DE11L;
                    callSite = ZkmStringPool.a("r", (long)-1880165197095525878L, (long)l);
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l4;
                        objectArray3[0] = this.a(objectArray2);
                        n4 = this.l[((VanillaDynamicMode)this.a.a()).ordinal()].a(objectArray3);
                        n3 = 0;
                        n2 = this.c.a().booleanValue();
                        if (callSite != null) break block7;
                        if (n2 == 0) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-1773605606867773712L, (long)l);
                    }
                    n2 = 1;
                    break block7;
                }
                n2 = 2;
            }
            try {
                n = Mth.clamp((int)n4, (int)n3, (int)n2);
                if (callSite == null) break block9;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-1773605606867773712L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-1773605606867773712L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-1846005070840654635L, (long)l) == false ? 1 : 0) != 0, (long)-1764929029390801664L, (long)l);
            }
        }
        return n;
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = m ^ l) ^ 0x55D468A464DAL;
        CallSite callSite = ZkmStringPool.a("r", (long)-4931683682229224339L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = this.a(objectArray2);
        this.l[((VanillaDynamicMode)this.a.a()).ordinal()].a(objectArray3);
        CallSite callSite2 = callSite;
        try {
            if (ZkmStringPool.a("r", (long)-5099931062473563471L, (long)l) != false) {
                ZkmStringPool.a("r", (Object)new String[3], (long)-5173515098877325527L, (long)l);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5114524022105569129L, (long)l);
        }
    }

    private double a(Object[] objectArray) {
        double d;
        block2: {
            double d2;
            block3: {
                long l = (Long)objectArray[0];
                long l2 = l = m ^ l;
                long l3 = l2 ^ 0x420360FF135L;
                long l4 = l2 ^ 0x5665BFACA7CBL;
                long l5 = l2 ^ 0x101A027497A6L;
                long l6 = l2 ^ 0x7C14FAD953D1L;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                double d3 = this.b.a(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)897753105131785111L, (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                double d4 = this.b.b(objectArray3);
                VanillaDynamicMode vanillaDynamicMode = (VanillaDynamicMode)this.a.a();
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l5;
                objectArray4[2] = d4;
                objectArray4[1] = d3;
                objectArray4[0] = vanillaDynamicMode;
                d2 = this.b(objectArray4);
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = d4;
                objectArray5[2] = d3;
                objectArray5[1] = l3;
                objectArray5[0] = d2;
                d2 = this.j(objectArray5);
                try {
                    d = d2;
                    if (callSite != null) break block2;
                    if (!(d > d4)) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1080821163907792749L, (long)l);
                }
                double d5 = d4;
                double d6 = d2;
                throw new RuntimeException("CPS exceeded max: " + d6 + " > " + d5 + " report this to devs!");
            }
            d = d2;
        }
        return d;
    }

    /*
     * Exception decompiling
     */
    private double b(Object[] var1_1) {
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        int n;
        int n2;
        double d;
        long l;
        long l2;
        block14: {
            block13: {
                DoubleState doubleState;
                block12: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = m ^ l2) ^ 0x4FB42EF95DDCL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4469198218630494696L, (long)l2);
                    try {
                        doubleState = this;
                        if (callSite != null) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4363817304699931934L, (long)l2);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-4363817304699931934L, (long)l2);
                        }
                    }
                    {
                        if (doubleState.h <= 0) break block13;
                    }
                    doubleState = this;
                }
                --doubleState.h;
                return;
            }
            d = 0.02;
            try {
                if (this.g <= 50) break block14;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4363817304699931934L, (long)l2);
            }
            d += 0.01;
        }
        try {
            n2 = this.g;
            n = 100;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4363817304699931934L, (long)l2);
        }
        if (n2 > n) {
            d += 0.02;
        }
        try {
            if (!(Math.random() < d)) return;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            this.c(objectArray2);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4363817304699931934L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        int n = this.f.ordinal();
        double d = Math.random();
        CallSite callSite = ZkmStringPool.a("r", (long)5694375010163296484L, (long)l);
        double d2 = 0.0;
        int n2 = 0;
        do {
            block8: {
                if (n2 >= i[n].length) return;
                d2 += i[n][n2];
                try {
                    if (callSite != null) continue;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5588077945550142494L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5588077945550142494L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5588077945550142494L, (long)l);
                        }
                    }
                }
                {
                    if (!(d <= d2)) break block8;
                }
                this.f = FocusedDistractedMode.values()[n2];
                this.g = 0;
                this.h = 5 + (int)(Math.random() * 10.0);
                return;
            }
            ++n2;
        } while (callSite == null);
    }

    /*
     * Exception decompiling
     */
    private double c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    private double d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x7D0D5A993B0CL;
        long l4 = l2 ^ 0x6DD28D82CC27L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l4;
        objectArray2[1] = (double)this.e * 0.05;
        objectArray2[0] = d4 * 0.03;
        double d5 = d + this.k(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d3;
        objectArray3[2] = d2;
        objectArray3[1] = l3;
        objectArray3[0] = d5;
        return this.j(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double e(Object[] objectArray) {
        DoubleState doubleState;
        double d;
        long l;
        double d2;
        double d3;
        block9: {
            long l2;
            double d4;
            block10: {
                double d5;
                double d6;
                double d7 = (Double)objectArray[0];
                d3 = (Double)objectArray[1];
                long l3 = (Long)objectArray[2];
                d2 = (Double)objectArray[3];
                d4 = (Double)objectArray[4];
                double d8 = (Double)objectArray[5];
                long l4 = l3 = m ^ l3;
                l = l4 ^ 0x52C63D076340L;
                l2 = l4 ^ 0x4219EA1C946BL;
                d = d7;
                CallSite callSite = ZkmStringPool.a("r", (long)-7061605357999957534L, (long)l3);
                try {
                    doubleState = this;
                    if (callSite != null) break block9;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7166757556063687400L, (long)l3);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7166757556063687400L, (long)l3);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-7166757556063687400L, (long)l3);
                        }
                    }
                }
                {
                    if (doubleState.f != FocusedDistractedMode.ERRATIC) break block10;
                    d6 = Math.random();
                    d5 = 0.25;
                }
                if (d6 < d5) {
                    d *= 1.2 + Math.random() * 0.15;
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = (double)this.e * 0.08;
            objectArray2[0] = d4 * 0.04;
            d += this.k(objectArray2);
            doubleState = this;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d2;
        objectArray3[2] = d3;
        objectArray3[1] = l;
        objectArray3[0] = d;
        return doubleState.j(objectArray3);
    }

    /*
     * Unable to fully structure code
     */
    private double f(Object[] var1_1) {
        block5: {
            var2_2 = (Long)var1_1[0];
            var2_2 = DoubleState.m ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)5700446647121807614L, (long)var2_2);
            try {
                v0 = this.k;
                if (var4_3 == null) {
                    if (v0 == 0.0) break block5;
                }
                ** GOTO lbl19
            }
            catch (RuntimeException v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)5590834847008685060L, (long)var2_2);
            }
            var5_4 = this.k;
            this.k = 0.0;
            return var5_4;
        }
        block2: while (true) {
            v0 = Math.random();
lbl19:
            // 2 sources

            var5_5 = v0;
            var7_6 = Math.random();
            v2 = var5_5;
            do {
                if (v2 <= 4.9E-324) continue block2;
                var9_7 = Math.sqrt(-2.0 * Math.log(var5_5)) * Math.cos(6.283185307179586 * var7_6);
                this.k = var11_8 = Math.sqrt(-2.0 * Math.log(var5_5)) * Math.sin(6.283185307179586 * var7_6);
                v2 = var9_7;
            } while (var4_3 != null);
            break;
        }
        return v2;
    }

    private double g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        int n = (int)Math.floor(d);
        double d2 = d - (double)n;
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        double d4 = Math.sin((double)n * 0.5 + this.j) * 2.0 - 1.0;
        double d5 = Math.sin((double)(n + 1) * 0.5 + this.j) * 2.0 - 1.0;
        return d4 + d3 * (d5 - d4);
    }

    private double h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = m ^ l) ^ 0x56F381C6B195L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        double d2 = this.f(objectArray2) * 0.3;
        double d3 = (Math.random() - 0.5) * 0.7;
        return (d2 + d3) * d;
    }

    private double i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x24BC7F2FD261L;
        long l4 = l2 ^ 0xDDB7147D1A8L;
        double d3 = d2 - d;
        double d4 = (d + d2) / 2.0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = d3 * 0.3;
        double d5 = this.h(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = d2;
        objectArray3[2] = d;
        objectArray3[1] = l4;
        objectArray3[0] = d4 + d5;
        return this.j(objectArray3);
    }

    private double j(Object[] objectArray) {
        double d;
        CallSite callSite;
        double d2;
        long l;
        double d3;
        long l2;
        double d4;
        block9: {
            block10: {
                double d5;
                double d6;
                block11: {
                    d4 = (Double)objectArray[0];
                    l2 = (Long)objectArray[1];
                    d6 = (Double)objectArray[2];
                    d3 = (Double)objectArray[3];
                    l = (l2 = m ^ l2) ^ 0xDDB7147D1A8L;
                    d2 = d3 - d6;
                    callSite = ZkmStringPool.a("r", (long)3341796429542287746L, (long)l2);
                    try {
                        d = d4 == d6 ? 0 : (d4 < d6 ? -1 : 1);
                        if (callSite != null) break block9;
                        if (d >= 0) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3236643973713468792L, (long)l2);
                    }
                    d5 = d6 - d4;
                    try {
                        if (!(d5 > d2)) break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3236643973713468792L, (long)l2);
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = 0.5;
                    objectArray2[1] = 0.1;
                    objectArray2[0] = l;
                    d5 = d2 * this.i(objectArray2);
                }
                return d6 + d5;
            }
            try {
                d = d4 == d3 ? 0 : (d4 > d3 ? 1 : -1);
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)3236643973713468792L, (long)l2);
            }
        }
        if (d > 0) {
            double d7;
            double d8;
            block12: {
                double d9;
                block13: {
                    d9 = d4 - d3;
                    try {
                        d8 = d9;
                        d7 = d2;
                        if (callSite != null) break block12;
                        if (!(d8 > d7)) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3236643973713468792L, (long)l2);
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = 0.5;
                    objectArray3[1] = 0.1;
                    objectArray3[0] = l;
                    d9 = d2 * this.i(objectArray3);
                }
                d8 = d3;
                d7 = d9;
            }
            return d8 - d7;
        }
        return d4;
    }

    private double k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = m ^ l) ^ 0x6F4B58B54577L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d2 + this.j;
        double d3 = this.g(objectArray2) * 0.4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        double d4 = this.f(objectArray3) * 0.3;
        double d5 = (Math.random() - 0.5) * 0.3;
        return (d3 + d4 + d5) * d;
    }

    static {
        m = 4075385312032L;
        p = new HashMap(13);
        i = new double[][]{{0.65, 0.08, 0.08, 0.1, 0.09}, {0.12, 0.6, 0.08, 0.12, 0.08}, {0.1, 0.08, 0.6, 0.12, 0.1}, {0.15, 0.1, 0.08, 0.6, 0.07}, {0.08, 0.08, 0.08, 0.08, 0.68}};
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

