/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IdleArmedMode;
import dev.boze.client.gui.components.ClientComponent115;
import dev.boze.client.utils.PacketHelper2;
import dev.boze.client.utils.access.ClientAccessor15;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord24;
import dev.boze.client.utils.state.LongState22;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.IntBinaryOperator;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class PacketComponent1
implements MinecraftAccessor {
    private final ClientAccessor15 a;
    private final PacketHelper2 b = new PacketHelper2();
    private final ClientComponent115 c = new ClientComponent115();
    private final AtomicInteger d = new AtomicInteger(-1);
    private final AtomicReference e = new AtomicReference();
    private IdleArmedMode f = IdleArmedMode.Idle;
    private int g;
    private int h;
    private int i;
    private int j;
    private Vec3 k;
    private int m;
    private boolean n;
    private int o = -1;
    private double p;
    private int q;
    private static final long r = 84891614718270L;
    private static final Map u = new HashMap(13);

    public PacketComponent1(ClientAccessor15 clientAccessor15) {
        this.a = clientAccessor15;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block5: {
            long l;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = r ^ l2) ^ 0x2F65A24719B6L;
                CallSite callSite = ZkmStringPool.a("r", (long)6388313414927700360L, (long)l2);
                
                if (callSite == null) break block5;
            
                {
                    if (PacketComponent1.l.player == null) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = PacketComponent1.l.player.onGround();
                objectArray2[0] = PacketComponent1.l.player.position();
                ZkmStringPool.a("\u00fd", (Object)this.b, (Object)objectArray2, (long)6426428633977542555L, (long)l2);
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6581307969318484799L, (long)l2);
            this.o = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block22: {
            PacketComponent1 packetComponent1;
            long l;
            block20: {
                block21: {
                    PacketComponent1 packetComponent12;
                    CallSite callSite;
                    long l2;
                    block18: {
                        block19: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = r ^ l2) ^ 0x7B46FEB6ECAEL;
                            callSite = ZkmStringPool.a("r", (long)7507425145215901952L, (long)l2);
                            
                            packetComponent1 = this;
                            if (callSite == null) break block18;
                        
                            {
                                if (packetComponent1.f == IdleArmedMode.Idle) break block19;
                            }
                            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"jump: dropped while %s", (Object)new Object[]{this.f}, (long)7754807348383114348L, (long)l2);
                        }
                        this.f = IdleArmedMode.Idle;
                        packetComponent1 = this;
                    }
                    
                    if (callSite == null) break block20;
                
                    {
                        if (packetComponent1.n) break block21;
                        packetComponent12 = this;
                    }
                    if (!packetComponent12.c.a(new Object[0])) break block22;
                }
                packetComponent1 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            packetComponent1.c.c(objectArray2);
        }
        this.n = false;
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = r ^ l) ^ 0x7A9A72CC7019L;
        CallSite callSite = ZkmStringPool.a("r", (long)3533228713630742567L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)3673482939546964624L, (long)l);
        this.f = IdleArmedMode.Armed;
        this.g = PacketComponent1.l.player.tickCount;
        this.d.set(-1);
        CallSite callSite2 = callSite;
        
        this.e.set(null);
        this.o = -1;
        if (ZkmStringPool.a("r", (long)3746276022008080501L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)"e0Kdn", (long)3487043183668739657L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        Packet packet;
        long l;
        long l2;
        block10: {
            l2 = (Long)objectArray[0];
            Packet packet2 = (Packet)objectArray[1];
            long l3 = l2 = r ^ l2;
            long l4 = l3 ^ 0x5BE740B8E668L;
            l = l3 ^ 0x74FD607B40ABL;
            CallSite callSite = ZkmStringPool.a("r", (long)237783269151967843L, (long)l2);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = packet2;
            objectArray2[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this.b, (Object)objectArray2, (long)41987672348258239L, (long)l2);
            CallSite callSite2 = callSite;
            
            if (this.f != IdleArmedMode.Armed) return;
        
            {
                packet = packet2;
                if (callSite2 == null) break block10;
                if (!(packet instanceof ServerboundUseItemPacket)) return;
            }
            packet = packet2;
        }
        ServerboundUseItemPacket serverboundUseItemPacket = (ServerboundUseItemPacket)packet;
        
        if (l2 <= 0L) return;
        if (ZkmStringPool.a("\u00fd", (Object)serverboundUseItemPacket, (long)80432153839562191L, (long)l2) != InteractionHand.MAIN_HAND) return;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = serverboundUseItemPacket;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1272187413848256L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        var4_2 = (Packet)var1_1[0];
        var2_3 = (Long)var1_1[1];
        var2_3 = PacketComponent1.r ^ var2_3;
        var5_4 = ZkmStringPool.a("r", (long)-328488053347356065L, (long)var2_3);
        
        if (var4_2 instanceof ClientboundBlockChangedAckPacket) {
        }
        ** GOTO lbl-1000
    
        var6_5 = (ClientboundBlockChangedAckPacket)var4_2;
        
        this.d.accumulateAndGet((int)ZkmStringPool.a("\u00fd", (Object)var6_5, (long)-386170906618511106L, (long)var2_3), (IntBinaryOperator)LambdaMetafactory.metafactory(null, null, null, (II)I, max(int int ), (II)I)());
        if (var2_3 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            if (var4_2 instanceof ClientboundExplodePacket == false) return;
        }
        var7_6 = (ClientboundExplodePacket)var4_2;
        
        if (var2_3 < 0L) return;
        if (ZkmStringPool.a("\u00fd", (Object)var7_6, (long)-382092882387918416L, (long)var2_3).isPresent() == false) return;
        this.e.set((Vec3)ZkmStringPool.a("\u00fd", (Object)var7_6, (long)-382092882387918416L, (long)var2_3).get());
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block11: {
            var4_2 = (ServerboundUseItemPacket)var1_1[0];
            var2_3 = (Long)var1_1[1];
            v0 = var2_3 = PacketComponent1.r ^ var2_3;
            var5_4 = v0 ^ 39433310917101L;
            var7_5 = v0 ^ 57718868545530L;
            var9_6 = v0 ^ 126843549556343L;
            var12_7 = PacketComponent1.l.player.position();
            var13_8 = new Vec3(var12_7.x, var12_7.y + (double)PacketComponent1.l.player.getEyeHeight(), var12_7.z);
            v1 = new Object[1];
            v1[0] = var5_4;
            var14_9 = ZkmStringPool.a("\u00fd", (Object)this.b, (Object)v1, (long)7693718681086777668L, (long)var2_3);
            v2 = new Object[3];
            v2[2] = var14_9;
            v2[1] = var9_6;
            v2[0] = new LongState22((double)ZkmStringPool.a("\u00fd", (Object)var4_2, (long)7530939999047979057L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)var4_2, (long)7518628065446707860L, (long)var2_3));
            var15_10 = ZkmStringPool.a("r", (Object)v2, (long)7620802103713730136L, (long)var2_3);
            var11_11 = ZkmStringPool.a("r", (long)7699465789872858102L, (long)var2_3);
            var16_12 = 1;
            while (var16_12 <= 0) {
                block12: {
                    block13: {
                        block14: {
                            block15: {
                                var17_13 = var13_8.add((Vec3)var15_10);
                                var18_14 = PacketComponent1.l.level.clip(new ClipContext(var13_8, var17_13, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, CollisionContext.empty()));
                                
                                v3 = var11_11;
                                if (var2_3 > 0L) {
                                    if (v3 == null) break block11;
                                }
                                ** GOTO lbl41
                            
                                {
                                    v3 = var11_11;
lbl41:
                                    // 2 sources

                                    if (var2_3 <= 0L) break block12;
                                    if (v3 == null) break block13;
                                    if (var2_3 < 0L) break block14;
                                    if (var18_14.getType() == HitResult.Type.MISS) break block15;
                                }
                                this.k = var18_14.getLocation().add(Vec3.atLowerCornerOf((Vec3i)var18_14.getDirection().getUnitVec3i()).scale(0.25));
                                this.j = var16_12;
                                this.h = (int)ZkmStringPool.a("\u00fd", (Object)var4_2, (long)7728750145712924480L, (long)var2_3);
                                this.i = PacketComponent1.l.player.tickCount;
                                this.f = IdleArmedMode.AwaitAck;
                                v7 = new Object[]{};
                                v7[0] = this.h;
                                v8 = new Object[2];
                                v8[1] = var7_5;
                                v8[0] = var15_10;
                                v7[1] = ZkmStringPool.a("r", (Object)v8, (long)7715155583687138936L, (long)var2_3);
                                v9 = new Object[2];
                                v9[1] = var7_5;
                                v9[0] = var14_9;
                                v7[2] = ZkmStringPool.a("r", (Object)v9, (long)7715155583687138936L, (long)var2_3);
                                v7[3] = this.j;
                                v10 = new Object[2];
                                v10[1] = var7_5;
                                v10[0] = this.k;
                                v7[4] = ZkmStringPool.a("r", (Object)v10, (long)7715155583687138936L, (long)var2_3);
                                v7[5] = var12_7.y - this.k.y;
                                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.f>", (Object)v7, (long)7595558271679719066L, (long)var2_3);
                                return;
                            }
                            var13_8 = var17_13;
                        }
                        ++var16_12;
                    }
                    v3 = var11_11;
                }
                if (v3 != null) continue;
            }
            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.f>", (Object)new Object[]{0}, (long)7595558271679719066L, (long)var2_3);
            this.f = IdleArmedMode.Idle;
            if (var2_3 >= 0L) {
                // empty if block
            }
        }
    }

    /*
     * Exception decompiling
     */
    public void g(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [22[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private void h(Object[] objectArray) {
        int n;
        long l;
        int n2;
        long l2;
        block8: {
            block9: {
                l2 = (Long)objectArray[0];
                n2 = (Integer)objectArray[1];
                l = (l2 = r ^ l2) ^ 0x4B4A1DBC4A4DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5603155717883348206L, (long)l2);
                
                n = PacketComponent1.l.player.onGround();
                if (callSite == null) break block8;
            
                {
                    if (n != 0) break block9;
                }
                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.h>", (Object)new Object[]{this.m}, (long)-5652948984629150082L, (long)l2);
                this.f = IdleArmedMode.Idle;
                return;
            }
            n = n2;
        }
        
        if (n < this.m) {
            return;
        }
    
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.c.b(objectArray2);
        this.n = true;
        this.f = IdleArmedMode.Idle;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.h>", (Object)new Object[]{n2}, (long)-5652948984629150082L, (long)l2);
    }

    /*
     * Exception decompiling
     */
    private void i(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Exception decompiling
     */
    private DataRecord24 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    private double a(Object[] objectArray) {
        float f;
        block5: {
            long l = (Long)objectArray[0];
            l = r ^ l;
            float f2 = PacketComponent1.l.level.getBlockState(PacketComponent1.l.player.blockPosition()).getBlock().getJumpFactor();
            CallSite callSite = ZkmStringPool.a("r", (long)7842407847521543674L, (long)l);
            float f3 = PacketComponent1.l.level.getBlockState(PacketComponent1.l.player.getBlockPosBelowThatAffectsMyMovement()).getBlock().getJumpFactor();
            
            f = f2;
            if (callSite == null) break block5;
        
            {
                f = f == 1.0f ? f3 : f2;
            }
        }
        float f4 = f;
        return PacketComponent1.l.player.getAttributeValue(Attributes.JUMP_STRENGTH) * (double)f4 + (double)PacketComponent1.l.player.getJumpBoostPower();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] var1_1) {
        block21: {
            block19: {
                block20: {
                    var2_2 = (Long)var1_1[0];
                    var2_2 = PacketComponent1.r ^ var2_2;
                    var4_3 = ZkmStringPool.a("r", (long)8280045596997450695L, (long)var2_2);
                    
                    v0 = this;
                    if (var4_3 == null) break block19;
                
                    {
                        if (v0.o >= 0) break block20;
                        return;
                    }
                }
                v0 = this.e.getAndSet(null);
            }
            var5_4 = (Vec3)v0;
            var6_5 = PacketComponent1.l.player.tickCount;
            
            v3 = var4_3;
            if (var2_2 > 0L) {
                if (v3 == null) break block21;
            }
            ** GOTO lbl39
        
            {
                if (var5_4 == null) ** GOTO lbl-1000
            }
            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.j>", (Object)new Object[]{var6_5, this.o, this.q, var5_4.y, this.p}, (long)8167707623878753963L, (long)var2_2);
            this.o = -1;
        }
        
        if (var2_2 <= 0L) ** GOTO lbl-1000
        v3 = var4_3;
lbl39:
        // 2 sources

        if (v3 != null) return;
    
lbl-1000:
        // 3 sources

        {
            if (var6_5 <= this.o + 0) return;
        }
        this.o = -1;
    }

    private static String a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.a>", vec3.x, vec3.y, vec3.z);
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

