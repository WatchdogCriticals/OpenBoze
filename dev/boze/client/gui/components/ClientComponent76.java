/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.ProjectionType
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.renderer.Projection
 *  net.minecraft.client.renderer.ProjectionMatrixBuffer
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public class ClientComponent76
implements MinecraftAccessor {
    public static boolean a;
    private static final ProjectionMatrixBuffer b;
    private static final Projection c;
    public static final Matrix4f d;
    public static Vec3 e;
    private static final long f;

    public static void a(Object[] objectArray) {
        float f = l.getWindow().getWidth() / l.getWindow().getGuiScale();
        float f2 = l.getWindow().getHeight() / l.getWindow().getGuiScale();
        c.setupOrtho(-10.0f, 100.0f, f, f2, true);
        RenderSystem.setProjectionMatrix((GpuBufferSlice)b.getBuffer(c), (ProjectionType)ProjectionType.PERSPECTIVE);
        d.set((Matrix4fc)c.getMatrix(new Matrix4f()));
    }

    public static void b(Object[] objectArray) {
        float f;
        long l = (Long)objectArray[0];
        Matrix4f matrix4f = (Matrix4f)objectArray[1];
        Matrix4f matrix4f2 = (Matrix4f)objectArray[2];
        l = ClientComponent76.f ^ l;
        d.set((Matrix4fc)matrix4f);
        Matrix4f matrix4f3 = new Matrix4f((Matrix4fc)matrix4f).invert();
        Matrix4f matrix4f4 = new Matrix4f((Matrix4fc)matrix4f2).invert();
        
        f = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? 0.5f : 0.0f;
    
        float f2 = f;
        Vector4f vector4f = new Vector4f(0.0f, 0.0f, f2, 1.0f).mul((Matrix4fc)matrix4f3).mul((Matrix4fc)matrix4f4);
        vector4f.div(vector4f.w);
        Vec3 vec3 = ClientComponent76.l.gameRenderer.mainCamera().position();
        e = new Vec3(vec3.x + (double)vector4f.x, vec3.y + (double)vector4f.y, vec3.z + (double)vector4f.z);
    }

    static {
        f = 101527191609295L;
        String string = "Boze Projection Matrix";
        a = false;
        b = new ProjectionMatrixBuffer(string);
        c = new Projection();
        d = new Matrix4f();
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

