/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GrowShrinkMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.StrictStrongMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ColorComponent1
implements ClientAccessor2,
MinecraftAccessor {
    private final ToggleOption a;
    private final ModeOption b;
    private final ToggleOption c;
    private final ClientColorBindingImpl d;
    private final ToggleOption e;
    public final ToggleOption f;
    private final ValueSetting9 g;
    private final ClientColorBindingImpl h;
    public final ToggleOption i;
    private final ClientColorBindingImpl j;
    public final ToggleOption k;
    private final ClientColorBindingImpl m;
    private final ClientComponent71 n;
    public final ValueSetting7 o;
    public final HashMap p;
    private float q;
    private float r;
    private int s;
    private static final long t = 29559818394149L;
    private static final Map w = new HashMap(13);

    public ColorComponent1() {
        long l;
        long l2 = l = t ^ 0x17EEC3AAD6ADL;
        long l3 = l2 ^ 0x78446D76D577L;
        long l4 = l2 ^ 0x487AD052186BL;
        long l5 = l2 ^ 0x4C0D148274EBL;
        long l6 = l2 ^ 0x1A44F4538A1FL;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x388EDD5B5654L;
        long l8 = l2 ^ 0xCF9E66561B1L;
        this.a = new ToggleOption("Render", true, "Render block being mined");
        this.b = new ModeOption("Mode", GrowShrinkMode.Grow, "Animation mode for mining render\n - Grow: Box grows from center as mining progresses\n - Shrink: Box shrinks from full size as mining progresses\n - Cross: Both grow and shrink boxes rendered together\n - Static: Full-size box with no animation\n", l4, (OptionBase)this.a);
        this.c = new ToggleOption("Interpolate", true, l7, "Smoothly interpolate the mining animation between ticks\nOff updates once per tick", (OptionBase)this.a);
        this.d = new ClientColorBindingImpl(l3, "Mining", ISO88591CryptoHelper3.k, "Color for mining blocks", (OptionBase)this.a);
        this.e = new ToggleOption("MapColors", true, "Map changing colors to break progress", l8, () -> this.d.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2, this.a);
        this.f = new ToggleOption("Fade", true, "Fade render");
        this.g = new ValueSetting9("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Fade duration in seconds", (short)n2, this.f, n3);
        this.h = new ClientColorBindingImpl(l3, "Fade", ISO88591CryptoHelper3.n, "Color for faded blocks", (OptionBase)this.f);
        this.i = new ToggleOption("InstantPos", false, "Show block that can be instant-mined");
        this.j = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.p, "Color for instant blocks", (OptionBase)this.i);
        this.k = new ToggleOption("Queue", false, "Show block in the queue");
        this.m = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.i, "Color for queued blocks", (OptionBase)this.k);
        this.n = new ClientComponent71();
        this.o = new ValueSetting7("Renderer", "Renderer settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n.a}, l5);
        this.p = new HashMap();
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = Integer.MIN_VALUE;
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.o.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block100: {
            block99: {
                block96: {
                    block97: {
                        block98: {
                            block94: {
                                block95: {
                                    block92: {
                                        block93: {
                                            block101: {
                                                block102: {
                                                    block90: {
                                                        block91: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var4_3 = (var2_2 = ColorComponent1.t ^ var2_2) ^ 89787292082923L;
                                                            var6_4 = ZkmStringPool.a("r", (long)-1233427254947400313L, (long)var2_2);
                                                            
                                                            v0 = new Object[1];
                                                            v0[0] = var4_3;
                                                            v1 = this.n.a(v0);
                                                            if (var6_4 == null) break block90;
                                                        
                                                            {
                                                                if (v1) break block91;
                                                                return false;
                                                            }
                                                        }
                                                        v1 = this.a.a();
                                                    }
                                                    
                                                    if (var6_4 == null) break block92;
                                                
                                                    {
                                                        if (!v1) break block93;
                                                        v1 = AutoMine.x.D.t.isEmpty();
                                                        v10 = var6_4;
                                                        if (var2_2 <= 0L) ** GOTO lbl59
                                                    }
                                                    if (v10 == null || var2_2 < 0L) break block101;
                                                    if (!v1) break block102;
                                                    v1 = AutoMine.x.D.y.isEmpty();
                                                    v11 = var6_4;
                                                    if (var2_2 < 0L) ** GOTO lbl72
                                                    if (v11 == null || var2_2 <= 0L) break block92;
                                                    if (v1) break block93;
                                                }
                                                v1 = this.d.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                            }
                                            
                                            v10 = var6_4;
lbl59:
                                            // 2 sources

                                            if (v10 == null) return v1;
                                        
                                            {
                                                if (v1 == false) return true;
                                            }
                                        }
                                        v1 = this.f.a();
                                    }
                                    
                                    v11 = var6_4;
lbl72:
                                    // 2 sources

                                    if (v11 == null) break block94;
                                
                                    {
                                        if (!v1) break block95;
                                        v1 = this.p.isEmpty();
                                        v20 = var6_4;
                                        if (var2_2 <= 0L) ** GOTO lbl105
                                    }
                                    if (v20 == null || var2_2 < 0L) break block94;
                                    if (!v1) {
                                        v1 = this.h.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                        if (var6_4 == null) return v1;
                                        if (v1 == false) return true;
                                    }
                                }
                                v1 = this.i.a();
                            }
                            
                            v20 = var6_4;
lbl105:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v20 == null) break block96;
                            }
                            ** GOTO lbl145
                        
                            {
                                if (!v1) break block97;
                                v25 = AutoMine.x;
                                if (var2_2 < 0L || var6_4 == null) break block98;
                            }
                            if (v25.U == null) break block97;
                            v25 = AutoMine.x;
                        }
                        
                        if (v25.F.a() == StrictStrongMode.Off) break block97;
                    
                        {
                            v1 = this.j.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                            if (var6_4 == null) return v1;
                            if (v1 == false) return true;
                        }
                    }
                    v1 = this.k.a();
                }
                
                v20 = var6_4;
lbl145:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v20 == null) break block99;
                }
                ** GOTO lbl159
            
                {
                    if (v1 == false) return false;
                }
                v1 = AutoMine.x.P.a.isEmpty();
            }
            
            v20 = var6_4;
lbl159:
            // 2 sources

            if (var2_2 > 0L) {
                if (v20 == null) break block100;
            }
            ** GOTO lbl173
        
            {
                if (v1 != false) return false;
            }
            v1 = this.m.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v20 = var6_4;
lbl173:
        // 2 sources

        if (v20 == null) return v1;
        if (v1 != false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block100: {
            block99: {
                block96: {
                    block97: {
                        block98: {
                            block94: {
                                block95: {
                                    block92: {
                                        block93: {
                                            block101: {
                                                block102: {
                                                    block90: {
                                                        block91: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var4_3 = (var2_2 = ColorComponent1.t ^ var2_2) ^ 85472845512190L;
                                                            var6_4 = ZkmStringPool.a("r", (long)-5623623297973523822L, (long)var2_2);
                                                            
                                                            v0 = new Object[1];
                                                            v0[0] = var4_3;
                                                            v1 = this.n.a(v0);
                                                            if (var6_4 == null) break block90;
                                                        
                                                            {
                                                                if (v1) break block91;
                                                                return false;
                                                            }
                                                        }
                                                        v1 = this.a.a();
                                                    }
                                                    
                                                    if (var6_4 == null) break block92;
                                                
                                                    {
                                                        if (!v1) break block93;
                                                        v1 = AutoMine.x.D.t.isEmpty();
                                                        v10 = var6_4;
                                                        if (var2_2 < 0L) ** GOTO lbl59
                                                    }
                                                    if (v10 == null || var2_2 <= 0L) break block101;
                                                    if (!v1) break block102;
                                                    v1 = AutoMine.x.D.y.isEmpty();
                                                    v11 = var6_4;
                                                    if (var2_2 < 0L) ** GOTO lbl72
                                                    if (v11 == null || var2_2 <= 0L) break block92;
                                                    if (v1) break block93;
                                                }
                                                v1 = this.d.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                            }
                                            
                                            v10 = var6_4;
lbl59:
                                            // 2 sources

                                            if (v10 == null) return v1;
                                        
                                            {
                                                if (v1 != false) return true;
                                            }
                                        }
                                        v1 = this.f.a();
                                    }
                                    
                                    v11 = var6_4;
lbl72:
                                    // 2 sources

                                    if (v11 == null) break block94;
                                
                                    {
                                        if (!v1) break block95;
                                        v1 = this.p.isEmpty();
                                        v20 = var6_4;
                                        if (var2_2 <= 0L) ** GOTO lbl105
                                    }
                                    if (v20 == null || var2_2 < 0L) break block94;
                                    if (!v1) {
                                        v1 = this.h.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                        if (var6_4 == null) return v1;
                                        if (v1 != false) return true;
                                    }
                                }
                                v1 = this.i.a();
                            }
                            
                            v20 = var6_4;
lbl105:
                            // 2 sources

                            if (var2_2 > 0L) {
                                if (v20 == null) break block96;
                            }
                            ** GOTO lbl145
                        
                            {
                                if (!v1) break block97;
                                v25 = AutoMine.x;
                                if (var2_2 <= 0L || var6_4 == null) break block98;
                            }
                            if (v25.U == null) break block97;
                            v25 = AutoMine.x;
                        }
                        
                        if (v25.F.a() == StrictStrongMode.Off) break block97;
                    
                        {
                            v1 = this.j.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                            if (var6_4 == null) return v1;
                            if (v1 != false) return true;
                        }
                    }
                    v1 = this.k.a();
                }
                
                v20 = var6_4;
lbl145:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v20 == null) break block99;
                }
                ** GOTO lbl159
            
                {
                    if (v1 == false) return false;
                }
                v1 = AutoMine.x.P.a.isEmpty();
            }
            
            v20 = var6_4;
lbl159:
            // 2 sources

            if (var2_2 >= 0L) {
                if (v20 == null) break block100;
            }
            ** GOTO lbl173
        
            {
                if (v1 != false) return false;
            }
            v1 = this.m.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        }
        
        v20 = var6_4;
lbl173:
        // 2 sources

        if (v20 == null) return v1;
        if (v1 == false) return false;
        return true;
    
    }

    /*
     * Exception decompiling
     */
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [39[CATCHBLOCK], 38[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Exception decompiling
     */
    private void b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private void c(Object[] var1_1) {
        block11: {
            var5_2 = (Long)var1_1[0];
            var4_3 = (RenderHelper)var1_1[1];
            var3_4 = (AABB)var1_1[2];
            var2_5 = ((Float)var1_1[3]).floatValue();
            v0 = var5_2 = ColorComponent1.t ^ var5_2;
            var7_6 = v0 ^ 67175954078785L;
            var9_7 = v0 ^ 29911598995135L;
            var11_8 = ZkmStringPool.a("r", (long)5620730804620989798L, (long)var5_2);
            
            v1 = this;
        
            {
                if (!v1.e.a().booleanValue()) ** GOTO lbl47
                v5 = this;
            }
            if (!(v5.d.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2)) ** GOTO lbl47
            var12_9 = (ISO88591CryptoHelper2)this.d.a((Object[])new Object[0]).b;
            
            v6 = this;
            if (var5_2 >= 0L) {
                v7 = new Object[2];
                v7[1] = var9_7;
                v7[0] = Float.valueOf(var2_5);
                v8 = new Object[9];
                v8[8] = 0;
                v8[7] = Float.valueOf(0.0f);
                v8[6] = LinesTrianglesMode2.Full;
                v8[5] = var7_6;
                v8[4] = Float.valueOf(this.d.a((Object[])new Object[0]).d);
                v8[3] = Float.valueOf(this.d.a((Object[])new Object[0]).c);
                v8[2] = var12_9.b(v7);
                v8[1] = var3_4;
                v8[0] = var4_3;
                v6.n.m(v8);
                return;
            }
            break block11;
lbl47:
            // 2 sources

            v6 = this;
        
        }
        v10 = new Object[9];
        v10[8] = 0;
        v10[7] = Float.valueOf(0.0f);
        v10[6] = LinesTrianglesMode2.Full;
        v10[5] = var7_6;
        v10[4] = Float.valueOf(this.d.a((Object[])new Object[0]).d);
        v10[3] = Float.valueOf(this.d.a((Object[])new Object[0]).c);
        v10[2] = this.d.a((Object[])new Object[0]).b;
        v10[1] = var3_4;
        v10[0] = var4_3;
        v6.n.m(v10);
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

