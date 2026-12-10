/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 */
package dev.boze.client.enums;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.boze.client.renderer.EspPipelineHelper;

public final class RgbaHsbaMode
extends Enum {
    public static final RgbaHsbaMode RGBA = new RgbaHsbaMode("RGBA", 0, EspPipelineHelper.e, EspPipelineHelper.f, EspPipelineHelper.l);
    public static final RgbaHsbaMode HSBA = new RgbaHsbaMode("HSBA", 1, EspPipelineHelper.g, EspPipelineHelper.h, EspPipelineHelper.m);
    public static final RgbaHsbaMode GRADIENT = new RgbaHsbaMode("GRADIENT", 2, EspPipelineHelper.i, EspPipelineHelper.k, EspPipelineHelper.n);
    public static final RgbaHsbaMode TEXTURE = new RgbaHsbaMode("TEXTURE", 3, EspPipelineHelper.j, EspPipelineHelper.f, EspPipelineHelper.l);
    public final RenderPipeline a;
    public final RenderPipeline b;
    public final RenderPipeline c;
    private static final RgbaHsbaMode[] d = RgbaHsbaMode.a(new Object[0]);

    public static RgbaHsbaMode[] values() {
        return (RgbaHsbaMode[])d.clone();
    }

    public static RgbaHsbaMode valueOf(String string) {
        return Enum.valueOf(RgbaHsbaMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RgbaHsbaMode(RenderPipeline renderPipeline3) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.a = renderPipeline3;
        this.b = var4_2;
        this.c = var5_3;
    }

    private static RgbaHsbaMode[] a(Object[] objectArray) {
        return new RgbaHsbaMode[]{RGBA, HSBA, GRADIENT, TEXTURE};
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

