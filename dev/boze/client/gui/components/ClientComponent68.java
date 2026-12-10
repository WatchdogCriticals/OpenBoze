/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.PrimitiveTopology
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.ByteBufferBuilder
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.MeshData
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  org.joml.Matrix3f
 *  org.joml.Matrix3fc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent68
implements MinecraftAccessor {
    public static final ClientComponent68 a;
    private GpuBuffer b;
    private int c;
    private float d = Float.NaN;
    private static final long e;
    private static final long j;

    private ClientComponent68() {
    }

    /*
     * Loose catch block
     */
    public GpuBuffer a(Object[] objectArray) {
        float f;
        block32: {
            MeshData meshData;
            long l;
            block29: {
                GpuBuffer gpuBuffer;
                block27: {
                    f = ((Float)objectArray[0]).floatValue();
                    l = (Long)objectArray[1];
                    l = e ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)6300873118185907694L, (long)l);
                    GpuBuffer gpuBuffer2 = this.b;
                    {
                        catch (Throwable throwable) {
                            throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                        }
                    }
                    if (gpuBuffer2 == null) break block27;
                    try {
                        block34: {
                            if (!(Math.abs(f - this.d) < 1.0E-4f)) break block27;
                            break block34;
                            catch (Throwable throwable) {
                                throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                            }
                        }
                        return this.b;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                    }
                }
                try {
                    if (this.b == null) break block29;
                    gpuBuffer = this.b;
                }
                catch (Throwable throwable) {
                    throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                }
                gpuBuffer.close();
                this.b = null;
            }
            RandomSource randomSource = RandomSource.create((long)j);
            ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized((int)(DefaultVertexFormat.POSITION.getVertexSize() * 1500 * 4));
            try {
                BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
                for (int i = 0; i < 1500; ++i) {
                    float f2 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f3 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f4 = randomSource.nextFloat() * 2.0f - 1.0f;
                    float f5 = (0.15f + randomSource.nextFloat() * 0.1f) * f;
                    float f6 = Mth.lengthSquared((float)f2, (float)f3, (float)f4);
                    try {
                        if (f6 <= 0.010000001f || f6 >= 1.0f) continue;
                    }
                    catch (Throwable throwable) {
                        throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
                    }
                    Vector3f vector3f = new Vector3f(f2, f3, f4).normalize(100.0f);
                    float f7 = (float)(randomSource.nextDouble() * 3.1415927410125732 * 2.0);
                    Matrix3f matrix3f = new Matrix3f().rotateTowards((Vector3fc)new Vector3f((Vector3fc)vector3f).negate(), (Vector3fc)new Vector3f(0.0f, 1.0f, 0.0f)).rotateZ(-f7);
                    bufferBuilder.addVertex((Vector3fc)new Vector3f(f5, -f5, 0.0f).mul((Matrix3fc)matrix3f).add((Vector3fc)vector3f));
                    bufferBuilder.addVertex((Vector3fc)new Vector3f(f5, f5, 0.0f).mul((Matrix3fc)matrix3f).add((Vector3fc)vector3f));
                    bufferBuilder.addVertex((Vector3fc)new Vector3f(-f5, f5, 0.0f).mul((Matrix3fc)matrix3f).add((Vector3fc)vector3f));
                    bufferBuilder.addVertex((Vector3fc)new Vector3f(-f5, -f5, 0.0f).mul((Matrix3fc)matrix3f).add((Vector3fc)vector3f));
                }
                meshData = bufferBuilder.buildOrThrow();
            }
            catch (Throwable throwable) {
                block33: {
                    try {
                        if (byteBufferBuilder == null) break block33;
                    }
                    catch (Throwable throwable2) {
                        throw ZkmStringPool.a("r", (Object)throwable2, (long)6093935688115630915L, (long)l);
                    }
                    try {
                        byteBufferBuilder.close();
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                }
                throw throwable;
            }
            this.c = meshData.drawState().indexCount();
            this.b = RenderSystem.getDevice().createBuffer(() -> "Boze Scaled Stars vertex buffer", 40, meshData.vertexBuffer());
            {
                catch (Throwable throwable) {
                    block31: {
                        try {
                            if (meshData == null) break block31;
                        }
                        catch (Throwable throwable4) {
                            throw ZkmStringPool.a("r", (Object)throwable4, (long)6093935688115630915L, (long)l);
                        }
                        try {
                            meshData.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    }
                    throw throwable;
                }
            }
            if (meshData != null) {
                meshData.close();
            }
            try {
                if (byteBufferBuilder == null) break block32;
            }
            catch (Throwable throwable) {
                throw ZkmStringPool.a("r", (Object)throwable, (long)6093935688115630915L, (long)l);
            }
            byteBufferBuilder.close();
        }
        this.d = f;
        return this.b;
    }

    public int a(Object[] objectArray) {
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = 13532920723503L;
        long l = e ^ 0x519ADE8A3EECL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 903323531321903025L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new ClientComponent68();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

