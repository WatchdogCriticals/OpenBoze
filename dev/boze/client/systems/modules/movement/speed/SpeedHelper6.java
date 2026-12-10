/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SpeedHelper6
extends ClientComponent64 {
    private int b = 0;
    private double c = 0.0;
    private double d = 0.0;
    private int e = 0;
    private double f = 0.0;
    private long g = 0L;
    private double h;
    private static final long i = 101376772955955L;
    private static final Map n = new HashMap(13);
    private static final long o;

    public SpeedHelper6(Speed speed, long l) {
        super(speed);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            double d;
            block5: {
                SpeedHelper6 speedHelper6;
                long l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x7482B8F779DAL;
                long l4 = l2 ^ 0x444DDE9571C5L;
                this.b = 4;
                CallSite callSite = ZkmStringPool.a("r", (long)-5501999434920545858L, (long)l);
                
                speedHelper6 = this;
                d = 0.0;
                if (callSite != null) break block5;
            
                {
                    speedHelper6.d = d;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (!ClientComponent80.a(objectArray2)) break block6;
                }
                speedHelper6 = this;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                d = ClientComponent94.a(objectArray3);
            }
            speedHelper6.c = d;
        }
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l2;
        ModuleHelper5.b(objectArray2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [78[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    public void d(Object[] var1_1) {
        block17: {
            block16: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (ModuleState20)var1_1[1];
                v0 = var2_2;
                var5_4 = v0 ^ 43252727918048L;
                var7_5 = v0 ^ 60655324019312L;
                var9_6 = v0 ^ 91696793158030L;
                var11_7 = ZkmStringPool.a("r", (long)8323387219902984600L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var7_5;
                v2 = ClientComponent94.m(v1);
            
                {
                    if (v2) ** GOTO lbl-1000
                }
                this.c = 0.0;
                SpeedHelper6.l.player.setDeltaMovement(0.0, SpeedHelper6.l.player.getDeltaMovement().y, 0.0);
                v7 = new Object[2];
                v7[1] = this.a;
                v7[0] = var5_4;
                ModuleHelper5.b(v7);
                break block17;
lbl-1000:
                // 1 sources

                {
                    v8 = this.a.B.a();
                }
                
                if (!v8) break block16;
                v9 = new Object[4];
                v9[3] = var9_6;
                v9[2] = this.a.C.a(new Object[0]) + 5.0E-4;
                v9[1] = 69;
                v9[0] = this.a;
                ModuleHelper5.a(v9);
                break block17;
            
            }
            v12 = new Object[2];
            v12[1] = this.a;
            v12[0] = var5_4;
            ModuleHelper5.b(v12);
        }
        var12_8 = SpeedHelper6.l.player.getX() - SpeedHelper6.l.player.xo;
        var14_9 = SpeedHelper6.l.player.getZ() - SpeedHelper6.l.player.zo;
        
        this.d = Math.sqrt(var12_8 * var12_8 + var14_9 * var14_9);
        if (ZkmStringPool.a("r", (long)8131431681714651756L, (long)var2_2) != false) return;
        ZkmStringPool.a("r", (Object)"WSRQmc", (long)8193403834784088647L, (long)var2_2);
        return;
    
    }

    @Override
    public void e(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        BooleanState2 booleanState2 = (BooleanState2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState15 moduleState15 = (ModuleState15)objectArray[1];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] objectArray) {
        Object object;
        long l;
        block7: {
            BooleanState booleanState = (BooleanState)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = l;
            long l3 = l2 ^ 0x150066001B71L;
            long l4 = l2 ^ 0x5E496990E293L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3277566398672580455L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3404772534598043647L, (long)l);
            if (callSite != null) break block7;
        
            {
                if (object == false) return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            object = ClientComponent94.m(objectArray3);
        }
        
        if (object == false) return;
        booleanState.f = true;
        SpeedHelper6.l.player.setSprinting(true);
        ((LivingEntityAccessor)SpeedHelper6.l.player).setJumpCooldown(0);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = i ^ l;
            callSite = ZkmStringPool.a("r", (long)8008452108909538617L, (long)l);
            
            bl = SpeedHelper6.l.level.noCollision(SpeedHelper6.l.player.getBoundingBox().setMinY(this.h + 2.0).setMaxY(this.h + 2.21));
            if (callSite != null) break block7;
        
            {
                if (bl) return false;
            }
            bl = SpeedHelper6.l.level.noCollision(SpeedHelper6.l.player.getBoundingBox().setMinY(this.h).setMaxY(this.h + 1.8));
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x6516A234ADF9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5692996016884711794L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

