/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostAnarchyMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.enums.OffOnMode2;
import dev.boze.client.enums.OffOnMode3;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.settings.ValueSetting8;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.NoRotateModuleHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Options
extends Module {
    public static final Options x;
    private final ToggleOption y;
    public final ModeOption z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ValueSetting2 C;
    public final ToggleOption D;
    public final ToggleOption E;
    public final ToggleOption F;
    public final ValueSetting6 G;
    public final ToggleOption H;
    public final SliderOption I;
    public final SliderOption J;
    public final ToggleOption K;
    public static boolean L;
    public static final LongState16 M;
    private int N;
    private int O;
    private float P;
    private float Q;
    private boolean R;
    private double S;
    private double T;
    private static boolean U;
    private static final long V;
    private static final Map Y;
    private static final long Z;

    public Options() {
        long l;
        long l2 = l = V ^ 0x7AE560CCDA02L;
        long l3 = l2 ^ 0x45006A7022CFL;
        long l4 = l2 ^ 0x56A9DAB466C3L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        super("Options", "Change client options", HudGraphMode.Client, l3, MainVisualsMode.Main);
        this.y = new ToggleOption("ModeLock", false, "", () -> false);
        this.z = new ModeOption("Mode", GhostAnarchyMode2.Both, "Client mode\n - Ghost: Ghost modules only\n - Anarchy: All modules except Legit\n - Both: All modules", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = V ^ 0x2460168E034CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)8668064939315450095L, (long)l);
                    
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
        this.A = new ValueSetting8(this, "GhostMode", false, "Legacy ghost mode toggle");
        this.B = new ModeOption("PacketRender", OffOnMode3.Auto, "Render rotations in third person");
        this.C = new ValueSetting2(n, (short)n2, "AnimTicks", 0, (char)n3, 0, (int)Z, 1, "How many ticks to animate rotations over. 0 = disabled.", this.B);
        this.D = new ToggleOption("MainMenu", true, "Show the Boze button in the main menu");
        this.E = new ToggleOption("ServerMenu", true, "Show the Accounts button in the multiplayer menu and disconnected screen");
        this.F = new ToggleOption("NoPause", false, "Don't pause the game when tabbed out");
        this.G = new ValueSetting6("Watermark", "Boze", "Client's watermark, displayed in HUD and Chat");
        this.H = new ToggleOption("CmdToggleNotis", true, "Show chat notifications when toggling toggle settings with commands");
        this.I = new SliderOption("TPThreshold", 1.0, 0.0, 10.0, 0.1, "Distance threshold for DisableOnTP");
        this.J = new SliderOption("LineWidth", 1.0, 0.5, 8.0, 0.1, "Thickness of world ESP lines, in pixels");
        this.K = new ToggleOption("NoSwapKeys", false, "Disable swap keys for hotbar\nPrevents number keys from swapping items into hotbar\n");
        this.N = 0;
        this.O = 0;
        this.P = 0.0f;
        this.Q = 0.0f;
        this.R = false;
        this.S = 0.0;
        this.T = 0.0;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.J}}, (long)-6766215444847960071L, (long)l);
        this.z.f(new Object[]{Options::lambda$new$2});
        this.A.e(new Object[0]);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6759717652604531818L, (long)l);
    }

    public static String c(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        l = V ^ l;
        
        string = U ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/lc.c>" : Options.x.G.b(new Object[0]);
    
        return string;
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=9999)
    public void a(ClientComponent5 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.R = false;
        this.S = 0.0;
        this.T = 0.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        block47: {
            block46: {
                block43: {
                    block48: {
                        block45: {
                            block44: {
                                block42: {
                                    var2_2 = Options.V ^ 59112739931066L;
                                    var4_3 = var2_2 ^ 38536344399211L;
                                    var6_4 = ZkmStringPool.a("r", (long)-339587719825684717L, (long)var2_2);
                                    
                                    
                                    if (this.C.a(new Object[0]) != 0) break block42;
                                
                                    ClientComponent81.k = ClientComponent81.g;
                                    ClientComponent81.m = ClientComponent81.h;
                                    ClientComponent81.i = ((ClientPlayerEntityAccessor)Options.l.player).getLastYawClient();
                                    ClientComponent81.j = ((ClientPlayerEntityAccessor)Options.l.player).getLastPitchClient();
                                    break block43;
                                
                                }
                                ClientComponent81.k = ClientComponent81.i;
                                ClientComponent81.m = ClientComponent81.j;
                                var7_5 = ((ClientPlayerEntityAccessor)Options.l.player).getLastYawClient();
                                var8_7 = ((ClientPlayerEntityAccessor)Options.l.player).getLastPitchClient();
                                
                                
                                if (Math.abs(var7_5 - this.P) > 0.001f) {
                                }
                                ** GOTO lbl42
                            
                                this.N = this.C.a(new Object[0]);
                            
                                
                                break block44;
lbl42:
                                // 1 sources

                                this.N = Math.max(1, this.N - 1);
                            
                            }
                            
                            v7 = this;
                        
                            {
                                v7.P = var7_5;
                                if (!(Math.abs(var8_7 - this.Q) > 0.001f)) break block45;
                            }
                            this.O = this.C.a(new Object[0]);
                            break block48;
                        }
                        this.O = Math.max(1, this.O - 1);
                    }
                    this.Q = var8_7;
                    var9_8 = Mth.wrapDegrees((float)(var7_5 - ClientComponent81.i));
                    ClientComponent81.i += var9_8 / (float)this.N;
                    ClientComponent81.i = Mth.wrapDegrees((float)ClientComponent81.i);
                    var10_10 = var8_7 - ClientComponent81.j;
                    ClientComponent81.j += var10_10 / (float)this.O;
                }
                
                v11 = this;
            
                {
                    if (v11.R) break block46;
                }
                ClientComponent81.n = Options.l.player.yBodyRot;
                ClientComponent81.o = Options.l.player.yBodyRotO;
                this.S = Options.l.player.getX();
                this.T = Options.l.player.getZ();
                this.R = true;
            }
            ClientComponent81.o = ClientComponent81.n;
            var7_6 = Options.l.player.getX() - this.S;
            var9_9 = Options.l.player.getZ() - this.T;
            var11_11 = (float)(var7_6 * var7_6 + var9_9 * var9_9);
            var12_12 = ClientComponent81.n;
            
            if (!(var11_11 > 0.0025000002f)) break block47;
        
            var13_13 = (float)Mth.atan2((double)var9_9, (double)var7_6) * 57.295776f - 90.0f;
            var14_14 = Mth.abs((float)Mth.wrapDegrees((float)(ClientComponent81.i - var13_13)));
            
            v15 = 95.0f;
        
            {
                if (!(v15 < var14_14)) ** GOTO lbl116
                v19 = var14_14;
            }
            if (!(v19 < 265.0f)) ** GOTO lbl116
            var12_12 = var13_13 - 180.0f;
            
            break block47;
lbl116:
            // 2 sources

            v20 = var13_13;
        
            var12_12 = v20;
        }
        
        cfr_temp_0 = Options.l.player.attackAnim - 0.0f;
        v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
    
        if (v22 > 0) {
            var12_12 = ClientComponent81.i;
        }
        v24 = new Object[3];
        v24[2] = Float.valueOf(ClientComponent81.i);
        v24[1] = Float.valueOf(var12_12);
        v24[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-443234798221819125L, (long)var2_2);
        this.S = Options.l.player.getX();
        this.T = Options.l.player.getZ();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        float f;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                float f2 = ((Float)objectArray[1]).floatValue();
                float f3 = ((Float)objectArray[2]).floatValue();
                l = V ^ l;
                float f4 = Mth.wrapDegrees((float)(f2 - ClientComponent81.n));
                CallSite callSite = ZkmStringPool.a("r", (long)-1575457836570798472L, (long)l);
                float f5 = Mth.wrapDegrees((float)(f3 - (ClientComponent81.n += f4 * 0.3f)));
                float f6 = 50.0f;
                
                f = Math.abs(f5);
                if (callSite == false) break block5;
            
                {
                    if (!(f > f6)) break block6;
                }
                ClientComponent81.n += f5 - Math.signum(f5) * f6;
            }
            f = Mth.wrapDegrees((float)ClientComponent81.n);
        }
        ClientComponent81.n = f;
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block32: {
            block33: {
                block31: {
                    block30: {
                        var3_1 = (Boolean)var0[0];
                        var1_2 = (Long)var0[1];
                        var4_3 = (var1_2 = Options.V ^ var1_2) ^ 83363442306646L;
                        var6_4 = ZkmStringPool.a("r", (long)-3168868660894128033L, (long)var1_2);
                        
                        v0 /* !! */  = var3_1;
                        if (var6_4 == false) break block30;
                        if (v0 /* !! */ ) {
                            return false;
                        }
                    
                        v0 /* !! */  = Options.l.player.isUsingItem();
                    }
                    
                    v3 = var6_4;
                    if (var1_2 >= 0L) {
                        if (v3 == false) break block31;
                        if (v0 /* !! */ ) {
                            return true;
                        }
                    }
                    ** GOTO lbl37
                
                    v0 /* !! */  = AntiCheat.x.J.a();
                }
                
                v3 = var6_4;
lbl37:
                // 2 sources

                if (v3 == false) break block32;
                if (!v0 /* !! */ ) break block33;
                ** GOTO lbl43
            
            }
            v11 = new Object[1];
            v11[0] = var4_3;
            v0 /* !! */  = ZkmStringPool.a("r", (Object)v11, (long)-3158365130996060940L, (long)var1_2);
        }
        
        v7 = var6_4;
lbl69:
        // 2 sources

        if (v7 == false) return v0 /* !! */ ;
        if (v0 /* !! */  == false) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        long l3;
        block6: {
            CompoundTag compoundTag = (CompoundTag)objectArray[0];
            l3 = (Long)objectArray[1];
            long l4 = l3 = V ^ l3;
            l2 = l4 ^ 0x50CF38D6A3B6L;
            l = l4 ^ 0x3B442DCB2073L;
            CallSite callSite = ZkmStringPool.a("r", (long)1510437965319388242L, (long)l3);
            
            bl = compoundTag.getCompoundOrEmpty("GhostMode").getBooleanOr("Value", false);
            if (callSite != false) break block6;
            if (!bl) {
                return;
            }
        
            bl = compoundTag.getCompound("Mode").isEmpty();
        }
        
        if (bl) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = GhostAnarchyMode2.Ghost;
            this.z.a(objectArray2);
        }
    
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = false;
        objectArray3[0] = l2;
        this.A.a(objectArray3);
    }

    @Override
    public void a(CompoundTag compoundTag) {
        long l;
        long l2 = l = V ^ 0x5D0950A12174L;
        long l3 = l2 ^ 0x9A0D1D83285L;
        long l4 = l2 ^ 0x3E5B17083F4DL;
        boolean bl = this.y.a();
        ModeModuleHelper.a(new Object[0]);
        try {
            super.a(compoundTag);
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = bl;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6558902862198779880L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = compoundTag.getCompoundOrEmpty("settings");
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6456305934781484804L, (long)l);
        }
        finally {
            ModeModuleHelper.b(new Object[0]);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Module a(CompoundTag compoundTag) {
        long l;
        long l2 = l = V ^ 0x7908EE22C16DL;
        long l3 = l2 ^ 0x2DA16F5BD29CL;
        long l4 = l2 ^ 0x1A5AA98BDF54L;
        boolean bl = this.y.a();
        ModeModuleHelper.a(new Object[0]);
        try {
            Module module = super.a(compoundTag);
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = bl;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4963877843476590607L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = compoundTag;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5079976765965308131L, (long)l);
            Module module2 = module;
            return module2;
        }
        finally {
            ModeModuleHelper.b(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block11: {
            boolean bl;
            long l;
            long l2;
            long l3;
            block10: {
                boolean bl2 = (Boolean)objectArray[0];
                l3 = (Long)objectArray[1];
                long l4 = l3 = V ^ l3;
                l2 = l4 ^ 0x6734FE06AE7EL;
                l = l4 ^ 0x65F678495481L;
                CallSite callSite = ZkmStringPool.a("r", (long)1818909615072489882L, (long)l3);
                
                bl = bl2;
                if (callSite != false) break block10;
            
                {
                    if (!bl) break block11;
                    bl = this.y.a();
                }
            }
            
            if (bl) break block11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = true;
            objectArray2[0] = l2;
            this.y.a(objectArray2);
        
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[0];
            objectArray3[2] = "A loaded config tried to turn the mode lock off. Use (highlight).unlock(default) if that was you.";
            objectArray3[1] = "Mode Lock";
            objectArray3[0] = l;
            ChatImpl.g(objectArray3);
        }
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = V ^ l;
        
        bl = this.z.a() == GhostAnarchyMode2.Ghost;
    
        return bl;
    }

    public GhostAnarchyMode2 a(Object[] objectArray) {
        return (GhostAnarchyMode2)this.z.a();
    }

    public ModeOption a(Object[] objectArray) {
        return this.z;
    }

    public ToggleOption a(Object[] objectArray) {
        return this.y;
    }

    public boolean c(Object[] objectArray) {
        return this.y.a();
    }

    public void c(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = V ^ l) ^ 0x4EC68351D472L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = bl;
        objectArray2[0] = l2;
        this.y.a(objectArray2);
    }

    /*
     * Exception decompiling
     */
    public static boolean d(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 5[SWITCH]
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

    public boolean e(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = V ^ l) ^ 0x44A32A92B539L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (GhostAnarchyMode2)this.z.a();
        objectArray2[1] = module;
        objectArray2[0] = l2;
        return (boolean)ZkmStringPool.a("r", (Object)objectArray2, (long)715626157338578635L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        HudGraphMode hudGraphMode = (HudGraphMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        long l2 = (l = V ^ l) ^ 0x7043DD8DF1F6L;
        Iterator iterator = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-8701478662926134696L, (long)l))).a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-8850665209982636664L, (long)l);
        while (iterator.hasNext()) {
            block8: {
                Object object;
                block9: {
                    Module module = (Module)iterator.next();
                    
                    if (module.g != hudGraphMode) break block8;
                
                    {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l2;
                        objectArray2[0] = module;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8882025269438469425L, (long)l);
                        if (callSite != false) break block9;
                    }
                    if (object == false) break block8;
                    object = true;
                }
                return (boolean)object;
            }
            if (callSite == false) continue;
        }
        return false;
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = V ^ 0x36B9EB98BB39L;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)compoundTag, (long)-4496495254575839815L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$new$2(GhostAnarchyMode2 var0) {
        v0 = var1_1 = Options.V ^ 22358423005258L;
        var3_2 = v0 ^ 85405433704110L;
        var5_3 = v0 ^ 53412822969409L;
        var7_4 = v0 ^ 115438300894816L;
        var9_5 = v0 ^ 63230666369467L;
        var12_6 = ZkmStringPool.a("r", (Object)new Object[0], (long)1251766186565043257L, (long)var1_1).a.iterator();
        var11_7 = ZkmStringPool.a("r", (long)1205182745680375011L, (long)var1_1);
        while (true) {
            block29: {
                if (!var12_6.hasNext()) {
                    Options.l.schedule((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$3(), ()V)());
                    return;
                }
                var13_8 = (Module)var12_6.next();
                v1 = new Object[3];
                v1[2] = var0;
                v1[1] = var13_8;
                v1[0] = var3_2;
                var14_9 = ZkmStringPool.a("r", (Object)v1, (long)1331204278479476060L, (long)var1_1);
                
                v2 = var13_8;
            
                {
                    v9 = new Object[4];
                    v9[3] = (boolean)var14_9;
                    v9[2] = var9_5;
                    v9[1] = var0;
                    v9[0] = v2;
                    NoRotateModuleHelper.b(v9);
                    if (var14_9 != false) ** GOTO lbl58
                }
                if (var13_8.r == null) {
                    var13_8.r = ZkmStringPool.a("\u00fd", (Object)var13_8, (Object)new Object[0], (long)1357133566358403912L, (long)var1_1) != false ? OffOnMode2.On : OffOnMode2.Off;
                }
                
                v10 = new Object[2];
                v10[1] = var7_4;
                v10[0] = false;
                ZkmStringPool.a("\u00fd", (Object)var13_8, (Object)v10, (long)1280219498138248096L, (long)var1_1);
                break block29;
lbl58:
                // 1 sources

                v11 = var13_8;
            
                
                
                if (v11.r == null) break block29;
            
            
                {
                    v16 = var13_8;
                    v17 = var13_8.r == OffOnMode2.On;
                }
                v18 = new Object[2];
                v18[1] = var7_4;
                v18[0] = v17;
                ZkmStringPool.a("\u00fd", (Object)v16, (Object)v18, (long)1280219498138248096L, (long)var1_1);
                var13_8.r = null;
            }
            v19 = new Object[3];
            v19[2] = var5_3;
            v19[1] = var0;
            v19[0] = var13_8;
            NoRotateModuleHelper.c(v19);
        }
    }

    private static /* synthetic */ void lambda$new$3() {
        long l = V ^ 0x22593CCD5D22L;
        long l2 = l ^ 0x41AC539A6B87L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ClickGuiScreen.j.j(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        V = 123940680596480L;
        Y = new HashMap(13);
        long l = V ^ 0x721EA5DEF185L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 8911105467578115754L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        x = new Options();
        L = false;
        M = new LongState16();
        U = Math.random() < 0.001;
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

