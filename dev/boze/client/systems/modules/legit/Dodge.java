/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAnimatePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.entity.Relative
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.EnemyYouMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LeftRightMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.Relative;

public class Dodge
extends Module {
    public static final Dodge x;
    private final ModeOption y;
    private final SliderOption z;
    private final ValueSetting2 A;
    private final Value0Setting B;
    private final ToggleOption C;
    private final ModeOption D;
    private final SliderOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final TargetComponent1 I;
    private int J;
    private int K;
    private boolean L;
    private volatile int M;
    private static final long N;
    private static final Map Q;

    private Dodge() {
        long l = N ^ 0x69FAD011880DL;
        long l2 = l ^ 0xAFD35892182L;
        super("Dodge", "Strafes away when an enemy is about to hit you", HudGraphMode.Legit, l2);
        this.y = new ModeOption("Direction", LeftRightMode.Random, "Strafe direction\n - Left: Always strafe left\n - Right: Always strafe right\n - Random: Randomly left or right per trigger");
        this.z = new SliderOption("Range", 4.0, 1.0, 7.0, 0.1, "Distance an enemy must be within to trigger a dodge");
        this.A = new ValueSetting2("Duration", 3, 1, 20, 1, "How many ticks to strafe for");
        this.B = new Value0Setting("Delay", new int[]{1, 2}, 0, 20, 1, "Reaction delay in ticks before strafing");
        this.C = new ToggleOption("OnSwing", true, "Dodge when an enemy in range swings");
        this.D = new ModeOption("Approach", EnemyYouMode.Enemy, "Dodge when the distance is being closed, and who must be closing it\n - Off: Don't dodge on approach\n - Enemy: When the enemy moves toward you\n - You: When you move toward the enemy\n - Either: When either of you closes the distance");
        this.E = new SliderOption("Facing", 0.5, -1.0, 1.0, 0.05, "How directly an approaching enemy must face you to trigger\nHigher = must look more directly at you (1.0 = dead-on, 0 = within 90 degrees)\n", () -> {
            boolean bl;
            long l = N ^ 0x8E092C3C1FCL;
            
            bl = this.D.a() != EnemyYouMode.Off;
        
            return bl;
        });
        this.F = new ToggleOption("OnlyOnce", false, "Disable the module after a single dodge");
        this.G = new ToggleOption("DisableOnDeath", false, "Disable when you die");
        this.H = new ToggleOption("DisableOnTP", false, "Disable when you get teleported");
        this.I = new TargetComponent1().a(new Object[0]);
        this.J = 0;
        this.K = 0;
        this.M = -1;
    }

    @Override
    public void l() {
        this.J = 0;
        this.K = 0;
        this.M = -1;
    }

    /*
     * Exception decompiling
     */
    private void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [14[CATCHBLOCK], 13[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    public void a(ModuleState10 moduleState10) {
        boolean bl;
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
        Packet packet;
        long l;
        block29: {
            double d;
            boolean bl2;
            long l2 = l = N ^ 0x3BF51FBABC84L;
            long l3 = l2 ^ 0x3630E566D5A2L;
            long l4 = l2 ^ 0x7378A81718DFL;
            packet = moduleState10.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-3346971445007998051L, (long)l);
            
            if (!(packet instanceof ClientboundPlayerPositionPacket)) break block29;
        
            clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
            
            bl2 = this.H.a();
        
            {
                if (!bl2) break block29;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (!ClientComponent80.a(objectArray)) return;
            }
            
            
            if (!ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3410367790697390796L, (long)l).contains(Relative.X)) return;
        
            double d2 = Dodge.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3279383673116532784L, (long)l).position()) - Options.x.I.a(new Object[0]);
            d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
        
            
            if (d <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3381618107219000664L, (long)l);
            return;
        
        }
        
        if (!this.C.a().booleanValue()) {
            return;
        }
    
        packet = moduleState10.c;
        
        bl = packet instanceof ClientboundAnimatePacket;
    
        if (!bl) return;
        clientboundPlayerPositionPacket = (ClientboundAnimatePacket)packet;
        
    
        
        if (ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3190942373769031635L, (long)l) != false) {
            return;
        }
    
        this.M = (int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3180043541462901459L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = N ^ 0x67171D3667E5L;
                l = l2 ^ 0x6AD2E7EA0EC3L;
                CallSite callSite = ZkmStringPool.a("r", (long)787135796567144700L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.G.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)753025678934415817L, (long)l2);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3500)
    public void a(BooleanState var1_1) {
        var2_2 = Dodge.N ^ 51440121454096L;
        var4_3 = var2_2 ^ 38539495929654L;
        var6_4 = ZkmStringPool.a("r", (long)-929643635883114231L, (long)var2_2);
        
        v0 = this.K--;
        if (v0 > 0) {
            return;
        }
    
        
        
        if (this.J <= 0) return;
    
        v4 = this.L;
    
        
        if (v4) {
            var1_1.e = true;
            var1_1.d = false;
        }
        ** GOTO lbl34
    
        
        if (--this.J != 0) return;
        ** GOTO lbl45
    
        if (v11 == false) return;
        v13 = new Object[1];
        v13[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-899029966291804100L, (long)var2_2);
    }

    static {
        N = 22817938827331L;
        Q = new HashMap(13);
        x = new Dodge();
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

