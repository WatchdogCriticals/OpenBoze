/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.PrimitiveTopology
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.GpuDevice
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.system.MemoryUtil
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent63
implements MinecraftAccessor {
    public static boolean a;
    public static float b;
    private final RenderPipeline c;
    private final VertexFormat d;
    private final int e;
    private ByteBuffer f = null;
    private long g;
    private long h;
    private ByteBuffer i = null;
    private long j;
    private int k;
    private int m;
    private boolean n;
    private double o;
    private double p;
    private GpuBuffer q;
    private GpuBuffer r;
    private static final long s;
    private static final Map v;

    public ClientComponent63(RenderPipeline renderPipeline) {
        this.c = renderPipeline;
        this.d = renderPipeline.getVertexFormatBinding(0);
        this.e = this.d.getVertexSize();
    }

    public ClientComponent63(VertexFormat vertexFormat, PrimitiveTopology primitiveTopology) {
        this.c = null;
        this.d = vertexFormat;
        this.e = vertexFormat.getVertexSize();
    }

    public ClientComponent63(VertexFormat vertexFormat, PrimitiveTopology primitiveTopology, int n, int n2) {
        this(vertexFormat, primitiveTopology);
        Object[] objectArray = new Object[2];
        objectArray[1] = n2;
        objectArray[0] = n;
        this.f(objectArray);
    }

    public RenderPipeline a(Object[] objectArray) {
        return this.c;
    }

    public ClientComponent63 a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)(d - this.o)));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d2));
        MemoryUtil.memPutFloat((long)(l + 8L), (float)((float)(d3 - this.p)));
        this.h += 12L;
        return this;
    }

    public ClientComponent63 b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        double d2 = (Double)objectArray[2];
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d2));
        this.h += 8L;
        return this;
    }

    public ClientComponent63 c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d2));
        this.h += 8L;
        return this;
    }

    public ClientComponent63 d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = ((Float)objectArray[2]).floatValue();
        ((Long)objectArray[3]).longValue();
        float f4 = ((Float)objectArray[4]).floatValue();
        long l = this.h;
        MemoryUtil.memPutByte((long)l, (byte)((byte)(f * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 1L), (byte)((byte)(f2 * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 2L), (byte)((byte)(f3 * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 3L), (byte)((byte)(f4 * 255.0f * b)));
        this.h += 4L;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent63 e(Object[] objectArray) {
        float f;
        long l;
        block15: {
            float f2;
            block12: {
                float f3;
                block13: {
                    float f4;
                    CallSite callSite;
                    long l2;
                    long l3;
                    IntState5 intState5;
                    block14: {
                        IntState5 intState52;
                        block10: {
                            block11: {
                                intState5 = (IntState5)objectArray[0];
                                f3 = ((Float)objectArray[1]).floatValue();
                                l3 = (Long)objectArray[2];
                                l3 = s ^ l3;
                                l2 = this.h;
                                callSite = ZkmStringPool.a("r", (long)5257198022504200132L, (long)l3);
                                try {
                                    MemoryUtil.memPutByte((long)l2, (byte)((byte)(intState5.a(new Object[0]) * 255.0f)));
                                    l = l2 + 1L;
                                    intState52 = intState5;
                                    if (callSite != null) break block10;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5413459553206850724L, (long)l3);
                                    }
                                    catch (RuntimeException runtimeException2) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5413459553206850724L, (long)l3);
                                    }
                                }
                                {
                                    MemoryUtil.memPutByte((long)l, (byte)((byte)(intState52.b(new Object[0]) * 255.0f)));
                                    l = l2 + 2L;
                                    if (!a) break block11;
                                }
                                f4 = f3 * b;
                                break block14;
                            }
                            intState52 = intState5;
                        }
                        f4 = intState52.c(new Object[0]);
                    }
                    try {
                        f2 = f4 * 255.0f;
                        if (callSite != null) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5413459553206850724L, (long)l3);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5413459553206850724L, (long)l3);
                        }
                    }
                    {
                        MemoryUtil.memPutByte((long)l, (byte)((byte)f2));
                        l = l2 + 3L;
                        if (!a) break block13;
                    }
                    f = intState5.c(new Object[0]);
                    break block15;
                }
                f2 = f3;
            }
            f = f2 * b;
        }
        MemoryUtil.memPutByte((long)l, (byte)((byte)(f * 255.0f)));
        this.h += 4L;
        return this;
    }

    public ClientComponent63 f(Object[] objectArray) {
        float[] fArray = (float[])objectArray[0];
        ((Long)objectArray[1]).longValue();
        long l = this.h;
        MemoryUtil.memPutByte((long)l, (byte)((byte)(fArray[0] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 1L), (byte)((byte)(fArray[1] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 2L), (byte)((byte)(fArray[2] * 255.0f)));
        MemoryUtil.memPutByte((long)(l + 3L), (byte)-1);
        this.h += 4L;
        return this;
    }

    public ClientComponent63 g(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        ((Long)objectArray[2]).longValue();
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)((float)d));
        MemoryUtil.memPutFloat((long)(l + 4L), (float)((float)d2));
        this.h += 8L;
        return this;
    }

    public ClientComponent63 h(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        ((Long)objectArray[1]).longValue();
        float f2 = ((Float)objectArray[2]).floatValue();
        float f3 = ((Float)objectArray[3]).floatValue();
        float f4 = ((Float)objectArray[4]).floatValue();
        long l = this.h;
        MemoryUtil.memPutFloat((long)l, (float)f);
        MemoryUtil.memPutFloat((long)(l + 4L), (float)f2);
        MemoryUtil.memPutFloat((long)(l + 8L), (float)f3);
        MemoryUtil.memPutFloat((long)(l + 12L), (float)f4);
        this.h += 16L;
        return this;
    }

    public int a(Object[] objectArray) {
        return this.k++;
    }

    public void a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        ((Long)objectArray[2]).longValue();
        long l = this.j + (long)this.m * 4L;
        MemoryUtil.memPutInt((long)l, (int)n);
        MemoryUtil.memPutInt((long)(l + 4L), (int)n2);
        this.m += 2;
    }

    public void b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        int n4 = (Integer)objectArray[4];
        long l = this.j + (long)this.m * 4L;
        MemoryUtil.memPutInt((long)l, (int)n);
        MemoryUtil.memPutInt((long)(l + 4L), (int)n2);
        MemoryUtil.memPutInt((long)(l + 8L), (int)n3);
        MemoryUtil.memPutInt((long)(l + 12L), (int)n3);
        MemoryUtil.memPutInt((long)(l + 16L), (int)n4);
        MemoryUtil.memPutInt((long)(l + 20L), (int)n);
        this.m += 6;
    }

    public void c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        ((Long)objectArray[3]).longValue();
        long l = this.j + (long)this.m * 4L;
        MemoryUtil.memPutInt((long)l, (int)n);
        MemoryUtil.memPutInt((long)(l + 4L), (int)n2);
        MemoryUtil.memPutInt((long)(l + 8L), (int)n3);
        this.m += 3;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(Object[] var1_1) {
        block9: {
            block10: {
                var2_2 = (Long)var1_1[0];
                var2_2 = ClientComponent63.s ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)2263150679235158105L, (long)var2_2);
                try {
                    v0 = this.n;
                    if (var4_3 != null) break block9;
                }
                catch (RuntimeException v1) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v1, (long)2070946618275234617L, (long)var2_2);
                    }
                    catch (RuntimeException v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)2070946618275234617L, (long)var2_2);
                    }
                }
                if (!v0) break block10;
                throw new RuntimeException("Tried to start buffer building while already building");
            }
            try {
                this.h = this.g;
                this.k = 0;
                this.m = 0;
                this.n = true;
                v0 = ClientComponent76.a;
            }
            catch (RuntimeException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)2070946618275234617L, (long)var2_2);
            }
        }
        if (!v0) ** GOTO lbl33
        var5_4 = ClientComponent63.l.gameRenderer.mainCamera().position();
        try {
            this.o = var5_4.x;
            this.p = var5_4.z;
            if (var4_3 == null) return;
lbl33:
            // 2 sources

            this.o = 0.0;
        }
        catch (RuntimeException v4) {
            throw ZkmStringPool.a("r", (Object)v4, (long)2070946618275234617L, (long)var2_2);
        }
        this.p = 0.0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void e(Object[] objectArray) {
        block5: {
            ClientComponent63 clientComponent63;
            block6: {
                long l = (Long)objectArray[0];
                l = s ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)686613774501213878L, (long)l);
                try {
                    clientComponent63 = this;
                    if (callSite != null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)743796390095853014L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)743796390095853014L, (long)l);
                    }
                }
                if (clientComponent63.n) break block6;
                throw new RuntimeException("Tried to end buffer building while not building");
            }
            clientComponent63 = this;
        }
        clientComponent63.n = false;
    }

    public boolean a(Object[] objectArray) {
        return this.n;
    }

    public GpuBuffer a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = s ^ l) ^ 0x37F10B84C2E7L;
        this.f.limit(this.c(new Object[0]));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = "Boze vertex buffer";
        objectArray2[3] = l2;
        objectArray2[2] = 40;
        objectArray2[1] = this.f;
        objectArray2[0] = this.q;
        this.q = ClientComponent63.c(objectArray2);
        return this.q;
    }

    public GpuBuffer b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = s ^ l) ^ 0xC7E6A3D7F48L;
        this.i.limit(this.m * 4);
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = "Boze index buffer";
        objectArray2[3] = l2;
        objectArray2[2] = 72;
        objectArray2[1] = this.i;
        objectArray2[0] = this.r;
        this.r = ClientComponent63.c(objectArray2);
        return this.r;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static GpuBuffer c(Object[] objectArray) {
        GpuDevice gpuDevice;
        ByteBuffer byteBuffer;
        GpuBuffer gpuBuffer;
        block18: {
            GpuBuffer gpuBuffer2;
            block19: {
                String string;
                int n;
                block20: {
                    CallSite callSite;
                    long l;
                    block16: {
                        block17: {
                            gpuBuffer = (GpuBuffer)objectArray[0];
                            byteBuffer = (ByteBuffer)objectArray[1];
                            n = (Integer)objectArray[2];
                            l = (Long)objectArray[3];
                            string = (String)objectArray[4];
                            l = s ^ l;
                            gpuDevice = RenderSystem.getDevice();
                            callSite = ZkmStringPool.a("r", (long)-1628838698990365100L, (long)l);
                            try {
                                gpuBuffer2 = gpuBuffer;
                                if (callSite != null) break block16;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-1535698189818235596L, (long)l);
                                }
                                catch (RuntimeException runtimeException2) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-1535698189818235596L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-1535698189818235596L, (long)l);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-1535698189818235596L, (long)l);
                                        }
                                    }
                                }
                            }
                            {
                                if (gpuBuffer2 == null) break block17;
                                if (gpuBuffer.size() >= (long)byteBuffer.remaining()) break block18;
                            }
                        }
                        gpuBuffer2 = gpuBuffer;
                    }
                    try {
                        if (callSite != null) break block19;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-1535698189818235596L, (long)l);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-1535698189818235596L, (long)l);
                        }
                    }
                    {
                        if (gpuBuffer2 == null) break block20;
                    }
                    gpuBuffer.close();
                }
                gpuBuffer2 = gpuDevice.createBuffer((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$upload$0(java.lang.String ), ()Ljava/lang/String;)((String)string), n, byteBuffer);
            }
            return gpuBuffer2;
        }
        gpuDevice.createCommandEncoder().writeToBuffer(gpuBuffer.slice(), byteBuffer);
        return gpuBuffer;
    }

    public int b(Object[] objectArray) {
        return this.m;
    }

    public int c(Object[] objectArray) {
        return (int)(this.h - this.g);
    }

    private void f(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        this.f = BufferUtils.createByteBuffer((int)(this.e * n));
        this.h = this.g = MemoryUtil.memAddress0((ByteBuffer)this.f);
        this.i = BufferUtils.createByteBuffer((int)(n2 * 4));
        this.j = MemoryUtil.memAddress0((ByteBuffer)this.i);
    }

    public void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = s ^ l) ^ 0x70E2A51F2676L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = 6;
        objectArray2[0] = 4;
        this.i(objectArray2);
    }

    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = s ^ l) ^ 0x28BC198B4A00L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = 2;
        objectArray2[0] = 2;
        this.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] objectArray) {
        int n;
        block33: {
            int n2;
            int n3;
            int n4;
            int n5;
            long l;
            int n6;
            block31: {
                block32: {
                    int n7;
                    int n8;
                    block30: {
                        ClientComponent63 clientComponent63;
                        block28: {
                            block29: {
                                n8 = (Integer)objectArray[0];
                                n6 = (Integer)objectArray[1];
                                l = (Long)objectArray[2];
                                l = s ^ l;
                                CallSite callSite = ZkmStringPool.a("r", (long)-7672415560727500105L, (long)l);
                                try {
                                    clientComponent63 = this;
                                    if (callSite != null) break block28;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException2) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7614685620224325161L, (long)l);
                                        }
                                        catch (RuntimeException runtimeException3) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-7614685620224325161L, (long)l);
                                            }
                                            catch (RuntimeException runtimeException4) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-7614685620224325161L, (long)l);
                                            }
                                        }
                                    }
                                }
                                {
                                    if (clientComponent63.f == null) break block29;
                                    if (this.i != null) break block30;
                                }
                            }
                            clientComponent63 = this;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = 2048;
                        objectArray2[0] = 1024;
                        clientComponent63.f(objectArray2);
                        return;
                    }
                    try {
                        if ((this.k + n8) * this.e < this.f.capacity()) break block31;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
                    }
                    n = this.c(new Object[0]);
                    n5 = Math.max(this.f.capacity() * 2, this.f.capacity() + n8 * this.e);
                    int n9 = 0x4000000;
                    try {
                        n7 = n5;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-7614685620224325161L, (long)l);
                        }
                    }
                    {
                        if (n7 <= 0x4000000) break block32;
                        throw new OutOfMemoryError("Buffer would exceed maximum size limit of 67108864 bytes");
                    }
                }
                ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n5);
                MemoryUtil.memCopy((long)MemoryUtil.memAddress0((ByteBuffer)this.f), (long)MemoryUtil.memAddress0((ByteBuffer)byteBuffer), (long)n);
                this.f = byteBuffer;
                this.g = MemoryUtil.memAddress0((ByteBuffer)this.f);
                this.h = this.g + (long)n;
            }
            try {
                try {
                    if ((this.m + n6) * 4 < this.i.capacity()) return;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
                }
                n4 = this.i.capacity() * 2;
                n3 = this.i.capacity() + n6 * 4;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
            }
            n = Math.max(n4, n3);
            n5 = 0x4000000;
            try {
                n2 = n;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7614685620224325161L, (long)l);
                }
                catch (RuntimeException runtimeException6) {
                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)-7614685620224325161L, (long)l);
                }
            }
            {
                if (n2 <= 0x4000000) break block33;
                throw new OutOfMemoryError("Buffer would exceed maximum size limit of 67108864 bytes");
            }
        }
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n);
        MemoryUtil.memCopy((long)MemoryUtil.memAddress0((ByteBuffer)this.i), (long)MemoryUtil.memAddress0((ByteBuffer)byteBuffer), (long)((long)this.m * 4L));
        this.i = byteBuffer;
        this.j = MemoryUtil.memAddress0((ByteBuffer)this.i);
    }

    static {
        s = 58310901669752L;
        v = new HashMap(13);
        a = false;
        b = 1.0f;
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

