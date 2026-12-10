/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.renderer.DynamicUniformStorage
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.DynamicUniformStorage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class TextComponent5
implements MinecraftAccessor {
    public RenderTarget a;
    public RenderPipeline b;
    private static final int c;
    public static final DynamicUniformStorage d;
    private static final long i;
    private static final Map n;

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        RenderPipeline renderPipeline = (RenderPipeline)objectArray[1];
        this.a = new TextureTarget("Boze Framebuffer", l.getWindow().getWidth(), l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        this.b = renderPipeline;
    }

    public abstract boolean a(Object[] var1);

    public abstract void b(Object[] var1);

    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x744209583D7BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.a(objectArray2);
    }

    public void c(Object[] objectArray) {
        Runnable runnable = (Runnable)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = i ^ l) ^ 0x2587E173E5DCL;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = TextComponent5.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray2[2] = l2;
        objectArray2[1] = TextComponent5.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray2[0] = runnable;
        this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        boolean bl;
        block12: {
            ClientComponent77 clientComponent77;
            long l;
            long l2;
            block13: {
                CallSite callSite;
                long l3;
                long l4;
                boolean bl2;
                GpuTextureView gpuTextureView;
                long l5;
                GpuTextureView gpuTextureView2;
                block11: {
                    Runnable runnable;
                    block10: {
                        Runnable runnable2 = (Runnable)objectArray[0];
                        gpuTextureView2 = (GpuTextureView)objectArray[1];
                        l5 = (Long)objectArray[2];
                        gpuTextureView = (GpuTextureView)objectArray[3];
                        bl2 = (Boolean)objectArray[4];
                        long l6 = l5 = i ^ l5;
                        l2 = l6 ^ 0x3C947F80803EL;
                        l4 = l6 ^ 0x63FDB95A63DDL;
                        l3 = l6 ^ 0x5491FB9081A0L;
                        l = l6 ^ 0x3F5C45EEC016L;
                        long l7 = l6 ^ 0x50CBE7538747L;
                        callSite = ZkmStringPool.a("r", (long)-7907063179954573816L, (long)l5);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l7;
                        if (!this.a(objectArray2)) {
                            return;
                        }
                    
                        
                        runnable = runnable2;
                        if (callSite == false) break block10;
                        if (runnable == null) break block11;
                    
                        runnable = runnable2;
                    }
                    runnable.run();
                }
                Object[] objectArray3 = new Object[5];
                objectArray3[4] = ClientHelper5.a;
                objectArray3[3] = this.b;
                objectArray3[2] = gpuTextureView;
                objectArray3[1] = l4;
                objectArray3[0] = gpuTextureView2;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent5.l.getWindow().getWidth(), TextComponent5.l.getWindow().getHeight()));
                objectArray4[0] = "SizeUBO";
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                objectArray5[2] = l3;
                objectArray5[1] = this.a.getColorTextureView();
                objectArray5[0] = "u_Texture";
                clientComponent77 = ClientComponent77.c(objectArray3).e(objectArray4).f(objectArray5);
                
                bl = bl2;
                if (callSite == false) break block12;
            
                {
                    if (!bl) break block13;
                }
                clientComponent77.g(new Object[]{IntState5.c});
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l;
            objectArray6[0] = clientComponent77;
            this.b(objectArray6);
            ClientComponent76.a = true;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l2;
            clientComponent77.a(objectArray7);
            bl = false;
        }
        ClientComponent76.a = bl;
    }

    public void e(Object[] objectArray) {
        RenderTarget renderTarget;
        int n;
        int n2;
        block2: {
            block3: {
                n2 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                long l = (Long)objectArray[2];
                CallSite callSite = ZkmStringPool.a("r", (long)4550919680168100708L, (long)l);
                
                renderTarget = this.a;
                if (callSite == false) break block2;
                if (renderTarget != null) break block3;
            
                return;
            }
            renderTarget = this.a;
        }
        renderTarget.resize(n2, n);
    }

    public static void f(Object[] objectArray) {
        d.endFrame();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = 124566537501506L;
        long l = i ^ 0x49B18BA278FL;
        n = new HashMap(13);
        ZkmStringPool.a("r", (int)64, (long)-2809390716258459238L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5490457546420354141L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                c = new Std140SizeCalculator().putVec2().get();
                d = new DynamicUniformStorage("Boze Size UBO", c, (int)l3);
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

