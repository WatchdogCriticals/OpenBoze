/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.IndexType
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderPass
 *  com.mojang.blaze3d.systems.RenderPass$RenderArea
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.GpuSampler
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.util.ARGB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ClientComponent78;
import dev.boze.client.renderer.TransformUniformHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent77
implements MinecraftAccessor {
    private static final ClientComponent77 a;
    private static boolean b;
    private GpuTextureView c;
    private GpuTextureView d;
    private IntState5 e;
    private RenderPipeline f;
    private ClientComponent63 g;
    private Matrix4f h;
    private final HashMap i = new HashMap();
    private final HashMap j = new HashMap();
    private static final long k;
    private static final Map o;

    private ClientComponent77() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static ClientComponent77 a(Object[] objectArray) {
        boolean bl;
        Matrix4f matrix4f;
        ClientComponent63 clientComponent63;
        RenderPipeline renderPipeline;
        GpuTextureView gpuTextureView;
        GpuTextureView gpuTextureView2;
        block5: {
            block6: {
                gpuTextureView2 = (GpuTextureView)objectArray[0];
                gpuTextureView = (GpuTextureView)objectArray[1];
                long l = (Long)objectArray[2];
                renderPipeline = (RenderPipeline)objectArray[3];
                clientComponent63 = (ClientComponent63)objectArray[4];
                matrix4f = (Matrix4f)objectArray[5];
                l = k ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8436338627828550179L, (long)l);
                try {
                    bl = b;
                    if (callSite != null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8377779386629193209L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8377779386629193209L, (long)l);
                    }
                }
                if (!bl) break block6;
                throw new RuntimeException("Tried to render two things at once");
            }
            bl = true;
        }
        b = bl;
        ClientComponent77.a.c = gpuTextureView2;
        ClientComponent77.a.d = gpuTextureView;
        ClientComponent77.a.f = renderPipeline;
        ClientComponent77.a.g = clientComponent63;
        ClientComponent77.a.h = matrix4f;
        return a;
    }

    public static ClientComponent77 b(Object[] objectArray) {
        RenderTarget renderTarget = (RenderTarget)objectArray[0];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[2];
        PoseStack poseStack = (PoseStack)objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = (l = k ^ l) ^ 0x75CEED1A7C64L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = poseStack.last().pose();
        objectArray2[4] = clientComponent63;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l2;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        return ClientComponent77.a(objectArray2);
    }

    public static ClientComponent77 c(Object[] objectArray) {
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[0];
        long l = (Long)objectArray[1];
        GpuTextureView gpuTextureView2 = (GpuTextureView)objectArray[2];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[3];
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[4];
        long l2 = (l = k ^ l) ^ 0x3A988E817AB6L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = null;
        objectArray2[4] = clientComponent63;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l2;
        objectArray2[1] = gpuTextureView2;
        objectArray2[0] = gpuTextureView;
        return ClientComponent77.a(objectArray2);
    }

    public static ClientComponent77 d(Object[] objectArray) {
        RenderTarget renderTarget = (RenderTarget)objectArray[0];
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = (l = k ^ l) ^ 0x127A9C6C6B81L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = null;
        objectArray2[4] = clientComponent63;
        objectArray2[3] = renderPipeline;
        objectArray2[2] = l2;
        objectArray2[1] = renderTarget.getDepthTextureView();
        objectArray2[0] = renderTarget.getColorTextureView();
        return ClientComponent77.a(objectArray2);
    }

    public ClientComponent77 e(Object[] objectArray) {
        String string = (String)objectArray[0];
        GpuBufferSlice gpuBufferSlice = (GpuBufferSlice)objectArray[1];
        this.i.put(string, gpuBufferSlice);
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent77 f(Object[] objectArray) {
        GpuSampler gpuSampler;
        String string = (String)objectArray[0];
        GpuTextureView gpuTextureView = (GpuTextureView)objectArray[1];
        long l = (Long)objectArray[2];
        GpuSampler gpuSampler2 = (GpuSampler)objectArray[3];
        l = k ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-138754471812333278L, (long)l);
        try {
            if (string == null) return this;
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-53138068976240904L, (long)l);
            }
            catch (RuntimeException runtimeException2) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-53138068976240904L, (long)l);
                }
                catch (RuntimeException runtimeException3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-53138068976240904L, (long)l);
                    }
                    catch (RuntimeException runtimeException4) {
                        throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-53138068976240904L, (long)l);
                    }
                }
            }
        }
        {
            if (gpuTextureView == null) return this;
            gpuSampler = gpuSampler2;
            if (callSite != null) return this;
        }
        if (gpuSampler == null) return this;
        gpuSampler = this.j.put(string, Pair.of((Object)gpuTextureView, (Object)gpuSampler2));
        return this;
    }

    public ClientComponent77 g(Object[] objectArray) {
        IntState5 intState5 = (IntState5)objectArray[0];
        this.e = intState5;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block58: {
            block60: {
                int[] nArray;
                long l;
                long l2;
                long l3;
                long l4;
                block59: {
                    block62: {
                        block61: {
                            int n;
                            int[] nArray2;
                            long l5;
                            block57: {
                                block56: {
                                    long l6;
                                    block55: {
                                        ClientComponent77 clientComponent77;
                                        l4 = (Long)objectArray[0];
                                        long l7 = l4 = k ^ l4;
                                        long l8 = l7 ^ 0x1111F2D6972L;
                                        l3 = l7 ^ 0x67AAC570D40FL;
                                        l6 = l7 ^ 0x443688FBAB10L;
                                        l5 = l7 ^ 0x5D83C05BE6F1L;
                                        l2 = l7 ^ 0x5C25A4C969A0L;
                                        l = l7 ^ 0x1AA42EE5D21L;
                                        CallSite callSite = ZkmStringPool.a("r", (long)-32260158626135876L, (long)l4);
                                        try {
                                            clientComponent77 = this;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                                            }
                                            catch (RuntimeException runtimeException2) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-81804555396909210L, (long)l4);
                                            }
                                        }
                                        {
                                            if (!clientComponent77.g.a(new Object[0])) break block55;
                                        }
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l8;
                                        this.g.e(objectArray2);
                                    }
                                    try {
                                        if (this.c == null) break block56;
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = new RenderPass.RenderArea(0, 0, this.c.getWidth(0), this.c.getHeight(0));
                                        objectArray3[0] = l6;
                                        nArray2 = ClientComponent78.a(objectArray3);
                                        break block57;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                                    }
                                }
                                nArray2 = null;
                            }
                            nArray = nArray2;
                            try {
                                n = this.g.b(new Object[0]);
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                                }
                                catch (RuntimeException runtimeException3) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-81804555396909210L, (long)l4);
                                    }
                                    catch (RuntimeException runtimeException4) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-81804555396909210L, (long)l4);
                                        }
                                        catch (RuntimeException runtimeException5) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-81804555396909210L, (long)l4);
                                            }
                                            catch (RuntimeException runtimeException6) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)-81804555396909210L, (long)l4);
                                                }
                                                catch (RuntimeException runtimeException7) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException7, (long)-81804555396909210L, (long)l4);
                                                    }
                                                    catch (RuntimeException runtimeException8) {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException8, (long)-81804555396909210L, (long)l4);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (n <= 0) break block58;
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l5;
                                objectArray4[0] = nArray;
                                if (ClientComponent78.a(objectArray4)) break block58;
                            }
                            if (ClientComponent76.a) break block61;
                            if (this.h == null) break block62;
                        }
                        RenderSystem.getModelViewStack().pushMatrix();
                    }
                    try {
                        try {
                            if (this.h == null) break block59;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                        }
                        RenderSystem.getModelViewStack().mul((Matrix4fc)this.h);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                    }
                }
                try {
                    if (ClientComponent76.a) {
                        ClientComponent77.b(new Object[0]);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l3;
                GpuBuffer gpuBuffer = this.g.a(objectArray5);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                GpuBuffer gpuBuffer2 = this.g.b(objectArray6);
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = RenderSystem.getModelViewStack();
                objectArray7[0] = ClientComponent76.d;
                GpuBufferSlice gpuBufferSlice = TransformUniformHelper.a(objectArray7);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l;
                RenderPass renderPass = this.a(objectArray8);
                renderPass.setPipeline(this.f);
                renderPass.setUniform("TransformUBO", gpuBufferSlice);
                for (String string : this.i.keySet()) {
                    try {
                        renderPass.setUniform(string, (GpuBufferSlice)this.i.get(string));
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                    }
                }
                for (String string : this.j.keySet()) {
                    try {
                        renderPass.bindTexture(string, (GpuTextureView)((Pair)this.j.get(string)).getFirst(), (GpuSampler)((Pair)this.j.get(string)).getSecond());
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                    }
                }
                try {
                    if (nArray != null) {
                        renderPass.enableScissor(nArray[0], nArray[1], nArray[2], nArray[3]);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                }
                renderPass.setVertexBuffer(0, gpuBuffer.slice());
                renderPass.setIndexBuffer(gpuBuffer2, IndexType.INT);
                renderPass.drawIndexed(this.g.b(new Object[0]), 1, 0, 0, 0);
                renderPass.close();
                try {
                    if (ClientComponent76.a) break block60;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-81804555396909210L, (long)l4);
                    }
                    catch (RuntimeException runtimeException9) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException9, (long)-81804555396909210L, (long)l4);
                        }
                        catch (RuntimeException runtimeException10) {
                            throw ZkmStringPool.a("r", (Object)runtimeException10, (long)-81804555396909210L, (long)l4);
                        }
                    }
                }
                {
                    if (this.h == null) break block58;
                }
            }
            RenderSystem.getModelViewStack().popMatrix();
        }
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i.clear();
        this.j.clear();
        b = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private RenderPass a(Object[] objectArray) {
        RenderPass renderPass;
        Optional optional;
        block11: {
            ClientComponent77 clientComponent77;
            OptionalDouble optionalDouble;
            long l;
            block10: {
                Optional<Object> optional2;
                l = (Long)objectArray[0];
                l = k ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5663416084467462569L, (long)l);
                try {
                    optional2 = this.e != null ? Optional.of(ARGB.vector4fFromARGB32((int)ARGB.color((int)0, (int)this.e.d, (int)this.e.e, (int)this.e.f))) : Optional.empty();
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5748917844558825075L, (long)l);
                }
                optional = optional2;
                optionalDouble = OptionalDouble.of(0.0);
                try {
                    clientComponent77 = this;
                    if (callSite != null) break block10;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5748917844558825075L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5748917844558825075L, (long)l);
                    }
                }
                {
                    if (clientComponent77.d == null) break block11;
                }
                clientComponent77 = this;
            }
            try {
                if (clientComponent77.f.wantsDepthTexture()) {
                    renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Pass", this.c, optional, this.d, optionalDouble);
                    return renderPass;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)5748917844558825075L, (long)l);
            }
        }
        renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Pass", this.c, optional);
        return renderPass;
    }

    private static void b(Object[] objectArray) {
        Vec3 vec3 = ClientComponent77.l.gameRenderer.mainCamera().position();
        RenderSystem.getModelViewStack().translate(0.0f, (float)(-vec3.y), 0.0f);
    }

    static {
        k = 31649542040628L;
        o = new HashMap(13);
        a = new ClientComponent77();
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

