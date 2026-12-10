/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState19;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Jo8AebRenderHelper {
    public final ClientComponent63 a;
    public final ClientComponent63 b;
    public final ClientComponent63 c;
    public final ClientComponent63 d;
    public static final long e;
    public final boolean f;
    public final boolean g;
    private boolean h;
    private boolean i;
    private static final long j;
    private static final Map m;

    public Jo8AebRenderHelper() {
        long l = j ^ 0x789241C9CE74L;
        long l2 = l ^ 0x6C4C9D1586DEL;
        this(false, l2, false);
    }

    public Jo8AebRenderHelper(boolean bl, long l, boolean bl2) {
        this.h = false;
        this.i = false;
        this.f = bl;
        this.g = bl2;
        this.a = new ClientComponent63(bl2 ? EspPipelineHelper.a : EspPipelineHelper.c);
        this.b = new ClientComponent63(EspPipelineHelper.c);
        this.c = new ClientComponent63(bl2 ? EspPipelineHelper.b : EspPipelineHelper.d);
        this.d = new ClientComponent63(EspPipelineHelper.d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            block5: {
                Jo8AebRenderHelper jo8AebRenderHelper;
                long l = (Long)objectArray[0];
                long l2 = (l = j ^ l) ^ 0x25E8B6298ECBL;
                CallSite callSite = ZkmStringPool.a("r", (long)1070523473778176490L, (long)l);
                
                jo8AebRenderHelper = this;
                if (callSite != null) break block5;
            
                {
                    if (jo8AebRenderHelper.h) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                this.a.d(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                this.b.d(objectArray3);
                jo8AebRenderHelper = this;
            }
            jo8AebRenderHelper.h = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block6: {
            block5: {
                Jo8AebRenderHelper jo8AebRenderHelper;
                long l = (Long)objectArray[0];
                long l2 = (l = j ^ l) ^ 0x857860D4A02L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3885921679131069149L, (long)l);
                
                jo8AebRenderHelper = this;
                if (callSite != null) break block5;
            
                {
                    if (jo8AebRenderHelper.i) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                this.c.d(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                this.d.d(objectArray3);
                jo8AebRenderHelper = this;
            }
            jo8AebRenderHelper.i = true;
        }
    }

    public void c(Object[] objectArray) {
        PoseStack poseStack = (PoseStack)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = j ^ l) ^ 0x3B29566DBF53L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        objectArray2[0] = poseStack;
        this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        block11: {
            boolean bl;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            RenderTarget renderTarget;
            PoseStack poseStack;
            block9: {
                block10: {
                    poseStack = (PoseStack)objectArray[0];
                    renderTarget = (RenderTarget)objectArray[1];
                    l6 = (Long)objectArray[2];
                    long l7 = l6 = j ^ l6;
                    l5 = l7 ^ 0x54A5884671BDL;
                    l4 = l7 ^ 0x61EAD1CC7EB2L;
                    l3 = l7 ^ 0xB3B05EB7165L;
                    l2 = l7 ^ 0x3CA00C567023L;
                    l = l7 ^ 0x449A2D07948CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7062818373662580021L, (long)l6);
                    
                    bl = this.h;
                    if (callSite != null) break block9;
                
                    {
                        if (!bl) break block10;
                    }
                    Object[] objectArray2 = new Object[5];
                    objectArray2[4] = l;
                    objectArray2[3] = poseStack;
                    objectArray2[2] = this.a;
                    objectArray2[1] = this.a.a(new Object[0]);
                    objectArray2[0] = renderTarget;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    ClientComponent77.b(objectArray2).a(objectArray3);
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = l;
                    objectArray4[3] = poseStack;
                    objectArray4[2] = this.b;
                    objectArray4[1] = this.b.a(new Object[0]);
                    objectArray4[0] = renderTarget;
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l5;
                    ClientComponent77.b(objectArray4).a(objectArray5);
                    this.h = false;
                }
                
                bl = this.i;
            
            }
            
            if (!bl) break block11;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = l;
            objectArray6[3] = poseStack;
            objectArray6[2] = this.c;
            objectArray6[1] = this.c.a(new Object[0]);
            objectArray6[0] = renderTarget;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l4;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l3;
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = ClientComponent70.a(objectArray8);
            objectArray9[2] = l2;
            objectArray9[1] = ClientComponent70.a(objectArray7);
            objectArray9[0] = "u_Texture";
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l5;
            ClientComponent77.b(objectArray6).f(objectArray9).a(objectArray10);
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = l;
            objectArray11[3] = poseStack;
            objectArray11[2] = this.d;
            objectArray11[1] = this.d.a(new Object[0]);
            objectArray11[0] = renderTarget;
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = l4;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l3;
            Object[] objectArray14 = new Object[4];
            objectArray14[3] = ClientComponent70.a(objectArray13);
            objectArray14[2] = l2;
            objectArray14[1] = ClientComponent70.a(objectArray12);
            objectArray14[0] = "u_Texture";
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l5;
            ClientComponent77.b(objectArray11).f(objectArray14).a(objectArray15);
            Jo8AebRenderHelper jo8AebRenderHelper = this;
        
            jo8AebRenderHelper.i = false;
        }
    }

    public void e(Object[] objectArray) {
        AABB aABB = (AABB)objectArray[0];
        long l = (Long)objectArray[1];
        StringState9 stringState9 = (StringState9)objectArray[2];
        long l2 = (l = j ^ l) ^ 0x44AF9414A2B7L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = 0;
        objectArray2[3] = LinesTrianglesMode2.Full;
        objectArray2[2] = l2;
        objectArray2[1] = stringState9;
        objectArray2[0] = aABB;
        this.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] objectArray) {
        boolean bl;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        long l;
        int n;
        long l2;
        StringState9 stringState9;
        block7: {
            long l3;
            LinesTrianglesMode2 linesTrianglesMode2;
            block8: {
                AABB aABB = (AABB)objectArray[0];
                stringState9 = (StringState9)objectArray[1];
                l2 = (Long)objectArray[2];
                linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[3]);
                n = (Integer)objectArray[4];
                long l4 = l2 = j ^ l2;
                l = l4 ^ 0x2C5808423415L;
                long l5 = l4 ^ 0xF9F6823202L;
                long l6 = l4 ^ 0x44A061FCC347L;
                l3 = l4 ^ 0x27A6E1DCCBBL;
                d6 = aABB.minX;
                d5 = aABB.minY;
                CallSite callSite = ZkmStringPool.a("r", (long)5823726401015820259L, (long)l2);
                d4 = aABB.minZ;
                d3 = aABB.maxX;
                d2 = aABB.maxY;
                d = aABB.maxZ;
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                bl = linesTrianglesMode2.b(objectArray2);
                if (callSite != null) break block7;
            
                {
                    if (!bl) break block8;
                }
                Object[] objectArray3 = new Object[9];
                objectArray3[8] = n;
                objectArray3[7] = stringState9;
                objectArray3[6] = l6;
                objectArray3[5] = d;
                objectArray3[4] = d2;
                objectArray3[3] = d3;
                objectArray3[2] = d4;
                objectArray3[1] = d5;
                objectArray3[0] = d6;
                this.h(objectArray3);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            bl = linesTrianglesMode2.a(objectArray4);
        }
        
        if (!bl) return;
        Object[] objectArray5 = new Object[9];
        objectArray5[8] = n;
        objectArray5[7] = stringState9;
        objectArray5[6] = d;
        objectArray5[5] = d2;
        objectArray5[4] = d3;
        objectArray5[3] = d4;
        objectArray5[2] = d5;
        objectArray5[1] = l;
        objectArray5[0] = d6;
        this.k(objectArray5);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] objectArray) {
        boolean bl;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        long l;
        int n;
        float f;
        float f2;
        long l2;
        ClientComponent79 clientComponent79;
        block7: {
            long l3;
            LinesTrianglesMode2 linesTrianglesMode2;
            block8: {
                AABB aABB = (AABB)objectArray[0];
                clientComponent79 = (ClientComponent79)objectArray[1];
                l2 = (Long)objectArray[2];
                linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[3]);
                float f3 = ((Float)objectArray[4]).floatValue();
                float f4 = ((Float)objectArray[5]).floatValue();
                f2 = ((Float)objectArray[6]).floatValue();
                f = ((Float)objectArray[7]).floatValue();
                n = (Integer)objectArray[8];
                long l4 = l2 = j ^ l2;
                long l5 = l4 ^ 0x112539EBFE27L;
                l = l4 ^ 0x113AC576DAF5L;
                long l6 = l4 ^ 0x736F43B802B5L;
                l3 = l4 ^ 0x13A6A174009EL;
                d6 = aABB.minX;
                d5 = aABB.minY;
                d4 = aABB.minZ;
                d3 = aABB.maxX;
                CallSite callSite = ZkmStringPool.a("r", (long)-7136206966888242234L, (long)l2);
                d2 = aABB.maxY;
                d = aABB.maxZ;
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                bl = linesTrianglesMode2.b(objectArray2);
                if (callSite != null) break block7;
            
                {
                    if (!bl) break block8;
                }
                Object[] objectArray3 = new Object[11];
                objectArray3[10] = n;
                objectArray3[9] = Float.valueOf(f4);
                objectArray3[8] = l6;
                objectArray3[7] = Float.valueOf(f3);
                objectArray3[6] = clientComponent79;
                objectArray3[5] = d;
                objectArray3[4] = d2;
                objectArray3[3] = d3;
                objectArray3[2] = d4;
                objectArray3[1] = d5;
                objectArray3[0] = d6;
                this.j(objectArray3);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            bl = linesTrianglesMode2.a(objectArray4);
        }
        
        if (!bl) return;
        Object[] objectArray5 = new Object[11];
        objectArray5[10] = n;
        objectArray5[9] = Float.valueOf(f);
        objectArray5[8] = Float.valueOf(f2);
        objectArray5[7] = clientComponent79;
        objectArray5[6] = d;
        objectArray5[5] = l;
        objectArray5[4] = d2;
        objectArray5[3] = d3;
        objectArray5[2] = d4;
        objectArray5[1] = d5;
        objectArray5[0] = d6;
        this.m(objectArray5);
        return;
    
    }

    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        long l = (Long)objectArray[6];
        StringState9 stringState9 = (StringState9)objectArray[7];
        int n = (Integer)objectArray[8];
        long l2 = (l = j ^ l) ^ 0x64B943B54E90L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(stringState9.c);
        objectArray2[7] = stringState9.b;
        objectArray2[6] = d6;
        objectArray2[5] = d5;
        objectArray2[4] = d4;
        objectArray2[3] = d3;
        objectArray2[2] = l2;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.i(objectArray2);
    }

    public void i(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[6];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        int n = (Integer)objectArray[9];
        long l2 = (l = j ^ l) ^ 0x42AAAE984347L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = n;
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = l2;
        objectArray2[7] = Float.valueOf(f);
        objectArray2[6] = clientComponent79;
        objectArray2[5] = d6;
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.j(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] var1_1) {
        var4_2 = (Double)var1_1[0];
        var6_3 = (Double)var1_1[1];
        var8_4 = (Double)var1_1[2];
        var10_5 = (Double)var1_1[3];
        var12_6 = (Double)var1_1[4];
        var14_7 = (Double)var1_1[5];
        var3_8 = (ClientComponent79)var1_1[6];
        var18_9 = ((Float)var1_1[7]).floatValue();
        var16_10 = (Long)var1_1[8];
        var19_11 = ((Float)var1_1[9]).floatValue();
        var2_12 = (Integer)var1_1[10];
        v0 = var16_10 = Jo8AebRenderHelper.j ^ var16_10;
        var20_13 = v0 ^ 45700986343577L;
        var22_14 = v0 ^ 128250972610226L;
        var24_15 = v0 ^ 4602714543184L;
        v1 = v0 ^ 69848971650519L;
        var26_16 = (int)(v1 >>> 48);
        var27_17 = (int)(v1 << 16 >>> 32);
        var28_18 = (int)(v1 << 48 >>> 48);
        var29_19 = ZkmStringPool.a("r", (long)-6393688364188542860L, (long)var16_10);
        
        if (var3_8 instanceof LYr4ZbCryptoHelper) {
        }
        ** GOTO lbl59
    
        var30_20 = (LYr4ZbCryptoHelper)var3_8;
        
        v3 = new Object[1];
        v3[0] = var24_15;
        this.b(v3);
        v4 = new Object[14];
        v4[13] = var2_12;
        v4[12] = Float.valueOf(var19_11);
        v4[11] = (int)((short)var28_18);
        v4[10] = Float.valueOf(var18_9);
        v4[9] = var30_20;
        v4[8] = var14_7;
        v4[7] = var12_6;
        v4[6] = var10_5;
        v4[5] = var8_4;
        v4[4] = var6_3;
        v4[3] = var27_17;
        v4[2] = var4_2;
        v4[1] = (int)((char)var26_16);
        v4[0] = this.c;
        this.s(v4);
        return;
lbl59:
        // 1 sources

        v5 = var3_8 instanceof ISO88591CryptoHelper2;
    
        
        if (v5) {
        }
        ** GOTO lbl-1000
    
        var31_21 = (ISO88591CryptoHelper2)var3_8;
        
        v8 = new Object[1];
        v8[0] = var20_13;
        this.a(v8);
        v9 = new Object[1];
        v9[0] = var22_14;
        v10 = new Object[14];
        v10[13] = var2_12;
        v10[12] = Float.valueOf(var19_11);
        v10[11] = (int)((short)var28_18);
        v10[10] = Float.valueOf(var18_9);
        v10[9] = var31_21.a(v9);
        v10[8] = var14_7;
        v10[7] = var12_6;
        v10[6] = var10_5;
        v10[5] = var8_4;
        v10[4] = var6_3;
        v10[3] = var27_17;
        v10[2] = var4_2;
        v10[1] = (int)((char)var26_16);
        v10[0] = this.a;
        this.s(v10);
        return;
    
lbl-1000:
        // 1 sources

        {
            if (var3_8 instanceof IntState5 == false) return;
        }
        var32_22 = (IntState5)var3_8;
        v13 = new Object[1];
        v13[0] = var20_13;
        this.a(v13);
        v14 = new Object[14];
        v14[13] = var2_12;
        v14[12] = Float.valueOf(var19_11);
        v14[11] = (int)((short)var28_18);
        v14[10] = Float.valueOf(var18_9);
        v14[9] = var32_22;
        v14[8] = var14_7;
        v14[7] = var12_6;
        v14[6] = var10_5;
        v14[5] = var8_4;
        v14[4] = var6_3;
        v14[3] = var27_17;
        v14[2] = var4_2;
        v14[1] = (int)((char)var26_16);
        v14[0] = this.a;
        this.s(v14);
    }

    public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[6];
        StringState9 stringState9 = (StringState9)objectArray[7];
        int n = (Integer)objectArray[8];
        long l2 = (l = j ^ l) ^ 0x739437424E64L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(stringState9.d);
        objectArray2[7] = stringState9.b;
        objectArray2[6] = l2;
        objectArray2[5] = d6;
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.l(objectArray2);
    }

    public void l(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        long l = (Long)objectArray[6];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        int n = (Integer)objectArray[9];
        long l2 = (l = j ^ l) ^ 0x5F2A351F6CA1L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = n;
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = Float.valueOf(f);
        objectArray2[7] = clientComponent79;
        objectArray2[6] = d6;
        objectArray2[5] = l2;
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.m(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void m(Object[] var1_1) {
        var5_2 = (Double)var1_1[0];
        var7_3 = (Double)var1_1[1];
        var9_4 = (Double)var1_1[2];
        var11_5 = (Double)var1_1[3];
        var13_6 = (Double)var1_1[4];
        var15_7 = (Long)var1_1[5];
        var17_8 = (Double)var1_1[6];
        var4_9 = (ClientComponent79)var1_1[7];
        var19_10 = ((Float)var1_1[8]).floatValue();
        var3_11 = ((Float)var1_1[9]).floatValue();
        var2_12 = (Integer)var1_1[10];
        v0 = var15_7 = Jo8AebRenderHelper.j ^ var15_7;
        var20_13 = v0 ^ 33625778499965L;
        var22_14 = v0 ^ 83309778454745L;
        var24_15 = v0 ^ 25225540716274L;
        var26_16 = v0 ^ 112674740669456L;
        var28_17 = ZkmStringPool.a("r", (long)9152840682282450996L, (long)var15_7);
        
        if (var4_9 instanceof LYr4ZbCryptoHelper) {
        }
        ** GOTO lbl54
    
        var29_18 = (LYr4ZbCryptoHelper)var4_9;
        
        v2 = new Object[1];
        v2[0] = var26_16;
        this.b(v2);
        v3 = new Object[12];
        v3[11] = var2_12;
        v3[10] = Float.valueOf(var3_11);
        v3[9] = Float.valueOf(var19_10);
        v3[8] = var29_18;
        v3[7] = var17_8;
        v3[6] = var13_6;
        v3[5] = var20_13;
        v3[4] = var11_5;
        v3[3] = var9_4;
        v3[2] = var7_3;
        v3[1] = var5_2;
        v3[0] = this.d;
        this.t(v3);
        return;
lbl54:
        // 1 sources

        v4 = var4_9 instanceof ISO88591CryptoHelper2;
    
        
        if (v4) {
        }
        ** GOTO lbl-1000
    
        var30_19 = (ISO88591CryptoHelper2)var4_9;
        
        v7 = new Object[1];
        v7[0] = var22_14;
        this.a(v7);
        v8 = new Object[1];
        v8[0] = var24_15;
        v9 = new Object[12];
        v9[11] = var2_12;
        v9[10] = Float.valueOf(var3_11);
        v9[9] = Float.valueOf(var19_10);
        v9[8] = var30_19.a(v8);
        v9[7] = var17_8;
        v9[6] = var13_6;
        v9[5] = var20_13;
        v9[4] = var11_5;
        v9[3] = var9_4;
        v9[2] = var7_3;
        v9[1] = var5_2;
        v9[0] = this.b;
        this.t(v9);
        return;
    
lbl-1000:
        // 1 sources

        {
            if (var4_9 instanceof IntState5 == false) return;
        }
        var31_20 = (IntState5)var4_9;
        v12 = new Object[1];
        v12[0] = var22_14;
        this.a(v12);
        v13 = new Object[12];
        v13[11] = var2_12;
        v13[10] = Float.valueOf(var3_11);
        v13[9] = Float.valueOf(var19_10);
        v13[8] = var31_20;
        v13[7] = var17_8;
        v13[6] = var13_6;
        v13[5] = var20_13;
        v13[4] = var11_5;
        v13[3] = var9_4;
        v13[2] = var7_3;
        v13[1] = var5_2;
        v13[0] = this.b;
        this.t(v13);
    }

    public void n(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        StringState9 stringState9 = (StringState9)objectArray[6];
        long l = (Long)objectArray[7];
        long l2 = (l = j ^ l) ^ 0x5281D0186232L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = Float.valueOf(stringState9.c);
        objectArray2[8] = Float.valueOf(stringState9.c);
        objectArray2[7] = stringState9.b;
        objectArray2[6] = d6;
        objectArray2[5] = l2;
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.p(objectArray2);
    }

    public void o(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        long l = (Long)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        long l2 = (l = j ^ l) ^ 0x313D08D1F718L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = l2;
        objectArray2[6] = stringState9;
        objectArray2[5] = vec32.z;
        objectArray2[4] = vec32.y;
        objectArray2[3] = vec32.x;
        objectArray2[2] = vec3.z;
        objectArray2[1] = vec3.y;
        objectArray2[0] = vec3.x;
        this.n(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void p(Object[] var1_1) {
        var3_2 = (Double)var1_1[0];
        var5_3 = (Double)var1_1[1];
        var7_4 = (Double)var1_1[2];
        var9_5 = (Double)var1_1[3];
        var11_6 = (Double)var1_1[4];
        var13_7 = (Long)var1_1[5];
        var15_8 = (Double)var1_1[6];
        var17_9 = (ClientComponent79)var1_1[7];
        var2_10 = ((Float)var1_1[8]).floatValue();
        var18_11 = ((Float)var1_1[9]).floatValue();
        v0 = var13_7 = Jo8AebRenderHelper.j ^ var13_7;
        var19_12 = v0 ^ 66598488416076L;
        var21_13 = v0 ^ 45367469897494L;
        var23_14 = v0 ^ 107367699714407L;
        var25_15 = v0 ^ 18885425912709L;
        var27_16 = v0 ^ 126787014822352L;
        var29_17 = ZkmStringPool.a("r", (long)-6300505863651174495L, (long)var13_7);
        
        if (var17_9 instanceof LYr4ZbCryptoHelper) {
        }
        ** GOTO lbl57
    
        var30_18 = (LYr4ZbCryptoHelper)var17_9;
        
        v2 = new Object[1];
        v2[0] = var25_15;
        this.b(v2);
        v3 = new Object[1];
        v3[0] = var21_13;
        this.d.h(v3);
        v4 = new Object[11];
        v4[10] = Float.valueOf(var18_11);
        v4[9] = Float.valueOf(var2_10);
        v4[8] = var30_18;
        v4[7] = var27_16;
        v4[6] = var15_8;
        v4[5] = var11_6;
        v4[4] = var9_5;
        v4[3] = var7_4;
        v4[2] = var5_3;
        v4[1] = var3_2;
        v4[0] = this.d;
        this.v(v4);
        return;
lbl57:
        // 1 sources

        v5 = var17_9 instanceof ISO88591CryptoHelper2;
    
        
        if (v5) {
        }
        ** GOTO lbl-1000
    
        var31_19 = (ISO88591CryptoHelper2)var17_9;
        
        v8 = new Object[1];
        v8[0] = var19_12;
        this.a(v8);
        v9 = new Object[1];
        v9[0] = var21_13;
        this.b.h(v9);
        v10 = new Object[1];
        v10[0] = var23_14;
        v11 = new Object[11];
        v11[10] = Float.valueOf(var18_11);
        v11[9] = Float.valueOf(var2_10);
        v11[8] = var31_19.a(v10);
        v11[7] = var27_16;
        v11[6] = var15_8;
        v11[5] = var11_6;
        v11[4] = var9_5;
        v11[3] = var7_4;
        v11[2] = var5_3;
        v11[1] = var3_2;
        v11[0] = this.b;
        this.v(v11);
        return;
    
lbl-1000:
        // 1 sources

        {
            if (var17_9 instanceof IntState5 == false) return;
        }
        var32_20 = (IntState5)var17_9;
        v14 = new Object[1];
        v14[0] = var19_12;
        this.a(v14);
        v15 = new Object[1];
        v15[0] = var21_13;
        this.b.h(v15);
        v16 = new Object[11];
        v16[10] = Float.valueOf(var18_11);
        v16[9] = Float.valueOf(var2_10);
        v16[8] = var32_20;
        v16[7] = var27_16;
        v16[6] = var15_8;
        v16[5] = var11_6;
        v16[4] = var9_5;
        v16[3] = var7_4;
        v16[2] = var5_3;
        v16[1] = var3_2;
        v16[0] = this.b;
        this.v(v16);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void q(Object[] var1_1) {
        var2_2 = (Double)var1_1[0];
        var4_3 = (Double)var1_1[1];
        var6_4 = (Double)var1_1[2];
        var8_5 = (Double)var1_1[3];
        var10_6 = (Double)var1_1[4];
        var12_7 = (Double)var1_1[5];
        var14_8 = (Double)var1_1[6];
        var16_9 = (Double)var1_1[7];
        var18_10 = (Long)var1_1[8];
        var20_11 = (Double)var1_1[9];
        var23_12 = (ClientComponent79)var1_1[10];
        var22_13 = ((Float)var1_1[11]).floatValue();
        v0 = var18_10 = Jo8AebRenderHelper.j ^ var18_10;
        var24_14 = v0 ^ 78097812748326L;
        var26_15 = v0 ^ 28809680549389L;
        var28_16 = v0 ^ 117341195484399L;
        var30_17 = v0 ^ 32630450893375L;
        var32_18 = ZkmStringPool.a("r", (long)-3460346875057393461L, (long)var18_10);
        
        if (var23_12 instanceof LYr4ZbCryptoHelper) {
        }
        ** GOTO lbl59
    
        var33_19 = (LYr4ZbCryptoHelper)var23_12;
        
        v2 = new Object[1];
        v2[0] = var28_16;
        this.b(v2);
        v3 = new Object[13];
        v3[12] = Float.valueOf(var22_13);
        v3[11] = var33_19;
        v3[10] = var20_11;
        v3[9] = var16_9;
        v3[8] = var14_8;
        v3[7] = var12_7;
        v3[6] = var10_6;
        v3[5] = var8_5;
        v3[4] = var6_4;
        v3[3] = var4_3;
        v3[2] = var30_17;
        v3[1] = var2_2;
        v3[0] = this.c;
        this.r(v3);
        return;
lbl59:
        // 1 sources

        v4 = var23_12 instanceof ISO88591CryptoHelper2;
    
        
        if (v4) {
        }
        ** GOTO lbl-1000
    
        var34_20 = (ISO88591CryptoHelper2)var23_12;
        
        v7 = new Object[1];
        v7[0] = var24_14;
        this.a(v7);
        v8 = new Object[1];
        v8[0] = var26_15;
        v9 = new Object[13];
        v9[12] = Float.valueOf(var22_13);
        v9[11] = var34_20.a(v8);
        v9[10] = var20_11;
        v9[9] = var16_9;
        v9[8] = var14_8;
        v9[7] = var12_7;
        v9[6] = var10_6;
        v9[5] = var8_5;
        v9[4] = var6_4;
        v9[3] = var4_3;
        v9[2] = var30_17;
        v9[1] = var2_2;
        v9[0] = this.a;
        this.r(v9);
        return;
    
lbl-1000:
        // 1 sources

        {
            if (var23_12 instanceof IntState5 == false) return;
        }
        var35_21 = (IntState5)var23_12;
        v12 = new Object[1];
        v12[0] = var24_14;
        this.a(v12);
        v13 = new Object[13];
        v13[12] = Float.valueOf(var22_13);
        v13[11] = var35_21;
        v13[10] = var20_11;
        v13[9] = var16_9;
        v13[8] = var14_8;
        v13[7] = var12_7;
        v13[6] = var10_6;
        v13[5] = var8_5;
        v13[4] = var6_4;
        v13[3] = var4_3;
        v13[2] = var30_17;
        v13[1] = var2_2;
        v13[0] = this.a;
        this.r(v13);
    }

    private void r(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[4];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[6];
        double d6 = (Double)objectArray[7];
        double d7 = (Double)objectArray[8];
        double d8 = (Double)objectArray[9];
        double d9 = (Double)objectArray[10];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[11];
        float f = ((Float)objectArray[12]).floatValue();
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x5AF505273C2BL;
        long l4 = l2 ^ 0x2BD49359927FL;
        long l5 = l2 ^ 0x632DAA1A7D35L;
        long l6 = l2 ^ 0x7D7049E5134FL;
        long l7 = l2 ^ 0x367DB172CE3CL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        IntState5 intState5 = clientComponent79.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l7;
        objectArray3[1] = 3;
        objectArray3[0] = 3;
        clientComponent63.i(objectArray3);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = d3;
        objectArray4[2] = d2;
        objectArray4[1] = d;
        objectArray4[0] = l3;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l6;
        objectArray5[1] = Float.valueOf(f);
        objectArray5[0] = intState5;
        int n = clientComponent63.a(objectArray4).e(objectArray5).a(new Object[0]);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = d6;
        objectArray6[2] = d5;
        objectArray6[1] = d4;
        objectArray6[0] = l3;
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = l6;
        objectArray7[1] = Float.valueOf(f);
        objectArray7[0] = intState5;
        int n2 = clientComponent63.a(objectArray6).e(objectArray7).a(new Object[0]);
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = d9;
        objectArray8[2] = d8;
        objectArray8[1] = d7;
        objectArray8[0] = l3;
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = l6;
        objectArray9[1] = Float.valueOf(f);
        objectArray9[0] = intState5;
        int n3 = clientComponent63.a(objectArray8).e(objectArray9).a(new Object[0]);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = l4;
        objectArray10[2] = n3;
        objectArray10[1] = n2;
        objectArray10[0] = n;
        clientComponent63.c(objectArray10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void s(Object[] objectArray) {
        long l;
        block38: {
            int n;
            int n2;
            int n3;
            int n4;
            long l2;
            long l3;
            int n5;
            ClientComponent63 clientComponent63;
            block37: {
                int n6;
                int n7;
                int n8;
                int n9;
                block36: {
                    block35: {
                        block34: {
                            block33: {
                                block32: {
                                    int n10;
                                    clientComponent63 = (ClientComponent63)objectArray[0];
                                    int n11 = (Integer)objectArray[1];
                                    double d = (Double)objectArray[2];
                                    int n12 = (Integer)objectArray[3];
                                    double d2 = (Double)objectArray[4];
                                    double d3 = (Double)objectArray[5];
                                    double d4 = (Double)objectArray[6];
                                    double d5 = (Double)objectArray[7];
                                    double d6 = (Double)objectArray[8];
                                    ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[9];
                                    float f = ((Float)objectArray[10]).floatValue();
                                    int n13 = (Integer)objectArray[11];
                                    float f2 = ((Float)objectArray[12]).floatValue();
                                    n5 = (Integer)objectArray[13];
                                    long l4 = l = ((long)n11 << 48 | (long)n12 << 32 >>> 16 | (long)n13 << 48 >>> 48) ^ j;
                                    long l5 = l4 ^ 0x1649A700C37CL;
                                    l3 = l4 ^ 0x298C61A1D767L;
                                    long l6 = l4 ^ 0x2F91083D8262L;
                                    long l7 = l4 ^ 0x31CCEBC2EC18L;
                                    long l8 = l4 ^ 0x7AC11355316BL;
                                    l2 = l4 ^ 0x4AC2B020B5E7L;
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l6;
                                    IntState5 intState5 = clientComponent79.a(objectArray2);
                                    CallSite callSite = ZkmStringPool.a("r", (long)4293431807047222436L, (long)l);
                                    Object[] objectArray3 = new Object[3];
                                    objectArray3[2] = l8;
                                    objectArray3[1] = 36;
                                    objectArray3[0] = 8;
                                    clientComponent63.i(objectArray3);
                                    Object[] objectArray4 = new Object[4];
                                    objectArray4[3] = d3;
                                    objectArray4[2] = d2;
                                    objectArray4[1] = d;
                                    objectArray4[0] = l5;
                                    Object[] objectArray5 = new Object[3];
                                    objectArray5[2] = l7;
                                    objectArray5[1] = Float.valueOf(f2);
                                    objectArray5[0] = intState5;
                                    n9 = clientComponent63.a(objectArray4).e(objectArray5).a(new Object[0]);
                                    Object[] objectArray6 = new Object[4];
                                    objectArray6[3] = d6;
                                    objectArray6[2] = d2;
                                    objectArray6[1] = d;
                                    objectArray6[0] = l5;
                                    Object[] objectArray7 = new Object[3];
                                    objectArray7[2] = l7;
                                    objectArray7[1] = Float.valueOf(f2);
                                    objectArray7[0] = intState5;
                                    n8 = clientComponent63.a(objectArray6).e(objectArray7).a(new Object[0]);
                                    Object[] objectArray8 = new Object[4];
                                    objectArray8[3] = d3;
                                    objectArray8[2] = d2;
                                    objectArray8[1] = d4;
                                    objectArray8[0] = l5;
                                    Object[] objectArray9 = new Object[3];
                                    objectArray9[2] = l7;
                                    objectArray9[1] = Float.valueOf(f2);
                                    objectArray9[0] = intState5;
                                    n7 = clientComponent63.a(objectArray8).e(objectArray9).a(new Object[0]);
                                    Object[] objectArray10 = new Object[4];
                                    objectArray10[3] = d6;
                                    objectArray10[2] = d2;
                                    objectArray10[1] = d4;
                                    objectArray10[0] = l5;
                                    Object[] objectArray11 = new Object[3];
                                    objectArray11[2] = l7;
                                    objectArray11[1] = Float.valueOf(f2);
                                    objectArray11[0] = intState5;
                                    n6 = clientComponent63.a(objectArray10).e(objectArray11).a(new Object[0]);
                                    Object[] objectArray12 = new Object[4];
                                    objectArray12[3] = d3;
                                    objectArray12[2] = d5;
                                    objectArray12[1] = d;
                                    objectArray12[0] = l5;
                                    Object[] objectArray13 = new Object[3];
                                    objectArray13[2] = l7;
                                    objectArray13[1] = Float.valueOf(f);
                                    objectArray13[0] = intState5;
                                    n4 = clientComponent63.a(objectArray12).e(objectArray13).a(new Object[0]);
                                    Object[] objectArray14 = new Object[4];
                                    objectArray14[3] = d6;
                                    objectArray14[2] = d5;
                                    objectArray14[1] = d;
                                    objectArray14[0] = l5;
                                    Object[] objectArray15 = new Object[3];
                                    objectArray15[2] = l7;
                                    objectArray15[1] = Float.valueOf(f);
                                    objectArray15[0] = intState5;
                                    n3 = clientComponent63.a(objectArray14).e(objectArray15).a(new Object[0]);
                                    Object[] objectArray16 = new Object[4];
                                    objectArray16[3] = d3;
                                    objectArray16[2] = d5;
                                    objectArray16[1] = d4;
                                    objectArray16[0] = l5;
                                    Object[] objectArray17 = new Object[3];
                                    objectArray17[2] = l7;
                                    objectArray17[1] = Float.valueOf(f);
                                    objectArray17[0] = intState5;
                                    n2 = clientComponent63.a(objectArray16).e(objectArray17).a(new Object[0]);
                                    Object[] objectArray18 = new Object[4];
                                    objectArray18[3] = d6;
                                    objectArray18[2] = d5;
                                    objectArray18[1] = d4;
                                    objectArray18[0] = l5;
                                    Object[] objectArray19 = new Object[3];
                                    objectArray19[2] = l7;
                                    objectArray19[1] = Float.valueOf(f);
                                    objectArray19[0] = intState5;
                                    n = clientComponent63.a(objectArray18).e(objectArray19).a(new Object[0]);
                                    
                                    n10 = n5;
                                
                                    {
                                        if (n10 != 0) break block32;
                                    }
                                    Object[] objectArray20 = new Object[5];
                                    objectArray20[4] = n4;
                                    objectArray20[3] = n3;
                                    objectArray20[2] = n8;
                                    objectArray20[1] = l3;
                                    objectArray20[0] = n9;
                                    clientComponent63.b(objectArray20);
                                    Object[] objectArray21 = new Object[5];
                                    objectArray21[4] = n6;
                                    objectArray21[3] = n;
                                    objectArray21[2] = n2;
                                    objectArray21[1] = l3;
                                    objectArray21[0] = n7;
                                    clientComponent63.b(objectArray21);
                                    Object[] objectArray22 = new Object[5];
                                    objectArray22[4] = n7;
                                    objectArray22[3] = n2;
                                    objectArray22[2] = n4;
                                    objectArray22[1] = l3;
                                    objectArray22[0] = n9;
                                    clientComponent63.b(objectArray22);
                                    Object[] objectArray23 = new Object[5];
                                    objectArray23[4] = n3;
                                    objectArray23[3] = n;
                                    objectArray23[2] = n6;
                                    objectArray23[1] = l3;
                                    objectArray23[0] = n8;
                                    clientComponent63.b(objectArray23);
                                    Object[] objectArray24 = new Object[5];
                                    objectArray24[4] = n8;
                                    objectArray24[3] = n6;
                                    objectArray24[2] = n7;
                                    objectArray24[1] = l3;
                                    objectArray24[0] = n9;
                                    clientComponent63.b(objectArray24);
                                    Object[] objectArray25 = new Object[5];
                                    objectArray25[4] = n2;
                                    objectArray25[3] = n;
                                    objectArray25[2] = n3;
                                    objectArray25[1] = l3;
                                    objectArray25[0] = n4;
                                    clientComponent63.b(objectArray25);
                                    break block38;
                                }
                                Object[] objectArray26 = new Object[3];
                                objectArray26[2] = 32;
                                objectArray26[1] = n5;
                                objectArray26[0] = l2;
                                boolean bl = LongState19.a(objectArray26);
                                
                                
                                if (!bl) break block33;
                            
                                Object[] objectArray27 = new Object[5];
                                objectArray27[4] = n4;
                                objectArray27[3] = n3;
                                objectArray27[2] = n8;
                                objectArray27[1] = l3;
                                objectArray27[0] = n9;
                                clientComponent63.b(objectArray27);
                            
                            }
                            Object[] objectArray28 = new Object[3];
                            objectArray28[2] = 64;
                            objectArray28[1] = n5;
                            objectArray28[0] = l2;
                            
                            
                            if (!LongState19.a(objectArray28)) break block34;
                        
                            Object[] objectArray29 = new Object[5];
                            objectArray29[4] = n6;
                            objectArray29[3] = n;
                            objectArray29[2] = n2;
                            objectArray29[1] = l3;
                            objectArray29[0] = n7;
                            clientComponent63.b(objectArray29);
                        
                        }
                        Object[] objectArray30 = new Object[3];
                        objectArray30[2] = 8;
                        objectArray30[1] = n5;
                        objectArray30[0] = l2;
                        
                        
                        if (!LongState19.a(objectArray30)) break block35;
                    
                        Object[] objectArray31 = new Object[5];
                        objectArray31[4] = n7;
                        objectArray31[3] = n2;
                        objectArray31[2] = n4;
                        objectArray31[1] = l3;
                        objectArray31[0] = n9;
                        clientComponent63.b(objectArray31);
                    
                    }
                    Object[] objectArray32 = new Object[3];
                    objectArray32[2] = 16;
                    objectArray32[1] = n5;
                    objectArray32[0] = l2;
                    
                    
                    if (!LongState19.a(objectArray32)) break block36;
                
                    Object[] objectArray33 = new Object[5];
                    objectArray33[4] = n3;
                    objectArray33[3] = n;
                    objectArray33[2] = n6;
                    objectArray33[1] = l3;
                    objectArray33[0] = n8;
                    clientComponent63.b(objectArray33);
                
                }
                Object[] objectArray34 = new Object[3];
                objectArray34[2] = 4;
                objectArray34[1] = n5;
                objectArray34[0] = l2;
                
                
                if (!LongState19.a(objectArray34)) break block37;
            
                Object[] objectArray35 = new Object[5];
                objectArray35[4] = n8;
                objectArray35[3] = n6;
                objectArray35[2] = n7;
                objectArray35[1] = l3;
                objectArray35[0] = n9;
                clientComponent63.b(objectArray35);
            
            }
            Object[] objectArray36 = new Object[3];
            objectArray36[2] = 2;
            objectArray36[1] = n5;
            objectArray36[0] = l2;
            
            if (LongState19.a(objectArray36)) {
                Object[] objectArray37 = new Object[5];
                objectArray37[4] = n2;
                objectArray37[3] = n;
                objectArray37[2] = n3;
                objectArray37[1] = l3;
                objectArray37[0] = n4;
                clientComponent63.b(objectArray37);
            }
        
        }
        
        if (ZkmStringPool.a("r", (long)4200271047881580994L, (long)l) == false) return;
        ZkmStringPool.a("r", (Object)"Jo8Aeb", (long)4264808544835713125L, (long)l);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void t(Object[] objectArray) {
        boolean bl;
        IntState5 intState5;
        long l;
        float f;
        double d;
        double d2;
        long l2;
        double d3;
        double d4;
        ClientComponent63 clientComponent63;
        block161: {
            CallSite callSite;
            long l3;
            int n;
            block159: {
                block160: {
                    boolean bl2;
                    double d5;
                    block157: {
                        block158: {
                            boolean bl3;
                            block155: {
                                block156: {
                                    boolean bl4;
                                    block153: {
                                        block154: {
                                            boolean bl5;
                                            float f2;
                                            double d6;
                                            block151: {
                                                block152: {
                                                    boolean bl6;
                                                    block149: {
                                                        block150: {
                                                            boolean bl7;
                                                            block147: {
                                                                block148: {
                                                                    boolean bl8;
                                                                    block145: {
                                                                        block146: {
                                                                            boolean bl9;
                                                                            block143: {
                                                                                block144: {
                                                                                    boolean bl10;
                                                                                    block141: {
                                                                                        block142: {
                                                                                            boolean bl11;
                                                                                            block139: {
                                                                                                block140: {
                                                                                                    boolean bl12;
                                                                                                    clientComponent63 = (ClientComponent63)objectArray[0];
                                                                                                    d4 = (Double)objectArray[1];
                                                                                                    d6 = (Double)objectArray[2];
                                                                                                    d5 = (Double)objectArray[3];
                                                                                                    d3 = (Double)objectArray[4];
                                                                                                    l2 = (Long)objectArray[5];
                                                                                                    d2 = (Double)objectArray[6];
                                                                                                    d = (Double)objectArray[7];
                                                                                                    ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[8];
                                                                                                    f = ((Float)objectArray[9]).floatValue();
                                                                                                    f2 = ((Float)objectArray[10]).floatValue();
                                                                                                    n = (Integer)objectArray[11];
                                                                                                    long l4 = l2 = j ^ l2;
                                                                                                    l = l4 ^ 0x4A58F524D1A7L;
                                                                                                    long l5 = l4 ^ 0x6CD76942CE88L;
                                                                                                    l3 = l4 ^ 0x984D15FF90DL;
                                                                                                    Object[] objectArray2 = new Object[1];
                                                                                                    objectArray2[0] = l5;
                                                                                                    intState5 = clientComponent79.a(objectArray2);
                                                                                                    callSite = ZkmStringPool.a("r", (long)8610625465936676942L, (long)l2);
                                                                                                    
                                                                                                    Object[] objectArray3 = new Object[3];
                                                                                                    objectArray3[2] = 32;
                                                                                                    objectArray3[1] = n;
                                                                                                    objectArray3[0] = l3;
                                                                                                    bl = LongState19.a(objectArray3);
                                                                                                    if (callSite != null) break block139;
                                                                                                
                                                                                                    {
                                                                                                        if (!bl) break block140;
                                                                                                        Object[] objectArray4 = new Object[3];
                                                                                                        objectArray4[2] = 8;
                                                                                                        objectArray4[1] = n;
                                                                                                        objectArray4[0] = l3;
                                                                                                        bl12 = LongState19.a(objectArray4);
                                                                                                    }
                                                                                                    if (bl12) {
                                                                                                        Object[] objectArray5 = new Object[12];
                                                                                                        objectArray5[11] = Float.valueOf(f);
                                                                                                        objectArray5[10] = Float.valueOf(f2);
                                                                                                        objectArray5[9] = intState5;
                                                                                                        objectArray5[8] = intState5;
                                                                                                        objectArray5[7] = l;
                                                                                                        objectArray5[6] = d5;
                                                                                                        objectArray5[5] = d2;
                                                                                                        objectArray5[4] = d4;
                                                                                                        objectArray5[3] = d5;
                                                                                                        objectArray5[2] = d6;
                                                                                                        objectArray5[1] = d4;
                                                                                                        objectArray5[0] = clientComponent63;
                                                                                                        this.x(objectArray5);
                                                                                                    }
                                                                                                }
                                                                                                Object[] objectArray6 = new Object[3];
                                                                                                objectArray6[2] = 32;
                                                                                                objectArray6[1] = n;
                                                                                                objectArray6[0] = l3;
                                                                                                bl = LongState19.a(objectArray6);
                                                                                            }
                                                                                            
                                                                                            if (callSite != null) break block141;
                                                                                        
                                                                                            {
                                                                                                if (!bl) break block142;
                                                                                                Object[] objectArray7 = new Object[3];
                                                                                                objectArray7[2] = 16;
                                                                                                objectArray7[1] = n;
                                                                                                objectArray7[0] = l3;
                                                                                                bl11 = LongState19.a(objectArray7);
                                                                                            }
                                                                                            if (bl11) {
                                                                                                Object[] objectArray8 = new Object[12];
                                                                                                objectArray8[11] = Float.valueOf(f);
                                                                                                objectArray8[10] = Float.valueOf(f2);
                                                                                                objectArray8[9] = intState5;
                                                                                                objectArray8[8] = intState5;
                                                                                                objectArray8[7] = l;
                                                                                                objectArray8[6] = d;
                                                                                                objectArray8[5] = d2;
                                                                                                objectArray8[4] = d4;
                                                                                                objectArray8[3] = d;
                                                                                                objectArray8[2] = d6;
                                                                                                objectArray8[1] = d4;
                                                                                                objectArray8[0] = clientComponent63;
                                                                                                this.x(objectArray8);
                                                                                            }
                                                                                        }
                                                                                        Object[] objectArray9 = new Object[3];
                                                                                        objectArray9[2] = 64;
                                                                                        objectArray9[1] = n;
                                                                                        objectArray9[0] = l3;
                                                                                        bl = LongState19.a(objectArray9);
                                                                                    }
                                                                                    
                                                                                    if (callSite != null) break block143;
                                                                                
                                                                                    {
                                                                                        if (!bl) break block144;
                                                                                        Object[] objectArray10 = new Object[3];
                                                                                        objectArray10[2] = 8;
                                                                                        objectArray10[1] = n;
                                                                                        objectArray10[0] = l3;
                                                                                        bl10 = LongState19.a(objectArray10);
                                                                                    }
                                                                                    if (bl10) {
                                                                                        Object[] objectArray11 = new Object[12];
                                                                                        objectArray11[11] = Float.valueOf(f);
                                                                                        objectArray11[10] = Float.valueOf(f2);
                                                                                        objectArray11[9] = intState5;
                                                                                        objectArray11[8] = intState5;
                                                                                        objectArray11[7] = l;
                                                                                        objectArray11[6] = d5;
                                                                                        objectArray11[5] = d2;
                                                                                        objectArray11[4] = d3;
                                                                                        objectArray11[3] = d5;
                                                                                        objectArray11[2] = d6;
                                                                                        objectArray11[1] = d3;
                                                                                        objectArray11[0] = clientComponent63;
                                                                                        this.x(objectArray11);
                                                                                    }
                                                                                }
                                                                                Object[] objectArray12 = new Object[3];
                                                                                objectArray12[2] = 64;
                                                                                objectArray12[1] = n;
                                                                                objectArray12[0] = l3;
                                                                                bl = LongState19.a(objectArray12);
                                                                            }
                                                                            
                                                                            if (callSite != null) break block145;
                                                                        
                                                                            {
                                                                                if (!bl) break block146;
                                                                                Object[] objectArray13 = new Object[3];
                                                                                objectArray13[2] = 16;
                                                                                objectArray13[1] = n;
                                                                                objectArray13[0] = l3;
                                                                                bl9 = LongState19.a(objectArray13);
                                                                            }
                                                                            if (bl9) {
                                                                                Object[] objectArray14 = new Object[12];
                                                                                objectArray14[11] = Float.valueOf(f);
                                                                                objectArray14[10] = Float.valueOf(f2);
                                                                                objectArray14[9] = intState5;
                                                                                objectArray14[8] = intState5;
                                                                                objectArray14[7] = l;
                                                                                objectArray14[6] = d;
                                                                                objectArray14[5] = d2;
                                                                                objectArray14[4] = d3;
                                                                                objectArray14[3] = d;
                                                                                objectArray14[2] = d6;
                                                                                objectArray14[1] = d3;
                                                                                objectArray14[0] = clientComponent63;
                                                                                this.x(objectArray14);
                                                                            }
                                                                        }
                                                                        Object[] objectArray15 = new Object[3];
                                                                        objectArray15[2] = 32;
                                                                        objectArray15[1] = n;
                                                                        objectArray15[0] = l3;
                                                                        bl = LongState19.a(objectArray15);
                                                                    }
                                                                    
                                                                    if (callSite != null) break block147;
                                                                
                                                                    {
                                                                        if (!bl) break block148;
                                                                        Object[] objectArray16 = new Object[3];
                                                                        objectArray16[2] = 4;
                                                                        objectArray16[1] = n;
                                                                        objectArray16[0] = l3;
                                                                        bl8 = LongState19.a(objectArray16);
                                                                    }
                                                                    if (bl8) {
                                                                        Object[] objectArray17 = new Object[12];
                                                                        objectArray17[11] = Float.valueOf(f2);
                                                                        objectArray17[10] = Float.valueOf(f2);
                                                                        objectArray17[9] = intState5;
                                                                        objectArray17[8] = intState5;
                                                                        objectArray17[7] = l;
                                                                        objectArray17[6] = d;
                                                                        objectArray17[5] = d6;
                                                                        objectArray17[4] = d4;
                                                                        objectArray17[3] = d5;
                                                                        objectArray17[2] = d6;
                                                                        objectArray17[1] = d4;
                                                                        objectArray17[0] = clientComponent63;
                                                                        this.x(objectArray17);
                                                                    }
                                                                }
                                                                Object[] objectArray18 = new Object[3];
                                                                objectArray18[2] = 64;
                                                                objectArray18[1] = n;
                                                                objectArray18[0] = l3;
                                                                bl = LongState19.a(objectArray18);
                                                            }
                                                            
                                                            if (callSite != null) break block149;
                                                        
                                                            {
                                                                if (!bl) break block150;
                                                                Object[] objectArray19 = new Object[3];
                                                                objectArray19[2] = 4;
                                                                objectArray19[1] = n;
                                                                objectArray19[0] = l3;
                                                                bl7 = LongState19.a(objectArray19);
                                                            }
                                                            if (bl7) {
                                                                Object[] objectArray20 = new Object[12];
                                                                objectArray20[11] = Float.valueOf(f2);
                                                                objectArray20[10] = Float.valueOf(f2);
                                                                objectArray20[9] = intState5;
                                                                objectArray20[8] = intState5;
                                                                objectArray20[7] = l;
                                                                objectArray20[6] = d;
                                                                objectArray20[5] = d6;
                                                                objectArray20[4] = d3;
                                                                objectArray20[3] = d5;
                                                                objectArray20[2] = d6;
                                                                objectArray20[1] = d3;
                                                                objectArray20[0] = clientComponent63;
                                                                this.x(objectArray20);
                                                            }
                                                        }
                                                        Object[] objectArray21 = new Object[3];
                                                        objectArray21[2] = 8;
                                                        objectArray21[1] = n;
                                                        objectArray21[0] = l3;
                                                        bl = LongState19.a(objectArray21);
                                                    }
                                                    
                                                    if (callSite != null) break block151;
                                                
                                                    {
                                                        if (!bl) break block152;
                                                        Object[] objectArray22 = new Object[3];
                                                        objectArray22[2] = 4;
                                                        objectArray22[1] = n;
                                                        objectArray22[0] = l3;
                                                        bl6 = LongState19.a(objectArray22);
                                                    }
                                                    if (bl6) {
                                                        Object[] objectArray23 = new Object[12];
                                                        objectArray23[11] = Float.valueOf(f2);
                                                        objectArray23[10] = Float.valueOf(f2);
                                                        objectArray23[9] = intState5;
                                                        objectArray23[8] = intState5;
                                                        objectArray23[7] = l;
                                                        objectArray23[6] = d5;
                                                        objectArray23[5] = d6;
                                                        objectArray23[4] = d3;
                                                        objectArray23[3] = d5;
                                                        objectArray23[2] = d6;
                                                        objectArray23[1] = d4;
                                                        objectArray23[0] = clientComponent63;
                                                        this.x(objectArray23);
                                                    }
                                                }
                                                Object[] objectArray24 = new Object[3];
                                                objectArray24[2] = 16;
                                                objectArray24[1] = n;
                                                objectArray24[0] = l3;
                                                bl = LongState19.a(objectArray24);
                                            }
                                            
                                            if (callSite != null) break block153;
                                        
                                            {
                                                if (!bl) break block154;
                                                Object[] objectArray25 = new Object[3];
                                                objectArray25[2] = 4;
                                                objectArray25[1] = n;
                                                objectArray25[0] = l3;
                                                bl5 = LongState19.a(objectArray25);
                                            }
                                            if (bl5) {
                                                Object[] objectArray26 = new Object[12];
                                                objectArray26[11] = Float.valueOf(f2);
                                                objectArray26[10] = Float.valueOf(f2);
                                                objectArray26[9] = intState5;
                                                objectArray26[8] = intState5;
                                                objectArray26[7] = l;
                                                objectArray26[6] = d;
                                                objectArray26[5] = d6;
                                                objectArray26[4] = d3;
                                                objectArray26[3] = d;
                                                objectArray26[2] = d6;
                                                objectArray26[1] = d4;
                                                objectArray26[0] = clientComponent63;
                                                this.x(objectArray26);
                                            }
                                        }
                                        Object[] objectArray27 = new Object[3];
                                        objectArray27[2] = 32;
                                        objectArray27[1] = n;
                                        objectArray27[0] = l3;
                                        bl = LongState19.a(objectArray27);
                                    }
                                    
                                    if (callSite != null) break block155;
                                
                                    {
                                        if (!bl) break block156;
                                        Object[] objectArray28 = new Object[3];
                                        objectArray28[2] = 2;
                                        objectArray28[1] = n;
                                        objectArray28[0] = l3;
                                        bl4 = LongState19.a(objectArray28);
                                    }
                                    if (bl4) {
                                        Object[] objectArray29 = new Object[12];
                                        objectArray29[11] = Float.valueOf(f);
                                        objectArray29[10] = Float.valueOf(f);
                                        objectArray29[9] = intState5;
                                        objectArray29[8] = intState5;
                                        objectArray29[7] = l;
                                        objectArray29[6] = d;
                                        objectArray29[5] = d2;
                                        objectArray29[4] = d4;
                                        objectArray29[3] = d5;
                                        objectArray29[2] = d2;
                                        objectArray29[1] = d4;
                                        objectArray29[0] = clientComponent63;
                                        this.x(objectArray29);
                                    }
                                }
                                Object[] objectArray30 = new Object[3];
                                objectArray30[2] = 64;
                                objectArray30[1] = n;
                                objectArray30[0] = l3;
                                bl = LongState19.a(objectArray30);
                            }
                            
                            if (callSite != null) break block157;
                        
                            {
                                if (!bl) break block158;
                                Object[] objectArray31 = new Object[3];
                                objectArray31[2] = 2;
                                objectArray31[1] = n;
                                objectArray31[0] = l3;
                                bl3 = LongState19.a(objectArray31);
                            }
                            if (bl3) {
                                Object[] objectArray32 = new Object[12];
                                objectArray32[11] = Float.valueOf(f);
                                objectArray32[10] = Float.valueOf(f);
                                objectArray32[9] = intState5;
                                objectArray32[8] = intState5;
                                objectArray32[7] = l;
                                objectArray32[6] = d;
                                objectArray32[5] = d2;
                                objectArray32[4] = d3;
                                objectArray32[3] = d5;
                                objectArray32[2] = d2;
                                objectArray32[1] = d3;
                                objectArray32[0] = clientComponent63;
                                this.x(objectArray32);
                            }
                        }
                        Object[] objectArray33 = new Object[3];
                        objectArray33[2] = 8;
                        objectArray33[1] = n;
                        objectArray33[0] = l3;
                        bl = LongState19.a(objectArray33);
                    }
                    
                    if (callSite != null) break block159;
                
                    {
                        if (!bl) break block160;
                        Object[] objectArray34 = new Object[3];
                        objectArray34[2] = 2;
                        objectArray34[1] = n;
                        objectArray34[0] = l3;
                        bl2 = LongState19.a(objectArray34);
                    }
                    if (bl2) {
                        Object[] objectArray35 = new Object[12];
                        objectArray35[11] = Float.valueOf(f);
                        objectArray35[10] = Float.valueOf(f);
                        objectArray35[9] = intState5;
                        objectArray35[8] = intState5;
                        objectArray35[7] = l;
                        objectArray35[6] = d5;
                        objectArray35[5] = d2;
                        objectArray35[4] = d3;
                        objectArray35[3] = d5;
                        objectArray35[2] = d2;
                        objectArray35[1] = d4;
                        objectArray35[0] = clientComponent63;
                        this.x(objectArray35);
                    }
                }
                Object[] objectArray36 = new Object[3];
                objectArray36[2] = 16;
                objectArray36[1] = n;
                objectArray36[0] = l3;
                bl = LongState19.a(objectArray36);
            }
            
            if (callSite != null) break block161;
        
            {
                if (!bl) return;
            }
            Object[] objectArray37 = new Object[3];
            objectArray37[2] = 2;
            objectArray37[1] = n;
            objectArray37[0] = l3;
            bl = LongState19.a(objectArray37);
        }
        
        if (!bl) return;
        Object[] objectArray38 = new Object[12];
        objectArray38[11] = Float.valueOf(f);
        objectArray38[10] = Float.valueOf(f);
        objectArray38[9] = intState5;
        objectArray38[8] = intState5;
        objectArray38[7] = l;
        objectArray38[6] = d;
        objectArray38[5] = d2;
        objectArray38[4] = d3;
        objectArray38[3] = d;
        objectArray38[2] = d2;
        objectArray38[1] = d4;
        objectArray38[0] = clientComponent63;
        this.x(objectArray38);
        return;
    
    }

    public void u(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[6];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[7];
        float f = ((Float)objectArray[8]).floatValue();
        long l = (Long)objectArray[9];
        long l2 = (l = j ^ l) ^ 0x211338B5B453L;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = Float.valueOf(f);
        objectArray2[9] = Float.valueOf(f);
        objectArray2[8] = clientComponent79;
        objectArray2[7] = l2;
        objectArray2[6] = d6;
        objectArray2[5] = d5;
        objectArray2[4] = d4;
        objectArray2[3] = d3;
        objectArray2[2] = d2;
        objectArray2[1] = d;
        objectArray2[0] = clientComponent63;
        this.v(objectArray2);
    }

    public void v(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        double d5 = (Double)objectArray[5];
        double d6 = (Double)objectArray[6];
        long l = (Long)objectArray[7];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[8];
        float f = ((Float)objectArray[9]).floatValue();
        float f2 = ((Float)objectArray[10]).floatValue();
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x50D535B43E9FL;
        long l4 = l2 ^ 0x765AA9D221B0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[12];
        objectArray4[11] = Float.valueOf(f2);
        objectArray4[10] = Float.valueOf(f);
        objectArray4[9] = clientComponent79.a(objectArray3);
        objectArray4[8] = clientComponent79.a(objectArray2);
        objectArray4[7] = l3;
        objectArray4[6] = d6;
        objectArray4[5] = d5;
        objectArray4[4] = d4;
        objectArray4[3] = d3;
        objectArray4[2] = d2;
        objectArray4[1] = d;
        objectArray4[0] = clientComponent63;
        this.x(objectArray4);
    }

    public void w(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d4 = (Double)objectArray[5];
        double d5 = (Double)objectArray[6];
        double d6 = (Double)objectArray[7];
        IntState5 intState5 = (IntState5)objectArray[8];
        IntState5 intState52 = (IntState5)objectArray[9];
        float f = ((Float)objectArray[10]).floatValue();
        float f2 = ((Float)objectArray[11]).floatValue();
        long l2 = (l = j ^ l) ^ 0x176DAC324DA1L;
        Object[] objectArray2 = new Object[12];
        objectArray2[11] = Float.valueOf(f2);
        objectArray2[10] = Float.valueOf(f);
        objectArray2[9] = intState52;
        objectArray2[8] = intState5;
        objectArray2[7] = l2;
        objectArray2[6] = d6;
        objectArray2[5] = d5;
        objectArray2[4] = d4;
        objectArray2[3] = d3;
        objectArray2[2] = d2;
        objectArray2[1] = d;
        objectArray2[0] = clientComponent63;
        this.x(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        block10: {
            double d;
            double d2;
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            double d11;
            double d12;
            double d13;
            double d14;
            double d15;
            long l;
            long l2;
            long l3;
            float f;
            float f2;
            IntState5 intState5;
            IntState5 intState52;
            double d16;
            double d17;
            double d18;
            double d19;
            double d20;
            double d21;
            ClientComponent63 clientComponent63;
            block9: {
                clientComponent63 = (ClientComponent63)objectArray[0];
                d21 = (Double)objectArray[1];
                d20 = (Double)objectArray[2];
                d19 = (Double)objectArray[3];
                d18 = (Double)objectArray[4];
                d17 = (Double)objectArray[5];
                d16 = (Double)objectArray[6];
                long l4 = (Long)objectArray[7];
                intState52 = (IntState5)objectArray[8];
                intState5 = (IntState5)objectArray[9];
                f2 = ((Float)objectArray[10]).floatValue();
                f = ((Float)objectArray[11]).floatValue();
                long l5 = l4 = j ^ l4;
                l3 = l5 ^ 0x7BE401E86736L;
                l2 = l5 ^ 0x4421C749732DL;
                l = l5 ^ 0x5C614D2A4852L;
                long l6 = l5 ^ 0x176CB5BD9521L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6926755207002890002L, (long)l4);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l6;
                objectArray2[1] = 6;
                objectArray2[0] = 4;
                clientComponent63.i(objectArray2);
                Vec3 vec3 = Minecraft.getInstance().gameRenderer.mainCamera().position();
                double d22 = d18 - d21;
                double d23 = d17 - d20;
                double d24 = d16 - d19;
                d15 = d21 - vec3.x;
                d14 = d20 - vec3.y;
                d13 = d19 - vec3.z;
                CallSite callSite2 = callSite;
                d12 = d18 - vec3.x;
                d11 = d17 - vec3.y;
                d10 = d16 - vec3.z;
                d9 = d23 * d13 - d24 * d14;
                d8 = d24 * d15 - d22 * d13;
                d7 = d22 * d14 - d23 * d15;
                d6 = d23 * d10 - d24 * d11;
                d5 = d24 * d12 - d22 * d10;
                d4 = d22 * d11 - d23 * d12;
                d3 = Math.sqrt(d9 * d9 + d8 * d8 + d7 * d7);
                d2 = Math.sqrt(d6 * d6 + d5 * d5 + d4 * d4);
                
                double d25 = d3 - 1.0E-6;
                d = d25 == 0.0 ? 0 : (d25 < 0.0 ? -1 : 1);
                if (callSite2 != null) break block9;
            
                {
                    if (d < 0) break block10;
                    double d26 = d2 - 1.0E-6;
                    d = d26 == 0.0 ? 0 : (d26 < 0.0 ? -1 : 1);
                }
            }
            if (d >= 0) {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = d13;
                objectArray3[1] = d14;
                objectArray3[0] = d15;
                double d27 = Jo8AebRenderHelper.a(objectArray3) / d3;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = d10;
                objectArray4[1] = d11;
                objectArray4[0] = d12;
                double d28 = Jo8AebRenderHelper.a(objectArray4) / d2;
                d9 *= d27;
                d8 *= d27;
                d7 *= d27;
                d6 *= d28;
                d5 *= d28;
                d4 *= d28;
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = d19 + d7;
                objectArray5[2] = d20 + d8;
                objectArray5[1] = d21 + d9;
                objectArray5[0] = l3;
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l;
                objectArray6[1] = Float.valueOf(f2);
                objectArray6[0] = intState52;
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = d16 + d4;
                objectArray7[2] = d17 + d5;
                objectArray7[1] = d18 + d6;
                objectArray7[0] = l3;
                Object[] objectArray8 = new Object[3];
                objectArray8[2] = l;
                objectArray8[1] = Float.valueOf(f);
                objectArray8[0] = intState5;
                Object[] objectArray9 = new Object[4];
                objectArray9[3] = d16 - d4;
                objectArray9[2] = d17 - d5;
                objectArray9[1] = d18 - d6;
                objectArray9[0] = l3;
                Object[] objectArray10 = new Object[3];
                objectArray10[2] = l;
                objectArray10[1] = Float.valueOf(f);
                objectArray10[0] = intState5;
                Object[] objectArray11 = new Object[4];
                objectArray11[3] = d19 - d7;
                objectArray11[2] = d20 - d8;
                objectArray11[1] = d21 - d9;
                objectArray11[0] = l3;
                Object[] objectArray12 = new Object[3];
                objectArray12[2] = l;
                objectArray12[1] = Float.valueOf(f2);
                objectArray12[0] = intState52;
                Object[] objectArray13 = new Object[5];
                objectArray13[4] = clientComponent63.a(objectArray11).e(objectArray12).a(new Object[0]);
                objectArray13[3] = clientComponent63.a(objectArray9).e(objectArray10).a(new Object[0]);
                objectArray13[2] = clientComponent63.a(objectArray7).e(objectArray8).a(new Object[0]);
                objectArray13[1] = l2;
                objectArray13[0] = clientComponent63.a(objectArray5).e(objectArray6).a(new Object[0]);
                clientComponent63.b(objectArray13);
                return;
            }
        }
    }

    private static double a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        Minecraft minecraft = Minecraft.getInstance();
        double d4 = Math.sqrt(d * d + d2 * d2 + d3 * d3);
        double d5 = Math.toRadians(minecraft.gameRenderer.mainCamera().getFov());
        int n = minecraft.getWindow().getHeight();
        return Options.x.J.a(new Object[0]) * d4 * Math.tan(d5 / 2.0) / (double)n;
    }

    public void y(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = (Double)objectArray[4];
        double d6 = (Double)objectArray[5];
        double d7 = (Double)objectArray[6];
        double d8 = (Double)objectArray[7];
        double d9 = (Double)objectArray[8];
        double d10 = (Double)objectArray[9];
        long l = (Long)objectArray[10];
        double d11 = (Double)objectArray[11];
        double d12 = (Double)objectArray[12];
        StringState9 stringState9 = (StringState9)objectArray[13];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[14]);
        long l2 = (l = j ^ l) ^ 0x4122BAF045FDL;
        Object[] objectArray2 = new Object[17];
        objectArray2[16] = linesTrianglesMode2;
        objectArray2[15] = Float.valueOf(stringState9.d);
        objectArray2[14] = Float.valueOf(stringState9.c);
        objectArray2[13] = stringState9.b;
        objectArray2[12] = d12;
        objectArray2[11] = d11;
        objectArray2[10] = d10;
        objectArray2[9] = d9;
        objectArray2[8] = l2;
        objectArray2[7] = d8;
        objectArray2[6] = d7;
        objectArray2[5] = d6;
        objectArray2[4] = d5;
        objectArray2[3] = d4;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        this.z(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z(Object[] var1_1) {
        var3_2 = (Double)var1_1[0];
        var5_3 = (Double)var1_1[1];
        var7_4 = (Double)var1_1[2];
        var9_5 = (Double)var1_1[3];
        var11_6 = (Double)var1_1[4];
        var13_7 = (Double)var1_1[5];
        var15_8 = (Double)var1_1[6];
        var17_9 = (Double)var1_1[7];
        var19_10 = (Long)var1_1[8];
        var21_11 = (Double)var1_1[9];
        var23_12 = (Double)var1_1[10];
        var25_13 = (Double)var1_1[11];
        var27_14 = (Double)var1_1[12];
        var2_15 = (ClientComponent79)var1_1[13];
        var30_16 = ((Float)var1_1[14]).floatValue();
        var31_17 = ((Float)var1_1[15]).floatValue();
        var29_18 = (LinesTrianglesMode2)var1_1[16];
        v0 = var19_10 = Jo8AebRenderHelper.j ^ var19_10;
        var32_19 = v0 ^ 137797002365218L;
        var34_20 = v0 ^ 132840405689717L;
        var36_21 = v0 ^ 41665605004126L;
        var38_22 = v0 ^ 93932563571132L;
        var40_23 = ZkmStringPool.a("r", (long)5956396500501245336L, (long)var19_10);
        
        if (var2_15 instanceof LYr4ZbCryptoHelper) {
        }
        ** GOTO lbl75
    
        v2 = (LYr4ZbCryptoHelper)var2_15;
        if (var19_10 < 0L) ** GOTO lbl76
        var41_24 = v2;
        
        v3 = new Object[1];
        v3[0] = var38_22;
        this.b(v3);
        v4 = new Object[19];
        v4[18] = var29_18;
        v4[17] = Float.valueOf(var31_17);
        v4[16] = var32_19;
        v4[15] = Float.valueOf(var30_16);
        v4[14] = var41_24;
        v4[13] = var27_14;
        v4[12] = var25_13;
        v4[11] = var23_12;
        v4[10] = var21_11;
        v4[9] = var17_9;
        v4[8] = var15_8;
        v4[7] = var13_7;
        v4[6] = var11_6;
        v4[5] = var9_5;
        v4[4] = var7_4;
        v4[3] = var5_3;
        v4[2] = var3_2;
        v4[1] = this.c;
        v4[0] = this.d;
        this.A(v4);
        return;
lbl75:
        // 1 sources

        v2 = var2_15;
lbl76:
        // 2 sources

        v5 = v2 instanceof ISO88591CryptoHelper2;
    
        
        if (v5) {
        }
        ** GOTO lbl-1000
    
        var42_25 = (ISO88591CryptoHelper2)var2_15;
        
        v8 = new Object[1];
        v8[0] = var34_20;
        this.a(v8);
        v9 = new Object[1];
        v9[0] = var36_21;
        v10 = new Object[19];
        v10[18] = var29_18;
        v10[17] = Float.valueOf(var31_17);
        v10[16] = var32_19;
        v10[15] = Float.valueOf(var30_16);
        v10[14] = var42_25.a(v9);
        v10[13] = var27_14;
        v10[12] = var25_13;
        v10[11] = var23_12;
        v10[10] = var21_11;
        v10[9] = var17_9;
        v10[8] = var15_8;
        v10[7] = var13_7;
        v10[6] = var11_6;
        v10[5] = var9_5;
        v10[4] = var7_4;
        v10[3] = var5_3;
        v10[2] = var3_2;
        v10[1] = this.a;
        v10[0] = this.b;
        this.A(v10);
        if (var19_10 > 0L) {
            return;
        }
    
lbl-1000:
        // 2 sources

        {
            if (var2_15 instanceof IntState5 == false) return;
        }
        var43_26 = (IntState5)var2_15;
        v13 = new Object[1];
        v13[0] = var34_20;
        this.a(v13);
        v14 = new Object[19];
        v14[18] = var29_18;
        v14[17] = Float.valueOf(var31_17);
        v14[16] = var32_19;
        v14[15] = Float.valueOf(var30_16);
        v14[14] = var43_26;
        v14[13] = var27_14;
        v14[12] = var25_13;
        v14[11] = var23_12;
        v14[10] = var21_11;
        v14[9] = var17_9;
        v14[8] = var15_8;
        v14[7] = var13_7;
        v14[6] = var11_6;
        v14[5] = var9_5;
        v14[4] = var7_4;
        v14[3] = var5_3;
        v14[2] = var3_2;
        v14[1] = this.a;
        v14[0] = this.b;
        this.A(v14);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(Object[] objectArray) {
        block13: {
            int n;
            long l;
            long l2;
            long l3;
            long l4;
            float f;
            ClientComponent79 clientComponent79;
            double d;
            double d2;
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            ClientComponent63 clientComponent63;
            block12: {
                CallSite callSite;
                long l5;
                long l6;
                double d10;
                double d11;
                double d12;
                block10: {
                    long l7;
                    LinesTrianglesMode2 linesTrianglesMode2;
                    block11: {
                        ClientComponent63 clientComponent632 = (ClientComponent63)objectArray[0];
                        clientComponent63 = (ClientComponent63)objectArray[1];
                        d12 = (Double)objectArray[2];
                        d11 = (Double)objectArray[3];
                        d10 = (Double)objectArray[4];
                        d9 = (Double)objectArray[5];
                        d8 = (Double)objectArray[6];
                        d7 = (Double)objectArray[7];
                        d6 = (Double)objectArray[8];
                        d5 = (Double)objectArray[9];
                        d4 = (Double)objectArray[10];
                        d3 = (Double)objectArray[11];
                        d2 = (Double)objectArray[12];
                        d = (Double)objectArray[13];
                        clientComponent79 = (ClientComponent79)objectArray[14];
                        f = ((Float)objectArray[15]).floatValue();
                        l6 = (Long)objectArray[16];
                        float f2 = ((Float)objectArray[17]).floatValue();
                        linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[18]);
                        long l8 = l6 = j ^ l6;
                        l4 = l8 ^ 0x5DDC77B1A65L;
                        l3 = l8 ^ 0x3A1801DA0E7EL;
                        long l9 = l8 ^ 0x6B4CF921CE98L;
                        l7 = l8 ^ 0x4E58E10C805CL;
                        l2 = l8 ^ 0x3C0568465B7BL;
                        l = l8 ^ 0x22588BB93501L;
                        l5 = l8 ^ 0x6955732EE872L;
                        long l10 = l8 ^ 0x4CDB79937EE5L;
                        callSite = ZkmStringPool.a("r", (long)-2122243329972101699L, (long)l6);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        n = linesTrianglesMode2.a(objectArray2);
                        if (callSite != null) break block10;
                    
                        {
                            if (n == 0) break block11;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l5;
                        objectArray3[1] = 4;
                        objectArray3[0] = 4;
                        clientComponent632.i(objectArray3);
                        Object[] objectArray4 = new Object[10];
                        objectArray4[9] = l9;
                        objectArray4[8] = Float.valueOf(f2);
                        objectArray4[7] = clientComponent79;
                        objectArray4[6] = d7;
                        objectArray4[5] = d8;
                        objectArray4[4] = d9;
                        objectArray4[3] = d10;
                        objectArray4[2] = d11;
                        objectArray4[1] = d12;
                        objectArray4[0] = clientComponent632;
                        this.u(objectArray4);
                        Object[] objectArray5 = new Object[10];
                        objectArray5[9] = l9;
                        objectArray5[8] = Float.valueOf(f2);
                        objectArray5[7] = clientComponent79;
                        objectArray5[6] = d4;
                        objectArray5[5] = d5;
                        objectArray5[4] = d6;
                        objectArray5[3] = d7;
                        objectArray5[2] = d8;
                        objectArray5[1] = d9;
                        objectArray5[0] = clientComponent632;
                        this.u(objectArray5);
                        Object[] objectArray6 = new Object[10];
                        objectArray6[9] = l9;
                        objectArray6[8] = Float.valueOf(f2);
                        objectArray6[7] = clientComponent79;
                        objectArray6[6] = d;
                        objectArray6[5] = d2;
                        objectArray6[4] = d3;
                        objectArray6[3] = d4;
                        objectArray6[2] = d5;
                        objectArray6[1] = d6;
                        objectArray6[0] = clientComponent632;
                        this.u(objectArray6);
                        Object[] objectArray7 = new Object[10];
                        objectArray7[9] = l9;
                        objectArray7[8] = Float.valueOf(f2);
                        objectArray7[7] = clientComponent79;
                        objectArray7[6] = d10;
                        objectArray7[5] = d11;
                        objectArray7[4] = d12;
                        objectArray7[3] = d;
                        objectArray7[2] = d2;
                        objectArray7[1] = d3;
                        objectArray7[0] = clientComponent632;
                        this.u(objectArray7);
                    }
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l7;
                    n = linesTrianglesMode2.b(objectArray8);
                }
                
                if (callSite != null) break block12;
            
                {
                    if (n == 0) break block13;
                }
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = l5;
                objectArray9[1] = 0;
                objectArray9[0] = 4;
                clientComponent63.i(objectArray9);
                Object[] objectArray10 = new Object[4];
                objectArray10[3] = d10;
                objectArray10[2] = d11;
                objectArray10[1] = d12;
                objectArray10[0] = l4;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l2;
                Object[] objectArray12 = new Object[3];
                objectArray12[2] = l;
                objectArray12[1] = Float.valueOf(f);
                objectArray12[0] = clientComponent79.a(objectArray11);
                n = clientComponent63.a(objectArray10).e(objectArray12).a(new Object[0]);
            }
            int n2 = n;
            Object[] objectArray13 = new Object[4];
            objectArray13[3] = d7;
            objectArray13[2] = d8;
            objectArray13[1] = d9;
            objectArray13[0] = l4;
            Object[] objectArray14 = new Object[1];
            objectArray14[0] = l2;
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = l;
            objectArray15[1] = Float.valueOf(f);
            objectArray15[0] = clientComponent79.a(objectArray14);
            int n3 = clientComponent63.a(objectArray13).e(objectArray15).a(new Object[0]);
            Object[] objectArray16 = new Object[4];
            objectArray16[3] = d4;
            objectArray16[2] = d5;
            objectArray16[1] = d6;
            objectArray16[0] = l4;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l2;
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = l;
            objectArray18[1] = Float.valueOf(f);
            objectArray18[0] = clientComponent79.a(objectArray17);
            int n4 = clientComponent63.a(objectArray16).e(objectArray18).a(new Object[0]);
            Object[] objectArray19 = new Object[4];
            objectArray19[3] = d;
            objectArray19[2] = d2;
            objectArray19[1] = d3;
            objectArray19[0] = l4;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l2;
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = l;
            objectArray21[1] = Float.valueOf(f);
            objectArray21[0] = clientComponent79.a(objectArray20);
            int n5 = clientComponent63.a(objectArray19).e(objectArray21).a(new Object[0]);
            Object[] objectArray22 = new Object[5];
            objectArray22[4] = n3;
            objectArray22[3] = n4;
            objectArray22[2] = n5;
            objectArray22[1] = l3;
            objectArray22[0] = n2;
            clientComponent63.b(objectArray22);
        }
    }

    static {
        j = 110720812529927L;
        m = new HashMap(13);
        e = System.currentTimeMillis();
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

