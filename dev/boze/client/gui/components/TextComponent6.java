/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent6
implements MinecraftAccessor {
    private RenderTarget a;
    public final Jo8AebRenderHelper b;
    private final UMaskRenderHelper c;
    private int d;
    private boolean e;
    private static final long f = 82370556628642L;
    private static final Map i = new HashMap(13);

    public TextComponent6() {
        long l;
        long l2 = l = f ^ 0x4D80A7A05753L;
        long l3 = l2 ^ 0x77072A0BA85CL;
        long l4 = l2 ^ 0x102BCF738FAAL;
        this.b = new Jo8AebRenderHelper(false, l3, true);
        this.d = 0;
        this.e = false;
        this.c = new UMaskRenderHelper(0, 1.0f, l4, false);
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = f ^ l) ^ 0x673423C9BC1FL;
        this.d = n;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = n;
        this.c.j(objectArray2);
        this.c.k(new Object[]{Float.valueOf(1.0f)});
        this.c.l(new Object[]{false});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = f ^ l;
            callSite = ZkmStringPool.a("r", (long)5766891164803034180L, (long)l);
            
            n = this.e;
            if (callSite == false) break block7;
        
            {
                if (n == 0) return 0 != 0;
            }
            n = this.d;
        }
        
        if (callSite == false) return n != 0;
        if (n <= 0) return 0 != 0;
        return 1 != 0;
    
    }

    public void b(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.e = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block13: {
            block12: {
                TextComponent6 textComponent6;
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        long l2 = (l = f ^ l) ^ 0xE72DFE54EF5L;
                        callSite = ZkmStringPool.a("r", (long)-7902647434734427957L, (long)l);
                        
                        textComponent6 = this;
                        if (callSite != false) break block10;
                    
                        {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            if (textComponent6.a(objectArray2)) break block11;
                            return;
                        }
                    }
                    textComponent6 = this;
                }
                
                if (callSite != false) break block12;
            
                {
                    if (textComponent6.a != null) break block13;
                }
                textComponent6 = this;
            }
            textComponent6.a = new TextureTarget("Boze Line Bloom", l.getWindow().getWidth(), l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Line Bloom Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void d(Object[] objectArray) {
        TextComponent6 textComponent6;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        block12: {
            long l7;
            PoseStack poseStack;
            block13: {
                CallSite callSite;
                long l8;
                block10: {
                    block11: {
                        l8 = (Long)objectArray[0];
                        poseStack = (PoseStack)objectArray[1];
                        long l9 = l8 = f ^ l8;
                        l7 = l9 ^ 0x25B13C81CA0EL;
                        l6 = l9 ^ 0x15A7867482B4L;
                        long l10 = l9 ^ 0x8C234604E64L;
                        l5 = l9 ^ 0x7A36B6EDBABDL;
                        l4 = l9 ^ 0x7F397823C24L;
                        l3 = l9 ^ 0x4ACE40AE6157L;
                        l2 = l9 ^ 0x7DA20264832AL;
                        l = l9 ^ 0x622C52437060L;
                        callSite = ZkmStringPool.a("r", (long)-7870833406621933478L, (long)l8);
                        
                        textComponent6 = this;
                        if (callSite != false) break block10;
                    
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        if (textComponent6.a(objectArray2)) break block11;
                        return;
                    }
                    textComponent6 = this;
                }
                
                if (callSite != false) break block12;
            
                if (textComponent6.a != null) break block13;
                return;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l7;
            objectArray3[1] = this.a;
            objectArray3[0] = poseStack;
            this.b.d(objectArray3);
            textComponent6 = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        GpuTextureView gpuTextureView = textComponent6.c.a(objectArray4);
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = ClientHelper5.a;
        objectArray5[3] = EspPipelineHelper.E;
        objectArray5[2] = null;
        objectArray5[1] = l3;
        objectArray5[0] = gpuTextureView;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent6.l.getWindow().getWidth(), TextComponent6.l.getWindow().getHeight()));
        objectArray6[0] = "SizeUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray7[2] = l2;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Texture";
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l6;
        ClientComponent77.c(objectArray5).e(objectArray6).f(objectArray7).g(new Object[]{IntState5.c}).a(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l5;
        this.c.d(objectArray9);
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = l;
        objectArray10[2] = ClientHelper5.a;
        objectArray10[1] = EspPipelineHelper.E;
        objectArray10[0] = TextComponent6.l.gameRenderer.mainRenderTarget();
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent6.l.getWindow().getWidth(), TextComponent6.l.getWindow().getHeight()));
        objectArray11[0] = "SizeUBO";
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l4;
        Object[] objectArray13 = new Object[4];
        objectArray13[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        objectArray13[2] = l2;
        objectArray13[1] = this.c.a(objectArray12);
        objectArray13[0] = "u_Texture";
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l6;
        ClientComponent77.d(objectArray10).e(objectArray11).f(objectArray13).a(objectArray14);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        TextComponent6 textComponent6;
        long l;
        int n;
        int n2;
        block5: {
            block6: {
                n2 = (Integer)objectArray[0];
                n = (Integer)objectArray[1];
                long l2 = (Long)objectArray[2];
                l = (l2 = f ^ l2) ^ 0x7039852DA080L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2886167637941687362L, (long)l2);
                
                textComponent6 = this;
                if (callSite == false) break block5;
            
                {
                    if (textComponent6.a == null) break block6;
                }
                this.a.resize(n2, n);
            }
            textComponent6 = this;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = n;
        objectArray2[0] = n2;
        textComponent6.c.i(objectArray2);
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

