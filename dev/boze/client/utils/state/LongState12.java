/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class LongState12 {
    private static final long a = 17334915917997L;
    private static final Map d = new HashMap(13);

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block15: {
            var3_1 = (String)var0[0];
            var1_2 = (Long)var0[1];
            var1_2 = LongState12.a ^ var1_2;
            var4_3 = ZkmStringPool.a("r", (long)-5883947226488559601L, (long)var1_2);
            var5_4 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
            v0 = var5_4.contains("win");
            if (var4_3 != false) ** GOTO lbl31
            {
                catch (Exception v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-5917278880830255352L, (long)var1_2);
                }
            }
            if (v0) {
                break block15;
            }
            ** GOTO lbl25
        }
        new ProcessBuilder(new String[]{"rundll32", "url.dll,FileProtocolHandler", var3_1}).start();
        return;
        catch (Exception v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)-5917278880830255352L, (long)var1_2);
lbl25:
                // 1 sources

                v0 = var5_4.contains("mac");
                ** GOTO lbl31
            }
            catch (Exception v3) {
                try {
                    throw ZkmStringPool.a("r", (Object)v3, (long)-5917278880830255352L, (long)var1_2);
lbl31:
                    // 3 sources

                    if (!v0) ** GOTO lbl39
                    {
                        catch (Exception v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-5917278880830255352L, (long)var1_2);
                        }
                    }
                    try {
                        new ProcessBuilder(new String[]{"open", var3_1}).start();
                        if (var4_3 == false) return;
lbl39:
                        // 2 sources

                        new ProcessBuilder(new String[]{"xdg-open", var3_1}).start();
                        return;
                    }
                    catch (Exception v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-5917278880830255352L, (long)var1_2);
                    }
                }
                catch (Exception var5_5) {
                    // empty catch block
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static void b(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

