/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.platform.TextureUtil
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.packs.resources.Resource
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.stb.STBImage
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.MemoryUtil
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.renderer.TextureWrapper;
import dev.boze.client.utils.NetworkHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class TextComponent8
extends TextureWrapper
implements MinecraftAccessor {
    private boolean a;
    private static final long d = 79228118328209L;
    private static final Map g = new HashMap(13);

    /*
     * Unable to fully structure code
     */
    public TextComponent8(short var1_1, String var2_2, char var3_3, int var4_4) {
        v0 = var5_5 = ((long)var1_1 << 48 | (long)var3_3 << 48 >>> 16 | (long)var4_4 << 32 >>> 32) ^ TextComponent8.d;
        var7_6 = v0 ^ 83449174845900L;
        var9_7 = v0 ^ 72921706237673L;
        var11_8 = v0 ^ 15959699659106L;
        var13_9 = v0 ^ 70381203550893L;
        v1 = ZkmStringPool.a("r", (long)125770073631187306L, (long)var5_5);
        super(8, 8, GpuFormat.RGBA8_UNORM, FilterMode.NEAREST, var11_8, FilterMode.NEAREST);
        var15_10 = v1;
        try {
            block27: {
                v2 = new Object[2];
                v2[1] = var2_2;
                v2[0] = var7_6;
                v3 = new Object[1];
                v3[0] = var9_7;
                var17_11 = NetworkHelper.a(v2).a(v3);
                try {
                    if (var17_11 != null) break block27;
                    return;
                }
                catch (Throwable var18_14) {
                    block29: {
                        try {
                            if (var17_11 == null) break block29;
                        }
                        catch (Throwable v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)91256995082817366L, (long)var5_5);
                        }
                        try {
                            var17_11.close();
                        }
                        catch (Throwable var19_16) {
                            var18_14.addSuppressed(var19_16);
                        }
                    }
                    throw var18_14;
                }
            }
            var16_13 = ImageIO.read((InputStream)var17_11);
            var17_11.close();
        }
        catch (IOException var17_12) {
            return;
        }
        try {
            if (var16_13 == null) {
                return;
            }
        }
        catch (Throwable v5) {
            throw ZkmStringPool.a("r", (Object)v5, (long)91256995082817366L, (long)var5_5);
        }
        var17_11 = new byte[256];
        var18_15 = new int[4];
        3008453049657724176L ^ var5_5;
        var19_17 = 0;
        for (var20_18 = 8; var20_18 < 16; ++var20_18) {
            for (var21_19 = 8; var21_19 < 16; ++var21_19) {
                var16_13.getData().getPixel(var20_18, var21_19, var18_15);
                for (var22_20 = 0; var22_20 < 4; ++var22_20) {
                    try {
                        var17_11[var19_17] = (byte)var18_15[var22_20];
                        ++var19_17;
                        continue;
                    }
                    catch (Throwable v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)91256995082817366L, (long)var5_5);
                    }
                }
            }
        }
        var19_17 = 0;
        for (var20_18 = 40; var20_18 < 48; ++var20_18) {
            for (var21_19 = 8; var21_19 < 16; ++var21_19) {
                var16_13.getData().getPixel(var20_18, var21_19, var18_15);
                try {
                    if (var18_15[3] != 0) {
                    }
                    ** GOTO lbl88
                }
                catch (Throwable v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)91256995082817366L, (long)var5_5);
                }
                for (var22_20 = 0; var22_20 < 4; ++var22_20) {
                    try {
                        var17_11[var19_17] = (byte)var18_15[var22_20];
                        ++var19_17;
                        continue;
                    }
                    catch (Throwable v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)91256995082817366L, (long)var5_5);
                    }
                }
                try {
                    continue;
lbl88:
                    // 1 sources

                    var19_17 += 4;
                    continue;
                }
                catch (Throwable v9) {
                    throw ZkmStringPool.a("r", (Object)v9, (long)91256995082817366L, (long)var5_5);
                }
            }
        }
        v10 = new Object[2];
        v10[1] = BufferUtils.createByteBuffer((int)((Object)var17_11).length).put((byte[])var17_11);
        v10[0] = var13_9;
        this.a(v10);
        this.a = true;
    }

    /*
     * Unable to fully structure code
     */
    public TextComponent8() {
        block23: {
            v0 = var1_1 = TextComponent8.d ^ 28688429748822L;
            var3_2 = v0 ^ 20919289704358L;
            var5_3 = v0 ^ 102837225555049L;
            v1 = ZkmStringPool.a("r", (long)8609420903665047470L, (long)var1_1);
            super(8, 8, GpuFormat.RGBA8_UNORM, FilterMode.NEAREST, var3_2, FilterMode.NEAREST);
            var7_4 = v1;
            try {
                block22: {
                    block20: {
                        var8_5 = ((Resource)TextComponent8.l.getResourceManager().getResource(Identifier.fromNamespaceAndPath((String)"boze", (String)"textures/steve.png")).get()).open();
                        try {
                            var9_7 = TextureUtil.readResource((InputStream)var8_5);
                            var9_7.rewind();
                            var10_9 = MemoryStack.stackPush();
                            try {
                                var11_11 = var10_9.mallocInt(1);
                                var12_13 = var10_9.mallocInt(1);
                                var13_15 = var10_9.mallocInt(1);
                                var14_16 = STBImage.stbi_load_from_memory((ByteBuffer)var9_7, (IntBuffer)var11_11, (IntBuffer)var12_13, (IntBuffer)var13_15, (int)4);
                                v2 = new Object[2];
                                v2[1] = var14_16;
                                v2[0] = var5_3;
                                this.a(v2);
                                STBImage.stbi_image_free((ByteBuffer)var14_16);
                                if (var7_4 != false) break block20;
                            }
                            catch (Throwable var11_12) {
                                block21: {
                                    try {
                                        v3 = var10_9;
                                        if (var7_4 == false) {
                                            if (v3 == null) break block21;
                                        }
                                        ** GOTO lbl38
                                    }
                                    catch (Throwable v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)8610926767198189970L, (long)var1_1);
                                    }
                                    try {
                                        v3 = var10_9;
lbl38:
                                        // 2 sources

                                        v3.close();
                                    }
                                    catch (Throwable var12_14) {
                                        var11_12.addSuppressed(var12_14);
                                    }
                                }
                                throw var11_12;
                            }
                            try {
                                if (var10_9 == null) ** GOTO lbl50
                                var10_9.close();
                            }
                            catch (Throwable v5) {
                                throw ZkmStringPool.a("r", (Object)v5, (long)8610926767198189970L, (long)var1_1);
                            }
lbl50:
                            // 2 sources

                            MemoryUtil.memFree((ByteBuffer)var9_7);
                        }
                        catch (Throwable var9_8) {
                            block24: {
                                try {
                                    v6 = var8_5;
                                    if (var7_4 == false) {
                                        if (v6 == null) break block24;
                                    }
                                    ** GOTO lbl62
                                }
                                catch (Throwable v7) {
                                    throw ZkmStringPool.a("r", (Object)v7, (long)8610926767198189970L, (long)var1_1);
                                }
                                try {
                                    v6 = var8_5;
lbl62:
                                    // 2 sources

                                    v6.close();
                                }
                                catch (Throwable var10_10) {
                                    var9_8.addSuppressed(var10_10);
                                }
                            }
                            throw var9_8;
                        }
                    }
                    try {
                        v8 = var8_5;
                        if (var7_4 != false) break block22;
                        if (v8 == null) break block23;
                    }
                    catch (Throwable v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)8610926767198189970L, (long)var1_1);
                    }
                    v8 = var8_5;
                }
                v8.close();
            }
            catch (IOException var8_6) {
                // empty catch block
            }
        }
    }

    public boolean a(Object[] objectArray) {
        return this.a;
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

