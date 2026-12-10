/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.util.Mth
 *  org.joml.Matrix3x2fStack
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DistConstMode;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ModeComponent2;
import dev.boze.client.systems.modules.render.Zoom;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent104
implements MinecraftAccessor {
    private static final Vector4f a;
    private static final Vector4f b;
    private static final Vector4f c;
    public static final Vector3d d;
    private static final Vector3d e;
    private static final Matrix4f f;
    private static final Matrix4f g;
    private static double h;
    public static double i;
    private static final long j;

    public static void a(Object[] objectArray) {
        Matrix4f matrix4f = (Matrix4f)objectArray[0];
        f.set((Matrix4fc)matrix4f);
        g.set((Matrix4fc)ClientComponent76.d);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ClientComponent104.l.gameRenderer.mainCamera().position();
        objectArray2[0] = d;
        EntityHelper12.a(objectArray2);
        e.set((Vector3dc)d);
        e.negate();
        h = l.getWindow().calculateScale(((Integer)ClientComponent104.l.options.guiScale().get()).intValue(), false);
    }

    /*
     * Unable to fully structure code
     */
    public static boolean a(Object[] var0) {
        block8: {
            block7: {
                var2_1 = (Vector3d)var0[0];
                var1_2 = (ModeComponent2)var0[1];
                var3_3 = (Long)var0[2];
                v0 = var3_3 = ClientComponent104.j ^ var3_3;
                var5_4 = v0 ^ 58845648059337L;
                var7_5 = v0 ^ 69662687845614L;
                var10_6 = ClientComponent104.d.distance((Vector3dc)var2_1);
                var9_7 = ZkmStringPool.a("r", (long)2914757331782464353L, (long)var3_3);
                
                if (var1_2.a(new Object[0]) == DistConstMode.Const) {
                }
                ** GOTO lbl25
            
                var12_8 = 1.0 - var10_6 * 0.01;
                var12_8 = Mth.clamp((double)var12_8, (double)0.5, (double)2.147483647E9);
                v2 = new Object[1];
                v2[0] = var5_4;
                var12_8 *= var1_2.a(v2);
                
                break block7;
lbl25:
                // 1 sources

                v3 = var1_2;
            
                v5 = new Object[1];
                v5[0] = var5_4;
                var12_8 = v3.a(v5);
                var12_8 = Mth.clamp((double)(1.0 / var10_6), (double)var1_2.b(new Object[0]), (double)var1_2.c(new Object[0])) * var12_8 * 3.0;
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)Zoom.x, (Object)new Object[0], (long)3011192211294453844L, (long)var3_3) == false) break block8;
        
            var12_8 *= (double)ZkmStringPool.a("\u00fd", (Object)Zoom.x, (Object)new Object[0], (long)3143710703090691099L, (long)var3_3);
        }
        v7 = new Object[3];
        v7[2] = var12_8;
        v7[1] = var2_1;
        v7[0] = var7_5;
        return ClientComponent104.b(v7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        double d;
        double d2;
        Vector3d vector3d;
        block15: {
            boolean bl;
            float f;
            float f2;
            CallSite callSite;
            long l;
            block13: {
                block14: {
                    l = (Long)objectArray[0];
                    vector3d = (Vector3d)objectArray[1];
                    double d3 = (Double)objectArray[2];
                    l = j ^ l;
                    i = d3;
                    callSite = ZkmStringPool.a("r", (long)-3334566838718887253L, (long)l);
                    
                    a.set(ClientComponent104.e.x + vector3d.x, ClientComponent104.e.y + vector3d.y, ClientComponent104.e.z + vector3d.z, 1.0);
                    a.mul((Matrix4fc)ClientComponent104.f, b);
                    b.mul((Matrix4fc)g, c);
                    f2 = ClientComponent104.c.w;
                    f = 0.0f;
                    if (callSite == null) break block13;
                
                    {
                        if (!(f2 <= f)) break block14;
                        return false;
                    }
                }
                ClientComponent104.g(new Object[]{c});
                f2 = ClientComponent104.c.x;
                f = ClientComponent104.l.getWindow().getWidth();
            }
            d2 = f2 * f;
            d = ClientComponent104.c.y * (float)ClientComponent104.l.getWindow().getHeight();
            
            bl = Double.isInfinite(d2);
            if (callSite == null) return bl;
        
            {
                if (bl) return false;
                if (!Double.isInfinite(d)) break block15;
            }
            return false;
        }
        vector3d.set(d2 / h, ((double)l.getWindow().getHeight() - d) / h, (double)ClientComponent104.c.z);
        return true;
    }

    public static void b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vector3d;
        objectArray2[0] = matrix4fStack;
        ClientComponent104.d(objectArray2);
    }

    public static void c(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        ClientComponent104.b(new Object[]{vector3d});
        Matrix3x2fStack matrix3x2fStack = guiGraphicsExtractor.pose();
        matrix3x2fStack.pushMatrix();
        matrix3x2fStack.translate((float)vector3d.x, (float)vector3d.y);
        matrix3x2fStack.scale((float)i, (float)i);
    }

    private static void d(Object[] objectArray) {
        Matrix4fStack matrix4fStack = (Matrix4fStack)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        matrix4fStack.pushMatrix();
        matrix4fStack.translate((float)vector3d.x, (float)vector3d.y, 0.0f);
        matrix4fStack.scale((float)i, (float)i, 1.0f);
    }

    public static void e(Object[] objectArray) {
        RenderSystem.getModelViewStack().popMatrix();
    }

    public static void f(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ClientComponent104.e(new Object[0]);
        guiGraphicsExtractor.pose().popMatrix();
    }

    private static void g(Object[] objectArray) {
        Vector4f vector4f = (Vector4f)objectArray[0];
        float f = 1.0f / vector4f.w * 0.5f;
        vector4f.x = vector4f.x * f + 0.5f;
        vector4f.y = vector4f.y * f + 0.5f;
        vector4f.z = vector4f.z * f + 0.5f;
        vector4f.w = f;
    }

    static {
        j = 85910599607588L;
        a = new Vector4f();
        b = new Vector4f();
        c = new Vector4f();
        d = new Vector3d();
        e = new Vector3d();
        f = new Matrix4f();
        g = new Matrix4f();
    }
}

