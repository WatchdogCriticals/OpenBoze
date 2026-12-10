/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.components;

import dev.boze.api.addon.AddonModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LeftCenterMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.SettingElement10;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.DoubleState3;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement5
extends GuiHelper4
implements MinecraftAccessor {
    private final double i;
    private final double j;
    private final ArrayList k;
    private boolean m;
    private SettingElement10 n;
    private double o;
    private long p;
    private double q;
    private double r;
    private final double s;
    private final double t;
    private final DoubleState3 u;
    private static final long v = 127309122313774L;
    private static final Map y = new HashMap(13);

    public SettingElement5(String string, long l, List list, DoubleState3 doubleState3, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4, double d5, double d6) {
        long l2 = (l = v ^ l) ^ 0xD942239767BL;
        CallSite callSite = ZkmStringPool.a("r", (long)-1673429781857796266L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)Gui.c(new Object[0]);
        super(string, guiHelper4, doubleState3.c ? d : d3, doubleState3.c ? d2 : d4, d5, SettingElement5.a(objectArray));
        this.k = new ArrayList();
        this.m = false;
        this.n = null;
        this.u = doubleState3;
        this.s = d;
        this.t = d2;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l);
        this.i = SettingElement5.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l) + 2);
        this.j = SettingElement5.a(objectArray3);
        this.q = d6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-1529993435427275738L, (long)l);
        double d7 = SettingElement5.a(objectArray4);
        for (AddonModule addonModule : list) {
            SettingElement10 settingElement10 = new SettingElement10(addonModule, (GuiHelper4)this, d3 + (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-1559874881042049348L, (long)l) * a, l2, d7, d5 - (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-1559874881042049348L, (long)l) * a * 2.0);
            this.k.add(settingElement10);
            d7 += settingElement10.g;
            if (callSite != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [127[CATCHBLOCK], 126[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    public boolean a(Object[] objectArray) {
        long l;
        int n;
        double d;
        double d2;
        block73: {
            double d3;
            long l2;
            long l3;
            long l4;
            block70: {
                block71: {
                    long l5;
                    block72: {
                        boolean bl;
                        double d4;
                        boolean bl2;
                        SettingElement5 settingElement5;
                        d2 = (Double)objectArray[0];
                        d = (Double)objectArray[1];
                        l4 = (Long)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l6 = l4;
                        long l7 = l6 ^ 0x68C240DA3935L;
                        long l8 = l6 ^ 0x72D35DBB147L;
                        l3 = l6 ^ 0x3742646E01E3L;
                        l2 = l6 ^ 0x7AF7606A4840L;
                        l5 = l6 ^ 0x2796F6E1ED80L;
                        l = l6 ^ 0L;
                        long l9 = l6 ^ 0x1EA9891AE9B5L;
                        CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l4);
                        
                        settingElement5 = this;
                    
                        {
                            d3 = settingElement5.u.e || System.currentTimeMillis() - this.p < (long)Gui.x.aZ.a(new Object[0]).intValue() ? this.j : this.i;
                        }
                        
                        Object[] objectArray2 = new Object[7];
                        objectArray2[6] = d3;
                        objectArray2[5] = this.f;
                        objectArray2[4] = l2;
                        objectArray2[3] = this.e;
                        objectArray2[2] = this.d;
                        objectArray2[1] = d;
                        objectArray2[0] = d2;
                        bl2 = SettingElement5.f(objectArray2);
                    
                        {
                            if (!bl2) break block70;
                            if (n != 0) break block71;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = 0.4;
                        objectArray3[0] = l7;
                        LongState10.c(objectArray3);
                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)276663557248995426L, (long)l4) == LeftCenterMode.Right) {
                            d4 = this.d + a * 6.0;
                        } else {
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l9;
                            d4 = this.d + this.f - a * 6.0 - GuiIcon.LOCK.a(objectArray4);
                        }
                        double d5 = d4;
                        
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l8;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l9;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l8;
                        Object[] objectArray8 = new Object[7];
                        objectArray8[6] = LongState10.a(objectArray7);
                        objectArray8[5] = GuiIcon.LOCK.a(objectArray6);
                        objectArray8[4] = l2;
                        objectArray8[3] = this.e + d3 / 2.0 - LongState10.a(objectArray5) / 2.0;
                        objectArray8[2] = d5;
                        objectArray8[1] = d;
                        objectArray8[0] = d2;
                        bl = SettingElement5.f(objectArray8);
                    
                        {
                            if (!bl) break block72;
                            this.u.c = !this.u.c;
                        }
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l5;
                        LongState10.d(objectArray9);
                        return true;
                    }
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l5;
                    LongState10.d(objectArray10);
                    
                    
                    if (this.u.c) return true;
                
                    this.m = true;
                    return true;
                
                }
                
                
                if (n != 1) break block73;
            
            
                {
                    this.u.e = !this.u.e;
                }
                this.p = System.currentTimeMillis();
                return true;
            }
            
            
            if (!this.u.e) break block73;
        
        
            {
                Object[] objectArray11 = new Object[7];
                objectArray11[6] = this.o;
                objectArray11[5] = this.f;
                objectArray11[4] = l2;
                objectArray11[3] = this.e + d3;
                objectArray11[2] = this.d;
                objectArray11[1] = d;
                objectArray11[0] = d2;
                if (!SettingElement5.f(objectArray11)) break block73;
            }
            for (GuiHelper4 guiHelper4 : this.k) {
                block74: {
                    SettingElement10 settingElement10;
                    
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = guiHelper4;
                    objectArray12[0] = l3;
                    if (ClickGuiScreen.j.a(objectArray12)) {
                        continue;
                    }
                
                    
                    settingElement10 = this.n;
                
                    {
                        if (settingElement10 == null) break block74;
                        if (guiHelper4 != this.n) continue;
                    }
                }
                
                Object[] objectArray13 = new Object[4];
                objectArray13[3] = n;
                objectArray13[2] = l;
                objectArray13[1] = d;
                objectArray13[0] = d2;
                if (!guiHelper4.a(objectArray13)) continue;
                return true;
            
            }
        }
        Object[] objectArray14 = new Object[4];
        objectArray14[3] = n;
        objectArray14[2] = l;
        objectArray14[1] = d;
        objectArray14[0] = d2;
        return super.a(objectArray14);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void b(Object[] objectArray) {
        SettingElement5 settingElement5;
        CallSite callSite;
        long l;
        long l2;
        int n;
        long l3;
        double d;
        double d2;
        block12: {
            block13: {
                d2 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                l3 = (Long)objectArray[2];
                n = (Integer)objectArray[3];
                long l4 = l3;
                l2 = l4 ^ 0xC5E3959DEEDL;
                l = l4 ^ 0L;
                this.m = false;
                callSite = ZkmStringPool.a("r", (long)-2468597421543372243L, (long)l3);
                
                settingElement5 = this;
                if (callSite == null) break block12;
            
                if (settingElement5.u.e) break block13;
                return;
            }
            settingElement5 = this;
        }
        for (GuiHelper4 guiHelper4 : settingElement5.k) {
            block14: {
                
                if (callSite == null) break block14;
            
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = guiHelper4;
                objectArray2[0] = l2;
                if (ClickGuiScreen.j.a(objectArray2)) {
                    continue;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = l;
                objectArray3[1] = d;
                objectArray3[0] = d2;
                guiHelper4.b(objectArray3);
            }
            if (callSite != null) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] var1_1) {
        block32: {
            block31: {
                var9_2 = (Double)var1_1[0];
                var11_3 = (Double)var1_1[1];
                var2_4 = (Integer)var1_1[2];
                var3_5 = (Double)var1_1[3];
                var5_6 = (Double)var1_1[4];
                var7_7 = (Long)var1_1[5];
                v0 = var7_7;
                var13_8 = v0 ^ 121583904901534L;
                var15_9 = v0 ^ 0L;
                var17_10 = ZkmStringPool.a("r", (long)5390427718009085278L, (long)var7_7);
                
                v1 = this.m;
            
                {
                    if (!v1) break block31;
                    ** if (this.u.c) goto lbl32
                }
lbl-1000:
                // 1 sources

                {
                    this.d += var3_5;
                    this.e += var5_6;
                    return true;
                }
            }
            
            if (!this.u.e) break block32;
        
            for (GuiHelper4 var19_12 : this.k) {
                block33: {
                    
                    v7 = new Object[2];
                    v7[1] = var19_12;
                    v7[0] = var13_8;
                    if (ClickGuiScreen.j.a(v7)) {
                        continue;
                    }
                
                    
                    v9 = this.n;
                
                    {
                        if (v9 == null) break block33;
                        if (var19_12 != this.n) continue;
                    }
                }
                
                v14 = new Object[6];
                v14[5] = var15_9;
                v14[4] = var5_6;
                v14[3] = var3_5;
                v14[2] = var2_4;
                v14[1] = var11_3;
                v14[0] = var9_2;
                if (!var19_12.b(v14)) continue;
                return true;
            
            }
        }
        v16 = new Object[6];
        v16[5] = var15_9;
        v16[4] = var5_6;
        v16[3] = var3_5;
        v16[2] = var2_4;
        v16[1] = var11_3;
        v16[0] = var9_2;
        return super.b(v16);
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
        block28: {
            long l;
            double d;
            double d2;
            double d3;
            block29: {
                boolean bl2;
                double d4;
                CallSite callSite;
                long l2;
                long l3;
                block30: {
                    block27: {
                        SettingElement5 settingElement5;
                        block26: {
                            d3 = (Double)objectArray[0];
                            d2 = (Double)objectArray[1];
                            d = (Double)objectArray[2];
                            l3 = (Long)objectArray[3];
                            long l4 = l3;
                            l2 = l4 ^ 0x942F81CA6CBL;
                            l = l4 ^ 0L;
                            callSite = ZkmStringPool.a("r", (long)-1425231980257641560L, (long)l3);
                            
                            settingElement5 = this;
                            if (callSite == null) break block26;
                        
                            {
                                if (!settingElement5.u.e && System.currentTimeMillis() - this.p >= (long)Gui.x.aZ.a(new Object[0]).intValue()) break block27;
                            }
                            settingElement5 = this;
                        }
                        d4 = settingElement5.j;
                        break block30;
                    }
                    d4 = this.i;
                }
                double d5 = d4;
                
                bl = this.u.e;
                if (callSite == null) break block28;
            
                {
                    if (!bl) break block29;
                    Object[] objectArray2 = new Object[7];
                    objectArray2[6] = this.o;
                    objectArray2[5] = this.f;
                    objectArray2[4] = l2;
                    objectArray2[3] = this.e + d5;
                    objectArray2[2] = this.d;
                    objectArray2[1] = d2;
                    objectArray2[0] = d3;
                    bl2 = SettingElement5.f(objectArray2);
                }
                if (bl2 && this.r > this.o) {
                    this.q += d * (double)(-Gui.x.aY.a(new Object[0]).intValue());
                    this.q = Mth.clamp((double)this.q, (double)0.0, (double)(this.r - this.o));
                    return true;
                }
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l;
            objectArray3[2] = d;
            objectArray3[1] = d2;
            objectArray3[0] = d3;
            bl = super.c(objectArray3);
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
        long l;
        int n;
        int n2;
        int n3;
        block34: {
            long l2;
            long l3;
            block35: {
                boolean bl;
                boolean bl2;
                l3 = (Long)objectArray[0];
                n3 = (Integer)objectArray[1];
                n2 = (Integer)objectArray[2];
                n = (Integer)objectArray[3];
                long l4 = l3;
                l2 = l4 ^ 0x30E1B127DF36L;
                l = l4 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)l3);
                
                bl2 = this.u.e;
            
                {
                    if (!bl2) break block34;
                    bl = Gui.x.aU.a();
                }
                if (bl) {
                    
                    if (n3 != 256) break block35;
                
                    {
                        if (this.n == null) break block35;
                    }
                    this.n.o = false;
                    this.n = null;
                    return true;
                }
            }
            for (GuiHelper4 guiHelper4 : this.k) {
                block36: {
                    SettingElement10 settingElement10;
                    
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = guiHelper4;
                    objectArray2[0] = l2;
                    if (ClickGuiScreen.j.a(objectArray2)) {
                        continue;
                    }
                
                    
                    settingElement10 = this.n;
                
                    {
                        if (settingElement10 == null) break block36;
                        if (guiHelper4 != this.n) continue;
                    }
                }
                
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = n2;
                objectArray3[1] = n3;
                objectArray3[0] = l;
                if (!guiHelper4.d(objectArray3)) continue;
                return true;
            
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = n2;
        objectArray4[1] = n3;
        objectArray4[0] = l;
        return super.d(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean e(Object[] objectArray) {
        long l;
        int n;
        int n2;
        int n3;
        block19: {
            n3 = (Integer)objectArray[0];
            long l2 = (Long)objectArray[1];
            n2 = (Integer)objectArray[2];
            n = (Integer)objectArray[3];
            long l3 = l2;
            long l4 = l3 ^ 0x4E6837481604L;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)1537000223768281796L, (long)l2);
            
            if (!this.u.e) break block19;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                block20: {
                    SettingElement10 settingElement10;
                    
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = guiHelper4;
                    objectArray2[0] = l4;
                    if (ClickGuiScreen.j.a(objectArray2)) {
                        continue;
                    }
                
                    
                    settingElement10 = this.n;
                
                    {
                        if (settingElement10 == null) break block20;
                        if (guiHelper4 != this.n) continue;
                    }
                }
                
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = n2;
                objectArray3[1] = l;
                objectArray3[0] = n3;
                if (!guiHelper4.e(objectArray3)) continue;
                return true;
            
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n;
        objectArray4[2] = n2;
        objectArray4[1] = l;
        objectArray4[0] = n3;
        return super.e(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        SettingElement10 settingElement10;
        long l;
        long l2;
        double d;
        double d2;
        long l3;
        block41: {
            boolean bl;
            l3 = (Long)objectArray[0];
            d2 = (Double)objectArray[1];
            d = (Double)objectArray[2];
            long l4 = l3 = v ^ l3;
            l2 = l4 ^ 0x714696133876L;
            l = l4 ^ 0x3CF3921771D5L;
            CallSite callSite = ZkmStringPool.a("r", (long)4262299301297564854L, (long)l3);
            
            bl = this.u.e;
        
            {
                if (bl) break block41;
                long l5 = System.currentTimeMillis() - this.p - (long)Gui.x.aZ.a(new Object[0]).intValue();
                if ((l5 == 0L ? 0 : (l5 < 0L ? -1 : 1)) >= 0) return false;
            }
        }
        boolean bl = Gui.x.aT.a();
        if (bl) {
            for (GuiHelper4 guiHelper4 : this.k) {
                boolean bl2;
                GuiHelper4 guiHelper42;
                
                guiHelper42 = guiHelper4;
            
                {
                    bl2 = guiHelper42 instanceof SettingElement10;
                }
                if (!bl2) continue;
                settingElement10 = (SettingElement10)guiHelper4;
                
                
                if (!settingElement10.o) continue;
            
                this.n = settingElement10;
            
                
                break;
            
            }
        }
        Iterator iterator = this.k.iterator();
        while (iterator.hasNext()) {
            GuiHelper4 guiHelper4;
            block43: {
                block42: {
                    guiHelper4 = (GuiHelper4)iterator.next();
                    
                    if (this.n == null) break block42;
                
                    
                    if (guiHelper4 != this.n) {
                        continue;
                    }
                
                }
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = guiHelper4;
                objectArray2[0] = l2;
                if (ClickGuiScreen.j.a(objectArray2)) {
                    continue;
                }
            
                
                if (!(guiHelper4 instanceof SettingElement10)) break block43;
            
                settingElement10 = (SettingElement10)guiHelper4;
                
                if (!settingElement10.o) {
                    continue;
                }
            
            }
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = guiHelper4.g;
            objectArray3[5] = guiHelper4.f;
            objectArray3[4] = l;
            objectArray3[3] = guiHelper4.e;
            objectArray3[2] = guiHelper4.d;
            objectArray3[1] = d;
            objectArray3[0] = d2;
            if (SettingElement5.f(objectArray3)) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)4290906737431757194L, (long)l3);
        }
    }
}

