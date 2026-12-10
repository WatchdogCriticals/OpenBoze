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
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GuiUniformHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class GuiNametagRenderPass
extends TextComponent5 {
    private final UMaskRenderHelper f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 74165660427657L;
    private static final Map q = new HashMap(13);

    public GuiNametagRenderPass(RenderPipeline renderPipeline, RenderPipeline renderPipeline2, long l) {
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x3C3CA170D2DCL;
        long l4 = l2 ^ 0x34FFC33AB647L;
        this.f = new UMaskRenderHelper((int)ZkmStringPool.a("r", (Object)new Object[0], (long)-1828749626359147579L, (long)l), (float)ZkmStringPool.a("r", (Object)new Object[0], (long)-1994656092339457087L, (long)l), l4, false);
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
            GuiNametagRenderPass guiNametagRenderPass;
            RenderPipeline renderPipeline;
            long l;
            block12: {
                RenderPipeline renderPipeline2;
                CallSite callSite;
                long l2;
                block14: {
                    GuiNametagRenderPass guiNametagRenderPass2;
                    block10: {
                        block11: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = j ^ l2) ^ 0x71D1B49005DBL;
                            callSite = ZkmStringPool.a("r", (long)3535165416789181328L, (long)l2);
                            
                            guiNametagRenderPass2 = this;
                            if (callSite != false) break block10;
                        
                            {
                                if (guiNametagRenderPass2.f.a(new Object[0]) <= 0) break block11;
                            }
                            renderPipeline2 = this.h;
                            break block14;
                        }
                        guiNametagRenderPass2 = this;
                    }
                    renderPipeline2 = guiNametagRenderPass2.g;
                }
                renderPipeline = renderPipeline2;
                
                guiNametagRenderPass = this;
                if (callSite != false) break block12;
            
                {
                    if (guiNametagRenderPass.b == renderPipeline) break block13;
                }
                guiNametagRenderPass = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline;
            objectArray2[0] = l;
            guiNametagRenderPass.a(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        FloatState5 floatState5;
        long l;
        block6: {
            long l2 = (Long)objectArray[0];
            FloatState5 floatState52 = (FloatState5)objectArray[1];
            long l3 = l2 = j ^ l2;
            l = l3 ^ 0x4AD46A26B3F2L;
            long l4 = l3 ^ 0x31319D892CFAL;
            CallSite callSite = ZkmStringPool.a("r", (long)4319627685483186541L, (long)l2);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            if (!this.a(objectArray2)) return;
        
            {
                floatState5 = floatState52;
                if (callSite != false) break block6;
            }
            if (floatState5 == null) {
                return;
            }
            floatState5 = floatState52;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = this.a;
        objectArray3[0] = l;
        floatState5.x(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void i(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l2 = (l = j ^ l) ^ 0x46D40BDE9E37L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8415994113606699144L, (long)l);
            
            if (callSite == false) return;
        
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (this.a(objectArray2)) break block5;
            return;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Nametags Mask Clear", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x1F1B0B07CB58L;
        long l4 = l2 ^ 0x4476048DFFAEL;
        long l5 = l2 ^ 0x483FABBCAD68L;
        long l6 = l2 ^ 0x1FFBAD648025L;
        long l7 = l2 ^ 0x3E7AA200FC20L;
        long l8 = l2 ^ 0x40712B2545C9L;
        CallSite callSite = ZkmStringPool.a("r", (long)-1647445142280350353L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        if (!this.a(objectArray2)) {
            return;
        }
    
        
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l3;
        objectArray3[2] = false;
        objectArray3[1] = Float.valueOf((float)ZkmStringPool.a("r", (Object)new Object[0], (long)-1625302257522393375L, (long)l));
        objectArray3[0] = (int)ZkmStringPool.a("r", (Object)new Object[0], (long)-1459532380383928603L, (long)l);
        this.f.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        this.g(objectArray4);
        n = this.f.a(new Object[0]);
    
        
        if (n > 0) {
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l8;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = true;
            objectArray6[3] = GuiNametagRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray6[2] = l6;
            objectArray6[1] = this.f.a(objectArray5);
            objectArray6[0] = null;
            this.d(objectArray6);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = this.a.getColorTextureView();
            objectArray7[0] = OffonMode.INVERSE;
            this.f.b(objectArray7);
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l5;
            this.f.c(objectArray8);
            return;
        }
    
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = false;
        objectArray9[3] = GuiNametagRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray9[2] = l6;
        objectArray9[1] = GuiNametagRenderPass.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray9[0] = null;
        this.d(objectArray9);
    }

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)ZkmStringPool.a("r", (Object)new Object[0], (long)1541265662840299551L, (long)l);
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
                        intState5 = ((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5773358634596681700L, (long)l4))).b.a(objectArray2);
                        callSite = ZkmStringPool.a("r", (long)5931883589142736414L, (long)l4);
                        
                        clientComponent773 = clientComponent772;
                        string = "GuiUBO";
                        object2 = ZkmStringPool.a("r", (Object)new Object[0], (long)6004393125780121430L, (long)l4);
                        if (callSite == false) break block18;
                    
                        {
                            if (object2 <= ((LowMediumMode)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6007223171031318534L, (long)l4))).minRadius) break block19;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l7;
                        object2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)6007223171031318534L, (long)l4), (Object)objectArray3, (long)6048588486636403346L, (long)l4);
                        break block18;
                    }
                    object2 = false;
                }
                
                f = 1.0f;
                v9 = ZkmStringPool.a("r", (Object)new Object[0], (long)6004393125780121430L, (long)l4) + true;
                object = ZkmStringPool.a("r", (Object)new Object[0], (long)5867780614749979892L, (long)l4);
                if (callSite == false) break block20;
            
                {
                    object = object > 0.0f ? ZkmStringPool.a("r", (Object)new Object[0], (long)5867780614749979892L, (long)l4) : (Object)10000.0f;
                }
            }
            
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(((StringState9)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)5773358634596681700L, (long)l4))).c);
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
            if (callSite == false) return;
        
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

