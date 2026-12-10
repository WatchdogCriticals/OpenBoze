/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.hud.Custom;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class Direction
extends Custom {
    public static final Direction Q;
    private final ToggleOption R;
    private final double S = 0.5;
    private static final long T;
    private static final Map ab;

    public Direction() {
        long l = T ^ 0x71A2651D523DL;
        long l2 = l ^ 0x6B8EE410F799L;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "Direction", "Shows which direction you're currently facing", (char)n);
        this.R = new ToggleOption("InterCardinal", false, "Show intercardinal direction");
        this.S = 0.5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        CallSite callSite;
        Direction direction;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                l = l3 ^ 0x7067ECD7FB29L;
                long l4 = l3 ^ 0x4266498F11FL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-5946967145411037315L, (long)l2);
                
                direction = this;
                if (callSite2 == null) break block5;
            
                {
                    if (!direction.R.a().booleanValue()) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5883009847798752214L, (long)l2);
                return callSite;
            }
            direction = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        callSite = ZkmStringPool.a("\u00fd", (Object)direction, (Object)objectArray3, (long)-5774252194936324599L, (long)l2);
        return callSite;
    }

    @Override
    public String e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x2B7F91C33852L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return "[" + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7892483336722560841L, (long)l)) + "]";
    }

    /*
     * Exception decompiling
     */
    private String f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [75[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String g(Object[] var1_1) {
        block42: {
            block43: {
                block39: {
                    block40: {
                        block41: {
                            block36: {
                                block37: {
                                    block38: {
                                        var2_2 = (Long)var1_1[0];
                                        var2_2 = Direction.T ^ var2_2;
                                        var5_3 = Direction.l.player.getYRot() * 0.017453292f;
                                        var4_4 = ZkmStringPool.a("r", (long)-3383822077688984817L, (long)var2_2);
                                        var6_5 = -Math.sin(var5_3);
                                        var8_6 = Math.cos(var5_3);
                                        
                                        cfr_temp_0 = var6_5 - -0.5;
                                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        if (var4_4 == null) break block36;
                                    
                                        {
                                            if (v0 > 0) break block37;
                                            cfr_temp_1 = var8_6 - 0.5;
                                            v5 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                            if (var2_2 < 0L) break block38;
                                        }
                                        if (v5 > 0) {
                                            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                                        }
                                        cfr_temp_2 = var8_6 - -0.5;
                                        v5 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    }
                                    
                                    if (var2_2 < 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                                    if (v5 >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                                    return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                                
                                }
                                cfr_temp_3 = var6_5 - 0.5;
                                v0 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                            }
                            
                            v7 = var4_4;
                            if (var2_2 > 0L) {
                                if (v7 == null) break block39;
                            }
                            ** GOTO lbl82
                        
                            {
                                if (v0 < 0) break block40;
                                cfr_temp_4 = var8_6 - 0.5;
                                v12 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                if (var2_2 <= 0L || var4_4 == null) break block41;
                            }
                            if (v12 > 0) {
                                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                            }
                            cfr_temp_5 = var8_6 - -0.5;
                            v12 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                        }
                        
                        if (var2_2 <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                        if (v12 >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                    
                    }
                    cfr_temp_6 = var8_6 - 0.5;
                    v0 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                }
                
                if (var2_2 <= 0L) break block42;
                v7 = var4_4;
lbl82:
                // 2 sources

                if (v7 == null) break block42;
            
                {
                    if (v0 <= 0) break block43;
                    return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
                }
            }
            cfr_temp_7 = var8_6 - -0.5;
            v0 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
        }
        
        if (var2_2 <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
        if (v0 >= 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kx.g>";
    
    }

    /*
     * Exception decompiling
     */
    private String h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [26[CATCHBLOCK], 25[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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
        T = 30212921920877L;
        ab = new HashMap(13);
        Q = new Direction();
    }

    private static String d(byte[] byArray) {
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

