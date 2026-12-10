/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.vertex.VertexFormat
 */
package dev.boze.client.utils;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.vertex.VertexFormat;

public final class ColorHelper {
    private static final GpuFormat a = GpuFormat.RG32_FLOAT;
    private static final GpuFormat b = GpuFormat.RG32_FLOAT;
    private static final GpuFormat c = GpuFormat.RG32_FLOAT;
    private static final GpuFormat d = GpuFormat.RGBA32_FLOAT;
    private static final GpuFormat e = GpuFormat.RGBA8_UNORM;
    public static final VertexFormat f = VertexFormat.builder((int)0).addAttribute("Position", a).build();
    public static final VertexFormat g = VertexFormat.builder((int)0).addAttribute("Position", a).addAttribute("Color", e).build();
    public static final VertexFormat h = VertexFormat.builder((int)0).addAttribute("Position", a).addAttribute("TexCoord", b).addAttribute("Color", e).build();
    public static final VertexFormat i = VertexFormat.builder((int)0).addAttribute("Position", a).addAttribute("Color", e).addAttribute("Center", c).addAttribute("CircleParams", d).build();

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

