/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.doubles.DoubleArrayList
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ReachCircles
extends Module {
    public static final ReachCircles x;
    private final SliderOption y;
    private final SliderOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ClientColorBindingImpl C;
    private final TargetComponent1 D;
    private static final double E;
    private static final BlockPos.MutableBlockPos F;
    private static final long G;
    private static final Map J;
    private static final long K;

    private ReachCircles() {
        long l;
        long l2 = l = G ^ 0xAAFA3CE54DEL;
        long l3 = l2 ^ 0x5B91C6EF5935L;
        long l4 = l3 >>> 8;
        int n = (int)(l3 << 56 >>> 56);
        long l5 = l2 ^ 0x4CFB8B36A26L;
        super("ReachCircles", "Draws reach circles around entities", HudGraphMode.Render, l5);
        this.y = new SliderOption("Reach", 3.0, 1.0, 10.0, 0.1, "Reach distance");
        this.z = new SliderOption("Range", 10.0, 1.0, 100.0, 0.1, "Range to render reach circles");
        this.A = new ToggleOption("RayTrace", true, "Wraps the circle around solid blocks instead of clipping through them\n");
        this.B = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.C = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.j, "Color of the reach circles");
        this.D = new TargetComponent1(l4, true, (byte)n);
        this.D.f.d(new Object[]{() -> true});
        this.C.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        Jo8AebRenderHelper jo8AebRenderHelper;
        long l;
        long l2;
        long l3;
        long l4;
        block22: {
            boolean bl;
            long l5 = l4 = G ^ 0x65278F8FD6E0L;
            l3 = l5 ^ 0x3C34659B90B3L;
            l2 = l5 ^ 0x1EF9EE0B7B10L;
            long l6 = l5 ^ 0x72CC2B96C9BL;
            l = l5 ^ 0x60B87B8AC36EL;
            long l7 = l5 ^ 0x166A855BD7FFL;
            jo8AebRenderHelper = null;
            CallSite callSite = ZkmStringPool.a("r", (long)3300454943408615825L, (long)l4);
            
            bl = this.B.a();
        
            {
                if (!bl) break block22;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l7;
            objectArray[0] = (int)Shader.x.I.a(new Object[0]);
            ClientComponent71.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            jo8AebRenderHelper = ClientComponent71.a(objectArray2);
        }
        Iterator iterator = ReachCircles.l.level.entitiesForRendering().iterator();
        while (true) {
            double d;
            double d2;
            double d3;
            block23: {
                ReachCircles reachCircles;
                double d4;
                double d5;
                if (!iterator.hasNext()) {
                    return;
                }
                Entity entity = (Entity)iterator.next();
                
                Object[] objectArray = new Object[2];
                objectArray[1] = entity;
                objectArray[0] = l;
                if (!this.D.b(objectArray)) {
                    continue;
                }
            
                double d6 = ReachCircles.l.player.position().distanceTo(entity.position());
                
                d5 = d6;
                d4 = this.z.a(new Object[0]);
            
                {
                    if (d5 > d4) continue;
                }
                d3 = Mth.lerp((double)renderHelper.e, (double)entity.xOld, (double)entity.getX());
                d2 = Mth.lerp((double)renderHelper.e, (double)entity.yOld, (double)entity.getY());
                d = Mth.lerp((double)renderHelper.e, (double)entity.zOld, (double)entity.getZ());
                
                reachCircles = this;
            
                {
                    if (!reachCircles.A.a().booleanValue()) break block23;
                }
                Object[] objectArray = new Object[6];
                objectArray[5] = d;
                objectArray[4] = d2;
                objectArray[3] = d3;
                objectArray[2] = jo8AebRenderHelper;
                objectArray[1] = l2;
                objectArray[0] = renderHelper;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3272159024041443133L, (long)l4);
                continue;
            }
            Object[] objectArray = new Object[6];
            objectArray[5] = l3;
            objectArray[4] = d;
            objectArray[3] = d2;
            objectArray[2] = d3;
            objectArray[1] = jo8AebRenderHelper;
            objectArray[0] = renderHelper;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3393623748927334940L, (long)l4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        Jo8AebRenderHelper jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = l = G ^ l;
        long l3 = l2 ^ 0x62DE2226D218L;
        long l4 = l2 ^ 0x54ECC08D892DL;
        double d4 = this.y.a(new Object[0]);
        CallSite callSite = ZkmStringPool.a("r", (long)4776867694661082646L, (long)l);
        double d5 = 0.0;
        while (d5 < 360.0) {
            CallSite callSite2;
            block6: {
                block7: {
                    block8: {
                        double d6 = d + Math.cos(Math.toRadians(d5)) * d4;
                        double d7 = d3 + Math.sin(Math.toRadians(d5)) * d4;
                        double d8 = d + Math.cos(Math.toRadians(d5 + 1.0)) * d4;
                        double d9 = d3 + Math.sin(Math.toRadians(d5 + 1.0)) * d4;
                        
                        Object[] objectArray2 = new Object[8];
                        objectArray2[7] = l4;
                        objectArray2[6] = this.C.a(new Object[0]);
                        objectArray2[5] = d9;
                        objectArray2[4] = d2;
                        objectArray2[3] = d8;
                        objectArray2[2] = d7;
                        objectArray2[1] = d2;
                        objectArray2[0] = d6;
                        renderHelper.d.n(objectArray2);
                        callSite2 = callSite;
                        if (l <= 0L) break block6;
                        if (callSite2 != false) break block7;
                    
                        {
                            if (jo8AebRenderHelper == null) break block8;
                        }
                        Object[] objectArray3 = new Object[10];
                        objectArray3[9] = Float.valueOf(this.C.a((Object[])new Object[0]).c);
                        objectArray3[8] = Float.valueOf(this.C.a((Object[])new Object[0]).c);
                        objectArray3[7] = this.C.a((Object[])new Object[0]).b;
                        objectArray3[6] = d9;
                        objectArray3[5] = l3;
                        objectArray3[4] = d2;
                        objectArray3[3] = d8;
                        objectArray3[2] = d7;
                        objectArray3[1] = d2;
                        objectArray3[0] = d6;
                        jo8AebRenderHelper.p(objectArray3);
                    }
                    d5 += 1.0;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private void b(Object[] var1_1) {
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

    private static void c(Object[] objectArray) {
        DoubleArrayList doubleArrayList = (DoubleArrayList)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = Math.atan2(d2, d);
        doubleArrayList.add(d3 - 1.0E-4);
        doubleArrayList.add(d3 + 1.0E-4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block19: {
            block18: {
                block17: {
                    block15: {
                        block16: {
                            var6_2 = (BlockPos)var1_1[0];
                            var2_3 = (Double)var1_1[1];
                            var4_4 = (Long)var1_1[2];
                            var4_4 = ReachCircles.G ^ var4_4;
                            var8_5 = ReachCircles.l.level.getBlockState(var6_2);
                            var7_6 = ZkmStringPool.a("r", (long)4998014736946239744L, (long)var4_4);
                            
                            v0 = var8_5;
                            if (var7_6 != false) break block15;
                        
                            {
                                if (!v0.isAir()) break block16;
                                return false;
                            }
                        }
                        v0 = var8_5;
                    }
                    var9_7 = v0.getCollisionShape((BlockGetter)ReachCircles.l.level, var6_2);
                    
                    v3 = var9_7.isEmpty();
                    if (var7_6 != false) return v3;
                    if (!v3) break block17;
                    return false;
                
                }
                var10_8 = var2_3 - (double)var6_2.getY();
                var12_9 = var9_7.min(Direction.Axis.Y);
                var14_10 = var9_7.max(Direction.Axis.Y);
                
                v5 = var10_8 == var12_9 ? 0 : (var10_8 > var12_9 ? 1 : -1);
                v6 = var7_6;
                if (var4_4 >= 0L) {
                    if (v6 != false) break block18;
                }
                ** GOTO lbl51
            
                {
                    if (v5 < 0) break block19;
                }
                v5 = var10_8 == var14_10 ? 0 : (var10_8 < var14_10 ? -1 : 1);
            }
            
            v6 = var7_6;
lbl51:
            // 2 sources

            if (v6 != false) return (boolean)v5;
            if (v5 > 0) break block19;
        
            v5 = (double)true;
            return (boolean)v5;
        }
        v5 = (double)false;
        return (boolean)v5;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        G = 133759404277556L;
        J = new HashMap(13);
        long l = G ^ 0x7377A6854787L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3409461423704635053L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                K = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ReachCircles();
                E = Math.toRadians(6.0);
                F = new BlockPos.MutableBlockPos();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

