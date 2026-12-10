/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.ClientComponent78;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class AddPopup3
extends ClientComponent33 {
    private double g;
    private double h;
    private double i;
    private int j;
    private AddCloseMode k;
    private final int m;
    private Runnable n;
    private final boolean o;
    public String p;
    private static final long B = 56568863848821L;
    private static final Map E;

    public AddPopup3(long l, String string, AddCloseMode addCloseMode, double d, double d2) {
        long l2 = (l = B ^ l) ^ 0x272A3256832BL;
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        this((char)n, string, addCloseMode, d, d2, 0, l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AddPopup3(char c, String string, AddCloseMode addCloseMode, double d, double d2, int n, long l) {
        double d3;
        double d4;
        block10: {
            block9: {
                int n2;
                long l2;
                block8: {
                    int n3;
                    CallSite callSite;
                    block7: {
                        AddPopup3 addPopup3;
                        l2 = ((long)c << 48 | l << 16 >>> 16) ^ B;
                        long l3 = l2 ^ 0x4E73B2B07A66L;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)-1085598550269878120L, (long)l2);
                        super(l3, string, 0.0, 0.0);
                        callSite = callSite2;
                        
                        addPopup3 = this;
                        n3 = 0;
                        if (callSite != false) break block7;
                    
                        {
                            addPopup3.j = n3;
                            this.n = null;
                            this.p = "";
                            this.k = addCloseMode;
                            addPopup3 = this;
                            n3 = addCloseMode == AddCloseMode.TextAddClose ? 1 : 0;
                        }
                    }
                    addPopup3.o = n3;
                    this.m = n;
                    d4 = d2 * 720.0 * GuiHelper4.a;
                    
                    n2 = n;
                    if (callSite != false) break block8;
                    if (n2 <= 0) break block9;
                
                    n2 = n;
                }
                d3 = (double)n2 * ((double)ZkmStringPool.a("r", (Object)new Object[0], (long)-1141085496679979570L, (long)l2) * GuiHelper4.a + GuiHelper4.a * 6.0) + GuiHelper4.a * 6.0 * (double)n;
                break block10;
            }
            d3 = 0.0;
        }
        double d5 = d3;
        this.d = Math.min(d * 1280.0 * GuiHelper4.a, (double)AddPopup3.l.getWindow().getGuiScaledWidth());
        this.e = Math.min(d4 + d5, (double)AddPopup3.l.getWindow().getGuiScaledHeight());
        this.b = (double)AddPopup3.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)AddPopup3.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = B ^ l) ^ 0x2D1178D5250AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        this.j = Mth.clamp((int)this.j, (int)0, (int)Mth.clamp((int)(this.a(objectArray2) - 12), (int)0, (int)this.a(objectArray3)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block34: {
            Runnable runnable;
            double d;
            int n;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            long l8;
            int n2;
            int n3;
            GuiGraphicsExtractor guiGraphicsExtractor;
            block33: {
                double d2;
                int n4;
                double d3;
                double d4;
                double d5;
                double d6;
                long l9;
                long l10;
                long l11;
                long l12;
                long l13;
                block32: {
                    block31: {
                        double d7;
                        int n5;
                        double d8;
                        long l14;
                        long l15;
                        long l16;
                        block30: {
                            double d9;
                            int n6;
                            double d10;
                            double d11;
                            double d12;
                            double d13;
                            FloatState5 floatState5;
                            double d14;
                            int n7;
                            double d15;
                            double d16;
                            double d17;
                            double d18;
                            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                            n3 = (Integer)objectArray[1];
                            n2 = (Integer)objectArray[2];
                            l8 = (Long)objectArray[3];
                            float f = ((Float)objectArray[4]).floatValue();
                            long l17 = l8;
                            l16 = l17 ^ 0x4F326EE050EAL;
                            l7 = l17 ^ 0x7CC4D7FB980L;
                            l6 = l17 ^ 0x465F210FEFBFL;
                            l5 = l17 ^ 0x2E8ACB8F492EL;
                            long l18 = l17 ^ 0x2681D3380906L;
                            long l19 = l17 ^ 0x551E3F764941L;
                            l4 = l17 ^ 0x10578107017L;
                            long l20 = l17 ^ 0x3EC8A7D10952L;
                            l13 = l17 ^ 0x133049FA9D87L;
                            l3 = l17 ^ 0x574CC2314908L;
                            l12 = l17 ^ 0x50A30B00042AL;
                            long l21 = l17 ^ 0x7B5EB17725E0L;
                            l15 = l17 ^ 0x1991B774FED2L;
                            l2 = l17 ^ 0x2F68ECF0F4DBL;
                            l = l17 ^ 0x1F417CCFDF6DL;
                            l14 = l17 ^ 0x504FBD5D2AFCL;
                            l11 = l17 ^ 0x26E48448FAC2L;
                            l10 = l17 ^ 0xD53C62741F8L;
                            l9 = l17 ^ 0x96E6D45D397L;
                            FloatState5.c(new Object[0]);
                            CallSite callSite = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l8);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l18;
                            objectArray3[0] = GuiHelper4.a * 0.5;
                            ClientAccessor23.a(objectArray2).k(objectArray3);
                            CallSite callSite2 = callSite;
                            
                            Object[] objectArray4 = new Object[2];
                            objectArray4[1] = l19;
                            objectArray4[0] = GuiHelper4.a * 0.4;
                            LongState10.b(objectArray4);
                            d18 = this.b;
                            d17 = this.c;
                            d16 = this.d;
                            d15 = this.e;
                            n7 = 15;
                            d14 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                        
                            
                            Object[] objectArray5 = new Object[8];
                            objectArray5[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l8);
                            objectArray5[6] = l12;
                            objectArray5[5] = d14;
                            objectArray5[4] = n7;
                            objectArray5[3] = d15;
                            objectArray5[2] = d16;
                            objectArray5[1] = d17;
                            objectArray5[0] = d18;
                            FloatState5.n(objectArray5);
                        
                            {
                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l8) == false) break block30;
                                floatState5 = ClickGuiScreen.j.b;
                                d13 = this.b;
                                d12 = this.c;
                                d11 = this.d;
                                d10 = this.e;
                                n6 = 15;
                                d9 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) != false ? GuiHelper4.a * 6.0 : 0.0;
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l21;
                            float f2 = 1.0f;
                            IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray6);
                            double d19 = d9;
                            int n8 = n6;
                            double d20 = d10;
                            double d21 = d11;
                            Object[] objectArray7 = new Object[9];
                            objectArray7[8] = Float.valueOf(f2);
                            objectArray7[7] = intState5;
                            objectArray7[6] = d19;
                            objectArray7[5] = n8;
                            objectArray7[4] = d20;
                            objectArray7[3] = d21;
                            objectArray7[2] = l20;
                            objectArray7[1] = d12;
                            objectArray7[0] = d13;
                            floatState5.o(objectArray7);
                        }
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l;
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = this.a;
                        objectArray10[0] = l15;
                        Object[] objectArray11 = new Object[5];
                        objectArray11[4] = l14;
                        objectArray11[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l8);
                        objectArray11[2] = this.c + GuiHelper4.a * 6.0;
                        objectArray11[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray9).f(objectArray10) * 0.5;
                        objectArray11[0] = this.a;
                        ClientAccessor23.a(objectArray8).j(objectArray11);
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l;
                        Object[] objectArray13 = new Object[1];
                        objectArray13[0] = l16;
                        this.g = this.c + GuiHelper4.a * 12.0 + ClientAccessor23.a(objectArray12).h(objectArray13);
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l;
                        Object[] objectArray15 = new Object[1];
                        objectArray15[0] = l16;
                        double d22 = this.e - ClientAccessor23.a(objectArray14).h(objectArray15) * 2.0 - GuiHelper4.a * 30.0;
                        
                        AddPopup3 addPopup3 = this;
                        d8 = d22;
                        n5 = this.m;
                    
                        {
                            d7 = n5 > 0 ? (double)this.m * ((double)ZkmStringPool.a("r", (Object)new Object[0], (long)-7193868524659193394L, (long)l8) * GuiHelper4.a) + GuiHelper4.a * 6.0 * (double)this.m : 0.0;
                        }
                        
                        addPopup3.h = d8 - d7;
                        this.i = (this.h - GuiHelper4.a * 34.0) / 12.0;
                        d6 = this.b + GuiHelper4.a * 12.0;
                        d5 = this.g;
                        d4 = this.d - GuiHelper4.a * 24.0;
                        d3 = this.h;
                        n4 = 15;
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l8) == false) break block31;
                        d2 = GuiHelper4.a * 6.0;
                        break block32;
                    
                    }
                    d2 = 0.0;
                }
                Object[] objectArray16 = new Object[8];
                objectArray16[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-6934048175616649124L, (long)l8);
                objectArray16[6] = l12;
                objectArray16[5] = d2;
                objectArray16[4] = n4;
                objectArray16[3] = d3;
                objectArray16[2] = d4;
                objectArray16[1] = d5;
                objectArray16[0] = d6;
                FloatState5.n(objectArray16);
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l13;
                this.f(objectArray17);
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l10;
                n = this.a(objectArray18);
                for (int i = 0; i < Math.min(n, 12); ++i) {
                    d = this.g + (double)i * (this.i + GuiHelper4.a * 2.0) + GuiHelper4.a * 6.0;
                    
                    Object[] objectArray19 = new Object[7];
                    objectArray19[6] = this.i;
                    objectArray19[5] = this.d - GuiHelper4.a * 36.0;
                    objectArray19[4] = l9;
                    objectArray19[3] = d;
                    objectArray19[2] = this.b + GuiHelper4.a * 18.0;
                    objectArray19[1] = i + this.j;
                    objectArray19[0] = guiGraphicsExtractor;
                    this.p(objectArray19);
                    continue;
                
                }
                
                if (this.m <= 0) break block33;
            
                double d23 = this.g + this.h + GuiHelper4.a * 6.0;
                Object[] objectArray20 = new Object[4];
                objectArray20[3] = l11;
                objectArray20[2] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-7193868524659193394L, (long)l8) * GuiHelper4.a;
                objectArray20[1] = d23;
                objectArray20[0] = guiGraphicsExtractor;
                this.s(objectArray20);
            }
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = n2;
            objectArray21[1] = n3;
            objectArray21[0] = l7;
            this.h(objectArray21);
            Object[] objectArray22 = new Object[1];
            objectArray22[0] = l3;
            FloatState5.d(objectArray22);
            Object[] objectArray23 = new Object[1];
            objectArray23[0] = l;
            Object[] objectArray24 = new Object[1];
            objectArray24[0] = l5;
            ClientAccessor23.a(objectArray23).n(objectArray24);
            Object[] objectArray25 = new Object[1];
            objectArray25[0] = l4;
            LongState10.d(objectArray25);
            for (int i = 0; i < Math.min(n, 12); ++i) {
                d = this.g + (double)i * (this.i + GuiHelper4.a * 2.0) + GuiHelper4.a * 6.0;
                
                Object[] objectArray26 = new Object[7];
                objectArray26[6] = this.i;
                objectArray26[5] = l2;
                objectArray26[4] = this.d - GuiHelper4.a * 36.0;
                objectArray26[3] = d;
                objectArray26[2] = this.b + GuiHelper4.a * 18.0;
                objectArray26[1] = i + this.j;
                objectArray26[0] = guiGraphicsExtractor;
                this.q(objectArray26);
                continue;
            
            }
            Object[] objectArray27 = new Object[2];
            objectArray27[1] = guiGraphicsExtractor;
            objectArray27[0] = l6;
            this.i(objectArray27);
            
            runnable = this.n;
        
            {
                if (runnable == null) break block34;
            }
            this.n.run();
            this.n = null;
        }
    }

    public void g(Object[] objectArray) {
        Runnable runnable = (Runnable)objectArray[0];
        this.n = runnable;
    }

    /*
     * Exception decompiling
     */
    private void h(Object[] var1_1) {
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

    /*
     * Exception decompiling
     */
    private void i(Object[] var1_1) {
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

    public void j(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        int n2;
        double d7;
        double d8;
        double d9;
        double d10;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x1C6224A18E3CL;
        long l4 = l2 ^ 0x3F34141DAFCL;
        long l5 = l2 ^ 0x4AC1FD352004L;
        long l6 = l2 ^ 0x4C11368E01BBL;
        long l7 = l2 ^ 0x31FF71CF42AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l5;
        double d11 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        double d12 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
        double d13 = this.c + this.e - d12 - GuiHelper4.a * 6.0;
        double d14 = this.b + this.d * 0.25 - d11 * 0.5;
        
        d10 = d14;
        d9 = d13;
        d8 = d11;
        d7 = d12;
        n2 = 15;
        d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray8[6] = l4;
        objectArray8[5] = d6;
        objectArray8[4] = n2;
        objectArray8[3] = d7;
        objectArray8[2] = d8;
        objectArray8[1] = d9;
        objectArray8[0] = d10;
        FloatState5.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add";
        objectArray11[0] = l5;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l6;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l3;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l7;
        objectArray14[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray14[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d14 + d11 * 0.5 - ClientAccessor23.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add";
        ClientAccessor23.a(objectArray9).j(objectArray14);
        double d15 = this.b + this.d * 0.75 - d11 * 0.5;
        
        d5 = d15;
        d4 = d13;
        d3 = d11;
        d2 = d12;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)4627085698171708097L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)4761026094717250809L, (long)l);
        objectArray15[6] = l4;
        objectArray15[5] = d;
        objectArray15[4] = n;
        objectArray15[3] = d2;
        objectArray15[2] = d3;
        objectArray15[1] = d4;
        objectArray15[0] = d5;
        FloatState5.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l6;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l6;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Close";
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l7;
        objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)4899286209370339124L, (long)l);
        objectArray21[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d15 + d11 * 0.5 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Close";
        ClientAccessor23.a(objectArray16).j(objectArray21);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        CallSite callSite;
        double d4;
        double d5;
        double d6;
        long l;
        long l2;
        long l3;
        double d7;
        double d8;
        block10: {
            block11: {
                d8 = (Double)objectArray[0];
                d7 = (Double)objectArray[1];
                l3 = (Long)objectArray[2];
                long l4 = l3;
                long l5 = l4 ^ 0x4DE65F0EF8D8L;
                l2 = l4 ^ 0x1191DA4FC6DL;
                long l6 = l4 ^ 0x1B45869A56E0L;
                long l7 = l4 ^ 0x1D954D21775FL;
                long l8 = l4 ^ 0x7911A8EB0BA0L;
                l = l4 ^ 0x35A1CA32E0EFL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Add";
                objectArray3[0] = l6;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l7;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Close";
                objectArray5[0] = l6;
                d6 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l7;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l5;
                d5 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
                d4 = this.c + this.e - d5 - GuiHelper4.a * 6.0;
                double d9 = this.b + this.d * 0.25 - d6 * 0.5;
                callSite = ZkmStringPool.a("r", (long)3754200168118834905L, (long)l3);
                
                d3 = d8;
                d2 = d7;
                d = d9;
                if (callSite == false) break block10;
            
                {
                    Object[] objectArray8 = new Object[7];
                    objectArray8[6] = d5;
                    objectArray8[5] = d6;
                    objectArray8[4] = l2;
                    objectArray8[3] = d4;
                    objectArray8[2] = d;
                    objectArray8[1] = d2;
                    objectArray8[0] = d3;
                    if (!AddPopup3.e(objectArray8)) break block11;
                }
                AddPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l8;
                this.r(objectArray9);
                return;
            }
            d3 = this.b + this.d * 0.75;
            d2 = d6;
            d = 0.5;
        }
        double d10 = d3 - d2 * d;
        
        if (callSite == false) return;
    
        {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = d5;
            objectArray10[5] = d6;
            objectArray10[4] = l2;
            objectArray10[3] = d4;
            objectArray10[2] = d10;
            objectArray10[1] = d7;
            objectArray10[0] = d8;
            if (!AddPopup3.e(objectArray10)) return;
        }
        AddPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l;
        objectArray11[0] = null;
        ClickGuiScreen.j.a(objectArray11);
    }

    private void l(Object[] objectArray) {
        double d;
        double d2;
        Object object;
        double d3;
        double d4;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block5: {
            long l7;
            block6: {
                double d5;
                int n;
                double d6;
                double d7;
                double d8;
                double d9;
                l6 = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                long l8 = l6 = B ^ l6;
                l5 = l8 ^ 0x1C1DF89CC13FL;
                l4 = l8 ^ 0x463544DD8DDL;
                long l9 = l8 ^ 0x38C9D7C95FFL;
                long l10 = l8 ^ 0x4ABE21086F07L;
                l3 = l8 ^ 0x7DA55DF3D8FBL;
                l2 = l8 ^ 0x4C6EEAB34EB8L;
                l = l8 ^ 0x3602B21BB29L;
                long l11 = l8 ^ 0x75AE454498D3L;
                FloatState5.c(new Object[0]);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l11;
                objectArray3[0] = GuiHelper4.a * 0.5;
                ClientAccessor23.a(objectArray2).k(objectArray3);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l2;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Add";
                objectArray5[0] = l10;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "Close";
                objectArray7[0] = l10;
                double d10 = Math.max(ClientAccessor23.a(objectArray4).f(objectArray5), ClientAccessor23.a(objectArray6).f(objectArray7)) + GuiHelper4.a * 6.0;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l2;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l5;
                d4 = ClientAccessor23.a(objectArray8).h(objectArray9) + GuiHelper4.a * 6.0;
                CallSite callSite = ZkmStringPool.a("r", (long)953158422685670733L, (long)l6);
                d3 = this.c + this.e - d4 - GuiHelper4.a * 6.0;
                double d11 = this.b + GuiHelper4.a * 12.0;
                double d12 = this.d - d10 * 2.0 - GuiHelper4.a * 36.0;
                
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = d4;
                objectArray10[2] = d12;
                objectArray10[1] = d3;
                objectArray10[0] = d11;
                ClientComponent78.a(objectArray10);
                d9 = d11;
                d8 = d3;
                d7 = d12;
                d6 = d4;
                n = 15;
                d5 = ZkmStringPool.a("r", (Object)new Object[0], (long)1095981725234621890L, (long)l6) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                Object[] objectArray11 = new Object[8];
                objectArray11[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1013341542998346121L, (long)l6);
                objectArray11[6] = l9;
                objectArray11[5] = d5;
                objectArray11[4] = n;
                objectArray11[3] = d6;
                objectArray11[2] = d7;
                objectArray11[1] = d8;
                objectArray11[0] = d9;
                FloatState5.n(objectArray11);
                object = this.p + "|";
                d2 = d11 + GuiHelper4.a * 4.0;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l2;
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = object;
                objectArray13[0] = l10;
                double d13 = ClientAccessor23.a(objectArray12).f(objectArray13);
                
                double d14 = d13 - (d12 - GuiHelper4.a * 4.0);
                d = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                if (callSite != false) break block5;
                if (d <= 0) break block6;
            
                double d15 = d13 - (d12 - GuiHelper4.a * 4.0);
                d2 -= d15;
            }
            d = (l7 = System.currentTimeMillis() % 1000L - 500L) == 0L ? 0 : (l7 < 0L ? -1 : 1);
        }
        if (d >= 0) {
            object = ((String)object).substring(0, ((String)object).length() - 1);
        }
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l2;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l2;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l5;
        Object[] objectArray17 = new Object[5];
        objectArray17[4] = l;
        objectArray17[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)936399792072849463L, (long)l6);
        objectArray17[2] = d3 + d4 * 0.5 - ClientAccessor23.a(objectArray15).h(objectArray16) * 0.5;
        objectArray17[1] = d2;
        objectArray17[0] = object;
        ClientAccessor23.a(objectArray14).j(objectArray17);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l4;
        FloatState5.d(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l2;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        ClientAccessor23.a(objectArray19).n(objectArray20);
        ClientComponent78.b(new Object[0]);
    }

    private void m(Object[] objectArray) {
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        int n2;
        double d7;
        double d8;
        double d9;
        double d10;
        ((Integer)objectArray[0]).intValue();
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        long l2 = l = B ^ l;
        long l3 = l2 ^ 0x23C728EDDE1FL;
        long l4 = l2 ^ 0x3C564D0D8ADFL;
        long l5 = l2 ^ 0x7564F1797027L;
        long l6 = l2 ^ 0x73B43AC25198L;
        long l7 = l2 ^ 0x3CBAFB50A409L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "Add";
        objectArray3[0] = l5;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = "Close";
        objectArray5[0] = l5;
        double d11 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        double d12 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
        double d13 = this.c + this.e - d12 - GuiHelper4.a * 6.0;
        double d14 = this.b + GuiHelper4.a * 12.0;
        double d15 = this.d - d11 * 2.0 - GuiHelper4.a * 36.0;
        double d16 = d14 + d15 + GuiHelper4.a * 6.0;
        
        d10 = d16;
        d9 = d13;
        d8 = d11;
        d7 = d12;
        n2 = 15;
        d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)1158984522379621090L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray8 = new Object[8];
        objectArray8[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1311022098766953690L, (long)l);
        objectArray8[6] = l4;
        objectArray8[5] = d6;
        objectArray8[4] = n2;
        objectArray8[3] = d7;
        objectArray8[2] = d8;
        objectArray8[1] = d9;
        objectArray8[0] = d10;
        FloatState5.n(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = "Add";
        objectArray11[0] = l5;
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l6;
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l3;
        Object[] objectArray14 = new Object[5];
        objectArray14[4] = l7;
        objectArray14[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1431860443222206231L, (long)l);
        objectArray14[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray12).h(objectArray13) * 0.5;
        objectArray14[1] = d16 + d11 * 0.5 - ClientAccessor23.a(objectArray10).f(objectArray11) * 0.5;
        objectArray14[0] = "Add";
        ClientAccessor23.a(objectArray9).j(objectArray14);
        double d17 = d16 + d11 + GuiHelper4.a * 6.0;
        
        d5 = d17;
        d4 = d13;
        d3 = d11;
        d2 = d12;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)1158984522379621090L, (long)l) != false ? GuiHelper4.a * 6.0 : 0.0;
    
        Object[] objectArray15 = new Object[8];
        objectArray15[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)1311022098766953690L, (long)l);
        objectArray15[6] = l4;
        objectArray15[5] = d;
        objectArray15[4] = n;
        objectArray15[3] = d2;
        objectArray15[2] = d3;
        objectArray15[1] = d4;
        objectArray15[0] = d5;
        FloatState5.n(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l6;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l6;
        Object[] objectArray18 = new Object[2];
        objectArray18[1] = "Close";
        objectArray18[0] = l5;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l6;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l3;
        Object[] objectArray21 = new Object[5];
        objectArray21[4] = l7;
        objectArray21[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1431860443222206231L, (long)l);
        objectArray21[2] = d13 + d12 * 0.5 - ClientAccessor23.a(objectArray19).h(objectArray20) * 0.5;
        objectArray21[1] = d17 + d11 * 0.5 - ClientAccessor23.a(objectArray17).f(objectArray18) * 0.5;
        objectArray21[0] = "Close";
        ClientAccessor23.a(objectArray16).j(objectArray21);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void n(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        CallSite callSite;
        double d5;
        double d6;
        long l;
        long l2;
        long l3;
        double d7;
        double d8;
        block10: {
            double d9;
            block11: {
                d8 = (Double)objectArray[0];
                d7 = (Double)objectArray[1];
                l3 = (Long)objectArray[2];
                long l4 = l3 = B ^ l3;
                long l5 = l4 ^ 0x41F4F31609ADL;
                l2 = l4 ^ 0xD0BB1BC0D18L;
                long l6 = l4 ^ 0x17572A82A795L;
                long l7 = l4 ^ 0x1187E139862AL;
                long l8 = l4 ^ 0x750304F3FAD5L;
                l = l4 ^ 0x39B3662A119AL;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = "Add";
                objectArray3[0] = l6;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l7;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Close";
                objectArray5[0] = l6;
                d6 = Math.max(ClientAccessor23.a(objectArray2).f(objectArray3), ClientAccessor23.a(objectArray4).f(objectArray5)) + GuiHelper4.a * 6.0;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l7;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l5;
                d5 = ClientAccessor23.a(objectArray6).h(objectArray7) + GuiHelper4.a * 6.0;
                callSite = ZkmStringPool.a("r", (long)-4220834669572675668L, (long)l3);
                d4 = this.c + this.e - d5 - GuiHelper4.a * 6.0;
                double d10 = this.b + GuiHelper4.a * 12.0;
                double d11 = this.d - d6 * 2.0 - GuiHelper4.a * 36.0;
                d9 = d10 + d11 + GuiHelper4.a * 6.0;
                
                d3 = d8;
                d2 = d7;
                d = d9;
                if (callSite == false) break block10;
            
                {
                    Object[] objectArray8 = new Object[7];
                    objectArray8[6] = d5;
                    objectArray8[5] = d6;
                    objectArray8[4] = l2;
                    objectArray8[3] = d4;
                    objectArray8[2] = d;
                    objectArray8[1] = d2;
                    objectArray8[0] = d3;
                    if (!AddPopup3.e(objectArray8)) break block11;
                }
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l8;
                this.r(objectArray9);
                AddPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return;
            }
            d3 = d9 + d6;
            d2 = GuiHelper4.a;
            d = 6.0;
        }
        double d12 = d3 + d2 * d;
        
        if (callSite == false) return;
    
        {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = d5;
            objectArray10[5] = d6;
            objectArray10[4] = l2;
            objectArray10[3] = d4;
            objectArray10[2] = d12;
            objectArray10[1] = d7;
            objectArray10[0] = d8;
            if (!AddPopup3.e(objectArray10)) return;
        }
        AddPopup3.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l;
        objectArray11[0] = null;
        ClickGuiScreen.j.a(objectArray11);
    }

    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            long l;
            int n;
            double d;
            double d2;
            block3: {
                d2 = (Double)objectArray[0];
                long l2 = (Long)objectArray[1];
                d = (Double)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x33D12717C883L;
                long l5 = l3 ^ 0x7E4DC576387EL;
                l = l3 ^ 0L;
                long l6 = l3 ^ 0x530A22B3250FL;
                long l7 = l3 ^ 0x62C195F3B34CL;
                long l8 = l3 ^ 0x5CC345685BF6L;
                long l9 = l3 ^ 0x7C85912C1C36L;
                long l10 = l3 ^ 0x49FED94F0164L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.e;
                objectArray2[5] = this.d;
                objectArray2[4] = l5;
                objectArray2[3] = this.c;
                objectArray2[2] = this.b;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl = AddPopup3.e(objectArray2);
                if (callSite == false) break block2;
                if (!bl) break block3;
            
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l7;
                ClientAccessor23 clientAccessor23 = ClientAccessor23.a(objectArray3);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = l10;
                objectArray4[1] = true;
                objectArray4[0] = GuiHelper4.a * 0.5;
                clientAccessor23.j(objectArray4);
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = GuiHelper4.a * 0.4;
                objectArray5[0] = l4;
                LongState10.c(objectArray5);
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = n;
                objectArray6[2] = d;
                objectArray6[1] = d2;
                objectArray6[0] = l8;
                this.o(objectArray6);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l6;
                clientAccessor23.n(objectArray7);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l9;
                LongState10.d(objectArray8);
                return true;
            }
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = n;
            objectArray9[2] = d;
            objectArray9[1] = l;
            objectArray9[0] = d2;
            bl = super.a(objectArray9);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    public void o(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    public boolean c(Object[] objectArray) {
        boolean bl;
        block5: {
            long l;
            double d;
            double d2;
            double d3;
            block6: {
                d3 = (Double)objectArray[0];
                long l2 = (Long)objectArray[1];
                d2 = (Double)objectArray[2];
                d = (Double)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x10EB98212FDAL;
                l = l3 ^ 0L;
                long l5 = l3 ^ 0x1E75724C3A7DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1771589758769809635L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.h;
                objectArray2[5] = this.d - GuiHelper4.a * 24.0;
                objectArray2[4] = l4;
                objectArray2[3] = this.g;
                objectArray2[2] = this.b + GuiHelper4.a * 12.0;
                objectArray2[1] = d2;
                objectArray2[0] = d3;
                bl = AddPopup3.e(objectArray2);
                if (callSite != false) break block5;
            
                {
                    if (!bl) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                this.j = (int)Mth.clamp((double)((double)this.j - d), (double)0.0, (double)Mth.clamp((int)(this.a(objectArray3) - 12), (int)0, (int)this.a(objectArray4)));
                return true;
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = d;
            objectArray5[2] = d2;
            objectArray5[1] = l;
            objectArray5[0] = d3;
            bl = super.c(objectArray5);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        boolean bl;
        block5: {
            long l;
            int n;
            int n2;
            int n3;
            block6: {
                long l2 = (Long)objectArray[0];
                n3 = (Integer)objectArray[1];
                n2 = (Integer)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x7E09F840DFD3L;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5432875402791823782L, (long)l2);
                
                bl = this.o;
                if (callSite == false) break block5;
            
                {
                    if (!bl) break block6;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = n;
                objectArray2[2] = n2;
                objectArray2[1] = l4;
                objectArray2[0] = n3;
                return this.f(objectArray2);
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = n2;
            objectArray3[1] = n3;
            objectArray3[0] = l;
            bl = super.d(objectArray3);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        long l;
        block22: {
            int n3;
            block23: {
                long l2;
                block20: {
                    block21: {
                        n3 = (Integer)objectArray[0];
                        l = (Long)objectArray[1];
                        ((Integer)objectArray[2]).intValue();
                        ((Integer)objectArray[3]).intValue();
                        l2 = (l = B ^ l) ^ 0x21D8386EAD85L;
                        callSite = ZkmStringPool.a("r", (long)-7909233677267439364L, (long)l);
                        
                        n2 = this.o;
                        if (callSite == false) break block20;
                    
                        {
                            if (n2 != 0) break block21;
                            return false;
                        }
                    }
                    n2 = n3;
                }
                
                n = 257;
                if (callSite == false) break block22;
            
                {
                    if (n2 != n) break block23;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                this.r(objectArray2);
                this.p = "";
                return true;
            }
            
            n2 = n3;
            n = 259;
        
        }
        
        if (n2 != n) return 0 != 0;
    
        {
            int n4 = this.p.length();
            if (callSite == false) return n4 != 0;
            if (n4 <= 0) return 0 != 0;
        }
        this.p = this.p.substring(0, this.p.length() - 1);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(Object[] var1_1) {
        block56: {
            block54: {
                block55: {
                    block52: {
                        block53: {
                            block50: {
                                block51: {
                                    block49: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = ((Integer)var1_1[1]).intValue();
                                        var5_4 = ZkmStringPool.a("r", (long)-511857635420825051L, (long)var2_2);
                                        
                                        v0 = this.o;
                                        if (var5_4 == false) break block49;
                                        if (v0 == 0) {
                                            return;
                                        }
                                    
                                        v0 = this.p.length();
                                    }
                                    
                                    v2 = 18;
                                    if (var5_4 == false) break block50;
                                
                                    {
                                        if (v0 >= v2) break block51;
                                        if (var4_3 < 'a') break block51;
                                    }
                                    if (var4_3 <= 'z') ** GOTO lbl97
                                }
                                v0 = var4_3;
                                v2 = 65;
                            }
                            
                            if (var5_4 == false) break block52;
                        
                            {
                                if (v0 < v2) break block53;
                                if (var4_3 <= 'Z') ** GOTO lbl97
                            }
                        }
                        v0 = var4_3;
                        v2 = 48;
                    }
                    
                    if (var5_4 == false) break block54;
                
                    {
                        if (v0 < v2) break block55;
                        if (var4_3 <= '9') ** GOTO lbl97
                    }
                }
                v0 = var4_3;
                v2 = 95;
            }
            
            if (var5_4 == false) break block56;
        
            {
                if (v0 == v2) ** GOTO lbl97
            }
            v0 = var4_3;
            v2 = 45;
        }
        
        if (v0 != v2) return;
lbl97:
        // 5 sources

        this.p = this.p + var4_3;
        return;
    
    }

    public abstract int a(Object[] var1);

    public abstract void p(Object[] var1);

    public void q(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[4];
        ((Long)objectArray[5]).longValue();
        double d4 = (Double)objectArray[6];
    }

    public abstract boolean g(Object[] var1);

    public abstract void r(Object[] var1);

    public void s(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        ((Long)objectArray[3]).longValue();
    }

    static {
        long l = B ^ 0x1FFE89D325B1L;
        E = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-2628449715647318943L, (long)l);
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

