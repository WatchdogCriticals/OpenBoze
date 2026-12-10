/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.option.BindOption;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ModeOption;
import dev.boze.api.option.Option;
import dev.boze.api.option.PageOption;
import dev.boze.api.option.ParentOption;
import dev.boze.api.option.RangeSliderOption;
import dev.boze.api.option.SliderOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IconsBindMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.GuiHelper6;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.SettingElement1;
import dev.boze.client.gui.components.SettingElement11;
import dev.boze.client.gui.components.SettingElement12;
import dev.boze.client.gui.components.SettingElement13;
import dev.boze.client.gui.components.SettingElement14;
import dev.boze.client.gui.components.SettingElement15;
import dev.boze.client.gui.components.SettingElement2;
import dev.boze.client.gui.components.SettingElement3;
import dev.boze.client.gui.components.SettingElement4;
import dev.boze.client.gui.popups.BindPopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement10
extends GuiHelper4
implements MinecraftAccessor {
    public final AddonModule i;
    private final double j;
    private final ArrayList k;
    private final Map m;
    private final GuiHelper6[] n;
    public boolean o;
    public PageOption p;
    private boolean q;
    private LongState16 r;
    private double s;
    private double t;
    private double u;
    private double v;
    private double w;
    private double x;
    private static final long y = 101609667028654L;
    private static final Map C = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public SettingElement10(AddonModule var1_1, GuiHelper4 var2_2, double var3_3, long var5_4, double var7_5, double var9_6) {
        var5_4 = SettingElement10.y ^ var5_4;
        v0 = new Object[1];
        v0[0] = (double)Gui.d(new Object[0]);
        super(var1_1.getTitle(), var2_2, var3_3, var7_5, var9_6, SettingElement10.a(v0));
        this.k = new ArrayList<E>();
        this.m = new HashMap<K, V>();
        this.n = new GuiHelper6[3];
        this.p = null;
        this.q = false;
        this.r = new LongState16();
        this.i = var1_1;
        var11_7 = ZkmStringPool.a("r", (long)8652428115247427459L, (long)var5_4);
        v1 = new Object[1];
        v1[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8801396021445745677L, (long)var5_4);
        var12_8 = this.j = SettingElement10.a(v1);
        v2 = new Object[1];
        v2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
        var14_9 = new SettingElement14(var1_1, (GuiHelper4)this, var3_3, var12_8, var9_6, SettingElement10.a(v2));
        this.k.add(var14_9);
        v3 = new Object[1];
        v3[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
        var12_8 += SettingElement10.a(v3);
        for (Option var16_11 : var1_1.options) {
            var17_12 = SettingElement10.a * 3.0;
            var19_13 = var3_3 + var17_12;
            var21_14 = var9_6 - var17_12;
            
            
            v4 = var16_11 instanceof dev.boze.api.option.ToggleOption;
        
            if (v4) {
            }
            ** GOTO lbl58
        
            var23_15 = (dev.boze.api.option.ToggleOption)var16_11;
            v7 = new Object[1];
            v7[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement4(var23_15, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v7));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var23_15, var31_23 /* !! */ );
            v8 = new Object[1];
            v8[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v8);
            
            continue;
lbl58:
            // 1 sources

            v9 = var16_11 instanceof SliderOption;
        
            
            if (v9) {
            }
            ** GOTO lbl83
        
            var24_16 = (SliderOption)var16_11;
            v12 = new Object[1];
            v12[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4) + 4);
            var31_23 /* !! */  = new SettingElement3(var24_16, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v12));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var24_16, var31_23 /* !! */ );
            v13 = new Object[1];
            v13[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4) + 4);
            var12_8 += SettingElement10.a(v13);
            
            continue;
lbl83:
            // 1 sources

            v14 = var16_11 instanceof RangeSliderOption;
        
            
            if (v14) {
            }
            ** GOTO lbl108
        
            var25_17 = (RangeSliderOption)var16_11;
            v17 = new Object[1];
            v17[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4) + 4);
            var31_23 /* !! */  = new SettingElement2(var25_17, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v17));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var25_17, var31_23 /* !! */ );
            v18 = new Object[1];
            v18[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4) + 4);
            var12_8 += SettingElement10.a(v18);
            
            continue;
lbl108:
            // 1 sources

            v19 = var16_11 instanceof ModeOption;
        
            
            if (v19) {
            }
            ** GOTO lbl133
        
            var26_18 = (ModeOption)var16_11;
            v22 = new Object[1];
            v22[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement13(var26_18, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v22));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var26_18, var31_23 /* !! */ );
            v23 = new Object[1];
            v23[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v23);
            
            continue;
lbl133:
            // 1 sources

            v24 = var16_11 instanceof PageOption;
        
            
            if (v24) {
            }
            ** GOTO lbl158
        
            var27_19 = (PageOption)var16_11;
            v27 = new Object[1];
            v27[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement15(var27_19, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v27));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var27_19, var31_23 /* !! */ );
            v28 = new Object[1];
            v28[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v28);
            
            continue;
lbl158:
            // 1 sources

            v29 = var16_11 instanceof ParentOption;
        
            
            if (v29) {
            }
            ** GOTO lbl183
        
            var28_20 = (ParentOption)var16_11;
            v32 = new Object[1];
            v32[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement1(var28_20, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v32));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var28_20, var31_23 /* !! */ );
            v33 = new Object[1];
            v33[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v33);
            
            continue;
lbl183:
            // 1 sources

            v34 = var16_11 instanceof BindOption;
        
            
            if (v34) {
            }
            ** GOTO lbl-1000
        
            var29_21 = (BindOption)var16_11;
            
            if (!var29_21.name.equals("Bind")) {
            }
            ** GOTO lbl-1000
        
            v38 = new Object[1];
            v38[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement11(var29_21, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v38));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var29_21, var31_23 /* !! */ );
            v39 = new Object[1];
            v39[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v39);
            
            continue;
        
lbl-1000:
            // 2 sources

            {
                v42 = var16_11 instanceof ColorOption;
            }
            if (!v42) continue;
            var30_22 = (ColorOption)var16_11;
            v43 = new Object[1];
            v43[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var31_23 /* !! */  = new SettingElement12(var30_22, (GuiHelper4)this, var19_13, var12_8, var21_14, SettingElement10.a(v43));
            this.k.add(var31_23 /* !! */ );
            this.m.put(var30_22, var31_23 /* !! */ );
            v44 = new Object[1];
            v44[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)8871384282351775481L, (long)var5_4);
            var12_8 += SettingElement10.a(v44);
        }
        var32_24 = var1_1;
        this.n[0] = new GuiHelper6(GuiIcon.POWER, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$0(dev.boze.api.addon.AddonModule ), ()V)((AddonModule)var32_24), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)8659201576858681644L, (long)var5_4));
        var33_25 = var1_1;
        this.n[1] = new GuiHelper6(GuiIcon.TUNE, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$1(dev.boze.api.addon.AddonModule ), ()V)((AddonModule)var33_25), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)8769775443716139516L, (long)var5_4));
        
        v45 = this.n;
        v46 = 2;
        v47 = v48;
        v49 = v48;
        v50 = this.o != false ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
    
        v47(v50, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$2(), ()V)((SettingElement10)this), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)8676384156507662865L, (long)var5_4));
        v45[v46] = v49;
    }

    private boolean g(Object[] objectArray) {
        boolean bl;
        block28: {
            block29: {
                GuiHelper5 guiHelper5;
                CallSite callSite;
                long l;
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                block18: {
                                                    block19: {
                                                        Option option;
                                                        block16: {
                                                            Option option2;
                                                            block17: {
                                                                boolean bl2;
                                                                option2 = (Option)objectArray[0];
                                                                l = (Long)objectArray[1];
                                                                l = y ^ l;
                                                                callSite = ZkmStringPool.a("r", (long)10611041464784821L, (long)l);
                                                                
                                                                option = option2;
                                                                if (callSite == null) break block16;
                                                                if (!(option instanceof PageOption)) break block17;
                                                            
                                                                PageOption pageOption = (PageOption)option2;
                                                                
                                                                bl2 = this.p == pageOption;
                                                            
                                                                return bl2;
                                                            }
                                                            option = this.m.get(option2);
                                                        }
                                                        guiHelper5 = (GuiHelper5)((Object)option);
                                                        
                                                        bl = guiHelper5 instanceof SettingElement1;
                                                        if (callSite == null) break block18;
                                                        if (!bl) break block19;
                                                    
                                                        SettingElement1 settingElement1 = (SettingElement1)guiHelper5;
                                                        return settingElement1.n;
                                                    }
                                                    bl = guiHelper5 instanceof SettingElement4;
                                                }
                                                
                                                if (callSite == null) break block20;
                                                if (!bl) break block21;
                                            
                                                SettingElement4 settingElement4 = (SettingElement4)guiHelper5;
                                                return settingElement4.o;
                                            }
                                            bl = guiHelper5 instanceof SettingElement3;
                                        }
                                        
                                        if (callSite == null) break block22;
                                        if (!bl) break block23;
                                    
                                        SettingElement3 settingElement3 = (SettingElement3)guiHelper5;
                                        return settingElement3.o;
                                    }
                                    bl = guiHelper5 instanceof SettingElement2;
                                }
                                
                                if (callSite == null) break block24;
                                if (!bl) break block25;
                            
                                SettingElement2 settingElement2 = (SettingElement2)guiHelper5;
                                return settingElement2.p;
                            }
                            bl = guiHelper5 instanceof SettingElement13;
                        }
                        
                        if (callSite == null) break block26;
                        if (!bl) break block27;
                    
                        SettingElement13 settingElement13 = (SettingElement13)guiHelper5;
                        return settingElement13.n;
                    }
                    bl = guiHelper5 instanceof SettingElement11;
                }
                
                if (callSite == null) break block28;
                if (!bl) break block29;
            
                SettingElement11 settingElement11 = (SettingElement11)guiHelper5;
                return settingElement11.o;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block55: {
            block54: {
                block53: {
                    block52: {
                        block51: {
                            var2_2 = (GuiHelper4)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var5_4 = (var3_3 = SettingElement10.y ^ var3_3) ^ 35799578564198L;
                            var7_5 = ZkmStringPool.a("r", (long)3525700898242602877L, (long)var3_3);
                            
                            if (var2_2 instanceof GuiHelper5 == false) return false;
                        
                            var8_6 = (GuiHelper5)var2_2;
                            
                        
                            
                            if (!(var2_2 instanceof SettingElement14)) break block51;
                        
                            {
                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)3739788384449304128L, (long)var3_3) == IconsBindMode.Bind) return false;
                            }
                            
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)3739788384449304128L, (long)var3_3) == IconsBindMode.Icons) {
                                return false;
                            }
                        
                        }
                        
                        v6 = this.p;
                    
                        {
                            if (v6 == null) ** GOTO lbl77
                            v11 = var2_2;
                        }
                        if (v11 instanceof SettingElement15) {
                            var10_7 = (SettingElement15)var2_2;
                            
                            if (var10_7.m != this.p) break block52;
                            v12 = true;
                            break block53;
                        
                        }
                    }
                    v12 = false;
                }
                var9_8 = v12;
                
                if (var9_8) break block54;
            
                {
                    if (var8_6.i.getParent() == this.p) break block54;
                    return false;
                }
            }
            
            break block55;
lbl77:
            // 1 sources

            v16 = var8_6.i.getParent();
        
            
            v18 = v16 instanceof PageOption;
        
            {
                if (!v18) break block55;
                return false;
            }
        }
        
        v21 = var8_6.i.isVisible();
    
        
        if (!v21) {
            return false;
        }
    
        
        if (var8_6.i.getParent() == null) return true;
    
        {
            v26 = new Object[2];
            v26[1] = var5_4;
            v26[0] = var8_6.i.getParent();
            if (this.g(v26) == false) return false;
        }
        return true;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [112[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    public boolean a(Object[] var1_1) {
        block67: {
            block69: {
                block72: {
                    block71: {
                        block70: {
                            block68: {
                                block66: {
                                    var3_2 = (Double)var1_1[0];
                                    var5_3 = (Double)var1_1[1];
                                    var7_4 = (Long)var1_1[2];
                                    var2_5 = (Integer)var1_1[3];
                                    v0 = var7_4;
                                    var9_6 = v0 ^ 8174974543226L;
                                    var11_7 = v0 ^ 135202893088832L;
                                    var13_8 = v0 ^ 121520032371952L;
                                    var15_9 = v0 ^ 0L;
                                    var17_10 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                                    
                                    if (!this.o) break block66;
                                
                                    for (GuiHelper4 var19_12 : this.k) {
                                        
                                        
                                        v2 = new Object[2];
                                        v2[1] = var13_8;
                                        v2[0] = var19_12;
                                        v3 = this.h(v2);
                                    
                                        if (!v3) {
                                            continue;
                                        }
                                    
                                        v6 = new Object[4];
                                        v6[3] = var2_5;
                                        v6[2] = var15_9;
                                        v6[1] = var5_3;
                                        v6[0] = var3_2;
                                        
                                        if (!var19_12.a(v6)) continue;
                                        return true;
                                    
                                    }
                                }
                                v8 = new Object[7];
                                v8[6] = this.j;
                                v8[5] = this.f;
                                v8[4] = var11_7;
                                v8[3] = this.e;
                                v8[2] = this.d;
                                v8[1] = var5_3;
                                v8[0] = var3_2;
                                
                                
                                if (!SettingElement10.f(v8)) break block67;
                            
                            
                                {
                                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4) != IconsBindMode.Bind) break block68;
                                    v16 = new Object[7];
                                    v16[6] = this.x;
                                    v16[5] = this.w;
                                    v16[4] = var11_7;
                                    v16[3] = this.v;
                                    v16[2] = this.u;
                                    v16[1] = var5_3;
                                    v16[0] = var3_2;
                                    v17 = SettingElement10.f(v16);
                                }
                                if (!v17) break block68;
                                if (this.q) {
                                    this.i.setBind(new Bind(true, var2_5));
                                    this.q = false;
                                    BooleanState6.a = false;
                                    return true;
                                }
                                
                                
                                if (var2_5 != 0) break block67;
                            
                            
                                {
                                    ** if (BooleanState6.a) goto lbl-1000
                                }
lbl-1000:
                                // 1 sources

                                {
                                    this.q = true;
                                    SettingElement10.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                    return true;
                                }
lbl-1000:
                                // 1 sources

                                {
                                    break block67;
                                }
                            }
                            
                            
                            if (var2_5 != 0) break block69;
                        
                            if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4) != IconsBindMode.Icons) break block70;
                        
                            for (GuiHelper6 var21_15 : this.n) {
                                
                                
                                v24 = new Object[1];
                                v24[0] = var9_6;
                                v25 = var21_15.a(v24);
                            
                                if (!v25) {
                                    continue;
                                }
                            
                                v28 = new Object[7];
                                v28[6] = var21_15.f * 1.2;
                                v28[5] = var21_15.f * 1.2;
                                v28[4] = var11_7;
                                v28[3] = var21_15.e - var21_15.f * 0.1;
                                v28[2] = var21_15.d - var21_15.f * 0.1;
                                v28[1] = var5_3;
                                v28[0] = var3_2;
                                
                                
                                if (!SettingElement10.f(v28)) continue;
                            
                                var21_15.b.run();
                                return true;
                            
                            }
                        }
                        
                        SettingElement10.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                        v31 = this.i;
                        if (this.i.getState()) break block71;
                    
                        v33 = true;
                        break block72;
                    }
                    v33 = false;
                }
                v31.setState(v33);
                return true;
            }
            
            
            if (var2_5 != 1) break block67;
        
        
            {
                v37 = this;
                v38 = this.o == false;
            }
            
            v37.o = v38;
            v39 = this.n[2];
            v40 = this.o != false ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
        
            v39.a = v40;
            return true;
        }
        v42 = new Object[4];
        v42[3] = var2_5;
        v42[2] = var15_9;
        v42[1] = var5_3;
        v42[0] = var3_2;
        return super.a(v42);
    }

    @Override
    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = l ^ 0L;
        Iterator iterator = this.k.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-2468597421543372243L, (long)l);
        while (iterator.hasNext()) {
            GuiHelper4 guiHelper4 = (GuiHelper4)iterator.next();
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l2;
            objectArray2[1] = d2;
            objectArray2[0] = d;
            guiHelper4.b(objectArray2);
            if (callSite != null) continue;
        }
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l;
        double d;
        double d2;
        int n;
        double d3;
        double d4;
        block10: {
            d4 = (Double)objectArray[0];
            d3 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d2 = (Double)objectArray[3];
            d = (Double)objectArray[4];
            long l2 = (Long)objectArray[5];
            long l3 = l2;
            long l4 = l3 ^ 0x375387449C8DL;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
            
            if (!this.o) break block10;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = guiHelper4;
                bl = this.h(objectArray2);
            
                if (!bl) {
                    continue;
                }
            
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = l;
                objectArray3[4] = d;
                objectArray3[3] = d2;
                objectArray3[2] = n;
                objectArray3[1] = d3;
                objectArray3[0] = d4;
                
                if (!guiHelper4.b(objectArray3)) continue;
            
                return true;
            }
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = l;
        objectArray4[4] = d;
        objectArray4[3] = d2;
        objectArray4[2] = n;
        objectArray4[1] = d3;
        objectArray4[0] = d4;
        return super.b(objectArray4);
    }

    @Override
    public boolean c(Object[] objectArray) {
        long l;
        double d;
        double d2;
        double d3;
        block10: {
            d3 = (Double)objectArray[0];
            d2 = (Double)objectArray[1];
            d = (Double)objectArray[2];
            long l2 = (Long)objectArray[3];
            long l3 = l2;
            long l4 = l3 ^ 0x1D300E2A3A7BL;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1425231980257641560L, (long)l2);
            
            if (!this.o) break block10;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = guiHelper4;
                bl = this.h(objectArray2);
            
                if (!bl) {
                    continue;
                }
            
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l;
                objectArray3[2] = d;
                objectArray3[1] = d2;
                objectArray3[0] = d3;
                
                if (!guiHelper4.c(objectArray3)) continue;
            
                return true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l;
        objectArray4[2] = d;
        objectArray4[1] = d2;
        objectArray4[0] = d3;
        return super.c(objectArray4);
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
        block22: {
            long l2;
            long l3;
            block20: {
                block23: {
                    block21: {
                        boolean bl;
                        l3 = (Long)objectArray[0];
                        n3 = (Integer)objectArray[1];
                        n2 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l4 = l3;
                        l = l4 ^ 0L;
                        l2 = l4 ^ 0x692643150A25L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)l3);
                        
                        bl = this.q;
                    
                        {
                            if (!bl) break block20;
                            if (n3 != 256) break block21;
                        }
                        this.i.setBind(new Bind(false, -1));
                        break block23;
                    }
                    this.i.setBind(new Bind(false, n3));
                }
                this.q = false;
                BooleanState6.a = false;
                return true;
            }
            
            if (!this.o) break block22;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = guiHelper4;
                bl = this.h(objectArray2);
            
                if (!bl) {
                    continue;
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

    @Override
    public boolean e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l2 = l ^ 0L;
        Iterator iterator = this.k.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)1537000223768281796L, (long)l);
        while (iterator.hasNext()) {
            GuiHelper4 guiHelper4 = (GuiHelper4)iterator.next();
            
            boolean bl;
            
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n3;
            objectArray2[2] = n2;
            objectArray2[1] = l2;
            objectArray2[0] = n;
            bl = guiHelper4.e(objectArray2);
        
            if (!bl) continue;
        
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n3;
        objectArray3[2] = n2;
        objectArray3[1] = l2;
        objectArray3[0] = n;
        return super.e(objectArray3);
    }

    private /* synthetic */ void lambda$new$2() {
        GuiIcon guiIcon;
        boolean bl;
        long l;
        block4: {
            block5: {
                l = y ^ 0x346506989D8AL;
                CallSite callSite = ZkmStringPool.a("r", (long)9064611063187630683L, (long)l);
                
                SettingElement10 settingElement10 = this;
                bl = this.o;
                if (callSite == null) break block4;
                if (bl) break block5;
            
                bl = true;
                break block4;
            }
            bl = false;
        }
        
        settingElement10.o = bl;
        GuiHelper6 guiHelper6 = this.n[2];
        guiIcon = this.o ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
    
        guiHelper6.a = guiIcon;
    }

    private static /* synthetic */ void lambda$new$1(AddonModule addonModule) {
        long l;
        long l2 = l = y ^ 0x9B16C8D671AL;
        long l3 = l2 ^ 0x57623A90B917L;
        long l4 = l2 ^ 0x272B792650A2L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = new BindPopup2(addonModule, l3);
        ClickGuiScreen.j.a(objectArray);
        SettingElement10.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    private static /* synthetic */ void lambda$new$0(AddonModule addonModule) {
        boolean bl;
        AddonModule addonModule2;
        block2: {
            block3: {
                long l = y ^ 0x7738F68CEED1L;
                CallSite callSite = ZkmStringPool.a("r", (long)1049537594327275776L, (long)l);
                
                addonModule2 = addonModule;
                bl = addonModule.getState();
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        addonModule2.setState(bl);
        l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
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

