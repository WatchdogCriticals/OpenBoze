/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AverageMinMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class TPS
extends Scale {
    private final ModeOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ToggleOption Q;
    private final ToggleOption R;
    public static final TPS S;
    private static final long T;
    private static final Map W;

    public TPS() {
        long l;
        long l2 = l = T ^ 0x33005B2123C0L;
        long l3 = l2 ^ 0x673199846C47L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x5FB1371EFB05L;
        long l5 = l2 ^ 0x1F7B87337826L;
        super((short)n, n2, n3, "TPS", "Shows the server's current TickRate", 40.0, 40.0);
        this.K = new ModeOption("Mode", AverageMinMode.Average, "Which TPS value to display\n - Average: Average TPS across the sample window\n - Min: Lowest TPS in the sample window\n - Max: Highest TPS in the sample window\n - Latest: Most recent TPS sample\nThe sample window is 20 ticks\n");
        this.L = new ToggleOption("ShowPrefix", false, "Show prefix (TickRate)");
        this.M = new ToggleOption("Custom", false, "Use custom theme settings");
        this.N = new ClientColorBindingImpl(l4, "Prefix", ISO88591CryptoHelper3.I, "Prefix color", (OptionBase)this.M);
        this.O = new ClientColorBindingImpl(l4, "Number", ISO88591CryptoHelper3.a, "Number color", (OptionBase)this.M);
        this.P = new ClientColorBindingImpl(l4, "Suffix", ISO88591CryptoHelper3.j, "Suffix color", (OptionBase)this.M);
        this.Q = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.M);
        this.R = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.M);
    }

    /*
     * Exception decompiling
     */
    private float a(Object[] var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block98: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (GuiGraphicsExtractor)var1_1[1];
            v0 = var3_2;
            var5_4 = v0 ^ 127199592503129L;
            var7_5 = v0 ^ 116194821987560L;
            var9_6 = v0 ^ 58322229587257L;
            var15_7 = new DecimalFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>");
            var14_8 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var3_2);
            
            v1 = this.M;
        
            {
                var16_9 = v1.a() != false ? this.R.a() : HUD.x.N.a();
            }
            
            v4 = this.L.a();
            if (var3_2 <= 0L) break block98;
        
            {
                if (!v4) ** GOTO lbl141
                if (var3_2 <= 0L || !var16_9) ** GOTO lbl-1000
            }
            v10 = new Object[1];
            v10[0] = var5_4;
            
            v11 = this;
        
            {
                v14 = v11.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v15 = this;
        
            {
                v18 = v15.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v19 = this.M;
        
            {
                v22 = v19.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v23 = new Object[8];
            v23[7] = var9_6;
            v23[6] = (boolean)v22;
            v23[5] = v18;
            v23[4] = v14;
            v23[3] = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            v23[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
            v23[1] = var15_7.format((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-9080698268967875416L, (long)var3_2));
            v23[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-9137325369785706727L, (long)var3_2);
            if (var3_2 >= 0L) {
                return;
            }
        
lbl-1000:
            // 2 sources

            {
                v27 = this;
                v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                v29 = new Object[1];
                v29[0] = var5_4;
                v30 = var15_7.format((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-9080698268967875416L, (long)var3_2));
                v31 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
                v32 = this.M.a() != false ? this.N.a(new Object[0]) : HUD.x.L.a(new Object[0]);
            }
            
            v33 = this;
        
            {
                v36 = v33.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
            }
            
            v37 = this;
        
            {
                v40 = v37.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
            }
            
            v41 = this.M;
        
            {
                v44 = v41.a() != false ? this.Q.a() : HUD.x.M.a();
            }
            
            v45 = new Object[8];
            v45[7] = var9_6;
            v45[6] = (boolean)v44;
            v45[5] = v40;
            v45[4] = v36;
            v45[3] = v32;
            v45[2] = v31;
            v45[1] = v30;
            v45[0] = v28;
            ZkmStringPool.a("\u00fd", (Object)v27, (Object)v45, (long)-9137325369785706727L, (long)var3_2);
            return;
lbl141:
            // 1 sources

            v4 = var16_9;
        
        }
        
        if (v4) {
        }
        ** GOTO lbl-1000
    
        {
            v50 = this;
            v51 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
            v52 = new Object[1];
            v52[0] = var5_4;
            v53 = var15_7.format((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-9080698268967875416L, (long)var3_2));
            v54 = this.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v55 = this;
    
        {
            v58 = v55.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v59 = this.M;
    
        {
            var11_10 = v59.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var12_11 = v58;
        var13_12 = v54;
        
        v62 = new Object[6];
        v62[5] = var11_10;
        v62[4] = var12_11;
        v62[3] = var13_12;
        v62[2] = var7_5;
        v62[1] = v53;
        v62[0] = v51;
        ZkmStringPool.a("\u00fd", (Object)v50, (Object)v62, (long)-9025084835472661686L, (long)var3_2);
        if (var3_2 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            v66 = this;
            v67 = new Object[1];
            v67[0] = var5_4;
            v68 = var15_7.format((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v67, (long)-9080698268967875416L, (long)var3_2));
            v69 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kW.b>";
            v70 = this.M.a() != false ? this.O.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v71 = this;
    
        {
            v74 = v71.M.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v75 = this.M;
    
        {
            var11_10 = v75.a() != false ? this.Q.a() : HUD.x.M.a();
        }
        var12_11 = v74;
        var13_12 = v70;
        v78 = new Object[6];
        v78[5] = var11_10;
        v78[4] = var12_11;
        v78[3] = var13_12;
        v78[2] = var7_5;
        v78[1] = v69;
        v78[0] = v68;
        ZkmStringPool.a("\u00fd", (Object)v66, (Object)v78, (long)-9025084835472661686L, (long)var3_2);
    }

    static {
        T = 28560133341498L;
        W = new HashMap(13);
        S = new TPS();
    }

    private static String c(byte[] byArray) {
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

