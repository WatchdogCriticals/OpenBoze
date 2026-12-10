/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MinePrePlaceMode;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.ObsidianBlastProofMode;
import dev.boze.client.enums.SemiStrictMode;
import dev.boze.client.enums.StrictMode4;
import dev.boze.client.enums.TickPacketMode2;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent134;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AwaitPacketHelper
extends ModeComponent3 {
    private final ModeOption C;
    public final ModeOption D;
    public final ToggleOption E;
    public final ModeOption F;
    public final ToggleOption G;
    private final ToggleOption H;
    private final ValueSetting9 I;
    public final ToggleOption J;
    public final ModeOption K;
    public final ModeOption L;
    public final OptionBaseSubclass5 M;
    private final OptionBase[] N;
    private boolean O;
    private final LinkedList P;
    private static final long Q = 14759239845607L;
    private static final Map X = new HashMap(13);

    public AwaitPacketHelper() {
        long l;
        long l2 = l = Q ^ 0x3585B40FE251L;
        long l3 = l2 ^ 0x7D9FAEB13055L;
        long l4 = l2 ^ 0x240AE5FCB92AL;
        long l5 = l2 ^ 0xD6BA3B87E6AL;
        long l6 = l2 ^ 0x391C9886498FL;
        this.C = new ModeOption("Await", SemiStrictMode.Semi, "Await placement confirmation before further placements\n - Off: Don't await\n - Semi: Only await when placing many blocks\n - Strict: Always await\nNot needed on most servers\n", this::a);
        this.D = new ModeOption("Attack", TickPacketMode2.Packet, "Attack crystals in the way of placements\n - Off: Don't attack\n - Tick: Attack on tick\n - Packet: Attack on spawn packet\n", this::a);
        this.E = new ToggleOption("Inhibit", true, l5, "Prevent repeated attacks on the same crystal", (OptionBase)this.D);
        this.F = new ModeOption("Async", StrictMode4.Off, "Place asynchronously after attacking\n - Off: Don't place asynchronously\n - Strict: Place asynchronously till next tick\n - On: Place asynchronously till server responds\nExperimental option - please give feedback\n", l3, (OptionBase)this.D);
        this.G = new ToggleOption("AntiPop", false, l5, "Won't attack crystals that will pop/kill you\nThe enemy can still attack them, damaging you\nIn most cases, it makes sense to leave this off\n", (OptionBase)this.D);
        this.H = new ToggleOption("YawStep", false, "Slow down rotations when attacking crystals in the way", l6, () -> {
            boolean bl;
            long l = Q ^ 0x70BC779E17E8L;
            long l2 = l ^ 0x47D4AAB18C1FL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = this.a(objectArray) == NCPGrimMode2.NCP;
        
            return bl;
        }, this.D);
        this.I = new ValueSetting9("YawAngle", 0.3f, 0.1f, 1.0f, 0.05f, "Maximum angle fraction to rotate by per tick", () -> {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            long l;
            block7: {
                l = Q ^ 0x2ADD89CCA95CL;
                long l2 = l ^ 0x1DB554E332ABL;
                callSite = ZkmStringPool.a("r", (long)3110922416292277052L, (long)l);
                
                awaitPacketHelper = this;
                if (callSite == false) break block7;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    if (awaitPacketHelper.a(objectArray) != NCPGrimMode2.NCP) return false;
                }
                awaitPacketHelper = this;
            }
            
            boolean bl = awaitPacketHelper.H.a();
            if (callSite == false) return bl;
            if (!bl) return false;
            return true;
        
        }, l4, this.D);
        this.J = new ToggleOption("Extension", false, "Extend around players in the way");
        this.K = new ModeOption("Shield", MinePrePlaceMode.Both, "Shield placements from being mined or pre-placed\n - Off: Don't shield\n - Mine: Surround blocks being mined\n - PrePlace: Block positions where there is a pre-placed crystal\n - Both: Do both\nPrePlace only works when Attack is enabled\n");
        this.L = new ModeOption("Filter", ObsidianBlastProofMode.BlastProof, "Filter for blocks to place\n - Obsidian: Only Obsidian\n - BlastProof: Most blast-proof block found\n - Custom: Custom blocks\nTo add or remove custom blocks:\n Use '.set <module> blocklist add <block>' to add\n Use '.set <module> blocklist del <block>' to remove\n Use '.set <module> blocklist list' to list all blocks\n");
        this.M = new OptionBaseSubclass5("BlockList", "Blocks for custom mode");
        this.N = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.C, this.u, this.v, this.w, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M};
        this.O = false;
        this.P = new LinkedList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] var1_1) {
        block22: {
            block21: {
                block20: {
                    block19: {
                        block18: {
                            var4_2 = (Long)var1_1[0];
                            var3_3 = (ClientComponent5)var1_1[1];
                            var2_4 = (Boolean)var1_1[2];
                            var6_5 = (var4_2 = AwaitPacketHelper.Q ^ var4_2) ^ 106428929543258L;
                            var8_6 = ZkmStringPool.a("r", (long)1575496852341495245L, (long)var4_2);
                            
                            v0 = this;
                            if (var8_6 == false) break block18;
                        
                            {
                                v0.O = false;
                                if (!var2_4) ** GOTO lbl37
                            }
                            v0 = this;
                        }
                        
                        if (var8_6 == false) break block19;
                    
                        {
                            v5 = new Object[1];
                            v5[0] = var6_5;
                            if (v0.a(v5) != NCPGrimMode2.NCP) ** GOTO lbl37
                        }
                        v0 = this;
                    }
                    
                    if (v0.H.a().booleanValue()) break block20;
lbl37:
                    // 3 sources

                    return;
                
                }
                var9_7 = ((ClientPlayerEntityAccessor)AwaitPacketHelper.l.player).getLastYawClient();
                var10_8 = Mth.wrapDegrees((float)(var3_3.e - var9_7));
                var11_9 = 180.0f * this.I.a(new Object[0]).floatValue();
                
                if (var8_6 == false) break block21;
            
                {
                    if (!(Math.abs(var10_8) > var11_9)) break block22;
                }
                var3_3.e = var9_7 + var10_8 * (var11_9 / Math.abs(var10_8));
            }
            this.O = true;
        }
    }

    public boolean h(Object[] objectArray) {
        return this.O;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        long l;
        Vec3 vec3;
        long l2;
        block10: {
            AwaitPacketHelper awaitPacketHelper;
            CallSite callSite;
            block9: {
                l2 = (Long)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                long l3 = l2 = Q ^ l2;
                long l4 = l3 ^ 0x78A90805C680L;
                l = l3 ^ 0x753ACD67E9FL;
                callSite = ZkmStringPool.a("r", (long)-2375839668194222313L, (long)l2);
                
                awaitPacketHelper = this;
                if (callSite == false) break block9;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (awaitPacketHelper.a(objectArray2) != NCPGrimMode2.NCP) return false;
                }
                awaitPacketHelper = this;
            }
            
            boolean bl = awaitPacketHelper.H.a();
            if (callSite == false) return bl;
            if (bl) break block10;
            return false;
        
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = vec3;
        float f = ClientComponent102.a(objectArray3)[0];
        float f2 = ((ClientPlayerEntityAccessor)AwaitPacketHelper.l.player).getLastYawClient();
        float f3 = Mth.wrapDegrees((float)(f - f2));
        float f4 = 180.0f * this.I.a(new Object[0]).floatValue();
        
        if (!(Math.abs(f3) > f4)) return false;
        return true;
    
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.N;
    }

    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = Q ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6578573413225519964L, (long)l);
        while (!this.P.isEmpty()) {
            ((Runnable)this.P.poll()).run();
            if (callSite != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] var1_1) {
        block79: {
            block80: {
                block78: {
                    block76: {
                        block81: {
                            block77: {
                                block75: {
                                    var4_2 = (BlockPos)var1_1[0];
                                    var9_3 = (SlotComponent3)var1_1[1];
                                    var2_4 = (Integer)var1_1[2];
                                    var8_5 = (Integer)var1_1[3];
                                    var3_6 = (Vec3)var1_1[4];
                                    var7_7 = (AABB)var1_1[5];
                                    var5_8 = (Long)var1_1[6];
                                    v0 = var5_8 = AwaitPacketHelper.Q ^ var5_8;
                                    var10_9 = v0 ^ 116127717817405L;
                                    var12_10 = v0 ^ 2743801008163L;
                                    var14_11 = v0 ^ 36507236663494L;
                                    var16_12 = v0 ^ 119169354695820L;
                                    var18_13 = v0 ^ 69044437211030L;
                                    var20_14 = v0 ^ 68241606194302L;
                                    var22_15 = v0 ^ 34967719787982L;
                                    var24_16 = v0 ^ 68497657797207L;
                                    var26_17 = v0 ^ 15216556033264L;
                                    var28_18 = ZkmStringPool.a("r", (long)6939086964223417527L, (long)var5_8);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var10_9;
                                    if (ZkmStringPool.a("r", (Object)v1, (long)7026066392079874771L, (long)var5_8) != false) {
                                        return false;
                                    }
                                
                                    v3 = new Object[3];
                                    v3[2] = var4_2;
                                    v3[1] = null;
                                    v3[0] = var22_15;
                                    var29_19 = this.a(v3);
                                    
                                    if (var29_19 instanceof BlockHitResult == false) return false;
                                
                                    var30_20 = (BlockHitResult)var29_19;
                                    
                                    if (!this.d(new Object[0])) break block75;
                                
                                    var31_21 = var30_20.getBlockPos();
                                    var32_23 = AwaitPacketHelper.l.level.getBlockState(var31_21).isAir();
                                    
                                    v6 = var32_23;
                                
                                    {
                                        if (v6) ** GOTO lbl72
                                        v10 = this.b.a() == NCPGrimMode2.Grim;
                                    }
                                    
                                    v11 = new Object[4];
                                    v11[3] = true;
                                    v11[2] = var30_20.getLocation();
                                    v11[1] = var20_14;
                                    v11[0] = v10;
                                    ClientComponent134.b(v11);
                                    break block75;
lbl72:
                                    // 1 sources

                                    v12 = var8_5;
                                
                                    
                                    v14 = -1;
                                
                                    if (v12 != v14 && var3_6 != null && !var7_7.contains(AwaitPacketHelper.l.player.getEyePosition())) {
                                        v21 = new Object[4];
                                        v21[3] = true;
                                        v21[2] = var3_6;
                                        v21[1] = var20_14;
                                        v21[0] = this.b.a() == NCPGrimMode2.Grim;
                                        ClientComponent134.b(v21);
                                    }
                                }
                                
                                v22 = -1;
                            
                                
                                if (var8_5 == v22) break block76;
                            
                                {
                                    if (var3_6 == null) break block76;
                                    if (!this.G.a().booleanValue()) break block77;
                                }
                                v27 = new Object[3];
                                v27[2] = var3_6;
                                v27[1] = var18_13;
                                v27[0] = AwaitPacketHelper.l.player;
                                v28 = ClientComponent91.c(v27);
                                break block81;
                            }
                            v28 = 0.0;
                        }
                        var31_22 = v28;
                        
                        if (var31_22 > (double)(AwaitPacketHelper.l.player.getHealth() + AwaitPacketHelper.l.player.getAbsorptionAmount())) {
                            return false;
                        }
                    
                        v30 = new Object[3];
                        v30[2] = var16_12;
                        v30[1] = var3_6;
                        v30[0] = var8_5;
                        this.f(v30);
                    }
                    
                    
                    if (var2_4 < 0) break block78;
                
                    v32 = new Object[1];
                    v32[0] = var12_10;
                    v33 = new Object[3];
                    v33[2] = var2_4;
                    v33[1] = var24_16;
                    v33[0] = this.a(v32);
                    var9_3.a(v33);
                
                }
                
                v35 = var2_4 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            
                var31_21 = v35;
                
                if (!this.w.a().booleanValue()) break block79;
            
                
                BooleanState4.m = true;
                v38 = this.D.a();
                v39 = TickPacketMode2.Off;
            
                {
                    if (v38 == v39) break block80;
                }
                BooleanState4.b = true;
            }
            
            AwaitPacketHelper.l.gameMode.useItemOn(AwaitPacketHelper.l.player, (InteractionHand)var31_21, var30_20);
            BooleanState4.m = false;
            v42 = this.D.a();
            v43 = TickPacketMode2.Off;
        
            
            if (v42 == v43) ** GOTO lbl216
            BooleanState4.b = false;
        
        }
        v47 = new Object[3];
        v47[2] = var30_20;
        v47[1] = var31_21;
        v47[0] = var26_17;
        ClientComponent140.a(v47);
lbl216:
        // 3 sources

        AwaitPacketHelper.l.player.connection.send((Packet)new ServerboundSwingPacket((InteractionHand)var31_21));
        
        if (var2_4 >= 0) {
            v48 = new Object[1];
            v48[0] = var14_11;
            var9_3.a(v48);
        }
    
        
        v50 = this.F.a();
    
        {
            if (v50 == StrictMode4.Strict) return true;
        }
        ClientComponent131.a.put(var4_2, System.currentTimeMillis());
        return true;
    }

    /*
     * Exception decompiling
     */
    public void f(Object[] var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] var1_1) {
        block28: {
            block29: {
                var2_2 = (BlockPos)var1_1[0];
                var4_3 = (Long)var1_1[1];
                var3_4 = (BlockPos)var1_1[2];
                var6_5 = (Entity)var1_1[3];
                var4_3 = AwaitPacketHelper.Q ^ var4_3;
                var7_6 = ZkmStringPool.a("r", (long)1604827435271296597L, (long)var4_3);
                
                if (var6_5 == null) {
                    return false;
                }
            
                
                if (this.C.a() == SemiStrictMode.Off) return false;
            
                {
                    v4 = AwaitPacketHelper.l.level.getBlockState(var2_2).isAir();
                    if (var7_6 == false) break block28;
                    if (!v4) break block29;
                    return false;
                }
            }
            v4 = ClientComponent131.a.containsKey(var2_2);
        }
        
        if (var7_6 == false) return v4;
    
        {
            if (v4 == false) return false;
            ** if (this.C.a() != SemiStrictMode.Strict) goto lbl49
        }
lbl48:
        // 1 sources

        return true;
lbl49:
        // 1 sources

        if (this.C.a() != SemiStrictMode.Semi) return false;
        var8_7 = var6_5.getBoundingBox();
        
        v9 = var8_7.contains((double)var3_4.getX() + 0.5, (double)(var3_4.getY() - 1), (double)var3_4.getZ() + 0.5);
    
        {
            if (v9 == false) return false;
            return true;
        }
    }

    public static AABB a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = Q ^ l) ^ 0x5CBFE6E3E124L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = AwaitPacketHelper.l.player;
        objectArray2[0] = l2;
        return AwaitPacketHelper.b(objectArray2);
    }

    public static int c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return Mth.floor((double)(d + 0.5));
    }

    public static AABB b(Object[] objectArray) {
        AABB aABB;
        block4: {
            AABB aABB2;
            block3: {
                long l = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                l = Q ^ l;
                aABB2 = entity.getBoundingBox().contract(1.0E-4, 0.0, 1.0E-4);
                BlockPos blockPos = BlockPos.containing((double)entity.getX(), (double)aABB2.minY, (double)entity.getZ());
                CallSite callSite = ZkmStringPool.a("r", (long)-9177497526380430247L, (long)l);
                
                if (AwaitPacketHelper.l.level.getBlockState(blockPos).getCollisionShape((BlockGetter)AwaitPacketHelper.l.level, blockPos).isEmpty()) break block3;
                aABB = aABB2;
                if (callSite != false) break block4;
            
                double d = aABB.minY - Math.floor(aABB2.minY);
                if (d >= 0.5) {
                    aABB2 = aABB2.move(0.0, 1.0 - d + 0.005, 0.0);
                }
            }
            aABB = aABB2;
        }
        return aABB;
    }

    private static /* synthetic */ void lambda$packetReact$0(Vec3 vec3) {
        long l = Q ^ 0x547A495D15B5L;
        long l2 = l ^ 0x7EB5DF1CBC72L;
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l2;
        ClientComponent86.b(objectArray);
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

