/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.graph;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

public abstract class FromZero
extends Scale {
    public final ToggleOption K;
    public final ToggleOption L;
    public final ValueSetting2 M;
    public final ClientColorBindingImpl N;
    public final ClientColorBindingImpl O;
    public final ToggleOption P;
    public final ClientColorBindingImpl Q;
    public final ClientColorBindingImpl R;
    public final ToggleOption S;
    private CopyOnWriteArrayList T;
    private static final long Z = 7332999712242L;
    private static final Map lb = new HashMap(13);

    public FromZero(String string, long l, String string2) {
        long l2 = l = Z ^ l;
        long l3 = l2 ^ 0x286CE8D85619L;
        long l4 = l2 ^ 0x319A7C51827DL;
        long l5 = l2 ^ 0x6744DBF69642L;
        long l6 = l2 ^ 0x68A658F5D53AL;
        long l7 = l2 ^ 0x5CD163CBE2DFL;
        long l8 = l2 ^ 0x1D1A2380F27L;
        int n = (int)(l8 >>> 32);
        int n2 = (int)(l8 << 32 >>> 48);
        int n3 = (int)(l8 << 48 >>> 48);
        super(string, string2, l5, HudGraphMode.Graph, 100 + HUD.x.C.a(new Object[0]) * 2, 60 + HUD.x.D.a(new Object[0]) * 3);
        this.K = new ToggleOption("FromZero", false, "Start graph from zero");
        this.L = new ToggleOption("Custom", false, "Use custom theme settings");
        this.M = new ValueSetting2(n, (short)n2, "Length", 100, (char)n3, 10, 1200, 1, "Scale modifier for this HUD module", this.L);
        this.N = new ClientColorBindingImpl(l3, "LineTop", ISO88591CryptoHelper3.a, "Line top color", (OptionBase)this.L);
        this.O = new ClientColorBindingImpl(l3, "LineBottom", ISO88591CryptoHelper3.a, "Line bottom color", (OptionBase)this.L);
        this.P = new ToggleOption("Minimalistic", false, l6, "No text, just draw the line", (OptionBase)this.L);
        this.Q = new ClientColorBindingImpl(l4, "Header", ISO88591CryptoHelper3.a, "Header color", () -> {
            Boolean bl;
            CallSite callSite;
            long l;
            block9: {
                ToggleOption toggleOption;
                block7: {
                    block8: {
                        l = Z ^ 0x5D337F705D12L;
                        callSite = ZkmStringPool.a("r", (long)-7689953037625126696L, (long)l);
                        
                        toggleOption = this.L;
                        if (callSite == false) break block7;
                    
                        {
                            if (!toggleOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    toggleOption = HUD.x.W;
                }
                bl = toggleOption.a();
            }
            
            boolean bl2 = bl;
            if (callSite == false) return bl2;
            if (bl2) return false;
            return true;
        
        }, this.L);
        this.R = new ClientColorBindingImpl(l4, "Values", ISO88591CryptoHelper3.a, "Values color", () -> {
            Boolean bl;
            CallSite callSite;
            long l;
            block9: {
                ToggleOption toggleOption;
                block7: {
                    block8: {
                        l = Z ^ 0x3C7E08C8E2A6L;
                        callSite = ZkmStringPool.a("r", (long)3095007833072316268L, (long)l);
                        
                        toggleOption = this.L;
                        if (callSite == false) break block7;
                    
                        {
                            if (!toggleOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    toggleOption = HUD.x.W;
                }
                bl = toggleOption.a();
            }
            
            boolean bl2 = bl;
            if (callSite == false) return bl2;
            if (bl2) return false;
            return true;
        
        }, this.L);
        this.S = new ToggleOption("Shadow", true, "Text shadow", l7, () -> {
            Boolean bl;
            CallSite callSite;
            long l;
            block9: {
                ToggleOption toggleOption;
                block7: {
                    block8: {
                        l = Z ^ 0x6884B6F56E3AL;
                        callSite = ZkmStringPool.a("r", (long)-6453665123517193232L, (long)l);
                        
                        toggleOption = this.L;
                        if (callSite == false) break block7;
                    
                        {
                            if (!toggleOption.a().booleanValue()) break block8;
                        }
                        bl = this.P.a();
                        break block9;
                    }
                    toggleOption = HUD.x.W;
                }
                bl = toggleOption.a();
            }
            
            boolean bl2 = bl;
            if (callSite == false) return bl2;
            if (bl2) return false;
            return true;
        
        }, this.L);
        this.T = new CopyOnWriteArrayList();
    }

    /*
     * Exception decompiling
     */
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[DOLOOP]], but top level block is 8[SIMPLE_IF_TAKEN]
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
    @Override
    public void b(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        block153: {
            long l5;
            long l6;
            block158: {
                FromZero fromZero;
                reference var36_28;
                reference var38_27;
                reference var34_26;
                reference var32_25;
                double d;
                reference var44_20;
                CallSite callSite;
                long l7;
                block152: {
                    int n;
                    block157: {
                        block148: {
                            Boolean bl2;
                            String string;
                            ClientAccessor23 clientAccessor23;
                            double d2;
                            reference v121;
                            long l8;
                            long l9;
                            block156: {
                                block151: {
                                    ToggleOption toggleOption;
                                    Boolean bl3;
                                    ToggleOption toggleOption2;
                                    String string2;
                                    ClientAccessor23 clientAccessor232;
                                    StringState9 stringState9;
                                    FromZero fromZero2;
                                    reference v115;
                                    Boolean bl4;
                                    ToggleOption toggleOption3;
                                    ClientAccessor23 clientAccessor233;
                                    reference v107;
                                    reference v106;
                                    String string3;
                                    ClientAccessor23 clientAccessor234;
                                    StringState9 stringState92;
                                    FromZero fromZero3;
                                    reference v97;
                                    reference v96;
                                    String string4;
                                    CallSite callSite2;
                                    long l10;
                                    long l11;
                                    block150: {
                                        StringState9 stringState93;
                                        FromZero fromZero4;
                                        reference v86;
                                        Boolean bl5;
                                        ToggleOption toggleOption4;
                                        ClientAccessor23 clientAccessor235;
                                        reference v78;
                                        reference v77;
                                        String string5;
                                        ClientAccessor23 clientAccessor236;
                                        FromZero fromZero5;
                                        reference v71;
                                        reference v70;
                                        String string6;
                                        ClientAccessor23 clientAccessor237;
                                        ClientAccessor23 clientAccessor238;
                                        Boolean bl6;
                                        ToggleOption toggleOption5;
                                        ClientAccessor23 clientAccessor239;
                                        double d3;
                                        block149: {
                                            StringState9 stringState94;
                                            reference v47;
                                            HUD hUD;
                                            CallSite callSite3;
                                            reference v41;
                                            String string7;
                                            ClientAccessor23 clientAccessor2310;
                                            StringState9 stringState95;
                                            reference v31;
                                            HUD hUD2;
                                            CallSite callSite4;
                                            reference v25;
                                            CallSite callSite5;
                                            ClientAccessor23 clientAccessor2311;
                                            ToggleOption toggleOption6;
                                            int n2;
                                            int n3;
                                            int n4;
                                            FromZero fromZero6;
                                            long l12;
                                            long l13;
                                            long l14;
                                            block155: {
                                                block147: {
                                                    Boolean bl7;
                                                    ToggleOption toggleOption7;
                                                    l4 = (Long)objectArray[0];
                                                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                                    long l15 = l4;
                                                    l14 = l15 ^ 0x56483CA55395L;
                                                    l11 = l15 ^ 0x453513E84CB5L;
                                                    l7 = l15 ^ 0x7A06FB68A856L;
                                                    l13 = l15 ^ 0x7ACA768BE17EL;
                                                    l6 = l15 ^ 0x180570883A4CL;
                                                    l3 = l15 ^ 0x5365FB689E5CL;
                                                    l2 = l15 ^ 0x3100047F9BE1L;
                                                    l9 = l15 ^ 0x7C1ABD30C0C1L;
                                                    l10 = l15 ^ 0x33147CA23550L;
                                                    l = l15 ^ 0x14B04C0ED353L;
                                                    l5 = l15 ^ 0xF9921FFBFBCL;
                                                    l12 = l15 ^ 0x2122EE0EC6F8L;
                                                    l8 = l15 ^ 0x3EB5C3BE7B84L;
                                                    CallSite callSite6 = ZkmStringPool.a("r", (long)-8977030351085358495L, (long)l4);
                                                    Object[] objectArray2 = new Object[1];
                                                    objectArray2[0] = (double)(100 + HUD.x.C.a(new Object[0]) * 2) * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l4);
                                                    CallSite callSite7 = callSite6;
                                                    
                                                    fromZero6 = this;
                                                    n4 = 60;
                                                    n3 = HUD.x.D.a(new Object[0]);
                                                    toggleOption7 = this.L;
                                                
                                                    {
                                                        bl7 = toggleOption7.a() != false ? this.P.a() : HUD.x.W.a();
                                                    }
                                                    
                                                    if (!bl7.booleanValue()) break block147;
                                                
                                                    n2 = 2;
                                                    break block155;
                                                }
                                                n2 = 3;
                                            }
                                            Object[] objectArray3 = new Object[1];
                                            objectArray3[0] = (double)(n4 + n3 * n2) * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                            ZkmStringPool.a("\u00fd", (Object)fromZero6, (Object)objectArray3, (long)-8998889138698315926L, (long)l4);
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l14;
                                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9173908541513366722L, (long)l4);
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l12;
                                            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9033993588794354907L, (long)l4);
                                            var44_20 = callSite2 - callSite;
                                            
                                            toggleOption6 = this.L;
                                        
                                            {
                                                if ((toggleOption6.a() != false ? this.P.a() : HUD.x.W.a()).booleanValue()) break block148;
                                            }
                                            Object[] objectArray6 = new Object[1];
                                            objectArray6[0] = l9;
                                            d = ClientAccessor23.a(objectArray6).c(new Object[0]);
                                            
                                            Object[] objectArray7 = new Object[1];
                                            objectArray7[0] = l9;
                                            Object[] objectArray8 = new Object[1];
                                            objectArray8[0] = d * 0.5;
                                            ClientAccessor23.a(objectArray7).m(objectArray8);
                                            Object[] objectArray9 = new Object[1];
                                            objectArray9[0] = l9;
                                            clientAccessor2311 = ClientAccessor23.a(objectArray9);
                                            callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (long)-9120858161357368564L, (long)l4);
                                            Object[] objectArray10 = new Object[1];
                                            objectArray10[0] = l;
                                            v25 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-9129062782000685416L, (long)l4) + (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                            Object[] objectArray11 = new Object[1];
                                            objectArray11[0] = l2;
                                            callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-9061550572622596681L, (long)l4);
                                            hUD2 = HUD.x;
                                        
                                            {
                                                v31 = callSite4 + (double)hUD2.D.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                                stringState95 = this.L.a() != false ? this.Q.a(new Object[0]) : HUD.x.X.a(new Object[0]);
                                            }
                                            
                                            Object[] objectArray12 = new Object[5];
                                            objectArray12[4] = l10;
                                            objectArray12[3] = stringState95;
                                            objectArray12[2] = (double)v31;
                                            objectArray12[1] = (double)v25;
                                            objectArray12[0] = callSite5;
                                            clientAccessor2311.j(objectArray12);
                                            if (this.T.isEmpty()) break block149;
                                        
                                            String string8 = String.format("%.1f", this.T.get(this.T.size() - 1));
                                            
                                            Object[] objectArray13 = new Object[1];
                                            objectArray13[0] = l9;
                                            clientAccessor2310 = ClientAccessor23.a(objectArray13);
                                            string7 = string8;
                                            Object[] objectArray14 = new Object[1];
                                            objectArray14[0] = l;
                                            Object[] objectArray15 = new Object[1];
                                            objectArray15[0] = l9;
                                            Object[] objectArray16 = new Object[2];
                                            objectArray16[1] = string8;
                                            objectArray16[0] = l13;
                                            v41 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-9129062782000685416L, (long)l4) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4) - (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4) - ClientAccessor23.a(objectArray15).f(objectArray16);
                                            Object[] objectArray17 = new Object[1];
                                            objectArray17[0] = l2;
                                            callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-9061550572622596681L, (long)l4);
                                            hUD = HUD.x;
                                        
                                            {
                                                v47 = callSite3 + (double)hUD.D.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                                stringState94 = this.L.a() != false ? this.Q.a(new Object[0]) : HUD.x.X.a(new Object[0]);
                                            }
                                            Object[] objectArray18 = new Object[5];
                                            objectArray18[4] = l10;
                                            objectArray18[3] = stringState94;
                                            objectArray18[2] = (double)v47;
                                            objectArray18[1] = (double)v41;
                                            objectArray18[0] = string7;
                                            clientAccessor2310.j(objectArray18);
                                        }
                                        Object[] objectArray19 = new Object[1];
                                        objectArray19[0] = l;
                                        var32_25 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray19, (long)-9129062782000685416L, (long)l4) + (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                        
                                        d3 = (double)(HUD.x.D.a(new Object[0]) * 2) * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                        Object[] objectArray20 = new Object[1];
                                        objectArray20[0] = l9;
                                        clientAccessor239 = ClientAccessor23.a(objectArray20);
                                        toggleOption5 = this.L;
                                    
                                        {
                                            bl6 = toggleOption5.a() != false ? this.S.a() : HUD.x.Z.a();
                                        }
                                        Object[] objectArray21 = new Object[2];
                                        objectArray21[1] = l11;
                                        objectArray21[0] = (boolean)bl6;
                                        var34_26 = (reference)(d3 + clientAccessor239.g(objectArray21));
                                        var38_27 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4) - var34_26 - (double)HUD.x.D.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                        Object[] objectArray22 = new Object[1];
                                        objectArray22[0] = l2;
                                        var34_26 += ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray22, (long)-9061550572622596681L, (long)l4);
                                        
                                        Object[] objectArray23 = new Object[1];
                                        objectArray23[0] = l9;
                                        clientAccessor238 = ClientAccessor23.a(objectArray23);
                                    
                                        {
                                            Object[] objectArray24 = new Object[1];
                                            objectArray24[0] = d * 0.3;
                                            clientAccessor238.m(objectArray24);
                                            if (this.T.isEmpty()) break block150;
                                            Object[] objectArray25 = new Object[1];
                                            objectArray25[0] = l9;
                                            clientAccessor237 = ClientAccessor23.a(objectArray25);
                                            string6 = String.format("%.1f", (double)callSite2);
                                            v70 = var32_25 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                            v71 = var34_26 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                            fromZero5 = this;
                                        }
                                        
                                        Object[] objectArray26 = new Object[5];
                                        objectArray26[4] = l10;
                                        objectArray26[3] = fromZero5.L.a() != false ? this.R.a(new Object[0]) : HUD.x.Y.a(new Object[0]);
                                        objectArray26[2] = (double)v71;
                                        objectArray26[1] = (double)v70;
                                        objectArray26[0] = string6;
                                        clientAccessor237.j(objectArray26);
                                        Object[] objectArray27 = new Object[1];
                                        objectArray27[0] = l9;
                                        clientAccessor236 = ClientAccessor23.a(objectArray27);
                                        string5 = String.format("%.1f", (double)callSite);
                                        v77 = var32_25 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                        v78 = var34_26 + var38_27 - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                        Object[] objectArray28 = new Object[1];
                                        objectArray28[0] = l9;
                                        clientAccessor235 = ClientAccessor23.a(objectArray28);
                                        toggleOption4 = this.L;
                                    
                                        {
                                            bl5 = toggleOption4.a() != false ? this.S.a() : HUD.x.Z.a();
                                        }
                                        
                                        Object[] objectArray29 = new Object[2];
                                        objectArray29[1] = l11;
                                        objectArray29[0] = (boolean)bl5;
                                        v86 = v78 - clientAccessor235.g(objectArray29);
                                        fromZero4 = this;
                                    
                                        {
                                            stringState93 = fromZero4.L.a() != false ? this.R.a(new Object[0]) : HUD.x.Y.a(new Object[0]);
                                        }
                                        
                                        Object[] objectArray30 = new Object[5];
                                        objectArray30[4] = l10;
                                        objectArray30[3] = stringState93;
                                        objectArray30[2] = (double)v86;
                                        objectArray30[1] = (double)v77;
                                        objectArray30[0] = string5;
                                        clientAccessor236.j(objectArray30);
                                    
                                    }
                                    Object[] objectArray31 = new Object[1];
                                    objectArray31[0] = l9;
                                    
                                    string4 = "0";
                                    v96 = var32_25 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                    v97 = var34_26 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                    fromZero3 = this;
                                
                                    {
                                        stringState92 = fromZero3.L.a() != false ? this.R.a(new Object[0]) : HUD.x.Y.a(new Object[0]);
                                    }
                                    
                                    Object[] objectArray32 = new Object[5];
                                    objectArray32[4] = l10;
                                    objectArray32[3] = stringState92;
                                    objectArray32[2] = (double)v97;
                                    objectArray32[1] = (double)v96;
                                    objectArray32[0] = string4;
                                    ClientAccessor23.a(objectArray31).j(objectArray32);
                                    Object[] objectArray33 = new Object[1];
                                    objectArray33[0] = l9;
                                    clientAccessor234 = ClientAccessor23.a(objectArray33);
                                    string3 = "0";
                                    v106 = var32_25 + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                    v107 = var34_26 + var38_27 - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                                    Object[] objectArray34 = new Object[1];
                                    objectArray34[0] = l9;
                                    clientAccessor233 = ClientAccessor23.a(objectArray34);
                                    toggleOption3 = this.L;
                                
                                    {
                                        bl4 = toggleOption3.a() != false ? this.S.a() : HUD.x.Z.a();
                                    }
                                    
                                    Object[] objectArray35 = new Object[2];
                                    objectArray35[1] = l11;
                                    objectArray35[0] = (boolean)bl4;
                                    v115 = v107 - clientAccessor233.g(objectArray35);
                                    fromZero2 = this;
                                
                                    {
                                        stringState9 = fromZero2.L.a() != false ? this.R.a(new Object[0]) : HUD.x.Y.a(new Object[0]);
                                    }
                                    Object[] objectArray36 = new Object[5];
                                    objectArray36[4] = l10;
                                    objectArray36[3] = stringState9;
                                    objectArray36[2] = (double)v115;
                                    objectArray36[1] = (double)v106;
                                    objectArray36[0] = string3;
                                    clientAccessor234.j(objectArray36);
                                    
                                    v121 = var32_25;
                                    Object[] objectArray37 = new Object[1];
                                    objectArray37[0] = l9;
                                    clientAccessor232 = ClientAccessor23.a(objectArray37);
                                    string2 = String.format("%.1f", (double)callSite2);
                                    toggleOption2 = this.L;
                                
                                    {
                                        bl3 = toggleOption2.a() != false ? this.S.a() : HUD.x.Z.a();
                                    }
                                    
                                    Object[] objectArray38 = new Object[3];
                                    objectArray38[2] = (boolean)bl3;
                                    objectArray38[1] = string2;
                                    objectArray38[0] = l8;
                                    d2 = clientAccessor232.e(objectArray38);
                                    Object[] objectArray39 = new Object[1];
                                    objectArray39[0] = l9;
                                    clientAccessor23 = ClientAccessor23.a(objectArray39);
                                    string = String.format("%.1f", (double)callSite);
                                    toggleOption = this.L;
                                
                                    {
                                        if (!toggleOption.a().booleanValue()) break block151;
                                    }
                                    bl2 = this.S.a();
                                    break block156;
                                }
                                bl2 = HUD.x.Z.a();
                            }
                            Object[] objectArray40 = new Object[3];
                            objectArray40[2] = (boolean)bl2;
                            objectArray40[1] = string;
                            objectArray40[0] = l8;
                            var32_25 = v121 + (Math.max(d2, clientAccessor23.e(objectArray40)) + ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4) * 2.0);
                            Object[] objectArray41 = new Object[1];
                            objectArray41[0] = l9;
                            Object[] objectArray42 = new Object[1];
                            objectArray42[0] = d;
                            ClientAccessor23.a(objectArray41).m(objectArray42);
                            Object[] objectArray43 = new Object[1];
                            objectArray43[0] = l;
                            var36_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4) - (var32_25 - ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray43, (long)-9129062782000685416L, (long)l4)) - (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                            break block157;
                        }
                        Object[] objectArray44 = new Object[1];
                        objectArray44[0] = l;
                        var32_25 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray44, (long)-9129062782000685416L, (long)l4) + (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                        Object[] objectArray45 = new Object[1];
                        objectArray45[0] = l2;
                        var34_26 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray45, (long)-9061550572622596681L, (long)l4) + (double)HUD.x.D.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4);
                        var36_28 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4) - (double)HUD.x.C.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4) * 2.0;
                        var38_27 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4) - (double)HUD.x.D.a(new Object[0]).intValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9061874489203882015L, (long)l4) * 2.0;
                    }
                    
                    n = this.T.size();
                
                    {
                        if (n >= 2 && var44_20 > 0.0) break block152;
                    }
                    
                    fromZero = this;
                
                }
                d = -1.0;
                Object object = -1.0;
                double d4 = -1.0;
                for (int i = 0; i < this.T.size(); ++i) {
                    double d5;
                    double d6 = (Double)this.T.get(i);
                    double d7 = (double)i / (double)(this.T.size() - 1) * var36_28 + var32_25;
                    Object object2 = var34_26 + var38_27 - (d6 - callSite) / var44_20 * var38_27;
                    d7 = Mth.clamp((double)d7, (double)var32_25, (double)(var32_25 + var36_28));
                    object2 = Mth.clamp((double)object2, (double)var34_26, (double)(var34_26 + var38_27));
                    
                    d5 = d;
                
                    if (d5 != -1.0 && object != -1.0) {
                        StringState9 stringState9;
                        if ((d6 - callSite) / var44_20 > 0.5) {
                            stringState9 = this.L.a().booleanValue() ? this.N.a(new Object[0]) : HUD.x.U.a(new Object[0]);
                        } else {
                            boolean bl8;
                            
                            bl8 = this.L.a();
                        
                            stringState9 = bl8 ? this.O.a(new Object[0]) : HUD.x.V.a(new Object[0]);
                        }
                        StringState9 stringState96 = stringState9;
                        Object[] objectArray46 = new Object[6];
                        objectArray46[5] = stringState96;
                        objectArray46[4] = (double)object2;
                        objectArray46[3] = d7;
                        objectArray46[2] = object;
                        objectArray46[1] = l7;
                        objectArray46[0] = d;
                        FloatState5.l(objectArray46);
                    }
                    d = d7;
                    object = object2;
                    d4 = d6;
                }
                break block158;
                StringState9 stringState9 = fromZero.L.a() != false ? this.O.a(new Object[0]) : HUD.x.V.a(new Object[0]);
                Object[] objectArray47 = new Object[6];
                objectArray47[5] = stringState9;
                objectArray47[4] = (double)(var34_26 + var38_27);
                objectArray47[3] = (double)(var32_25 + var36_28);
                objectArray47[2] = (double)(var34_26 + var38_27);
                objectArray47[1] = l7;
                objectArray47[0] = (double)var32_25;
                FloatState5.l(objectArray47);
            }
            
            
            if (!HUD.x.ac.a().booleanValue()) break block153;
        
        
            if (this.y.a().booleanValue() && HUD.x.aa.a().booleanValue()) {
                Object[] objectArray48 = new Object[1];
                objectArray48[0] = l;
                Object[] objectArray49 = new Object[1];
                objectArray49[0] = l2;
                Object[] objectArray50 = new Object[1];
                objectArray50[0] = l6;
                Object[] objectArray51 = new Object[7];
                objectArray51[6] = l5;
                objectArray51[5] = Float.valueOf(1.0f);
                objectArray51[4] = ISO88591CryptoHelper3.a.b.a(objectArray50);
                objectArray51[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4);
                objectArray51[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4);
                objectArray51[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray49, (long)-9061550572622596681L, (long)l4);
                objectArray51[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray48, (long)-9129062782000685416L, (long)l4);
                ClientComponent73.a.r(objectArray51);
            }
        }
        
        
        if (this.y.a() == false) return;
    
        bl = HUD.x.aa.a();
    
        
        if (!bl) return;
        Object[] objectArray52 = new Object[1];
        objectArray52[0] = l;
        Object[] objectArray53 = new Object[1];
        objectArray53[0] = l2;
        Object[] objectArray54 = new Object[6];
        objectArray54[5] = HUD.x.ab.a(new Object[0]);
        objectArray54[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4);
        objectArray54[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4);
        objectArray54[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray53, (long)-9061550572622596681L, (long)l4);
        objectArray54[1] = l3;
        objectArray54[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray52, (long)-9129062782000685416L, (long)l4);
        FloatState5.g(objectArray54);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] var1_1) {
        block13: {
            var2_2 = (Long)var1_1[0];
            var2_2 = FromZero.Z ^ var2_2;
            var4_3 = ZkmStringPool.a("r", (long)2136924840818219064L, (long)var2_2);
            
            if (this.K.a().booleanValue()) {
                return 0.0;
            }
        
            var5_4 = 1.7976931348623157E308;
            var7_5 = this.T.iterator();
            while (var7_5.hasNext()) {
                block15: {
                    block16: {
                        block14: {
                            var8_6 = (Double)var7_5.next();
                            
                            v1 = var8_6;
                            v2 = var4_3;
                            if (var2_2 > 0L) {
                                if (v2 == false) break block13;
                            }
                            ** GOTO lbl31
                        
                            {
                                v2 = var4_3;
lbl31:
                                // 2 sources

                                if (v2 == false) break block14;
                                cfr_temp_0 = v1 - var5_4;
                                v6 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1));
                                if (var2_2 <= 0L) break block15;
                                if (v6 /* !! */  >= 0) break block16;
                            }
                            v7 = var8_6;
                        }
                        var5_4 = v7;
                    }
                    v6 /* !! */  = var4_3;
                }
                if (v6 /* !! */  != false) continue;
            }
            v1 = var5_4;
        }
        return v1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double q(Object[] var1_1) {
        block10: {
            var2_2 = (Long)var1_1[0];
            var2_2 = FromZero.Z ^ var2_2;
            var5_3 = 0.0;
            var4_4 = ZkmStringPool.a("r", (long)-8619597229722617493L, (long)var2_2);
            var7_5 = this.T.iterator();
            while (var7_5.hasNext()) {
                block12: {
                    block13: {
                        block11: {
                            var8_6 = (Double)var7_5.next();
                            
                            v0 = var8_6;
                            v1 = var4_4;
                            if (var2_2 > 0L) {
                                if (v1 != false) break block10;
                            }
                            ** GOTO lbl25
                        
                            {
                                v1 = var4_4;
lbl25:
                                // 2 sources

                                if (v1 != false) break block11;
                                cfr_temp_0 = v0 - var5_3;
                                v5 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                                if (var2_2 < 0L) break block12;
                                if (v5 /* !! */  <= 0) break block13;
                            }
                            v6 = var8_6;
                        }
                        var5_3 = v6;
                    }
                    v5 /* !! */  = var4_4;
                }
                if (v5 /* !! */  == false) continue;
            }
            v0 = var5_3;
        }
        return v0;
    }

    public double r(Object[] objectArray) {
        return HUD.x.A.a(new Object[0]) * this.x.a(new Object[0]);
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

