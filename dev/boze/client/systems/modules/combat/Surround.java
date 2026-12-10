/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FlatTallMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.StrictMode4;
import dev.boze.client.enums.SuccessFailureMode;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent134;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent43;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ItemComponent1;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixininterfaces.IBlockHitResult;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Step;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder3;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.DoubleState2;
import dev.boze.client.utils.state.FloatState6;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Surround
extends Module {
    public static Surround x;
    public static boolean y;
    private final ClientComponent130 z;
    public final AwaitPacketHelper A;
    private final ToggleOption B;
    private final ToggleOption C;
    public final ToggleOption D;
    public final ValueSetting2 E;
    public final ValueSetting4 F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    public final ToggleOption L;
    public final ValueSetting2 M;
    public final ValueSetting2 N;
    public final ValueSetting2 O;
    private final SlotComponent3 P;
    private final ClientComponent43 Q;
    private final ItemComponent1 R;
    public static final EntityDimensions S;
    private HitResult[] T;
    private HitResult[] U;
    private BlockHitResult V;
    private ClientComponent11 W;
    private final LongState16 X;
    private final LongState16 Y;
    private final LinkedList Z;
    private final LongState16 aa;
    private int ab;
    private int ac;
    private int ad;
    public AABB ae;
    private static final long bb;
    private static final Map fb;

    /*
     * Unable to fully structure code
     */
    public static void a(Object[] var0) {
        block7: {
            block6: {
                var2_1 = (Long)var0[0];
                var1_2 = (String)var0[1];
                var4_3 = (var2_1 = Surround.bb ^ var2_1) ^ 18286701303977L;
                var6_4 = ZkmStringPool.a("r", (long)4526156445041680808L, (long)var2_1);
                if (!Surround.y) break block6;
                {
                    catch (Exception v0) {
                        throw ZkmStringPool.a("r", (Object)v0, (long)4592267427251255288L, (long)var2_1);
                    }
                }
                try {
                    v1 = Surround.l.player;
                    if (var6_4 == null) ** GOTO lbl25
                    if (v1 != null) break block7;
                }
                catch (Exception v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)4592267427251255288L, (long)var2_1);
                }
            }
            return;
        }
        try {
            v1 = Surround.l.player;
lbl25:
            // 2 sources

            v3 = new Object[3];
            v3[2] = var4_3;
            v3[1] = new Object[0];
            v3[0] = "[" + v1.tickCount + "] " + var1_2;
            ChatImpl.c(v3);
        }
        catch (Exception var7_5) {
            // empty catch block
        }
    }

    private Surround() {
        long l;
        long l2 = l = bb ^ 0x636123E646A1L;
        long l3 = l2 ^ 0x485EBD2832B8L;
        long l4 = l2 ^ 0x4CE8A08CB263L;
        long l5 = l2 ^ 0xEAD82BF6973L;
        long l6 = l2 ^ 0x259F5A41687EL;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        super("Surround", "Surrounds your feet with obsidian, which protects you from explosions\nIf no Obsidian, will use Ender Chests or other blast proof blocks\n", HudGraphMode.Combat, l5);
        this.z = new ClientComponent130();
        this.A = new AwaitPacketHelper();
        this.B = new ToggleOption("CoverHead", false, "Cover head\nVelocity workaround for 2b2t\n", this.A::c);
        this.C = new ToggleOption("AutoCenter", true, "Automatically center on block", () -> {
            boolean bl;
            long l = bb ^ 0x7CCAB426FAD2L;
            long l2 = l ^ 0x5CC5FDD409DCL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.A.a(objectArray) == NCPGrimMode2.NCP;
        
            return bl;
        });
        this.D = new ToggleOption("Fireworks", false, "Put a firework above surround blocks being mined to deny crystals\nA block can't go into a crystal, a firework can\nShield leaves that block to the firework while you have any\n", this.A::a);
        this.E = new ValueSetting2(n, (short)n2, "Delay", 1, (char)n3, 1, 10, 1, "Ticks between fireworks\n1 sends one every tick\n", this.D);
        this.F = new ValueSetting4("AutoDisable", "Auto disable settings");
        this.G = new ToggleOption("OnJump", false, l4, "Disable when you jump", (OptionBase)this.F);
        this.H = new ToggleOption("OnStep", false, l4, "Disable when you step", (OptionBase)this.F);
        this.I = new ToggleOption("OnTP", false, l4, "Disable when you teleport/chorus", (OptionBase)this.F);
        this.J = new ToggleOption("OnDeath", true, l4, "Disable when you die", (OptionBase)this.F);
        this.K = new ToggleOption("WhenDone", false, l4, "Disable when done surrounding", (OptionBase)this.F);
        this.L = new ToggleOption("AutoEnable", false, "Auto enable surround when in semi/full hole\nTo make it only auto-enable in full holes, set all sub-settings to max (4/6/8)");
        this.M = new ValueSetting2(n, (short)n2, "Min1x1", 3, (char)n3, 2, 4, 1, "Minimum existing blocks to auto-enable in 1x1 holes", this.L);
        this.N = new ValueSetting2(n, (short)n2, "Min2x1", 4, (char)n3, 3, 6, 1, "Minimum existing blocks to auto-enable in 2x1 holes", this.L);
        this.O = new ValueSetting2(n, (short)n2, "Min2x2", 6, (char)n3, 4, 8, 1, "Minimum existing blocks to auto-enable in 2x2 holes", this.L);
        this.P = new SlotComponent3(this, 450);
        this.Q = new ClientComponent43();
        this.R = new ItemComponent1(this.A, this.P, l3);
        this.T = null;
        this.U = null;
        this.V = null;
        this.X = new LongState16();
        this.Y = new LongState16();
        this.Z = new LinkedList();
        this.aa = new LongState16();
        this.ab = -1;
        this.ac = 0;
        this.ad = 0;
        this.ae = null;
        Bootstrap.d.subscribe(this.z);
        Bootstrap.d.subscribe(this.Q);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.z.a(new Object[0])}, (long)-6006427717910245052L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private FlatTallMode a(Object[] objectArray) {
        FlatTallMode flatTallMode;
        block9: {
            boolean bl;
            long l;
            block8: {
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8272107223528222132L, (long)l);
                
                bl = this.B.a();
                if (callSite == null) break block8;
            
                {
                    if (!bl) break block9;
                }
                bl = this.A.c();
            }
            
            if (bl) {
                flatTallMode = FlatTallMode.FlatCover;
                return flatTallMode;
            }
        
        }
        flatTallMode = FlatTallMode.Flat;
        return flatTallMode;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        Surround surround;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x50D3D192A1D9L;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5123871445291210852L, (long)l2);
                
                surround = this;
                if (callSite == null) break block5;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (surround.A.a(objectArray2) != NCPGrimMode2.NCP) break block6;
                return String.valueOf(FloatState6.a(new Object[0]));
            }
            surround = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        return super.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Surround surround;
        long l;
        long l2;
        block11: {
            boolean bl;
            block9: {
                long l3;
                block10: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2;
                    l = l4 ^ 0xB8CD468E2C6L;
                    long l5 = l4 ^ 0x6DC56EF633CEL;
                    l3 = l4 ^ 0x670AA43A382FL;
                    long l6 = l4 ^ 0x288D2387FEB3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-289636314882759549L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    bl = ClientComponent80.a(objectArray2);
                    if (callSite == null) break block9;
                
                    {
                        if (bl) break block10;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-448826999162531016L, (long)l2);
                    return;
                }
                
                this.T = null;
                this.U = null;
                this.A.g.e(new Object[0]);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                this.A.c(objectArray4);
                this.ab = -1;
                this.ac = 0;
                surround = this;
                if (l2 < 0L) break block11;
                bl = surround.C.a();
            
            }
            if (!bl) return;
            surround = this;
        }
        
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        if (surround.A.a(objectArray5) != NCPGrimMode2.NCP) return;
        ClientComponent94.a(new Object[0]);
        return;
    
    }

    @Override
    public void l() {
        long l;
        long l2 = l = bb ^ 0x6E8AD692EF9EL;
        long l3 = l2 ^ 0x2203EF32C679L;
        long l4 = l2 ^ 0x6D5B15052E2FL;
        long l5 = l2 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l5;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.A.c(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)objectArray3, (long)393971873197307406L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(DoubleState2 doubleState2) {
        Object object;
        long l;
        long l2;
        block7: {
            l2 = bb ^ 0x1F42668C9A5CL;
            l = l2 ^ 0x1C4CD8917527L;
            CallSite callSite = ZkmStringPool.a("r", (long)8101753145547992855L, (long)l2);
            
            object = this.H.a();
            if (callSite == null) break block7;
        
            {
                if (!object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Step.x, (Object)new Object[0], (long)8277018448312294208L, (long)l2);
        }
        
        if (!object) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8237443229206091948L, (long)l2);
        return;
    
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
                l2 = bb ^ 0x528BA5393ED4L;
                l = l2 ^ 0x51851B24D1AFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-3105381174495736929L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.J.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2965326575136719836L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper var1_1) {
        block19: {
            v0 = var2_2 = Surround.bb ^ 134144498250650L;
            var4_3 = v0 ^ 66271350002076L;
            var6_4 = v0 ^ 80010050810253L;
            var8_5 = ZkmStringPool.a("r", (long)6460783982105364177L, (long)var2_2);
            
            if (Surround.y == false) return;
        
            {
                if (this.U == null) return;
                v4 = new Object[1];
                v4[0] = var4_3;
                if (ClientComponent80.a(v4)) break block19;
                return;
            }
        }
        var9_6 = this.U;
        var10_7 = var9_6.length;
        var11_8 = 0;
        while (var11_8 < var10_7) {
            var12_9 = var9_6[var11_8];
            
            if (var12_9 instanceof EntityHitResult) {
            }
            ** GOTO lbl-1000
        
            var13_10 = (EntityHitResult)var12_9;
            var15_12 = var13_10.getEntity();
            var16_13 = var15_12.getBoundingBox();
            
            v6 = new Object[5];
            v6[4] = 0;
            v6[3] = LinesTrianglesMode2.Triangles;
            v6[2] = var6_4;
            v6[1] = ISO88591CryptoHelper3.f;
            v6[0] = var16_13;
            var1_1.d.f(v6);
        
lbl-1000:
            // 1 sources

            {
                v9 = var12_9 instanceof BlockHitResult;
            }
            if (v9) {
                var14_11 = (BlockHitResult)var12_9;
                var15_12 = var14_11.getBlockPos();
                var16_14 = Surround.l.level.getBlockState((BlockPos)var15_12).isAir();
                if (!var16_14) {
                    var15_12 = var15_12.relative(var14_11.getDirection());
                }
                var17_15 = new AABB((BlockPos)var15_12);
                v10 = new Object[5];
                v10[4] = 0;
                v10[3] = LinesTrianglesMode2.Triangles;
                v10[2] = var6_4;
                v10[1] = ISO88591CryptoHelper3.f;
                v10[0] = var17_15;
                var1_1.d.f(v10);
            }
            ++var11_8;
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [17[TRYBLOCK]], but top level block is 67[SWITCH]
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
    private SuccessFailureMode a(Object[] objectArray) {
        BlockPos[] blockPosArray;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x324CCB79863L;
        long l4 = l2 ^ 0x68C40CA1347DL;
        long l5 = l2 ^ 0x3F4B4C0D1F28L;
        long l6 = l2 ^ 0x3EC08AA2559BL;
        long l7 = l2 ^ 0x5A4EB00FE594L;
        long l8 = l2 ^ 0x405F47A4C97BL;
        long l9 = l2 ^ 0x1C510EEA8FE2L;
        long l10 = l2 ^ 0x703FD0781987L;
        long l11 = l2 ^ 0x20CDC99F6F88L;
        CallSite callSite = ZkmStringPool.a("r", (long)-8839150425399797203L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "handlePacketUpdate: pos=" + blockPos.toShortString();
        objectArray2[0] = l6;
        ZkmStringPool.a("r", (Object)objectArray2, (long)-8793617877926568453L, (long)l);
        CallSite callSite2 = callSite;
        
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        if (ZkmStringPool.a("r", (Object)objectArray3, (long)-8800050633918718323L, (long)l) != false) {
            return SuccessFailureMode.Failure;
        }
    
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l7;
        AABB aABB = AwaitPacketHelper.a(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l10;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l5;
        objectArray6[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-8757706809705589705L, (long)l);
        objectArray6[0] = aABB;
        BlockPos[] blockPosArray2 = blockPosArray = ClientComponent150.a(objectArray6);
        int n = blockPosArray2.length;
        int n2 = 0;
        while (true) {
            block21: {
                CallSite callSite3;
                int n3;
                block22: {
                    String string;
                    int n4;
                    if (n2 >= n) {
                        return SuccessFailureMode.NotSurrounding;
                    }
                    BlockPos blockPos2 = blockPosArray2[n2];
                    
                    if (!blockPos2.equals((Object)blockPos)) break block21;
                
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = this.A.M;
                    objectArray7[1] = l8;
                    objectArray7[0] = (ObsidianBlastProofMode)this.A.L.a();
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l4;
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = this.A.a(objectArray8);
                    objectArray9[1] = LongState21.a(objectArray7);
                    objectArray9[0] = l9;
                    n3 = ClientComponent118.h(objectArray9);
                    
                    n4 = n3;
                
                    {
                        if (n4 != -1) break block22;
                        string = "Failing because no valid blocks found in inventory for packet update at " + blockPos.toShortString();
                    }
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = string;
                    objectArray10[0] = l6;
                    ZkmStringPool.a("r", (Object)objectArray10, (long)-8793617877926568453L, (long)l);
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = "Item in last slot: " + (String)(this.ab != -1 ? ZkmStringPool.a("\u00fd", (Object)Surround.l.player.getInventory().getItem(this.ab).getItem().getDefaultInstance().getHoverName(), (long)-8801464979837189907L, (long)l) : "No last slot");
                    objectArray11[0] = l6;
                    ZkmStringPool.a("r", (Object)objectArray11, (long)-8793617877926568453L, (long)l);
                    return SuccessFailureMode.Failure;
                }
                
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = null;
                objectArray12[5] = null;
                objectArray12[4] = -1;
                objectArray12[3] = n3;
                objectArray12[2] = this.P;
                objectArray12[1] = blockPos;
                objectArray12[0] = l11;
                callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-8829038718838875564L, (long)l);
            
                if (callSite3 != false) {
                    this.ab = n3;
                    return SuccessFailureMode.Success;
                }
                return SuccessFailureMode.Failure;
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block104: {
            block101: {
                block92: {
                    block100: {
                        block97: {
                            block103: {
                                block99: {
                                    block98: {
                                        block94: {
                                            block96: {
                                                block102: {
                                                    block95: {
                                                        block93: {
                                                            block91: {
                                                                var5_2 = (Long)var1_1[0];
                                                                var2_3 = (BlockPos)var1_1[1];
                                                                var3_4 = (SlotComponent3)var1_1[2];
                                                                var8_5 = (Integer)var1_1[3];
                                                                var7_6 = (Integer)var1_1[4];
                                                                var4_7 = (Vec3)var1_1[5];
                                                                var9_8 = (AABB)var1_1[6];
                                                                v0 = var5_2 = Surround.bb ^ var5_2;
                                                                var10_9 = v0 ^ 66185536632202L;
                                                                var12_10 = v0 ^ 63646965832181L;
                                                                var14_11 = v0 ^ 124557831431438L;
                                                                var16_12 = v0 ^ 87623491147782L;
                                                                var18_13 = v0 ^ 102984742510904L;
                                                                var20_14 = v0 ^ 40809473657524L;
                                                                var22_15 = v0 ^ 90169463846379L;
                                                                var24_16 = v0 ^ 66102341820740L;
                                                                var26_17 = v0 ^ 121733477773918L;
                                                                var28_18 = v0 ^ 137250886419087L;
                                                                var30_19 = v0 ^ 121411698315702L;
                                                                var32_20 = v0 ^ 4426783773709L;
                                                                var34_21 = v0 ^ 16136048009914L;
                                                                v1 = ZkmStringPool.a("r", (long)343185355181185979L, (long)var5_2);
                                                                var41_22 = var7_6;
                                                                var42_23 = var8_5;
                                                                var43_24 = var2_3.toShortString();
                                                                v2 = new Object[2];
                                                                v2[1] = "packetReact: pos=" + var43_24 + " slot=" + var42_23 + " id=" + var41_22;
                                                                v2[0] = var32_20;
                                                                ZkmStringPool.a("r", (Object)v2, (long)315517949795638381L, (long)var5_2);
                                                                var36_25 = v1;
                                                                
                                                                if (!SlotComponent2.a) break block91;
                                                            
                                                                var44_26 = var7_6;
                                                                var45_27 = var8_5;
                                                                var46_28 = var2_3.toShortString();
                                                                v4 = new Object[3];
                                                                v4[2] = var20_14;
                                                                v4[1] = "pos=" + var46_28 + " slot=" + var45_27 + " id=" + var44_26;
                                                                v4[0] = "Sur.packetReact ENTER";
                                                                SlotComponent2.d(v4);
                                                            }
                                                            v5 = new Object[1];
                                                            v5[0] = var12_10;
                                                            
                                                            if (ZkmStringPool.a("r", (Object)v5, (long)309000513954733851L, (long)var5_2) != false) {
                                                                return false;
                                                            }
                                                        
                                                            v7 = new Object[3];
                                                            v7[2] = var2_3;
                                                            v7[1] = null;
                                                            v7[0] = var16_12;
                                                            var37_29 = this.A.a(v7);
                                                            
                                                            v8 = var37_29;
                                                        
                                                            {
                                                                if (!(v8 instanceof BlockHitResult)) break block92;
                                                            }
                                                            var38_30 = (BlockHitResult)var37_29;
                                                            
                                                            if (!this.A.d(new Object[0])) break block93;
                                                        
                                                            var39_31 = var38_30.getBlockPos();
                                                            var40_33 = Surround.l.level.getBlockState(var39_31).isAir();
                                                            
                                                            v12 = var40_33;
                                                        
                                                            {
                                                                if (v12) ** GOTO lbl105
                                                                v16 = this.A.b.a() == NCPGrimMode2.Grim;
                                                            }
                                                            
                                                            v17 = new Object[4];
                                                            v17[3] = true;
                                                            v17[2] = var38_30.getLocation();
                                                            v17[1] = var30_19;
                                                            v17[0] = v16;
                                                            ClientComponent134.b(v17);
                                                            break block93;
lbl105:
                                                            // 1 sources

                                                            v18 = var7_6;
                                                        
                                                            
                                                            v20 = -1;
                                                        
                                                            if (v18 != v20 && var4_7 != null && !var9_8.contains(Surround.l.player.getEyePosition())) {
                                                                v27 = new Object[4];
                                                                v27[3] = true;
                                                                v27[2] = var4_7;
                                                                v27[1] = var30_19;
                                                                v27[0] = this.A.b.a() == NCPGrimMode2.Grim;
                                                                ClientComponent134.b(v27);
                                                            }
                                                        }
                                                        
                                                        v28 = -1;
                                                    
                                                        
                                                        if (var7_6 == v28) break block94;
                                                    
                                                        {
                                                            if (var4_7 == null) break block94;
                                                            if (!this.A.G.a().booleanValue()) break block95;
                                                        }
                                                        v33 = new Object[3];
                                                        v33[2] = var4_7;
                                                        v33[1] = var26_17;
                                                        v33[0] = Surround.l.player;
                                                        v34 = ClientComponent91.c(v33);
                                                        break block102;
                                                    }
                                                    v34 = 0.0;
                                                }
                                                var39_32 = v34;
                                                
                                                cfr_temp_0 = var39_32 - (double)(Surround.l.player.getHealth() + Surround.l.player.getAbsorptionAmount());
                                                v35 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                            
                                                {
                                                    if (v35 <= 0) break block96;
                                                }
                                                v38 = new Object[2];
                                                v38[1] = "Failed to react to block placement at " + var2_3.toShortString() + " due to crystal damage exceeding player health";
                                                v38[0] = var32_20;
                                                ZkmStringPool.a("r", (Object)v38, (long)315517949795638381L, (long)var5_2);
                                                return false;
                                            }
                                            v39 = new Object[3];
                                            v39[2] = var24_16;
                                            v39[1] = var4_7;
                                            v39[0] = var7_6;
                                            this.A.f(v39);
                                        }
                                        
                                        
                                        if (var8_5 < 0) break block97;
                                    
                                    
                                        {
                                            if (!PacketComponent2.b) break block98;
                                            v44 = new Object[1];
                                            v44[0] = var22_15;
                                            if (this.A.a(v44) != SilentAltMode.Alt) break block98;
                                        }
                                        v45 = new Object[3];
                                        v45[2] = var34_21;
                                        v45[1] = new Object[0];
                                        v45[0] = "[Sur.T @%d] packetReact begin(Alt, %d), pos=%s, id=%d".formatted(new Object[]{Surround.l.player.tickCount, var8_5, var2_3.toShortString(), var7_6});
                                        ChatImpl.c(v45);
                                    }
                                    
                                    v46 = var3_4;
                                    v47 = new Object[1];
                                    v47[0] = var22_15;
                                    v48 = this.A.a(v47);
                                    v49 = var8_5;
                                    v50 = this.A.v.a();
                                
                                    {
                                        if (!v50) break block99;
                                    }
                                    
                                    if (!this.A.v.e(new Object[0])) break block99;
                                
                                    v54 = true;
                                    break block103;
                                }
                                v54 = false;
                            }
                            v55 = new Object[4];
                            v55[3] = v54;
                            v55[2] = v49;
                            v55[1] = var28_18;
                            v55[0] = v48;
                            v46.b(v55);
                        }
                        
                        
                        if (!SlotComponent2.a) break block100;
                    
                    
                        {
                            v59 = "Sur.packetReact";
                            v60 = var8_5 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                        }
                        v61 = new Object[5];
                        v61[4] = null;
                        v61[3] = var10_9;
                        v61[2] = var38_30.getBlockPos();
                        v61[1] = v60;
                        v61[0] = v59;
                        SlotComponent2.e(v61);
                    }
                    
                    v62 = var8_5 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                
                    
                    v64 = new Object[3];
                    v64[2] = var38_30;
                    v64[1] = v62;
                    v64[0] = var18_13;
                    ClientComponent140.a(v64);
                    v65 = Surround.l.player.connection;
                    v66 = v67;
                    v68 = v67;
                    v69 = var8_5 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                
                    v66(v69);
                    v65.send((Packet)v68);
                    if (var8_5 >= 0) {
                        v71 = new Object[1];
                        v71[0] = var14_11;
                        var3_4.a(v71);
                    }
                    
                    v72 = this.A.F.a();
                
                    {
                        if (v72 == StrictMode4.Strict) return true;
                    }
                    ClientComponent131.a.put(var2_3, System.currentTimeMillis());
                    return true;
                }
                
                v75 = var2_3.toShortString();
                if (var37_29 == null) break block101;
            
                v77 = var37_29.getType();
                break block104;
            }
            v77 = "null";
        }
        v78 = new Object[2];
        v78[1] = "Failed to place block at " + v75 + " due to hit result type: " + String.valueOf(v77);
        v78[0] = var32_20;
        ZkmStringPool.a("r", (Object)v78, (long)315517949795638381L, (long)var5_2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block37: {
            block36: {
                v0 = var2_2 = Surround.bb ^ 51996864358776L;
                var4_3 = v0 ^ 41836112451528L;
                var6_4 = v0 ^ 66804341281669L;
                var8_5 = v0 ^ 72970757115749L;
                var10_6 = v0 ^ 39698949786709L;
                var12_7 = v0 ^ 46802642178307L;
                var14_8 = v0 ^ 38476411527388L;
                var16_9 = ZkmStringPool.a("r", (long)-4374396533359567821L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.A.a()) break block36;
                    return;
                }
            }
            
            v4 = this.W != null ? "set" : "null";
        
            
            v6 = new Object[2];
            v6[1] = "handleHotbar: rot=" + v4;
            v6[0] = var6_4;
            ZkmStringPool.a("r", (Object)v6, (long)-4329989885327582235L, (long)var2_2);
            if (this.W != null) {
            }
            ** GOTO lbl112
        
            v8 = new Object[3];
            v8[2] = this.A.M;
            v8[1] = var8_5;
            v8[0] = (ObsidianBlastProofMode)this.A.L.a();
            v9 = new Object[2];
            v9[1] = var4_3;
            v9[0] = LongState21.a(v8);
            var17_10 = ClientComponent118.i(v9);
            
            v10 = var17_10;
            v11 = -1;
        
            {
                if (v10 == v11) break block37;
                v15 = Surround.l.player.getInventory().getSelectedSlot();
            }
            
            if (v15 != var17_10) {
            }
            ** GOTO lbl99
        
            {
                v20 = new Object[2];
                v20[1] = this.A.i.d(new Object[0]) * 50.0;
                v20[0] = var12_7;
                if (!this.X.a(v20)) break block37;
            }
            v21 = new Object[4];
            v21[3] = var17_10;
            v21[2] = var14_8;
            v21[1] = 450;
            v21[0] = this;
            
            if (!ClientComponent124.a(v21)) break block37;
            this.X.a(new Object[0]);
            v22 = this;
        
            
            v22.A.i.e(new Object[0]);
            break block37;
lbl99:
            // 1 sources

            v24 = new Object[4];
            v24[3] = var17_10;
            v24[2] = var14_8;
            v24[1] = 450;
            v24[0] = this;
            ClientComponent124.a(v24);
        
        }
        
        return;
lbl112:
        // 1 sources

        v26 = new Object[2];
        v26[1] = var10_6;
        v26[0] = this;
        ClientComponent124.a(v26);
        v27 = this;
    
        v27.X.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        int n;
        long l;
        long l2;
        block54: {
            int n2;
            long l3;
            block56: {
                block53: {
                    long l4;
                    long l5;
                    long l6;
                    block52: {
                        int n3;
                        long l7;
                        long l8;
                        long l9;
                        block51: {
                            CallSite callSite;
                            boolean bl;
                            long l10;
                            block55: {
                                block50: {
                                    boolean bl2;
                                    block49: {
                                        boolean bl3;
                                        boolean bl4;
                                        l2 = (Long)objectArray[0];
                                        long l11 = l2 = bb ^ l2;
                                        l9 = l11 ^ 0x52535D0BDAE4L;
                                        l10 = l11 ^ 0x586D9CA3C317L;
                                        l8 = l11 ^ 0x7AC8160E27E2L;
                                        l6 = l11 ^ 0x60D9E1A50B0DL;
                                        l = l11 ^ 0x457DB08BB02L;
                                        l5 = l11 ^ 0x339B70C176A1L;
                                        l7 = l11 ^ 0x26C65F40617BL;
                                        l4 = l11 ^ 0x4AA881D2F71EL;
                                        l3 = l11 ^ 0x14D10ABC6E84L;
                                        CallSite callSite2 = ZkmStringPool.a("r", (long)7767650606040724660L, (long)l2);
                                        while (!this.Z.isEmpty()) {
                                            
                                            ((Runnable)this.Z.poll()).run();
                                        
                                        }
                                        
                                        bl4 = this.G.a();
                                    
                                        {
                                            if (!bl4) break block49;
                                            bl3 = Surround.l.player.input.keyPresses.jump();
                                        }
                                        if (bl3) {
                                            Object[] objectArray2 = new Object[1];
                                            objectArray2[0] = l3;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7634250513179706127L, (long)l2);
                                            return false;
                                        }
                                    }
                                    
                                    
                                    if (!this.A.c.a().booleanValue()) break block50;
                                
                                    bl2 = this.A.a();
                                
                                    
                                    if (!bl2) break block50;
                                
                                    bl = true;
                                    break block55;
                                }
                                bl = false;
                            }
                            
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l10;
                            objectArray3[0] = bl;
                            callSite = ZkmStringPool.a("r", (Object)objectArray3, (long)7545421634728752434L, (long)l2);
                        
                            {
                                if (callSite == false) break block51;
                                return false;
                            }
                        }
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = this.A.M;
                        objectArray4[1] = l8;
                        objectArray4[0] = (ObsidianBlastProofMode)this.A.L.a();
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l9;
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = this.A.a(objectArray5);
                        objectArray6[1] = LongState21.a(objectArray4);
                        objectArray6[0] = l7;
                        n = ClientComponent118.h(objectArray6);
                        
                        n3 = n;
                    
                        {
                            if (n3 != -1) break block52;
                        }
                        return false;
                    }
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l6;
                    AABB aABB = AwaitPacketHelper.a(objectArray7);
                    
                    Surround surround = this;
                
                    {
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l4;
                        Object[] objectArray9 = new Object[5];
                        objectArray9[4] = blockPos -> {
                            Object object;
                            block2: {
                                block3: {
                                    long l = bb ^ 0x7B0ECAB751EFL;
                                    long l2 = l ^ 0x6B2B9597726BL;
                                    CallSite callSite = ZkmStringPool.a("r", (long)-4909959594866809692L, (long)l);
                                    
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = blockPos;
                                    objectArray[0] = l2;
                                    object = ZkmStringPool.a("\u00fd", (Object)this.R, (Object)objectArray, (long)-5018568222935991878L, (long)l);
                                    if (callSite == null) break block2;
                                    if (object != false) break block3;
                                
                                    object = true;
                                    break block2;
                                }
                                object = false;
                            }
                            return (boolean)object;
                        };
                        objectArray9[3] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)7561361915806513838L, (long)l2);
                        objectArray9[2] = l5;
                        objectArray9[1] = aABB;
                        objectArray9[0] = this.A;
                        surround.T = ClientComponent150.b(objectArray9);
                        if (!y) break block53;
                    }
                    this.U = this.T;
                    break block56;
                }
                this.U = null;
            }
            
            n2 = this.T.length;
        
            {
                if (n2 != 0) break block54;
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = "calculate(): 0 actions, slot=" + n;
                objectArray10[0] = l;
                ZkmStringPool.a("r", (Object)objectArray10, (long)7741672049499927394L, (long)l2);
                if (this.K.a() == false) return false;
            }
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)7634250513179706127L, (long)l2);
            return false;
        }
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = "calculate(): " + this.T.length + " actions, slot=" + n;
        objectArray12[0] = l;
        ZkmStringPool.a("r", (Object)objectArray12, (long)7741672049499927394L, (long)l2);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        long l;
        long l2;
        block33: {
            Surround surround;
            block34: {
                block31: {
                    Surround surround2;
                    block32: {
                        CallSite callSite;
                        block29: {
                            block30: {
                                l2 = (Long)objectArray[0];
                                long l3 = l2 = bb ^ l2;
                                l = l3 ^ 0x355407158903L;
                                long l4 = l3 ^ 0x530D5B84A907L;
                                CallSite callSite2 = ZkmStringPool.a("r", (long)3230615940714591149L, (long)l2);
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.A.h;
                                objectArray2[1] = this.A.g;
                                objectArray2[0] = this.A.e;
                                ClientComponent95.a.a(objectArray2);
                                callSite = callSite2;
                                
                                surround2 = this;
                                if (callSite == null) break block29;
                            
                                {
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l4;
                                    if (ZkmStringPool.a("\u00fd", (Object)surround2, (Object)objectArray3, (long)3307218027944601474L, (long)l2) != false) break block30;
                                }
                                this.W = null;
                                return false;
                            }
                            surround2 = this;
                        }
                        
                        if (callSite == null) break block31;
                    
                        {
                            if (surround2.T == null) break block32;
                            if (this.T.length == 0) break block32;
                        }
                        surround = this;
                        if (l2 < 0L) break block33;
                        if (surround.T[0] instanceof BlockHitResult) break block34;
                    }
                    surround2 = this;
                }
                surround2.W = null;
                return false;
            }
            surround = this;
        }
        
        surround.V = (BlockHitResult)this.T[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)Surround.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.V.getLocation();
        objectArray4[0] = Surround.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.A.f.a();
        objectArray5[1] = l;
        objectArray5[0] = clientComponent112;
        this.W = clientComponent11.e(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = bb ^ 0x615E6983FB81L;
                l2 = l4 ^ 0x258C86A6D379L;
                long l5 = l4 ^ 0x551785684CABL;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)1275164741735927498L, (long)l3);
                
                awaitPacketHelper = this.A;
                if (callSite == null) break block12;
            
                {
                    if (awaitPacketHelper.a()) return;
                }
                awaitPacketHelper = this.A;
            }
            
            if (awaitPacketHelper.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite == null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1186510750488449599L, (long)l3);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            BlockHitResult blockHitResult;
            long l;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    CallSite callSite;
                    block12: {
                        block13: {
                            long l2 = l = bb ^ 0x67BF29970FFFL;
                            long l3 = l2 ^ 0x1F9EB345F08AL;
                            long l4 = l2 ^ 0x251ED1E607AEL;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = true;
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)-1922549101066152687L, (long)l);
                            blockHitResult2 = ClientComponent151.b(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)-1888048988174599500L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite == null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite == null) break block14;
                
                    if (blockHitResult.getBlockPos() == this.V.getBlockPos()) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.V.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.W.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(ModuleState4 moduleState4) {
        AwaitPacketHelper awaitPacketHelper;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block41: {
            Screen screen;
            boolean bl2;
            long l8 = l7 = bb ^ 0x4D13DA1D2B23L;
            long l9 = l8 ^ 0xB5529710925L;
            l6 = l8 ^ 0x76CC14D87266L;
            l5 = l8 ^ 0x65DB13EC0FAL;
            l4 = l8 ^ 0x9C1353803DBL;
            l3 = l8 ^ 0x353240CFD456L;
            l2 = l8 ^ 0xFB2226C2372L;
            l = l8 ^ 0x363D1C9C92AEL;
            CallSite callSite = ZkmStringPool.a("r", (long)-4535010620929794456L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = Surround.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(Surround.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.A.a();
    
        
        if (bl) return;
    
        {
            awaitPacketHelper = this.A;
        }
        
        if (awaitPacketHelper.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4551598326200073571L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)Surround.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        ClientComponent11 clientComponent112 = this.W.b(objectArray);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent113;
        objectArray2[0] = l5;
        Pair[] pairArray = ClientComponent11.a(objectArray2);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block42: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block43: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.d += ((Double)pair.getFirst()).doubleValue();
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = pair2;
                    objectArray4[1] = clientComponent11;
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = true;
                    objectArray5[2] = ClientComponent11.l(objectArray4);
                    objectArray5[1] = l2;
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)-4499780561170157107L, (long)l7);
                    blockHitResult = ClientComponent151.b(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.V.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.V.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=375)
    public void a(ClientComponent5 var1_1) {
        block92: {
            block91: {
                block90: {
                    block89: {
                        block87: {
                            block88: {
                                block86: {
                                    block84: {
                                        block95: {
                                            block85: {
                                                v0 = var2_2 = Surround.bb ^ 97365276715878L;
                                                var4_3 = v0 ^ 30033653964351L;
                                                var6_4 = v0 ^ 130711810448483L;
                                                var8_5 = v0 ^ 120508410365134L;
                                                var10_6 = v0 ^ 86654444657152L;
                                                var12_7 = v0 ^ 52277465309588L;
                                                var14_8 = v0 ^ 93844397360263L;
                                                var16_9 = v0 ^ 75662780759690L;
                                                var18_10 = v0 ^ 135740703942098L;
                                                var20_11 = v0 ^ 132503353006184L;
                                                var22_12 = v0 ^ 115975687939004L;
                                                var24_13 = v0 ^ 111749583746330L;
                                                var26_14 = v0 ^ 42185806777363L;
                                                var28_15 = v0 ^ 23250184442581L;
                                                var30_16 = v0 ^ 117930909890113L;
                                                var32_17 = v0 ^ 82488891429275L;
                                                var34_18 = v0 ^ 72222939375404L;
                                                var36_19 = v0 ^ 74572683699866L;
                                                var38_20 = v0 ^ 6574181981575L;
                                                var40_21 = ZkmStringPool.a("r", (long)-9127263448940585427L, (long)var2_2);
                                                
                                                v1 = PacketComponent2.b;
                                            
                                                {
                                                    if (!v1) break block84;
                                                    if (Surround.l.player == null) break block84;
                                                }
                                                
                                                v6 = Surround.l.player.tickCount;
                                                v7 = new Object[1];
                                                v7[0] = var24_13;
                                                v8 = PacketComponent2.a(v7);
                                            
                                                {
                                                    if (v8 == null) break block85;
                                                }
                                                v11 = new Object[1];
                                                v11[0] = var24_13;
                                                v12 = PacketComponent2.a((Object[])v11).c;
                                                break block95;
                                            }
                                            v12 = "null";
                                        }
                                        v13 = new Object[1];
                                        v13[0] = var30_16;
                                        var50_22 = this.A.b();
                                        var51_23 = PacketComponent2.c(new Object[0]);
                                        var52_24 = PacketComponent2.b(v13);
                                        var53_25 = v12;
                                        var54_26 = v6;
                                        v14 = new Object[2];
                                        v14[1] = "Sur.onRotate START @" + var54_26 + " swappedMod=" + var53_25 + " swappedSlot=" + var52_24 + " stackDepth=" + var51_23 + " ghost=" + var50_22;
                                        v14[0] = var26_14;
                                        PacketComponent2.b(v14);
                                    }
                                    
                                    
                                    if (!this.A.b()) break block86;
                                
                                    v16 = new Object[2];
                                    v16[1] = "onRotate: ghost mode";
                                    v16[0] = var16_9;
                                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v16, (long)-9156573334199823257L, (long)var2_2);
                                    return;
                                
                                }
                                v18 = new Object[1];
                                v18[0] = var22_12;
                                this.A.e(v18);
                                v19 = new Object[1];
                                v19[0] = var20_11;
                                v20 = new Object[3];
                                v20[2] = this.A.d(new Object[0]);
                                v20[1] = var8_5;
                                v20[0] = this.A.a((Object[])v19).interactMode;
                                
                                
                                if (!var1_1.b(v20)) break block87;
                            
                            
                                {
                                    v24 = new Object[1];
                                    v24[0] = var20_11;
                                    if (var1_1.a(new Object[0]) != this.A.a((Object[])v24).interactMode) break block88;
                                }
                                v25 = new Object[2];
                                v25[1] = "onRotate: rotation already claimed by another module";
                                v25[0] = var16_9;
                                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v25, (long)-9156573334199823257L, (long)var2_2);
                            }
                            
                            if (PacketComponent2.b == false) return;
                        
                            {
                                if (Surround.l.player == null) return;
                            }
                            v28 = new Object[2];
                            v28[1] = "Sur.onRotate SKIP (shouldSkip)";
                            v28[0] = var26_14;
                            PacketComponent2.b(v28);
                            return;
                        }
                        v29 = new Object[1];
                        v29[0] = var6_4;
                        
                        
                        if (ZkmStringPool.a("r", (Object)v29, (long)-9088398910872692083L, (long)var2_2) == false) break block89;
                    
                        v31 = new Object[2];
                        v31[1] = "Skipping due to spigot limit";
                        v31[0] = var32_17;
                        ZkmStringPool.a("r", (Object)v31, (long)-9081861711746983429L, (long)var2_2);
                        v32 = new Object[2];
                        v32[1] = "onRotate: spigot interaction limit";
                        v32[0] = var16_9;
                        ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v32, (long)-9156573334199823257L, (long)var2_2);
                        return;
                    
                    }
                    
                    
                    if (this.ad <= 0) break block90;
                
                    v35 = new Object[2];
                    v35[1] = "onRotate: " + this.ad + " delay ticks left";
                    v35[0] = var16_9;
                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v35, (long)-9156573334199823257L, (long)var2_2);
                    --this.ad;
                    return;
                
                }
                v37 = new Object[1];
                v37[0] = var12_7;
                v38 = new Object[1];
                v38[0] = var38_20;
                v39 = new Object[3];
                v39[2] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-9046018835948597193L, (long)var2_2);
                v39[1] = AwaitPacketHelper.a(v37);
                v39[0] = var10_6;
                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v39, (long)-9111738862132247168L, (long)var2_2);
                v40 = new Object[1];
                v40[0] = var14_8;
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)-9194768161795519998L, (long)var2_2) != false) break block91;
            
                v42 = new Object[2];
                v42[1] = "onRotate: calculate() false";
                v42[0] = var32_17;
                ZkmStringPool.a("r", (Object)v42, (long)-9081861711746983429L, (long)var2_2);
                v43 = new Object[2];
                v43[1] = var1_1;
                v43[0] = var4_3;
                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v43, (long)-9206828780127484933L, (long)var2_2);
                return;
            
            }
            v45 = new Object[2];
            v45[1] = "onRotate: calculate() true, actions.length=" + this.T.length;
            v45[0] = var32_17;
            ZkmStringPool.a("r", (Object)v45, (long)-9081861711746983429L, (long)var2_2);
            
            if (!PacketComponent2.b) break block92;
        
            var41_27 = new StringBuilder("[Sur.T @%d] onRotate: %d actions:".formatted(new Object[]{Surround.l.player.tickCount, this.T.length}));
            for (var42_29 = 0; var42_29 < this.T.length; ++var42_29) {
                var43_31 = this.T[var42_29];
                
                
                v47 = var43_31 instanceof BlockHitResult;
            
                if (v47) {
                }
                ** GOTO lbl-1000
            
                var44_32 = (BlockHitResult)var43_31;
                var46_35 = var44_32.getBlockPos();
                var47_36 = Surround.l.level.getBlockState(var46_35).isAir();
                
                v50 = var47_36 != false ? var46_35 : var46_35.relative(var44_32.getDirection());
            
                var48_37 = v50;
                
                var41_27.append(" [%d]=%s(air=%b,target=%s,state=%s)".formatted(new Object[]{var42_29, var46_35.toShortString(), var47_36, var48_37.toShortString(), ZkmStringPool.a("\u00fd", (Object)Surround.l.level.getBlockState((BlockPos)var48_37).getBlock().getName(), (long)-8749642994347438816L, (long)var2_2)}));
                continue;
            
lbl-1000:
                // 1 sources

                {
                    v54 = var43_31 instanceof EntityHitResult;
                }
                if (!v54) continue;
                var45_34 = (EntityHitResult)var43_31;
                var41_27.append(" [%d]=entity(%s)".formatted(new Object[]{var42_29, ZkmStringPool.a("\u00fd", (Object)var45_34.getEntity().getName(), (long)-9089776980891302675L, (long)var2_2)}));
            }
            v55 = new Object[3];
            v55[2] = var34_18;
            v55[1] = new Object[0];
            v55[0] = var41_27.toString();
            ChatImpl.c(v55);
        }
        
        if (this.A.d(new Object[0]) == false) return;
    
        var41_28 = 0;
        while (var41_28 < this.T.length) {
            block94: {
                block93: {
                    var42_30 = this.T[var41_28];
                    var43_31 = var42_30.getLocation();
                    var44_33 = false;
                    
                    if (!(var42_30 instanceof BlockHitResult)) break block93;
                
                    var45_34 = (BlockHitResult)var42_30;
                    var46_35 = var45_34.getBlockPos();
                    var47_36 = Surround.l.level.getBlockState(var46_35).isAir();
                    var48_37 = ((IBlockHitResult)var45_34).boze$getAttack();
                    if (var48_37 == null) ** GOTO lbl-1000
                    var49_38 = Surround.S.makeBoundingBox(var48_37);
                    
                    if (var49_38.contains(Surround.l.player.getEyePosition())) break block94;
                
                    var43_31 = var48_37;
                    var44_33 = true;
                    
                    break block93;
                
lbl-1000:
                    // 1 sources

                    {
                        if (!var47_36) break block93;
                    }
                    v63 = new Object[1];
                    v63[0] = var20_11;
                    
                    v64 = new Object[2];
                    v64[1] = this.A.a(v63) == NCPGrimMode2.Grim;
                    v64[0] = var36_19;
                    v65 = ZkmStringPool.a("r", (Object)v64, (long)-9012445058945423241L, (long)var2_2);
                
                    {
                        if (v65 != false) break block94;
                    }
                }
                v69 = new Object[2];
                v69[1] = var43_31;
                v69[0] = var18_10;
                var1_1.c(v69);
                this.ac = var41_28;
                v70 = new Object[3];
                v70[2] = var44_33;
                v70[1] = var1_1;
                v70[0] = var28_15;
                this.A.d(v70);
                v71 = new Object[2];
                v71[1] = "First rotating action index " + this.ac;
                v71[0] = var32_17;
                ZkmStringPool.a("r", (Object)v71, (long)-9081861711746983429L, (long)var2_2);
                return;
            }
            ++var41_28;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=450)
    public void a(ClientComponent8 var1_1) {
        block328: {
            block335: {
                block329: {
                    block312: {
                        block333: {
                            block314: {
                                block313: {
                                    block311: {
                                        block310: {
                                            block308: {
                                                block305: {
                                                    block306: {
                                                        block332: {
                                                            block307: {
                                                                block331: {
                                                                    block304: {
                                                                        block302: {
                                                                            block330: {
                                                                                block303: {
                                                                                    block301: {
                                                                                        v0 = var2_2 = Surround.bb ^ 12202722830261L;
                                                                                        var4_3 = v0 ^ 41184496537776L;
                                                                                        var6_4 = v0 ^ 2610917251333L;
                                                                                        var8_5 = v0 ^ 133827492206902L;
                                                                                        var10_6 = v0 ^ 21048577443858L;
                                                                                        var12_7 = v0 ^ 76108303804029L;
                                                                                        var14_8 = v0 ^ 112212603175336L;
                                                                                        var16_9 = v0 ^ 127456032189217L;
                                                                                        var18_10 = v0 ^ 16227636879310L;
                                                                                        var20_11 = v0 ^ 123649494953872L;
                                                                                        var22_12 = v0 ^ 47375150699707L;
                                                                                        var24_13 = v0 ^ 126132168482206L;
                                                                                        var26_14 = v0 ^ 86405134941358L;
                                                                                        var28_15 = v0 ^ 75501279896925L;
                                                                                        var30_16 = v0 ^ 59605798418889L;
                                                                                        var32_17 = v0 ^ 105844164774858L;
                                                                                        var34_18 = v0 ^ 128470436091523L;
                                                                                        var36_19 = v0 ^ 20044661369855L;
                                                                                        var38_20 = v0 ^ 14383376666025L;
                                                                                        var40_21 = v0 ^ 53643420025504L;
                                                                                        var42_22 = v0 ^ 81058154721252L;
                                                                                        var44_23 = v0 ^ 35897083247823L;
                                                                                        var46_24 = v0 ^ 120804893830219L;
                                                                                        var48_25 = v0 ^ 78684125236818L;
                                                                                        var50_26 = v0 ^ 73699583735239L;
                                                                                        var52_27 = v0 ^ 126687310731456L;
                                                                                        var54_28 = v0 ^ 30423043551736L;
                                                                                        var56_29 = v0 ^ 25581519745625L;
                                                                                        var58_30 = v0 ^ 121851379047568L;
                                                                                        var60_31 = v0 ^ 77229675881908L;
                                                                                        var62_32 = v0 ^ 128638494708499L;
                                                                                        var64_33 = v0 ^ 129512898150592L;
                                                                                        var66_34 = v0 ^ 62488984107666L;
                                                                                        var68_35 = v0 ^ 27012213022024L;
                                                                                        var70_36 = v0 ^ 17894882454089L;
                                                                                        var72_37 = v0 ^ 63774913742641L;
                                                                                        var78_38 = ZkmStringPool.a("r", (long)5586189585810166526L, (long)var2_2);
                                                                                        
                                                                                        v1 = SlotComponent2.a;
                                                                                    
                                                                                        {
                                                                                            if (!v1) break block301;
                                                                                        }
                                                                                        v4 = new Object[2];
                                                                                        v4[1] = "Sur.onInteract(" + String.valueOf((Object)var1_1.b) + ")";
                                                                                        v4[0] = var60_31;
                                                                                        SlotComponent2.b(v4);
                                                                                    }
                                                                                    
                                                                                    
                                                                                    if (!PacketComponent2.b) break block302;
                                                                                
                                                                                
                                                                                    {
                                                                                        if (Surround.l.player == null) break block302;
                                                                                    }
                                                                                    
                                                                                    v9 = Surround.l.player.tickCount;
                                                                                    v10 = String.valueOf((Object)var1_1.b);
                                                                                    v11 = this.T;
                                                                                
                                                                                    {
                                                                                        v14 = v11 != null ? Integer.valueOf(this.T.length) : "null";
                                                                                    }
                                                                                    
                                                                                    v15 = String.valueOf(v14);
                                                                                    v16 = new Object[1];
                                                                                    v16[0] = var30_16;
                                                                                    v17 = PacketComponent2.a(v16);
                                                                                
                                                                                    {
                                                                                        if (v17 == null) break block303;
                                                                                    }
                                                                                    v20 = new Object[1];
                                                                                    v20[0] = var30_16;
                                                                                    v21 = PacketComponent2.a((Object[])v20).c;
                                                                                    break block330;
                                                                                }
                                                                                v21 = "null";
                                                                            }
                                                                            v22 = new Object[1];
                                                                            v22[0] = var66_34;
                                                                            var88_39 = ZkmStringPool.a("\u00fd", (Object)Surround.l.player.getMainHandItem().getHoverName(), (long)5551192773131847742L, (long)var2_2);
                                                                            var89_40 = PacketComponent2.c(new Object[0]);
                                                                            var90_41 = PacketComponent2.b(v22);
                                                                            var91_42 = v21;
                                                                            var92_43 = v15;
                                                                            var93_44 = v10;
                                                                            var94_45 = v9;
                                                                            v23 = new Object[2];
                                                                            v23[1] = "Sur.onInteract START @" + var94_45 + " type=" + var93_44 + " actions=" + var92_43 + " swappedMod=" + var91_42 + " swappedSlot=" + var90_41 + " stackDepth=" + var89_40 + " mainHand=" + (String)var88_39;
                                                                            v23[0] = var64_33;
                                                                            PacketComponent2.b(v23);
                                                                        }
                                                                        
                                                                        
                                                                        if (!this.A.c.a().booleanValue()) break block304;
                                                                    
                                                                        v25 = this.A.a();
                                                                    
                                                                        
                                                                        if (!v25) break block304;
                                                                    
                                                                        v28 = true;
                                                                        break block331;
                                                                    }
                                                                    v28 = false;
                                                                }
                                                                v29 = new Object[2];
                                                                v29[1] = var28_15;
                                                                v29[0] = v28;
                                                                var79_46 = ZkmStringPool.a("r", (Object)v29, (long)5691604594964681592L, (long)var2_2);
                                                                
                                                                v30 = var79_46;
                                                            
                                                                {
                                                                    if (v30 != false) ** GOTO lbl-1000
                                                                }
                                                                v33 = new Object[1];
                                                                v33[0] = var22_12;
                                                                v34 = new Object[3];
                                                                v34[2] = this.A.d(new Object[0]);
                                                                v34[1] = this.A.a((Object[])v33).type;
                                                                v34[0] = var34_18;
                                                                
                                                                
                                                                if (!var1_1.b(v34)) break block305;
                                                            
                                                            
lbl-1000:
                                                                // 2 sources

                                                                {
                                                                    v39 = new Object[1];
                                                                    v39[0] = var22_12;
                                                                    if (var1_1.b != this.A.a((Object[])v39).type) break block306;
                                                                    v40 = this.R;
                                                                    if (var79_46 == false) break block307;
                                                                }
                                                                v41 = "onInteract: skipTask, using an item or StrictMultiTask while mining";
                                                                break block332;
                                                            }
                                                            v41 = "onInteract: event already dirty, another module interacted first";
                                                        }
                                                        v42 = new Object[2];
                                                        v42[1] = v41;
                                                        v42[0] = var56_29;
                                                        ZkmStringPool.a("\u00fd", (Object)v40, (Object)v42, (long)5493831362932267188L, (long)var2_2);
                                                    }
                                                    
                                                    v43 = new Object[2];
                                                    v43[1] = "onInteract: skipped (shouldSkip or multiTask)";
                                                    v43[0] = var68_35;
                                                    ZkmStringPool.a("r", (Object)v43, (long)5559110383040943400L, (long)var2_2);
                                                    if (PacketComponent2.b == false) return;
                                                
                                                    {
                                                        if (Surround.l.player == null) return;
                                                    }
                                                    v46 = new Object[2];
                                                    v46[1] = "Sur.onInteract SKIP (shouldSkip/multiTask)";
                                                    v46[0] = var64_33;
                                                    PacketComponent2.b(v46);
                                                    return;
                                                }
                                                
                                                
                                                if (this.A.b()) break block308;
                                            
                                            
                                                if (this.T == null || this.T.length == 0) {
                                                    v53 = new Object[2];
                                                    v53[1] = var10_6;
                                                    v53[0] = var1_1;
                                                    ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v53, (long)5483018845873625804L, (long)var2_2);
                                                    v54 = new Object[1];
                                                    v54[0] = var46_24;
                                                    this.P.a(v54);
                                                    this.T = null;
                                                    this.ac = 0;
                                                    return;
                                                }
                                            }
                                            
                                            v55 = this.A.b();
                                        
                                            
                                            if (!v55) {
                                                v57 = new Object[2];
                                                v57[1] = "onInteract: " + this.T.length + " placements pending, fireworks wait";
                                                v57[0] = var56_29;
                                                ZkmStringPool.a("\u00fd", (Object)this.R, (Object)v57, (long)5493831362932267188L, (long)var2_2);
                                            }
                                        
                                            
                                            v59 = this.T;
                                        
                                            {
                                                if (v59 != null) break block310;
                                                v64 = new Object[2];
                                                v64[1] = "onInteract: actions==null, skipping";
                                                v64[0] = var68_35;
                                                ZkmStringPool.a("r", (Object)v64, (long)5559110383040943400L, (long)var2_2);
                                                if (PacketComponent2.b == false) return;
                                            }
                                            if (Surround.l.player == null) return;
                                            v65 = new Object[2];
                                            v65[1] = "Sur.onInteract SKIP (actions==null)";
                                            v65[0] = var64_33;
                                            PacketComponent2.b(v65);
                                            return;
                                        }
                                        
                                        v66 = new Object[2];
                                        v66[1] = "onInteract: actions.length=" + this.T.length + " ghost=" + this.A.b();
                                        v66[0] = var68_35;
                                        ZkmStringPool.a("r", (Object)v66, (long)5559110383040943400L, (long)var2_2);
                                        v67 = this.A.h(new Object[0]);
                                    
                                        {
                                            if (!v67) break block311;
                                        }
                                        this.T = null;
                                        this.ac = 0;
                                        return;
                                    }
                                    
                                    
                                    if (!this.A.b()) break block312;
                                
                                
                                    {
                                        v76 = new Object[1];
                                        v76[0] = var58_30;
                                        this.A.a(v76);
                                    }
                                    if (this.V == null || this.W == null) {
                                        
                                        v77 = this.A;
                                    
                                        {
                                            v80 = new Object[1];
                                            v80[0] = var12_7;
                                            if (v77.e(v80) != false) return;
                                        }
                                        v81 = new Object[1];
                                        v81[0] = var48_25;
                                        this.A.c(v81);
                                        return;
                                    }
                                    v82 = new Object[3];
                                    v82[2] = this.A.M;
                                    v82[1] = var14_8;
                                    v82[0] = (ObsidianBlastProofMode)this.A.L.a();
                                    v83 = new Object[2];
                                    v83[1] = var6_4;
                                    v83[0] = LongState21.a(v82);
                                    var80_47 = ClientComponent118.i(v83);
                                    
                                    v84 = var80_47;
                                
                                    {
                                        if (v84 == -1) break block313;
                                        if (Surround.l.player.getInventory().getSelectedSlot() == var80_47) break block314;
                                    }
                                }
                                v90 = new Object[1];
                                v90[0] = var12_7;
                                
                                if (!this.A.e(v90)) {
                                    v91 = new Object[1];
                                    v91[0] = var48_25;
                                    this.A.c(v91);
                                }
                            
                                this.T = null;
                                this.V = null;
                                this.Y.a(new Object[0]);
                                return;
                            }
                            
                            v93 = GhostRotations.x;
                        
                            {
                                var81_49 = v93.O == null ? new ClientComponent11((Entity)Surround.l.player) : GhostRotations.x.O;
                            }
                            v96 = new Object[1];
                            v96[0] = var52_27;
                            v97 = new Object[4];
                            v97[3] = true;
                            v97[2] = var81_49;
                            v97[1] = var42_22;
                            v97[0] = (double)ZkmStringPool.a("r", (Object)v96, (long)5556271378326764891L, (long)var2_2);
                            var82_51 = ClientComponent151.b(v97);
                            
                            v98 = new Object[3];
                            v98[2] = var20_11;
                            v98[1] = var82_51;
                            v98[0] = this.V;
                            v99 = ClientComponent36.a(v98);
                        
                            {
                                if (!v99) ** GOTO lbl-1000
                                v108 = this;
                            }
                            v109 = new Object[2];
                            v109[1] = this.A.j.d(new Object[0]) * 50.0;
                            v109[0] = var18_10;
                            if (v108.Y.a(v109)) {
                                v110 = new Object[2];
                                v110[1] = var8_5;
                                v110[0] = this.V;
                                if (this.A.c(v110)) {
                                    ((KeyBindingAccessor)Surround.l.options.keyUse).setClickCount(1);
                                    v111 = new Object[1];
                                    v111[0] = var16_9;
                                    this.A.b(v111);
                                    this.Y.a(new Object[0]);
                                    this.A.j.e(new Object[0]);
                                    v112 = new Object[2];
                                    v112[1] = this.V;
                                    v112[0] = var38_20;
                                    this.z.a(v112);
                                }
                            }
                            break block333;
lbl-1000:
                            // 1 sources

                            {
                                v113 = this;
                            }
                            v114 = new Object[1];
                            v114[0] = var12_7;
                            
                            if (!v113.A.e(v114)) {
                                v115 = new Object[1];
                                v115[0] = var48_25;
                                this.A.c(v115);
                            }
                        
                            this.Y.a(new Object[0]);
                        }
                        this.T = null;
                        this.V = null;
                        return;
                    }
                    for (var80_48 = 0; var80_48 < this.T.length; ++var80_48) {
                        block327: {
                            block326: {
                                block325: {
                                    block322: {
                                        block324: {
                                            block323: {
                                                block321: {
                                                    block334: {
                                                        block320: {
                                                            block319: {
                                                                block318: {
                                                                    block317: {
                                                                        block316: {
                                                                            block315: {
                                                                                var81_50 = this.T[var80_48];
                                                                                
                                                                                if (var81_50.getType() != HitResult.Type.BLOCK) continue;
                                                                            
                                                                                v118 = new Object[3];
                                                                                v118[2] = this.A.M;
                                                                                v118[1] = var14_8;
                                                                                v118[0] = (ObsidianBlastProofMode)this.A.L.a();
                                                                                v119 = new Object[1];
                                                                                v119[0] = var26_14;
                                                                                v120 = new Object[3];
                                                                                v120[2] = this.A.a(v119);
                                                                                v120[1] = LongState21.a(v118);
                                                                                v120[0] = var72_37;
                                                                                var82_52 = ClientComponent118.h(v120);
                                                                                
                                                                                
                                                                                if (var82_52 != -1) break block315;
                                                                            
                                                                                v122 = new Object[2];
                                                                                v122[1] = "No valid blocks found in inventory";
                                                                                v122[0] = var68_35;
                                                                                ZkmStringPool.a("r", (Object)v122, (long)5559110383040943400L, (long)var2_2);
                                                                                this.T = null;
                                                                                break;
                                                                            
                                                                            }
                                                                            var83_57 = (BlockHitResult)var81_50;
                                                                            var84_58 = var83_57.getBlockPos();
                                                                            var85_59 = Surround.l.level.getBlockState(var84_58).isAir();
                                                                            
                                                                            if (var85_59) break block316;
                                                                        
                                                                            var84_58 = var84_58.relative(var83_57.getDirection());
                                                                        }
                                                                        v125 = new Object[4];
                                                                        v125[3] = Surround.l.player;
                                                                        v125[2] = var84_58;
                                                                        v125[1] = var24_13;
                                                                        v125[0] = var83_57.getBlockPos();
                                                                        
                                                                        
                                                                        if (!this.A.i(v125)) break block317;
                                                                    
                                                                        v127 = new Object[2];
                                                                        v127[1] = "Awaiting block update at " + String.valueOf(var84_58);
                                                                        v127[0] = var68_35;
                                                                        ZkmStringPool.a("r", (Object)v127, (long)5559110383040943400L, (long)var2_2);
                                                                        continue;
                                                                    
                                                                    }
                                                                    v130 = new Object[1];
                                                                    v130[0] = var4_3;
                                                                    
                                                                    
                                                                    if (ZkmStringPool.a("r", (Object)v130, (long)5552048575664100958L, (long)var2_2) == false) break block318;
                                                                
                                                                    v132 = new Object[2];
                                                                    v132[1] = "Reached spigot limit";
                                                                    v132[0] = var68_35;
                                                                    ZkmStringPool.a("r", (Object)v132, (long)5559110383040943400L, (long)var2_2);
                                                                    break;
                                                                
                                                                }
                                                                
                                                                if (!PacketComponent2.b) break block319;
                                                            
                                                                {
                                                                    v138 = new Object[1];
                                                                    v138[0] = var26_14;
                                                                    if (this.A.a(v138) != SilentAltMode.Alt) break block319;
                                                                }
                                                                v139 = new Object[3];
                                                                v139[2] = var36_19;
                                                                v139[1] = new Object[0];
                                                                v139[0] = "[Sur.T @%d] begin(Alt, %d), mainHand=%s, pos=%s, airPlace=%b, targetPos=%s, targetState=%s".formatted(new Object[]{Surround.l.player.tickCount, var82_52, ZkmStringPool.a("\u00fd", (Object)Surround.l.player.getMainHandItem().getHoverName(), (long)5551192773131847742L, (long)var2_2), var83_57.getBlockPos().toShortString(), var85_59, var84_58.toShortString(), ZkmStringPool.a("\u00fd", (Object)Surround.l.level.getBlockState(var84_58).getBlock().getName(), (long)5350370474379526643L, (long)var2_2)});
                                                                ChatImpl.c(v139);
                                                            }
                                                            
                                                            v140 = this.P;
                                                            v141 = new Object[1];
                                                            v141[0] = var26_14;
                                                            v142 = this.A.a(v141);
                                                            v143 = var82_52;
                                                            v144 = this.A.v.a();
                                                        
                                                            {
                                                                if (!v144) break block320;
                                                            }
                                                            
                                                            if (!this.A.v.e(new Object[0])) break block320;
                                                        
                                                            v148 = true;
                                                            break block334;
                                                        }
                                                        v148 = false;
                                                    }
                                                    
                                                    v149 = new Object[4];
                                                    v149[3] = v148;
                                                    v149[2] = v143;
                                                    v149[1] = var32_17;
                                                    v149[0] = v142;
                                                    v150 = v140.b(v149);
                                                
                                                    {
                                                        if (v150) break block321;
                                                    }
                                                    v154 = new Object[2];
                                                    v154[1] = "Failed to swap to slot " + var82_52;
                                                    v154[0] = var68_35;
                                                    ZkmStringPool.a("r", (Object)v154, (long)5559110383040943400L, (long)var2_2);
                                                    break;
                                                }
                                                v155 = new Object[2];
                                                v155[1] = "Placing block at " + var84_58.toShortString() + " using slot " + var82_52;
                                                v155[0] = var68_35;
                                                ZkmStringPool.a("r", (Object)v155, (long)5559110383040943400L, (long)var2_2);
                                                
                                                
                                                if (!this.A.d(new Object[0])) break block322;
                                            
                                            
                                                {
                                                    if (!var85_59) break block323;
                                                }
                                                v161 = new Object[1];
                                                v161[0] = var22_12;
                                                
                                                v162 = new Object[2];
                                                v162[1] = this.A.a(v161) == NCPGrimMode2.Grim;
                                                v162[0] = var70_36;
                                                if (ZkmStringPool.a("r", (Object)v162, (long)5637960743058646180L, (long)var2_2) != false) break block324;
                                            
                                            }
                                            
                                            v164 = this.ac;
                                        
                                            {
                                                if (var80_48 <= v164) break block324;
                                                v168 = new Object[2];
                                                v168[1] = var83_57.getLocation();
                                                v168[0] = var62_32;
                                                ** if (this.A.b((Object[])v168)) goto lbl-1000
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                break;
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                break block322;
                                            }
                                        }
                                        
                                        v169 = this.ac;
                                    
                                        if (var80_48 != v169 && (var86_61 = ((IBlockHitResult)var83_57).boze$getAttack()) != null) {
                                            var87_63 = Surround.S.makeBoundingBox(var86_61);
                                            
                                            v171 = var87_63.contains(Surround.l.player.getEyePosition());
                                        
                                            {
                                                if (v171) break block322;
                                                v177 = new Object[2];
                                                v177[1] = var86_61;
                                                v177[0] = var62_32;
                                                v178 = this.A.b(v177);
                                            }
                                            if (!v178) break;
                                        }
                                    }
                                    var86_60 = false;
                                    v179 = new Object[3];
                                    v179[2] = var83_57;
                                    v179[1] = var50_26;
                                    v179[0] = this.A;
                                    var87_62 = ClientComponent150.b(v179);
                                    
                                    v180 = var87_62;
                                
                                    {
                                        if (!v180 || this.A.F.a() != StrictMode4.On) break block325;
                                    }
                                    var86_60 = true;
                                }
                                this.ab = var82_52;
                                
                                
                                if (!SlotComponent2.a) break block326;
                            
                            
                                {
                                    v187 = "Sur.onInteract";
                                    v188 = var82_52 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                                }
                                v189 = new Object[5];
                                v189[4] = null;
                                v189[3] = var44_23;
                                v189[2] = var83_57.getBlockPos();
                                v189[1] = v188;
                                v189[0] = v187;
                                SlotComponent2.e(v189);
                            }
                            
                            if (Surround.l.level.getBlockState(var83_57.getBlockPos()).isAir()) {
                            }
                            ** GOTO lbl-1000
                        
                            {
                                v193 = var83_57;
                                v194 = var82_52 == -2;
                            }
                            
                            v195 = new Object[3];
                            v195[2] = var54_28;
                            v195[1] = v194;
                            v195[0] = v193;
                            ZkmStringPool.a("r", (Object)v195, (long)5485270558245996198L, (long)var2_2);
                            v196 = new Object[2];
                            v196[1] = "Air placing";
                            v196[0] = var68_35;
                            ZkmStringPool.a("r", (Object)v196, (long)5559110383040943400L, (long)var2_2);
                        
lbl-1000:
                            // 1 sources

                            {
                                v199 = var1_1;
                                v200 = this;
                                v201 = VanillaPacketMode.Packet;
                                v202 = this.A.w.a();
                                v203 = this.A.D.a() != TickPacketMode2.Off;
                            }
                            
                            v204 = var83_57;
                            v205 = var82_52 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                        
                            var74_53 = v205;
                            var75_54 = v204;
                            var76_55 = v203;
                            var77_56 = v202;
                            v207 = new Object[7];
                            v207[6] = var74_53;
                            v207[5] = var75_54;
                            v207[4] = var76_55;
                            v207[3] = var77_56;
                            v207[2] = var40_21;
                            v207[1] = v201;
                            v207[0] = v200;
                            v199.e(v207);
                            v208 = new Object[2];
                            v208[1] = "Normal placing";
                            v208[0] = var68_35;
                            ZkmStringPool.a("r", (Object)v208, (long)5559110383040943400L, (long)var2_2);
                            
                            this.aa.a(new Object[0]);
                            this.ad = this.A.b(new Object[0]);
                            v209 = new Object[1];
                            v209[0] = var30_16;
                            if (PacketComponent2.a(v209) != null) {
                            }
                            ** GOTO lbl896
                        
                            v211 = new Object[1];
                            v211[0] = var66_34;
                            v212 = new Object[1];
                            v212[0] = var30_16;
                            var95_64 = ZkmStringPool.a("r", (Object)new Object[0], (long)5529962158470224344L, (long)var2_2).d.a;
                            var96_65 = PacketComponent2.a((Object[])v212).c;
                            var97_66 = PacketComponent2.b(v211);
                            v213 = new Object[2];
                            v213[1] = "Placed block, Slot: " + var97_66 + ", Module: " + var96_65 + ", Last selected slot: " + var95_64;
                            v213[0] = var68_35;
                            ZkmStringPool.a("r", (Object)v213, (long)5559110383040943400L, (long)var2_2);
                            
                            break block327;
lbl896:
                            // 1 sources

                            v214 = new Object[2];
                            v214[1] = "Placed block without swapping, Last selected slot: " + ZkmStringPool.a("r", (Object)new Object[0], (long)5529962158470224344L, (long)var2_2).d.a;
                            v214[0] = var68_35;
                            ZkmStringPool.a("r", (Object)v214, (long)5559110383040943400L, (long)var2_2);
                        
                        }
                        
                        ClientComponent131.a.put(var84_58, System.currentTimeMillis());
                        v216 = new Object[2];
                        v216[1] = var83_57;
                        v216[0] = var38_20;
                        this.z.a(v216);
                    
                        {
                            if (!var86_60) continue;
                        }
                        v219 = new Object[2];
                        v219[1] = "Cancelling await for block at " + var84_58.toShortString();
                        v219[0] = var68_35;
                        ZkmStringPool.a("r", (Object)v219, (long)5559110383040943400L, (long)var2_2);
                        ClientComponent131.a.remove(var84_58);
                    }
                    v220 = new Object[1];
                    v220[0] = var46_24;
                    this.P.a(v220);
                    
                    
                    if (!PacketComponent2.b) break block328;
                
                
                    {
                        if (Surround.l.player == null) break block328;
                    }
                    
                    v225 = Surround.l.player.tickCount;
                    v226 = new Object[1];
                    v226[0] = var30_16;
                    v227 = PacketComponent2.a(v226);
                
                    {
                        if (v227 == null) break block329;
                    }
                    v230 = new Object[1];
                    v230[0] = var30_16;
                    v231 = PacketComponent2.a((Object[])v230).c;
                    break block335;
                }
                v231 = "null";
            }
            var98_67 = ZkmStringPool.a("\u00fd", (Object)Surround.l.player.getMainHandItem().getHoverName(), (long)5551192773131847742L, (long)var2_2);
            var99_68 = PacketComponent2.c(new Object[0]);
            var100_69 = v231;
            var101_70 = v225;
            v232 = new Object[2];
            v232[1] = "Sur.onInteract END @" + var101_70 + " swappedMod=" + var100_69 + " stackDepth=" + var99_68 + " mainHand=" + (String)var98_67;
            v232[0] = var64_33;
            PacketComponent2.b(v232);
        }
        this.T = null;
        this.ac = 0;
        
        if (ZkmStringPool.a("r", (long)5595823798636484128L, (long)var2_2) == false) return;
        ZkmStringPool.a("r", (Object)new Module[5], (long)5506743632200479986L, (long)var2_2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder3 singletonHolder3) {
        block6: {
            Surround surround;
            long l;
            long l2;
            block5: {
                l2 = bb ^ 0x766292804155L;
                l = l2 ^ 0x756C2C9DAE2EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6096083137060244450L, (long)l2);
                
                surround = this;
                if (callSite == null) break block5;
            
                {
                    if (!surround.G.a().booleanValue()) break block6;
                }
                surround = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)surround, (Object)objectArray, (long)-6244188270364048475L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String c(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            long l2 = l = bb ^ l;
            long l3 = l2 ^ 0x65119DEAA51L;
            long l4 = l2 ^ 0x63D2B9860244L;
            CallSite callSite = ZkmStringPool.a("r", (long)-5518021615034930156L, (long)l);
            
            Object[] objectArray2 = new Object[13];
            objectArray2[0] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5629823405120120765L, (long)l);
            objectArray2[1] = this.A.u.a();
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            objectArray2[2] = this.A.a(objectArray3);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            objectArray2[3] = this.A.a(objectArray4);
            objectArray2[4] = this.A.D.a();
            objectArray2[5] = this.A.c.a();
            objectArray2[6] = this.A.d(new Object[0]);
            objectArray2[7] = this.A.w.a();
            objectArray2[8] = this.A.F.a();
            objectArray2[9] = this.A.K.a();
            objectArray2[10] = this.A.L.a();
            objectArray2[11] = this.A.b();
            objectArray2[12] = this.A.v.a();
            string = "surround[on=%b swapSetting=%s swapEffective=%s mode=%s attack=%s multiTask=%b rotate=%b vanillaPlace=%b spam=%s shield=%s blocks=%s ghost=%b grimBypass=%b]".formatted(objectArray2);
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-5585071929834061623L, (long)l) == false ? 1 : 0) != 0, (long)-5504017879103196900L, (long)l);
            }
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void m(Object[] objectArray) {
        block6: {
            long l;
            block5: {
                Surround surround;
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0L;
                long l5 = l3 ^ 0x45484D71CD7DL;
                l = l3 ^ 0x7408EB196589L;
                CallSite callSite = ZkmStringPool.a("r", (long)380600087129872944L, (long)l2);
                
                surround = this;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    super.m(objectArray2);
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    if (!ClientComponent80.a(objectArray3)) break block6;
                }
                surround = this;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            surround.ae = AwaitPacketHelper.a(objectArray4);
        }
    }

    private static /* synthetic */ void lambda$onPacketReceive$0(Vec3 vec3) {
        long l = bb ^ 0x48512F2F5374L;
        long l2 = l ^ 0x75F92DB3924AL;
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l2;
        ClientComponent86.b(objectArray);
    }

    static {
        bb = 28638638698014L;
        fb = new HashMap(13);
        x = new Surround();
        y = false;
        S = EntityDimensions.fixed((float)2.0f, (float)2.0f);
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

