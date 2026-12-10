/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.RenderSystem
 *  org.joml.Vector4f
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.OffonMode;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GuiUniformHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import org.joml.Vector4f;

public class GuiUniformRenderPass
extends TextComponent5 {
    private final UMaskRenderHelper f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 22662639924593L;
    private static final Map q = new HashMap(13);

    public GuiUniformRenderPass(RenderPipeline renderPipeline, RenderPipeline renderPipeline2, long l) {
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x57F30BD70BE6L;
        long l4 = l2 ^ 0x5F30699D6F7DL;
        this.f = new UMaskRenderHelper(HUD.x.ah.a(new Object[0]), HUD.x.ai.a(new Object[0]).floatValue(), l4, false);
        this.g = renderPipeline;
        this.h = renderPipeline2;
        Object[] objectArray = new Object[2];
        objectArray[1] = renderPipeline;
        objectArray[0] = l3;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        block13: {
            GuiUniformRenderPass guiUniformRenderPass;
            RenderPipeline renderPipeline;
            long l;
            block12: {
                RenderPipeline renderPipeline2;
                CallSite callSite;
                long l2;
                block14: {
                    GuiUniformRenderPass guiUniformRenderPass2;
                    block10: {
                        block11: {
                            long l3 = (Long)objectArray[0];
                            int n = (Integer)objectArray[1];
                            l2 = (l3 << 8 | (long)n << 56 >>> 56) ^ j;
                            l = l2 ^ 0x1407485AFA7FL;
                            callSite = ZkmStringPool.a("r", (long)-3554734417379460044L, (long)l2);
                            
                            guiUniformRenderPass2 = this;
                            if (callSite != false) break block10;
                        
                            {
                                if (guiUniformRenderPass2.f.a(new Object[0]) <= 0) break block11;
                            }
                            renderPipeline2 = this.h;
                            break block14;
                        }
                        guiUniformRenderPass2 = this;
                    }
                    renderPipeline2 = guiUniformRenderPass2.g;
                }
                renderPipeline = renderPipeline2;
                
                guiUniformRenderPass = this;
                if (callSite != false) break block12;
            
                {
                    if (guiUniformRenderPass.b == renderPipeline) break block13;
                }
                guiUniformRenderPass = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline;
            objectArray2[0] = l;
            guiUniformRenderPass.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2 = GuiUniformRenderPass.j ^ var2_2;
        var4_3 = v0 ^ 120440143605244L;
        var6_4 = v0 ^ 64521268005836L;
        var8_5 = v0 ^ 120304208356993L;
        v1 = v0 ^ 5331463386710L;
        var10_6 = v1 >>> 8;
        var12_7 = (int)(v1 << 56 >>> 56);
        var13_8 = v0 ^ 55937785881453L;
        var15_9 = v0 ^ 84574600092292L;
        var17_10 = ZkmStringPool.a("r", (long)-3635500406792192237L, (long)var2_2);
        
        v2 = new Object[1];
        v2[0] = var15_9;
        if (!this.a(v2)) {
            return;
        }
    
        var18_11 = (KeepAddMode)HUD.x.aj.a();
        
        v4 = this.f;
        v5 = HUD.x.ah.a(new Object[0]);
        v6 = HUD.x.ai.a(new Object[0]).floatValue();
        v7 = var18_11 != KeepAddMode.Off;
    
        
        v9 = new Object[4];
        v9[3] = var4_3;
        v9[2] = v7;
        v9[1] = Float.valueOf(v6);
        v9[0] = v5;
        v4.a(v9);
        v10 = new Object[2];
        v10[1] = (int)((byte)var12_7);
        v10[0] = var10_6;
        this.g(v10);
        v11 = this;
    
        {
            if (v11.f.a(new Object[0]) <= 0) ** GOTO lbl92
            RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderOutline$0(), ()Ljava/lang/String;)(), this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            v17 = this;
        }
        v18 = new Object[1];
        v18[0] = var13_8;
        v19 = new Object[5];
        v19[4] = true;
        v19[3] = GuiUniformRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        v19[2] = var8_5;
        v19[1] = this.f.a(v18);
        v19[0] = (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$renderOutline$1(), ()V)((GuiUniformRenderPass)this);
        v17.d(v19);
        if (var18_11 == KeepAddMode.Add) {
            v20 = new Object[2];
            v20[1] = null;
            v20[0] = OffonMode.OFF;
            this.f.b(v20);
        } else {
            v21 = new Object[2];
            v21[1] = this.a.getColorTextureView();
            v21[0] = OffonMode.INVERSE;
            this.f.b(v21);
        }
        
        v22 = new Object[1];
        v22[0] = var6_4;
        this.f.c(v22);
        return;
lbl92:
        // 1 sources

        RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderOutline$2(), ()Ljava/lang/String;)(), this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        v23 = this;
    
        v25 = new Object[5];
        v25[4] = false;
        v25[3] = GuiUniformRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        v25[2] = var8_5;
        v25[1] = GuiUniformRenderPass.l.gameRenderer.mainRenderTarget().getColorTextureView();
        v25[0] = (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$renderOutline$3(), ()V)((GuiUniformRenderPass)this);
        v23.d(v25);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return HUD.x.ac.a();
    }

    @Override
    public void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l;
        long l3 = l2 ^ 0x28BCF6AD485AL;
        long l4 = l2 ^ 0L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l4;
        objectArray2[1] = n2;
        objectArray2[0] = n;
        super.e(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l3;
        objectArray3[1] = n2;
        objectArray3[0] = n;
        this.f.i(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        reference var15_10;
        long l;
        block23: {
            ClientComponent77 clientComponent77;
            float f;
            int n;
            float f2;
            Object object;
            String string;
            ClientComponent77 clientComponent772;
            IntState5 intState5;
            long l2;
            long l3;
            long l4;
            ClientComponent77 clientComponent773;
            block22: {
                block20: {
                    block21: {
                        clientComponent773 = (ClientComponent77)objectArray[0];
                        l = (Long)objectArray[1];
                        long l5 = l;
                        long l6 = l5 ^ 0x664573EEA66L;
                        long l7 = l5 ^ 0x483B945F10DDL;
                        l4 = l5 ^ 0x368763E44F27L;
                        l3 = l5 ^ 0x5C56B7C340F0L;
                        l2 = l5 ^ 0x6BCDBE7E41B6L;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        intState5 = HUD.x.ad.a((Object[])new Object[0]).b.a(objectArray2);
                        var15_10 = ZkmStringPool.a("r", (long)5789721298005353158L, (long)l);
                        
                        clientComponent772 = clientComponent773;
                        string = "GuiUBO";
                        object = HUD.x.ae.a(new Object[0]);
                        if (var15_10 != false) break block20;
                    
                        {
                            if (object <= ((LowMediumMode)HUD.x.af.a()).minRadius) break block21;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l7;
                        object = ZkmStringPool.a("\u00fd", (Object)((Object)((LowMediumMode)HUD.x.af.a())), (Object)objectArray3, (long)6048588486636403346L, (long)l);
                        break block20;
                    }
                    object = 0;
                }
                
                f2 = 1.0f;
                n = HUD.x.ae.a(new Object[0]) + 1;
                f = HUD.x.ag.a(new Object[0]).floatValue();
                if (var15_10 != false) break block22;
            
                {
                    f = f > 0.0f ? HUD.x.ag.a(new Object[0]).floatValue() : 10000.0f;
                }
            }
            
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(HUD.x.ad.a((Object[])new Object[0]).c);
            objectArray4[6] = Float.valueOf(intState5.c(new Object[0]));
            objectArray4[5] = Float.valueOf(intState5.b(new Object[0]));
            objectArray4[4] = Float.valueOf(intState5.a(new Object[0]));
            objectArray4[3] = Float.valueOf(f);
            objectArray4[2] = n;
            objectArray4[1] = Float.valueOf(f2);
            objectArray4[0] = object;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = GuiUniformHelper.a(objectArray4);
            objectArray5[0] = string;
            clientComponent77 = clientComponent772.e(objectArray5);
            if (var15_10 != false) break block23;
        
            {
                if (this.b != EspPipelineHelper.y && this.b != EspPipelineHelper.A) break block23;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l4;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l3;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = ClientComponent70.a(objectArray7);
            objectArray8[2] = l2;
            objectArray8[1] = ClientComponent70.a(objectArray6);
            objectArray8[0] = "u_Gradient";
            clientComponent77 = clientComponent773.f(objectArray8);
        }
        
        if (ZkmStringPool.a("r", (long)6012818161829126597L, (long)l) != false) return;
        ZkmStringPool.a("r", (int)(++var15_10), (long)6017732049342491418L, (long)l);
        return;
    
    }

    private /* synthetic */ void lambda$renderOutline$3() {
        long l = j ^ 0x530F6843B7EAL;
        long l2 = l ^ 0x6B5D63EE0C8FL;
        Object[] objectArray = new Object[2];
        objectArray[1] = this.a;
        objectArray[0] = l2;
        ClientComponent73.a.x(objectArray);
    }

    private static /* synthetic */ String lambda$renderOutline$2() {
        return "Boze HUD Outline Clear Pass";
    }

    private /* synthetic */ void lambda$renderOutline$1() {
        long l = j ^ 0x356D2EC3D5B1L;
        long l2 = l ^ 0xD3F256E6ED4L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this.a;
        objectArray[0] = l2;
        ClientComponent73.a.x(objectArray);
    }

    private static /* synthetic */ String lambda$renderOutline$0() {
        return "Boze HUD Outline Clear Pass";
    }

    private static String b(byte[] byArray) {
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

