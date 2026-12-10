/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class TickShift
extends Module {
    public static final TickShift x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ValueSetting2 A;
    private final ValueSetting9 B;
    private final ValueSetting2 C;
    private final ValueSetting9 D;
    private final ToggleOption E;
    private final ValueSetting2 F;
    private final ToggleOption G;
    private final ValueSetting2 H;
    private final ToggleOption I;
    private final ValueSetting9 J;
    private final ToggleOption K;
    private final ToggleOption L;
    private boolean M;
    private int N;
    private LongState16 O;
    public static boolean P;
    private LongState16 Q;
    private int R;
    private Queue S;
    private boolean T;
    private boolean U;
    private int V;
    private static final long W;
    private static final Map Z;

    public TickShift() {
        long l;
        long l2 = l = W ^ 0x40012E82ABF5L;
        long l3 = l2 ^ 0xD50222C4ECAL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x2F9A0B249281L;
        long l5 = l2 ^ 0x6DDF29174991L;
        long l6 = l2 ^ 0x46EDF1E9489CL;
        int n4 = (int)(l6 >>> 32);
        int n5 = (int)(l6 << 32 >>> 48);
        int n6 = (int)(l6 << 48 >>> 48);
        super("TickShift", "Go very fast for a short amount of time", HudGraphMode.Movement, l5);
        this.y = new ToggleOption("OnlyStill", true, "Only start burst when was standing still");
        this.z = new ToggleOption("OnGround", false, "Only start burst when on ground");
        this.A = new ValueSetting2("MovingTicks", 0, 0, 10, 1, "Min ticks moving before burst");
        this.B = new ValueSetting9("Speed", 2.1f, 1.1f, 50.0f, 0.1f, "Burst speed");
        this.C = new ValueSetting2("Ticks", 20, 1, 100, 1, "Burst ticks");
        this.D = new ValueSetting9("Cooldown", 2.0f, 0.0f, 60.0f, 0.1f, "Cooldown between bursts");
        this.E = new ToggleOption("Exploit", false, "Maximize burst time");
        this.F = new ValueSetting2(n4, (short)n5, "StartDelay", 2, (char)n6, 0, 30, 1, "Exploit start delay", this.E);
        this.G = new ToggleOption("Repeat", false, l4, "Repeat exploit", (OptionBase)this.E);
        this.H = new ValueSetting2(n4, (short)n5, "Frequency", 8, (char)n6, 0, 10, 1, "Exploit frequency", this.E);
        this.I = new ToggleOption("Delayed", false, "Delay burst server side");
        this.J = new ValueSetting9("Factor", 0.5f, 0.1f, 1.0f, n, 0.1f, "Delay factor", (short)n2, this.I, n3);
        this.K = new ToggleOption("OnlyOnce", false, "Disable after a burst");
        this.L = new ToggleOption("AutoDisable", true, "Disable on setback");
        this.M = false;
        this.N = 0;
        this.O = new LongState16();
        this.Q = new LongState16();
        this.R = 0;
        this.S = new LinkedList();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        boolean bl;
        long l;
        block7: {
            long l2;
            block8: {
                l = (Long)objectArray[0];
                l2 = l ^ 0x7507F81DEAACL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4996767255512689321L, (long)l);
                
                bl = this.M;
                if (callSite == null) break block7;
            
                if (!bl) break block8;
                return Integer.toString(this.C.a(new Object[0]) - this.N);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = (double)(this.D.a(new Object[0]).floatValue() * 1000.0f);
            objectArray2[0] = l2;
            bl = this.O.a(objectArray2);
        }
        
        if (!bl) return "Charging";
        return "Ready";
    
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.M = false;
        this.N = 0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = 0L;
        this.O.b(objectArray2);
        this.Q.a(new Object[0]);
        this.R = 0;
        this.U = false;
        this.V = 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void l() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[UNCONDITIONALDOLOOP]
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
    @EventHandler
    public void a(ClientComponent5 var1_1) {
        block122: {
            block119: {
                block115: {
                    block116: {
                        block118: {
                            block117: {
                                block121: {
                                    block114: {
                                        block113: {
                                            block120: {
                                                block112: {
                                                    v0 = var2_2 = TickShift.W ^ 3518913302942L;
                                                    var4_3 = v0 ^ 55571654978098L;
                                                    var6_4 = v0 ^ 29248194773638L;
                                                    var8_5 = v0 ^ 93711920263196L;
                                                    var10_6 = v0 ^ 77762890171996L;
                                                    var12_7 = v0 ^ 78041856517203L;
                                                    var14_8 = ZkmStringPool.a("r", (long)-839682346631062616L, (long)var2_2);
                                                    
                                                    if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
                                                        return;
                                                    }
                                                
                                                    
                                                    v2 = this;
                                                
                                                    {
                                                        v6 = new Object[1];
                                                        v6[0] = var6_4;
                                                        if (ZkmStringPool.a("\u00fd", (Object)v2, (Object)v6, (long)-611502537688613759L, (long)var2_2) == false) break block112;
                                                    }
                                                    ++this.V;
                                                    break block120;
                                                }
                                                this.V = 0;
                                            }
                                            
                                            v7 = new Object[1];
                                            v7[0] = var6_4;
                                            v8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-611502537688613759L, (long)var2_2);
                                        
                                            {
                                                if (v8 == false) break block113;
                                                if (this.N < (int)(this.J.a(new Object[0]).floatValue() * (float)this.C.a(new Object[0]).intValue())) break block114;
                                            }
                                        }
                                        while (true) {
                                            
                                            if (this.S.isEmpty()) break;
                                        
                                            {
                                                TickShift.l.player.connection.send((Packet)this.S.poll());
                                                continue;
                                            }
                                            break;
                                        }
                                    }
                                    v15 = new Object[1];
                                    v15[0] = var6_4;
                                    
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-611502537688613759L, (long)var2_2) == false) break block115;
                                
                                
                                    {
                                        if (TickShift.l.player.tickCount <= 50) break block115;
                                    }
                                    if (++this.N <= this.C.a(new Object[0])) break block121;
                                    v26 = new Object[2];
                                    v26[1] = this;
                                    v26[0] = var4_3;
                                    ModuleHelper5.b(v26);
                                    v27 = this.M;
                                    if (v27) {
                                        this.M = false;
                                        this.O.a(new Object[0]);
                                        v28 = this.K.a();
                                        if (v28) {
                                            v29 = new Object[2];
                                            v29[1] = var8_5;
                                            v29[0] = false;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-596589377080801828L, (long)var2_2);
                                            return;
                                        }
                                    }
                                    break block116;
                                }
                                v30 = new Object[2];
                                v30[1] = (double)(this.D.a(new Object[0]).floatValue() * 1000.0f);
                                v30[0] = var12_7;
                                
                                
                                if (!this.O.a(v30)) break block116;
                            
                            
                                {
                                    v37 = this.y.a();
                                    if (!v37) break block117;
                                }
                                v38 = this.T;
                                if (!v38) break block116;
                            }
                            
                            
                            if (this.V <= this.A.a(new Object[0])) break block116;
                        
                        
                            {
                                v47 = this;
                                if (!v47.z.a().booleanValue()) break block118;
                            }
                            if (this.U) break block118;
                            v48 = TickShift.l.player.onGround();
                            if (!v48) break block116;
                        }
                        v49 = new Object[4];
                        v49[3] = var10_6;
                        v49[2] = (double)this.B.a(new Object[0]).floatValue();
                        v49[1] = 100;
                        v49[0] = this;
                        ModuleHelper5.a(v49);
                        this.M = true;
                    }
                    
                    v50 = this.G.a();
                
                    
                    if (!v50) ** GOTO lbl229
                    this.Q.a(new Object[0]);
                
                }
                this.N = 0;
                v54 = new Object[2];
                v54[1] = this;
                v54[0] = var4_3;
                ModuleHelper5.b(v54);
                
                v55 = this.M;
            
                
                if (v55) {
                    this.M = false;
                    this.O.a(new Object[0]);
                }
            
lbl229:
                // 3 sources

                
                v58 = new Object[1];
                v58[0] = var6_4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)-611502537688613759L, (long)var2_2) != false) break block119;
            
                v60 = true;
                break block122;
            }
            v60 = false;
        }
        this.T = v60;
        this.U = TickShift.l.player.onGround();
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        block10: {
            l2 = W ^ 0x16E0E3DC91ADL;
            l = l2 ^ 0x40E8ADF8B02FL;
            callSite = ZkmStringPool.a("r", (long)-5446034433835738213L, (long)l2);
            
            object = moduleState10.c instanceof ClientboundPlayerPositionPacket;
            if (callSite == null) break block10;
        
            {
                if (!object) return;
            }
            object = this.L.a();
        }
        
        if (callSite == null) return;
    
        {
            if (!object) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5220964113427167761L, (long)l2);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] var1_1) {
        block19: {
            block17: {
                block18: {
                    block15: {
                        block16: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = TickShift.W ^ var2_2;
                            var4_3 = ZkmStringPool.a("r", (long)6158278703962864262L, (long)var2_2);
                            
                            cfr_temp_0 = TickShift.l.player.getX() - TickShift.l.player.xo;
                            v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var4_3 == null) break block15;
                        
                            if (v0 == false) break block16;
                            return true;
                        }
                        cfr_temp_1 = TickShift.l.player.getY() - TickShift.l.player.yo;
                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    }
                    
                    v3 = var4_3;
                    if (var2_2 < 0L) ** GOTO lbl39
                    if (v3 == null) break block17;
                
                    if (v0 == false) break block18;
                    return true;
                }
                cfr_temp_2 = TickShift.l.player.getZ() - TickShift.l.player.zo;
                v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
            }
            
            v3 = var4_3;
lbl39:
            // 2 sources

            if (v3 == null) return (boolean)v0;
        
            if (v0 == false) break block19;
            return true;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    static {
        W = 99064849769384L;
        Z = new HashMap(13);
        x = new TickShift();
        P = false;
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

