/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.systems.modules.render.Trajectories;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ClientHelper23 {
    public final List a;
    private final List b;
    private final Vector3d c;
    public final LongState16 d;
    public BlockHitResult e;
    public Entity f;
    public int g;
    public final Trajectories h;
    private static final long i = 8500217759549L;
    private static final long j;

    public ClientHelper23(Trajectories trajectories) {
        Trajectories trajectories2 = trajectories;
        Objects.requireNonNull(trajectories2);
        this.h = trajectories2;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new Vector3d();
        this.d = new LongState16();
        this.g = -1;
    }

    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-3908041361061276257L, (long)l);
            block2: while (iterator.hasNext()) {
                Vector3d vector3d = (Vector3d)iterator.next();
                
                this.h.Y.a(new Object[]{vector3d});
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != false) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (l < 0L);
                break;
            
            }
            this.a.clear();
            this.b.clear();
            this.e = null;
            this.f = null;
            this.g = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block18: {
            block19: {
                block17: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (Boolean)var1_1[1];
                    v0 = var2_2 = ClientHelper23.i ^ var2_2;
                    var5_4 = v0 ^ 62883219098747L;
                    var7_5 = v0 ^ 129330963446636L;
                    var9_6 = v0 ^ 20459813132501L;
                    var11_7 = v0 ^ 139650500748630L;
                    var13_8 = v0 ^ 114812813355160L;
                    v1 = ZkmStringPool.a("r", (long)-7372510951492368909L, (long)var2_2);
                    v2 = new Object[1];
                    v2[0] = var11_7;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-7205840882778071899L, (long)var2_2);
                    var15_9 = v1;
                    v3 = new Object[1];
                    v3[0] = var5_4;
                    var16_10 = ((Vector3d)this.h.Y.a(v3)).set((Vector3dc)this.h.X.d);
                    
                    if (var15_9 != false) break block17;
                
                    {
                        if (!var4_3) ** GOTO lbl39
                    }
                    v6 = new Object[2];
                    v6[1] = ClientComponent76.e.subtract(var16_10.x, var16_10.y, var16_10.z);
                    v6[0] = this.c;
                    EntityHelper12.a(v6);
                }
                
                if (var2_2 <= 0L) break block18;
                if (var15_9 == false) break block19;
lbl39:
                // 2 sources

                this.c.set(0.0, 0.0, 0.0);
            
            }
            v8 = new Object[2];
            v8[1] = var16_10;
            v8[0] = var9_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-7410143732425168756L, (long)var2_2);
        }
        var17_11 = System.nanoTime();
        while (System.nanoTime() - var17_11 < ClientHelper23.j) {
            block20: {
                block21: {
                    block22: {
                        v9 = new Object[1];
                        v9[0] = var13_8;
                        var19_12 = this.h.X.a(v9);
                        
                        v10 = var15_9;
                        if (var2_2 <= 0L) break block20;
                        if (v10 != false) break block21;
                    
                        {
                            if (var19_12 == null) break block22;
                            v14 = new Object[2];
                            v14[1] = var7_5;
                            v14[0] = var19_12;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-7350443038040486926L, (long)var2_2);
                            if (var15_9 == false) break;
                        }
                    }
                    v15 = new Object[1];
                    v15[0] = var11_7;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-7205840882778071899L, (long)var2_2);
                }
                v10 = var15_9;
            }
            if (v10 == false) continue;
        }
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = i ^ l) ^ 0x4188D5E76E10L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.a.add(((Vector3d)this.h.Y.a(objectArray2)).set((Vector3dc)this.h.X.d));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        l = i ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-8770899390877410789L, (long)l);
        this.a.add(vector3d);
        CallSite callSite2 = callSite;
        
        bl = this.h.L.a();
        if (callSite2 != false) return;
    
        {
            if (!bl) return;
        }
        bl = this.b.add(System.currentTimeMillis());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        HitResult.Type type;
        HitResult.Type type2;
        long l;
        long l2;
        HitResult hitResult;
        block9: {
            block10: {
                hitResult = (HitResult)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = i ^ l2) ^ 0x4B2A09B8702AL;
                CallSite callSite = ZkmStringPool.a("r", (long)2737878798854355362L, (long)l2);
                
                type2 = hitResult.getType();
                type = HitResult.Type.BLOCK;
                if (callSite != false) break block9;
            
                {
                    if (type2 != type) break block10;
                }
                this.e = (BlockHitResult)hitResult;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = hitResult.getLocation();
                objectArray3[0] = (Vector3d)this.h.Y.a(objectArray2);
                this.a.add(EntityHelper12.a(objectArray3));
                return;
            }
            type2 = hitResult.getType();
            type = HitResult.Type.ENTITY;
        }
        
        if (type2 != type) return;
        this.f = ((EntityHitResult)hitResult).getEntity();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = hitResult.getLocation();
        objectArray5[0] = (Vector3d)this.h.Y.a(objectArray4);
        this.a.add(EntityHelper12.a(objectArray5).add(0.0, (double)(this.f.getBbHeight() / 2.0f), 0.0));
        return;
    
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
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x1EB8E1081BDCL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7922315010723759977L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

