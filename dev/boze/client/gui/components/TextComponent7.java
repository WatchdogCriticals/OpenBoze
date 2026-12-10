/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent7
implements MinecraftAccessor {
    public static final TextComponent7 a;
    private RenderTarget b;
    private final UMaskRenderHelper c;
    private int d;
    private static final long e;
    private static final Map h;

    private TextComponent7() {
        long l = e ^ 0x59AA9C472467L;
        long l2 = l ^ 0x93E855886F5L;
        this.c = new UMaskRenderHelper(0, 1.0f, l2, false);
        this.d = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RenderTarget a(Object[] objectArray) {
        RenderTarget renderTarget;
        block15: {
            int n;
            CallSite callSite;
            long l;
            long l2;
            int n2;
            block13: {
                block14: {
                    n2 = (Integer)objectArray[0];
                    l2 = (Long)objectArray[1];
                    l = (l2 = e ^ l2) ^ 0x3F6759678DF3L;
                    callSite = ZkmStringPool.a("r", (long)-3445240239190119300L, (long)l2);
                    
                    n = n2;
                    if (callSite == false) break block13;
                
                    {
                        if (n > 0) break block14;
                        return null;
                    }
                }
                n = n2;
            }
            
            if (n != this.d) {
                this.d = n2;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = n2;
                this.c.j(objectArray2);
                this.c.k(new Object[]{Float.valueOf(1.0f)});
                this.c.l(new Object[]{false});
            }
        
            
            renderTarget = this.b;
            if (callSite == false) return renderTarget;
        
            {
                if (renderTarget != null) break block15;
            }
            this.b = new TextureTarget("Boze Star Bloom", TextComponent7.l.getWindow().getWidth(), TextComponent7.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Star Bloom Clear", this.b.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), this.b.getDepthTextureView(), OptionalDouble.of(0.0)).close();
        renderTarget = this.b;
        return renderTarget;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        RenderTarget renderTarget;
        long l;
        long l2;
        long l3;
        long l4;
        block9: {
            TextComponent7 textComponent7;
            CallSite callSite;
            long l5;
            long l6;
            long l7;
            block8: {
                l7 = (Long)objectArray[0];
                long l8 = l7 = e ^ l7;
                l4 = l8 ^ 0x6C1B8BC31615L;
                l6 = l8 ^ 0x38ABB5A2E1CL;
                l3 = l8 ^ 0x7E4F9A35A885L;
                l5 = l8 ^ 0x33724D19F5F6L;
                l2 = l8 ^ 0x41E0FD3178BL;
                l = l8 ^ 0x1B905FF4E4C1L;
                callSite = ZkmStringPool.a("r", (long)319517398589716515L, (long)l7);
                
                textComponent7 = this;
                if (callSite == false) break block8;
            
                {
                    if (textComponent7.d <= 0) return;
                }
                textComponent7 = this;
            }
            
            renderTarget = textComponent7.b;
            if (callSite == false) break block9;
            if (renderTarget == null) {
                return;
            }
        
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = ClientHelper5.a;
            objectArray3[3] = EspPipelineHelper.E;
            objectArray3[2] = null;
            objectArray3[1] = l5;
            objectArray3[0] = this.c.a(objectArray2);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent7.l.getWindow().getWidth(), TextComponent7.l.getWindow().getHeight()));
            objectArray4[0] = "SizeUBO";
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            objectArray5[2] = l2;
            objectArray5[1] = this.b.getColorTextureView();
            objectArray5[0] = "u_Texture";
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            ClientComponent77.c(objectArray3).e(objectArray4).f(objectArray5).g(new Object[]{IntState5.c}).a(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l6;
            this.c.d(objectArray7);
            renderTarget = TextComponent7.l.gameRenderer.mainRenderTarget();
        }
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = l;
        objectArray8[2] = ClientHelper5.a;
        objectArray8[1] = EspPipelineHelper.E;
        objectArray8[0] = renderTarget;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent7.l.getWindow().getWidth(), TextComponent7.l.getWindow().getHeight()));
        objectArray9[0] = "SizeUBO";
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l3;
        Object[] objectArray11 = new Object[4];
        objectArray11[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray11[2] = l2;
        objectArray11[1] = this.c.a(objectArray10);
        objectArray11[0] = "u_Texture";
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l4;
        ClientComponent77.d(objectArray8).e(objectArray9).f(objectArray11).a(objectArray12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        TextComponent7 textComponent7;
        long l;
        int n;
        int n2;
        block5: {
            block6: {
                int n3 = (Integer)objectArray[0];
                int n4 = (Integer)objectArray[1];
                int n5 = (Integer)objectArray[2];
                n2 = (Integer)objectArray[3];
                n = (Integer)objectArray[4];
                long l2 = ((long)n3 << 32 | (long)n4 << 48 >>> 32 | (long)n5 << 48 >>> 48) ^ e;
                l = l2 ^ 0x352991E48CACL;
                CallSite callSite = ZkmStringPool.a("r", (long)-297799686792099950L, (long)l2);
                
                textComponent7 = this;
                if (callSite == false) break block5;
            
                {
                    if (textComponent7.b == null) break block6;
                }
                this.b.resize(n2, n);
            }
            textComponent7 = this;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = n;
        objectArray2[0] = n2;
        textComponent7.c.i(objectArray2);
    }

    static {
        e = 78980456182985L;
        h = new HashMap(13);
        a = new TextComponent7();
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

