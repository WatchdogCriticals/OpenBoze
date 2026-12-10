/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;

public class ViewModel
extends Module {
    public static final ViewModel x;
    public final ToggleOption y;
    public final ToggleOption z;
    public final ValueSetting9 A;
    public final ValueSetting9 B;
    public final ValueSetting9 C;
    public final ValueSetting9 D;
    public final ValueSetting9 E;
    public final ValueSetting9 F;
    public final ValueSetting9 G;
    public final ValueSetting9 H;
    public final ValueSetting9 I;
    public final ValueSetting9 J;
    public final ValueSetting9 K;
    public final ValueSetting9 L;
    public final ValueSetting9 M;
    public final ValueSetting9 N;
    public final ValueSetting9 O;
    public final ValueSetting9 P;
    public final ValueSetting9 Q;
    public final ValueSetting9 R;
    public final ToggleOption S;
    public final ValueSetting9 T;
    public final ValueSetting9 U;
    public final ValueSetting9 V;
    public final ValueSetting9 W;
    public final ValueSetting9 X;
    public final ValueSetting9 Y;
    public final ValueSetting9 Z;
    public final ValueSetting9 aa;
    public final ValueSetting9 ab;
    public final ValueSetting9 ac;
    public final ValueSetting9 ad;
    public final ValueSetting9 ae;
    public final ValueSetting9 af;
    public final ValueSetting9 ag;
    public final ValueSetting9 ah;
    public final ValueSetting9 ai;
    public final ValueSetting9 aj;
    public final ValueSetting9 ak;
    public final ToggleOption al;
    public final ValueSetting9 am;
    public final ValueSetting9 an;
    public final ValueSetting9 ao;
    public final ValueSetting9 ap;
    public final ValueSetting9 aq;
    public final ValueSetting9 ar;
    public final ValueSetting9 as;
    public final ValueSetting9 at;
    public final ValueSetting9 au;
    public final ValueSetting9 av;
    public final ValueSetting9 aw;
    public final ValueSetting9 ax;
    public final ValueSetting9 ay;
    public final ValueSetting9 az;
    public final ValueSetting9 aA;
    public final ValueSetting9 aB;
    public final ValueSetting9 aC;
    public final ValueSetting9 aD;
    private final float[][] aE;
    private final float[][] aF;
    private final float[][] aG;
    private final float[][] aH;
    private static final long bb;
    private static final Map fb;

    public ViewModel() {
        long l;
        long l2 = l = bb ^ 0x11B69219E0DFL;
        long l3 = l2 ^ 0x21C4A45F9A5FL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x414BAF649D04L;
        super("ViewModel", "Transforms held items", HudGraphMode.Render, l4);
        this.y = new ToggleOption("Same", false, "Apply the same transformations to both hands");
        this.z = new ToggleOption("Mirror", false, "Mirror X offset for off hand", this.y::a);
        this.A = new ValueSetting9("OffX", 0.0f, -2.0f, 2.0f, 0.01f, "X Offset for both hands", this.y::a);
        this.B = new ValueSetting9("OffY", 0.0f, -2.0f, 2.0f, 0.01f, "Y Offset for both hands", this.y::a);
        this.C = new ValueSetting9("OffZ", 0.0f, -2.0f, 2.0f, 0.01f, "Z Offset for both hands", this.y::a);
        this.D = new ValueSetting9("RotX", 0.0f, -180.0f, 180.0f, 1.0f, "X Rotation for both hands", this.y::a);
        this.E = new ValueSetting9("RotY", 0.0f, -180.0f, 180.0f, 1.0f, "Y Rotation for both hands", this.y::a);
        this.F = new ValueSetting9("RotZ", 0.0f, -180.0f, 180.0f, 1.0f, "Z Rotation for both hands", this.y::a);
        this.G = new ValueSetting9("AnimRotX", 0.0f, -180.0f, 180.0f, 0.1f, "Animated X Rotation speed for both hands (deg/tick)", this.y::a);
        this.H = new ValueSetting9("AnimRotY", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Y Rotation speed for both hands (deg/tick)", this.y::a);
        this.I = new ValueSetting9("AnimRotZ", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Z Rotation speed for both hands (deg/tick)", this.y::a);
        this.J = new ValueSetting9("SpinX", 0.0f, -180.0f, 180.0f, 1.0f, "X Spin for both hands (in-place)", this.y::a);
        this.K = new ValueSetting9("SpinY", 0.0f, -180.0f, 180.0f, 1.0f, "Y Spin for both hands (in-place)", this.y::a);
        this.L = new ValueSetting9("SpinZ", 0.0f, -180.0f, 180.0f, 1.0f, "Z Spin for both hands (in-place)", this.y::a);
        this.M = new ValueSetting9("AnimSpinX", 0.0f, -180.0f, 180.0f, 0.1f, "Animated X Spin speed for both hands (deg/tick)", this.y::a);
        this.N = new ValueSetting9("AnimSpinY", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Y Spin speed for both hands (deg/tick)", this.y::a);
        this.O = new ValueSetting9("AnimSpinZ", 0.0f, -180.0f, 180.0f, 0.1f, "Animated Z Spin speed for both hands (deg/tick)", this.y::a);
        this.P = new ValueSetting9("ScaleX", 1.0f, 0.0f, 2.0f, 0.01f, "X Scale for both hands", this.y::a);
        this.Q = new ValueSetting9("ScaleY", 1.0f, 0.0f, 2.0f, 0.01f, "Y Scale for both hands", this.y::a);
        this.R = new ValueSetting9("ScaleZ", 1.0f, 0.0f, 2.0f, 0.01f, "Z Scale for both hands", this.y::a);
        this.S = new ToggleOption("MainHand", true, "Transformations for main hand", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x329138B1AEAAL;
                    CallSite callSite = ZkmStringPool.a("r", (long)1631599815629687544L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.T = new ValueSetting9("OffX", 0.0f, -2.0f, 2.0f, n, 0.01f, "X Offset for main hand", (short)n2, this.S, n3);
        this.U = new ValueSetting9("OffY", 0.0f, -2.0f, 2.0f, n, 0.01f, "Y Offset for main hand", (short)n2, this.S, n3);
        this.V = new ValueSetting9("OffZ", 0.0f, -2.0f, 2.0f, n, 0.01f, "Z Offset for main hand", (short)n2, this.S, n3);
        this.W = new ValueSetting9("RotX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Rotation for main hand", (short)n2, this.S, n3);
        this.X = new ValueSetting9("RotY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Rotation for main hand", (short)n2, this.S, n3);
        this.Y = new ValueSetting9("RotZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Rotation for main hand", (short)n2, this.S, n3);
        this.Z = new ValueSetting9("AnimRotX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Rotation speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.aa = new ValueSetting9("AnimRotY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Rotation speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.ab = new ValueSetting9("AnimRotZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Rotation speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.ac = new ValueSetting9("SpinX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Spin for main hand (in-place)", (short)n2, this.S, n3);
        this.ad = new ValueSetting9("SpinY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Spin for main hand (in-place)", (short)n2, this.S, n3);
        this.ae = new ValueSetting9("SpinZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Spin for main hand (in-place)", (short)n2, this.S, n3);
        this.af = new ValueSetting9("AnimSpinX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Spin speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.ag = new ValueSetting9("AnimSpinY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Spin speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.ah = new ValueSetting9("AnimSpinZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Spin speed for main hand (deg/tick)", (short)n2, this.S, n3);
        this.ai = new ValueSetting9("ScaleX", 1.0f, 0.0f, 2.0f, n, 0.01f, "X Scale for main hand", (short)n2, this.S, n3);
        this.aj = new ValueSetting9("ScaleY", 1.0f, 0.0f, 2.0f, n, 0.01f, "Y Scale for main hand", (short)n2, this.S, n3);
        this.ak = new ValueSetting9("ScaleZ", 1.0f, 0.0f, 2.0f, n, 0.01f, "Z Scale for main hand", (short)n2, this.S, n3);
        this.al = new ToggleOption("OffHand", true, "Transformations for off hand", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x2A725CF7A6BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-4438953474544263623L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.am = new ValueSetting9("OffX", 0.0f, -2.0f, 2.0f, n, 0.01f, "X Offset for off hand", (short)n2, this.al, n3);
        this.an = new ValueSetting9("OffY", 0.0f, -2.0f, 2.0f, n, 0.01f, "Y Offset for off hand", (short)n2, this.al, n3);
        this.ao = new ValueSetting9("OffZ", 0.0f, -2.0f, 2.0f, n, 0.01f, "Z Offset for off hand", (short)n2, this.al, n3);
        this.ap = new ValueSetting9("RotX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Rotation for off hand", (short)n2, this.al, n3);
        this.aq = new ValueSetting9("RotY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Rotation for off hand", (short)n2, this.al, n3);
        this.ar = new ValueSetting9("RotZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Rotation for off hand", (short)n2, this.al, n3);
        this.as = new ValueSetting9("AnimRotX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Rotation speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.at = new ValueSetting9("AnimRotY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Rotation speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.au = new ValueSetting9("AnimRotZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Rotation speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.av = new ValueSetting9("SpinX", 0.0f, -180.0f, 180.0f, n, 1.0f, "X Spin for off hand (in-place)", (short)n2, this.al, n3);
        this.aw = new ValueSetting9("SpinY", 0.0f, -180.0f, 180.0f, n, 1.0f, "Y Spin for off hand (in-place)", (short)n2, this.al, n3);
        this.ax = new ValueSetting9("SpinZ", 0.0f, -180.0f, 180.0f, n, 1.0f, "Z Spin for off hand (in-place)", (short)n2, this.al, n3);
        this.ay = new ValueSetting9("AnimSpinX", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated X Spin speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.az = new ValueSetting9("AnimSpinY", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Y Spin speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.aA = new ValueSetting9("AnimSpinZ", 0.0f, -180.0f, 180.0f, n, 0.1f, "Animated Z Spin speed for off hand (deg/tick)", (short)n2, this.al, n3);
        this.aB = new ValueSetting9("ScaleX", 1.0f, 0.0f, 2.0f, n, 0.01f, "X Scale for off hand", (short)n2, this.al, n3);
        this.aC = new ValueSetting9("ScaleY", 1.0f, 0.0f, 2.0f, n, 0.01f, "Y Scale for off hand", (short)n2, this.al, n3);
        this.aD = new ValueSetting9("ScaleZ", 1.0f, 0.0f, 2.0f, n, 0.01f, "Z Scale for off hand", (short)n2, this.al, n3);
        this.aE = new float[3][3];
        this.aF = new float[3][3];
        this.aG = new float[3][3];
        this.aH = new float[3][3];
    }

    /*
     * Exception decompiling
     */
    @Override
    public void k(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[DOLOOP]], but top level block is 5[SIMPLE_IF_TAKEN]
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
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        long l;
        long l2 = l = bb ^ 0x1291A8EA63B3L;
        long l3 = l2 ^ 0xD80FCEAC3DBL;
        long l4 = l2 ^ 0x38209DD0CE70L;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-2803356867316624765L, (long)l);
        while (true) {
            CallSite callSite2;
            block37: {
                CallSite callSite3;
                block36: {
                    reference v17;
                    reference v10;
                    reference var12_9;
                    block35: {
                        CallSite callSite4;
                        block34: {
                            reference v5;
                            if (n >= 3) {
                                return;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = 0;
                            objectArray[1] = l4;
                            objectArray[0] = n;
                            reference var10_7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2631375895224612036L, (long)l);
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = 1;
                            objectArray2[1] = l4;
                            objectArray2[0] = n;
                            callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2631375895224612036L, (long)l);
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = 2;
                            objectArray3[1] = l4;
                            objectArray3[0] = n;
                            var12_9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2631375895224612036L, (long)l);
                            for (int i = 0; i < 3; ++i) {
                                
                                this.aF[n][i] = this.aE[n][i];
                                continue;
                            
                            }
                            
                            reference cfr_temp_0 = var10_7 - 0.0f;
                            v5 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                        
                            {
                                if (v5 == false) break block34;
                            }
                            this.aE[n][0] = Mth.wrapDegrees((float)(this.aE[n][0] + var10_7));
                        }
                        
                        
                        if (callSite4 == 0.0f) break block35;
                    
                        this.aE[n][1] = Mth.wrapDegrees((float)(this.aE[n][1] + callSite4));
                    
                    }
                    
                    reference cfr_temp_1 = var12_9 - 0.0f;
                    v10 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                
                    
                    if (v10 != false) {
                        this.aE[n][2] = Mth.wrapDegrees((float)(this.aE[n][2] + var12_9));
                    }
                
                    Object[] objectArray = new Object[3];
                    objectArray[2] = 0;
                    objectArray[1] = l3;
                    objectArray[0] = n;
                    reference var13_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2741631924025511282L, (long)l);
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = 1;
                    objectArray4[1] = l3;
                    objectArray4[0] = n;
                    callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-2741631924025511282L, (long)l);
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = 2;
                    objectArray5[1] = l3;
                    objectArray5[0] = n;
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-2741631924025511282L, (long)l);
                    for (int i = 0; i < 3; ++i) {
                        
                        this.aH[n][i] = this.aG[n][i];
                        continue;
                    
                    }
                    
                    reference cfr_temp_2 = var13_10 - 0.0f;
                    v17 = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 > 0 ? 1 : -1);
                
                    {
                        if (v17 == false) break block36;
                    }
                    this.aG[n][0] = Mth.wrapDegrees((float)(this.aG[n][0] + var13_10));
                }
                
                
                if (callSite3 == 0.0f) break block37;
            
                this.aG[n][1] = Mth.wrapDegrees((float)(this.aG[n][1] + callSite3));
            
            }
            
            if (callSite2 != 0.0f) {
                this.aG[n][2] = Mth.wrapDegrees((float)(this.aG[n][2] + callSite2));
            }
        
            ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        Object object;
        float f;
        int n;
        int n2;
        block5: {
            block6: {
                n2 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                f = ((Float)objectArray[2]).floatValue();
                long l = (Long)objectArray[3];
                long l2 = (l = bb ^ l) ^ 0xCD58BD529ABL;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n;
                objectArray2[1] = l2;
                objectArray2[0] = n2;
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4368576737028173031L, (long)l);
                CallSite callSite2 = ZkmStringPool.a("r", (long)4522543375852057944L, (long)l);
                
                object = callSite;
                if (callSite2 == false) break block5;
            
                if (object != 0.0f) break block6;
                return 0.0f;
            }
            object = this.aF[n2][n];
        }
        CallSite callSite = object;
        float f2 = this.aE[n2][n];
        float f3 = Mth.wrapDegrees((float)(f2 - callSite));
        return Mth.wrapDegrees((float)(callSite + f3 * f));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float b(Object[] objectArray) {
        Object object;
        float f;
        int n;
        int n2;
        block5: {
            block6: {
                n2 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                long l = (Long)objectArray[2];
                f = ((Float)objectArray[3]).floatValue();
                long l2 = (l = bb ^ l) ^ 0x29D33BDF50C9L;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n;
                objectArray2[1] = l2;
                objectArray2[0] = n2;
                CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5395840229508850076L, (long)l);
                CallSite callSite2 = ZkmStringPool.a("r", (long)5335179633031987601L, (long)l);
                
                object = callSite;
                if (callSite2 == false) break block5;
            
                if (object != 0.0f) break block6;
                return 0.0f;
            }
            object = this.aH[n2][n];
        }
        CallSite callSite = object;
        float f2 = this.aG[n2][n];
        float f3 = Mth.wrapDegrees((float)(f2 - callSite));
        return Mth.wrapDegrees((float)(callSite + f3 * f));
    }

    /*
     * Exception decompiling
     */
    private float c(Object[] var1_1) {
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
    private float d(Object[] var1_1) {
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

    static {
        bb = 43131936881687L;
        fb = new HashMap(13);
        x = new ViewModel();
    }

    private static String b(byte[] byArray) {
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

