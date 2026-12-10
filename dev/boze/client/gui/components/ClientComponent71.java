/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FullLineMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.TextComponent6;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent71
implements ClientAccessor2 {
    public final ModeOption a = new ModeOption("Shader", FullLineMode.Off, "Shader mode\n - Off: No shader\n - Full: full shader effect (configure in Shader module)\n - Line: line bloom only (configure Thickness in Shader module)\n");
    private final OptionBase[] b = new OptionBase[]{this.a};
    private static final TextComponent6 c;
    private static boolean d;
    private static int e;
    private static final long f;
    private static final Map i;

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.b;
    }

    public void a(Object[] objectArray) {
        BooleanSupplier booleanSupplier = (BooleanSupplier)objectArray[0];
        this.a.d(new Object[]{booleanSupplier});
    }

    public void b(Object[] objectArray) {
        OptionBase optionBase = (OptionBase)objectArray[0];
        this.a.g = optionBase;
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        bl = this.a.a() == FullLineMode.Full;
    
        return bl;
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        bl = this.a.a() == FullLineMode.Line;
    
        return bl;
    }

    public static void c(Object[] objectArray) {
        d = false;
        e = 0;
        ClientComponent63.a = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        boolean bl;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                PoseStack poseStack = (PoseStack)objectArray[1];
                long l2 = l = f ^ l;
                long l3 = l2 ^ 0x1F08C47F7B1EL;
                long l4 = l2 ^ 0x15C7B0290A0CL;
                CallSite callSite = ZkmStringPool.a("r", (long)7455745368554750864L, (long)l);
                
                bl = d;
                if (callSite == null) break block5;
            
                {
                    if (!bl) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = e;
                objectArray2[0] = l4;
                c.a(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = poseStack;
                objectArray3[0] = l3;
                c.d(objectArray3);
                c.b(new Object[]{false});
            }
            bl = false;
        }
        ClientComponent63.a = bl;
    }

    public static Jo8AebRenderHelper a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        if (d) {
            return ClientComponent71.c.b;
        }
    
        return null;
    }

    public static TextComponent6 a(Object[] objectArray) {
        return c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        int n;
        block5: {
            int n2;
            block6: {
                n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l = f ^ l;
                long l3 = l2 ^ 0x3C16618DA59BL;
                long l4 = l2 ^ 0x3069FE5ED418L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5085684075196342908L, (long)l);
                
                n = d;
                if (callSite == null) break block5;
            
                {
                    if (n != 0) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n2;
                objectArray2[0] = l4;
                c.a(objectArray2);
                c.b(new Object[]{true});
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                c.c(objectArray3);
                d = true;
            }
            n = Math.max(e, n2);
        }
        e = n;
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = f ^ l) ^ 0x9FF0EB4188L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (int)Shader.x.I.a(new Object[0]);
        ClientComponent71.e(objectArray2);
    }

    public void g(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        long l2 = (l = f ^ l) ^ 0x985B865209BL;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = 0;
        objectArray2[4] = LinesTrianglesMode2.Full;
        objectArray2[3] = stringState9;
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.i(objectArray2);
    }

    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        RenderHelper renderHelper = (RenderHelper)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[4]);
        long l2 = (l = f ^ l) ^ 0x4EE291494747L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = 0;
        objectArray2[4] = linesTrianglesMode2;
        objectArray2[3] = stringState9;
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.i(objectArray2);
    }

    public void i(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[4]);
        int n = (Integer)objectArray[5];
        long l2 = (l = f ^ l) ^ 0x7CFDC6DEDC17L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = n;
        objectArray2[6] = Float.valueOf(1.0f);
        objectArray2[5] = Float.valueOf(1.0f);
        objectArray2[4] = l2;
        objectArray2[3] = linesTrianglesMode2;
        objectArray2[2] = stringState9;
        objectArray2[1] = aABB;
        objectArray2[0] = renderHelper;
        this.l(objectArray2);
    }

    public void j(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = (l = ClientComponent71.f ^ l) ^ 0x3FC7A7DFC6D6L;
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = 0;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = LinesTrianglesMode2.Full;
        objectArray2[3] = stringState9;
        objectArray2[2] = l2;
        objectArray2[1] = aABB;
        objectArray2[0] = renderHelper;
        this.k(objectArray2);
    }

    public void k(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        long l = (Long)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[4]);
        float f = ((Float)objectArray[5]).floatValue();
        int n = (Integer)objectArray[6];
        long l2 = (l = ClientComponent71.f ^ l) ^ 0x3D8D7CB92759L;
        float f2 = 1.0f - Math.max(0.0f, f);
        float f3 = 1.0f + Math.min(0.0f, f);
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = n;
        objectArray2[6] = Float.valueOf(f3);
        objectArray2[5] = Float.valueOf(f2);
        objectArray2[4] = l2;
        objectArray2[3] = linesTrianglesMode2;
        objectArray2[2] = stringState9;
        objectArray2[1] = aABB;
        objectArray2[0] = renderHelper;
        this.l(objectArray2);
    }

    public void l(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        StringState9 stringState9 = (StringState9)objectArray[2];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[3]);
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f2 = ((Float)objectArray[6]).floatValue();
        int n = (Integer)objectArray[7];
        long l2 = (l = ClientComponent71.f ^ l) ^ 0x331C8C2304F1L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f2);
        objectArray2[7] = Float.valueOf(f);
        objectArray2[6] = linesTrianglesMode2;
        objectArray2[5] = Float.valueOf(stringState9.d);
        objectArray2[4] = Float.valueOf(stringState9.c);
        objectArray2[3] = stringState9.b;
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.o(objectArray2);
    }

    public void m(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        float f2 = ((Float)objectArray[4]).floatValue();
        long l = (Long)objectArray[5];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[6]);
        float f3 = ((Float)objectArray[7]).floatValue();
        int n = (Integer)objectArray[8];
        long l2 = (l = ClientComponent71.f ^ l) ^ 0x77605853DEEEL;
        float f4 = 1.0f - Math.max(0.0f, f3);
        float f5 = 1.0f + Math.min(0.0f, f3);
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f5);
        objectArray2[7] = Float.valueOf(f4);
        objectArray2[6] = linesTrianglesMode2;
        objectArray2[5] = Float.valueOf(f2);
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = clientComponent79;
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.o(objectArray2);
    }

    public void n(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        long l = (Long)objectArray[4];
        float f2 = ((Float)objectArray[5]).floatValue();
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[6]);
        float f3 = ((Float)objectArray[7]).floatValue();
        int n = (Integer)objectArray[8];
        float f4 = ((Float)objectArray[9]).floatValue();
        long l2 = (l = ClientComponent71.f ^ l) ^ 0x439CA79337ACL;
        float f5 = 1.0f - Math.max(0.0f, f3);
        CallSite callSite = ZkmStringPool.a("r", (long)-5045919725646078703L, (long)l);
        float f6 = 1.0f + Math.min(0.0f, f3);
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = n;
        objectArray2[8] = Float.valueOf(f6 * f4);
        objectArray2[7] = Float.valueOf(f5 * f4);
        objectArray2[6] = linesTrianglesMode2;
        objectArray2[5] = Float.valueOf(f2);
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = clientComponent79;
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.o(objectArray2);
        CallSite callSite2 = callSite;
        
        if (ZkmStringPool.a("r", (long)-4985208154180269980L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"R1okS", (long)-4934262320543442718L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void o(Object[] var1_1) {
        block19: {
            block18: {
                var2_2 = (RenderHelper)var1_1[0];
                var6_3 = (Long)var1_1[1];
                var11_4 = (AABB)var1_1[2];
                var5_5 = (ClientComponent79)var1_1[3];
                var4_6 = ((Float)var1_1[4]).floatValue();
                var12_7 = ((Float)var1_1[5]).floatValue();
                var10_8 = (LinesTrianglesMode2)var1_1[6];
                var3_9 = ((Float)var1_1[7]).floatValue();
                var9_10 = ((Float)var1_1[8]).floatValue();
                var8_11 = (Integer)var1_1[9];
                v0 = var6_3 = ClientComponent71.f ^ var6_3;
                var13_12 = v0 ^ 21413152942526L;
                var15_13 = v0 ^ 69546828382373L;
                var17_14 = v0 ^ 96423542752165L;
                var19_15 = v0 ^ 61947557934393L;
                var21_16 = v0 ^ 63096960088591L;
                var23_17 = v0 ^ 81455128021708L;
                var25_18 = v0 ^ 69942606915902L;
                var27_19 = v0 ^ 97374293473251L;
                var29_20 = v0 ^ 34102413325387L;
                var31_21 = v0 ^ 44258450363020L;
                var33_22 = v0 ^ 79754790850727L;
                var35_23 = ZkmStringPool.a("r", (long)-3528749154462798865L, (long)var6_3);
                v1 = this;
                {
                    catch (MatchException v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-3740288208604439080L, (long)var6_3);
                    }
                    ** try [egrp 1[TRYBLOCK] [3 : 203->242)] { 
lbl32:
                    // 1 sources

                    v3 = new Object[1];
                    v3[0] = var15_13;
                    if (!v1.a(v3)) break block18;
                    v4 = this;
                }
lbl38:
                // 1 sources

                catch (MatchException v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)-3740288208604439080L, (long)var6_3);
                }
                v6 = new Object[2];
                v6[1] = var29_20;
                v6[0] = var5_5;
                v4.q(v6);
                try {
                    var36_24 = var11_4.minX;
                    var38_26 = var11_4.minY;
                    var40_28 = var11_4.minZ;
                    var42_29 = var11_4.maxX;
                    var44_30 = var11_4.maxY;
                    var46_31 = var11_4.maxZ;
                    v7 = new Object[2];
                    v7[1] = var13_12;
                    v7[0] = var5_5;
                    v8 = new Object[1];
                    v8[0] = var19_15;
                    v9 = new Object[11];
                    v9[10] = var8_11;
                    v9[9] = Float.valueOf(var9_10);
                    v9[8] = var31_21;
                    v9[7] = Float.valueOf(var3_9);
                    v9[6] = var5_5.a(v8);
                    v9[5] = var46_31;
                    v9[4] = var44_30;
                    v9[3] = var42_29;
                    v9[2] = var40_28;
                    v9[1] = var38_26;
                    v9[0] = var36_24;
                    this.c(v7).j(v9);
                    break block19;
                }
                catch (Throwable var48_32) {
                    v10 = new Object[2];
                    v10[1] = var21_16;
                    v10[0] = var5_5;
                    this.s(v10);
                    throw var48_32;
                }
            }
            var36_25 = var4_6 * var3_9;
            var37_33 = var4_6 * var9_10;
            var38_27 = var12_7 * var3_9;
            var39_34 = var12_7 * var9_10;
            
            v11 = new Object[9];
            v11[8] = var8_11;
            v11[7] = Float.valueOf(var39_34);
            v11[6] = Float.valueOf(var38_27);
            v11[5] = Float.valueOf(var37_33);
            v11[4] = Float.valueOf(var36_25);
            v11[3] = var10_8;
            v11[2] = var25_18;
            v11[1] = var5_5;
            v11[0] = var11_4;
            var2_2.d.g(v11);
            v12 = new Object[1];
            v12[0] = var33_22;
            v13 = var10_8.a(v12);
        
            {
                if (v13 == false) return;
                v17 = this;
            }
            v18 = new Object[1];
            v18[0] = var17_14;
            if (v17.b(v18) == false) return;
            v19 = new Object[1];
            v19[0] = var27_19;
            this.f(v19);
            v20 = new Object[11];
            v20[10] = var8_11;
            v20[9] = Float.valueOf(var39_34);
            v20[8] = Float.valueOf(var38_27);
            v20[7] = var5_5;
            v20[6] = var11_4.maxZ;
            v20[5] = var23_17;
            v20[4] = var11_4.maxY;
            v20[3] = var11_4.maxX;
            v20[2] = var11_4.minZ;
            v20[1] = var11_4.minY;
            v20[0] = var11_4.minX;
            ClientComponent71.c.b.m(v20);
            return;
        }
        v21 = new Object[2];
        v21[1] = var21_16;
        v21[0] = var5_5;
        this.s(v21);
        
        return;
    
    }

    public void p(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x6A5CFC57EA0FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9.b;
        this.q(objectArray2);
    }

    public void q(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[0];
                long l = (Long)objectArray[1];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-423876959205662986L, (long)l);
                
                bl = clientComponent79 instanceof LYr4ZbCryptoHelper;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = true;
            }
            ClientComponent63.a = bl;
        }
    }

    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x29500A4E266DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9.b;
        this.s(objectArray2);
    }

    public void s(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[0];
                long l = (Long)objectArray[1];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-839305328246009678L, (long)l);
                
                bl = clientComponent79 instanceof LYr4ZbCryptoHelper;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = false;
            }
            ClientComponent63.a = bl;
        }
    }

    public Jo8AebRenderHelper b(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = f ^ l) ^ 0xD51A4EF81C9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9.b;
        return this.c(objectArray2);
    }

    public Jo8AebRenderHelper c(Object[] objectArray) {
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        
        if (clientComponent79 instanceof LYr4ZbCryptoHelper) {
            return ModuleHelper4.b.f;
        }
    
        return ModuleHelper4.a.f;
    }

    static {
        f = 92864824557906L;
        i = new HashMap(13);
        c = new TextComponent6();
        d = false;
        e = 0;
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

