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
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.OffonMode;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GuiUniformHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class GuiRenderPass
extends TextComponent5 {
    private final UMaskRenderHelper f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 82233568650076L;
    private static final Map q = new HashMap(13);

    public GuiRenderPass(RenderPipeline renderPipeline, long l, RenderPipeline renderPipeline2) {
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x57B5E4E859FL;
        long l4 = l2 ^ 0xDB83C04E104L;
        this.f = new UMaskRenderHelper((int)ZkmStringPool.a("r", (Object)new Object[0], (long)-5672502749501001422L, (long)l), (float)ZkmStringPool.a("r", (Object)new Object[0], (long)-5494073337829476765L, (long)l), l4, false);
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
            GuiRenderPass guiRenderPass;
            RenderPipeline renderPipeline;
            long l;
            block12: {
                RenderPipeline renderPipeline2;
                CallSite callSite;
                long l2;
                block14: {
                    GuiRenderPass guiRenderPass2;
                    block10: {
                        block11: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = j ^ l2) ^ 0x239164987B7CL;
                            callSite = ZkmStringPool.a("r", (long)5739904210003000631L, (long)l2);
                            
                            guiRenderPass2 = this;
                            if (callSite != false) break block10;
                        
                            {
                                if (guiRenderPass2.f.a(new Object[0]) <= 0) break block11;
                            }
                            renderPipeline2 = this.h;
                            break block14;
                        }
                        guiRenderPass2 = this;
                    }
                    renderPipeline2 = guiRenderPass2.g;
                }
                renderPipeline = renderPipeline2;
                
                guiRenderPass = this;
                if (callSite != false) break block12;
            
                {
                    if (guiRenderPass.b == renderPipeline) break block13;
                }
                guiRenderPass = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline;
            objectArray2[0] = l;
            guiRenderPass.a(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x27CB6D5B8D59L;
        long l4 = l2 ^ 0x70EFCDE0EB69L;
        long l5 = l2 ^ 0x272BCB38C624L;
        long l6 = l2 ^ 0x6AAC45CBA21L;
        long l7 = l2 ^ 0x78A14D7903C8L;
        long l8 = l2 ^ 0x2758C5A401DDL;
        CallSite callSite = ZkmStringPool.a("r", (long)-5969149787063279690L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        if (!this.a(objectArray2)) {
            return;
        }
    
        
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l3;
        objectArray3[2] = false;
        objectArray3[1] = Float.valueOf((float)ZkmStringPool.a("r", (Object)new Object[0], (long)-5790668074731591167L, (long)l));
        objectArray3[0] = (int)ZkmStringPool.a("r", (Object)new Object[0], (long)-5970238508889543344L, (long)l);
        this.f.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
        this.g(objectArray4);
        n = this.f.a(new Object[0]);
    
        
        if (n > 0) {
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Gui Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l7;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = true;
            objectArray6[3] = GuiRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray6[2] = l5;
            objectArray6[1] = this.f.a(objectArray5);
            objectArray6[0] = () -> {
                long l = j ^ 0x2FE0B83E1F48L;
                long l2 = l ^ 0x49E443AC7200L;
                Object[] objectArray = new Object[2];
                objectArray[1] = this.a;
                objectArray[0] = l2;
                ClickGuiScreen.j.b.x(objectArray);
            };
            this.d(objectArray6);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = this.a.getColorTextureView();
            objectArray7[0] = OffonMode.INVERSE;
            this.f.b(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l4;
            this.f.c(objectArray8);
            return;
        }
    
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Gui Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = false;
        objectArray9[3] = GuiRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray9[2] = l5;
        objectArray9[1] = GuiRenderPass.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray9[0] = () -> {
            long l = j ^ 0x688366FC339L;
            long l2 = l ^ 0x608CCDFDAE71L;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.a;
            objectArray[0] = l2;
            ClickGuiScreen.j.b.x(objectArray);
        };
        this.d(objectArray9);
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)ZkmStringPool.a("r", (Object)new Object[0], (long)1580157255431250197L, (long)l);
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
        ClientComponent77 clientComponent77;
        long l;
        long l2;
        long l3;
        ClientComponent77 clientComponent772;
        block21: {
            Object object;
            reference v9;
            float f;
            Object object2;
            String string;
            ClientComponent77 clientComponent773;
            CallSite callSite;
            IntState5 intState5;
            long l4;
            block20: {
                block18: {
                    block19: {
                        clientComponent772 = (ClientComponent77)objectArray[0];
                        l4 = (Long)objectArray[1];
                        long l5 = l4;
                        long l6 = l5 ^ 0x664573EEA66L;
                        long l7 = l5 ^ 0x483B945F10DDL;
                        l3 = l5 ^ 0x368763E44F27L;
                        l2 = l5 ^ 0x5C56B7C340F0L;
                        l = l5 ^ 0x6BCDBE7E41B6L;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        intState5 = ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5828741761626481027L, (long)l4))).b.a(objectArray2);
                        callSite = ZkmStringPool.a("r", (long)5789721298005353158L, (long)l4);
                        
                        clientComponent773 = clientComponent772;
                        string = "GuiUBO";
                        object2 = ZkmStringPool.a("r", (Object)new Object[0], (long)5815651546724251579L, (long)l4);
                        if (callSite != false) break block18;
                    
                        {
                            if (object2 <= ((LowMediumMode)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6039540108939698584L, (long)l4))).minRadius) break block19;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l7;
                        object2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6039540108939698584L, (long)l4), (Object)objectArray3, (long)6048588486636403346L, (long)l4);
                        break block18;
                    }
                    object2 = false;
                }
                
                f = ClickGuiScreen.j.c * ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5828741761626481027L, (long)l4))).c;
                v9 = ZkmStringPool.a("r", (Object)new Object[0], (long)5815651546724251579L, (long)l4) + true;
                object = ZkmStringPool.a("r", (Object)new Object[0], (long)5851189895986790317L, (long)l4);
                if (callSite != false) break block20;
            
                {
                    object = object > 0.0f ? ZkmStringPool.a("r", (Object)new Object[0], (long)5851189895986790317L, (long)l4) : (Object)10000.0f;
                }
            }
            
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(1.0f);
            objectArray4[6] = Float.valueOf(intState5.c(new Object[0]));
            objectArray4[5] = Float.valueOf(intState5.b(new Object[0]));
            objectArray4[4] = Float.valueOf(intState5.a(new Object[0]));
            objectArray4[3] = Float.valueOf((float)object);
            objectArray4[2] = (int)v9;
            objectArray4[1] = Float.valueOf(f);
            objectArray4[0] = (int)object2;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = GuiUniformHelper.a(objectArray4);
            objectArray5[0] = string;
            clientComponent77 = clientComponent773.e(objectArray5);
            if (callSite != false) return;
        
            {
                if (this.b == EspPipelineHelper.y) break block21;
                if (this.b != EspPipelineHelper.A) return;
            }
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = ClientComponent70.a(objectArray7);
        objectArray8[2] = l;
        objectArray8[1] = ClientComponent70.a(objectArray6);
        objectArray8[0] = "u_Gradient";
        clientComponent77 = clientComponent772.f(objectArray8);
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

