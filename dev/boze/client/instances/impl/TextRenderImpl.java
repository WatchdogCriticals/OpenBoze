/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.ITextRender;
import dev.boze.api.render.BloomMode;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.TextType;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.AddonComponent1;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.StringState;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class TextRenderImpl
implements ITextRender {
    private ClientAccessor23 a;
    private boolean b = false;
    private static final long c = 125888972586726L;
    private static final Map f = new HashMap(13);

    @Override
    public void start(TextType textType, double d) {
        this.start(textType, d, false);
    }

    @Override
    public void bloomStart(int n, float f, BloomMode bloomMode) {
        long l = c ^ 0x183BCBE8A63BL;
        long l2 = l ^ 0x3E4FE35CF7EL;
        Object[] objectArray = new Object[4];
        objectArray[3] = bloomMode;
        objectArray[2] = l2;
        objectArray[1] = Float.valueOf(f);
        objectArray[0] = n;
        AddonComponent1.a(objectArray);
    }

    @Override
    public void bloomStop() {
        long l = c ^ 0x101F6112BF21L;
        long l2 = l ^ 0x353FA067B81DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        AddonComponent1.b(objectArray);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void start(TextType var1_1, double var2_2, boolean var4_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    public void draw(GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            TextRenderImpl textRenderImpl;
            long l;
            block6: {
                long l2 = c ^ 0x1643B58791BFL;
                l = l2 ^ 0x7AF3BED4F440L;
                CallSite callSite = ZkmStringPool.a("r", (long)7779460258661797472L, (long)l2);
                try {
                    textRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)7622051315728289846L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)7622051315728289846L, (long)l2);
                    }
                }
                if (textRenderImpl.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = guiGraphicsExtractor;
            this.a.o(objectArray);
            textRenderImpl = this;
        }
        textRenderImpl.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double render(String string, double d, double d2, ClientColor clientColor, float f, boolean bl) {
        boolean bl2;
        long l;
        long l2;
        long l3;
        block9: {
            boolean bl3;
            long l4 = l3 = c ^ 0x72585D5AD252L;
            l2 = l4 ^ 0x1F5F50E2A091L;
            l = l4 ^ 0x418E622E97DBL;
            CallSite callSite = ZkmStringPool.a("r", (long)2889998112298061197L, (long)l3);
            try {
                bl3 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3038684354610320347L, (long)l3);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3038684354610320347L, (long)l3);
                }
            }
            if (bl3) break block9;
            throw new RuntimeException("Text rendering session not started");
        }
        try {
            bl2 = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)3038684354610320347L, (long)l3);
        }
        if (!bl2) return 0.0;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)3038684354610320347L, (long)l3);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)f;
        this.a.h(objectArray);
        StringState9 stringState9 = new StringState9(stringState.a(new Object[0]), 1.0f, l, 1.0f);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = bl;
        objectArray2[4] = stringState9;
        objectArray2[3] = d2;
        objectArray2[2] = d;
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return this.a.i(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth(String string, boolean bl) {
        TextRenderImpl textRenderImpl;
        long l;
        block5: {
            block6: {
                long l2 = c ^ 0x14512278A62BL;
                l = l2 ^ 0x7E47D928A52EL;
                CallSite callSite = ZkmStringPool.a("r", (long)6656940313047808500L, (long)l2);
                try {
                    textRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)6796764560359925666L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6796764560359925666L, (long)l2);
                    }
                }
                if (textRenderImpl.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            textRenderImpl = this;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = bl;
        objectArray[1] = string;
        objectArray[0] = l;
        return textRenderImpl.a.e(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight(boolean bl) {
        TextRenderImpl textRenderImpl;
        long l;
        block5: {
            block6: {
                long l2 = c ^ 0x63384DF6F07BL;
                l = l2 ^ 0x72AE66F0C44FL;
                CallSite callSite = ZkmStringPool.a("r", (long)734725111889751972L, (long)l2);
                try {
                    textRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)577166854418199026L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)577166854418199026L, (long)l2);
                    }
                }
                if (textRenderImpl.b) break block6;
                throw new RuntimeException("Text rendering session not started");
            }
            textRenderImpl = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        return textRenderImpl.a.g(objectArray);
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

