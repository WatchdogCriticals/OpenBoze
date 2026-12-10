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
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GuiUniformHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Vector4f;

public class NotificationRenderPass
extends TextComponent5 {
    private final UMaskRenderHelper f;
    private final RenderPipeline g;
    private final RenderPipeline h;
    private static final long j = 83534077766937L;
    private static final Map q = new HashMap(13);

    public NotificationRenderPass(RenderPipeline renderPipeline, long l, RenderPipeline renderPipeline2) {
        long l2 = l = j ^ l;
        long l3 = l2 ^ 0x2600F8FE0404L;
        long l4 = l2 ^ 0x2EC39AB4609FL;
        this.f = new UMaskRenderHelper(0, 1.0f, l4, false);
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
            NotificationRenderPass notificationRenderPass;
            RenderPipeline renderPipeline;
            long l;
            block12: {
                RenderPipeline renderPipeline2;
                CallSite callSite;
                long l2;
                block14: {
                    NotificationRenderPass notificationRenderPass2;
                    block10: {
                        block11: {
                            l2 = (Long)objectArray[0];
                            l = (l2 = j ^ l2) ^ 0x3B733D126285L;
                            callSite = ZkmStringPool.a("r", (long)6219792786509882574L, (long)l2);
                            
                            notificationRenderPass2 = this;
                            if (callSite != false) break block10;
                        
                            {
                                if (notificationRenderPass2.f.a(new Object[0]) <= 0) break block11;
                            }
                            renderPipeline2 = this.h;
                            break block14;
                        }
                        notificationRenderPass2 = this;
                    }
                    renderPipeline2 = notificationRenderPass2.g;
                }
                renderPipeline = renderPipeline2;
                
                notificationRenderPass = this;
                if (callSite != false) break block12;
            
                {
                    if (notificationRenderPass.b == renderPipeline) break block13;
                }
                notificationRenderPass = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = renderPipeline;
            objectArray2[0] = l;
            notificationRenderPass.a(objectArray2);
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
        long l3 = l2 ^ 0x791E99949D4BL;
        long l4 = l2 ^ 0x2E3A392FFB7BL;
        long l5 = l2 ^ 0x587F3093AA33L;
        long l6 = l2 ^ 0x605C5D4CC673L;
        long l7 = l2 ^ 0x79FE3FF7D636L;
        long l8 = l2 ^ 0x2674B9B613DAL;
        CallSite callSite = ZkmStringPool.a("r", (long)-4811235073951952988L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        if (!this.a(objectArray2)) {
            return;
        }
    
        
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l3;
        objectArray3[2] = false;
        objectArray3[1] = Float.valueOf(Notifications.x.ab.a(new Object[0]).floatValue());
        objectArray3[0] = (int)Notifications.x.aa.a(new Object[0]);
        this.f.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        this.g(objectArray4);
        n = this.f.a(new Object[0]);
    
        
        if (n > 0) {
            RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Notification Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l8;
            Object[] objectArray6 = new Object[5];
            objectArray6[4] = true;
            objectArray6[3] = NotificationRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            objectArray6[2] = l7;
            objectArray6[1] = this.f.a(objectArray5);
            objectArray6[0] = () -> {
                long l = j ^ 0x62DC7A8545A2L;
                long l2 = l ^ 0x5EBB4BAE6AFL;
                Object[] objectArray = new Object[2];
                objectArray[1] = this.a;
                objectArray[0] = l2;
                ClientComponent145.d.x(objectArray);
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
    
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Notification Outline Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = false;
        objectArray9[3] = NotificationRenderPass.l.gameRenderer.mainRenderTarget().getDepthTextureView();
        objectArray9[2] = l7;
        objectArray9[1] = NotificationRenderPass.l.gameRenderer.mainRenderTarget().getColorTextureView();
        objectArray9[0] = () -> {
            long l = j ^ 0x6F2D28B895D0L;
            long l2 = l ^ 0x81AE68736DDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.a;
            objectArray[0] = l2;
            ClientComponent145.d.x(objectArray);
        };
        this.d(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            long l2 = l ^ 0x9FDFC3FA53BL;
            callSite = ZkmStringPool.a("r", (long)1514096941765437775L, (long)l);
            
            bl = Notifications.x.V.a();
            if (callSite == false) break block7;
        
            {
                if (!bl) return false;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = ClientComponent145.b(objectArray2);
        }
        
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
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
            float f;
            int n;
            float f2;
            Object object;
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
                        intState5 = Notifications.x.W.a((Object[])new Object[0]).b.a(objectArray2);
                        callSite = ZkmStringPool.a("r", (long)5789721298005353158L, (long)l4);
                        
                        clientComponent773 = clientComponent772;
                        string = "GuiUBO";
                        object = Notifications.x.X.a(new Object[0]);
                        if (callSite != false) break block18;
                    
                        {
                            if (object <= ((LowMediumMode)Notifications.x.Y.a()).minRadius) break block19;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l7;
                        object = ZkmStringPool.a("\u00fd", (Object)((Object)((LowMediumMode)Notifications.x.Y.a())), (Object)objectArray3, (long)6048588486636403346L, (long)l4);
                        break block18;
                    }
                    object = 0;
                }
                
                f2 = 1.0f;
                n = Notifications.x.X.a(new Object[0]) + 1;
                f = Notifications.x.Z.a(new Object[0]).floatValue();
                if (callSite != false) break block20;
            
                {
                    f = f > 0.0f ? Notifications.x.Z.a(new Object[0]).floatValue() : 10000.0f;
                }
            }
            
            Object[] objectArray4 = new Object[8];
            objectArray4[7] = Float.valueOf(Notifications.x.W.a((Object[])new Object[0]).c);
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

